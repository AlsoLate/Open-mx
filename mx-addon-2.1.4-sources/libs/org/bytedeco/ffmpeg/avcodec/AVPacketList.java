package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVPacketList.class */
@Properties(inherit = {avcodec.class})
public class AVPacketList extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @ByRef
    public native AVPacket pkt();

    public native AVPacketList pkt(AVPacket aVPacket);

    public native AVPacketList next();

    public native AVPacketList next(AVPacketList aVPacketList);

    static {
        Loader.load();
    }

    public AVPacketList() {
        super((Pointer) null);
        allocate();
    }

    public AVPacketList(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVPacketList(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPacketList position(long position) {
        return (AVPacketList) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPacketList getPointer(long i) {
        return (AVPacketList) new AVPacketList(this).offsetAddress(i);
    }
}
