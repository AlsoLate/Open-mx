package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/RcOverride.class */
@Properties(inherit = {avcodec.class})
public class RcOverride extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int start_frame();

    public native RcOverride start_frame(int i);

    public native int end_frame();

    public native RcOverride end_frame(int i);

    public native int qscale();

    public native RcOverride qscale(int i);

    public native float quality_factor();

    public native RcOverride quality_factor(float f);

    static {
        Loader.load();
    }

    public RcOverride() {
        super((Pointer) null);
        allocate();
    }

    public RcOverride(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public RcOverride(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public RcOverride position(long position) {
        return (RcOverride) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public RcOverride getPointer(long i) {
        return (RcOverride) new RcOverride(this).offsetAddress(i);
    }
}
