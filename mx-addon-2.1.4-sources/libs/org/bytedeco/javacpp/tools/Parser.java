package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import org.bytedeco.javacpp.ClassProperties;
import org.bytedeco.javacpp.Loader;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Parser.class */
public class Parser {
    final Logger logger;
    final Properties properties;
    final String encoding;
    InfoMap infoMap;
    InfoMap leafInfoMap;
    TokenIndexer tokens;
    String lineSeparator;
    Set<String> upcasts;
    Map<String, Map<Type, Boolean>> downcasts;
    Set<String> polymorphicClasses;

    public Parser(Logger logger, Properties properties) {
        this(logger, properties, null, null);
    }

    public Parser(Logger logger, Properties properties, String encoding, String lineSeparator) {
        this.infoMap = null;
        this.leafInfoMap = null;
        this.tokens = null;
        this.lineSeparator = null;
        this.upcasts = new HashSet();
        this.downcasts = new HashMap();
        this.polymorphicClasses = new HashSet();
        this.logger = logger;
        this.properties = properties;
        this.encoding = encoding;
        this.lineSeparator = lineSeparator;
    }

    Parser(Parser p, String text) {
        this.infoMap = null;
        this.leafInfoMap = null;
        this.tokens = null;
        this.lineSeparator = null;
        this.upcasts = new HashSet();
        this.downcasts = new HashMap();
        this.polymorphicClasses = new HashSet();
        this.logger = p.logger;
        this.properties = p.properties;
        this.encoding = p.encoding;
        this.infoMap = p.infoMap;
        this.upcasts = p.upcasts;
        Token t = p.tokens != null ? p.tokens.get() : Token.EOF;
        this.tokens = new TokenIndexer(this.infoMap, new Tokenizer(text, t.file, t.lineNumber).tokenize(), false);
        this.lineSeparator = p.lineSeparator;
    }

    void addDowncast(String base, Type from, boolean virtual) {
        Map<Type, Boolean> inheritance = this.downcasts.get(base);
        if (inheritance == null) {
            Map<String, Map<Type, Boolean>> map = this.downcasts;
            HashMap map2 = new HashMap(1);
            inheritance = map2;
            map.put(base, map2);
        }
        inheritance.put(from, Boolean.valueOf(virtual));
    }

    static String[] removeDuplicates(String[] a2) {
        return (a2 == null || a2.length <= 1) ? a2 : (String[]) new LinkedHashSet(Arrays.asList(a2)).toArray(new String[0]);
    }

    static String removeAnnotations(String s) {
        return s.substring(s.lastIndexOf(32) + 1);
    }

    static String desugarVarargs(String s) {
        return s.trim().endsWith("...") ? s.trim().substring(0, s.length() - 3) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : s;
    }

