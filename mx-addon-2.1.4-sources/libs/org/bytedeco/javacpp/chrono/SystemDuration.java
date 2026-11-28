package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/SystemDuration.class */
@Name({"std::chrono::system_clock::duration"})
@Properties(inherit = {chrono.class})
public class SystemDuration extends Pointer {
    private native void allocate();

    private native void allocate(long j);

    @ByRef
    @Name({"operator="})
    public native SystemDuration put(@Const @ByRef SystemDuration systemDuration);

    @ByVal
    @Name({"operator-"})
    public native SystemDuration negate();

    @ByRef
    @Name({"operator++"})
    public native SystemDuration increment();

    @ByRef
    @Name({"operator--"})
    public native SystemDuration decrement();

    @ByRef
    @Name({"operator+="})
    public native SystemDuration addPut(@Const @ByRef SystemDuration systemDuration);

    @ByRef
    @Name({"operator-="})
    public native SystemDuration subtractPut(@Const @ByRef SystemDuration systemDuration);

    @ByRef
    @Name({"operator*="})
    public native SystemDuration multiplyPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native SystemDuration modPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native SystemDuration modPut(@Const @ByRef SystemDuration systemDuration);

    public native long count();

    @ByVal
    @Name({"zero"})
    public static native SystemDuration zero_();

    @ByVal
    public static native SystemDuration min();

    @ByVal
    public static native SystemDuration max();

    public SystemDuration() {
        allocate();
    }

    public SystemDuration(long r) {
        allocate(r);
    }
}
