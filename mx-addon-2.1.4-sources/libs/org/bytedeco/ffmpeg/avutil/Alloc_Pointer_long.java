package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/Alloc_Pointer_long.class */
@Properties(inherit = {avutil.class})
public class Alloc_Pointer_long extends FunctionPointer {
    private native void allocate();

    public native AVBufferRef call(Pointer pointer, @Cast({"size_t"}) long j);

    static {
        Loader.load();
    }

    public Alloc_Pointer_long(Pointer p) {
        super(p);
    }

    protected Alloc_Pointer_long() {
        allocate();
    }
}
