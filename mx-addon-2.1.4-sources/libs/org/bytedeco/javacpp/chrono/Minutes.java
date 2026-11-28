package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/chrono/Minutes.class */
@Name({"std::chrono::minutes"})
@Properties(inherit = {chrono.class})
public class Minutes extends Pointer {
    private native void allocate();

    private native void allocate(long j);

    private native void allocate(@Const @ByRef Hours hours);

    @ByRef
    @Name({"operator="})
    public native Minutes put(@Const @ByRef Minutes minutes);

    @ByVal
    @Name({"operator-"})
    public native Minutes negate();

    @ByRef
    @Name({"operator++"})
    public native Minutes increment();

    @ByRef
    @Name({"operator--"})
    public native Minutes decrement();

    @ByRef
    @Name({"operator+="})
    public native Minutes addPut(@Const @ByRef Minutes minutes);

    @ByRef
    @Name({"operator-="})
    public native Minutes subtractPut(@Const @ByRef Minutes minutes);

    @ByRef
    @Name({"operator*="})
    public native Minutes multiplyPut(@Const @ByRef int i);

    @ByRef
    @Name({"operator%="})
    public native Minutes modPut(@Const @ByRef int i);

    @ByRef
    @Name({"operator%="})
    public native Minutes modPut(@Const @ByRef Minutes minutes);

    public native int count();

    @ByVal
    @Name({"zero"})
    public static native Minutes zero_();

    @ByVal
    public static native Minutes min();

    @ByVal
    public static native Minutes max();

    public Minutes() {
        allocate();
    }

    public Minutes(long r) {
        allocate(r);
    }

    public Minutes(Hours d) {
        allocate(d);
    }
}
