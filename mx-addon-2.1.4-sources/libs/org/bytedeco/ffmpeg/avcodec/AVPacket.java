package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.avutil.AVBufferRef;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVPacket.class */
@Properties(inherit = {avcodec.class})
public class AVPacket extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVBufferRef buf();

    public native AVPacket buf(AVBufferRef aVBufferRef);

    @Cast({"int64_t"})
    public native long pts();

    public native AVPacket pts(long j);

    @Cast({"int64_t"})
    public native long dts();

    public native AVPacket dts(long j);

    @Cast({"uint8_t*"})
    public native BytePointer data();

    public native AVPacket data(BytePointer bytePointer);

    public native int size();

    public native AVPacket size(int i);

    public native int stream_index();

    public native AVPacket stream_index(int i);

    public native int flags();

    public native AVPacket flags(int i);

    public native AVPacketSideData side_data();

    public native AVPacket side_data(AVPacketSideData aVPacketSideData);

    public native int side_data_elems();

    public native AVPacket side_data_elems(int i);

    @Cast({"int64_t"})
    public native long duration();

    public native AVPacket duration(long j);

    @Cast({"int64_t"})
    public native long pos();

    public native AVPacket pos(long j);

    public native Pointer opaque();

    public native AVPacket opaque(Pointer pointer);

    public native AVBufferRef opaque_ref();

    public native AVPacket opaque_ref(AVBufferRef aVBufferRef);

    @ByRef
    public native AVRational time_base();

    public native AVPacket time_base(AVRational aVRational);

    static {
        Loader.load();
    }

    public AVPacket() {
        super((Pointer) null);
        allocate();
    }

    public AVPacket(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVPacket(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPacket position(long position) {
        return (AVPacket) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPacket getPointer(long i) {
        return (AVPacket) new AVPacket(this).offsetAddress(i);
    }
}
