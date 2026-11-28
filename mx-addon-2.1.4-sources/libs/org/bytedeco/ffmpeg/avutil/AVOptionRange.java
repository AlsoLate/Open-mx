package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVOptionRange.class */
@Properties(inherit = {avutil.class})
public class AVOptionRange extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer str();

    public native AVOptionRange str(BytePointer bytePointer);

    public native double value_min();

    public native AVOptionRange value_min(double d);

    public native double value_max();

    public native AVOptionRange value_max(double d);

    public native double component_min();

    public native AVOptionRange component_min(double d);

    public native double component_max();

    public native AVOptionRange component_max(double d);

    public native int is_range();

    public native AVOptionRange is_range(int i);

    static {
        Loader.load();
    }

    public AVOptionRange() {
        super((Pointer) null);
        allocate();
    }

    public AVOptionRange(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVOptionRange(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOptionRange position(long position) {
        return (AVOptionRange) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOptionRange getPointer(long i) {
        return (AVOptionRange) new AVOptionRange(this).offsetAddress(i);
    }
}
