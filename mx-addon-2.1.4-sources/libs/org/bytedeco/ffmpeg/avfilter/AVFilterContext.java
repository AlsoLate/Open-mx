package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.avutil.AVBufferRef;
import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterContext.class */
@Properties(inherit = {avfilter.class})
public class AVFilterContext extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVFilterContext av_class(AVClass aVClass);

    @Const
    public native AVFilter filter();

    public native AVFilterContext filter(AVFilter aVFilter);

    @Cast({"char*"})
    public native BytePointer name();

    public native AVFilterContext name(BytePointer bytePointer);

    public native AVFilterPad input_pads();

    public native AVFilterContext input_pads(AVFilterPad aVFilterPad);

    public native AVFilterLink inputs(int i);

    public native AVFilterContext inputs(int i, AVFilterLink aVFilterLink);

    @Cast({"AVFilterLink**"})
    public native PointerPointer inputs();

    public native AVFilterContext inputs(PointerPointer pointerPointer);

    @Cast({"unsigned"})
    public native int nb_inputs();

    public native AVFilterContext nb_inputs(int i);

    public native AVFilterPad output_pads();

    public native AVFilterContext output_pads(AVFilterPad aVFilterPad);

    public native AVFilterLink outputs(int i);

    public native AVFilterContext outputs(int i, AVFilterLink aVFilterLink);

    @Cast({"AVFilterLink**"})
    public native PointerPointer outputs();

    public native AVFilterContext outputs(PointerPointer pointerPointer);

    @Cast({"unsigned"})
    public native int nb_outputs();

    public native AVFilterContext nb_outputs(int i);

    public native Pointer priv();

    public native AVFilterContext priv(Pointer pointer);

    public native AVFilterGraph graph();

    public native AVFilterContext graph(AVFilterGraph aVFilterGraph);

    public native int thread_type();

    public native AVFilterContext thread_type(int i);

    public native int nb_threads();

    public native AVFilterContext nb_threads(int i);

    @Cast({"AVFilterCommand*"})
    public native Pointer command_queue();

    public native AVFilterContext command_queue(Pointer pointer);

    @Cast({"char*"})
    public native BytePointer enable_str();

    public native AVFilterContext enable_str(BytePointer bytePointer);

    public native Pointer enable();

    public native AVFilterContext enable(Pointer pointer);

    public native DoublePointer var_values();

    public native AVFilterContext var_values(DoublePointer doublePointer);

    public native int is_disabled();

    public native AVFilterContext is_disabled(int i);

    public native AVBufferRef hw_device_ctx();

    public native AVFilterContext hw_device_ctx(AVBufferRef aVBufferRef);

    @Cast({"unsigned"})
    public native int ready();

    public native AVFilterContext ready(int i);

    public native int extra_hw_frames();

    public native AVFilterContext extra_hw_frames(int i);

    static {
        Loader.load();
    }

    public AVFilterContext() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterContext(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterContext(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterContext position(long position) {
        return (AVFilterContext) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterContext getPointer(long i) {
        return (AVFilterContext) new AVFilterContext(this).offsetAddress(i);
    }
}
