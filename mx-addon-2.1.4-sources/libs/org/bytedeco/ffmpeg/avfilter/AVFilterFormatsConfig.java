package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterFormatsConfig.class */
@Properties(inherit = {avfilter.class})
public class AVFilterFormatsConfig extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVFilterFormats formats();

    public native AVFilterFormatsConfig formats(AVFilterFormats aVFilterFormats);

    public native AVFilterFormats samplerates();

    public native AVFilterFormatsConfig samplerates(AVFilterFormats aVFilterFormats);

    @Cast({"AVFilterChannelLayouts*"})
    public native Pointer channel_layouts();

    public native AVFilterFormatsConfig channel_layouts(Pointer pointer);

    public native AVFilterFormats color_spaces();

    public native AVFilterFormatsConfig color_spaces(AVFilterFormats aVFilterFormats);

    public native AVFilterFormats color_ranges();

    public native AVFilterFormatsConfig color_ranges(AVFilterFormats aVFilterFormats);

    static {
        Loader.load();
    }

    public AVFilterFormatsConfig() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterFormatsConfig(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterFormatsConfig(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterFormatsConfig position(long position) {
        return (AVFilterFormatsConfig) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterFormatsConfig getPointer(long i) {
        return (AVFilterFormatsConfig) new AVFilterFormatsConfig(this).offsetAddress(i);
    }
}
