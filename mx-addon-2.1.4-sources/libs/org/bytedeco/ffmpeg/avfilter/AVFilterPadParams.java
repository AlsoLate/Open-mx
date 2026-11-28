package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterPadParams.class */
@Properties(inherit = {avfilter.class})
public class AVFilterPadParams extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"char*"})
    public native BytePointer label();

    public native AVFilterPadParams label(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVFilterPadParams() {
        super((Pointer) null);
        allocate();
    }

    public AVFilterPadParams(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFilterPadParams(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterPadParams position(long position) {
        return (AVFilterPadParams) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFilterPadParams getPointer(long i) {
        return (AVFilterPadParams) new AVFilterPadParams(this).offsetAddress(i);
    }
}
