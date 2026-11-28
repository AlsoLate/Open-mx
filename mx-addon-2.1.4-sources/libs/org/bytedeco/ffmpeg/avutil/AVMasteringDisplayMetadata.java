package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVMasteringDisplayMetadata.class */
@Properties(inherit = {avutil.class})
public class AVMasteringDisplayMetadata extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @ByRef
    public native AVRational display_primaries(int i, int i2);

    public native AVMasteringDisplayMetadata display_primaries(int i, int i2, AVRational aVRational);

    @MemberGetter
    @Cast({"AVRational(* /*[3]*/ )[2]"})
    public native AVRational display_primaries();

    @ByRef
    public native AVRational white_point(int i);

    public native AVMasteringDisplayMetadata white_point(int i, AVRational aVRational);

    @MemberGetter
    public native AVRational white_point();

    @ByRef
    public native AVRational min_luminance();

    public native AVMasteringDisplayMetadata min_luminance(AVRational aVRational);

    @ByRef
    public native AVRational max_luminance();

    public native AVMasteringDisplayMetadata max_luminance(AVRational aVRational);

    public native int has_primaries();

    public native AVMasteringDisplayMetadata has_primaries(int i);

    public native int has_luminance();

    public native AVMasteringDisplayMetadata has_luminance(int i);

    static {
        Loader.load();
    }

    public AVMasteringDisplayMetadata() {
        super((Pointer) null);
        allocate();
    }

    public AVMasteringDisplayMetadata(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVMasteringDisplayMetadata(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVMasteringDisplayMetadata position(long position) {
        return (AVMasteringDisplayMetadata) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVMasteringDisplayMetadata getPointer(long i) {
        return (AVMasteringDisplayMetadata) new AVMasteringDisplayMetadata(this).offsetAddress(i);
    }
}
