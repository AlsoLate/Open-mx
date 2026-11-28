package org.bytedeco.javacpp.tools;

import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Slf4jLogger.class */
public class Slf4jLogger extends Logger {
    final org.slf4j.Logger logger;

    public Slf4jLogger(Class cls) {
        this.logger = LoggerFactory.getLogger(cls);
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public boolean isDebugEnabled() {
        return this.logger.isDebugEnabled();
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public boolean isInfoEnabled() {
        return this.logger.isInfoEnabled();
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public boolean isWarnEnabled() {
        return this.logger.isWarnEnabled();
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public boolean isErrorEnabled() {
        return this.logger.isErrorEnabled();
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public void debug(String s) {
        this.logger.debug(s);
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public void info(String s) {
        this.logger.info(s);
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public void warn(String s) {
        this.logger.warn(s);
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public void error(String s) {
        this.logger.error(s);
    }
}
