package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.SizeTPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVFifoCB.class */
@Properties(inherit = {avutil.class})
public class AVFifoCB extends FunctionPointer {
    private native void allocate();

    public native int call(Pointer pointer, Pointer pointer2, @Cast({"size_t*"}) SizeTPointer sizeTPointer);

    static {
        Loader.load();
    }

    public AVFifoCB(Pointer p) {
        super(p);
    }

    protected AVFifoCB() {
        allocate();
    }
}
