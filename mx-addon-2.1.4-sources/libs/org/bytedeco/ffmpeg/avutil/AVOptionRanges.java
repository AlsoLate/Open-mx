package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVOptionRanges.class */
@Properties(inherit = {avutil.class})
public class AVOptionRanges extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVOptionRange range(int i);

    public native AVOptionRanges range(int i, AVOptionRange aVOptionRange);

    @Cast({"AVOptionRange**"})
    public native PointerPointer range();

    public native AVOptionRanges range(PointerPointer pointerPointer);

    public native int nb_ranges();

    public native AVOptionRanges nb_ranges(int i);

    public native int nb_components();

    public native AVOptionRanges nb_components(int i);

    static {
        Loader.load();
    }

    public AVOptionRanges() {
        super((Pointer) null);
        allocate();
    }

    public AVOptionRanges(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVOptionRanges(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOptionRanges position(long position) {
        return (AVOptionRanges) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOptionRanges getPointer(long i) {
        return (AVOptionRanges) new AVOptionRanges(this).offsetAddress(i);
    }
}
