package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/Free_Pointer_BytePointer.class */
@Properties(inherit = {avutil.class})
public class Free_Pointer_BytePointer extends FunctionPointer {
    private native void allocate();

    public native void call(Pointer pointer, @Cast({"uint8_t*"}) BytePointer bytePointer);

    static {
        Loader.load();
    }

    public Free_Pointer_BytePointer(Pointer p) {
        super(p);
    }

    protected Free_Pointer_BytePointer() {
        allocate();
    }
}
