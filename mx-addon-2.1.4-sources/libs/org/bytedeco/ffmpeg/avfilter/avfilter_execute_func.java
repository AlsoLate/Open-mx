package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/avfilter_execute_func.class */
@Properties(inherit = {avfilter.class})
public class avfilter_execute_func extends FunctionPointer {
    private native void allocate();

    public native int call(AVFilterContext aVFilterContext, avfilter_action_func avfilter_action_funcVar, Pointer pointer, IntPointer intPointer, int i);

    static {
        Loader.load();
    }

    public avfilter_execute_func(Pointer p) {
        super(p);
    }

    protected avfilter_execute_func() {
        allocate();
    }
}
