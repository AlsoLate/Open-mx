package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/av_intfloat32.class */
@Properties(inherit = {avutil.class})
public class av_intfloat32 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint32_t"})
    public native int i();

    public native av_intfloat32 i(int i);

    public native float f();

    public native av_intfloat32 f(float f);

    static {
        Loader.load();
    }

    public av_intfloat32() {
        super((Pointer) null);
        allocate();
    }

    public av_intfloat32(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public av_intfloat32(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public av_intfloat32 position(long position) {
        return (av_intfloat32) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public av_intfloat32 getPointer(long i) {
        return (av_intfloat32) new av_intfloat32(this).offsetAddress(i);
    }
}
