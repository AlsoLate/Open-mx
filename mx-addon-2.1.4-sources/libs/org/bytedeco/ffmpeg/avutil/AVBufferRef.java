package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVBufferRef.class */
@Properties(inherit = {avutil.class})
public class AVBufferRef extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVBuffer buffer();

    public native AVBufferRef buffer(AVBuffer aVBuffer);

    @Cast({"uint8_t*"})
    public native BytePointer data();

    public native AVBufferRef data(BytePointer bytePointer);

    @Cast({"size_t"})
    public native long size();

    public native AVBufferRef size(long j);

    static {
        Loader.load();
    }

    public AVBufferRef() {
        super((Pointer) null);
        allocate();
    }

    public AVBufferRef(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVBufferRef(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBufferRef position(long position) {
        return (AVBufferRef) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBufferRef getPointer(long i) {
        return (AVBufferRef) new AVBufferRef(this).offsetAddress(i);
    }
}
