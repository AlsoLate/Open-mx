package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/av_tx_fn.class */
@Properties(inherit = {avutil.class})
public class av_tx_fn extends FunctionPointer {
    private native void allocate();

    public native void call(AVTXContext aVTXContext, Pointer pointer, Pointer pointer2, @Cast({"ptrdiff_t"}) long j);

    static {
        Loader.load();
    }

    public av_tx_fn(Pointer p) {
        super(p);
    }

    protected av_tx_fn() {
        allocate();
    }
}
