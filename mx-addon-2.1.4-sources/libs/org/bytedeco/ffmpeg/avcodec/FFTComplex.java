package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/FFTComplex.class */
@Properties(inherit = {avcodec.class})
public class FFTComplex extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"FFTSample"})
    public native float re();

    public native FFTComplex re(float f);

    @Cast({"FFTSample"})
    public native float im();

    public native FFTComplex im(float f);

    static {
        Loader.load();
    }

    public FFTComplex() {
        super((Pointer) null);
        allocate();
    }

    public FFTComplex(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public FFTComplex(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FFTComplex position(long position) {
        return (FFTComplex) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FFTComplex getPointer(long i) {
        return (FFTComplex) new FFTComplex(this).offsetAddress(i);
    }
}
