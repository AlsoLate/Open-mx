package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/unaligned_64.class */
@Properties(inherit = {avutil.class})
public class unaligned_64 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint64_t"})
    public native long l();

    public native unaligned_64 l(long j);

    static {
        Loader.load();
    }

    public unaligned_64() {
        super((Pointer) null);
        allocate();
    }

    public unaligned_64(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public unaligned_64(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public unaligned_64 position(long position) {
        return (unaligned_64) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public unaligned_64 getPointer(long i) {
        return (unaligned_64) new unaligned_64(this).offsetAddress(i);
    }
}
