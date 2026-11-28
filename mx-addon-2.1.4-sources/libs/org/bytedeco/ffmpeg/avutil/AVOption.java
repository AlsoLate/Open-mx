package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVOption.class */
@Properties(inherit = {avutil.class})
public class AVOption extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVOption name(BytePointer bytePointer);

    @Cast({"const char*"})
    public native BytePointer help();

    public native AVOption help(BytePointer bytePointer);

    public native int offset();

    public native AVOption offset(int i);

    @Cast({"AVOptionType"})
    public native int type();

    public native AVOption type(int i);

    @Cast({"int64_t"})
    @Name({"default_val.i64"})
    public native long default_val_i64();

    public native AVOption default_val_i64(long j);

    @Name({"default_val.dbl"})
    public native double default_val_dbl();

    public native AVOption default_val_dbl(double d);

    @Cast({"const char*"})
    @Name({"default_val.str"})
    public native BytePointer default_val_str();

    public native AVOption default_val_str(BytePointer bytePointer);

    @ByRef
    @Name({"default_val.q"})
    public native AVRational default_val_q();

    public native AVOption default_val_q(AVRational aVRational);

    @Const
    @Name({"default_val.arr"})
    public native AVOptionArrayDef default_val_arr();

    public native AVOption default_val_arr(AVOptionArrayDef aVOptionArrayDef);

    public native double min();

    public native AVOption min(double d);

    public native double max();

    public native AVOption max(double d);

    public native int flags();

    public native AVOption flags(int i);

    @Cast({"const char*"})
    public native BytePointer unit();

    public native AVOption unit(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVOption() {
        super((Pointer) null);
        allocate();
    }

    public AVOption(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVOption(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOption position(long position) {
        return (AVOption) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOption getPointer(long i) {
        return (AVOption) new AVOption(this).offsetAddress(i);
    }
}
