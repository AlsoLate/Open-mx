package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/Cmp_Const_Pointer_Const_Pointer.class */
@Properties(inherit = {avutil.class})
public class Cmp_Const_Pointer_Const_Pointer extends FunctionPointer {
    private native void allocate();

    public native int call(@Const Pointer pointer, @Const Pointer pointer2);

    static {
        Loader.load();
    }

    public Cmp_Const_Pointer_Const_Pointer(Pointer p) {
        super(p);
    }

    protected Cmp_Const_Pointer_Const_Pointer() {
        allocate();
    }
}
