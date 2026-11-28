package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/Seconds.class */
@Name({"std::chrono::seconds"})
@Properties(inherit = {chrono.class})
public class Seconds extends Pointer {
    private native void allocate();

    private native void allocate(long j);

    private native void allocate(@Const @ByRef Minutes minutes);

    private native void allocate(@Const @ByRef Hours hours);

    @ByRef
    @Name({"operator="})
    public native Seconds put(@Const @ByRef Seconds seconds);

    @ByVal
    @Name({"operator-"})
    public native Seconds negate();

    @ByRef
    @Name({"operator++"})
    public native Seconds increment();

    @ByRef
    @Name({"operator--"})
    public native Seconds decrement();

    @ByRef
    @Name({"operator+="})
    public native Seconds addPut(@Const @ByRef Seconds seconds);

    @ByRef
    @Name({"operator-="})
    public native Seconds subtractPut(@Const @ByRef Seconds seconds);

    @ByRef
    @Name({"operator*="})
    public native Seconds multiplyPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native Seconds modPut(@Const @ByRef long j);

    @ByRef
    @Name({"operator%="})
    public native Seconds modPut(@Const @ByRef Seconds seconds);

    public native long count();

    @ByVal
    @Name({"zero"})
    public static native Seconds zero_();

    @ByVal
    public static native Seconds min();

    @ByVal
    public static native Seconds max();

    public Seconds() {
        allocate();
    }

    public Seconds(long r) {
        allocate(r);
    }

    public Seconds(Minutes d) {
        allocate(d);
    }

    public Seconds(Hours d) {
        allocate(d);
    }
}
