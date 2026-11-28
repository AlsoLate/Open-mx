package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/SecondsFloat.class */
@Name({"std::chrono::duration<float>"})
@Properties(inherit = {chrono.class})
public class SecondsFloat extends Pointer {
    private native void allocate();

    private native void allocate(float f);

    private native void allocate(@Const @ByRef Nanoseconds nanoseconds);

    private native void allocate(@Const @ByRef Seconds seconds);

    @ByRef
    @Name({"operator="})
    public native SecondsFloat put(@Const @ByRef SecondsFloat secondsFloat);

    @ByVal
    @Name({"operator-"})
    public native SecondsFloat negate();

    @ByRef
    @Name({"operator++"})
    public native SecondsFloat increment();

    @ByRef
    @Name({"operator--"})
    public native SecondsFloat decrement();

    @ByRef
    @Name({"operator+="})
    public native SecondsFloat addPut(@Const @ByRef SecondsFloat secondsFloat);

    @ByRef
    @Name({"operator-="})
    public native SecondsFloat subtractPut(@Const @ByRef SecondsFloat secondsFloat);

    @ByRef
    @Name({"operator*="})
    public native SecondsFloat multiplyPut(@Const @ByRef float f);

    public native float count();

    @ByVal
    @Name({"zero"})
    public static native SecondsFloat zero_();

    @ByVal
    public static native SecondsFloat min();

    @ByVal
    public static native SecondsFloat max();

    public SecondsFloat() {
        allocate();
    }

    public SecondsFloat(float r) {
        allocate(r);
    }

    public SecondsFloat(Nanoseconds d) {
        allocate(d);
    }

    public SecondsFloat(Seconds d) {
        allocate(d);
    }
}
