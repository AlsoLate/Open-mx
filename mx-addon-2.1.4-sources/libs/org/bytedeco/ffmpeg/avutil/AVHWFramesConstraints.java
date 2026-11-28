package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVHWFramesConstraints.class */
@Properties(inherit = {avutil.class})
public class AVHWFramesConstraints extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"AVPixelFormat*"})
    public native IntPointer valid_hw_formats();

    public native AVHWFramesConstraints valid_hw_formats(IntPointer intPointer);

    @Cast({"AVPixelFormat*"})
    public native IntPointer valid_sw_formats();

    public native AVHWFramesConstraints valid_sw_formats(IntPointer intPointer);

    public native int min_width();

    public native AVHWFramesConstraints min_width(int i);

    public native int min_height();

    public native AVHWFramesConstraints min_height(int i);

    public native int max_width();

    public native AVHWFramesConstraints max_width(int i);

    public native int max_height();

    public native AVHWFramesConstraints max_height(int i);

    static {
        Loader.load();
    }

    public AVHWFramesConstraints() {
        super((Pointer) null);
        allocate();
    }

    public AVHWFramesConstraints(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVHWFramesConstraints(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHWFramesConstraints position(long position) {
        return (AVHWFramesConstraints) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHWFramesConstraints getPointer(long i) {
        return (AVHWFramesConstraints) new AVHWFramesConstraints(this).offsetAddress(i);
    }
}