    static String filterJavaAnnotations(String s) {
        return s.contains("@Deprecated") ? "@Deprecated " : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    static String upcastMethodName(String javaName) {
        String shortName = javaName.substring(javaName.lastIndexOf(46) + 1);
        return "as" + Character.toUpperCase(shortName.charAt(0)) + shortName.substring(1);
    }

    static String constructorName(String cppName) {
        String constructorName = Templates.strip(cppName);
        int namespace = constructorName.lastIndexOf("::");
        if (namespace >= 0) {
            constructorName = constructorName.substring(namespace + 2);
        }
        return cppName + "::" + constructorName;
    }

    String translate(String text) {
        Info info2;
        Info info = this.infoMap.getFirst(text);
        if (info != null && info.javaNames != null && info.javaNames.length > 0) {
            return info.javaNames[0];
        }
        int namespace = text.lastIndexOf("::");
        if (namespace >= 0) {
            Info info3 = this.infoMap.getFirst(text.substring(0, namespace));
            String localName = text.substring(namespace + 2);
            if (info3 != null && info3.pointerTypes != null) {
                text = info3.pointerTypes[0] + "." + localName;
            } else if (localName.length() > 0 && Character.isJavaIdentifierStart(localName.charAt(0))) {
                for (char c : localName.toCharArray()) {
                    if (!Character.isJavaIdentifierPart(c)) {
                        localName = null;
                        break;
                    }
                }
                if (localName != null) {
                    text = localName;
                }
            }
        }
        int castStart = text.lastIndexOf(40);
        int castEnd = text.indexOf(41, castStart);
        if (castStart >= 0 && castStart < castEnd && (info2 = this.infoMap.getFirst(text.substring(castStart + 1, castEnd))) != null && info2.valueTypes != null && info2.valueTypes.length > 0) {
            text = text.substring(0, castStart + 1) + info2.valueTypes[0] + text.substring(castEnd);
        }
        return text;
    }

    void containers(Context context, DeclarationList declList) throws ParserException {
        boolean resizable;
        Type indexType;
        Type valueType;
        String str;
        List<String> basicContainers = new ArrayList<>();
        Iterator<Info> it = this.infoMap.get("basic/containers").iterator();
        while (it.hasNext()) {
            basicContainers.addAll(Arrays.asList(it.next().cppTypes));
        }
        for (String containerName : basicContainers) {
            LinkedHashSet<Info> infoSet = new LinkedHashSet<>();
            infoSet.addAll(this.leafInfoMap.get("const " + containerName));
            infoSet.addAll(this.leafInfoMap.get(containerName));
            Iterator<Info> it2 = infoSet.iterator();
            while (it2.hasNext()) {
                Info info = it2.next();
                Declaration decl = new Declaration();
                if (info == null || info.skip || !info.define || !info.cppNames[0].contains(containerName)) {
                    if (info != null && info.javaText != null) {
                        decl.type = new Type(info.pointerTypes[0]);
                        decl.text = info.javaText;
                        declList.add(decl);
                    }
                } else {
                    int dim = (containerName.toLowerCase().endsWith("optional") || containerName.toLowerCase().endsWith("variant") || containerName.toLowerCase().endsWith("tuple") || containerName.toLowerCase().endsWith("function") || containerName.toLowerCase().endsWith("pair")) ? 0 : 1;
                    boolean string = containerName.toLowerCase().endsWith("string");
                    boolean constant = info.cppNames[0].startsWith("const ");
                    boolean resizable2 = !constant;
                    Type containerType = new Parser(this, info.cppNames[0]).type(context);
                    Type firstType = null;
                    Type secondType = null;
                    if (containerType.arguments != null && containerType.arguments.length != 0 && containerType.arguments[0] != null && containerType.arguments[containerType.arguments.length - 1] != null) {
                        if (containerType.arguments.length > 1 && containerType.arguments[1].javaName.length() > 0) {
                            resizable = false;
                            indexType = containerType.arguments[0];
                            valueType = containerType.arguments[1];
                        } else {
                            resizable = resizable2 & (containerType.arguments.length == 1);
                            indexType = new Type();
                            indexType.value = true;
                            indexType.cppName = "size_t";
                            indexType.javaName = "long";
                            valueType = containerType.arguments[0];
                        }
                        String indexFunction = "(function = \"at\")";
                        String iteratorType = "iterator";
                        String keyVariable = "first";
                        String valueVariable = "second";
                        boolean dict = false;
                        boolean list = resizable;
                        boolean tuple = false;
                        boolean function = false;
                        if (valueType.javaName == null || valueType.javaName.length() == 0 || containerName.toLowerCase().endsWith("bitset")) {
                            indexFunction = HttpUrl.FRAGMENT_ENCODE_SET;
                            valueType.javaName = "boolean";
                            resizable = false;
                        } else if (containerName.toLowerCase().endsWith("dict")) {
                            indexFunction = "(function = \"operator []\")";
                            iteratorType = "Iterator";
                            keyVariable = "key()";
                            valueVariable = "value()";
                            dict = true;
                        } else if (containerName.toLowerCase().endsWith("list") || containerName.toLowerCase().endsWith("optional") || containerName.toLowerCase().endsWith("variant") || containerName.toLowerCase().endsWith("tuple") || containerName.toLowerCase().endsWith("function") || containerName.toLowerCase().endsWith("set")) {
                            if (containerType.arguments.length > 1) {
                                valueType = indexType;
                            }
                            indexType = null;
                            resizable = false;
                            list = containerName.toLowerCase().endsWith("list");
                            tuple = containerName.toLowerCase().endsWith("tuple");
                            function = containerName.toLowerCase().endsWith("function");
                        } else if (!constant && !resizable) {
                            indexFunction = HttpUrl.FRAGMENT_ENCODE_SET;
                        }
                        while (valueType.cppName.startsWith(containerName) && this.leafInfoMap.get(valueType.cppName, false).size() == 0) {
                            dim++;
                            valueType = valueType.arguments[0];
                        }
                        int valueTemplate = valueType.cppName.indexOf("<");
                        if (containerName.toLowerCase().endsWith("pair")) {
                            firstType = containerType.arguments[0];
                            secondType = containerType.arguments[1];
                        } else if (dim > 0 && valueTemplate >= 0 && valueType.cppName.substring(0, valueTemplate).toLowerCase().endsWith("pair")) {
                            firstType = valueType.arguments[0];
                            secondType = valueType.arguments[1];
                        }
                        if (function) {
                            int n = valueType.cppName.indexOf(40);
                            Info info2 = this.infoMap.getFirst(valueType.cppName, false);
                            if (info2 != null && info2.pointerTypes != null && info2.pointerTypes.length > 0) {
                                valueType.javaName = info2.pointerTypes[0];
                                valueType.javaNames = info2.pointerTypes;
                            } else {
                                valueType.javaName = HttpUrl.FRAGMENT_ENCODE_SET;
                                valueType.javaNames = null;
                            }
                            Declarator dcl = new Parser(this, "typedef " + valueType.cppName.substring(0, n) + "(*" + valueType.javaName + ")" + valueType.cppName.substring(n)).declarator(context, containerType.javaName, -1, false, 0, false, true);
                            valueType.javaName = dcl.type.javaName;
                            dcl.definition.text = "\n" + dcl.definition.text;
                            decl.declarator = dcl;
                        }
                        ArrayList<Type> types = new ArrayList<>(4 + containerType.arguments.length);
                        types.addAll(Arrays.asList(firstType, secondType, indexType, valueType));
                        types.addAll(Arrays.asList(containerType.arguments));
                        for (Type type : types) {
                            if (type != null) {
                                if (type.annotations == null || type.annotations.length() == 0) {
                                    type.annotations = (type.constValue ? "@Const " : HttpUrl.FRAGMENT_ENCODE_SET) + ((type.indirections != 0 || type.value) ? HttpUrl.FRAGMENT_ENCODE_SET : "@ByRef ");
                                }
                                Info info3 = this.infoMap.getFirst(type.cppName);
                                if (info3 != null && info3.cast && !type.annotations.contains("@Cast") && !type.javaName.contains("@Cast")) {
                                    String cast = type.cppName;
                                    if (type.constValue && !cast.startsWith("const ")) {
                                        cast = "const " + cast;
                                    }
                                    if (type.indirections > 0) {
                                        for (int i = 0; i < type.indirections; i++) {
                                            cast = cast + "*";
                                        }
                                    } else if (!type.value) {
                                        cast = cast + "*";
                                    }
                                    if (type.reference) {
                                        cast = cast + "&";
                                    }
                                    if (type.rvalue) {
                                        cast = cast + "&&";
                                    }
                                    if (type.constPointer && !cast.endsWith(" const")) {
                                        cast = cast + " const";
                                    }
                                    type.annotations = "@Cast(\"" + cast + "\") " + type.annotations;
                                }
                            }
                        }
                        String arrayBrackets = HttpUrl.FRAGMENT_ENCODE_SET;
                        for (int i2 = 0; i2 < dim - 1; i2++) {
                            arrayBrackets = arrayBrackets + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                        }
                        int annotation = containerType.javaName.lastIndexOf(32);
                        containerType.annotations += containerType.javaName.substring(0, annotation + 1);
                        containerType.javaName = containerType.javaName.substring(annotation + 1);
                        decl.type = new Type(containerType.javaName);
                        decl.text += (dim == 0 ? "\n@NoOffset " : "\n") + "@Name(\"" + containerType.cppName + "\") public static class " + containerType.javaName + " extends Pointer {\n    static { Loader.load(); }\n    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public " + containerType.javaName + "(Pointer p) { super(p); }\n";
                        boolean purify = info != null && info.purify;
                        if (!constant && !purify && ((dim == 0 || (containerType.arguments.length == 1 && indexType != null)) && firstType != null && secondType != null)) {
                            String[] firstNames = firstType.javaNames != null ? removeDuplicates(firstType.javaNames) : new String[]{firstType.javaName};
                            String[] secondNames = secondType.javaNames != null ? removeDuplicates(secondType.javaNames) : new String[]{secondType.javaName};
                            String brackets = arrayBrackets + (dim > 0 ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : HttpUrl.FRAGMENT_ENCODE_SET);
                            int n2 = 0;
                            while (true) {
                                if (n2 >= firstNames.length && n2 >= secondNames.length) {
                                    break;
                                }
                                decl.text += "    public " + containerType.javaName + "(" + firstNames[Math.min(n2, firstNames.length - 1)] + brackets + " firstValue, " + secondNames[Math.min(n2, secondNames.length - 1)] + brackets + " secondValue) { this(" + (dim > 0 ? "Math.min(firstValue.length, secondValue.length)" : HttpUrl.FRAGMENT_ENCODE_SET) + "); put(firstValue, secondValue); }\n";
                                n2++;
                            }
                        } else if (resizable && !purify && firstType == null && secondType == null) {
                            for (String javaName : valueType.javaNames != null ? removeDuplicates(valueType.javaNames) : new String[]{valueType.javaName}) {
                                if (dim < 2 && !javaName.equals("int") && !javaName.equals("long")) {
                                    decl.text += "    public " + containerType.javaName + "(" + javaName + " value) { this(1); put(0, value); }\n";
                                }
                                decl.text += "    public " + containerType.javaName + "(" + desugarVarargs(javaName) + arrayBrackets + " ... array) { this(array.length); put(array); }\n";
                            }
                        } else if (indexType == null && dim == 0 && !constant && !purify) {
                            int n3 = 0;
                            String valueNames = HttpUrl.FRAGMENT_ENCODE_SET;
                            String valueNames2 = HttpUrl.FRAGMENT_ENCODE_SET;
                            String separator = HttpUrl.FRAGMENT_ENCODE_SET;
                            for (Type type2 : containerType.arguments) {
                                if (tuple) {
                                    valueNames = valueNames + separator + type2.annotations + type2.javaName + " value" + n3;
                                    valueNames2 = valueNames2 + separator + "value" + n3;
                                    separator = ", ";
                                    n3++;
                                } else {
                                    for (String javaName2 : type2.javaNames != null ? removeDuplicates(type2.javaNames) : new String[]{type2.javaName}) {
                                        if (!javaName2.substring(javaName2.indexOf(32) + 1).equals("Pointer")) {
                                            decl.text += "    public " + containerType.javaName + "(" + javaName2 + " value) { this(); put(value); }\n";
                                        }
                                    }
                                }
                            }
                            if (tuple) {
                                decl.text += "    public " + containerType.javaName + "(" + valueNames + ") { allocate(" + valueNames2 + "); }\n    private native void allocate(" + valueNames + ");\n";
                            }
                        }
                        if (!purify) {
                            String initArg = HttpUrl.FRAGMENT_ENCODE_SET;
                            String initParam = HttpUrl.FRAGMENT_ENCODE_SET;
                            if (string) {
                                initArg = ", (" + removeAnnotations(valueType.javaName) + ")0";
                                initParam = ", " + removeAnnotations(valueType.javaName) + " value";
                            }
                            decl.text += "    public " + containerType.javaName + "()       { allocate();  }\n" + (!resizable ? HttpUrl.FRAGMENT_ENCODE_SET : "    public " + containerType.javaName + "(long n) { allocate(n" + initArg + "); }\n") + "    private native void allocate();\n" + (!resizable ? HttpUrl.FRAGMENT_ENCODE_SET : "    private native void allocate(@Cast(\"size_t\") long n" + initParam + ");\n") + (constant ? "\n\n" : "    public native @Name(\"operator =\") @ByRef " + containerType.javaName + " put(@ByRef " + containerType.annotations + containerType.javaName + " x);\n\n");
                        }
                        int i3 = 0;
                        while (i3 < dim) {
                            String indexAnnotation = i3 > 0 ? "@Index(" + (i3 > 1 ? "value = " + i3 + ", " : HttpUrl.FRAGMENT_ENCODE_SET) + "function = \"at\") " : HttpUrl.FRAGMENT_ENCODE_SET;
                            String indices = HttpUrl.FRAGMENT_ENCODE_SET;
                            String indices2 = HttpUrl.FRAGMENT_ENCODE_SET;
                            String separator2 = HttpUrl.FRAGMENT_ENCODE_SET;
                            for (int j = 0; indexType != null && j < i3; j++) {
                                indices = indices + separator2 + indexType.annotations + indexType.javaName + " " + ((char) (105 + j));
                                indices2 = indices2 + separator2 + ((char) (105 + j));
                                separator2 = ", ";
                            }
                            decl.text += "    public boolean empty(" + indices + ") { return size(" + indices2 + ") == 0; }\n    public native " + indexAnnotation + "long size(" + indices + ");\n" + (!resizable ? HttpUrl.FRAGMENT_ENCODE_SET : "    public void clear(" + indices + ") { resize(" + indices2 + separator2 + "0); }\n    public native " + indexAnnotation + "void resize(" + indices + separator2 + "@Cast(\"size_t\") long n);\n");
                            i3++;
                        }
                        String params = HttpUrl.FRAGMENT_ENCODE_SET;
                        String separator3 = HttpUrl.FRAGMENT_ENCODE_SET;
                        for (int i4 = 0; indexType != null && i4 < dim; i4++) {
                            params = params + separator3 + indexType.annotations + indexType.javaName + " " + ((char) (105 + i4));
                            separator3 = ", ";
                        }
                        if ((dim == 0 || indexType != null) && firstType != null && secondType != null) {
                            String indexAnnotation2 = dim == 0 ? "@MemberGetter " : "@Index(" + (dim > 1 ? "value = " + dim + ", " : HttpUrl.FRAGMENT_ENCODE_SET) + "function = \"at\") ";
                            decl.text += "\n    " + indexAnnotation2 + "public native " + firstType.annotations + firstType.javaName + " first(" + params + "); public native " + containerType.javaName + " first(" + params + separator3 + removeAnnotations(firstType.javaName) + " first);\n    " + indexAnnotation2 + "public native " + secondType.annotations + secondType.javaName + " second(" + params + ");  public native " + containerType.javaName + " second(" + params + separator3 + removeAnnotations(secondType.javaName) + " second);\n";
                            firstType.javaNames = removeDuplicates(firstType.javaNames);
                            secondType.javaNames = removeDuplicates(secondType.javaNames);
                            for (int i5 = 1; !constant && firstType.javaNames != null && i5 < firstType.javaNames.length; i5++) {
                                decl.text += "    @MemberSetter @Index" + indexFunction + " public native " + containerType.javaName + " first(" + params + separator3 + firstType.annotations + firstType.javaNames[i5] + " first);\n";
                            }
                            for (int i6 = 1; !constant && secondType.javaNames != null && i6 < secondType.javaNames.length; i6++) {
                                decl.text += "    @MemberSetter @Index" + indexFunction + " public native " + containerType.javaName + " second(" + params + separator3 + secondType.annotations + secondType.javaNames[i6] + " second);\n";
                            }
                        } else {
                            if (indexType != null) {
                                decl.text += "\n";
                                if (dim == 1 && indexType.javaName.equals("long")) {
                                    decl.text += "    public " + removeAnnotations(valueType.javaName) + " front() { return get(0); }\n    public " + removeAnnotations(valueType.javaName) + " back() { return get(size() - 1); }\n";
                                }
                                decl.text += "    @Index" + indexFunction + " public native " + valueType.annotations + valueType.javaName + " get(" + params + ");\n";
                                if (!constant) {
                                    decl.text += "    public native " + containerType.javaName + " put(" + params + separator3 + removeAnnotations(valueType.javaName) + " value);\n";
                                }
                                valueType.javaNames = removeDuplicates(valueType.javaNames);
                                for (int i7 = 1; !constant && valueType.javaNames != null && i7 < valueType.javaNames.length; i7++) {
                                    decl.text += "    @ValueSetter @Index" + indexFunction + " public native " + containerType.javaName + " put(" + params + separator3 + valueType.annotations + valueType.javaNames[i7] + " value);\n";
                                }
                            } else if (dim == 0 && !function) {
                                int n4 = 0;
                                for (Type type3 : containerType.arguments) {
                                    if (containerType.arguments.length == 1 && !tuple) {
                                        decl.text += "    public native boolean has_value();\n    public native void reset();\n    public native @Name(\"value\") " + type3.annotations + type3.javaName + " get();\n";
                                    } else {
                                        int namespace = containerName.lastIndexOf("::");
                                        String ns = containerName.substring(0, namespace);
                                        decl.text += "    public " + type3.annotations + type3.javaName + " get" + n4 + "() { return get" + n4 + "(this); }\n    @Namespace @Name(\"" + ns + "::get<" + n4 + ">\") public static native " + type3.annotations + type3.javaName + " get" + n4 + "(@ByRef " + containerType.javaName + " container);\n";
                                    }
                                    if (!constant && !tuple) {
                                        decl.text += "    @ValueSetter public native " + containerType.javaName + " put(" + type3.annotations + type3.javaName + " value);\n";
                                    }
                                    type3.javaNames = removeDuplicates(type3.javaNames);
                                    for (int i8 = 1; !constant && !tuple && type3.javaNames != null && i8 < type3.javaNames.length; i8++) {
                                        decl.text += "    @ValueSetter public native " + containerType.javaName + " put(" + type3.annotations + type3.javaNames[i8] + " value);\n";
                                    }
                                    n4++;
                                }
                            }
                            if (dim == 1 && !containerName.toLowerCase().endsWith("bitset") && containerType.arguments.length >= 1 && containerType.arguments[containerType.arguments.length - 1].javaName.length() > 0) {
                                decl.text += "\n";
                                if (indexType == null || (!indexType.javaName.equals("long") && containerType.arguments.length == 1)) {
                                    decl.text += "    public " + removeAnnotations(valueType.javaName) + " front() { try (Iterator it = begin()) { return it.get(); } }\n";
                                }
                                if (!constant) {
                                    if (list) {
                                        decl.text += "    public native @ByVal Iterator insert(@ByVal Iterator pos, " + valueType.annotations + valueType.javaName + " value);\n    public native @ByVal Iterator erase(@ByVal Iterator pos);\n";
                                    } else if (indexType == null) {
                                        decl.text += "    public native void insert(" + valueType.annotations + valueType.javaName + " value);\n    public native void erase(" + valueType.annotations + valueType.javaName + " value);\n";
                                    } else if (!dict) {
                                        decl.text += "    public native void erase(@ByVal Iterator pos);\n";
                                    }
                                }
                                if (indexType != null && !indexType.annotations.contains("@Const") && !indexType.annotations.contains("@Cast") && !indexType.value) {
                                    indexType.annotations += "@Const ";
                                }
                                if (!valueType.annotations.contains("@Const") && !valueType.value) {
                                    valueType.annotations += "@Const ";
                                }
                                StringBuilder sbAppend = new StringBuilder().append(decl.text).append("    public native @ByVal Iterator begin();\n    public native @ByVal Iterator end();\n    @NoOffset @Name(\"").append(iteratorType).append("\") public static class Iterator extends Pointer {\n        public Iterator(Pointer p) { super(p); }\n        public Iterator() { }\n\n        public native @Name(\"operator ++\") @ByRef Iterator increment();\n        public native @Name(\"operator ==\") boolean equals(@ByRef Iterator it);\n");
                                if (containerType.arguments.length > 1 && indexType != null) {
                                    str = "        public native @Name(\"operator *()." + keyVariable + "\") @MemberGetter " + indexType.annotations + indexType.javaName + " first();\n        public native @Name(\"operator *()." + valueVariable + "\") @MemberGetter " + valueType.annotations + valueType.javaName + " second();\n";
                                } else {
                                    str = "        public native @Name(\"operator *\") " + valueType.annotations + valueType.javaName + " get();\n";
                                }
                                decl.text = sbAppend.append(str).append("    }\n").toString();
                                if (this.infoMap.getFirst(containerType.cppName + "::" + iteratorType) == null) {
                                    this.infoMap.put(new Info(containerType.cppName + "::" + iteratorType).pointerTypes(containerType.javaName + ".Iterator"));
                                }
                            }
                            if (resizable) {
                                valueType.javaName = removeAnnotations(valueType.javaName);
                                decl.text += "\n    public " + valueType.javaName + arrayBrackets + "[] get() {\n";
                                String indent = "        ";
                                String indices3 = HttpUrl.FRAGMENT_ENCODE_SET;
                                String args = HttpUrl.FRAGMENT_ENCODE_SET;
                                String brackets2 = arrayBrackets;
                                String separator4 = HttpUrl.FRAGMENT_ENCODE_SET;
                                int i9 = 0;
                                while (i9 < dim) {
                                    char c = (char) (105 + i9);
                                    decl.text += indent + (i9 == 0 ? valueType.javaName + brackets2 + "[] " : HttpUrl.FRAGMENT_ENCODE_SET) + "array" + indices3 + " = new " + valueType.javaName + "[size(" + args + ") < Integer.MAX_VALUE ? (int)size(" + args + ") : Integer.MAX_VALUE]" + brackets2 + ";\n" + indent + "for (int " + c + " = 0; " + c + " < array" + indices3 + ".length; " + c + "++) {\n";
                                    indent = indent + "    ";
                                    indices3 = indices3 + "[" + c + "]";
                                    args = args + separator4 + c;
                                    brackets2 = brackets2.length() < 2 ? HttpUrl.FRAGMENT_ENCODE_SET : brackets2.substring(2);
                                    separator4 = ", ";
                                    i9++;
                                }
                                decl.text += indent + "array" + indices3 + " = get(" + args + ");\n";
                                for (int i10 = 0; i10 < dim; i10++) {
                                    indent = indent.substring(4);
                                    decl.text += indent + "}\n";
                                }
                                decl.text += "        return array;\n    }\n    @Override public String toString() {\n        return java.util.Arrays." + (dim < 2 ? "toString" : "deepToString") + "(get());\n    }\n";
                            }
                        }
                        if (!constant && ((dim == 0 || (containerType.arguments.length == 1 && indexType != null)) && firstType != null && secondType != null)) {
                            String[] firstNames2 = firstType.javaNames != null ? removeDuplicates(firstType.javaNames) : new String[]{firstType.javaName};
                            String[] secondNames2 = secondType.javaNames != null ? removeDuplicates(secondType.javaNames) : new String[]{secondType.javaName};
                            String brackets3 = arrayBrackets + (dim > 0 ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : HttpUrl.FRAGMENT_ENCODE_SET);
                            int n5 = 0;
                            while (true) {
                                if (n5 >= firstNames2.length && n5 >= secondNames2.length) {
                                    break;
                                }
                                String firstName = firstNames2[Math.min(n5, firstNames2.length - 1)];
                                String secondName = secondNames2[Math.min(n5, secondNames2.length - 1)];
                                decl.text += "\n    public " + containerType.javaName + " put(" + removeAnnotations(firstName) + brackets3 + " firstValue, " + removeAnnotations(secondName) + brackets3 + " secondValue) {\n";
                                String indent2 = "        ";
                                String indices4 = HttpUrl.FRAGMENT_ENCODE_SET;
                                String args2 = HttpUrl.FRAGMENT_ENCODE_SET;
                                String separator5 = HttpUrl.FRAGMENT_ENCODE_SET;
                                for (int i11 = 0; i11 < dim; i11++) {
                                    char c2 = (char) (105 + i11);
                                    decl.text += indent2 + "for (int " + c2 + " = 0; " + c2 + " < firstValue" + indices4 + ".length && " + c2 + " < secondValue" + indices4 + ".length; " + c2 + "++) {\n";
                                    indent2 = indent2 + "    ";
                                    indices4 = indices4 + "[" + c2 + "]";
                                    args2 = args2 + separator5 + c2;
                                    separator5 = ", ";
                                }
                                decl.text += indent2 + "first(" + args2 + separator5 + "firstValue" + indices4 + ");\n" + indent2 + "second(" + args2 + separator5 + "secondValue" + indices4 + ");\n";
                                for (int i12 = 0; i12 < dim; i12++) {
                                    indent2 = indent2.substring(4);
                                    decl.text += indent2 + "}\n";
                                }
                                decl.text += "        return this;\n    }\n";
                                n5++;
                            }
                        } else if (resizable && firstType == null && secondType == null) {
                            boolean first = true;
                            for (String str2 : valueType.javaNames != null ? removeDuplicates(valueType.javaNames) : new String[]{valueType.javaName}) {
                                String javaName3 = removeAnnotations(str2);
                                decl.text += "\n";
                                if (dim < 2) {
                                    if (first) {
                                        decl.text += "    public " + javaName3 + " pop_back() {\n        long size = size();\n        " + javaName3 + " value = get(size - 1);\n        resize(size - 1);\n        return value;\n    }\n";
                                    }
                                    decl.text += "    public " + containerType.javaName + " push_back(" + javaName3 + " value) {\n        long size = size();\n        resize(size + 1);\n        return put(size, value);\n    }\n    public " + containerType.javaName + " put(" + javaName3 + " value) {\n        if (size() != 1) { resize(1); }\n        return put(0, value);\n    }\n";
                                }
                                decl.text += "    public " + containerType.javaName + " put(" + desugarVarargs(javaName3) + arrayBrackets + " ... array) {\n";
                                String indent3 = "        ";
                                String indices5 = HttpUrl.FRAGMENT_ENCODE_SET;
                                String args3 = HttpUrl.FRAGMENT_ENCODE_SET;
                                String separator6 = HttpUrl.FRAGMENT_ENCODE_SET;
                                for (int i13 = 0; i13 < dim; i13++) {
                                    char c3 = (char) (105 + i13);
                                    decl.text += indent3 + "if (size(" + args3 + ") != array" + indices5 + ".length) { resize(" + args3 + separator6 + "array" + indices5 + ".length); }\n" + indent3 + "for (int " + c3 + " = 0; " + c3 + " < array" + indices5 + ".length; " + c3 + "++) {\n";
                                    indent3 = indent3 + "    ";
                                    indices5 = indices5 + "[" + c3 + "]";
                                    args3 = args3 + separator6 + c3;
                                    separator6 = ", ";
                                }
                                decl.text += indent3 + "put(" + args3 + separator6 + "array" + indices5 + ");\n";
                                for (int i14 = 0; i14 < dim; i14++) {
                                    indent3 = indent3.substring(4);
                                    decl.text += indent3 + "}\n";
                                }
                                decl.text += "        return this;\n    }\n";
                                first = false;
                            }
                        }
                        if (function && decl.declarator != null) {
                            Declarator dcl2 = decl.declarator.definition.declarator;
                            decl.text += "    public native @Name(\"operator =\") @ByRef " + containerType.javaName + " put(@ByRef " + valueType.javaName + " value);\n    public native @Name(\"operator ()\") " + dcl2.type.annotations + dcl2.type.javaName + " call" + dcl2.parameters.list + ";\n";
                        }
                        if (info != null && info.javaText != null) {
                            declList.spacing = "\n    ";
                            decl.text += declList.rescan(info.javaText) + "\n";
                            declList.spacing = null;
                        }
                        decl.text += "}\n";
                        declList.add(decl);
                    }
                }
            }
        }
    }

    TemplateMap template(Context context) throws ParserException {
        if (!this.tokens.get().match(Token.TEMPLATE)) {
            return null;
        }
        TemplateMap map = new TemplateMap(context.templateMap);
        this.tokens.next().expect('<');
        Token next = this.tokens.next();
        while (true) {
            Token token = next;
            if (token.match(Token.EOF)) {
                break;
            }
            if (token.match(Token.CLASS, Token.TYPENAME)) {
                Token t = this.tokens.next();
                if (t.match("...")) {
                    map.variadic = true;
                    t = this.tokens.next();
                }
                if (t.match(5)) {
                    String key = t.value;
                    map.put(key, map.get(key));
                    token = this.tokens.next();
                } else {
                    map.put("typename arg" + map.size(), null);
                }
            } else if (token.match(5)) {
                Type type = type(context);
                Token t2 = this.tokens.get();
                if (t2.match(5)) {
                    String key2 = t2.value;
                    map.put(key2, map.get(key2));
                    token = this.tokens.next();
                } else if (type != null) {
                    String key3 = type.cppName;
                    map.put(key3, map.get(key3));
                }
            }
            if (!token.match(',', '>')) {
                int count = 0;
                Token next2 = this.tokens.get();
                while (true) {
                    token = next2;
                    if (token.match(Token.EOF) || (count == 0 && token.match(',', '>'))) {
                        break;
                    }
                    if (token.match('<', '(')) {
                        count++;
                    } else if (token.match('>', ')')) {
                        count--;
                    }
                    next2 = this.tokens.next();
                }
            }
            if (token.expect(',', '>').match('>')) {
                if (!this.tokens.next().match(Token.TEMPLATE)) {
                    break;
                }
                this.tokens.next().expect('<');
            }
            next = this.tokens.next();
        }
        return map;
    }

    Type[] templateArguments(Context context) throws ParserException {
        Parameters p;
        if (!this.tokens.get().match('<')) {
            return null;
        }
        List<Type> arguments = new ArrayList<>();
        Token next = this.tokens.next();
        while (true) {
            Token token = next;
            if (token.match(Token.EOF) || token.match('>')) {
                break;
            }
            Type type = type(context);
            arguments.add(type);
            Token token2 = this.tokens.get();
            if (token2.match('(') && (p = parameters(context, 0, false)) != null) {
                type.cppName += "(";
                String separator = HttpUrl.FRAGMENT_ENCODE_SET;
                for (Declarator d : p.declarators) {
                    if (d != null) {
                        String s = d.type.cppName;
                        if (d.type.constValue && !s.startsWith("const ")) {
                            s = "const " + s;
                        }
                        for (int i = 0; i < d.indirections; i++) {
                            s = s + "*";
                        }
                        if (d.reference) {
                            s = s + "&";
                        }
                        if (d.rvalue) {
                            s = s + "&&";
                        }
                        if (d.type.constPointer && !s.endsWith(" const")) {
                            s = s + " const";
                        }
                        type.cppName += separator + s;
                        separator = ",";
                    }
                }
                type.cppName += ")";
                token2 = this.tokens.get();
                if (token2.match('<')) {
                    this.tokens.next();
                    token2 = this.tokens.get();
                }
            }
            if (!token2.match(',', '>') && type != null) {
                int count = 0;
                Token next2 = this.tokens.get();
                while (true) {
                    token2 = next2;
                    if (token2.match(Token.EOF) || (count == 0 && token2.match(',', '>'))) {
                        break;
                    }
                    if (token2.match('<', '(')) {
                        count++;
                    } else if (token2.match('>', ')')) {
                        count--;
                        if (this.tokens.get(1).match('<')) {
                            this.tokens.next();
                        }
                    }
                    for (int i2 = 0; i2 < type.indirections; i2++) {
                        type.cppName += "*";
                    }
                    type.indirections = 0;
                    type.cppName += token2;
                    if (token2.match(Token.CONST, Token.__CONST)) {
                        type.cppName += " ";
                    }
                    next2 = this.tokens.next();
                }
                if (type.cppName.endsWith("*")) {
                    type.javaName = "PointerPointer";
                    type.annotations += "@Cast(\"" + type.cppName + "*\") ";
                }
            }
            if (token2.expect(',', '>').match('>')) {
                break;
            }
            next = this.tokens.next();
        }
        return (Type[]) arguments.toArray(new Type[0]);
    }

    private String operator(Context context) throws ParserException {
        String res = this.tokens.get().toString();
        int lenFirstToken = res.length();
        String s = HttpUrl.FRAGMENT_ENCODE_SET;
        this.tokens.next();
        int backIndex = this.tokens.index;
        Token next = this.tokens.get();
        while (true) {
            Token token = next;
            if (token.match('(', ';', Token.EOF)) {
                break;
            }
            s = s + token;
            next = this.tokens.next();
        }
        String s2 = Templates.strip(s);
        this.tokens.index = backIndex;
        Token next2 = this.tokens.get();
        while (true) {
            Token token2 = next2;
            if (s2.length() > res.length() - lenFirstToken) {
                res = res + token2;
                next2 = this.tokens.next();
            } else {
                return res;
            }
        }
    }

    Type type(Context context) throws ParserException {
        return type(context, false);
    }

    Type type(Context context, boolean definition) throws ParserException {
        String str;
        Type type = new Type();
        List<Attribute> attributes = new ArrayList<>();
        Token token = this.tokens.get();
        while (true) {
            Token token2 = token;
            if (token2.match(Token.EOF)) {
                break;
            }
            if (token2.match("::")) {
                Info info = this.infoMap.getFirst(type.cppName, false);
                if (info != null && info.pointerTypes != null && info.pointerTypes.length > 0 && !type.cppName.contains("::") && token2.spacing.length() > 0) {
                    break;
                }
                type.cppName += token2;
                this.tokens.next();
            } else {
                if (token2.match(Token.DECLTYPE)) {
                    type.cppName += token2.toString() + this.tokens.next().expect('(');
                    int count = 1;
                    Token next = this.tokens.next();
                    while (true) {
                        Token token3 = next;
                        if (token3.match(Token.EOF)) {
                            break;
                        }
                        if (token3.match('(')) {
                            count++;
                        } else if (token3.match(')')) {
                            count--;
                        }
                        type.cppName += token3;
                        if (count == 0) {
                            break;
                        }
                        next = this.tokens.next();
                    }
                    this.tokens.next();
                    break;
                }
                if (!token2.match('<')) {
                    if (token2.match(Token.CONST, Token.__CONST, Token.CONSTEXPR)) {
                        String simpleName = Templates.strip(type.cppName);
                        if (!simpleName.trim().contains(" ") || type.simple) {
                            type.constValue = true;
                        } else {
                            type.constPointer = true;
                        }
                        if (token2.match(Token.CONSTEXPR)) {
                            type.constExpr = true;
                        }
                    } else {
                        if (token2.match('*')) {
                            type.indirections++;
                            this.tokens.next();
                            break;
                        }
                        if (token2.match('&')) {
                            type.reference = true;
                            this.tokens.next();
                            break;
                        }
                        if (token2.match("&&")) {
                            type.rvalue = true;
                            this.tokens.next();
                            break;
                        }
                        if (token2.match('~')) {
                            type.cppName += "~";
                            type.destructor = true;
                        } else if (token2.match(Token.STATIC)) {
                            type.staticMember = true;
                        } else if (token2.match(Token.OPERATOR)) {
                            if (type.cppName.length() == 0) {
                                type.operator = true;
                                this.tokens.next();
                            } else {
                                if (!type.cppName.endsWith("::")) {
                                    break;
                                }
                                type.operator = true;
                                this.tokens.next();
                                type.cppName += operator(context);
                            }
                        } else if (token2.match(Token.USING)) {
                            type.using = true;
                        } else if (token2.match(Token.FRIEND)) {
                            type.friend = true;
                        } else if (token2.match(Token.TYPEDEF)) {
                            type.typedef = true;
                        } else if (token2.match(Token.VIRTUAL)) {
                            type.virtual = true;
                        } else if (token2.match(Token.ENUM, Token.EXPLICIT, Token.EXTERN, Token.INLINE, Token.CLASS, Token.FINAL, Token.INTERFACE, Token.__INTERFACE, Token.MUTABLE, Token.NAMESPACE, Token.STRUCT, Token.UNION, Token.TYPENAME, Token.REGISTER, Token.THREAD_LOCAL, Token.VOLATILE)) {
                            this.tokens.next();
                        } else if (token2.match(this.infoMap.getFirst("basic/types").cppTypes) && !this.tokens.get(1).match('<') && (type.cppName.length() == 0 || type.simple)) {
                            type.cppName += token2.value + " ";
                            type.simple = true;
                        } else if (token2.match(5, "[[")) {
                            int backIndex = this.tokens.index;
                            Attribute attr = attribute();
                            if (attr != null && (attr.annotation || token2.match("[["))) {
                                type.annotations += attr.javaName;
                                attributes.add(attr);
                            } else {
                                this.tokens.index = backIndex;
                                if (type.cppName.length() == 0 || type.cppName.endsWith("::") || type.cppName.endsWith("~")) {
                                    type.cppName += token2.value;
                                } else if (type.cppName.endsWith("::template")) {
                                    type.cppName += " " + token2.value;
                                } else {
                                    Info info2 = this.infoMap.getFirst(this.tokens.get(1).value);
                                    if ((info2 != null && info2.annotations != null) || !this.tokens.get(1).match('*', '&', 5, Token.CONST, Token.__CONST, Token.CONSTEXPR, Token.FINAL)) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            if (!token2.match('}')) {
                                break;
                            }
                            type.anonymous = true;
                            this.tokens.next();
                            break;
                        }
                    }
                } else {
                    type.arguments = templateArguments(context);
                    type.cppName += "<";
                    String separator = HttpUrl.FRAGMENT_ENCODE_SET;
                    for (Type t : type.arguments) {
                        if (t != null) {
                            type.cppName += separator;
                            Info info3 = this.infoMap.getFirst(t.cppName);
                            String s = (info3 == null || info3.cppTypes == null || info3.cppTypes.length <= 0) ? t.cppName : info3.cppTypes[0];
                            if (t.constValue && !s.startsWith("const ")) {
                                s = "const " + s;
                            }
                            int n = s.indexOf(40);
                            for (int i = 0; i < t.indirections; i++) {
                                if (n >= 0) {
                                    str = s.substring(0, n) + "*" + s.substring(n);
                                } else {
                                    str = s + "*";
                                }
                                s = str;
                            }
                            if (t.reference) {
                                if (n >= 0) {
                                    s = s.substring(0, n) + "&" + s.substring(n);
                                } else {
                                    s = s + "&";
                                }
                            }
                            if (t.rvalue) {
                                if (n >= 0) {
                                    s = s.substring(0, n) + "&&" + s.substring(n);
                                } else {
                                    s = s + "&&";
                                }
                            }
                            if (t.constPointer && !s.endsWith(" const")) {
                                s = s + " const";
                            }
                            type.cppName += s;
                            separator = ",";
                        }
                    }
                    type.cppName += (type.cppName.endsWith(">") ? " >" : ">");
                }
                this.tokens.next();
            }
            token = this.tokens.get();
        }
        if (attributes.size() > 0) {
            type.attributes = (Attribute[]) attributes.toArray(new Attribute[0]);
        }
        type.cppName = type.cppName.trim();
        if (this.tokens.get().match("...")) {
            this.tokens.next();
            boolean paren = this.tokens.get().match('(');
            if (paren) {
                this.tokens.next();
            }
            if (this.tokens.get().match(5)) {
                this.tokens.next();
            }
            if (paren && this.tokens.get().match(')')) {
                this.tokens.next();
                return null;
            }
            return null;
        }
        if (type.operator) {
            Token next2 = this.tokens.get();
            while (true) {
                Token token4 = next2;
                if (token4.match(Token.EOF, '(', ';')) {
                    break;
                }
                type.cppName += token4;
                next2 = this.tokens.next();
            }
        }
        if (type.cppName.endsWith("*")) {
            type.indirections++;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 1);
        }
        if (type.cppName.endsWith("&")) {
            type.reference = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 1);
        }
        if (type.cppName.endsWith("&&")) {
            type.rvalue = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 2);
        }
        if (context.templateMap != null) {
            List<String> types = Templates.splitNamespace(type.cppName, true);
            String separator2 = HttpUrl.FRAGMENT_ENCODE_SET;
            type.cppName = HttpUrl.FRAGMENT_ENCODE_SET;
            List<Type> arguments = new ArrayList<>();
            int paramsIdx = types.size() - 1;
            for (int i2 = 0; i2 < paramsIdx; i2++) {
                Type t2 = context.templateMap.get(types.get(i2));
                type.cppName += separator2 + (t2 != null ? t2.cppName : types.get(i2));
                if (t2 != null && t2.arguments != null) {
                    arguments.addAll(Arrays.asList(t2.arguments));
                }
                separator2 = "::";
            }
            type.cppName += types.get(paramsIdx);
            if (arguments.size() > 0) {
                type.arguments = (Type[]) arguments.toArray(new Type[0]);
            }
        }
        if (type.cppName.startsWith("const ")) {
            type.constValue = true;
            type.cppName = type.cppName.substring(6);
        }
        if (type.cppName.endsWith(" const")) {
            type.constPointer = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 6);
        }
        if (type.cppName.endsWith("*")) {
            type.indirections++;
            if (type.reference) {
                type.constValue = false;
            } else if (type.constValue) {
                type.constValue = false;
                type.constPointer = true;
            }
            type.cppName = type.cppName.substring(0, type.cppName.length() - 1);
        }
        if (type.cppName.endsWith("&")) {
            type.reference = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 1);
        }
        if (type.cppName.endsWith("&&")) {
            type.rvalue = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 2);
        }
        if (type.cppName.endsWith(" const")) {
            type.constValue = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 6);
        }
        Info info4 = null;
        String shortName = type.cppName;
        String[] names = context.qualify(type.cppName);
        if (definition && names.length > 0) {
            String constName = type.constValue ? "const " + names[0] : names[0];
            info4 = this.infoMap.getFirst(type.constPointer ? constName + " const" : constName, false);
            type.cppName = names[0];
        } else {
            String groupName = context.cppName;
            for (String name : names) {
                if (groupName == null || !Templates.strip(groupName).endsWith("::" + shortName) || !name.equals(groupName + "::" + shortName)) {
                    String constName2 = type.constValue ? "const " + name : name;
                    String constName3 = type.constPointer ? constName2 + " const" : constName2;
                    Info first = this.infoMap.getFirst(constName3, false);
                    info4 = first;
                    if (first != null) {
                        type.cppName = name;
                        break;
                    }
                    if (this.infoMap.getFirst(constName3) != null) {
                        type.cppName = name;
                    }
                }
            }
        }
        if (info4 != null && info4.cppTypes != null && info4.cppTypes.length > 0 && !info4.cppTypes[0].equals(type.cppName)) {
            type.cppName = info4.cppTypes[0];
        }
        if (type.cppName.startsWith("const ")) {
            type.constValue = true;
            type.cppName = type.cppName.substring(6);
        }
        if (type.cppName.endsWith(" const")) {
            type.constPointer = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 6);
        }
        if (type.cppName.endsWith("*")) {
            type.indirections++;
            if (type.reference) {
                type.constValue = false;
            }
            type.cppName = type.cppName.substring(0, type.cppName.length() - 1);
        }
        if (type.cppName.endsWith("&")) {
            type.reference = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 1);
        }
        if (type.cppName.endsWith("&&")) {
            type.rvalue = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 2);
        }
        if (type.cppName.endsWith(" const")) {
            type.constValue = true;
            type.cppName = type.cppName.substring(0, type.cppName.length() - 6);
        }
        List<String> typeSplit = Templates.splitNamespace(type.cppName);
        type.javaName = Templates.notExists(type.cppName) ? typeSplit.get(typeSplit.size() - 1) : type.cppName;
        if (info4 != null) {
            if (type.indirections == 0 && !type.reference && info4.valueTypes != null && info4.valueTypes.length > 0) {
                type.javaName = info4.valueTypes[0];
                type.javaNames = info4.valueTypes;
                type.value = true;
            } else if (info4.pointerTypes != null && info4.pointerTypes.length > 0) {
                type.javaName = info4.pointerTypes[0];
                type.javaNames = info4.pointerTypes;
            } else if (info4.javaNames != null && info4.javaNames.length > 0) {
                type.javaName = info4.javaNames[0];
                type.javaNames = info4.javaNames;
            }
        }
        if (type.operator) {
            if (type.constValue && !type.constExpr) {
                type.annotations += "@Const ";
            }
            if (type.indirections == 0 && !type.reference && !type.value) {
                type.annotations += "@ByVal ";
            } else if (type.indirections == 0 && type.reference && !type.value) {
                type.annotations += "@ByRef ";
            }
            if (info4 != null && info4.cast) {
                type.annotations += "@Cast(\"" + type.cppName + (!type.value ? "*" : HttpUrl.FRAGMENT_ENCODE_SET) + "\") ";
            }
            type.annotations = new StringBuilder().append(type.annotations).append("@Name(\"operator ").append((!type.constValue || type.constExpr) ? HttpUrl.FRAGMENT_ENCODE_SET : "const ").append(type.cppName).append(type.indirections > 0 ? "*" : type.reference ? "&" : HttpUrl.FRAGMENT_ENCODE_SET).append("\") ").toString();
        }
        if (info4 != null && info4.annotations != null) {
            for (String str2 : info4.annotations) {
                type.annotations += str2 + " ";
            }
        }
        if (context.cppName != null && type.javaName.length() > 0) {
            String cppName = Templates.strip(type.cppName);
            String groupName2 = Templates.strip(context.cppName);
            List<String> cppNameSplit = Templates.splitNamespace(cppName);
            List<String> groupNameSplit = Templates.splitNamespace(groupName2);
            if (cppNameSplit.size() == 1 && groupNameSplit.size() > 1) {
                groupName2 = groupNameSplit.get(groupNameSplit.size() - 1);
            } else if (cppNameSplit.size() > 1 && groupNameSplit.size() == 1) {
                cppName = cppNameSplit.get(cppNameSplit.size() - 1);
            }
            if (cppName.equals(groupName2)) {
                type.constructor = (type.destructor || type.operator || type.indirections != 0 || type.reference || !this.tokens.get().match('(', ':')) ? false : true;
                if (type.constructor) {
                    type.cppName = context.cppName;
                }
            }
            type.javaName = context.shorten(type.javaName);
        }
        if (info4 != null && info4.upcast) {
            this.upcasts.add(type.javaName);
        }
        return type;
    }

    Declarator declarator(Context context, String defaultName, int infoNumber, boolean useDefaults, int varNumber, boolean arrayAsPointer, boolean pointerAsArray) throws ParserException {
        Token token;
        int length;
        String str;
        String cast;
        boolean typedef = this.tokens.get().match(Token.TYPEDEF);
        boolean using = this.tokens.get().match(Token.USING);
        if (using && defaultName != null) {
            this.tokens.next().expect(5);
            this.tokens.next().expect('=');
            this.tokens.next();
        }
        Declarator dcl = new Declarator();
        Type type = type(context);
        if (type == null) {
            return null;
        }
        boolean typedef2 = typedef | type.typedef;
        int count = 0;
        int number = 0;
        Token next = this.tokens.get();
        while (true) {
            Token token2 = next;
            if (number >= varNumber || token2.match(Token.EOF)) {
                break;
            }
            if (token2.match('(', '[', '{')) {
                count++;
            } else if (token2.match(')', ']', '}')) {
                count--;
            } else if (token2.match("]]")) {
                count -= 2;
            } else if (count > 0) {
                continue;
            } else if (token2.match(',')) {
                number++;
            } else if (token2.match(';')) {
                this.tokens.next();
                return null;
            }
            next = this.tokens.next();
        }
        String precast = null;
        String cast2 = type.cppName;
        if (varNumber == 0 && type.indirections > 0) {
            dcl.indirections += type.indirections;
            for (int i = 0; i < type.indirections; i++) {
                cast2 = cast2 + "*";
            }
        }
        if (type.constValue) {
            cast2 = "const " + cast2;
        }
        if (type.constPointer) {
            dcl.constPointer = true;
        }
        if (varNumber == 0 && type.reference) {
            dcl.reference = true;
            cast2 = cast2 + "&";
        }
        if (varNumber == 0 && type.rvalue) {
            dcl.rvalue = true;
            cast2 = cast2 + "&&";
        }
        Token next2 = this.tokens.get();
        while (true) {
            Token token3 = next2;
            if (token3.match(Token.EOF)) {
                break;
            }
            if (token3.match('*')) {
                dcl.indirections++;
            } else if (token3.match('&')) {
                dcl.reference = true;
            } else if (token3.match("&&")) {
                dcl.rvalue = true;
            } else {
                if (!token3.match(Token.CONST, Token.__CONST, Token.CONSTEXPR)) {
                    break;
                }
                dcl.constPointer = true;
            }
            cast2 = cast2 + token3;
            next2 = this.tokens.next();
        }
        List<Attribute> attributes = new ArrayList<>();
        if (type.attributes != null) {
            attributes.addAll(Arrays.asList(type.attributes));
        }
        int backIndex = this.tokens.index;
        Attribute attribute = attribute();
        while (true) {
            Attribute attr = attribute;
            if (attr == null || !attr.annotation) {
                break;
            }
            type.annotations += attr.javaName;
            attributes.add(attr);
            backIndex = this.tokens.index;
            attribute = attribute();
        }
        Attribute attr2 = null;
        this.tokens.index = backIndex;
        for (Attribute a2 : attributes) {
            if (a2.javaName != null && a2.javaName.contains("@Name ") && a2.arguments.length() > 0 && Character.isJavaIdentifierStart(a2.arguments.charAt(0))) {
                attr2 = a2;
                for (char c : a2.arguments.toCharArray()) {
                    if (!Character.isJavaIdentifierPart(c)) {
                        attr2 = null;
                        break;
                    }
                }
            }
            if (attr2 != null) {
                type.annotations = type.annotations.replace("@Name ", HttpUrl.FRAGMENT_ENCODE_SET);
                break;
            }
        }
        int count2 = 0;
        while (this.tokens.get().match('(') && this.tokens.get(1).match('(')) {
            this.tokens.next();
            count2++;
        }
        int[] dims = new int[256];
        int indirections2 = 0;
        dcl.cppName = HttpUrl.FRAGMENT_ENCODE_SET;
        Info groupInfo = null;
        Declaration definition = new Declaration();
        boolean fieldPointer = false;
        Attribute convention = null;
        for (Attribute a3 : attributes) {
            if (a3.annotation && a3.javaName.length() == 0 && a3.arguments.length() == 0) {
                convention = a3;
            }
        }
        if ((this.tokens.get().match('(') && (!using || this.tokens.get(1).match('*') || (this.tokens.get(2).match("::") && this.tokens.get(3).match('*')))) || (typedef2 && this.tokens.get(1).match('('))) {
            if (this.tokens.get().match('(')) {
                this.tokens.next();
            }
            Token token4 = this.tokens.get();
            while (true) {
                Token token5 = token4;
                if (token5.match(Token.EOF)) {
                    break;
                }
                if (token5.match(Token.CONST, Token.__CONST, Token.CONSTEXPR)) {
                    dcl.constPointer = true;
                } else if (token5.match(5, "::")) {
                    int backIndex2 = this.tokens.index;
                    Attribute attr3 = attribute();
                    if (attr3 != null && attr3.annotation) {
                        type.annotations += attr3.javaName;
                        attributes.add(attr3);
                        convention = attr3;
                    } else {
                        this.tokens.index = backIndex2;
                        dcl.cppName += token5;
                    }
                    token4 = this.tokens.get();
                } else if (token5.match('*')) {
                    indirections2++;
                    if (dcl.cppName.endsWith("::")) {
                        dcl.cppName = dcl.cppName.substring(0, dcl.cppName.length() - 2);
                        for (String name : context.qualify(dcl.cppName)) {
                            Info first = this.infoMap.getFirst(name, false);
                            groupInfo = first;
                            if (first != null) {
                                dcl.cppName = name;
                                break;
                            }
                            if (this.infoMap.getFirst(name) != null) {
                                dcl.cppName = name;
                            }
                        }
                        definition.text += "@Namespace(\"" + dcl.cppName + "\") ";
                    } else if (convention != null || dcl.cppName.length() > 0) {
                        definition.text += "@Convention(\"" + (convention != null ? convention.cppName : dcl.cppName) + "\") ";
                        convention = null;
                    }
                    dcl.cppName = HttpUrl.FRAGMENT_ENCODE_SET;
                } else if (token5.match('[')) {
                    Token n = this.tokens.get(1);
                    try {
                        int i2 = dcl.indices;
                        dcl.indices = i2 + 1;
                        dims[i2] = n.match(1) ? Integer.decode(n.value).intValue() : -1;
                    } catch (NumberFormatException e) {
                        dims[dcl.indices] = -1;
                    }
                } else if (token5.match('(', ')')) {
                    break;
                }
                this.tokens.next();
                token4 = this.tokens.get();
            }
            if (this.tokens.get().match(')')) {
                this.tokens.next();
            }
        } else if (this.tokens.get().match(5, "::")) {
            Token next3 = this.tokens.get();
            while (true) {
                Token token6 = next3;
                if (token6.match(Token.EOF)) {
                    break;
                }
                if (dcl.cppName.length() > 1 && token6.match('*')) {
                    dcl.cppName = dcl.cppName.substring(0, dcl.cppName.length() - 2);
                    for (String name2 : context.qualify(dcl.cppName)) {
                        Info first2 = this.infoMap.getFirst(name2, false);
                        groupInfo = first2;
                        if (first2 != null) {
                            dcl.cppName = name2;
                            break;
                        }
                        if (this.infoMap.getFirst(name2) != null) {
                            dcl.cppName = name2;
                        }
                    }
                    definition.text += "@Namespace(\"" + dcl.cppName + "\") ";
                    Token next4 = this.tokens.get();
                    while (true) {
                        token = next4;
                        if (token.match(Token.EOF) || !token.match('*')) {
                            break;
                        }
                        indirections2++;
                        next4 = this.tokens.next();
                    }
                    dcl.cppName = token.match(5) ? token.toString() : HttpUrl.FRAGMENT_ENCODE_SET;
                    fieldPointer = groupInfo != null;
                } else if (token6.match("::")) {
                    dcl.cppName += token6;
                } else if (token6.match(Token.OPERATOR)) {
                    dcl.operator = true;
                    if (!this.tokens.get(1).match(5) || this.tokens.get(1).match(Token.NEW, Token.DELETE)) {
                        this.tokens.next();
                        dcl.cppName += "operator " + operator(context);
                        break;
                    }
                } else if (token6.match('<')) {
                    Type[] types = templateArguments(context);
                    dcl.cppName += "<";
                    for (int i3 = 0; i3 < types.length; i3++) {
                        if (i3 > 0) {
                            dcl.cppName += ",";
                        }
                        dcl.cppName += types[i3].cppName;
                    }
                    if (dcl.cppName.endsWith(">")) {
                        dcl.cppName += " ";
                    }
                    dcl.cppName += ">";
                } else {
                    if (!token6.match(5) || (dcl.cppName.length() != 0 && !dcl.cppName.endsWith("::"))) {
                        break;
                    }
                    dcl.cppName += token6;
                }
                next3 = this.tokens.next();
            }
        }
        if (dcl.cppName.length() == 0) {
            dcl.cppName = defaultName;
        }
        boolean bracket = false;
        Token next5 = this.tokens.get();
        while (true) {
            Token token7 = next5;
            if (token7.match(Token.EOF)) {
                break;
            }
            if (!bracket && token7.match('[')) {
                bracket = true;
                Token n2 = this.tokens.get(1);
                try {
                    int i4 = dcl.indices;
                    dcl.indices = i4 + 1;
                    dims[i4] = n2.match(1) ? Integer.decode(n2.value).intValue() : -1;
                } catch (NumberFormatException e2) {
                    dims[dcl.indices] = -1;
                }
            } else {
                if (!bracket) {
                    break;
                }
                if (bracket && token7.match(']')) {
                    bracket = false;
                }
            }
            next5 = this.tokens.next();
        }
        while (dcl.indices > 0 && indirections2 > 0) {
            int i5 = dcl.indices;
            dcl.indices = i5 + 1;
            dims[i5] = -1;
            indirections2--;
        }
        if (arrayAsPointer && dcl.indices > 0) {
            dcl.indirections++;
            String dimCast = HttpUrl.FRAGMENT_ENCODE_SET;
            for (int i6 = 1; i6 < dcl.indices; i6++) {
                if (dims[i6] > 0) {
                    dimCast = dimCast + "[" + dims[i6] + "]";
                }
            }
            if (!dimCast.isEmpty()) {
                if (dims[0] != -1) {
                    cast = cast2 + "(* /*[" + dims[0] + "]*/ )";
                } else {
                    cast = cast2 + "(*)";
                }
                cast2 = cast + dimCast;
            } else {
                cast2 = cast2 + "*";
            }
        }
        if (pointerAsArray) {
            if (dcl.indirections > (type.anonymous ? 0 : 1)) {
                int i7 = dcl.indices;
                dcl.indices = i7 + 1;
                dims[i7] = -1;
                dcl.indirections--;
                cast2 = cast2.substring(0, cast2.length() - 1);
            }
        }
        if (this.tokens.get().match(':')) {
            type.annotations += "@NoOffset ";
            this.tokens.next().expect(1, 5);
            this.tokens.next().expect(',', ';');
            if (dcl.cppName == null) {
                dcl.cppName = HttpUrl.FRAGMENT_ENCODE_SET;
            }
        }
        dcl.parameters = parameters(context, infoNumber, useDefaults);
        if (type.cppName.equals("void") && indirections2 == 1 && !typedef2 && this.tokens.get(1).match('(')) {
            this.tokens.next().expect('(');
            this.tokens.next().expect(5);
            type(context);
            indirections2 = 0;
        } else if (indirections2 == 1 && !typedef2 && this.tokens.get(1).match('[')) {
            this.tokens.next().expect('[');
            this.tokens.next().expect(5);
            this.tokens.next().expect(']');
            dcl.indirections++;
            indirections2--;
        }
        int infoLength = 1;
        boolean valueType = false;
        boolean needCast = arrayAsPointer && dcl.indices > 1;
        boolean implicitConst = false;
        Info constInfo = this.infoMap.getFirst("const " + type.cppName, false);
        Info info = (!type.constValue || (dcl.indirections != 0 && (dcl.indirections >= 2 || dcl.reference))) ? this.infoMap.getFirst(type.cppName, false) : constInfo;
        if ((!typedef2 || dcl.parameters != null) && ((constInfo == null || (constInfo.cppTypes != null && constInfo.cppTypes.length > 0)) && (info == null || (info.cppTypes != null && info.cppTypes.length > 0)))) {
            Type type2 = type;
            if (info != null) {
                type2 = new Parser(this, info.cppTypes[0]).type(context);
            }
            List<Info> infoList = this.infoMap.get(type2.cppName);
            for (Info info2 : infoList) {
                if (type2.arguments != null && info2.annotations != null) {
                    type.constPointer = type2.arguments[0].constPointer;
                    type.constValue = type2.arguments[0].constValue;
                    type.simple = type2.arguments[0].simple;
                    type.indirections = type2.arguments[0].indirections;
                    type.reference = type2.arguments[0].reference;
                    type.rvalue = type2.arguments[0].rvalue;
                    type.value = type2.arguments[0].value;
                    type.annotations = type2.arguments[0].annotations;
                    type.cppName = type2.arguments[0].cppName;
                    type.javaName = type2.arguments[0].javaName;
                    dcl.indirections = 1;
                    dcl.reference = false;
                    dcl.rvalue = false;
                    if (context.virtualize) {
                        needCast = true;
                        precast = cast2;
                    }
                    cast2 = type.cppName + "*";
                    if (type.constValue && !cast2.startsWith("const ")) {
                        cast2 = "const " + cast2;
                    }
                    if (type.indirections > 0) {
                        dcl.indirections += type.indirections;
                        for (int i8 = 0; i8 < type.indirections; i8++) {
                            cast2 = cast2 + "*";
                        }
                    }
                    if (type.reference) {
                        dcl.reference = true;
                        cast2 = cast2 + "&";
                    }
                    if (type.rvalue) {
                        dcl.rvalue = true;
                        cast2 = cast2 + "&&";
                    }
                    if (type.constPointer && !cast2.endsWith(" const")) {
                        cast2 = cast2 + " const";
                    }
                    for (String str2 : info2.annotations) {
                        type.annotations += str2 + " ";
                    }
                    info = this.infoMap.getFirst(type.cppName, false);
                    break;
                }
            }
        }
        if ((!using || defaultName != null) && info != null) {
            valueType = (info.enumerate || info.valueTypes != null) && ((type.constValue && dcl.indirections == 0 && dcl.reference) || ((dcl.indirections == 0 && !dcl.reference) || info.pointerTypes == null));
            implicitConst = info.cppNames[0].startsWith("const ") && !info.define;
            if (valueType) {
                length = info.valueTypes != null ? info.valueTypes.length : 1;
            } else {
                length = info.pointerTypes != null ? info.pointerTypes.length : 1;
            }
            infoLength = length;
            dcl.infoNumber = infoNumber < 0 ? 0 : infoNumber % infoLength;
            if (valueType) {
                str = info.valueTypes != null ? info.valueTypes[dcl.infoNumber] : type.javaName;
            } else {
                str = info.pointerTypes != null ? info.pointerTypes[dcl.infoNumber] : type.javaName;
            }
            type.javaName = str;
            type.javaName = context.shorten(type.javaName);
            needCast |= info.cast && !type.cppName.equals(type.javaName);
        }
        if (!valueType || context.virtualize) {
            if (!valueType && dcl.indirections == 0 && !dcl.reference) {
                type.annotations += (dcl.rvalue ? "@ByRef(true) " : "@ByVal ");
            } else if (dcl.indirections == 0 && dcl.reference) {
                if (type.javaName.contains("@ByPtrPtr ")) {
                    type.javaName = type.javaName.replace("@ByPtrPtr ", "@ByPtrRef ");
                } else {
                    type.annotations += "@ByRef ";
                }
            } else if (!type.javaName.contains("@ByPtrRef ") && dcl.indirections == 1 && dcl.reference) {
                type.annotations += "@ByPtrRef ";
            } else if (!type.javaName.contains("@ByPtrPtr ") && dcl.indirections == 2 && !dcl.reference && (infoNumber >= 0 || type.javaName.equals("PointerPointer"))) {
                type.annotations += "@ByPtrPtr ";
                needCast |= type.cppName.equals("void");
            } else if (dcl.indirections >= 2) {
                dcl.infoNumber += infoLength;
                needCast = true;
                if (type.javaName.contains("@ByPtrRef ") || dcl.reference) {
                    type.annotations += "@ByRef ";
                } else if (type.javaName.contains("@ByPtrPtr ") || dcl.indirections >= 3) {
                    type.annotations += "@ByPtrPtr ";
                }
                type.javaName = "PointerPointer";
            }
            if (!needCast && !type.javaName.contains("@Cast")) {
                if (type.constValue && !implicitConst) {
                    type.annotations = "@Const " + type.annotations;
                }
                if (type.constPointer) {
                }
            }
        }
        if (needCast || (valueType && dcl.rvalue && !type.annotations.contains("@") && !type.javaName.contains("@"))) {
            if (dcl.indirections == 0 && dcl.reference) {
                cast2 = cast2.replace('&', '*');
            }
            if (!valueType && dcl.indirections == 0 && dcl.rvalue) {
                cast2 = cast2.replace("&&", "*");
            }
            if (valueType && type.constValue && dcl.reference) {
                cast2 = cast2.substring(0, cast2.length() - 1);
            }
            if (type.constValue && !cast2.startsWith("const ")) {
                cast2 = "const " + cast2;
            }
            if (precast != null) {
                type.annotations = "@Cast({\"" + cast2 + "\", \"" + precast + "\"}) " + type.annotations;
            } else if (!valueType && dcl.indirections == 0 && !dcl.reference && !dcl.rvalue) {
                type.annotations += "@Cast(\"" + cast2 + "*\") ";
            } else {
                type.annotations = "@Cast(\"" + cast2 + "\") " + type.annotations;
            }
        }
        Info info3 = null;
        dcl.javaName = attr2 != null ? attr2.arguments : dcl.cppName;
        if (defaultName == null) {
            for (String name3 : context.qualify(dcl.cppName)) {
                Info first3 = this.infoMap.getFirst(name3, false);
                info3 = first3;
                if (first3 != null) {
                    dcl.cppName = name3;
                    break;
                }
                if (this.infoMap.getFirst(name3) != null) {
                    dcl.cppName = name3;
                }
            }
        }
        String originalName = fieldPointer ? groupInfo.pointerTypes[0] : dcl.javaName;
        if (attr2 == null && defaultName == null && info3 != null && info3.javaNames != null && info3.javaNames.length > 0 && (dcl.operator || Templates.notExists(info3.cppNames[0]) || dcl.cppName.equals(info3.cppNames[0]))) {
            dcl.javaName = info3.javaNames[0];
        }
        if (info3 != null && info3.annotations != null) {
            for (String s : info3.annotations) {
                if (!type.annotations.contains(s)) {
                    type.annotations += s + " ";
                }
            }
        }
        dcl.type = type;
        dcl.signature = dcl.javaName;
        if (dcl.parameters != null || fieldPointer) {
            if (dcl.parameters != null) {
                dcl.infoNumber = Math.max(dcl.infoNumber, dcl.parameters.infoNumber);
            }
            if (dcl.parameters != null && indirections2 == 0 && !using && !typedef2) {
                dcl.signature += dcl.parameters.signature;
            } else {
                if (convention != null) {
                    definition.text += "@Convention(\"" + convention.cppName + "\") ";
                }
                String cppType = HttpUrl.FRAGMENT_ENCODE_SET;
                if (dcl.type != null) {
                    String s2 = dcl.type.cppName;
                    if (dcl.type.constValue && !s2.startsWith("const ")) {
                        s2 = "const " + s2;
                    }
                    for (int i9 = 0; i9 < dcl.indirections; i9++) {
                        s2 = s2 + "*";
                    }
                    if (dcl.reference) {
                        s2 = s2 + "&";
                    }
                    if (dcl.rvalue) {
                        s2 = s2 + "&&";
                    }
                    if (dcl.type.constPointer && !s2.endsWith(" const")) {
                        s2 = s2 + " const";
                    }
                    cppType = cppType + s2;
                }
                String cppType2 = cppType + " (*)(";
                String separator = HttpUrl.FRAGMENT_ENCODE_SET;
                if (dcl.parameters != null) {
                    for (Declarator d : dcl.parameters.declarators) {
                        if (d != null) {
                            String s3 = d.type.cppName;
                            if (d.type.constValue && !s3.startsWith("const ")) {
                                s3 = "const " + s3;
                            }
                            for (int i10 = 0; i10 < d.indirections; i10++) {
                                s3 = s3 + "*";
                            }
                            if (d.reference) {
                                s3 = s3 + "&";
                            }
                            if (d.rvalue) {
                                s3 = s3 + "&&";
                            }
                            if (d.type.constPointer && !s3.endsWith(" const")) {
                                s3 = s3 + " const";
                            }
                            cppType2 = cppType2 + separator + s3;
                            separator = ", ";
                        }
                    }
                }
                String cppType3 = cppType2 + ")";
                Info info4 = this.infoMap.getFirst(cppType3);
                if (info4 == null) {
                    info4 = this.infoMap.getFirst(dcl.cppName);
                }
                String functionType = null;
                if (originalName != null) {
                    functionType = Character.toUpperCase(originalName.charAt(0)) + originalName.substring(1);
                }
                if (info4 != null && info4.pointerTypes != null && info4.pointerTypes.length > 0) {
                    functionType = info4.pointerTypes[infoNumber < 0 ? 0 : infoNumber % info4.pointerTypes.length];
                } else if (typedef2 && originalName != null && originalName.length() > 0 && originalName != defaultName) {
                    functionType = originalName;
                } else if (dcl.parameters != null && dcl.parameters.signature.length() > 0) {
                    functionType = functionType + dcl.parameters.signature;
                } else if (!type.javaName.equals("void")) {
                    String s4 = type.javaName.trim();
                    int n3 = s4.lastIndexOf(32);
                    if (n3 > 0) {
                        s4 = s4.substring(n3 + 1);
                    }
                    functionType = Character.toUpperCase(s4.charAt(0)) + s4.substring(1) + "_" + functionType;
                }
                if (info4 != null && info4.annotations != null) {
                    for (String str3 : info4.annotations) {
                        definition.text += str3 + " ";
                    }
                }
                if (functionType == null) {
                    functionType = "null";
                }
                String functionType2 = removeAnnotations(functionType);
                if (!functionType2.equals("Pointer") && !functionType2.equals("long")) {
                    definition.type = new Type(functionType2);
                    for (Info info5 : this.infoMap.get("function/pointers")) {
                        if (info5 != null && info5.annotations != null) {
                            for (String str4 : info5.annotations) {
                                definition.text += str4 + " ";
                            }
                        }
                    }
                    definition.text += (this.tokens.get().match(Token.CONST, Token.__CONST, Token.CONSTEXPR) ? "@Const " : HttpUrl.FRAGMENT_ENCODE_SET) + "public static class " + functionType2 + " extends FunctionPointer {\n    static { Loader.load(); }\n    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public    " + functionType2 + "(Pointer p) { super(p); }\n" + (groupInfo != null ? HttpUrl.FRAGMENT_ENCODE_SET : "    protected " + functionType2 + "() { allocate(); }\n    private native void allocate();\n");
                    if (fieldPointer) {
                        definition.text += "    public native " + type.annotations + type.javaName + " get(" + groupInfo.pointerTypes[0] + " o);\n    public native " + functionType2 + " put(" + groupInfo.pointerTypes[0] + " o, " + type.annotations + type.javaName + " v);\n}\n";
                    } else {
                        definition.text = new StringBuilder().append(definition.text).append("    public native ").append(type.annotations).append(type.javaName).append(" call").append(groupInfo != null ? "(" + groupInfo.pointerTypes[0] + " o" + (dcl.parameters.list.charAt(1) == ')' ? ")" : ", " + dcl.parameters.list.substring(1)) : dcl.parameters.list).append(";\n}\n").toString();
                    }
                }
                definition.signature = functionType2;
                definition.declarator = new Declarator();
                definition.declarator.type = new Type(type.javaName);
                definition.declarator.parameters = dcl.parameters;
                if (info4 != null && info4.javaText != null) {
                    String str5 = info4.javaText;
                    definition.text = str5;
                    definition.signature = str5;
                    definition.declarator = null;
                    definition.custom = !info4.define;
                }
                if (info4 == null || !info4.skip) {
                    dcl.definition = definition;
                }
                dcl.indirections = indirections2;
                if (pointerAsArray && dcl.indirections > 1) {
                    int i11 = dcl.indices;
                    dcl.indices = i11 + 1;
                    dims[i11] = -1;
                    dcl.indirections--;
                }
                if (!fieldPointer) {
                    dcl.parameters = null;
                }
                if (dcl.indirections > 1) {
                    int n4 = cppType3.indexOf(40);
                    type.annotations = "@Cast(\"" + cppType3.substring(0, n4 + 1) + "*" + cppType3.substring(n4 + 1) + "\") ";
                    type.javaName = "PointerPointer";
                } else {
                    type.annotations = (info4 == null || !info4.cast) ? dcl.constPointer ? "@Const " : HttpUrl.FRAGMENT_ENCODE_SET : "@Cast(\"" + cppType3 + "\") ";
                    type.javaName = functionType2;
                }
            }
        }
        if (dcl.cppName != null) {
            String localName = dcl.cppName;
            if (context.namespace != null && localName.startsWith(context.namespace + "::")) {
                localName = dcl.cppName.substring(context.namespace.length() + 2);
            }
            String simpleName = Templates.strip(localName);
            if (dcl.type.friend) {
                localName = simpleName;
            }
            if (!localName.equals(dcl.javaName) && (!simpleName.contains("::") || context.javaName == null)) {
                type.annotations += "@Name(\"" + localName + "\") ";
            }
        }
        while (this.tokens.get().match(')') && count2 > 0) {
            this.tokens.next();
            count2--;
        }
        return dcl;
    }

    String commentDoc(String s, int startIndex) {
        if (startIndex < 0 || startIndex > s.length()) {
            return s;
        }
        int index = s.indexOf("/**", startIndex);
        StringBuilder sb = new StringBuilder(s);
        while (index < sb.length()) {
            char c = sb.charAt(index);
            String ss = sb.substring(index + 1);
            if (c == '`' && ss.startsWith("``") && sb.length() - index > 3) {
                sb.replace(index, index + 3, "<pre>{@code" + (Character.isWhitespace(sb.charAt(index + 3)) ? HttpUrl.FRAGMENT_ENCODE_SET : " "));
                index = sb.indexOf("```", index);
                if (index < 0) {
                    break;
                }
                sb.replace(index, index + 3, "}</pre>");
                index++;
            } else if (c == '`') {
                sb.replace(index, index + 1, "{@code ");
                index = sb.indexOf("`", index);
                if (index < 0) {
                    break;
                }
                sb.replace(index, index + 1, "}");
                index++;
            } else if ((c == '\\' || c == '@') && ss.startsWith("code")) {
                sb.replace(index, index + 5, "<pre>{@code" + (Character.isWhitespace(sb.charAt(index + 5)) ? HttpUrl.FRAGMENT_ENCODE_SET : " "));
                index = sb.indexOf(c + "endcode", index);
                if (index < 0) {
                    break;
                }
                sb.replace(index, index + 8, "}</pre>");
                index++;
            } else if ((c == '\\' || c == '@') && ss.startsWith("verbatim")) {
                sb.replace(index, index + 9, "<pre>{@literal" + (Character.isWhitespace(sb.charAt(index + 9)) ? HttpUrl.FRAGMENT_ENCODE_SET : " "));
                index = sb.indexOf(c + "endverbatim", index);
                if (index < 0) {
                    break;
                }
                sb.replace(index, index + 12, "}</pre>");
                index++;
            } else {
                if (c == '\n' && ss.length() > 0 && ss.charAt(0) == '\n') {
                    int n = 0;
                    while (n < ss.length() && ss.charAt(n) == '\n') {
                        n++;
                    }
                    String indent = HttpUrl.FRAGMENT_ENCODE_SET;
                    while (n < ss.length() && Character.isWhitespace(ss.charAt(n))) {
                        indent = indent + ss.charAt(n);
                        n++;
                    }
                    sb.insert(index + 1, indent + "<p>");
                } else if (c == '\\' || c == '@') {
                    boolean tagFound = false;
                    for (DocTag tag : DocTag.docTags) {
                        Matcher matcher = tag.pattern.matcher(ss);
                        if (matcher.lookingAt()) {
                            StringBuffer sbuf = new StringBuffer();
                            matcher.appendReplacement(sbuf, tag.replacement);
                            if (sbuf.charAt(0) == '@' && !Character.isWhitespace(sb.charAt(index + matcher.end() + 1))) {
                                sbuf.append(' ');
                            }
                            sb.replace(index + matcher.start(), index + 1 + matcher.end(), sbuf.toString());
                            index += sbuf.length() - 1;
                            tagFound = true;
                            break;
                        }
                    }
                    if (!tagFound) {
                        sb.setCharAt(index, '\\');
                    }
                } else if (c == '*' && ss.charAt(0) == '/') {
                    index = sb.indexOf("/**", index);
                    if (index < 0) {
                        break;
                    }
                }
                index++;
            }
        }
        return sb.toString();
    }

    String commentBefore() {
        String comment = HttpUrl.FRAGMENT_ENCODE_SET;
        this.tokens.raw = true;
        while (this.tokens.index > 0 && this.tokens.get(-1).match(4)) {
            this.tokens.index--;
        }
        boolean closeComment = false;
        int startDoc = -1;
        Token next = this.tokens.get();
        while (true) {
            Token token = next;
            if (!token.match(4)) {
                break;
            }
            String s = token.value;
            if (s.startsWith("/**") || s.startsWith("/*!") || s.startsWith("///") || s.startsWith("//!")) {
                if (s.startsWith("//") && s.contains("*/") && startDoc >= 0) {
                    s = s.replace("*/", "* /");
                }
                if (s.length() <= 3 || s.charAt(3) != '<') {
                    if (s.length() >= 3 && ((s.startsWith("///") || s.startsWith("//!")) && !s.startsWith("////") && !s.startsWith("///*"))) {
                        String lastComment = comment.trim();
                        int iIndexOf = lastComment.indexOf(10);
                        while (true) {
                            int n2 = iIndexOf;
                            if (lastComment.startsWith("/*") || n2 <= 0) {
                                break;
                            }
                            lastComment = n2 + 1 < lastComment.length() ? lastComment.substring(n2 + 1).trim() : HttpUrl.FRAGMENT_ENCODE_SET;
                            iIndexOf = lastComment.indexOf(10);
                        }
                        s = ((comment.length() == 0 || comment.contains("*/") || !lastComment.startsWith("/*")) ? "/**" : " * ") + s.substring(3);
                        closeComment = true;
                    } else if (s.length() > 3 && !s.startsWith("///")) {
                        s = "/**" + s.substring(3);
                    }
                }
                next = this.tokens.next();
            } else if (closeComment && !comment.endsWith("*/")) {
                closeComment = false;
                comment = comment + " */";
            }
            if (startDoc < 0 && s.startsWith("/**")) {
                startDoc = comment.length();
            }
            comment = comment + token.spacing + s;
            if (startDoc >= 0 && comment.endsWith("*/")) {
                comment = commentDoc(comment, startDoc);
                startDoc = -1;
            }
            next = this.tokens.next();
        }
        if (closeComment && !comment.endsWith("*/")) {
            comment = comment + " */";
        }
        this.tokens.raw = false;
        return commentDoc(comment, startDoc);
    }

    String commentAfter() {
        String comment = HttpUrl.FRAGMENT_ENCODE_SET;
        this.tokens.raw = true;
        while (this.tokens.index > 0 && this.tokens.get(-1).match(4)) {
            this.tokens.index--;
        }
        boolean closeComment = false;
        int startDoc = -1;
        Token next = this.tokens.get();
        while (true) {
            Token token = next;
            if (!token.match(4)) {
                break;
            }
            String s = token.value;
            String spacing = token.spacing;
            int n = spacing.lastIndexOf(10) + 1;
            if ((s.startsWith("/**") || s.startsWith("/*!") || s.startsWith("///") || s.startsWith("//!")) && (s.length() <= 3 || s.charAt(3) == '<')) {
                if (s.length() > 4 && (s.startsWith("///") || s.startsWith("//!"))) {
                    String lastComment = comment.trim();
                    int iIndexOf = lastComment.indexOf(10);
                    while (true) {
                        int n2 = iIndexOf;
                        if (lastComment.startsWith("/*") || n2 <= 0) {
                            break;
                        }
                        lastComment = n2 + 1 < lastComment.length() ? lastComment.substring(n2 + 1).trim() : HttpUrl.FRAGMENT_ENCODE_SET;
                        iIndexOf = lastComment.indexOf(10);
                    }
                    s = ((comment.length() == 0 || comment.contains("*/") || !lastComment.startsWith("/*")) ? "/**" : " * ") + s.substring(4);
                    closeComment = true;
                } else if (s.length() > 4) {
                    s = "/**" + s.substring(4);
                }
                if (startDoc < 0 && s.startsWith("/**")) {
                    startDoc = comment.length();
                }
                comment = comment + spacing.substring(0, n) + s;
                if (startDoc >= 0 && comment.endsWith("*/")) {
                    comment = commentDoc(comment, startDoc);
                    startDoc = -1;
                }
            }
            next = this.tokens.next();
        }
        if (closeComment && !comment.endsWith("*/")) {
            comment = comment + " */";
        }
        if (comment.length() > 0) {
            comment = comment + "\n";
        }
        this.tokens.raw = false;
        return commentDoc(comment, startDoc);
    }

    Attribute attribute() {
        return attribute(false);
    }

    Attribute attribute(boolean explicit) {
        boolean brackets = false;
        if (this.tokens.get().match("[[")) {
            brackets = true;
            this.tokens.next();
        } else if (!this.tokens.get().match(5) || this.tokens.get(1).match('<')) {
            return null;
        }
        Attribute attr = new Attribute();
        InfoMap infoMap = this.infoMap;
        String str = this.tokens.get().value;
        attr.cppName = str;
        Info info = infoMap.getFirst(str);
        boolean keyword = attr.cppName.equals("__attribute__") || attr.cppName.equals("alignas");
        boolean z = info != null && info.annotations != null && info.javaNames == null && info.valueTypes == null && info.pointerTypes == null;
        attr.annotation = z;
        if (z) {
            for (String s : info.annotations) {
                attr.javaName += s + " ";
            }
        }
        if (!brackets && explicit && !attr.annotation && !keyword) {
            return null;
        }
        int count = this.tokens.next().match('(') ? 1 : 0;
        if (this.tokens.get().match("]]")) {
            brackets = false;
            this.tokens.next();
        }
        if (!brackets && count == 0) {
            return attr;
        }
        if (keyword) {
            attr.cppName += this.tokens.get().spacing + this.tokens.get();
        }
        Token next = this.tokens.next();
        while (true) {
            Token token = next;
            if (token.match(Token.EOF) || (!brackets && count <= 0)) {
                break;
            }
            if (token.match('(')) {
                count++;
            } else if (token.match(')')) {
                count--;
            } else if (token.match("]]")) {
                brackets = false;
            } else if (info == null || !info.skip) {
                attr.arguments += token.value;
            }
            if (keyword) {
                attr.cppName += token.spacing + token;
            }
            next = this.tokens.next();
        }
        if (keyword) {
            attr.annotation = true;
            Info info2 = this.infoMap.getFirst(attr.cppName);
            if (info2 != null && info2.annotations != null) {
                for (String s2 : info2.annotations) {
                    attr.javaName += s2 + " ";
                }
            }
        }
        return attr;
    }

    String body() throws ParserException {
        String text = HttpUrl.FRAGMENT_ENCODE_SET;
        if (!this.tokens.get().match('{')) {
            return null;
        }
        int count = 1;
        boolean catchBlock = false;
        Token next = this.tokens.next();
        while (true) {
            Token token = next;
            if (token.match(Token.EOF) || count <= 0) {
                break;
            }
            while (this.tokens.get().match('#')) {
                macro(null, null);
                token = this.tokens.get();
            }
            if (token.match('{')) {
                if (catchBlock) {
                    catchBlock = false;
                } else {
                    count++;
                }
            } else if (token.match('}')) {
                count--;
            }
            if (count == 0 && this.tokens.get(1).match("catch")) {
                count++;
                catchBlock = true;
            }
            if (count > 0) {
                text = text + token.spacing + token;
            }
            next = this.tokens.next();
        }
        return text;
    }

    Parameters parameters(Context context, int infoNumber, boolean useDefaults) throws ParserException {
        int backIndex = this.tokens.index;
        if (!this.tokens.get().match('(')) {
            return null;
        }
        int count = 0;
        Parameters params = new Parameters();
        List<Declarator> dcls = new ArrayList<>();
        params.list = "(";
        params.names = "(";
        int lastVarargs = -1;
        Token next = this.tokens.next();
        while (true) {
            Token token = next;
            if (token.match(Token.EOF)) {
                break;
            }
            if (token.match("...")) {
                token = this.tokens.next();
            }
            String spacing = token.spacing;
            if (token.match(')')) {
                params.list += spacing + ")";
                params.names += ")";
                this.tokens.next();
                break;
            }
            int i = count;
            count++;
            Declarator dcl = declarator(context, "arg" + i, infoNumber, useDefaults, 0, true, false);
            boolean hasDefault = !this.tokens.get().match(',', ')');
            Token defaultToken = null;
            String defaultValue = HttpUrl.FRAGMENT_ENCODE_SET;
            if (dcl != null && hasDefault) {
                defaultToken = this.tokens.get();
                int count2 = 0;
                Token token2 = this.tokens.next();
                token2.spacing = HttpUrl.FRAGMENT_ENCODE_SET;
                while (!token2.match(Token.EOF) && (count2 != 0 || !token2.match(',', ')', '}'))) {
                    if (token2.match('(', '{') || (count2 == 0 && token2.match('<'))) {
                        count2++;
                    } else if (token2.match(')', '}') || (count2 == 1 && token2.match('>'))) {
                        count2--;
                    }
                    String cppName = token2.value;
                    if (context.templateMap != null) {
                        List<String> types = Templates.splitNamespace(cppName, true);
                        String separator = HttpUrl.FRAGMENT_ENCODE_SET;
                        String cppName2 = HttpUrl.FRAGMENT_ENCODE_SET;
                        int paramsIdx = types.size() - 1;
                        for (int i2 = 0; i2 < paramsIdx; i2++) {
                            Type t2 = context.templateMap.get(types.get(i2));
                            cppName2 = cppName2 + separator + (t2 != null ? t2.cppName : types.get(i2));
                            separator = "::";
                        }
                        cppName = cppName2 + types.get(paramsIdx);
                    }
                    for (String name : context.qualify(cppName)) {
                        if (this.infoMap.getFirst(name, false) != null) {
                            cppName = name;
                            break;
                        }
                        if (this.infoMap.getFirst(name) != null) {
                            cppName = name;
                        }
                    }
                    if (token2.match(5)) {
                        while (this.tokens.get(1).equals("::")) {
                            this.tokens.next();
                            Token t = this.tokens.next();
                            cppName = cppName + "::" + t.spacing + t;
                        }
                    }
                    defaultValue = defaultValue + token2.spacing + ((cppName == null || cppName.length() <= 0) ? token2 : cppName);
                    token2 = this.tokens.next();
                }
                for (String name2 : context.qualify(defaultValue)) {
                    if (this.infoMap.getFirst(name2, false) != null) {
                        defaultValue = name2;
                        break;
                    }
                    if (this.infoMap.getFirst(name2) != null) {
                        defaultValue = name2;
                    }
                }
                String s = dcl.type.annotations;
                int n = s.indexOf("@ByVal ");
                if (n < 0) {
                    n = s.indexOf("@ByRef ");
                }
                if (n >= 0) {
                    if (!defaultValue.startsWith(dcl.type.cppName)) {
                        defaultValue = dcl.type.cppName + "(" + defaultValue + ")";
                    }
                    Info info = this.infoMap.getFirst(defaultValue);
                    if (info != null && info.skip) {
                        if (useDefaults) {
                            this.tokens.index = backIndex;
                            return parameters(context, infoNumber, false);
                        }
                    } else {
                        defaultValue = defaultValue.replaceAll("\"", "\\\\\"").replaceAll("\n(\\s*)", "\"\n$1 + \"").replaceAll("\\(\\{\\}\\)", "{}");
                        s = s.substring(0, n + 6) + "(nullValue = \"" + defaultValue + "\")" + s.substring(n + 6);
                    }
                }
                dcl.type.annotations = s;
            }
            if (dcl != null && !dcl.type.javaName.equals("void") && (!hasDefault || !useDefaults)) {
                if (lastVarargs >= 0) {
                    params.list = params.list.substring(0, lastVarargs) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI + params.list.substring(lastVarargs + 3);
                }
                int n2 = params.list.length();
                Info info2 = this.infoMap.getFirst(dcl.javaName);
                String paramName = (info2 == null || info2.javaNames == null || info2.javaNames.length <= 0) ? dcl.javaName : info2.javaNames[0];
                params.infoNumber = Math.max(params.infoNumber, dcl.infoNumber);
                params.list += (count > 1 ? "," : HttpUrl.FRAGMENT_ENCODE_SET) + spacing + dcl.type.annotations + dcl.type.javaName + " " + paramName;
                lastVarargs = params.list.indexOf("...", n2);
                if (hasDefault && !dcl.type.annotations.contains("(nullValue = ")) {
                    params.list += "/*" + defaultToken + defaultValue + "*/";
                }
                params.signature += '_';
                params.signature += dcl.type.signature();
                params.names += (count > 1 ? ", " : HttpUrl.FRAGMENT_ENCODE_SET) + paramName;
                if (this.upcasts.contains(dcl.type.javaName)) {
                    params.names += '.' + upcastMethodName(removeAnnotations(dcl.type.javaName)) + "()";
                }
                if (dcl.javaName.startsWith("arg")) {
                    try {
                        count = Integer.parseInt(dcl.javaName.substring(3)) + 1;
                    } catch (NumberFormatException e) {
                    }
                }
            }
            if (dcl != null && (!hasDefault || !useDefaults)) {
                dcls.add(dcl);
            }
            if (this.tokens.get().expect(',', ')').match(',')) {
                this.tokens.next();
            }
            next = this.tokens.get();
        }
        if (context.templateMap == null && dcls.size() == 1 && (dcls.get(0) == null || dcls.get(0).type == null || dcls.get(0).type.cppName == null || dcls.get(0).type.cppName.length() == 0)) {
            this.tokens.index = backIndex;
            return null;
        }
        params.declarators = (Declarator[]) dcls.toArray(new Declarator[0]);
        return params;
    }

    static String incorporateConstAnnotation(String annotations, int constValueIndex, boolean constValue) {
        int start = annotations.indexOf("@Const");
        int end = annotations.indexOf("@", start + 1);
        if (end == -1) {
            end = annotations.length();
        }
        String prefix = annotations.substring(0, start);
        String constAnnotation = annotations.substring(start, end);
        String suffix = " " + annotations.substring(end);
        Pattern boolPattern = Pattern.compile("(true|false)");
        Matcher matcher = boolPattern.matcher(constAnnotation);
        boolean[] constArray = new boolean[3];
        constArray[0] = true;
        constArray[1] = false;
        constArray[2] = false;
        int index = 0;
        while (matcher.find()) {
            int i = index;
            index++;
            constArray[i] = Boolean.parseBoolean(matcher.group(1));
        }
        constArray[constValueIndex] = constValue;
        String incorporatedConstAnnotation = "@Const({" + constArray[0] + ", " + constArray[1] + ", " + constArray[2] + "})";
        return prefix + incorporatedConstAnnotation + suffix;
    }

    /* JADX WARN: Code duplicated, block: B:579:0x169e  */
    /* JADX WARN: Code duplicated, block: B:583:0x16dc A[LOOP:15: B:581:0x16d2->B:583:0x16dc, LOOP_END] */
    boolean function(Context context, DeclarationList declList) throws ParserException {
        Type type;
        Declarator dcl;
        String comment;
        boolean found;
        Iterator<Declarator> it;
        String str;
        int backIndex = this.tokens.index;
        String spacing = this.tokens.get().spacing;
        String modifiers = "public native ";
        int startIndex = this.tokens.index;
        Type type2 = type(context);
        Parameters params = parameters(context, 0, false);
        Declarator dcl2 = new Declarator();
        Declaration decl = new Declaration();
        if (type2.javaName.length() == 0) {
            this.tokens.index = backIndex;
            return false;
        }
        if (context.javaName == null && !type2.operator && params != null) {
            while (!this.tokens.get().match(':', '{', ';', Token.EOF)) {
                this.tokens.next();
            }
            Token token = this.tokens.get();
            while (!token.match(Token.EOF) && attribute() != null) {
                token = this.tokens.get();
            }
            if (this.tokens.get().match(':')) {
                int count = 0;
                Token next = this.tokens.next();
                while (true) {
                    Token token2 = next;
                    if (token2.match(Token.EOF)) {
                        break;
                    }
                    if (token2.match('(')) {
                        count++;
                    } else if (token2.match(')')) {
                        count--;
                    }
                    if (count == 0 && !token2.match(5, ',', '>') && this.tokens.get(1).match('{')) {
                        this.tokens.next();
                        break;
                    }
                    if (count == 0 && token2.match(';')) {
                        break;
                    }
                    next = this.tokens.next();
                }
            }
            if (this.tokens.get().match("->")) {
                this.tokens.next();
                type(context);
            }
            if (this.tokens.get().match('{')) {
                body();
            } else {
                while (!this.tokens.get().match(';', Token.EOF)) {
                    this.tokens.next();
                }
            }
            decl.text = spacing;
            decl.function = true;
            declList.add(decl);
            return true;
        }
        if ((type2.constructor || type2.destructor || type2.operator) && params != null) {
            dcl2.type = type2;
            dcl2.parameters = params;
            dcl2.cppName = type2.cppName;
            dcl2.javaName = removeAnnotations(type2.javaName);
            if (type2.operator) {
                dcl2.cppName = new StringBuilder().append("operator ").append(dcl2.type.constValue ? "const " : HttpUrl.FRAGMENT_ENCODE_SET).append(dcl2.type.cppName).append(dcl2.type.indirections > 0 ? "*" : dcl2.type.reference ? "&" : HttpUrl.FRAGMENT_ENCODE_SET).toString();
                dcl2.javaName = upcastMethodName(dcl2.javaName);
            }
            dcl2.signature = dcl2.javaName + params.signature;
        } else {
            this.tokens.index = startIndex;
            dcl2 = declarator(context, null, -1, false, 0, false, false);
            type2 = dcl2.type;
        }
        if (dcl2.cppName == null || type2.javaName.length() == 0 || dcl2.parameters == null) {
            this.tokens.index = backIndex;
            return false;
        }
        boolean isQualified = Templates.splitNamespace(dcl2.cppName).size() > 1;
        if (context.namespace != null && !isQualified && !type2.constructor && !type2.destructor) {
            dcl2.cppName = context.namespace + "::" + dcl2.cppName;
        }
        Info info = null;
        Info fullInfo = null;
        String templateArgs = declList.templateMap != null ? declList.templateMap.toString() : HttpUrl.FRAGMENT_ENCODE_SET;
        String fullname = dcl2.cppName;
        if (!fullname.endsWith(">")) {
            fullname = fullname + templateArgs;
        }
        String param1 = HttpUrl.FRAGMENT_ENCODE_SET;
        String param2 = HttpUrl.FRAGMENT_ENCODE_SET;
        if (dcl2.parameters != null) {
            String param3 = "(";
            String param4 = "(";
            String separator = HttpUrl.FRAGMENT_ENCODE_SET;
            for (Declarator d : dcl2.parameters.declarators) {
                if (d != null) {
                    String s = d.type.cppName;
                    String s2 = d.type.cppName;
                    if (d.type.constValue && !s.startsWith("const ")) {
                        s = "const " + s;
                    }
                    if (d.indirections > 0) {
                        for (int i = 0; i < d.indirections; i++) {
                            s = s + "*";
                            s2 = s2 + "*";
                        }
                    }
                    if (d.reference) {
                        s = s + "&";
                        s2 = s2 + "&";
                    }
                    if (d.rvalue) {
                        s = s + "&&";
                        s2 = s2 + "&&";
                    }
                    if (d.type.constPointer && !s.endsWith(" const")) {
                        s = s + " const";
                    }
                    param3 = param3 + separator + s;
                    param4 = param4 + separator + s2;
                    separator = ", ";
                }
            }
            param1 = param3 + ")";
            param2 = param4 + ")";
            fullname = fullname + param1;
            Info first = this.infoMap.getFirst(fullname, false);
            fullInfo = first;
            info = first;
            if (info == null) {
                String cppName = dcl2.cppName;
                if (!cppName.endsWith(">")) {
                    cppName = cppName + templateArgs;
                }
                info = this.infoMap.getFirst(cppName + param2, false);
                if (info == null && !cppName.equals(dcl2.cppName)) {
                    info = this.infoMap.getFirst(dcl2.cppName + param1, false);
                    if (info == null) {
                        info = this.infoMap.getFirst(dcl2.cppName + param2, false);
                    }
                }
            }
        }
        if (info == null) {
            if (type2.constructor) {
                String name = constructorName(dcl2.cppName);
                fullname = name + templateArgs + param1;
                Info first2 = this.infoMap.getFirst(fullname);
                fullInfo = first2;
                info = first2;
                if (info == null) {
                    Info first3 = this.infoMap.getFirst(name + templateArgs + param2);
                    fullInfo = first3;
                    info = first3;
                    if (info == null) {
                        Info first4 = this.infoMap.getFirst(name + templateArgs);
                        fullInfo = first4;
                        info = first4;
                    }
                }
            }
            if (info == null) {
                info = this.infoMap.getFirst(dcl2.cppName + (dcl2.cppName.endsWith(">") ? HttpUrl.FRAGMENT_ENCODE_SET : templateArgs));
            }
            if (!type2.constructor && !type2.destructor && !type2.operator && (context.templateMap == null || context.templateMap.full())) {
                this.infoMap.put(info != null ? new Info(info).cppNames(fullname).javaNames(null) : new Info(fullname));
            }
        }
        String localName = dcl2.cppName;
        if (localName.startsWith(context.namespace + "::")) {
            localName = dcl2.cppName.substring(context.namespace.length() + 2);
        }
        boolean localNamespace = Templates.splitNamespace(localName).size() > 1;
        Info info2 = this.infoMap.getFirst(null);
        boolean friendly = info != null ? info.friendly : info2 != null ? info2.friendly : false;
        if ((type2.friend && !friendly) || this.tokens.get().match("&&") || ((context.javaName == null && localNamespace) || (info != null && info.skip))) {
            while (!this.tokens.get().match(':', '{', ';', Token.EOF)) {
                this.tokens.next();
            }
            Token token3 = this.tokens.get();
            while (!token.match(Token.EOF) && attribute() != null) {
                token3 = this.tokens.get();
            }
            if (this.tokens.get().match(':')) {
                int count2 = 0;
                Token next2 = this.tokens.next();
                while (true) {
                    Token token4 = next2;
                    if (token4.match(Token.EOF)) {
                        break;
                    }
                    if (token4.match('(')) {
                        count2++;
                    } else if (token4.match(')')) {
                        count2--;
                    }
                    if (count2 == 0 && !token4.match(5, ',', '>') && this.tokens.get(1).match('{')) {
                        this.tokens.next();
                        break;
                    }
                    if (count2 == 0 && token4.match(';')) {
                        break;
                    }
                    next2 = this.tokens.next();
                }
            }
            if (this.tokens.get().match("->")) {
                this.tokens.next();
                type(context);
            }
            if (this.tokens.get().match('{')) {
                body();
            } else {
                while (!this.tokens.get().match(';', Token.EOF)) {
                    this.tokens.next();
                }
            }
            decl.text = spacing;
            decl.function = true;
            declList.add(decl);
            return true;
        }
        if (type2.friend) {
            modifiers = "private static native @Namespace ";
        } else if (type2.staticMember || context.javaName == null) {
            modifiers = "public " + (((info == null || !info.objectify) && !context.objectify) ? "static " : HttpUrl.FRAGMENT_ENCODE_SET) + "native ";
            if (this.tokens.isCFile) {
                modifiers = "@NoException " + modifiers;
            }
        }
        Type type3 = functionAfter(context, decl, dcl2, type2);
        Context context2 = new Context(context);
        context2.virtualize = (context2.virtualize && type3.virtual) || !(info == null || !info.virtualize || type3.constructor);
        List<Declarator> prevDcl = new ArrayList<>();
        boolean first5 = true;
        for (int n = -2; n < Integer.MAX_VALUE; n++) {
            Declaration decl2 = new Declaration();
            Declaration extraDecl = null;
            this.tokens.index = startIndex;
            boolean useDefaults = (info == null || !info.skipDefaults) && n % 2 != 0;
            if ((type3.constructor || type3.destructor || type3.operator) && params != null) {
                type = type(context2);
                params = parameters(context2, n / 2, useDefaults);
                dcl = new Declarator();
                dcl.type = type;
                dcl.parameters = params;
                dcl.cppName = type.cppName;
                dcl.javaName = removeAnnotations(type.javaName);
                if (type.operator) {
                    dcl.cppName = new StringBuilder().append("operator ").append(dcl.type.constValue ? "const " : HttpUrl.FRAGMENT_ENCODE_SET).append(dcl.type.cppName).append(dcl.type.indirections > 0 ? "*" : dcl.type.reference ? "&" : HttpUrl.FRAGMENT_ENCODE_SET).toString();
                    dcl.javaName = upcastMethodName(dcl.javaName);
                }
                dcl.signature = dcl.javaName + params.signature;
                Token token5 = this.tokens.get();
                while (!token5.match(Token.EOF)) {
                    Attribute attr = attribute();
                    if (attr != null && attr.annotation) {
                        StringBuilder sb = new StringBuilder();
                        Type type4 = dcl.type;
                        type4.annotations = sb.append(type4.annotations).append(attr.javaName).toString();
                    } else if (attr == null) {
                        break;
                    }
                    token5 = this.tokens.get();
                }
                if (this.tokens.get().match(':')) {
                    int count3 = 0;
                    Token next3 = this.tokens.next();
                    while (true) {
                        Token token6 = next3;
                        if (token6.match(Token.EOF)) {
                            break;
                        }
                        if (token6.match('(')) {
                            count3++;
                        } else if (token6.match(')')) {
                            count3--;
                        }
                        if (count3 == 0 && !token6.match(5, ',', '>') && this.tokens.get(1).match('{')) {
                            this.tokens.next();
                            break;
                        }
                        if (count3 == 0 && token6.match(';')) {
                            break;
                        }
                        next3 = this.tokens.next();
                    }
                }
            } else {
                dcl = declarator(context2, null, n / 2, (info == null || !info.skipDefaults) && n % 2 != 0, 0, false, false);
                type = dcl.type;
                boolean isQualified2 = Templates.splitNamespace(dcl.cppName).size() > 1;
                if (context2.namespace != null && !isQualified2) {
                    dcl.cppName = context2.namespace + "::" + dcl.cppName;
                }
                for (String name2 : context2.qualify(dcl.cppName, param1)) {
                    if (this.infoMap.getFirst(name2, false) != null) {
                        dcl.cppName = name2;
                        break;
                    }
                    if (this.infoMap.getFirst(name2) != null) {
                        dcl.cppName = name2;
                    }
                }
            }
            String localName2 = dcl.cppName;
            if (context2.namespace != null && localName2.startsWith(context2.namespace + "::")) {
                localName2 = dcl.cppName.substring(context2.namespace.length() + 2);
            }
            if (localName2.endsWith(param1)) {
                localName2 = localName2.substring(0, localName2.length() - param1.length());
            }
            if (fullInfo != null && fullInfo.javaNames != null && fullInfo.javaNames.length > 0) {
                dcl.javaName = fullInfo.javaNames[0];
                dcl.signature = dcl.javaName + dcl.parameters.signature;
                String simpleName = Templates.strip(localName2);
                if (!localName2.equals(dcl.javaName) && (!simpleName.contains("::") || context2.javaName == null)) {
                    type.annotations = type.annotations.replaceAll("@Name\\(.*\\) ", HttpUrl.FRAGMENT_ENCODE_SET);
                    type.annotations += "@Name(\"" + localName2 + "\") ";
                }
            }
            type3 = functionAfter(context2, decl2, dcl, type);
            if (this.tokens.get().match('{')) {
                body();
            } else {
                if (this.tokens.get().match('=')) {
                    Token token7 = this.tokens.next().expect("0", Token.DELETE, Token.DEFAULT);
                    if (token7.match("0")) {
                        decl2.abstractMember = true;
                    } else if (token7.match(Token.DELETE)) {
                        decl2.text = spacing;
                        declList.add(decl2);
                        return true;
                    }
                    this.tokens.next().expect(';');
                }
                this.tokens.next();
            }
            if (type3.friend && friendly) {
                Declarator[] paramDeclarators = dcl.parameters.declarators;
                String signature = dcl.javaName;
                String argList = HttpUrl.FRAGMENT_ENCODE_SET;
                String staticArgList = HttpUrl.FRAGMENT_ENCODE_SET;
                boolean foundThis = false;
                for (Declarator paramDecl : paramDeclarators) {
                    if (staticArgList.length() > 0) {
                        staticArgList = staticArgList + ", ";
                    }
                    if (!foundThis && paramDecl.type.cppName.equals(context2.cppName)) {
                        foundThis = true;
                        str = staticArgList + "this";
                    } else {
                        if (argList.length() > 0) {
                            argList = argList + ", ";
                        }
                        argList = argList + paramDecl.type.javaName + " " + paramDecl.javaName;
                        signature = signature + '_' + paramDecl.type.signature();
                        str = staticArgList + paramDecl.javaName;
                    }
                    staticArgList = str;
                }
                if (foundThis) {
                    extraDecl = new Declaration();
                    extraDecl.signature = signature;
                    extraDecl.declarator = dcl;
                    extraDecl.text = "public " + desugarVarargs(dcl.type.javaName) + " " + dcl.javaName + "(" + argList + ") { " + (dcl.type.javaName.equals("void") ? HttpUrl.FRAGMENT_ENCODE_SET : "return ") + dcl.javaName + "(" + staticArgList + "); }\n";
                } else {
                    friendly = false;
                }
            }
            if ((type3.friend && !friendly) || (!decl2.constMember && context2.constName != null)) {
                decl2.text = spacing;
                declList.add(decl2);
                return true;
            }
            if (decl2.constMember && context2.virtualize) {
                if (type3.annotations.contains("@Const")) {
                    type3.annotations = incorporateConstAnnotation(type3.annotations, 2, true);
                } else {
                    type3.annotations += "@Const({false, false, true}) ";
                }
            }
            boolean staticMethod = type3.staticMember || type3.friend || context2.javaName == null;
            boolean needUpcast = (type3.constructor || staticMethod || !context2.upcast) ? false : true;
            if (!type3.constructor) {
                for (Declarator paramDecl2 : dcl.parameters.declarators) {
                    if (paramDecl2 != null) {
                        needUpcast |= this.upcasts.contains(paramDecl2.type.javaName);
                    }
                }
            }
            if (context2.virtualize && !type3.annotations.contains("@Virtual")) {
                String modifiers2 = needUpcast ? "@Virtual" + (decl2.abstractMember ? "(value = true, " : "(") + "method = \"" + dcl.javaName + "\") " : "@Virtual" + (decl2.abstractMember ? "(true) " : " ");
                modifiers = modifiers2 + (context2.inaccessible ? "protected native " : "public native ");
            }
            decl2.declarator = dcl;
            if (context2.namespace != null && context2.javaName == null) {
                decl2.text += "@Namespace(\"" + context2.namespace + "\") ";
            }
            if (fullInfo != null && fullInfo.annotations != null) {
                for (String s3 : fullInfo.annotations) {
                    if (!type3.annotations.contains(s3)) {
                        type3.annotations += s3 + " ";
                    }
                }
            }
            if (type3.constructor && params != null) {
                decl2.text += filterJavaAnnotations(type3.annotations) + "public " + context2.shorten(context2.javaName) + dcl.parameters.list + " { super((Pointer)null); allocate" + params.names + "; }\n" + type3.annotations + "private native void allocate" + dcl.parameters.list + ";\n";
            } else {
                String modifiers3 = modifiers;
                if (needUpcast) {
                    if (!type3.annotations.contains("@Name")) {
                        type3.annotations += "@Name(\"" + localName2 + "\") ";
                    }
                    Pattern pattern = Pattern.compile("\\b(private|protected|public)\\b");
                    Matcher matcher = pattern.matcher(modifiers3);
                    modifiers3 = matcher.replaceFirst("private");
                    String accessModifier = matcher.group(1);
                    StringBuilder sb2 = new StringBuilder();
                    for (Declarator param : dcl.parameters.declarators) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(removeAnnotations(param.type.javaName)).append(" ").append(param.javaName);
                    }
                    decl2.text += accessModifier + " " + (staticMethod ? "static " : HttpUrl.FRAGMENT_ENCODE_SET) + desugarVarargs(removeAnnotations(type3.javaName)) + " " + dcl.javaName + "(" + ((Object) sb2) + ") { " + (type3.javaName.equals("void") ? HttpUrl.FRAGMENT_ENCODE_SET : "return ") + ((!context2.upcast || staticMethod) ? HttpUrl.FRAGMENT_ENCODE_SET : upcastMethodName(context2.javaName) + "().") + "_" + dcl.javaName + (dcl.parameters.names == null ? "()" : dcl.parameters.names) + "; }\n";
                    dcl.javaName = "_" + dcl.javaName;
                }
                decl2.text += modifiers3 + type3.annotations + context2.shorten(desugarVarargs(type3.javaName)) + " " + dcl.javaName + dcl.parameters.list + ";\n";
            }
            decl2.signature = dcl.signature;
            if (useDefaults) {
                decl2.text = decl2.text.replaceAll("@Override ", HttpUrl.FRAGMENT_ENCODE_SET);
            }
            if (info != null && info.javaText != null) {
                if (!first5) {
                    break;
                }
                String str2 = info.javaText;
                decl2.text = str2;
                decl2.signature = str2;
                decl2.custom = !info.define;
                comment = commentAfter();
                if (first5) {
                    declList.spacing = spacing;
                    decl2.text = comment + decl2.text;
                }
                decl2.function = true;
                found = false;
                it = prevDcl.iterator();
                while (it.hasNext()) {
                    found |= dcl.signature.equals(it.next().signature);
                }
                if (dcl.javaName.length() <= 0) {
                }
                if (found) {
                    continue;
                }
                prevDcl.add(dcl);
            } else {
                comment = commentAfter();
                if (first5) {
                    declList.spacing = spacing;
                    decl2.text = comment + decl2.text;
                }
                decl2.function = true;
                found = false;
                it = prevDcl.iterator();
                while (it.hasNext()) {
                    found |= dcl.signature.equals(it.next().signature);
                }
                if (dcl.javaName.length() <= 0 && !found && (!type3.destructor || (info != null && info.javaText != null))) {
                    if (declList.add(decl2, fullname)) {
                        first5 = false;
                        if (extraDecl != null) {
                            declList.add(extraDecl);
                        }
                    }
                    if (context2.virtualize) {
                        break;
                    }
                    prevDcl.add(dcl);
                } else {
                    if (found && n / 2 > 0 && n % 2 == 0 && n / 2 > Math.max(dcl.infoNumber, dcl.parameters.infoNumber)) {
                        break;
                    }
                    prevDcl.add(dcl);
                }
            }
        }
        declList.spacing = null;
        return true;
    }

    Type functionAfter(Context context, Declaration decl, Declarator dcl, Type type) throws ParserException {
        Token token = this.tokens.get();
        while (true) {
            Token token2 = token;
            if (token2.match(Token.EOF)) {
                break;
            }
            if (token2.match(Token.CONST, Token.__CONST, Token.CONSTEXPR)) {
                decl.constMember = true;
                token2 = this.tokens.next();
            } else if (token2.match(Token.OVERRIDE)) {
                type.virtual = true;
            }
            if (token2.match('&', "&&") || token2.match(Token.VOLATILE)) {
                this.tokens.next();
            }
            Attribute attr = attribute();
            if (attr != null && attr.annotation) {
                StringBuilder sb = new StringBuilder();
                Type type2 = dcl.type;
                type2.annotations = sb.append(type2.annotations).append(attr.javaName).toString();
            } else if (attr == null) {
                break;
            }
            token = this.tokens.get();
        }
        if (this.tokens.get().match("->")) {
            this.tokens.next();
            type = type(context);
        }
        return type;
    }

    boolean variable(Context context, DeclarationList declList) throws ParserException {
        String str;
        String str2;
        int backIndex = this.tokens.index;
        String spacing = this.tokens.get().spacing;
        String modifiers = "public static native ";
        String setterType = "void ";
        Declarator dcl = declarator(context, null, -1, false, 0, false, true);
        Declaration decl = new Declaration();
        String cppName = dcl.cppName;
        String javaName = dcl.javaName;
        Attribute attr = attribute();
        if (attr != null && attr.annotation) {
            StringBuilder sb = new StringBuilder();
            Type type = dcl.type;
            type.annotations = sb.append(type.annotations).append(attr.javaName).toString();
        }
        if (cppName == null || javaName == null || !this.tokens.get().match('(', '[', '=', ',', ':', ';', '{')) {
            this.tokens.index = backIndex;
            return false;
        }
        if (!dcl.type.staticMember && context.javaName != null) {
            modifiers = "public native ";
            setterType = context.shorten(context.javaName) + " ";
        }
        int namespace = cppName.lastIndexOf("::");
        if (context.namespace != null && namespace < 0) {
            cppName = context.namespace + "::" + cppName;
        }
        Info info = this.infoMap.getFirst(cppName);
        Info info2 = context.variable != null ? this.infoMap.getFirst(context.variable.cppName) : null;
        if (dcl.cppName.length() == 0 || ((info != null && info.skip) || (info2 != null && info2.skip))) {
            decl.text = spacing;
            declList.add(decl);
            int count = 0;
            Token next = this.tokens.get();
            while (true) {
                Token token = next;
                if (token.match(Token.EOF)) {
                    break;
                }
                if (token.match('{')) {
                    count++;
                } else if (token.match('}')) {
                    count--;
                }
                if (count == 0 && token.match(';')) {
                    break;
                }
                next = this.tokens.next();
            }
            this.tokens.next();
            return true;
        }
        if (info == null) {
            Info info3 = this.infoMap.getFirst(dcl.cppName);
            this.infoMap.put(info3 != null ? new Info(info3).cppNames(cppName) : new Info(cppName));
        }
        boolean first = true;
        Declarator metadcl = context.variable;
        for (int n = 0; n < Integer.MAX_VALUE; n++) {
            Declaration decl2 = new Declaration();
            this.tokens.index = backIndex;
            Declarator dcl2 = declarator(context, null, -1, false, n, false, true);
            if (dcl2 == null || dcl2.cppName == null) {
                break;
            }
            decl2.declarator = dcl2;
            String cppName2 = dcl2.cppName;
            int namespace2 = cppName2.lastIndexOf("::");
            if (context.namespace != null && namespace2 < 0) {
                cppName2 = context.namespace + "::" + cppName2;
            }
            Info info4 = this.infoMap.getFirst(cppName2);
            if (info4 == null || !info4.skip) {
                int namespace3 = cppName2.lastIndexOf("::");
                String shortName = cppName2;
                if (namespace3 >= 0) {
                    shortName = cppName2.substring(namespace3 + 2);
                }
                String javaName2 = dcl2.javaName;
                if (metadcl == null || metadcl.indices == 0 || dcl2.indices == 0) {
                    String indices = HttpUrl.FRAGMENT_ENCODE_SET;
                    int i = 0;
                    while (true) {
                        if (i >= ((metadcl == null || metadcl.indices == 0) ? dcl2.indices : metadcl.indices)) {
                            break;
                        }
                        if (i > 0) {
                            indices = indices + ", ";
                        }
                        indices = indices + "int " + ((char) (105 + i));
                        i++;
                    }
                    if (context.namespace != null && context.javaName == null) {
                        decl2.text += "@Namespace(\"" + context.namespace + "\") ";
                    }
                    String nameAnnotation = HttpUrl.FRAGMENT_ENCODE_SET;
                    if (metadcl != null && metadcl.cppName != null && metadcl.cppName.length() > 0) {
                        if (metadcl.indices == 0) {
                            str = "@Name(\"" + metadcl.cppName + "." + metadcl.type.cppName + shortName + "\") ";
                        } else {
                            str = "@Name({\"" + metadcl.cppName + "\", \"." + metadcl.type.cppName + shortName + "\"}) ";
                        }
                        nameAnnotation = str;
                        javaName2 = metadcl.javaName + "_" + metadcl.type.javaName + shortName;
                    }
                    boolean beanify = context.beanify && indices.isEmpty();
                    String capitalizedJavaName = null;
                    if (beanify) {
                        if (nameAnnotation.length() == 0) {
                            nameAnnotation = "@Name(\"" + shortName + "\") ";
                        }
                        capitalizedJavaName = javaName2.substring(0, 1).toUpperCase() + javaName2.substring(1);
                        javaName2 = "get" + capitalizedJavaName;
                    }
                    if (nameAnnotation.length() > 0) {
                        dcl2.type.annotations = dcl2.type.annotations.replaceAll("@Name\\(.*\\) ", HttpUrl.FRAGMENT_ENCODE_SET);
                        decl2.text += nameAnnotation;
                    }
                    dcl2.type.annotations = dcl2.type.annotations.replace("@ByVal ", "@ByRef ");
                    boolean hasSetter = ((dcl2.type.constValue && dcl2.indirections == 0) || dcl2.constPointer || dcl2.type.constExpr || context.immutable) ? false : true;
                    if (!hasSetter || beanify) {
                        decl2.text += "@MemberGetter ";
                    }
                    decl2.text += modifiers + dcl2.type.annotations + dcl2.type.javaName + " " + javaName2 + "(" + indices + ");";
                    if (hasSetter) {
                        if (indices.length() > 0) {
                            indices = indices + ", ";
                        }
                        if (beanify) {
                            decl2.text += "\n" + nameAnnotation + "@MemberSetter " + modifiers + setterType + "set" + capitalizedJavaName + "(" + indices + dcl2.type.annotations + dcl2.type.javaName + " setter);";
                        } else {
                            decl2.text += " " + modifiers + setterType + javaName2 + "(" + indices + removeAnnotations(dcl2.type.javaName) + " setter);";
                        }
                    }
                    decl2.text += "\n";
                    if ((dcl2.type.constValue || dcl2.constPointer || dcl2.type.constExpr) && dcl2.type.staticMember && indices.length() == 0) {
                        String rawType = removeAnnotations(dcl2.type.javaName);
                        if ("byte".equals(rawType) || "short".equals(rawType) || "int".equals(rawType) || "long".equals(rawType) || "float".equals(rawType) || "double".equals(rawType) || "char".equals(rawType) || "boolean".equals(rawType)) {
                            decl2.text += "public static final " + rawType + " " + javaName2 + " = " + javaName2 + "();\n";
                        }
                    }
                }
                if (dcl2.indices > 0) {
                    this.tokens.index = backIndex;
                    dcl2 = declarator(context, null, -1, false, n, true, false);
                    String indices2 = HttpUrl.FRAGMENT_ENCODE_SET;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= (metadcl == null ? 0 : metadcl.indices)) {
                            break;
                        }
                        if (i2 > 0) {
                            indices2 = indices2 + ", ";
                        }
                        indices2 = indices2 + "int " + ((char) (105 + i2));
                        i2++;
                    }
                    if (context.namespace != null && context.javaName == null) {
                        decl2.text += "@Namespace(\"" + context.namespace + "\") ";
                    }
                    if (metadcl != null && metadcl.cppName.length() > 0) {
                        StringBuilder sbAppend = new StringBuilder().append(decl2.text);
                        if (metadcl.indices == 0) {
                            str2 = "@Name(\"" + metadcl.cppName + "." + metadcl.type.cppName + shortName + "\") ";
                        } else {
                            str2 = "@Name({\"" + metadcl.cppName + "\", \"." + metadcl.type.cppName + shortName + "\"}) ";
                        }
                        decl2.text = sbAppend.append(str2).toString();
                        dcl2.type.annotations = dcl2.type.annotations.replaceAll("@Name\\(.*\\) ", HttpUrl.FRAGMENT_ENCODE_SET);
                        javaName2 = metadcl.javaName + "_" + metadcl.type.javaName + shortName;
                    }
                    this.tokens.index = backIndex;
                    Declarator dcl3 = declarator(context, null, -1, false, n, false, false);
                    boolean hasSetter2 = (dcl2.type.constValue || dcl2.constPointer || dcl3.indirections < 2 || dcl3.type.constExpr || context.immutable) ? false : true;
                    if (!hasSetter2) {
                        decl2.text += "@MemberGetter ";
                    }
                    decl2.text += modifiers + dcl2.type.annotations.replace("@ByVal ", "@ByRef ") + dcl2.type.javaName + " " + javaName2 + "(" + indices2 + ");";
                    if (hasSetter2) {
                        if (indices2.length() > 0) {
                            indices2 = indices2 + ", ";
                        }
                        decl2.text += " " + modifiers + setterType + javaName2 + "(" + indices2 + dcl2.type.javaName + " setter);";
                    }
                    decl2.text += "\n";
                }
                decl2.signature = dcl2.signature + "_";
                if (info4 != null && info4.javaText != null) {
                    String str3 = info4.javaText;
                    decl2.text = str3;
                    decl2.signature = str3;
                    decl2.declarator = null;
                    decl2.custom = !info4.define;
                }
                int count2 = 0;
                Token next2 = this.tokens.get();
                while (true) {
                    Token token2 = next2;
                    if (token2.match(Token.EOF)) {
                        break;
                    }
                    if (token2.match('{')) {
                        count2++;
                    } else if (token2.match('}')) {
                        count2--;
                    }
                    if (count2 == 0 && token2.match(';')) {
                        break;
                    }
                    next2 = this.tokens.next();
                }
                this.tokens.next();
                String comment = commentAfter();
                if (first) {
                    first = false;
                    declList.spacing = spacing;
                    decl2.text = comment + decl2.text;
                }
                decl2.variable = true;
                declList.add(decl2);
            }
        }
        declList.spacing = null;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x058c  */
    /* JADX WARN: Code duplicated, block: B:149:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:152:0x0615  */
    /* JADX WARN: Code duplicated, block: B:155:0x0639  */
    /* JADX WARN: Code duplicated, block: B:169:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:171:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:179:0x070e  */
    /* JADX WARN: Code duplicated, block: B:185:0x074a  */
    /* JADX WARN: Code duplicated, block: B:187:0x076e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0778  */
    /* JADX WARN: Code duplicated, block: B:193:0x0796  */
    /* JADX WARN: Code duplicated, block: B:202:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:205:0x080e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0847  */
    /* JADX WARN: Code duplicated, block: B:212:0x0866  */
    /* JADX WARN: Code duplicated, block: B:215:0x0879  */
    /* JADX WARN: Code duplicated, block: B:220:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:222:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:223:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:227:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:244:0x0982  */
    /* JADX WARN: Code duplicated, block: B:251:0x09a5 A[LOOP:13: B:249:0x099e->B:251:0x09a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:263:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:358:0x0709 A[EDGE_INSN: B:358:0x0709->B:177:0x0709 BREAK  A[LOOP:10: B:147:0x05e4->B:176:0x06f9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0603 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x06f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x06f9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x088f A[EDGE_INSN: B:372:0x088f->B:218:0x088f BREAK  A[LOOP:12: B:203:0x0802->B:217:0x0883], SYNTHETIC] */
    boolean macro(Context context, DeclarationList declList) throws ParserException {
        Info info;
        String value;
        String cppType;
        String type;
        String cat;
        Token prevToken;
        boolean translate;
        Token next;
        Token token;
        String value2;
        int i;
        int i2;
        Token next2;
        Token token2;
        String str;
        int i3;
        Declarator dcl;
        String str2;
        int backIndex = this.tokens.index;
        if (!this.tokens.get().match('#')) {
            return false;
        }
        this.tokens.raw = true;
        String spacing = this.tokens.get().spacing;
        Token keyword = this.tokens.next();
        if (keyword.spacing.indexOf(10) >= 0) {
            if (declList != null) {
                Declaration decl = new Declaration();
                decl.text = spacing + "// #";
                declList.add(decl);
            }
            this.tokens.raw = false;
            return true;
        }
        this.tokens.next();
        int beginIndex = this.tokens.index;
        Token next3 = this.tokens.get();
        while (true) {
            Token token3 = next3;
            if (token3.match(Token.EOF) || token3.spacing.indexOf(10) >= 0) {
                break;
            }
            next3 = this.tokens.next();
        }
        if (context == null) {
            this.tokens.raw = false;
            return true;
        }
        int endIndex = this.tokens.index;
        while (this.tokens.get(-1).match(4)) {
            this.tokens.index--;
        }
        int lastIndex = this.tokens.index;
        Declaration decl2 = new Declaration();
        if (!keyword.match(Token.DEFINE) || beginIndex >= endIndex) {
            if (keyword.match(Token.UNDEF)) {
                this.tokens.index = beginIndex;
                List<Info> infoList = this.infoMap.get(this.tokens.get().value);
                Iterator<Info> it = infoList.iterator();
                while (it.hasNext() && ((info = it.next()) == null || !info.skip)) {
                    if (info != null && info.cppText != null && info.cppTypes == null && !info.define) {
                        infoList.remove(info);
                        break;
                    }
                }
            }
        } else {
            this.tokens.index = beginIndex;
            String macroName = this.tokens.get().value;
            Token first = this.tokens.next();
            boolean hasArgs = first.spacing.length() == 0 && first.match('(');
            List<Info> infoList2 = this.infoMap.get(macroName);
            Iterator it2 = (infoList2.size() > 0 ? new ArrayList(infoList2) : Arrays.asList(null)).iterator();
            while (true) {
                if (it2.hasNext()) {
                    Info info2 = (Info) it2.next();
                    if (info2 == null || !info2.skip) {
                        if ((info2 == null && (hasArgs || beginIndex + 1 == endIndex)) || (info2 != null && info2.cppText == null && info2.cppTypes != null && info2.cppTypes.length == 0)) {
                            Info info3 = new Info(macroName).cppText(HttpUrl.FRAGMENT_ENCODE_SET);
                            this.tokens.index = backIndex;
                            Token next4 = this.tokens.get();
                            while (true) {
                                Token token4 = next4;
                                if (this.tokens.index >= endIndex) {
                                    break;
                                }
                                info3.cppText += (token4.match("\n") ? token4 : token4.spacing + token4);
                                next4 = this.tokens.next();
                            }
                            this.infoMap.put(info3);
                        } else {
                            if (info2 == null || info2.cppText != null || info2.cppTypes == null) {
                                if (lastIndex > beginIndex + 1 && (info2 == null || (info2.cppText == null && (info2.cppTypes == null || info2.cppTypes.length == 1)))) {
                                    value = HttpUrl.FRAGMENT_ENCODE_SET;
                                    cppType = "int";
                                    type = "int";
                                    cat = HttpUrl.FRAGMENT_ENCODE_SET;
                                    this.tokens.index = beginIndex + 1;
                                    prevToken = new Token();
                                    translate = true;
                                    next = this.tokens.get();
                                    while (true) {
                                        token = next;
                                        if (this.tokens.index >= lastIndex) {
                                            break;
                                        }
                                        if (token.match(3)) {
                                            cppType = "const char*";
                                            type = "String";
                                            cat = " + ";
                                            break;
                                        }
                                        if (token.match(2)) {
                                            cppType = "double";
                                            type = "double";
                                            cat = HttpUrl.FRAGMENT_ENCODE_SET;
                                            break;
                                        }
                                        if (!token.match(1) && token.value.endsWith("L")) {
                                            cppType = "long long";
                                            type = "long";
                                            cat = HttpUrl.FRAGMENT_ENCODE_SET;
                                            break;
                                        }
                                        if ((!prevToken.match(5, '>') && token.match(5, '(')) || token.match('{', '}')) {
                                            translate = false;
                                        } else if (token.match(5)) {
                                            Info info4 = this.infoMap.getFirst(token.value);
                                            if (info2 != null && info4 != null && info4.cppTypes != null) {
                                                info2 = info4;
                                            }
                                        }
                                        prevToken = token;
                                        next = this.tokens.next();
                                    }
                                    if (info2 != null) {
                                        if (info2.cppTypes != null && info2.cppTypes.length > 0) {
                                            dcl = new Parser(this, info2.cppTypes[0]).declarator(context, null, -1, false, 0, false, true);
                                            if (!dcl.type.javaName.equals("int")) {
                                                cppType = dcl.type.cppName;
                                                StringBuilder sbAppend = new StringBuilder().append(dcl.type.annotations);
                                                if (info2.pointerTypes != null) {
                                                    str2 = info2.pointerTypes[0];
                                                } else {
                                                    str2 = dcl.type.javaName;
                                                }
                                                type = sbAppend.append(str2).toString();
                                            }
                                        }
                                        for (i3 = 0; i3 < info2.cppNames.length; i3++) {
                                            if (!macroName.equals(info2.cppNames[i3]) && info2.javaNames != null) {
                                                macroName = "@Name(\"" + info2.cppNames[0] + "\") " + info2.javaNames[i3];
                                                break;
                                            }
                                        }
                                        translate = info2.translate;
                                    }
                                    this.tokens.index = beginIndex + 1;
                                    if (translate) {
                                        next2 = this.tokens.get();
                                        while (true) {
                                            token2 = next2;
                                            if (this.tokens.index < lastIndex) {
                                                break;
                                            }
                                            value = value + token2.spacing;
                                            if (type.equals("String") || !token2.match("L")) {
                                                StringBuilder sbAppend2 = new StringBuilder().append(value).append(token2);
                                                if (this.tokens.index + 1 < lastIndex || token2.value.trim().length() <= 0) {
                                                    str = HttpUrl.FRAGMENT_ENCODE_SET;
                                                } else {
                                                    str = cat;
                                                }
                                                value = sbAppend2.append(str).toString();
                                            }
                                            next2 = this.tokens.next();
                                        }
                                        value2 = translate(value);
                                        if (type.equals("int")) {
                                            if (value2.contains("(String)")) {
                                                cppType = "const char*";
                                                type = "String";
                                            } else if (!value2.contains("(float)") || value2.contains("(double)")) {
                                                cppType = "double";
                                                type = "double";
                                            } else if (value2.contains("(long)")) {
                                                cppType = "long long";
                                                type = "long";
                                            } else {
                                                try {
                                                    String trimmedValue = value2.trim();
                                                    long longValue = Long.parseLong(trimmedValue);
                                                    if (longValue > 2147483647L && (longValue >>> 32) == 0) {
                                                        value2 = value2.substring(0, value2.length() - trimmedValue.length()) + "(int)" + trimmedValue + "L";
                                                    } else if (longValue > 2147483647L || longValue < -2147483648L) {
                                                        cppType = "long long";
                                                        type = "long";
                                                        value2 = value2 + "L";
                                                    }
                                                } catch (NumberFormatException e) {
                                                }
                                            }
                                        }
                                    } else {
                                        if (info2 != null && info2.annotations != null) {
                                            while (i < r0) {
                                                decl2.text += s + " ";
                                            }
                                        }
                                        decl2.text += "public static native @MemberGetter " + type + " " + macroName + "();\n";
                                        value2 = " " + macroName + "()";
                                    }
                                    i2 = type.lastIndexOf(32);
                                    if (i2 >= 0) {
                                        type = type.substring(i2 + 1);
                                    }
                                    if (value2.length() > 0) {
                                        decl2.text += "public static final " + type + " " + macroName + " =" + value2 + ";\n";
                                    }
                                    decl2.signature = macroName;
                                    if (info2 != null || !Arrays.asList(info2.cppNames).contains(macroName)) {
                                        this.infoMap.put(new Info(macroName).define(true).cppTypes(cppType).pointerTypes(type).translate(translate));
                                    }
                                }
                            } else if (info2.cppTypes.length > (hasArgs ? 0 : 1)) {
                                List<Declarator> prevDcl = new ArrayList<>();
                                for (int n = -1; n < Integer.MAX_VALUE; n++) {
                                    int count = 1;
                                    this.tokens.index = beginIndex + 2;
                                    String params = "(";
                                    Token next5 = this.tokens.get();
                                    while (true) {
                                        Token token5 = next5;
                                        if (!hasArgs || this.tokens.index >= lastIndex || count >= info2.cppTypes.length) {
                                            break;
                                        }
                                        if (!token5.match(5)) {
                                            if (token5.match(')')) {
                                                break;
                                            }
                                        } else {
                                            String type2 = info2.cppTypes[count];
                                            String name = token5.value;
                                            if (name.equals("...")) {
                                                name = "arg" + count;
                                            }
                                            params = params + type2 + " " + name;
                                            count++;
                                            if (count < info2.cppTypes.length) {
                                                params = params + ", ";
                                            }
                                        }
                                        next5 = this.tokens.next();
                                    }
                                    while (count < info2.cppTypes.length) {
                                        String type3 = info2.cppTypes[count];
                                        params = params + type3 + " " + ("arg" + count);
                                        count++;
                                        if (count < info2.cppTypes.length) {
                                            params = params + ", ";
                                        }
                                    }
                                    Declarator dcl2 = new Parser(this, info2.cppTypes[0] + " " + macroName + (params + ")")).declarator(context, null, n, false, 0, false, false);
                                    for (int i4 = 0; i4 < info2.cppNames.length; i4++) {
                                        if (macroName.equals(info2.cppNames[i4]) && info2.javaNames != null) {
                                            macroName = "@Name(\"" + info2.cppNames[0] + "\") " + info2.javaNames[i4];
                                            break;
                                        }
                                    }
                                    boolean found = false;
                                    for (Declarator d : prevDcl) {
                                        found |= dcl2.signature.equals(d.signature);
                                    }
                                    if (!found) {
                                        decl2.text += "public static native " + dcl2.type.annotations + dcl2.type.javaName + " " + macroName + dcl2.parameters.list + ";\n";
                                        decl2.signature = dcl2.signature;
                                    } else if (found && n > 0) {
                                        break;
                                    }
                                    prevDcl.add(dcl2);
                                }
                            } else if (lastIndex > beginIndex + 1) {
                                value = HttpUrl.FRAGMENT_ENCODE_SET;
                                cppType = "int";
                                type = "int";
                                cat = HttpUrl.FRAGMENT_ENCODE_SET;
                                this.tokens.index = beginIndex + 1;
                                prevToken = new Token();
                                translate = true;
                                next = this.tokens.get();
                                while (true) {
                                    token = next;
                                    if (this.tokens.index >= lastIndex) {
                                        break;
                                        break;
                                    }
                                    if (token.match(3)) {
                                        cppType = "const char*";
                                        type = "String";
                                        cat = " + ";
                                        break;
                                    }
                                    if (token.match(2)) {
                                        cppType = "double";
                                        type = "double";
                                        cat = HttpUrl.FRAGMENT_ENCODE_SET;
                                        break;
                                    }
                                    if (!token.match(1)) {
                                    }
                                    if (!prevToken.match(5, '>')) {
                                        if (token.match(5)) {
                                            Info info5 = this.infoMap.getFirst(token.value);
                                            if (info2 != null) {
                                            }
                                        }
                                    } else if (token.match(5)) {
                                        Info info6 = this.infoMap.getFirst(token.value);
                                        if (info2 != null) {
                                        }
                                    }
                                    prevToken = token;
                                    next = this.tokens.next();
                                }
                                if (info2 != null) {
                                    if (info2.cppTypes != null) {
                                        dcl = new Parser(this, info2.cppTypes[0]).declarator(context, null, -1, false, 0, false, true);
                                        if (!dcl.type.javaName.equals("int")) {
                                            cppType = dcl.type.cppName;
                                            StringBuilder sbAppend3 = new StringBuilder().append(dcl.type.annotations);
                                            if (info2.pointerTypes != null) {
                                                str2 = info2.pointerTypes[0];
                                            } else {
                                                str2 = dcl.type.javaName;
                                            }
                                            type = sbAppend3.append(str2).toString();
                                        }
                                    }
                                    while (i3 < info2.cppNames.length) {
                                        if (!macroName.equals(info2.cppNames[i3])) {
                                        }
                                    }
                                    translate = info2.translate;
                                }
                                this.tokens.index = beginIndex + 1;
                                if (translate) {
                                    next2 = this.tokens.get();
                                    while (true) {
                                        token2 = next2;
                                        if (this.tokens.index < lastIndex) {
                                            break;
                                            break;
                                        }
                                        value = value + token2.spacing;
                                        if (type.equals("String")) {
                                            StringBuilder sbAppend4 = new StringBuilder().append(value).append(token2);
                                            if (this.tokens.index + 1 < lastIndex) {
                                                str = HttpUrl.FRAGMENT_ENCODE_SET;
                                            } else {
                                                str = HttpUrl.FRAGMENT_ENCODE_SET;
                                            }
                                            value = sbAppend4.append(str).toString();
                                        } else {
                                            StringBuilder sbAppend5 = new StringBuilder().append(value).append(token2);
                                            if (this.tokens.index + 1 < lastIndex) {
                                                str = HttpUrl.FRAGMENT_ENCODE_SET;
                                            } else {
                                                str = HttpUrl.FRAGMENT_ENCODE_SET;
                                            }
                                            value = sbAppend5.append(str).toString();
                                        }
                                        next2 = this.tokens.next();
                                    }
                                    value2 = translate(value);
                                    if (type.equals("int")) {
                                        if (value2.contains("(String)")) {
                                            cppType = "const char*";
                                            type = "String";
                                        } else if (!value2.contains("(float)")) {
                                            cppType = "double";
                                            type = "double";
                                        } else {
                                            cppType = "double";
                                            type = "double";
                                        }
                                    }
                                } else {
                                    if (info2 != null) {
                                        for (String s : info2.annotations) {
                                            decl2.text += s + " ";
                                        }
                                    }
                                    decl2.text += "public static native @MemberGetter " + type + " " + macroName + "();\n";
                                    value2 = " " + macroName + "()";
                                }
                                i2 = type.lastIndexOf(32);
                                if (i2 >= 0) {
                                    type = type.substring(i2 + 1);
                                }
                                if (value2.length() > 0) {
                                    decl2.text += "public static final " + type + " " + macroName + " =" + value2 + ";\n";
                                }
                                decl2.signature = macroName;
                                if (info2 != null) {
                                    this.infoMap.put(new Info(macroName).define(true).cppTypes(cppType).pointerTypes(type).translate(translate));
                                } else {
                                    this.infoMap.put(new Info(macroName).define(true).cppTypes(cppType).pointerTypes(type).translate(translate));
                                }
                            }
                            if (info2 != null && info2.javaText != null) {
                                String str3 = info2.javaText;
                                decl2.text = str3;
                                decl2.signature = str3;
                                decl2.custom = !info2.define;
                            }
                        }
                    }
                }
            }
        }
        if (decl2.text.length() == 0) {
            this.tokens.index = beginIndex;
            int n2 = spacing.lastIndexOf(10) + 1;
            decl2.text += "// " + spacing.substring(n2) + "#" + keyword.spacing + keyword;
            Token next6 = this.tokens.get();
            while (true) {
                Token token6 = next6;
                if (this.tokens.index >= lastIndex) {
                    break;
                }
                decl2.text += (token6.match("\n") ? "\n// " : token6.spacing + token6.toString().replace("\n", "\n//"));
                next6 = this.tokens.next();
            }
            spacing = spacing.substring(0, n2);
        }
        if (decl2.text.length() > 0) {
            this.tokens.index = lastIndex;
            String comment = commentAfter();
            decl2.text = comment + decl2.text;
        }
        this.tokens.raw = false;
        if (declList != null) {
            declList.spacing = spacing;
            declList.add(decl2);
            declList.spacing = null;
            return true;
        }
        return true;
    }

    boolean typedef(Context context, DeclarationList declList) throws ParserException {
        String spacing = this.tokens.get().spacing;
        String usingDefName = (this.tokens.get().match(Token.USING) && this.tokens.get(1).match(5) && this.tokens.get(2).match('=')) ? this.tokens.get(1).value : null;
        if (!this.tokens.get().match(Token.TYPEDEF) && !this.tokens.get(1).match(Token.TYPEDEF) && usingDefName == null) {
            return false;
        }
        int backIndex = this.tokens.index;
        for (int n = 0; n < Integer.MAX_VALUE; n++) {
            Declaration decl = new Declaration();
            this.tokens.index = backIndex;
            Declarator dcl = declarator(context, usingDefName, -1, false, n, true, false);
            if (dcl != null) {
                if (usingDefName != null) {
                    dcl.cppName = usingDefName;
                }
                if (attribute() == null) {
                    this.tokens.next();
                }
                String typeName = dcl.type.cppName;
                String defName = dcl.cppName;
                if (defName == null) {
                    defName = typeName;
                    dcl.cppName = typeName;
                }
                if (dcl.javaName == null) {
                    dcl.javaName = dcl.cppName;
                }
                int namespace = defName.lastIndexOf("::");
                if (context.namespace != null && namespace < 0) {
                    defName = context.namespace + "::" + defName;
                }
                Info info = this.infoMap.getFirst(defName);
                if (dcl.definition != null) {
                    decl = dcl.definition;
                    if (usingDefName != null) {
                        decl.text = decl.text.replace(decl.signature, usingDefName);
                        Type type = decl.type;
                        decl.type.cppName = usingDefName;
                        type.javaName = usingDefName;
                        decl.signature = usingDefName;
                    }
                    if (dcl.javaName.length() > 0 && context.javaName != null) {
                        dcl.javaName = context.javaName + "." + dcl.javaName;
                    }
                    if (info == null || !info.skip) {
                        info = info != null ? new Info(info).cppNames(defName) : new Info(defName);
                        InfoMap infoMap = this.infoMap;
                        Info infoValueTypes = info.valueTypes(dcl.javaName);
                        String[] strArr = new String[1];
                        strArr[0] = (dcl.indirections > 0 ? "@ByPtrPtr " : HttpUrl.FRAGMENT_ENCODE_SET) + dcl.javaName;
                        infoMap.put(infoValueTypes.pointerTypes(strArr));
                    }
                } else if (typeName.equals("void")) {
                    if ((info == null || !info.skip) && !dcl.javaName.equals("Pointer")) {
                        if (dcl.indirections > 0) {
                            decl.text += "@Namespace @Name(\"void\") ";
                            info = info != null ? new Info(info).cppNames(defName) : new Info(defName);
                            this.infoMap.put(info.valueTypes(dcl.javaName).pointerTypes("@ByPtrPtr " + dcl.javaName));
                        } else if (context.namespace != null && context.javaName == null) {
                            decl.text += "@Namespace(\"" + context.namespace + "\") ";
                        }
                        decl.type = new Type(dcl.javaName);
                        decl.text += "@Opaque public static class " + dcl.javaName + " extends Pointer {\n    /** Empty constructor. Calls {@code super((Pointer)null)}. */\n    public " + dcl.javaName + "() { super((Pointer)null); }\n    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public " + dcl.javaName + "(Pointer p) { super(p); }\n}";
                    }
                } else {
                    info = this.infoMap.getFirst(typeName);
                    if (info == null || !info.skip) {
                        info = info != null ? new Info(info).cppNames(defName) : new Info(defName);
                        if (info.cppTypes == null && info.annotations != null) {
                            String s = typeName;
                            if (dcl.type.constValue && !s.startsWith("const ")) {
                                s = "const " + s;
                            }
                            if (dcl.type.indirections > 0) {
                                for (int i = 0; i < dcl.type.indirections; i++) {
                                    s = s + "*";
                                }
                            }
                            if (dcl.type.reference) {
                                s = s + "&";
                            }
                            if (dcl.type.rvalue) {
                                s = s + "&&";
                            }
                            if (dcl.type.constPointer && !s.endsWith(" const")) {
                                s = s + " const";
                            }
                            info.cppNames(defName, s).cppTypes(s);
                        }
                        if (info.valueTypes == null && dcl.indirections > 0) {
                            info.valueTypes(info.pointerTypes != null ? info.pointerTypes : new String[]{typeName});
                            info.pointerTypes("PointerPointer");
                        } else if (info.pointerTypes == null) {
                            info.pointerTypes(dcl.type.javaName);
                        }
                        if (info.annotations == null) {
                            if (dcl.type.annotations != null && dcl.type.annotations.length() > 0 && !dcl.type.annotations.startsWith("@ByVal ") && !dcl.type.annotations.startsWith("@Cast(") && !dcl.type.annotations.startsWith("@Const ")) {
                                info.annotations(dcl.type.annotations.trim());
                            } else {
                                info.cast((dcl.cppName.equals(info.pointerTypes[0]) || info.pointerTypes[0].contains("@Cast")) ? false : true);
                            }
                        }
                        this.infoMap.put(info);
                    }
                }
                if (info != null && info.javaText != null) {
                    String str = info.javaText;
                    decl.text = str;
                    decl.signature = str;
                    decl.custom = !info.define;
                }
                String comment = commentAfter();
                decl.text = comment + decl.text;
                declList.spacing = spacing;
                declList.add(decl);
                declList.spacing = null;
            } else {
                return true;
            }
        }
        return true;
    }

    boolean using(Context context, DeclarationList declList) throws ParserException {
        if (!this.tokens.get().match(Token.USING)) {
            return false;
        }
        String spacing = this.tokens.get().spacing;
        boolean namespace = this.tokens.get(1).match(Token.NAMESPACE);
        Declarator dcl = declarator(context, null, -1, false, 0, true, false);
        this.tokens.next();
        context.usingList.add(dcl.type.cppName + (namespace ? "::" : HttpUrl.FRAGMENT_ENCODE_SET));
        Declaration decl = new Declaration();
        if (dcl.definition != null) {
            decl = dcl.definition;
        }
        String cppName = dcl.type.cppName;
        String baseType = context.baseType;
        if (baseType != null) {
            String baseTypeStripped = Templates.strip(baseType);
            if (Templates.notExists(cppName) && cppName.startsWith(baseTypeStripped)) {
                cppName = baseType + cppName.substring(baseTypeStripped.length());
            }
        }
        Info info = this.infoMap.getFirst(cppName);
        if (!context.inaccessible && info != null && info.javaText != null) {
            String str = info.javaText;
            decl.text = str;
            decl.signature = str;
            decl.declarator = dcl;
            decl.custom = !info.define;
        }
        String comment = commentAfter();
        decl.text = comment + decl.text;
        declList.spacing = spacing;
        declList.add(decl);
        declList.spacing = null;
        return true;
    }

    String downcast(Type derived, Type base, boolean virtual) {
        String downcastType;
        String res;
        if (virtual) {
            if (this.polymorphicClasses.contains(base.javaName)) {
                downcastType = "dynamic";
            } else {
                return HttpUrl.FRAGMENT_ENCODE_SET;
            }
        } else {
            downcastType = "static";
        }
        String annotations = HttpUrl.FRAGMENT_ENCODE_SET;
        Info constructorInfo = this.infoMap.getFirst(constructorName(base.cppName));
        if (constructorInfo != null && constructorInfo.annotations != null) {
            for (String s : constructorInfo.annotations) {
                if (!s.startsWith("@Name")) {
                    annotations = annotations + s + " ";
                }
            }
        }
        String shortName = derived.javaName.substring(derived.javaName.lastIndexOf(46) + 1);
        String res2 = "    /** Downcast constructor. */\n    " + filterJavaAnnotations(annotations) + "public " + shortName + "(" + base.javaName + " pointer) { super((Pointer)null); allocate(pointer); }\n";
        if (annotations.isEmpty()) {
            res = res2 + "    @Namespace private native @Name(\"" + downcastType + "_cast<" + derived.cppName + "*>\") void allocate(" + base.javaName + " pointer);\n";
        } else {
            res = res2 + "    @Namespace private native " + annotations + "@Name(\"SHARED_PTR_NAMESPACE::" + downcastType + "_pointer_cast<" + derived.cppName + ", " + base.cppName + ">\") void allocate(" + annotations + base.javaName + " pointer);\n";
        }
        return res;
    }

    String upcast(Type derived, Type base, boolean override) {
        String res;
        String ecmn = upcastMethodName(base.javaName);
        String res2 = "    " + (override ? "@Override " : HttpUrl.FRAGMENT_ENCODE_SET) + "public " + base.javaName + " " + ecmn + "() { return " + ecmn + "(this); }\n    @Namespace public static native ";
        String annotations = HttpUrl.FRAGMENT_ENCODE_SET;
        Info constructorInfo = this.infoMap.getFirst(constructorName(base.cppName));
        if (constructorInfo != null && constructorInfo.annotations != null) {
            for (String s : constructorInfo.annotations) {
                if (!s.startsWith("@Name")) {
                    annotations = annotations + s + " ";
                }
            }
        }
        if (!annotations.isEmpty()) {
            res = res2 + annotations + "@Name(\"SHARED_PTR_NAMESPACE::static_pointer_cast<" + base.cppName + ", " + derived.cppName + ">\") ";
        } else {
            res = res2 + "@Name(\"static_cast<" + base.cppName + "*>\") ";
        }
        return res + base.javaName + " " + ecmn + "(" + annotations + derived.javaName + " pointer);\n";
    }

    boolean group(Context context, DeclarationList declList) throws ParserException {
        String str;
        Token token;
        int backIndex = this.tokens.index;
        String spacing = this.tokens.get().spacing;
        boolean typedef = this.tokens.get().match(Token.TYPEDEF) || this.tokens.get(1).match(Token.TYPEDEF);
        boolean foundGroup = false;
        boolean friend = false;
        Context ctx = new Context(context);
        Token[] prefixes = {Token.CLASS, Token.INTERFACE, Token.__INTERFACE, Token.STRUCT, Token.UNION};
        Token next = this.tokens.get();
        while (true) {
            Token token2 = next;
            if (token2.match(Token.EOF)) {
                break;
            }
            if (token2.match(prefixes)) {
                foundGroup = true;
                ctx.inaccessible = token2.match(Token.CLASS);
                break;
            }
            if (token2.match(Token.FRIEND)) {
                friend = true;
                if (this.tokens.get(1).match(prefixes)) {
                    next = this.tokens.next();
                } else {
                    foundGroup = true;
                    break;
                }
            } else {
                if (!token2.match(5)) {
                    break;
                }
                next = this.tokens.next();
            }
        }
        if (!foundGroup || !this.tokens.next().match(5, '{', "::")) {
            this.tokens.index = backIndex;
            return false;
        }
        if (!this.tokens.get().match('{') && this.tokens.get(1).match(5) && !this.tokens.get(1).match(Token.FINAL) && !friend && (typedef || !this.tokens.get(2).match(';'))) {
            this.tokens.next();
        }
        Type type = type(context, true);
        List<Type> baseClasses = new ArrayList<>();
        Declaration decl = new Declaration();
        decl.text = type.annotations;
        String name = type.javaName;
        boolean anonymous = !typedef && type.cppName.length() == 0;
        boolean derivedClass = false;
        boolean skipBase = false;
        if (type.cppName.length() > 0 && this.tokens.get().match(':')) {
            derivedClass = true;
            boolean virtualInheritance = false;
            boolean accessible = !ctx.inaccessible;
            Token next2 = this.tokens.next();
            while (true) {
                Token token3 = next2;
                if (token3.match(Token.EOF)) {
                    break;
                }
                if (token3.match(Token.VIRTUAL)) {
                    virtualInheritance = true;
                } else if (token3.match(Token.PRIVATE, Token.PROTECTED, Token.PUBLIC)) {
                    accessible = token3.match(Token.PUBLIC);
                } else {
                    Type t = type(context);
                    t.virtual = virtualInheritance;
                    Info info = this.infoMap.getFirst(t.cppName);
                    if (info != null && info.skip) {
                        skipBase = true;
                    }
                    if (accessible) {
                        baseClasses.add(t);
                    }
                    if (this.tokens.get().expect(',', '{').match('{')) {
                        break;
                    }
                    virtualInheritance = false;
                    accessible = !ctx.inaccessible;
                }
                next2 = this.tokens.next();
            }
        }
        if (typedef && this.tokens.get().match('(')) {
            this.tokens.index = backIndex;
            return false;
        }
        if (typedef && type.indirections > 0) {
            while (!this.tokens.get().match(';', Token.EOF)) {
                this.tokens.next();
            }
        }
        if (!this.tokens.get().match('{', ',', ';')) {
            this.tokens.index = backIndex;
            return false;
        }
        int startIndex = this.tokens.index;
        List<Declarator> variables = new ArrayList<>();
        String originalName = type.cppName;
        String body = body();
        boolean hasBody = body != null && body.length() > 0;
        Attribute attribute = attribute(true);
        while (true) {
            Attribute attr = attribute;
            if (attr == null || !attr.annotation) {
                break;
            }
            type.annotations += attr.javaName;
            attribute = attribute(true);
        }
        if (!this.tokens.get().match(';')) {
            if (typedef) {
                Token next3 = this.tokens.get();
                while (true) {
                    token = next3;
                    if (token.match(';', Token.EOF)) {
                        break;
                    }
                    int indirections = 0;
                    while (token.match('*')) {
                        indirections++;
                        token = this.tokens.next();
                    }
                    if (token.match(5)) {
                        String name2 = token.value;
                        if (indirections > 0) {
                            this.infoMap.put(new Info(name2).cast().valueTypes(name).pointerTypes("PointerPointer"));
                        } else {
                            if (type.cppName.equals(originalName)) {
                                String str2 = token.value;
                                type.cppName = str2;
                                type.javaName = str2;
                                name = str2;
                                Info info2 = this.infoMap.getFirst(name);
                                if (info2 != null && info2.annotations != null) {
                                    for (String s : info2.annotations) {
                                        decl.text += s + " ";
                                    }
                                }
                            }
                            if (!name2.equals(name)) {
                                this.infoMap.put(new Info(name2).cast().pointerTypes(name));
                            }
                        }
                    }
                    next3 = this.tokens.next();
                }
                decl.text += token.spacing;
            } else {
                int index = this.tokens.index - 1;
                while (index >= 0 && this.tokens.preprocess(index, 0) == this.tokens.index) {
                    index--;
                }
                for (int n = 0; n < Integer.MAX_VALUE; n++) {
                    this.tokens.index = index;
                    Declarator dcl = declarator(context, null, -1, false, n, false, true);
                    if (dcl == null || dcl.cppName == null) {
                        break;
                    }
                    anonymous = true;
                    variables.add(dcl);
                }
                int n2 = spacing.lastIndexOf(10);
                if (n2 >= 0) {
                    decl.text += spacing.substring(0, n2);
                }
            }
        }
        boolean isQualified = Templates.splitNamespace(type.cppName).size() > 1;
        if (context.namespace != null && !isQualified) {
            type.cppName = context.namespace + "::" + type.cppName;
            originalName = context.namespace + "::" + originalName;
        }
        Info info3 = this.infoMap.getFirst(type.cppName);
        if (((info3 == null || info3.base == null) && skipBase) || (info3 != null && info3.skip)) {
            decl.text = HttpUrl.FRAGMENT_ENCODE_SET;
            declList.add(decl);
            return true;
        }
        if (info3 != null && info3.pointerTypes != null && info3.pointerTypes.length > 0) {
            type.javaName = context.constName != null ? context.constName : removeAnnotations(info3.pointerTypes[0]);
            name = context.shorten(type.javaName);
        } else if (info3 == null && !friend) {
            if (type.javaName.length() > 0 && context.javaName != null) {
                type.javaName = context.javaName + "." + type.javaName;
            }
            InfoMap infoMap = this.infoMap;
            Info infoPointerTypes = new Info(Templates.strip(type.cppName)).pointerTypes(type.javaName);
            info3 = infoPointerTypes;
            infoMap.put(infoPointerTypes);
        }
        for (Type t2 : baseClasses) {
            Map<Type, Boolean> froms = this.downcasts.get(t2.cppName);
            if (froms != null) {
                for (Map.Entry<Type, Boolean> from : froms.entrySet()) {
                    addDowncast(type.cppName, from.getKey(), t2.virtual || from.getValue().booleanValue());
                }
            }
        }
        Type base = new Type("Pointer");
        boolean polymorphic = false;
        Iterator<Type> it = baseClasses.iterator();
        while (it.hasNext()) {
            Type next4 = it.next();
            Info nextInfo = this.infoMap.getFirst(next4.cppName);
            boolean nextPolymorphic = this.polymorphicClasses.contains(next4.javaName);
            polymorphic |= nextPolymorphic;
            if (nextPolymorphic && next4.virtual && !this.upcasts.contains(next4.javaName)) {
                this.logger.warn(type.cppName + " virtually inherits from polymorphic class " + next4.cppName + ". Consider adding an upcast Info on " + next4.cppName + ".");
            }
            if (nextInfo == null || !nextInfo.flatten) {
                base = next4;
                it.remove();
                break;
            }
        }
        String casts = HttpUrl.FRAGMENT_ENCODE_SET;
        if (!baseClasses.isEmpty()) {
            for (Type t3 : baseClasses) {
                Info baseInfo = this.infoMap.getFirst(t3.cppName);
                if (!t3.javaName.equals("Pointer") && (baseInfo == null || !baseInfo.skip)) {
                    casts = casts + upcast(type, t3, false);
                    addDowncast(t3.cppName, t3, false);
                }
            }
        }
        if (this.upcasts.contains(type.javaName)) {
            casts = casts + "    public " + type.javaName + " " + upcastMethodName(type.javaName) + "() { return this; }\n";
        }
        if (this.upcasts.contains(base.javaName)) {
            casts = casts + upcast(type, base, true);
            addDowncast(base.cppName, base, false);
        } else if (this.polymorphicClasses.contains(base.javaName) && base.virtual) {
            casts = casts + upcast(type, base, false);
            addDowncast(base.cppName, base, false);
        }
        decl.signature = type.javaName;
        this.tokens.index = startIndex;
        String shortName = name.substring(name.lastIndexOf(46) + 1);
        String fullName = context.namespace != null ? context.namespace + "::" + name : name;
        String cppName = type.cppName;
        for (Token prefix : prefixes) {
            if (info3 != null && info3.cppNames[0].startsWith(prefix.value + " ")) {
                cppName = prefix.value + " " + cppName;
                break;
            }
        }
        if (name.length() > 0 && !hasBody) {
            if (!this.tokens.get().match(';')) {
                this.tokens.next();
                this.tokens.next();
            }
            this.tokens.next();
            if (friend) {
                decl.text = HttpUrl.FRAGMENT_ENCODE_SET;
                declList.add(decl);
                return true;
            }
            if (info3 != null && info3.base != null) {
                base.javaName = context.constName != null ? context.constBaseName : info3.base;
            }
            if (name.equals("Pointer")) {
                return true;
            }
            if (!fullName.equals(cppName)) {
                decl.text += "@Name(\"" + ((context.javaName == null || context.namespace == null) ? cppName : cppName.substring(context.namespace.length() + 2)) + "\") ";
            } else if (context.namespace != null && context.javaName == null) {
                decl.text += "@Namespace(\"" + context.namespace + "\") ";
            }
            decl.text += "@Opaque public static class " + name + " extends " + base.javaName + " {\n    /** Empty constructor. Calls {@code super((Pointer)null)}. */\n    public " + name + "() { super((Pointer)null); }\n    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public " + name + "(Pointer p) { super(p); }\n}";
            decl.type = type;
            decl.incomplete = true;
            String comment = commentAfter();
            decl.text = comment + decl.text;
            declList.spacing = spacing;
            declList.add(decl);
            declList.spacing = null;
            return true;
        }
        if (this.tokens.get().match('{')) {
            this.tokens.next();
        }
        if (type.cppName.length() > 0) {
            ctx.namespace = type.cppName;
            ctx.cppName = originalName;
        }
        if (!anonymous) {
            ctx.javaName = type.javaName;
        }
        if (info3 != null) {
            if (info3.virtualize) {
                ctx.virtualize = true;
            }
            if (info3.immutable) {
                ctx.immutable = true;
            }
            if (info3.beanify) {
                ctx.beanify = true;
            }
            ctx.upcast = info3.upcast;
        }
        ctx.baseType = base.cppName;
        DeclarationList declList2 = new DeclarationList();
        if (variables.size() == 0) {
            declarations(ctx, declList2);
        } else {
            for (Declarator var : variables) {
                if (context.variable != null) {
                    if (context.variable.indices > 0 && var.indices == 0) {
                        var.indices = context.variable.indices;
                        var.type.cppName = var.cppName + ".";
                        var.type.javaName = var.javaName + "_";
                        var.cppName = context.variable.cppName;
                        var.javaName = context.variable.javaName;
                    } else {
                        var.cppName = context.variable.cppName + "." + var.cppName;
                        var.javaName = context.variable.javaName + "_" + var.javaName;
                    }
                }
                ctx.variable = var;
                declarations(ctx, declList2);
            }
        }
        String modifiers = "public static ";
        String constructors = HttpUrl.FRAGMENT_ENCODE_SET;
        String inheritedConstructors = HttpUrl.FRAGMENT_ENCODE_SET;
        boolean implicitConstructor = true;
        boolean arrayConstructor = false;
        boolean defaultConstructor = false;
        boolean longConstructor = false;
        boolean pointerConstructor = false;
        boolean abstractClass = (info3 == null || !info3.purify || ctx.virtualize) ? false : true;
        boolean allPureConst = true;
        boolean haveVariables = false;
        String constructorName = constructorName(originalName);
        Info constructorInfo = this.infoMap.getFirst(constructorName);
        for (Declaration d : declList2) {
            polymorphic |= (d.declarator == null || d.declarator.type == null || !d.declarator.type.virtual) ? false : true;
            if (d.declarator != null && d.declarator.type != null && d.declarator.type.using && decl.text != null) {
                defaultConstructor |= d.text.contains("private native void allocate();");
                longConstructor |= d.text.contains("private native void allocate(long");
                pointerConstructor |= d.text.contains("private native void allocate(Pointer");
                implicitConstructor &= !d.text.contains("private native void allocate(");
                String baseType = d.declarator.type.cppName;
                List<String> baseTypeSplit = Templates.splitNamespace(baseType);
                String baseType2 = baseType.substring(0, (baseType.length() - baseTypeSplit.get(baseTypeSplit.size() - 1).length()) - 2);
                String baseStripped = Templates.strip(base.cppName);
                if (Templates.notExists(baseType2) && baseStripped.length() != base.cppName.length() && baseType2.equals(baseStripped)) {
                    baseType2 = base.cppName;
                }
                List<Info> infoList = this.infoMap.get(baseType2);
                String[] pointerTypes = null;
                for (Info info4 : infoList) {
                    if (info4 != null && info4.pointerTypes != null && info4.pointerTypes.length > 0) {
                        pointerTypes = info4.pointerTypes;
                        break;
                    }
                }
                int namespace2 = baseType2.lastIndexOf("::");
                StringBuilder sbAppend = new StringBuilder().append(inheritedConstructors);
                String str3 = d.text;
                if (pointerTypes != null) {
                    str = " " + pointerTypes[0].substring(pointerTypes[0].lastIndexOf(46) + 1);
                } else {
                    str = namespace2 >= 0 ? " " + baseType2.substring(namespace2 + 2) : " " + baseType2;
                }
                inheritedConstructors = sbAppend.append(str3.replace(str, " " + shortName)).append("\n").toString();
                d.text = HttpUrl.FRAGMENT_ENCODE_SET;
            } else if (d.declarator != null && d.declarator.type != null && d.declarator.type.constructor) {
                implicitConstructor = false;
                Declarator[] paramDcls = d.declarator.parameters.declarators;
                String t4 = paramDcls.length > 0 ? paramDcls[0].type.javaName : null;
                arrayConstructor |= paramDcls.length == 1 && (t4.equals("int") || t4.equals("long") || t4.equals("float") || t4.equals("double")) && !d.inaccessible;
                boolean defaultConstructor2 = (paramDcls.length == 0 || (paramDcls.length == 1 && t4.equals("void"))) && !d.inaccessible;
                boolean longConstructor2 = paramDcls.length == 1 && t4.equals("long") && !d.inaccessible;
                boolean pointerConstructor2 = paramDcls.length == 1 && t4.equals("Pointer") && !d.inaccessible;
                int n3 = d.text.indexOf("private native void allocate");
                if ((defaultConstructor && defaultConstructor2) || ((longConstructor && longConstructor2) || ((pointerConstructor && pointerConstructor2) || (n3 >= 0 && inheritedConstructors.contains(d.text.substring(n3)))))) {
                    d.text = HttpUrl.FRAGMENT_ENCODE_SET;
                }
                defaultConstructor |= defaultConstructor2;
                longConstructor |= longConstructor2;
                pointerConstructor |= pointerConstructor2;
            }
            abstractClass |= d.abstractMember;
            allPureConst &= d.constMember && d.abstractMember;
            haveVariables |= d.variable;
        }
        if (allPureConst && ctx.virtualize) {
            modifiers = "@Const " + modifiers;
        }
        if (!anonymous) {
            if (!fullName.equals(cppName)) {
                decl.text += "@Name(\"" + ((context.javaName == null || context.namespace == null) ? cppName : cppName.substring(context.namespace.length() + 2)) + "\") ";
            } else if (context.namespace != null && context.javaName == null) {
                decl.text += "@Namespace(\"" + context.namespace + "\") ";
            }
            if ((!implicitConstructor || derivedClass) && haveVariables) {
                decl.text += "@NoOffset ";
            }
            if (info3 != null && info3.base != null) {
                base.javaName = context.constName != null ? context.constBaseName : info3.base;
            }
            decl.text += modifiers + "class " + shortName + " extends " + base.javaName + " {\n    static { Loader.load(); }\n";
            String constructorAnnotations = HttpUrl.FRAGMENT_ENCODE_SET;
            if (constructorInfo != null && constructorInfo.annotations != null) {
                for (String a2 : constructorInfo.annotations) {
                    constructorAnnotations = constructorAnnotations + a2 + " ";
                }
            }
            if (implicitConstructor && ((info3 == null || !info3.purify) && (!abstractClass || ctx.virtualize))) {
                String constructors2 = constructors + "    /** Default native constructor. */\n    " + filterJavaAnnotations(constructorAnnotations) + "public " + shortName + "() { super((Pointer)null); allocate(); }\n";
                if (constructorAnnotations.isEmpty()) {
                    constructors2 = constructors2 + "    /** Native array allocator. Access with {@link Pointer#position(long)}. */\n    public " + shortName + "(long size) { super((Pointer)null); allocateArray(size); }\n";
                }
                constructors = constructors2 + "    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public " + shortName + "(Pointer p) { super(p); }\n    " + constructorAnnotations + "private native void allocate();\n";
                if (constructorAnnotations.isEmpty()) {
                    constructors = constructors + "    private native void allocateArray(long size);\n    @Override public " + shortName + " position(long position) {\n        return (" + shortName + ")super.position(position);\n    }\n    @Override public " + shortName + " getPointer(long i) {\n        return new " + shortName + "((Pointer)this).offsetAddress(i);\n    }\n";
                }
            } else {
                if ((info3 == null || !info3.purify) && (!abstractClass || ctx.virtualize)) {
                    constructors = constructors + inheritedConstructors;
                }
                if (!pointerConstructor) {
                    constructors = constructors + "    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public " + shortName + "(Pointer p) { super(p); }\n";
                }
                if (defaultConstructor && ((info3 == null || !info3.purify) && ((!abstractClass || ctx.virtualize) && !arrayConstructor && constructorAnnotations.isEmpty()))) {
                    constructors = constructors + "    /** Native array allocator. Access with {@link Pointer#position(long)}. */\n    public " + shortName + "(long size) { super((Pointer)null); allocateArray(size); }\n    private native void allocateArray(long size);\n    @Override public " + shortName + " position(long position) {\n        return (" + shortName + ")super.position(position);\n    }\n    @Override public " + shortName + " getPointer(long i) {\n        return new " + shortName + "((Pointer)this).offsetAddress(i);\n    }\n";
                }
            }
            Map<Type, Boolean> froms2 = this.downcasts.get(base.cppName);
            if (froms2 != null) {
                for (Map.Entry<Type, Boolean> i : froms2.entrySet()) {
                    boolean found = false;
                    Iterator<Declaration> it2 = declList2.iterator();
                    while (it2.hasNext()) {
                        if ((shortName + "_" + i.getKey().javaName).equals(it2.next().signature)) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        constructors = constructors + downcast(type, i.getKey(), i.getValue().booleanValue() || base.virtual);
                    }
                }
            }
            if (info3 == null || !info3.skipDefaults) {
                decl.text += constructors;
            }
            declList.spacing = spacing;
            decl.text = declList.rescan(decl.text + casts + "\n");
            declList.spacing = null;
        }
        for (Type base2 : baseClasses) {
            Info baseInfo2 = this.infoMap.getFirst(base2.cppName);
            if (baseInfo2 != null && baseInfo2.flatten && baseInfo2.javaText != null) {
                String text = baseInfo2.javaText;
                int start = text.indexOf(123);
                int n4 = 0;
                while (n4 < 2) {
                    int c = text.charAt(start);
                    if (c == 10) {
                        n4++;
                    } else if (!Character.isWhitespace(c)) {
                        n4 = 0;
                    }
                    start++;
                }
                int end = text.lastIndexOf(125);
                decl.text += text.substring(start, end).replace(base2.javaName, type.javaName);
                decl.custom = !info3.define;
            }
        }
        if (polymorphic) {
            this.polymorphicClasses.add(type.javaName);
        }
        for (Declaration d2 : declList2) {
            if ((!d2.inaccessible || (d2.declarator != null && d2.declarator.type.friend)) && (d2.declarator == null || d2.declarator.type == null || !d2.declarator.type.constructor || !abstractClass || (info3 != null && info3.virtualize))) {
                decl.text += d2.text;
            }
            if (!d2.inaccessible && d2.declarator != null && d2.declarator.type != null && d2.declarator.type.constructor) {
                inheritedConstructors = inheritedConstructors + d2.text;
            }
        }
        if (constructorInfo == null) {
            InfoMap infoMap2 = this.infoMap;
            Info info5 = new Info(constructorName);
            constructorInfo = info5;
            infoMap2.put(info5);
        }
        if (constructorInfo.javaText == null && inheritedConstructors.length() > 0) {
            constructorInfo.javaText(inheritedConstructors);
        }
        if (!anonymous) {
            decl.text += this.tokens.get().spacing + '}';
        }
        Token next5 = this.tokens.next();
        while (true) {
            Token token4 = next5;
            if (token4.match(Token.EOF)) {
                break;
            }
            if (!token4.match(';')) {
                next5 = this.tokens.next();
            } else {
                decl.text += token4.spacing;
                break;
            }
        }
        this.tokens.next();
        decl.type = type;
        if (info3 != null && info3.javaText != null) {
            String str4 = info3.javaText;
            decl.text = str4;
            decl.signature = str4;
            decl.custom = !info3.define;
        } else if (info3 != null && info3.flatten) {
            info3.javaText = decl.text;
        }
        declList.add(decl);
        return true;
    }

    boolean enumeration(Context context, DeclarationList declList) throws ParserException {
        Token token;
        int backIndex = this.tokens.index;
        String enumSpacing = this.tokens.get().spacing;
        boolean typedef = this.tokens.get().match(Token.TYPEDEF);
        boolean foundEnum = false;
        Token next = this.tokens.get();
        while (true) {
            Token token2 = next;
            if (token2.match(Token.EOF)) {
                break;
            }
            if (token2.match(Token.ENUM)) {
                foundEnum = true;
                break;
            }
            if (!token2.match(5)) {
                break;
            }
            next = this.tokens.next();
        }
        if (!foundEnum) {
            this.tokens.index = backIndex;
            return false;
        }
        boolean enumClass = false;
        String enumType = "enum";
        if (this.tokens.get(1).match(Token.CLASS, Token.STRUCT)) {
            enumClass = true;
            enumType = enumType + " " + this.tokens.next();
        }
        if (typedef && !this.tokens.get(1).match('{') && this.tokens.get(2).match(5)) {
            this.tokens.next();
        }
        int count = 0;
        boolean longenum = false;
        String cppType = "int";
        String javaType = "int";
        String separator = HttpUrl.FRAGMENT_ENCODE_SET;
        String enumPrefix = "public static final " + javaType;
        String countPrefix = HttpUrl.FRAGMENT_ENCODE_SET;
        String enumerators = HttpUrl.FRAGMENT_ENCODE_SET;
        String enumerators2 = HttpUrl.FRAGMENT_ENCODE_SET;
        HashMap<String, String> enumeratorMap = new HashMap<>();
        String extraText = HttpUrl.FRAGMENT_ENCODE_SET;
        String name = HttpUrl.FRAGMENT_ENCODE_SET;
        Token token3 = this.tokens.next().expect(5, '{', ':', ';');
        if (token3.match(5)) {
            Attribute attribute = attribute(true);
            while (true) {
                Attribute attr = attribute;
                if (attr == null || !attr.annotation) {
                    break;
                }
                attribute = attribute(true);
            }
            name = this.tokens.get().value;
            token3 = this.tokens.next();
        }
        if (token3.match(':')) {
            this.tokens.next();
            Type type = type(context);
            cppType = type.cppName;
            javaType = type.javaName;
            enumPrefix = "public static final " + javaType;
            token3 = this.tokens.get();
        }
        if (typedef || !token3.match(';')) {
            if (!token3.match('{')) {
                this.tokens.index = backIndex;
                return false;
            }
            Token next2 = this.tokens.next();
            while (true) {
                Token token4 = next2;
                if (token4.match(Token.EOF, '}')) {
                    break;
                }
                String comment = commentBefore();
                if (macro(context, declList)) {
                    Declaration macroDecl = declList.remove(declList.size() - 1);
                    extraText = extraText + comment + macroDecl.text;
                    if (separator.equals(",") && !macroDecl.text.trim().startsWith("//")) {
                        separator = ";";
                        enumPrefix = "public static final " + javaType;
                    }
                } else {
                    Token enumerator = this.tokens.get();
                    String cppName = enumerator.value;
                    if (cppName == null || cppName.length() == 0) {
                        this.tokens.next().spacing = token4.spacing;
                    } else {
                        String javaName = cppName;
                        if (enumClass) {
                            cppName = name + "::" + cppName;
                        }
                        if (context.namespace != null) {
                            cppName = context.namespace + "::" + cppName;
                        }
                        Info info = this.infoMap.getFirst(cppName);
                        if (info != null && info.javaNames != null && info.javaNames.length > 0) {
                            javaName = info.javaNames[0];
                        } else if (info == null) {
                            InfoMap infoMap = this.infoMap;
                            Info infoTranslate = new Info(cppName).cppText(HttpUrl.FRAGMENT_ENCODE_SET).translate();
                            info = infoTranslate;
                            infoMap.put(infoTranslate);
                        }
                        this.tokens.next();
                        String annotations = HttpUrl.FRAGMENT_ENCODE_SET;
                        Attribute attribute2 = attribute(true);
                        while (true) {
                            Attribute attr2 = attribute2;
                            if (attr2 == null || !attr2.annotation) {
                                break;
                            }
                            annotations = annotations + attr2.javaName;
                            attribute2 = attribute(true);
                        }
                        String spacing2 = HttpUrl.FRAGMENT_ENCODE_SET;
                        if (this.tokens.get().match('=')) {
                            spacing2 = this.tokens.get().spacing;
                            if (spacing2.length() > 0 && spacing2.charAt(0) == ' ') {
                                spacing2 = spacing2.substring(1);
                            }
                            countPrefix = HttpUrl.FRAGMENT_ENCODE_SET;
                            int count2 = 0;
                            Token prevToken = new Token();
                            boolean translate = info == null || info.translate;
                            Token next3 = this.tokens.next();
                            while (true) {
                                Token token5 = next3;
                                if (!token5.match(Token.EOF, '#', ',', '}') || count2 > 0) {
                                    if (token5.match(1) && token5.value.endsWith("L")) {
                                        longenum = true;
                                    }
                                    countPrefix = countPrefix + token5.spacing + token5;
                                    if (token5.match('(')) {
                                        count2++;
                                    } else if (token5.match(')')) {
                                        count2--;
                                    }
                                    if ((prevToken.match(5) && token5.match('(')) || token5.match('{', '}')) {
                                        translate = false;
                                    }
                                    prevToken = token5;
                                    next3 = this.tokens.next();
                                } else {
                                    try {
                                        break;
                                    } catch (NumberFormatException e) {
                                        count = 0;
                                        if (translate) {
                                            countPrefix = translate(countPrefix);
                                            if (countPrefix.length() > 0 && countPrefix.charAt(0) == ' ') {
                                                countPrefix = countPrefix.substring(1);
                                            }
                                        } else {
                                            if (separator.equals(",")) {
                                                separator = ";";
                                            }
                                            if (!javaName.equals(cppName)) {
                                                annotations = annotations + "@Name(\"" + cppName + "\") ";
                                            } else if (context.namespace != null && context.javaName == null) {
                                                annotations = annotations + "@Namespace(\"" + context.namespace + "\") ";
                                            }
                                            if (info == null || !info.skip) {
                                                extraText = extraText + "\n" + annotations + "public static native @MemberGetter " + javaType + " " + javaName + "();\n";
                                            }
                                            enumPrefix = "public static final " + javaType;
                                            countPrefix = javaName + "()";
                                        }
                                    }
                                }
                            }
                            count = Integer.parseInt(countPrefix.trim());
                            countPrefix = HttpUrl.FRAGMENT_ENCODE_SET;
                        }
                        if (extraText.length() > 0 && !extraText.endsWith("\n") && enumPrefix.length() > 0) {
                            extraText = extraText + comment + "\n";
                            comment = HttpUrl.FRAGMENT_ENCODE_SET;
                        }
                        String text = separator + extraText + enumPrefix + comment;
                        String text2 = separator + comment;
                        String comment2 = commentAfter();
                        if (comment2.length() == 0 && this.tokens.get().match(',')) {
                            this.tokens.next();
                            comment2 = commentAfter();
                        }
                        String spacing = enumerator.spacing;
                        if (comment2.length() > 0) {
                            text = text + spacing + comment2;
                            text2 = text2 + spacing + comment2;
                            int newline = spacing.lastIndexOf(10);
                            if (newline >= 0) {
                                spacing = spacing.substring(newline + 1);
                            }
                        }
                        if (spacing.length() == 0 && !text.endsWith(",")) {
                            spacing = " ";
                        }
                        String cast = (javaType.equals("byte") || javaType.equals("short")) ? "(" + javaType + ")(" : HttpUrl.FRAGMENT_ENCODE_SET;
                        String text3 = text + spacing + annotations + javaName + spacing2 + " = " + cast + countPrefix;
                        String countPrefix2 = countPrefix;
                        for (String key : enumeratorMap.keySet()) {
                            countPrefix2 = countPrefix2.replaceAll("\\b" + key + "\\b", key + ".value");
                        }
                        String text4 = text2 + spacing + annotations + javaName + spacing2 + "(" + cast + countPrefix2;
                        if (countPrefix.trim().length() > 0) {
                            if (count > 0) {
                                text3 = text3 + " + " + count;
                                text4 = text4 + " + " + count;
                            }
                        } else {
                            text3 = text3 + count;
                            text4 = text4 + count;
                        }
                        if (javaType.equals("boolean") && ((!countPrefix.equals("true") && !countPrefix.equals("false")) || count > 0)) {
                            text3 = text3 + " != 0";
                            text4 = text4 + " != 0";
                        }
                        if (cast.length() > 0) {
                            text3 = text3 + ")";
                            text4 = text4 + ")";
                        }
                        count++;
                        if (info == null || !info.skip) {
                            enumerators = enumerators + text3;
                            enumerators2 = enumerators2 + text4 + ")";
                            enumeratorMap.put(javaName, text3);
                            separator = ",";
                            enumPrefix = HttpUrl.FRAGMENT_ENCODE_SET;
                            extraText = HttpUrl.FRAGMENT_ENCODE_SET;
                        }
                    }
                }
                next2 = this.tokens.get();
            }
        }
        if (longenum) {
            enumerators = enumerators.replace(" " + javaType, " long");
            cppType = "long long";
            javaType = "long";
        }
        String comment3 = commentBefore();
        Declaration decl = new Declaration();
        Token next4 = this.tokens.get();
        while (true) {
            token = next4;
            if (token.match(';', Token.EOF)) {
                break;
            }
            int indirections = 0;
            while (token.match('*')) {
                indirections++;
                token = this.tokens.next();
            }
            if (token.match(5)) {
                String name1 = name;
                String name2 = token.value;
                if ((typedef && indirections == 0) || name == null || name.length() == 0) {
                    name = name2;
                    if (name1 != null && name1.length() > 0) {
                        name2 = name1;
                    }
                }
                String cppName2 = context.namespace != null ? context.namespace + "::" + name2 : name2;
                Info info2 = this.infoMap.getFirst(cppType);
                if (indirections > 0) {
                    this.infoMap.put(new Info(info2).cast().cppNames(cppName2).valueTypes(info2.pointerTypes).pointerTypes("PointerPointer"));
                } else {
                    this.infoMap.put(new Info(info2).cast().cppNames(cppName2));
                }
            }
            next4 = this.tokens.next();
        }
        String cppName3 = context.namespace != null ? context.namespace + "::" + name : name;
        Info info3 = this.infoMap.getFirst(cppName3);
        Info info4 = this.infoMap.getFirst(null);
        boolean enumerate = info3 != null ? info3.enumerate : info4 != null ? info4.enumerate : false;
        if (info3 != null && info3.skip) {
            decl.text = enumSpacing;
        } else {
            if (info3 != null && info3.cppTypes != null && info3.cppTypes.length > 0) {
                cppType = info3.cppTypes[0];
                String javaType2 = this.infoMap.getFirst(cppType).valueTypes[0];
                enumerators = enumerators.replace(" " + javaType, " " + javaType2);
                javaType = javaType2;
            }
            int newline2 = enumSpacing.lastIndexOf(10);
            String enumSpacing2 = newline2 < 0 ? enumSpacing : enumSpacing.substring(newline2 + 1);
            String javaName2 = (info3 == null || info3.valueTypes == null || info3.valueTypes.length <= 0) ? name : info3.valueTypes[0];
            if (enumerate && javaName2 != null && javaName2.length() > 0 && !javaName2.equals(javaType) && enumerators.length() > 0 && enumerators2.length() > 0) {
                String shortName = javaName2.substring(javaName2.lastIndexOf(46) + 1);
                String fullName = context.namespace != null ? context.namespace + "::" + shortName : shortName;
                String annotations2 = HttpUrl.FRAGMENT_ENCODE_SET;
                if (!fullName.equals(cppName3)) {
                    annotations2 = annotations2 + "@Name(\"" + cppName3 + "\") ";
                } else if (context.namespace != null && context.javaName == null) {
                    annotations2 = annotations2 + "@Namespace(\"" + context.namespace + "\") ";
                }
                decl.text += enumSpacing + annotations2 + "public enum " + shortName + " {" + enumerators2 + token.expect(';').spacing + ";" + ((comment3.length() <= 0 || comment3.charAt(0) != ' ') ? comment3 : comment3.substring(1)) + "\n\n" + enumSpacing2 + "    public final " + javaType + " value;\n" + enumSpacing2 + "    private " + shortName + "(" + javaType + " v) { this.value = v; }\n" + enumSpacing2 + "    private " + shortName + "(" + shortName + " e) { this.value = e.value; }\n" + enumSpacing2 + "    public " + shortName + " intern() { for (" + shortName + " e : values()) if (e.value == value) return e; return this; }\n" + enumSpacing2 + "    @Override public String toString() { return intern().name(); }\n" + enumSpacing2 + "}";
                Info info5 = new Info(this.infoMap.getFirst(cppType)).cppNames(cppName3);
                info5.valueTypes = (String[]) Arrays.copyOf(info5.valueTypes, info5.valueTypes.length + 1);
                for (int i = 1; i < info5.valueTypes.length; i++) {
                    info5.valueTypes[i] = "@Cast(\"" + cppName3 + "\") " + info5.valueTypes[i - 1];
                }
                info5.valueTypes[0] = (context.javaName == null || context.javaName.length() <= 0) ? javaName2 : context.javaName + "." + javaName2;
                info5.pointerTypes = (String[]) Arrays.copyOf(info5.pointerTypes, info5.pointerTypes.length);
                for (int i2 = 0; i2 < info5.pointerTypes.length; i2++) {
                    info5.pointerTypes[i2] = "@Cast(\"" + cppName3 + "*\") " + info5.pointerTypes[i2];
                }
                this.infoMap.put(info5.cast(false).enumerate());
            } else {
                decl.text += enumSpacing + "/** " + enumType + " " + cppName3 + " */\n" + enumSpacing2 + enumerators + token.expect(';').spacing + ";";
                if (cppName3.length() > 0) {
                    this.infoMap.put(new Info(this.infoMap.getFirst(cppType)).cast().cppNames(cppName3));
                }
                decl.text += extraText + comment3;
            }
        }
        declList.add(decl);
        this.tokens.next();
        return true;
    }

    boolean namespace(Context context, DeclarationList declList) throws ParserException {
        String str;
        if (!this.tokens.get().match(Token.NAMESPACE)) {
            return false;
        }
        Declaration decl = new Declaration();
        String spacing = this.tokens.get().spacing;
        String name = null;
        this.tokens.next();
        while (this.tokens.get().match(5)) {
            name = (name != null ? name : HttpUrl.FRAGMENT_ENCODE_SET) + this.tokens.get().value;
            if (this.tokens.next().match("::")) {
                name = name + this.tokens.get();
                this.tokens.next();
            }
        }
        if (this.tokens.get().match('=')) {
            if (this.tokens.next().match("::")) {
                this.tokens.next();
            }
            Type type = type(context);
            context.namespaceMap.put(name, type.cppName);
            this.tokens.get().expect(';');
            this.tokens.next();
            return true;
        }
        this.tokens.get().expect('{');
        this.tokens.next();
        if (this.tokens.get().spacing.indexOf(10) < 0) {
            this.tokens.get().spacing = spacing;
        }
        Context context2 = new Context(context);
        if (name == null) {
            str = context2.namespace;
        } else {
            str = context2.namespace != null ? context2.namespace + "::" + name : name;
        }
        context2.namespace = str;
        declarations(context2, declList);
        decl.text += this.tokens.get().expect('}').spacing;
        this.tokens.next();
        declList.add(decl);
        return true;
    }

    boolean extern(Context context, DeclarationList declList) throws ParserException {
        if (!this.tokens.get().match(Token.EXTERN) || !this.tokens.get(1).match(3)) {
            return false;
        }
        String spacing = this.tokens.get().spacing;
        Declaration decl = new Declaration();
        this.tokens.next().expect("\"C\"", "\"C++\"");
        if (!this.tokens.next().match('{')) {
            this.tokens.get().spacing = spacing;
            declList.add(decl);
            return true;
        }
        this.tokens.next();
        declarations(context, declList);
        this.tokens.get().expect('}');
        this.tokens.next();
        declList.add(decl);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:111:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:112:0x0407  */
    /* JADX WARN: Code duplicated, block: B:117:0x043c  */
    /* JADX WARN: Code duplicated, block: B:134:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x033f  */
    void declarations(Context context, DeclarationList declList) throws ParserException {
        String spacing;
        String str;
        Token token = this.tokens.get();
        while (true) {
            Token token2 = token;
            if (!token2.match(Token.EOF, '}')) {
                if (token2.match(Token.PRIVATE, Token.PROTECTED, Token.PUBLIC) && this.tokens.get(1).match(':')) {
                    context.inaccessible = !token2.match(Token.PUBLIC);
                    this.tokens.next();
                    this.tokens.next();
                } else {
                    Context ctx = context;
                    String comment = commentBefore();
                    Token token3 = this.tokens.get();
                    String spacing2 = token3.spacing;
                    TemplateMap map = template(ctx);
                    if (map != null) {
                        token3 = this.tokens.get();
                        token3.spacing = spacing2;
                        ctx = new Context(ctx);
                        ctx.templateMap = map;
                    }
                    Declaration decl = new Declaration();
                    if (comment != null && comment.length() > 0) {
                        decl.inaccessible = ctx.inaccessible;
                        decl.text = comment;
                        decl.comment = true;
                        declList.add(decl);
                    }
                    int startIndex = this.tokens.index;
                    declList.infoMap = this.infoMap;
                    declList.context = ctx;
                    declList.templateMap = map;
                    declList.infoIterator = null;
                    declList.spacing = null;
                    do {
                        if (map != null && declList.infoIterator != null) {
                            Info info = declList.infoIterator.next();
                            if (info != null) {
                                Type type = new Parser(this, info.cppNames[0]).type(context);
                                if (type.arguments != null && type.arguments.length <= map.size()) {
                                    int count = 0;
                                    for (Map.Entry<String, Type> e : map.entrySet()) {
                                        e.setValue(null);
                                        if (count < type.arguments.length) {
                                            int i = count;
                                            count++;
                                            Type t = type.arguments[i];
                                            String s = t.cppName;
                                            if (t.constValue && !s.startsWith("const ")) {
                                                s = "const " + s;
                                            }
                                            if (t.indirections > 0) {
                                                for (int i2 = 0; i2 < t.indirections; i2++) {
                                                    s = s + "*";
                                                }
                                            }
                                            if (t.reference) {
                                                s = s + "&";
                                            }
                                            if (t.rvalue) {
                                                s = s + "&&";
                                            }
                                            if (t.constPointer && !s.endsWith(" const")) {
                                                s = s + " const";
                                            }
                                            t.cppName = s;
                                            e.setValue(t);
                                        }
                                    }
                                    this.tokens.index = startIndex;
                                    if (!this.tokens.get().match(';')) {
                                        spacing = this.tokens.get().spacing;
                                        if (attribute() != null) {
                                            this.tokens.get().spacing = spacing;
                                        } else {
                                            StringBuilder sbAppend = new StringBuilder().append(token3.file).append(":").append(token3.lineNumber).append(":");
                                            if (token3.text != null) {
                                                str = "\"" + token3.text + "\": ";
                                            } else {
                                                str = HttpUrl.FRAGMENT_ENCODE_SET;
                                            }
                                            throw new ParserException(sbAppend.append(str).append("Could not parse declaration at '").append(token3).append("'").toString());
                                        }
                                    }
                                    while (this.tokens.get().match(';')) {
                                        this.tokens.next();
                                    }
                                }
                            }
                        } else if (declList.infoIterator != null) {
                            Info info2 = declList.infoIterator.next();
                            if (info2 != null) {
                                if (info2.cppNames != null && info2.cppNames.length > 0 && info2.cppNames[0].startsWith("const ") && info2.pointerTypes != null && info2.pointerTypes.length > 0) {
                                    ctx = new Context(ctx);
                                    ctx.constName = removeAnnotations(info2.pointerTypes[0]);
                                    ctx.constBaseName = info2.base != null ? info2.base : "Pointer";
                                }
                                this.tokens.index = startIndex;
                                if (!this.tokens.get().match(';')) {
                                    spacing = this.tokens.get().spacing;
                                    if (attribute() != null) {
                                        this.tokens.get().spacing = spacing;
                                    } else {
                                        StringBuilder sbAppend2 = new StringBuilder().append(token3.file).append(":").append(token3.lineNumber).append(":");
                                        if (token3.text != null) {
                                            str = "\"" + token3.text + "\": ";
                                        } else {
                                            str = HttpUrl.FRAGMENT_ENCODE_SET;
                                        }
                                        throw new ParserException(sbAppend2.append(str).append("Could not parse declaration at '").append(token3).append("'").toString());
                                    }
                                }
                                while (this.tokens.get().match(';')) {
                                    this.tokens.next();
                                }
                            }
                        } else {
                            if (!this.tokens.get().match(';') && !macro(ctx, declList) && !extern(ctx, declList) && !namespace(ctx, declList) && !enumeration(ctx, declList) && !group(ctx, declList) && !typedef(ctx, declList) && !using(ctx, declList) && !function(ctx, declList) && !variable(ctx, declList)) {
                                spacing = this.tokens.get().spacing;
                                if (attribute() != null) {
                                    this.tokens.get().spacing = spacing;
                                } else {
                                    StringBuilder sbAppend3 = new StringBuilder().append(token3.file).append(":").append(token3.lineNumber).append(":");
                                    if (token3.text != null) {
                                        str = "\"" + token3.text + "\": ";
                                    } else {
                                        str = HttpUrl.FRAGMENT_ENCODE_SET;
                                    }
                                    throw new ParserException(sbAppend3.append(str).append("Could not parse declaration at '").append(token3).append("'").toString());
                                }
                            }
                            while (this.tokens.get().match(';') && !this.tokens.get().match(Token.EOF)) {
                                this.tokens.next();
                            }
                        }
                        if (declList.infoIterator == null) {
                            break;
                        }
                    } while (declList.infoIterator.hasNext());
                }
                token = this.tokens.get();
            } else {
                String comment2 = commentBefore() + (this.tokens.get().match(Token.EOF) ? this.tokens.get().spacing : HttpUrl.FRAGMENT_ENCODE_SET);
                Declaration decl2 = new Declaration();
                if (comment2.length() > 0) {
                    decl2.text = comment2;
                    decl2.comment = true;
                    declList.add(decl2);
                    return;
                }
                return;
            }
        }
    }

    void parse(Context context, DeclarationList declList, String[] includePath, String include, boolean isCFile) throws ParserException, IOException {
        List<Token> tokenList = new ArrayList<>();
        File file = null;
        String filename = include;
        if (filename == null || filename.length() == 0) {
            return;
        }
        if (filename.startsWith("<") && filename.endsWith(">")) {
            filename = filename.substring(1, filename.length() - 1);
        } else {
            File f = new File(filename);
            if (f.exists()) {
                file = f;
            }
        }
        if (file == null && includePath != null) {
            for (String path : includePath) {
                File f2 = Loader.getCanonicalFile(new File(path, filename));
                if (f2.exists()) {
                    file = f2;
                    break;
                }
            }
        }
        if (file == null) {
            file = new File(filename);
        }
        Info info = this.infoMap.getFirst(file.getName());
        if (info != null && info.skip && info.linePatterns == null) {
            return;
        }
        if (!file.exists()) {
            throw new FileNotFoundException("Could not parse \"" + file + "\": File does not exist");
        }
        this.logger.info("Parsing " + file);
        Token token = new Token();
        token.type = 4;
        token.value = "\n// Parsed from " + include + "\n\n";
        tokenList.add(token);
        Tokenizer tokenizer = new Tokenizer(file, this.encoding);
        if (info != null && info.linePatterns != null) {
            tokenizer.filterLines(info.linePatterns, info.skip);
        }
        while (true) {
            Token token2 = tokenizer.nextToken();
            if (token2.isEmpty()) {
                break;
            }
            if (token2.type == -1) {
                token2.type = 4;
            }
            tokenList.add(token2);
        }
        if (this.lineSeparator == null) {
            this.lineSeparator = tokenizer.lineSeparator;
        }
        tokenizer.close();
        Token token3 = new Token(Token.EOF);
        token3.spacing = "\n";
        token3.file = file;
        token3.lineNumber = tokenList.get(tokenList.size() - 1).lineNumber;
        tokenList.add(token3);
        this.tokens = new TokenIndexer(this.infoMap, (Token[]) tokenList.toArray(new Token[0]), isCFile);
        context.objectify |= info != null && info.objectify;
        declarations(context, declList);
    }

    public File[] parse(String outputDirectory, String[] classPath, Class cls) throws ParserException, IOException {
        return parse(new File(outputDirectory), classPath, cls);
    }

    public File[] parse(File outputDirectory, String[] classPath, Class cls) throws ParserException, IOException {
        ClassProperties allProperties = Loader.loadProperties(cls, this.properties, true);
        ClassProperties clsProperties = Loader.loadProperties(cls, this.properties, false);
        Set<String> excludes = new HashSet<>(allProperties.get("platform.exclude"));
        Set<String> cIncludes = new HashSet<>(allProperties.get("platform.cinclude"));
        List<String> clsIncludes = new ArrayList<>();
        clsIncludes.addAll(clsProperties.get("platform.cinclude"));
        clsIncludes.addAll(clsProperties.get("platform.include"));
        List<String> allIncludes = new ArrayList<>();
        allIncludes.addAll(allProperties.get("platform.cinclude"));
        allIncludes.addAll(allProperties.get("platform.include"));
        List<String> allTargets = allProperties.get("target");
        List<String> allGlobals = allProperties.get("global");
        List<String> clsTargets = clsProperties.get("target");
        List<String> clsGlobals = clsProperties.get("global");
        List<String> clsHelpers = clsProperties.get("helper");
        String target = clsTargets.get(clsTargets.size() - 1);
        String global = clsGlobals.get(clsGlobals.size() - 1);
        List<Class> allInherited = allProperties.getInheritedClasses();
        this.infoMap = new InfoMap();
        for (Class c : allInherited) {
            try {
                InfoMapper infoMapper = (InfoMapper) c.newInstance();
                if (infoMapper instanceof BuildEnabled) {
                    ((BuildEnabled) infoMapper).init(this.logger, this.properties, this.encoding);
                }
                infoMapper.map(this.infoMap);
            } catch (ClassCastException | IllegalAccessException | InstantiationException e) {
            }
        }
        this.leafInfoMap = new InfoMap();
        try {
            InfoMapper infoMapper2 = (InfoMapper) cls.newInstance();
            if (infoMapper2 instanceof BuildEnabled) {
                ((BuildEnabled) infoMapper2).init(this.logger, this.properties, this.encoding);
            }
            infoMapper2.map(this.leafInfoMap);
        } catch (ClassCastException | IllegalAccessException | InstantiationException e2) {
        }
        this.infoMap.putAll(this.leafInfoMap);
        String version = Parser.class.getPackage().getImplementationVersion();
        if (version == null) {
            version = "unknown";
        }
        int n = global.lastIndexOf(46);
        String text = HttpUrl.FRAGMENT_ENCODE_SET;
        String header = "// Targeted by JavaCPP version " + version + ": DO NOT EDIT THIS FILE\n\n";
        String targetHeader = header + "package " + target + ";\n\n";
        String globalHeader = header + (n >= 0 ? "package " + global.substring(0, n) + ";\n\n" : HttpUrl.FRAGMENT_ENCODE_SET);
        List<Info> infoList = this.leafInfoMap.get((String) null);
        boolean objectify = false;
        for (Info info : infoList) {
            if (info != null) {
                objectify |= info.objectify;
                if (info.javaText != null && info.javaText.startsWith("import")) {
                    text = text + info.javaText + "\n";
                }
            }
        }
        if (!target.equals(global) && !targetHeader.equals(globalHeader)) {
            globalHeader = globalHeader + "import " + target + ".*;\n\n";
        }
        String text2 = text + "import java.nio.*;\nimport org.bytedeco.javacpp.*;\nimport org.bytedeco.javacpp.annotation.*;\n\n";
        for (int i = 0; i < allTargets.size(); i++) {
            if (!target.equals(allTargets.get(i))) {
                if (allTargets.get(i).equals(allGlobals.get(i))) {
                    text2 = text2 + "import static " + allTargets.get(i) + ".*;\n";
                } else {
                    text2 = text2 + "import " + allTargets.get(i) + ".*;\nimport static " + allGlobals.get(i) + ".*;\n";
                }
            }
        }
        if (allTargets.size() > 1) {
            text2 = text2 + "\n";
        }
        CharSequence globalText = globalHeader + text2 + "public class " + global.substring(n + 1) + " extends " + ((clsHelpers.size() <= 0 || clsIncludes.size() <= 0) ? cls.getCanonicalName() : clsHelpers.get(0)) + " {\n    static { Loader.load(); }\n";
        String targetPath = target.replace('.', File.separatorChar);
        String globalPath = global.replace('.', File.separatorChar);
        File targetDir = new File(outputDirectory, targetPath);
        File globalFile = new File(outputDirectory, globalPath + ".java");
        this.logger.info("Targeting " + globalFile);
        Context context = new Context();
        context.infoMap = this.infoMap;
        context.objectify = objectify;
        String[] includePath = classPath;
        int n2 = globalPath.lastIndexOf(File.separatorChar);
        if (n2 >= 0) {
            includePath = (String[]) classPath.clone();
            for (int i2 = 0; i2 < includePath.length; i2++) {
                int i3 = i2;
                includePath[i3] = includePath[i3] + File.separator + globalPath.substring(0, n2);
            }
        }
        List<String> paths = allProperties.get("platform.includepath");
        for (String s : allProperties.get("platform.includeresource")) {
            for (File f : Loader.cacheResources(s)) {
                paths.add(Loader.getCanonicalPath(f));
            }
        }
        if (clsIncludes.size() == 0) {
            this.logger.info("Nothing targeted for " + globalFile);
            return null;
        }
        String[] includePaths = (String[]) paths.toArray(new String[paths.size() + includePath.length]);
        System.arraycopy(includePath, 0, includePaths, paths.size(), includePath.length);
        DeclarationList declList = new DeclarationList();
        for (String include : allIncludes) {
            if (!clsIncludes.contains(include)) {
                boolean isCFile = cIncludes.contains(include);
                try {
                    parse(context, declList, includePaths, include, isCFile);
                } catch (FileNotFoundException e3) {
                    if (excludes.contains(include)) {
                        this.logger.warn(e3.toString());
                    } else {
                        throw e3;
                    }
                }
            }
        }
        DeclarationList declList2 = new DeclarationList(declList);
        if (clsIncludes.size() > 0) {
            containers(context, declList2);
            for (String include2 : clsIncludes) {
                if (allIncludes.contains(include2)) {
                    boolean isCFile2 = cIncludes.contains(include2);
                    try {
                        parse(context, declList2, includePaths, include2, isCFile2);
                    } catch (FileNotFoundException e4) {
                        if (excludes.contains(include2)) {
                            this.logger.warn(e4.toString());
                        } else {
                            throw e4;
                        }
                    }
                }
            }
        }
        if (declList2.size() == 0) {
            this.logger.info("Nothing targeted for " + globalFile);
            return null;
        }
        File globalDir = globalFile.getParentFile();
        if (!target.equals(global)) {
            targetDir.mkdirs();
        }
        if (globalDir != null) {
            globalDir.mkdirs();
        }
        ArrayList<File> outputFiles = new ArrayList<>();
        outputFiles.add(globalFile);
        Writer out = this.encoding != null ? new EncodingFileWriter(globalFile, this.encoding, this.lineSeparator) : new EncodingFileWriter(globalFile, this.lineSeparator);
        try {
            out.append(globalText);
            for (Info info2 : infoList) {
                if (info2.javaText != null && !info2.javaText.startsWith("import")) {
                    out.append(info2.javaText + "\n");
                }
            }
            Declaration prevd = null;
            for (Declaration d : declList2) {
                if (!target.equals(global) && d.type != null && d.type.javaName != null && d.type.javaName.length() > 0) {
                    String shortName = d.type.javaName.substring(d.type.javaName.lastIndexOf(46) + 1);
                    File javaFile = new File(targetDir, shortName + ".java");
                    if (prevd != null && !prevd.comment) {
                        out.append(prevd.text);
                    }
                    out.append("\n// Targeting " + globalDir.toPath().relativize(javaFile.toPath()) + "\n\n");
                    this.logger.info("Targeting " + javaFile);
                    String javaText = targetHeader + text2 + "import static " + global + ".*;\n" + ((prevd == null || !prevd.comment) ? HttpUrl.FRAGMENT_ENCODE_SET : prevd.text) + d.text.replace("public static class " + shortName + " ", "@Properties(inherit = " + cls.getCanonicalName() + ".class)\npublic class " + shortName + " ") + "\n";
                    outputFiles.add(javaFile);
                    String javaText2 = javaText.replace("\n", this.lineSeparator).replace("\\u", "\\u005Cu");
                    Files.write(javaFile.toPath(), this.encoding != null ? javaText2.getBytes(this.encoding) : javaText2.getBytes(), new OpenOption[0]);
                    prevd = null;
                } else {
                    if (prevd != null) {
                        out.append(prevd.text);
                    }
                    prevd = d;
                }
            }
            if (prevd != null) {
                out.append(prevd.text);
            }
            out.append("\n}\n").close();
            if (out != null) {
                out.close();
            }
            return (File[]) outputFiles.toArray(new File[0]);
        } catch (Throwable th) {
            if (out != null) {
                try {
                    out.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
