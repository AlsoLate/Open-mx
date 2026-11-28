package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVHDRPlusPercentile.class */
@Properties(inherit = {avutil.class})
public class AVHDRPlusPercentile extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint8_t"})
    public native byte percentage();

    public native AVHDRPlusPercentile percentage(byte b);

    @ByRef
    public native AVRational percentile();

    public native AVHDRPlusPercentile percentile(AVRational aVRational);

    static {
        Loader.load();
    }

    public AVHDRPlusPercentile() {
        super((Pointer) null);
        allocate();
    }

    public AVHDRPlusPercentile(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVHDRPlusPercentile(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHDRPlusPercentile position(long position) {
        return (AVHDRPlusPercentile) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHDRPlusPercentile getPointer(long i) {
        return (AVHDRPlusPercentile) new AVHDRPlusPercentile(this).offsetAddress(i);
    }
}
