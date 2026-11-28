package org.bytedeco.javacpp.tools;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Declaration.class */
class Declaration {
    Type type = null;
    Declarator declarator = null;
    boolean abstractMember = false;
    boolean constMember = false;
    boolean inaccessible = false;
    boolean incomplete = false;
    boolean function = false;
    boolean variable = false;
    boolean comment = false;
    boolean custom = false;
    String signature = HttpUrl.FRAGMENT_ENCODE_SET;
    String text = HttpUrl.FRAGMENT_ENCODE_SET;

    Declaration() {
    }

    public String toString() {
        return this.text;
    }
}
