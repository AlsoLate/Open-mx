package org.bytedeco.javacpp.tools;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Logger.class */
public class Logger {
    static boolean debug;

    public static Logger create(Class cls) {
        String s = System.getProperty("org.bytedeco.javacpp.logger", HttpUrl.FRAGMENT_ENCODE_SET).toLowerCase();
        if (s.equals("slf4j") || s.equals("slf4jlogger")) {
            return new Slf4jLogger(cls);
        }
        return new Logger();
    }

    static {
        debug = false;
        String s = System.getProperty("org.bytedeco.javacpp.logger.debug", "false").toLowerCase();
        debug = s.equals("true") || s.equals("t") || s.equals(HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public boolean isDebugEnabled() {
        return debug;
    }

    public boolean isInfoEnabled() {
        return true;
    }

    public boolean isWarnEnabled() {
        return true;
    }

    public boolean isErrorEnabled() {
        return true;
    }

    public void debug(String s) {
        System.err.println("Debug: " + s);
    }

    public void info(String s) {
        System.err.println("Info: " + s);
    }

    public void warn(String s) {
        System.err.println("Warning: " + s);
    }

    public void error(String s) {
        System.err.println("Error: " + s);
    }
}
