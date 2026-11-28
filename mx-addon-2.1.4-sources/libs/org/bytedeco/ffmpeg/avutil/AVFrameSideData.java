package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVFrameSideData.class */
@Properties(inherit = {avutil.class})
public class AVFrameSideData extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"AVFrameSideDataType"})
    public native int type();

    public native AVFrameSideData type(int i);

    @Cast({"uint8_t*"})
    public native BytePointer data();

    public native AVFrameSideData data(BytePointer bytePointer);

    @Cast({"size_t"})
    public native long size();

    public native AVFrameSideData size(long j);

    public native AVDictionary metadata();

    public native AVFrameSideData metadata(AVDictionary aVDictionary);

    public native AVBufferRef buf();

    public native AVFrameSideData buf(AVBufferRef aVBufferRef);

    static {
        Loader.load();
    }

    public AVFrameSideData() {
        super((Pointer) null);
        allocate();
    }

    public AVFrameSideData(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFrameSideData(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFrameSideData position(long position) {
        return (AVFrameSideData) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFrameSideData getPointer(long i) {
        return (AVFrameSideData) new AVFrameSideData(this).offsetAddress(i);
    }
}
