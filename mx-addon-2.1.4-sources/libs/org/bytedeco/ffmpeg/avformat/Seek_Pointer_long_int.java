package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/Seek_Pointer_long_int.class */
@Properties(inherit = {avformat.class})
public class Seek_Pointer_long_int extends FunctionPointer {
    private native void allocate();

    @Cast({"int64_t"})
    public native long call(Pointer pointer, @Cast({"int64_t"}) long j, int i);

    static {
        Loader.load();
    }

    public Seek_Pointer_long_int(Pointer p) {
        super(p);
    }

    protected Seek_Pointer_long_int() {
        allocate();
    }
}
