package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/SystemTime.class */
@Name({"std::chrono::time_point<std::chrono::system_clock>"})
@Properties(inherit = {chrono.class})
public class SystemTime extends Pointer {
    private native void allocate();

    private native void allocate(@Const @ByRef SystemDuration systemDuration);

    @ByVal
    public native SystemDuration time_since_epoch();

    @ByRef
    @Name({"operator +="})
    public native SystemTime addPut(@Const @ByRef SystemDuration systemDuration);

    @ByRef
    @Name({"operator -="})
    public native SystemTime subtractPut(@Const @ByRef SystemDuration systemDuration);

    @ByVal
    public static native SystemTime min();

    @ByVal
    public static native SystemTime max();

    public SystemTime() {
        allocate();
    }

    public SystemTime(SystemDuration d) {
        allocate(d);
    }
}
