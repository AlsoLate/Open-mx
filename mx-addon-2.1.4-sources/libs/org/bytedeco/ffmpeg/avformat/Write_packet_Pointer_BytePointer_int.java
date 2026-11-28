package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/Write_packet_Pointer_BytePointer_int.class */
@Properties(inherit = {avformat.class})
public class Write_packet_Pointer_BytePointer_int extends FunctionPointer {
    private native void allocate();

    public native int call(Pointer pointer, @Cast({"const uint8_t*"}) BytePointer bytePointer, int i);

    static {
        Loader.load();
    }

    public Write_packet_Pointer_BytePointer_int(Pointer p) {
        super(p);
    }

    protected Write_packet_Pointer_BytePointer_int() {
        allocate();
    }
}
