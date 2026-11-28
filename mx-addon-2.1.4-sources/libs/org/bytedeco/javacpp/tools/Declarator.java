package org.bytedeco.javacpp.tools;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Declarator.class */
class Declarator {
    Type type = null;
    Parameters parameters = null;
    Declaration definition = null;
    int infoNumber = 0;
    int indices = 0;
    int indirections = 0;
    boolean constPointer = false;
    boolean operator = false;
    boolean reference = false;
    boolean rvalue = false;
    String cppName = HttpUrl.FRAGMENT_ENCODE_SET;
    String javaName = HttpUrl.FRAGMENT_ENCODE_SET;
    String signature = HttpUrl.FRAGMENT_ENCODE_SET;

    Declarator() {
    }
}
