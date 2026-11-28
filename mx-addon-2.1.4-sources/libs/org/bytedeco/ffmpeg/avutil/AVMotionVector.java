package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVMotionVector.class */
@Properties(inherit = {avutil.class})
public class AVMotionVector extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int source();

    public native AVMotionVector source(int i);

    @Cast({"uint8_t"})
    public native byte w();

    public native AVMotionVector w(byte b);

    @Cast({"uint8_t"})
    public native byte h();

    public native AVMotionVector h(byte b);

    public native short src_x();

    public native AVMotionVector src_x(short s);

    public native short src_y();

    public native AVMotionVector src_y(short s);

    public native short dst_x();

    public native AVMotionVector dst_x(short s);

    public native short dst_y();

    public native AVMotionVector dst_y(short s);

    @Cast({"uint64_t"})
    public native long flags();

    public native AVMotionVector flags(long j);

    public native int motion_x();

    public native AVMotionVector motion_x(int i);

    public native int motion_y();

    public native AVMotionVector motion_y(int i);

    @Cast({"uint16_t"})
    public native short motion_scale();

    public native AVMotionVector motion_scale(short s);

    static {
        Loader.load();
    }

    public AVMotionVector() {
        super((Pointer) null);
        allocate();
    }

    public AVMotionVector(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVMotionVector(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVMotionVector position(long position) {
        return (AVMotionVector) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVMotionVector getPointer(long i) {
        return (AVMotionVector) new AVMotionVector(this).offsetAddress(i);
    }
}
