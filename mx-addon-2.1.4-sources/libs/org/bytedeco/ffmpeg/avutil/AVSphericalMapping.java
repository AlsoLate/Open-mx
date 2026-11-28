package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVSphericalMapping.class */
@Properties(inherit = {avutil.class})
public class AVSphericalMapping extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"AVSphericalProjection"})
    public native int projection();

    public native AVSphericalMapping projection(int i);

    public native int yaw();

    public native AVSphericalMapping yaw(int i);

    public native int pitch();

    public native AVSphericalMapping pitch(int i);

    public native int roll();

    public native AVSphericalMapping roll(int i);

    @Cast({"uint32_t"})
    public native int bound_left();

    public native AVSphericalMapping bound_left(int i);

    @Cast({"uint32_t"})
    public native int bound_top();

    public native AVSphericalMapping bound_top(int i);

    @Cast({"uint32_t"})
    public native int bound_right();

    public native AVSphericalMapping bound_right(int i);

    @Cast({"uint32_t"})
    public native int bound_bottom();

    public native AVSphericalMapping bound_bottom(int i);

    @Cast({"uint32_t"})
    public native int padding();

    public native AVSphericalMapping padding(int i);

    static {
        Loader.load();
    }

    public AVSphericalMapping() {
        super((Pointer) null);
        allocate();
    }

    public AVSphericalMapping(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVSphericalMapping(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSphericalMapping position(long position) {
        return (AVSphericalMapping) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSphericalMapping getPointer(long i) {
        return (AVSphericalMapping) new AVSphericalMapping(this).offsetAddress(i);
    }
}
