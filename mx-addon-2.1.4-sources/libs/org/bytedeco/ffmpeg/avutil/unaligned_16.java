package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/unaligned_16.class */
@Properties(inherit = {avutil.class})
public class unaligned_16 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint16_t"})
    public native short l();

    public native unaligned_16 l(short s);

    static {
        Loader.load();
    }

    public unaligned_16() {
        super((Pointer) null);
        allocate();
    }

    public unaligned_16(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public unaligned_16(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public unaligned_16 position(long position) {
        return (unaligned_16) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public unaligned_16 getPointer(long i) {
        return (unaligned_16) new unaligned_16(this).offsetAddress(i);
    }
}
