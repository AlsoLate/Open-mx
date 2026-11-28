package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.ShortPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVPanScan.class */
@Properties(inherit = {avcodec.class})
public class AVPanScan extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int id();

    public native AVPanScan id(int i);

    public native int width();

    public native AVPanScan width(int i);

    public native int height();

    public native AVPanScan height(int i);

    @Name({"position"})
    public native short _position(int i, int i2);

    public native AVPanScan _position(int i, int i2, short s);

    @MemberGetter
    @Cast({"int16_t(* /*[3]*/ )[2]"})
    @Name({"position"})
    public native ShortPointer _position();

    static {
        Loader.load();
    }

    public AVPanScan() {
        super((Pointer) null);
        allocate();
    }

    public AVPanScan(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVPanScan(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPanScan position(long position) {
        return (AVPanScan) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPanScan getPointer(long i) {
        return (AVPanScan) new AVPanScan(this).offsetAddress(i);
    }
}
