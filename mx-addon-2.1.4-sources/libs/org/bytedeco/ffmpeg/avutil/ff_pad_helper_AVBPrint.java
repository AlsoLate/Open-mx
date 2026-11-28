package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/ff_pad_helper_AVBPrint.class */
@Properties(inherit = {avutil.class})
public class ff_pad_helper_AVBPrint extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"char*"})
    public native BytePointer str();

    public native ff_pad_helper_AVBPrint str(BytePointer bytePointer);

    @Cast({"unsigned"})
    public native int len();

    public native ff_pad_helper_AVBPrint len(int i);

    @Cast({"unsigned"})
    public native int size();

    public native ff_pad_helper_AVBPrint size(int i);

    @Cast({"unsigned"})
    public native int size_max();

    public native ff_pad_helper_AVBPrint size_max(int i);

    @Cast({"char"})
    public native byte reserved_internal_buffer(int i);

    public native ff_pad_helper_AVBPrint reserved_internal_buffer(int i, byte b);

    @MemberGetter
    @Cast({"char*"})
    public native BytePointer reserved_internal_buffer();

    static {
        Loader.load();
    }

    public ff_pad_helper_AVBPrint() {
        super((Pointer) null);
        allocate();
    }

    public ff_pad_helper_AVBPrint(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public ff_pad_helper_AVBPrint(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ff_pad_helper_AVBPrint position(long position) {
        return (ff_pad_helper_AVBPrint) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ff_pad_helper_AVBPrint getPointer(long i) {
        return (ff_pad_helper_AVBPrint) new ff_pad_helper_AVBPrint(this).offsetAddress(i);
    }
}
