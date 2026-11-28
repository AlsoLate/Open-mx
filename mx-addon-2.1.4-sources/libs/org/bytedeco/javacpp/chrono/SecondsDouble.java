package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/SecondsDouble.class */
@Name({"std::chrono::duration<double>"})
@Properties(inherit = {chrono.class})
public class SecondsDouble extends Pointer {
    private native void allocate();

    private native void allocate(double d);

    private native void allocate(@Const @ByRef Nanoseconds nanoseconds);

    private native void allocate(@Const @ByRef Seconds seconds);

    @ByRef
    @Name({"operator="})
    public native SecondsDouble put(@Const @ByRef SecondsDouble secondsDouble);

    @ByVal
    @Name({"operator-"})
    public native SecondsDouble negate();

    @ByRef
    @Name({"operator++"})
    public native SecondsDouble increment();

    @ByRef
    @Name({"operator--"})
    public native SecondsDouble decrement();

    @ByRef
    @Name({"operator+="})
    public native SecondsDouble addPut(@Const @ByRef SecondsDouble secondsDouble);

    @ByRef
    @Name({"operator-="})
    public native SecondsDouble subtractPut(@Const @ByRef SecondsDouble secondsDouble);

    @ByRef
    @Name({"operator*="})
    public native SecondsDouble multiplyPut(@Const @ByRef double d);

    public native double count();

    @ByVal
    @Name({"zero"})
    public static native SecondsDouble zero_();

    @ByVal
    public static native SecondsDouble min();

    @ByVal
    public static native SecondsDouble max();

    public SecondsDouble() {
        allocate();
    }

    public SecondsDouble(double r) {
        allocate(r);
    }

    public SecondsDouble(Nanoseconds d) {
        allocate(d);
    }

    public SecondsDouble(Seconds d) {
        allocate(d);
    }
}
