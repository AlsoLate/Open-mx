package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVChannelCustom.class */
@Properties(inherit = {avutil.class})
public class AVChannelCustom extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"AVChannel"})
    public native int id();

    public native AVChannelCustom id(int i);

    @Cast({"char"})
    public native byte name(int i);

    public native AVChannelCustom name(int i, byte b);

    @MemberGetter
    @Cast({"char*"})
    public native BytePointer name();

    public native Pointer opaque();

    public native AVChannelCustom opaque(Pointer pointer);

    static {
        Loader.load();
    }

    public AVChannelCustom() {
        super((Pointer) null);
        allocate();
    }

    public AVChannelCustom(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVChannelCustom(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVChannelCustom position(long position) {
        return (AVChannelCustom) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVChannelCustom getPointer(long i) {
        return (AVChannelCustom) new AVChannelCustom(this).offsetAddress(i);
    }
}
