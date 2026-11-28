package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVXTEA.class */
@Properties(inherit = {avutil.class})
public class AVXTEA extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint32_t"})
    public native int key(int i);

    public native AVXTEA key(int i, int i2);

    @MemberGetter
    @Cast({"uint32_t*"})
    public native IntPointer key();

    static {
        Loader.load();
    }

    public AVXTEA() {
        super((Pointer) null);
        allocate();
    }

    public AVXTEA(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVXTEA(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVXTEA position(long position) {
        return (AVXTEA) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVXTEA getPointer(long i) {
        return (AVXTEA) new AVXTEA(this).offsetAddress(i);
    }
}
