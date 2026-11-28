package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterChain.class */
@Properties(inherit = {avfilter.class})
public class AVFilterChain extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVFilterParams filters(int i);

    public native AVFilterChain filters(int i, AVFilterParams aVFilterParams);

    @Cast({"AVFilterParams**"})
    public native PointerPointer filters();

    public native AVFilterChain filters(PointerPointer pointerPointer);

    @Cast({"size_t"})
    public native long nb_filters();

    public native AVFilterChain nb_filters(long j);

    static {
        Loader.load();
    }

    public AVFilterChain() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterChain(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterChain(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterChain position(long position) {
        return (AVFilterChain) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterChain getPointer(long i) {
        return (AVFilterChain) new AVFilterChain(this).offsetAddress(i);
    }
}
