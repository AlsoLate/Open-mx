package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterInOut.class */
@Properties(inherit = {avfilter.class})
public class AVFilterInOut extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"char*"})
    public native BytePointer name();

    public native AVFilterInOut name(BytePointer bytePointer);

    public native AVFilterContext filter_ctx();

    public native AVFilterInOut filter_ctx(AVFilterContext aVFilterContext);

    public native int pad_idx();

    public native AVFilterInOut pad_idx(int i);

    public native AVFilterInOut next();

    public native AVFilterInOut next(AVFilterInOut aVFilterInOut);

    static {
        Loader.load();
    }

    public AVFilterInOut() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterInOut(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterInOut(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterInOut position(long position) {
        return (AVFilterInOut) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterInOut getPointer(long i) {
        return (AVFilterInOut) new AVFilterInOut(this).offsetAddress(i);
    }
}
