package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterGraphSegment.class */
@Properties(inherit = {avfilter.class})
public class AVFilterGraphSegment extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVFilterGraph graph();

    public native AVFilterGraphSegment graph(AVFilterGraph aVFilterGraph);

    public native AVFilterChain chains(int i);

    public native AVFilterGraphSegment chains(int i, AVFilterChain aVFilterChain);

    @Cast({"AVFilterChain**"})
    public native PointerPointer chains();

    public native AVFilterGraphSegment chains(PointerPointer pointerPointer);

    @Cast({"size_t"})
    public native long nb_chains();

    public native AVFilterGraphSegment nb_chains(long j);

    @Cast({"char*"})
    public native BytePointer scale_sws_opts();

    public native AVFilterGraphSegment scale_sws_opts(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVFilterGraphSegment() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterGraphSegment(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterGraphSegment(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterGraphSegment position(long position) {
        return (AVFilterGraphSegment) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterGraphSegment getPointer(long i) {
        return (AVFilterGraphSegment) new AVFilterGraphSegment(this).offsetAddress(i);
    }
}
