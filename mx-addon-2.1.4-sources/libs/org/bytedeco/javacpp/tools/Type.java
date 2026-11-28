package org.bytedeco.javacpp.tools;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Type.class */
class Type {
    int indirections;
    boolean anonymous;
    boolean constExpr;
    boolean constPointer;
    boolean constValue;
    boolean constructor;
    boolean destructor;
    boolean operator;
    boolean simple;
    boolean staticMember;
    boolean using;
    boolean reference;
    boolean rvalue;
    boolean value;
    boolean friend;
    boolean typedef;
    boolean virtual;
    String annotations;
    String cppName;
    String javaName;
    String[] javaNames;
    Type[] arguments;
    Attribute[] attributes;

    Type() {
        this.indirections = 0;
        this.anonymous = false;
        this.constExpr = false;
        this.constPointer = false;
        this.constValue = false;
        this.constructor = false;
        this.destructor = false;
        this.operator = false;
        this.simple = false;
        this.staticMember = false;
        this.using = false;
        this.reference = false;
        this.rvalue = false;
        this.value = false;
        this.friend = false;
        this.typedef = false;
        this.virtual = false;
        this.annotations = HttpUrl.FRAGMENT_ENCODE_SET;
        this.cppName = HttpUrl.FRAGMENT_ENCODE_SET;
        this.javaName = HttpUrl.FRAGMENT_ENCODE_SET;
        this.javaNames = null;
        this.arguments = null;
        this.attributes = null;
    }

    Type(String name) {
        this.indirections = 0;
        this.anonymous = false;
        this.constExpr = false;
        this.constPointer = false;
        this.constValue = false;
        this.constructor = false;
        this.destructor = false;
        this.operator = false;
        this.simple = false;
        this.staticMember = false;
        this.using = false;
        this.reference = false;
        this.rvalue = false;
        this.value = false;
        this.friend = false;
        this.typedef = false;
        this.virtual = false;
        this.annotations = HttpUrl.FRAGMENT_ENCODE_SET;
        this.cppName = HttpUrl.FRAGMENT_ENCODE_SET;
        this.javaName = HttpUrl.FRAGMENT_ENCODE_SET;
        this.javaNames = null;
        this.arguments = null;
        this.attributes = null;
        this.javaName = name;
        this.cppName = name;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Type other = (Type) obj;
            return this.cppName.equals(other.cppName) && this.javaName.equals(other.javaName);
        }
        return false;
    }

    public int hashCode() {
        return this.cppName.hashCode() ^ this.javaName.hashCode();
    }

    String signature() {
        String sig = HttpUrl.FRAGMENT_ENCODE_SET;
        for (char c : this.javaName.substring(this.javaName.lastIndexOf(32) + 1).toCharArray()) {
            sig = sig + (Character.isJavaIdentifierPart(c) ? c : '_');
        }
        return sig;
    }
}
