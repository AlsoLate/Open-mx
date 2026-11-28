package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/Nanoseconds.class */
@Name({"std::chrono::nanoseconds"})
@Properties(inherit = {chrono.class})
public class Nanoseconds extends Pointer {
    private native void allocate();

    private native void allocate(long j);

    private native void allocate(@Const @ByRef Microseconds microseconds);

    private native void allocate(@Const @ByRef Milliseconds milliseconds);

    private native void allocate(@Const @ByRef Seconds seconds);

    private native void allocate(@Const @ByRef Minutes minutes);

    private native void allocate(@Const @ByRef Hours hours);

    private native void allocate(@Const @ByRef SystemDuration systemDuration);

    private native void allocate(@Const @ByRef HighResolutionDuration highResolutionDuration);

    private native void allocate(@Const @ByRef SteadyDuration steadyDuration);

    @ByRef
    @Name({"operator="})
    public native Nanoseconds put(@Const @ByRef Nanoseconds nanoseconds);

    @ByVal
    @Name({"operator-"})
    public native Nanoseconds negate();

    @ByRef
    @Name({"operator++"})
    public native Nanoseconds increment();

    @ByRef
    @Name({"operator--"})
    public native Nanoseconds decrement();

    @ByRef
    @Name({"operator+="})
    public native Nanoseconds addPut(@Const @ByRef Nanoseconds nanoseconds);

    @ByRef
    @Name({"operator-="})
    public native Nanoseconds subtractPut(@Const @ByRef Nanoseconds nanoseconds);

    @ByRef
    @Name({"operator*="})
    public native Nanoseconds multiplyPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native Nanoseconds modPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native Nanoseconds modPut(@Const @ByRef Nanoseconds nanoseconds);

    public native long count();

    @ByVal
    @Name({"zero"})
    public static native Nanoseconds zero_();

    @ByVal
    public static native Nanoseconds min();

    @ByVal
    public static native Nanoseconds max();

    public Nanoseconds() {
        allocate();
    }

    public Nanoseconds(long r) {
        allocate(r);
    }

    public Nanoseconds(Microseconds d) {
        allocate(d);
    }

    public Nanoseconds(Milliseconds d) {
        allocate(d);
    }

    public Nanoseconds(Seconds d) {
        allocate(d);
    }

    public Nanoseconds(Minutes d) {
        allocate(d);
    }

    public Nanoseconds(Hours d) {
        allocate(d);
    }

    public Nanoseconds(SystemDuration d) {
        super((Pointer) null);
        allocate(d);
    }

    public Nanoseconds(HighResolutionDuration d) {
        super((Pointer) null);
        allocate(d);
    }

    public Nanoseconds(SteadyDuration d) {
        super((Pointer) null);
        allocate(d);
    }
}
