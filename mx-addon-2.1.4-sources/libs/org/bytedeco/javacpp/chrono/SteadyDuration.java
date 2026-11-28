package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/SteadyDuration.class */
@Name({"std::chrono::steady_clock::duration"})
@Properties(inherit = {chrono.class})
public class SteadyDuration extends Pointer {
    private native void allocate();

    private native void allocate(long j);

    @ByRef
    @Name({"operator="})
    public native SteadyDuration put(@Const @ByRef SteadyDuration steadyDuration);

    @ByVal
    @Name({"operator-"})
    public native SteadyDuration negate();

    @ByRef
    @Name({"operator++"})
    public native SteadyDuration increment();

    @ByRef
    @Name({"operator--"})
    public native SteadyDuration decrement();

    @ByRef
    @Name({"operator+="})
    public native SteadyDuration addPut(@Const @ByRef SteadyDuration steadyDuration);

    @ByRef
    @Name({"operator-="})
    public native SteadyDuration subtractPut(@Const @ByRef SteadyDuration steadyDuration);

    @ByRef
    @Name({"operator*="})
    public native SteadyDuration multiplyPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native SteadyDuration modPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native SteadyDuration modPut(@Const @ByRef SteadyDuration steadyDuration);

    public native long count();

    @ByVal
    @Name({"zero"})
    public static native SteadyDuration zero_();

    @ByVal
    public static native SteadyDuration min();

    @ByVal
    public static native SteadyDuration max();

    public SteadyDuration() {
        allocate();
    }

    public SteadyDuration(long r) {
        allocate(r);
    }
}
