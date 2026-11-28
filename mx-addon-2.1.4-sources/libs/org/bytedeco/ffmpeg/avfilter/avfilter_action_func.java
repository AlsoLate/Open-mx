package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/avfilter_action_func.class */
@Properties(inherit = {avfilter.class})
public class avfilter_action_func extends FunctionPointer {
    private native void allocate();

    public native int call(AVFilterContext aVFilterContext, Pointer pointer, int i, int i2);

    static {
        Loader.load();
    }

    public avfilter_action_func(Pointer p) {
        super(p);
    }

    protected avfilter_action_func() {
        allocate();
    }
}
