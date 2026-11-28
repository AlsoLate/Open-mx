package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVCodecDescriptor.class */
@Properties(inherit = {avcodec.class})
public class AVCodecDescriptor extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"AVCodecID"})
    public native int id();

    public native AVCodecDescriptor id(int i);

    @Cast({"AVMediaType"})
    public native int type();

    public native AVCodecDescriptor type(int i);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVCodecDescriptor name(BytePointer bytePointer);

    @Cast({"const char*"})
    public native BytePointer long_name();

    public native AVCodecDescriptor long_name(BytePointer bytePointer);

    public native int props();

    public native AVCodecDescriptor props(int i);

    @MemberGetter
    @Cast({"const char*"})
    public native BytePointer mime_types(int i);

    @MemberGetter
    @Cast({"const char*const*"})
    public native PointerPointer mime_types();

    @Const
    public native AVProfile profiles();

    public native AVCodecDescriptor profiles(AVProfile aVProfile);

    static {
        Loader.load();
    }

    public AVCodecDescriptor() {
        super((Pointer) null);
        allocate();
    }

    public AVCodecDescriptor(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVCodecDescriptor(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVCodecDescriptor position(long position) {
        return (AVCodecDescriptor) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVCodecDescriptor getPointer(long i) {
        return (AVCodecDescriptor) new AVCodecDescriptor(this).offsetAddress(i);
    }
}
