package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/SystemClock.class */
@Name({"std::chrono::system_clock"})
@Properties(inherit = {chrono.class})
public class SystemClock extends Pointer {
    @ByVal
    public static native SystemTime now();

    @Cast({"time_t"})
    public static native long to_time_t(@Const @ByRef SystemTime systemTime);

    @ByVal
    public static native SystemTime from_time_t(@Cast({"time_t"}) long j);
}
