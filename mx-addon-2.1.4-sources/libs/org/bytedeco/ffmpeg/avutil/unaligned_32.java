package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/unaligned_32.class */
@Properties(inherit = {avutil.class})
public class unaligned_32 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint32_t"})
    public native int l();

    public native unaligned_32 l(int i);

    static {
        Loader.load();
    }

    public unaligned_32() {
        super((Pointer) null);
        allocate();
    }

    public unaligned_32(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public unaligned_32(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public unaligned_32 position(long position) {
        return (unaligned_32) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public unaligned_32 getPointer(long i) {
        return (unaligned_32) new unaligned_32(this).offsetAddress(i);
    }
}
