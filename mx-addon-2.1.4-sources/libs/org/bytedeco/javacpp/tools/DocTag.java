package org.bytedeco.javacpp.tools;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/DocTag.class */
class DocTag {
    static String[][] docTagsStr = {new String[]{"\\\\", "\\\\"}, new String[]{"@", "{@literal @}"}, new String[]{"(?s)f\\[(.*?)[@\\\\]f\\]", "<pre>{@code \\\\[$1\\\\]}</pre>"}, new String[]{"(?s)f\\{([^\\}]*)\\}\\s*\\{(.*?)[@\\\\]f\\}", "<pre>{@code \\\\begin{$1}$2\\\\end{$1}}</pre>"}, new String[]{"(?s)f\\$(.*?)[@\\\\]f\\$", "{@code $1}"}, new String[]{"authors?\\b", "@author"}, new String[]{"deprecated\\b", "@deprecated"}, new String[]{"(?:exception|throws?)\\b", "@throws"}, new String[]{"param\\s*(\\[[a-z,\\s]+\\])\\s+([a-zA-Z\\$_]+)", "@param $2 $1"}, new String[]{"param\\b", "@param"}, new String[]{"(?:returns?|result)\\b", "@return"}, new String[]{"(?:see|sa)\\b", "@see"}, new String[]{"since\\b", "@since"}, new String[]{"version\\b", "@version"}};
    static DocTag[] docTags = new DocTag[docTagsStr.length];
    Pattern pattern;
    String replacement;

    static {
        for (int i = 0; i < docTagsStr.length; i++) {
            docTags[i] = new DocTag(docTagsStr[i][0], docTagsStr[i][1]);
        }
    }

    DocTag(String p, String r) {
        this.pattern = Pattern.compile(p);
        this.replacement = r;
    }
}
