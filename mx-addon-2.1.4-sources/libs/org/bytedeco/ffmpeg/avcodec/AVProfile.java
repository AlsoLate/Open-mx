package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVProfile.class */
@Properties(inherit = {avcodec.class})
public class AVProfile extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int profile();

    public native AVProfile profile(int i);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVProfile name(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVProfile() {
        super((Pointer) null);
        allocate();
    }

    public AVProfile(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVProfile(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVProfile position(long position) {
        return (AVProfile) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVProfile getPointer(long i) {
        return (AVProfile) new AVProfile(this).offsetAddress(i);
    }
}
