package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/Funcs2_Pointer_double_double.class */
@Properties(inherit = {avutil.class})
public class Funcs2_Pointer_double_double extends FunctionPointer {
    private native void allocate();

    public native double call(Pointer pointer, double d, double d2);

    static {
        Loader.load();
    }

    public Funcs2_Pointer_double_double(Pointer p) {
        super(p);
    }

    protected Funcs2_Pointer_double_double() {
        allocate();
    }
}
