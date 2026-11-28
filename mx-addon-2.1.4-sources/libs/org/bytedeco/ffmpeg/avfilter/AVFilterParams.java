package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterParams.class */
@Properties(inherit = {avfilter.class})
public class AVFilterParams extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVFilterContext filter();

    public native AVFilterParams filter(AVFilterContext aVFilterContext);

    @Cast({"char*"})
    public native BytePointer filter_name();

    public native AVFilterParams filter_name(BytePointer bytePointer);

    @Cast({"char*"})
    public native BytePointer instance_name();

    public native AVFilterParams instance_name(BytePointer bytePointer);

    public native AVDictionary opts();

    public native AVFilterParams opts(AVDictionary aVDictionary);

    public native AVFilterPadParams inputs(int i);

    public native AVFilterParams inputs(int i, AVFilterPadParams aVFilterPadParams);

    @Cast({"AVFilterPadParams**"})
    public native PointerPointer inputs();

    public native AVFilterParams inputs(PointerPointer pointerPointer);

    @Cast({"unsigned"})
    public native int nb_inputs();

    public native AVFilterParams nb_inputs(int i);

    public native AVFilterPadParams outputs(int i);

    public native AVFilterParams outputs(int i, AVFilterPadParams aVFilterPadParams);

    @Cast({"AVFilterPadParams**"})
    public native PointerPointer outputs();

    public native AVFilterParams outputs(PointerPointer pointerPointer);

    @Cast({"unsigned"})
    public native int nb_outputs();

    public native AVFilterParams nb_outputs(int i);

    static {
        Loader.load();
    }

    public AVFilterParams() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterParams(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterParams(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterParams position(long position) {
        return (AVFilterParams) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterParams getPointer(long i) {
        return (AVFilterParams) new AVFilterParams(this).offsetAddress(i);
    }
}
