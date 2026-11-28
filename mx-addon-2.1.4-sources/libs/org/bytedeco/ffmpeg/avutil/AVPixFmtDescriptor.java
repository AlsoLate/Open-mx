package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVPixFmtDescriptor.class */
@Properties(inherit = {avutil.class})
public class AVPixFmtDescriptor extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVPixFmtDescriptor name(BytePointer bytePointer);

    @Cast({"uint8_t"})
    public native byte nb_components();

    public native AVPixFmtDescriptor nb_components(byte b);

    @Cast({"uint8_t"})
    public native byte log2_chroma_w();

    public native AVPixFmtDescriptor log2_chroma_w(byte b);

    @Cast({"uint8_t"})
    public native byte log2_chroma_h();

    public native AVPixFmtDescriptor log2_chroma_h(byte b);

    @Cast({"uint64_t"})
    public native long flags();

    public native AVPixFmtDescriptor flags(long j);

    @ByRef
    public native AVComponentDescriptor comp(int i);

    public native AVPixFmtDescriptor comp(int i, AVComponentDescriptor aVComponentDescriptor);

    @MemberGetter
    public native AVComponentDescriptor comp();

    @Cast({"const char*"})
    public native BytePointer alias();

    public native AVPixFmtDescriptor alias(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVPixFmtDescriptor() {
        super((Pointer) null);
        allocate();
    }

    public AVPixFmtDescriptor(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVPixFmtDescriptor(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPixFmtDescriptor position(long position) {
        return (AVPixFmtDescriptor) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVPixFmtDescriptor getPointer(long i) {
        return (AVPixFmtDescriptor) new AVPixFmtDescriptor(this).offsetAddress(i);
    }
}
