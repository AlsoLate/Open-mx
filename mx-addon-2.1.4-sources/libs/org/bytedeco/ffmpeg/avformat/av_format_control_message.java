package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/av_format_control_message.class */
@Properties(inherit = {avformat.class})
public class av_format_control_message extends FunctionPointer {
    private native void allocate();

    public native int call(AVFormatContext aVFormatContext, int i, Pointer pointer, @Cast({"size_t"}) long j);

    static {
        Loader.load();
    }

    public av_format_control_message(Pointer p) {
        super(p);
    }

    protected av_format_control_message() {
        allocate();
    }
}
