package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/av_intfloat64.class */
@Properties(inherit = {avutil.class})
public class av_intfloat64 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint64_t"})
    public native long i();

    public native av_intfloat64 i(long j);

    public native double f();

    public native av_intfloat64 f(double d);

    static {
        Loader.load();
    }

    public av_intfloat64() {
        super((Pointer) null);
        allocate();
    }

    public av_intfloat64(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public av_intfloat64(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public av_intfloat64 position(long position) {
        return (av_intfloat64) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public av_intfloat64 getPointer(long i) {
        return (av_intfloat64) new av_intfloat64(this).offsetAddress(i);
    }
}
