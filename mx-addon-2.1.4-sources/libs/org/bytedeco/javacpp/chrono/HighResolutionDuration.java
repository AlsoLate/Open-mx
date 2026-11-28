package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/HighResolutionDuration.class */
@Name({"std::chrono::high_resolution_clock::duration"})
@Properties(inherit = {chrono.class})
public class HighResolutionDuration extends Pointer {
    private native void allocate();

    private native void allocate(long j);

    @ByRef
    @Name({"operator="})
    public native HighResolutionDuration put(@Const @ByRef HighResolutionDuration highResolutionDuration);

    @ByVal
    @Name({"operator-"})
    public native HighResolutionDuration negate();

    @ByRef
    @Name({"operator++"})
    public native HighResolutionDuration increment();

    @ByRef
    @Name({"operator--"})
    public native HighResolutionDuration decrement();

    @ByRef
    @Name({"operator+="})
    public native HighResolutionDuration addPut(@Const @ByRef HighResolutionDuration highResolutionDuration);

    @ByRef
    @Name({"operator-="})
    public native HighResolutionDuration subtractPut(@Const @ByRef HighResolutionDuration highResolutionDuration);

    @ByRef
    @Name({"operator*="})
    public native HighResolutionDuration multiplyPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native HighResolutionDuration modPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native HighResolutionDuration modPut(@Const @ByRef HighResolutionDuration highResolutionDuration);

    public native long count();

    @ByVal
    @Name({"zero"})
    public static native HighResolutionDuration zero_();

    @ByVal
    public static native HighResolutionDuration min();

    @ByVal
    public static native HighResolutionDuration max();

    public HighResolutionDuration() {
        allocate();
    }

    public HighResolutionDuration(long r) {
        allocate(r);
    }
}
