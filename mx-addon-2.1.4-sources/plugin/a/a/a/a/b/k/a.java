package a.a.a.a.b.k;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/k/a.class */
public final class a {
    private static volatile String b;
    private static volatile boolean c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f67a = null;
    public static boolean $skidonion$1393372699;

    private static String e(String json, String key) {
        String str = "\"" + key + "\":";
        int iIndexOf = json.indexOf(str);
        if (iIndexOf < 0) {
            return null;
        }
        int length = iIndexOf + str.length();
        while (length < json.length() && Character.isWhitespace(json.charAt(length))) {
            length++;
        }
        if (length >= json.length() || json.charAt(length) != '\"') {
            return null;
        }
        int i = length + 1;
        StringBuilder sb = new StringBuilder();
        while (i < json.length()) {
            char cCharAt = json.charAt(i);
            if (cCharAt == '\\') {
                if (i + 1 < json.length()) {
                    sb.append(json.charAt(i + 1));
                }
                i += 2;
            } else {
                if (cCharAt == '\"') {
                    break;
                }
                sb.append(cCharAt);
                i++;
            }
        }
        return sb.toString();
    }

    static {
        ___.___(320, a.class);
        ____.___320_10(a.class);
    }

    private static native String h(String fingerprint);

    private static native String g(String key, String value);

    private static native boolean f(String value);

    private static String c() {
        try {
            String strD = d();
            if (strD == null || strD.isEmpty()) {
                return (String) j((char) (-776536061));
            }
            String[] strArr = {(String) j((char) 1940652055), (String) j((char) 204210200), (String) j((char) (-479789031)), (String) j((char) 412745754), (String) j((char) (-1467154426)), (String) j((char) (-638255100))};
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                String strE = e(strD, str);
                if (f(strE)) {
                    if (sb.length() > 0) {
                        sb.append('|');
                    }
                    sb.append(str).append('=').append(g(str, strE));
                }
            }
            return sb.length() == 0 ? (String) j((char) (-541261821)) : h(sb.toString());
        } catch (Throwable th) {
            return (String) j((char) (-966459389));
        }
    }

    private a() {
    }

    public static String a() {
        String str = b;
        if (str != null) {
            return str;
        }
        synchronized (f67a) {
            if (b != null) {
                return b;
            }
            b = c();
            return b;
        }
    }

    private static String d() throws Exception {
        ProcessBuilder processBuilder = new ProcessBuilder((String) j((char) 1456930844), (String) j((char) (-1943928803)), (String) j((char) 587923486), (String) j((char) 345440287), (String) j((char) 2054225947));
        processBuilder.redirectErrorStream(true);
        Process processStart = processBuilder.start();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream inputStream = processStart.getInputStream();
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            if (inputStream != null) {
                inputStream.close();
            }
            processStart.waitFor();
            return byteArrayOutputStream.toString(StandardCharsets.UTF_8).trim();
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void b() {
        if (b != null || c) {
            return;
        }
        c = true;
        Thread thread = new Thread(() -> {
            try {
                a();
                boolean z = false;
            } finally {
                c = false;
            }
        }, (String) j((char) (-671809504)));
        thread.setDaemon(true);
        thread.start();
    }

    private static native Object j(char c2);
}
