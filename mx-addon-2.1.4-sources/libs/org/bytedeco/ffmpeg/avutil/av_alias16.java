package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/av_alias16.class */
@Properties(inherit = {avutil.class})
public class av_alias16 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint16_t"})
    public native short u16();

    public native av_alias16 u16(short s);

    @Cast({"uint8_t"})
    public native byte u8(int i);

    public native av_alias16 u8(int i, byte b);

    @MemberGetter
    @Cast({"uint8_t*"})
    public native BytePointer u8();

    static {
        Loader.load();
    }

    public av_alias16() {
        super((Pointer) null);
        allocate();
    }

    public av_alias16(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public av_alias16(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public av_alias16 position(long position) {
        return (av_alias16) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public av_alias16 getPointer(long i) {
        return (av_alias16) new av_alias16(this).offsetAddress(i);
    }
}
