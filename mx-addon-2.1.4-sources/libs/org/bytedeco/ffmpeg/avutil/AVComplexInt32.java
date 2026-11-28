package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVComplexInt32.class */
@Properties(inherit = {avutil.class})
public class AVComplexInt32 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int re();

    public native AVComplexInt32 re(int i);

    public native int im();

    public native AVComplexInt32 im(int i);

    static {
        Loader.load();
    }

    public AVComplexInt32() {
        super((Pointer) null);
        allocate();
    }

    public AVComplexInt32(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVComplexInt32(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVComplexInt32 position(long position) {
        return (AVComplexInt32) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVComplexInt32 getPointer(long i) {
        return (AVComplexInt32) new AVComplexInt32(this).offsetAddress(i);
    }
}
