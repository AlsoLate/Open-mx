package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVComplexFloat.class */
@Properties(inherit = {avutil.class})
public class AVComplexFloat extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native float re();

    public native AVComplexFloat re(float f);

    public native float im();

    public native AVComplexFloat im(float f);

    static {
        Loader.load();
    }

    public AVComplexFloat() {
        super((Pointer) null);
        allocate();
    }

    public AVComplexFloat(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVComplexFloat(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVComplexFloat position(long position) {
        return (AVComplexFloat) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVComplexFloat getPointer(long i) {
        return (AVComplexFloat) new AVComplexFloat(this).offsetAddress(i);
    }
}
