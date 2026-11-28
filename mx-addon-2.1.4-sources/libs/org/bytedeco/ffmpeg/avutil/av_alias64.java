package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.ShortPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/av_alias64.class */
@Properties(inherit = {avutil.class})
public class av_alias64 extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint64_t"})
    public native long u64();

    public native av_alias64 u64(long j);

    @Cast({"uint32_t"})
    public native int u32(int i);

    public native av_alias64 u32(int i, int i2);

    @MemberGetter
    @Cast({"uint32_t*"})
    public native IntPointer u32();

    @Cast({"uint16_t"})
    public native short u16(int i);

    public native av_alias64 u16(int i, short s);

    @MemberGetter
    @Cast({"uint16_t*"})
    public native ShortPointer u16();

    @Cast({"uint8_t"})
    public native byte u8(int i);

    public native av_alias64 u8(int i, byte b);

    @MemberGetter
    @Cast({"uint8_t*"})
    public native BytePointer u8();

    public native double f64();

    public native av_alias64 f64(double d);

    public native float f32(int i);

    public native av_alias64 f32(int i, float f);

    @MemberGetter
    public native FloatPointer f32();

    static {
        Loader.load();
    }

    public av_alias64() {
        super((Pointer) null);
        allocate();
    }

    public av_alias64(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public av_alias64(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public av_alias64 position(long position) {
        return (av_alias64) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public av_alias64 getPointer(long i) {
        return (av_alias64) new av_alias64(this).offsetAddress(i);
    }
}
