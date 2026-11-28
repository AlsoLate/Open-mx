package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVRC4.class */
@Properties(inherit = {avutil.class})
public class AVRC4 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint8_t"})
    public native byte state(int i);

    public native AVRC4 state(int i, byte b);

    @MemberGetter
    @Cast({"uint8_t*"})
    public native BytePointer state();

    public native int x();

    public native AVRC4 x(int i);

    public native int y();

    public native AVRC4 y(int i);

    static {
        Loader.load();
    }

    public AVRC4() {
        super((Pointer) null);
        allocate();
    }

    public AVRC4(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVRC4(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVRC4 position(long position) {
        return (AVRC4) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVRC4 getPointer(long i) {
        return (AVRC4) new AVRC4(this).offsetAddress(i);
    }
}
