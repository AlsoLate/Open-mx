package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/Func_AVCodecContext_Pointer_int_int.class */
@Properties(inherit = {avcodec.class})
public class Func_AVCodecContext_Pointer_int_int extends FunctionPointer {
    private native void allocate();

    public native int call(AVCodecContext aVCodecContext, Pointer pointer, int i, int i2);

    static {
        Loader.load();
    }

    public Func_AVCodecContext_Pointer_int_int(Pointer p) {
        super(p);
    }

    protected Func_AVCodecContext_Pointer_int_int() {
        allocate();
    }
}
