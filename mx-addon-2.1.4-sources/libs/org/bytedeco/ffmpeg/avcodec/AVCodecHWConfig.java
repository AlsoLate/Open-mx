package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVCodecHWConfig.class */
@Properties(inherit = {avcodec.class})
public class AVCodecHWConfig extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"AVPixelFormat"})
    public native int pix_fmt();

    public native AVCodecHWConfig pix_fmt(int i);

    public native int methods();

    public native AVCodecHWConfig methods(int i);

    @Cast({"AVHWDeviceType"})
    public native int device_type();

    public native AVCodecHWConfig device_type(int i);

    static {
        Loader.load();
    }

    public AVCodecHWConfig() {
        super((Pointer) null);
        allocate();
    }

    public AVCodecHWConfig(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVCodecHWConfig(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVCodecHWConfig position(long position) {
        return (AVCodecHWConfig) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVCodecHWConfig getPointer(long i) {
        return (AVCodecHWConfig) new AVCodecHWConfig(this).offsetAddress(i);
    }
}
