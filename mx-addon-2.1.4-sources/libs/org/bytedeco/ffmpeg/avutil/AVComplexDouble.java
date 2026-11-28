package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVComplexDouble.class */
@Properties(inherit = {avutil.class})
public class AVComplexDouble extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native double re();

    public native AVComplexDouble re(double d);

    public native double im();

    public native AVComplexDouble im(double d);

    static {
        Loader.load();
    }

    public AVComplexDouble() {
        super((Pointer) null);
        allocate();
    }

    public AVComplexDouble(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVComplexDouble(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVComplexDouble position(long position) {
        return (AVComplexDouble) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVComplexDouble getPointer(long i) {
        return (AVComplexDouble) new AVComplexDouble(this).offsetAddress(i);
    }
}
