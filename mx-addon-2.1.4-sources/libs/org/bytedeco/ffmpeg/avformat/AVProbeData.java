package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVProbeData.class */
@Properties(inherit = {avformat.class})
public class AVProbeData extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer filename();

    public native AVProbeData filename(BytePointer bytePointer);

    @Cast({"unsigned char*"})
    public native BytePointer buf();

    public native AVProbeData buf(BytePointer bytePointer);

    public native int buf_size();

    public native AVProbeData buf_size(int i);

    @Cast({"const char*"})
    public native BytePointer mime_type();

    public native AVProbeData mime_type(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVProbeData() {
        super((Pointer) null);
        allocate();
    }

    public AVProbeData(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVProbeData(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVProbeData position(long position) {
        return (AVProbeData) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVProbeData getPointer(long i) {
        return (AVProbeData) new AVProbeData(this).offsetAddress(i);
    }
}
