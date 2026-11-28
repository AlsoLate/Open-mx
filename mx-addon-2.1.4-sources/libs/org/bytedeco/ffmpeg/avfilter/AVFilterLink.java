package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.avutil.AVChannelLayout;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterLink.class */
@Properties(inherit = {avfilter.class})
public class AVFilterLink extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVFilterContext src();

    public native AVFilterLink src(AVFilterContext aVFilterContext);

    public native AVFilterPad srcpad();

    public native AVFilterLink srcpad(AVFilterPad aVFilterPad);

    public native AVFilterContext dst();

    public native AVFilterLink dst(AVFilterContext aVFilterContext);

    public native AVFilterPad dstpad();

    public native AVFilterLink dstpad(AVFilterPad aVFilterPad);

    @Cast({"AVMediaType"})
    public native int type();

    public native AVFilterLink type(int i);

    public native int format();

    public native AVFilterLink format(int i);

    public native int w();

    public native AVFilterLink w(int i);

    public native int h();

    public native AVFilterLink h(int i);

    @ByRef
    public native AVRational sample_aspect_ratio();

    public native AVFilterLink sample_aspect_ratio(AVRational aVRational);

    @Cast({"AVColorSpace"})
    public native int colorspace();

    public native AVFilterLink colorspace(int i);

    @Cast({"AVColorRange"})
    public native int color_range();

    public native AVFilterLink color_range(int i);

    public native int sample_rate();

    public native AVFilterLink sample_rate(int i);

    @ByRef
    public native AVChannelLayout ch_layout();

    public native AVFilterLink ch_layout(AVChannelLayout aVChannelLayout);

    @ByRef
    public native AVRational time_base();

    public native AVFilterLink time_base(AVRational aVRational);

    @ByRef
    public native AVFilterFormatsConfig incfg();

    public native AVFilterLink incfg(AVFilterFormatsConfig aVFilterFormatsConfig);

    @ByRef
    public native AVFilterFormatsConfig outcfg();

    public native AVFilterLink outcfg(AVFilterFormatsConfig aVFilterFormatsConfig);

    static {
        Loader.load();
    }

    public AVFilterLink() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterLink(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterLink(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterLink position(long position) {
        return (AVFilterLink) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterLink getPointer(long i) {
        return (AVFilterLink) new AVFilterLink(this).offsetAddress(i);
    }
}
