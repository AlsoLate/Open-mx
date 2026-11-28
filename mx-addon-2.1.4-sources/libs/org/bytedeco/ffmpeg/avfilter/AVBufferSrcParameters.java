package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.avutil.AVBufferRef;
import org.bytedeco.ffmpeg.avutil.AVChannelLayout;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVBufferSrcParameters.class */
@Properties(inherit = {avfilter.class})
public class AVBufferSrcParameters extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int format();

    public native AVBufferSrcParameters format(int i);

    @ByRef
    public native AVRational time_base();

    public native AVBufferSrcParameters time_base(AVRational aVRational);

    public native int width();

    public native AVBufferSrcParameters width(int i);

    public native int height();

    public native AVBufferSrcParameters height(int i);

    @ByRef
    public native AVRational sample_aspect_ratio();

    public native AVBufferSrcParameters sample_aspect_ratio(AVRational aVRational);

    @ByRef
    public native AVRational frame_rate();

    public native AVBufferSrcParameters frame_rate(AVRational aVRational);

    public native AVBufferRef hw_frames_ctx();

    public native AVBufferSrcParameters hw_frames_ctx(AVBufferRef aVBufferRef);

    public native int sample_rate();

    public native AVBufferSrcParameters sample_rate(int i);

    @ByRef
    public native AVChannelLayout ch_layout();

    public native AVBufferSrcParameters ch_layout(AVChannelLayout aVChannelLayout);

    @Cast({"AVColorSpace"})
    public native int color_space();

    public native AVBufferSrcParameters color_space(int i);

    @Cast({"AVColorRange"})
    public native int color_range();

    public native AVBufferSrcParameters color_range(int i);

    static {
        Loader.load();
    }

    public AVBufferSrcParameters() {
        super((Pointer) null);
        allocate();
    }

    public AVBufferSrcParameters(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVBufferSrcParameters(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBufferSrcParameters position(long position) {
        return (AVBufferSrcParameters) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBufferSrcParameters getPointer(long i) {
        return (AVBufferSrcParameters) new AVBufferSrcParameters(this).offsetAddress(i);
    }
}
