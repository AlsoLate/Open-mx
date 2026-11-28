package org.bytedeco.javacpp.tools;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Context.class */
class Context {
    String namespace;
    String baseType;
    String cppName;
    String javaName;
    String constName;
    String constBaseName;
    boolean immutable;
    boolean inaccessible;
    boolean beanify;
    boolean objectify;
    boolean upcast;
    boolean virtualize;
    Declarator variable;
    InfoMap infoMap;
    TemplateMap templateMap;
    List<String> usingList;
    Map<String, String> namespaceMap;

    Context() {
        this.namespace = null;
        this.baseType = null;
        this.cppName = null;
        this.javaName = null;
        this.constName = null;
        this.constBaseName = null;
        this.immutable = false;
        this.inaccessible = false;
        this.beanify = false;
        this.objectify = false;
        this.upcast = false;
        this.virtualize = false;
        this.variable = null;
        this.infoMap = null;
        this.templateMap = null;
        this.usingList = null;
        this.namespaceMap = null;
        this.usingList = new ArrayList();
        this.namespaceMap = new HashMap();
    }

    Context(Context c) {
        this.namespace = null;
        this.baseType = null;
        this.cppName = null;
        this.javaName = null;
        this.constName = null;
        this.constBaseName = null;
        this.immutable = false;
        this.inaccessible = false;
        this.beanify = false;
        this.objectify = false;
        this.upcast = false;
        this.virtualize = false;
        this.variable = null;
        this.infoMap = null;
        this.templateMap = null;
        this.usingList = null;
        this.namespaceMap = null;
        this.namespace = c.namespace;
        this.baseType = c.baseType;
        this.cppName = c.cppName;
        this.javaName = c.javaName;
        this.constName = c.constName;
        this.constBaseName = c.constBaseName;
        this.immutable = c.immutable;
        this.inaccessible = c.inaccessible;
        this.beanify = c.beanify;
        this.objectify = c.objectify;
        this.upcast = c.upcast;
        this.virtualize = c.virtualize;
        this.variable = c.variable;
        this.infoMap = c.infoMap;
        this.templateMap = c.templateMap;
        this.usingList = c.usingList;
        this.namespaceMap = c.namespaceMap;
    }

    String[] qualify(String cppName) {
        return qualify(cppName, null);
    }

    String[] qualify(String cppName, String parameters) {
        if (cppName == null || cppName.length() == 0) {
            return new String[0];
        }
        if (cppName.startsWith("::")) {
            return new String[]{cppName.substring(2)};
        }
        for (Map.Entry<String, String> e : this.namespaceMap.entrySet()) {
            cppName = cppName.replaceAll(e.getKey() + "::", e.getValue() + "::");
        }
        List<String> names = new ArrayList<>();
        String ns = this.namespace != null ? this.namespace : HttpUrl.FRAGMENT_ENCODE_SET;
        String prefix = this.infoMap.normalize(cppName, false, true);
        while (ns != null) {
            String name = ns.length() > 0 ? ns + "::" + cppName : cppName;
            if (parameters != null && name.endsWith(parameters)) {
                name = name.substring(0, name.length() - parameters.length());
            }
            if (!name.endsWith(">")) {
                for (TemplateMap map = this.templateMap; map != null; map = map.parent) {
                    String name2 = map.getName();
                    if (parameters != null && name2 != null && name2.endsWith(parameters)) {
                        name2 = name2.substring(0, name2.length() - parameters.length());
                    }
                    if (name.equals(name2)) {
                        String args = "<";
                        String separator = HttpUrl.FRAGMENT_ENCODE_SET;
                        for (Type t : map.values()) {
                            if (t != null) {
                                args = args + separator + t.cppName;
                                separator = ",";
                            }
                        }
                        names.add(name + args + (args.endsWith(">") ? " >" : ">") + (parameters != null ? parameters : HttpUrl.FRAGMENT_ENCODE_SET));
                        break;
                    }
                }
            }
            names.add(name);
            for (String s : this.usingList) {
                int i = s.lastIndexOf("::") + 2;
                String ns2 = ns.length() > 0 ? ns + "::" + s.substring(0, i) : s.substring(0, i);
                String suffix = s.substring(i);
                if (suffix.length() == 0 || prefix.equals(suffix)) {
                    names.add(ns2 + cppName);
                }
            }
            String ns3 = this.infoMap.normalize(ns, false, true);
            int i2 = ns3.lastIndexOf("::");
            ns = i2 >= 0 ? ns3.substring(0, i2) : ns3.length() > 0 ? HttpUrl.FRAGMENT_ENCODE_SET : null;
        }
        return (String[]) names.toArray(new String[names.size()]);
    }

    String shorten(String javaName) {
        if (this.javaName != null) {
            int lastDot = 0;
            String s2 = this.javaName + '.';
            for (int i = 0; i < javaName.length() && i < s2.length() && javaName.charAt(i) == s2.charAt(i); i++) {
                if (javaName.charAt(i) == '.') {
                    lastDot = i;
                }
            }
            if (lastDot > 0) {
                javaName = javaName.substring(lastDot + 1);
            }
        }
        return javaName;
    }
}
