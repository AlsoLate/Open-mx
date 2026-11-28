package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterGraph.class */
@Properties(inherit = {avfilter.class})
public class AVFilterGraph extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVFilterGraph av_class(AVClass aVClass);

    public native AVFilterContext filters(int i);

    public native AVFilterGraph filters(int i, AVFilterContext aVFilterContext);

    @Cast({"AVFilterContext**"})
    public native PointerPointer filters();

    public native AVFilterGraph filters(PointerPointer pointerPointer);

    @Cast({"unsigned"})
    public native int nb_filters();

    public native AVFilterGraph nb_filters(int i);

    @Cast({"char*"})
    public native BytePointer scale_sws_opts();

    public native AVFilterGraph scale_sws_opts(BytePointer bytePointer);

    public native int thread_type();

    public native AVFilterGraph thread_type(int i);

    public native int nb_threads();

    public native AVFilterGraph nb_threads(int i);

    public native Pointer opaque();

    public native AVFilterGraph opaque(Pointer pointer);

    public native avfilter_execute_func execute();

    public native AVFilterGraph execute(avfilter_execute_func avfilter_execute_funcVar);

    @Cast({"char*"})
    public native BytePointer aresample_swr_opts();

    public native AVFilterGraph aresample_swr_opts(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVFilterGraph() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterGraph(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterGraph(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterGraph position(long position) {
        return (AVFilterGraph) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterGraph getPointer(long i) {
        return (AVFilterGraph) new AVFilterGraph(this).offsetAddress(i);
    }
}
