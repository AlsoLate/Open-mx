package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVRational.class */
@Properties(inherit = {avutil.class})
public class AVRational extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int num();

    public native AVRational num(int i);

    public native int den();

    public native AVRational den(int i);

    static {
        Loader.load();
    }

    public AVRational() {
        super((Pointer) null);
        allocate();
    }

    public AVRational(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVRational(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVRational position(long position) {
        return (AVRational) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVRational getPointer(long i) {
        return (AVRational) new AVRational(this).offsetAddress(i);
    }
}
