package org.bytedeco.javacpp.tools;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/DeclarationList.class */
class DeclarationList extends ArrayList<Declaration> {
    InfoMap infoMap;
    Context context;
    TemplateMap templateMap;
    ListIterator<Info> infoIterator;
    String spacing;
    DeclarationList inherited;

    DeclarationList() {
        this.infoMap = null;
        this.context = null;
        this.templateMap = null;
        this.infoIterator = null;
        this.spacing = null;
        this.inherited = null;
    }

    DeclarationList(DeclarationList inherited) {
        this.infoMap = null;
        this.context = null;
        this.templateMap = null;
        this.infoIterator = null;
        this.spacing = null;
        this.inherited = null;
        this.inherited = inherited;
    }

    String rescan(String lines) {
        if (this.spacing == null) {
            return lines;
        }
        String text = HttpUrl.FRAGMENT_ENCODE_SET;
        Scanner scanner = new Scanner(lines);
        while (scanner.hasNextLine()) {
            try {
                text = text + this.spacing + scanner.nextLine();
                int newline = this.spacing.lastIndexOf(10);
                this.spacing = newline >= 0 ? this.spacing.substring(newline) : "\n";
            } catch (Throwable th) {
                try {
                    scanner.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        scanner.close();
        return text;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Declaration decl) {
        return add(decl, (String) null);
    }

    public boolean add(Declaration decl, String fullName) {
        Info info;
        boolean add = true;
        if (this.templateMap != null && this.templateMap.empty() && !decl.custom && (decl.type != null || decl.declarator != null)) {
            if (this.infoIterator == null) {
                TemplateMap templateMap = this.templateMap;
                Type type = decl.type;
                templateMap.type = type;
                TemplateMap templateMap2 = this.templateMap;
                Declarator dcl = decl.declarator;
                templateMap2.declarator = dcl;
                String[] strArr = new String[2];
                strArr[0] = fullName;
                strArr[1] = dcl != null ? dcl.type.constructor ? Parser.constructorName(dcl.cppName) : dcl.cppName : type.cppName;
                for (String name : strArr) {
                    if (name != null) {
                        List<Info> infoList = this.infoMap.get(name);
                        boolean hasJavaNameOrDefine = false;
                        for (Info info2 : infoList) {
                            hasJavaNameOrDefine |= (info2.javaNames != null && info2.javaNames.length > 0) || info2.define;
                        }
                        if (!decl.function || hasJavaNameOrDefine) {
                            this.infoIterator = infoList.size() > 0 ? new ArrayList(infoList).listIterator() : null;
                            break;
                        }
                    }
                }
            }
            add = false;
        } else if (this.infoMap != null && !decl.incomplete && decl.type != null && decl.type.cppName != null && this.infoIterator == null) {
            String constName = null;
            String name2 = null;
            List<Info> infoList2 = this.infoMap.get(decl.type.cppName);
            List<Info> constInfoList = this.infoMap.get("const " + decl.type.cppName);
            if (infoList2 != null && constInfoList != null && !infoList2.equals(constInfoList)) {
                for (Info info3 : infoList2) {
                    if (info3.pointerTypes != null && info3.pointerTypes.length > 0) {
                        name2 = info3.pointerTypes[0].substring(info3.pointerTypes[0].lastIndexOf(" ") + 1);
                        break;
                    }
                }
                for (Info info4 : constInfoList) {
                    if (info4.pointerTypes != null && info4.pointerTypes.length > 0) {
                        constName = info4.pointerTypes[0].substring(info4.pointerTypes[0].lastIndexOf(" ") + 1);
                        break;
                    }
                }
            }
            if (constName != null && name2 != null && !constName.equals(name2)) {
                infoList2.addAll(constInfoList);
                this.infoIterator = infoList2.size() > 0 ? infoList2.listIterator() : null;
                add = false;
            }
        }
        if (this.infoMap != null && decl.declarator != null && decl.declarator.type != null) {
            Info info5 = this.infoMap.getFirst(decl.declarator.type.cppName);
            if (info5 != null && info5.skip && info5.valueTypes == null && info5.pointerTypes == null) {
                add = false;
            } else if (decl.declarator.parameters != null) {
                for (Declarator d : decl.declarator.parameters.declarators) {
                    if (d != null && d.type != null && (info = this.infoMap.getFirst(d.type.cppName)) != null && info.skip && info.valueTypes == null && info.pointerTypes == null) {
                        add = false;
                        break;
                    }
                }
            }
        }
        if (decl.type != null && decl.type.javaName.equals("Pointer")) {
            add = false;
        }
        if (!add) {
            return false;
        }
        List<Declaration> stack = new ArrayList<>();
        ListIterator<Declaration> it = stack.listIterator();
        it.add(decl);
        it.previous();
        while (it.hasNext()) {
            Declarator dcl2 = it.next().declarator;
            if (dcl2 != null && dcl2.definition != null) {
                it.add(dcl2.definition);
                it.previous();
            }
            if (dcl2 != null && dcl2.parameters != null && dcl2.parameters.declarators != null) {
                for (Declarator d2 : dcl2.parameters.declarators) {
                    if (d2 != null && d2.definition != null) {
                        it.add(d2.definition);
                        it.previous();
                    }
                }
            }
        }
        boolean add2 = false;
        while (!stack.isEmpty()) {
            Declaration decl2 = stack.remove(stack.size() - 1);
            if (this.context != null) {
                decl2.inaccessible = this.context.inaccessible && (!this.context.virtualize || decl2.declarator == null || decl2.declarator.type == null || !decl2.declarator.type.virtual);
            }
            if (decl2.text.length() == 0) {
                decl2.inaccessible = true;
            }
            ListIterator<Declaration> it2 = listIterator();
            boolean found = false;
            while (it2.hasNext()) {
                Declaration d3 = it2.next();
                if (d3 != null && d3.signature != null && d3.signature.length() > 0 && d3.signature.equals(decl2.signature)) {
                    if ((d3.constMember && !decl2.constMember) || ((d3.inaccessible && !decl2.inaccessible) || (d3.incomplete && !decl2.incomplete))) {
                        it2.remove();
                    } else {
                        found = true;
                    }
                }
            }
            if (this.inherited != null) {
                ListIterator<Declaration> it3 = this.inherited.listIterator();
                while (it3.hasNext()) {
                    Declaration d4 = it3.next();
                    if (d4.signature.length() > 0 && d4.signature.equals(decl2.signature) && !d4.incomplete && decl2.incomplete) {
                        found = true;
                        break;
                    }
                }
            }
            if (!found) {
                decl2.text = rescan(decl2.text);
                super.add(decl2);
                add2 = true;
            }
        }
        return add2;
    }
}
