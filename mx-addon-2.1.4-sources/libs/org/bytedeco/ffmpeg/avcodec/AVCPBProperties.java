package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVCPBProperties.class */
@Properties(inherit = {avcodec.class})
public class AVCPBProperties extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"int64_t"})
    public native long max_bitrate();

    public native AVCPBProperties max_bitrate(long j);

    @Cast({"int64_t"})
    public native long min_bitrate();

    public native AVCPBProperties min_bitrate(long j);

    @Cast({"int64_t"})
    public native long avg_bitrate();

    public native AVCPBProperties avg_bitrate(long j);

    @Cast({"int64_t"})
    public native long buffer_size();

    public native AVCPBProperties buffer_size(long j);

    @Cast({"uint64_t"})
    public native long vbv_delay();

    public native AVCPBProperties vbv_delay(long j);

    static {
        Loader.load();
    }

    public AVCPBProperties() {
        super((Pointer) null);
        allocate();
    }

    public AVCPBProperties(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVCPBProperties(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVCPBProperties position(long position) {
        return (AVCPBProperties) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVCPBProperties getPointer(long i) {
        return (AVCPBProperties) new AVCPBProperties(this).offsetAddress(i);
    }
}
