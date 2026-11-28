package org.bytedeco.javacpp.tools;

import java.util.Properties;
import org.osgi.annotation.versioning.ConsumerType;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/BuildEnabled.class */
@ConsumerType
public interface BuildEnabled {
    void init(Logger logger, Properties properties, String str);
}
