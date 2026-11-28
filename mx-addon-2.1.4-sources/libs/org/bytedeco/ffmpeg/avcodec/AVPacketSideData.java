package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVPacketSideData.class */
@Properties(inherit = {avcodec.class})
public class AVPacketSideData extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint8_t*"})
    public native BytePointer data();

    public native AVPacketSideData data(BytePointer bytePointer);

    @Cast({"size_t"})
    public native long size();

    public native AVPacketSideData size(long j);

    @Cast({"AVPacketSideDataType"})
    public native int type();

    public native AVPacketSideData type(int i);

    static {
        Loader.load();
    }

    public AVPacketSideData() {
        super((Pointer) null);
        allocate();
    }

    public AVPacketSideData(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVPacketSideData(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPacketSideData position(long position) {
        return (AVPacketSideData) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPacketSideData getPointer(long i) {
        return (AVPacketSideData) new AVPacketSideData(this).offsetAddress(i);
    }
}
