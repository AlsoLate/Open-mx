package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVDownmixInfo.class */
@Properties(inherit = {avutil.class})
public class AVDownmixInfo extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"AVDownmixType"})
    public native int preferred_downmix_type();

    public native AVDownmixInfo preferred_downmix_type(int i);

    public native double center_mix_level();

    public native AVDownmixInfo center_mix_level(double d);

    public native double center_mix_level_ltrt();

    public native AVDownmixInfo center_mix_level_ltrt(double d);

    public native double surround_mix_level();

    public native AVDownmixInfo surround_mix_level(double d);

    public native double surround_mix_level_ltrt();

    public native AVDownmixInfo surround_mix_level_ltrt(double d);

    public native double lfe_mix_level();

    public native AVDownmixInfo lfe_mix_level(double d);

    static {
        Loader.load();
    }

    public AVDownmixInfo() {
        super((Pointer) null);
        allocate();
    }

    public AVDownmixInfo(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVDownmixInfo(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDownmixInfo position(long position) {
        return (AVDownmixInfo) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDownmixInfo getPointer(long i) {
        return (AVDownmixInfo) new AVDownmixInfo(this).offsetAddress(i);
    }
}
