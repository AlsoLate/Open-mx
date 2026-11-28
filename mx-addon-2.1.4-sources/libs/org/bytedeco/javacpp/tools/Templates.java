package org.bytedeco.javacpp.tools;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Templates.class */
class Templates {
    static final Pattern templatePattern = Pattern.compile("<[^<>=]*>");

    Templates() {
    }

    static String strip(String s) {
        Matcher m;
        do {
            m = templatePattern.matcher(s);
            s = m.replaceFirst(HttpUrl.FRAGMENT_ENCODE_SET);
        } while (!m.hitEnd());
        return s;
    }

    static boolean notExists(String s) {
        return strip(s).length() == s.length();
    }

    static List<String> splitNamespace(String s) {
        return splitNamespace(s, false);
    }

    static List<String> splitNamespace(String s, boolean returnParams) {
        String sTemplatesMasked;
        int start;
        String params;
        String str = s;
        while (true) {
            sTemplatesMasked = str;
            Matcher m = templatePattern.matcher(sTemplatesMasked);
            if (!m.find()) {
                break;
            }
            char[] c = new char[m.end() - m.start()];
            Arrays.fill(c, '.');
            str = sTemplatesMasked.substring(0, m.start()) + new String(c) + sTemplatesMasked.substring(m.end());
        }
        ArrayList<String> comps = new ArrayList<>();
        int pIndex = sTemplatesMasked.lastIndexOf(41);
        if (pIndex > 0) {
            int count = 1;
            while (true) {
                pIndex--;
                if (pIndex < 0) {
                    break;
                }
                char c2 = sTemplatesMasked.charAt(pIndex);
                if (c2 == ')') {
                    count++;
                } else if (c2 == '(') {
                    count--;
                    if (count == 0) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        int i = 0;
        while (true) {
            start = i;
            int i2 = sTemplatesMasked.indexOf("::", start);
            if (i2 < 0 || (i2 >= pIndex && pIndex != -1)) {
                break;
            }
            comps.add(s.substring(start, i2));
            i = i2 + 2;
        }
        if (pIndex >= 0) {
            comps.add(s.substring(start, pIndex));
            params = s.substring(pIndex);
        } else {
            comps.add(s.substring(start));
            params = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (returnParams) {
            comps.add(params);
        }
        return comps;
    }
}
