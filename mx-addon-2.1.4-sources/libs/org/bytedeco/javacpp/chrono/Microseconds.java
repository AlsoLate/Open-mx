package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/Microseconds.class */
@Name({"std::chrono::microseconds"})
@Properties(inherit = {chrono.class})
public class Microseconds extends Pointer {
    private native void allocate();

    private native void allocate(long j);

    private native void allocate(@Const @ByRef Milliseconds milliseconds);

    private native void allocate(@Const @ByRef Seconds seconds);

    private native void allocate(@Const @ByRef Minutes minutes);

    private native void allocate(@Const @ByRef Hours hours);

    @ByRef
    @Name({"operator="})
    public native Microseconds put(@Const @ByRef Microseconds microseconds);

    @ByVal
    @Name({"operator-"})
    public native Microseconds negate();

    @ByRef
    @Name({"operator++"})
    public native Microseconds increment();

    @ByRef
    @Name({"operator--"})
    public native Microseconds decrement();

    @ByRef
    @Name({"operator+="})
    public native Microseconds addPut(@Const @ByRef Microseconds microseconds);

    @ByRef
    @Name({"operator-="})
    public native Microseconds subtractPut(@Const @ByRef Microseconds microseconds);

    @ByRef
    @Name({"operator*="})
    public native Microseconds multiplyPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native Microseconds modPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native Microseconds modPut(@Const @ByRef Microseconds microseconds);

    public native long count();

    @ByVal
    @Name({"zero"})
    public static native Microseconds zero_();

    @ByVal
    public static native Microseconds min();

    @ByVal
    public static native Microseconds max();

    public Microseconds() {
        allocate();
    }

    public Microseconds(long r) {
        allocate(r);
    }

    public Microseconds(Milliseconds d) {
        allocate(d);
    }

    public Microseconds(Seconds d) {
        allocate(d);
    }

    public Microseconds(Minutes d) {
        allocate(d);
    }

    public Microseconds(Hours d) {
        allocate(d);
    }
}
