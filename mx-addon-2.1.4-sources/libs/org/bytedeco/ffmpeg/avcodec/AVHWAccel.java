package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVHWAccel.class */
@Properties(inherit = {avcodec.class})
public class AVHWAccel extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVHWAccel name(BytePointer bytePointer);

    @Cast({"AVMediaType"})
    public native int type();

    public native AVHWAccel type(int i);

    @Cast({"AVCodecID"})
    public native int id();

    public native AVHWAccel id(int i);

    @Cast({"AVPixelFormat"})
    public native int pix_fmt();

    public native AVHWAccel pix_fmt(int i);

    public native int capabilities();

    public native AVHWAccel capabilities(int i);

    static {
        Loader.load();
    }

    public AVHWAccel() {
        super((Pointer) null);
        allocate();
    }

    public AVHWAccel(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVHWAccel(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHWAccel position(long position) {
        return (AVHWAccel) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHWAccel getPointer(long i) {
        return (AVHWAccel) new AVHWAccel(this).offsetAddress(i);
    }
}
