package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVBPrint.class */
@Properties(inherit = {avutil.class})
public class AVBPrint extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"char*"})
    public native BytePointer str();

    public native AVBPrint str(BytePointer bytePointer);

    @Cast({"unsigned"})
    public native int len();

    public native AVBPrint len(int i);

    @Cast({"unsigned"})
    public native int size();

    public native AVBPrint size(int i);

    @Cast({"unsigned"})
    public native int size_max();

    public native AVBPrint size_max(int i);

    @Cast({"char"})
    public native byte reserved_internal_buffer(int i);

    public native AVBPrint reserved_internal_buffer(int i, byte b);

    @MemberGetter
    @Cast({"char*"})
    public native BytePointer reserved_internal_buffer();

    @Cast({"char"})
    public native byte reserved_padding(int i);

    public native AVBPrint reserved_padding(int i, byte b);

    @MemberGetter
    @Cast({"char*"})
    public native BytePointer reserved_padding();

    static {
        Loader.load();
    }

    public AVBPrint() {
        super((Pointer) null);
        allocate();
    }

    public AVBPrint(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVBPrint(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBPrint position(long position) {
        return (AVBPrint) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBPrint getPointer(long i) {
        return (AVBPrint) new AVBPrint(this).offsetAddress(i);
    }
}
