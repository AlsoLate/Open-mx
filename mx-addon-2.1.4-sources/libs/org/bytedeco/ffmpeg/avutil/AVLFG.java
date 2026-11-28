package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVLFG.class */
@Properties(inherit = {avutil.class})
public class AVLFG extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"unsigned int"})
    public native int state(int i);

    public native AVLFG state(int i, int i2);

    @MemberGetter
    @Cast({"unsigned int*"})
    public native IntPointer state();

    public native int index();

    public native AVLFG index(int i);

    static {
        Loader.load();
    }

    public AVLFG() {
        super((Pointer) null);
        allocate();
    }

    public AVLFG(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVLFG(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVLFG position(long position) {
        return (AVLFG) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVLFG getPointer(long i) {
        return (AVLFG) new AVLFG(this).offsetAddress(i);
    }
}
