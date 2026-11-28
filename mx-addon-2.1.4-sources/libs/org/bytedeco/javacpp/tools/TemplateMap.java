package org.bytedeco.javacpp.tools;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/TemplateMap.class */
class TemplateMap extends LinkedHashMap<String, Type> {
    TemplateMap parent;
    Type type = null;
    Declarator declarator = null;
    boolean variadic = false;

    TemplateMap(TemplateMap parent) {
        this.parent = null;
        this.parent = parent;
    }

    String getName() {
        if (this.type != null) {
            return this.type.cppName;
        }
        if (this.declarator != null) {
            return this.declarator.cppName;
        }
        return null;
    }

    boolean empty() {
        for (Type t : values()) {
            if (t != null) {
                return false;
            }
        }
        return true;
    }

    boolean full() {
        for (Type t : values()) {
            if (t == null) {
                return false;
            }
        }
        return true;
    }

    Type get(String key) {
        Type value = (Type) super.get((Object) key);
        if (value == null && this.parent != null) {
            return this.parent.get(key);
        }
        return value;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        String s = "<";
        for (Map.Entry<String, Type> e : entrySet()) {
            if (s.length() > 1) {
                s = s + ",";
            }
            Type t = e.getValue();
            s = s + (t != null ? t.cppName : e.getKey());
        }
        if (s.endsWith(">")) {
            s = s + " ";
        }
        return s + ">";
    }
}
