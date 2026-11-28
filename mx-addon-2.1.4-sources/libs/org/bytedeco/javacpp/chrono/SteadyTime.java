package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/SteadyTime.class */
@Name({"std::chrono::time_point<std::chrono::steady_clock>"})
@Properties(inherit = {chrono.class})
public class SteadyTime extends Pointer {
    private native void allocate();

    private native void allocate(@Const @ByRef SteadyDuration steadyDuration);

    @ByVal
    public native SteadyDuration time_since_epoch();

    @ByRef
    @Name({"operator +="})
    public native SteadyTime addPut(@Const @ByRef SteadyDuration steadyDuration);

    @ByRef
    @Name({"operator -="})
    public native SteadyTime subtractPut(@Const @ByRef SteadyDuration steadyDuration);

    @ByVal
    public static native SteadyTime min();

    @ByVal
    public static native SteadyTime max();

    public SteadyTime() {
        allocate();
    }

    public SteadyTime(SteadyDuration d) {
        allocate(d);
    }
}
