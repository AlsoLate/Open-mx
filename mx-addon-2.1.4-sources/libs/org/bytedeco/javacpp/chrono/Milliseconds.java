package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/Milliseconds.class */
@Name({"std::chrono::milliseconds"})
@Properties(inherit = {chrono.class})
public class Milliseconds extends Pointer {
    private native void allocate();

    private native void allocate(long j);

    private native void allocate(@Const @ByRef Seconds seconds);

    private native void allocate(@Const @ByRef Minutes minutes);

    private native void allocate(@Const @ByRef Hours hours);

    @ByRef
    @Name({"operator="})
    public native Milliseconds put(@Const @ByRef Milliseconds milliseconds);

    @ByVal
    @Name({"operator-"})
    public native Milliseconds negate();

    @ByRef
    @Name({"operator++"})
    public native Milliseconds increment();

    @ByRef
    @Name({"operator--"})
    public native Milliseconds decrement();

    @ByRef
    @Name({"operator+="})
    public native Milliseconds addPut(@Const @ByRef Milliseconds milliseconds);

    @ByRef
    @Name({"operator-="})
    public native Milliseconds subtractPut(@Const @ByRef Milliseconds milliseconds);

    @ByRef
    @Name({"operator*="})
    public native Milliseconds multiplyPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native Milliseconds modPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native Milliseconds modPut(@Const @ByRef Milliseconds milliseconds);

    public native long count();

    @ByVal
    @Name({"zero"})
    public static native Milliseconds zero_();

    @ByVal
    public static native Milliseconds min();

    @ByVal
    public static native Milliseconds max();

    public Milliseconds() {
        allocate();
    }

    public Milliseconds(long r) {
        allocate(r);
    }

    public Milliseconds(Seconds d) {
        allocate(d);
    }

    public Milliseconds(Minutes d) {
        allocate(d);
    }

    public Milliseconds(Hours d) {
        allocate(d);
    }
}
