package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVContentLightMetadata.class */
@Properties(inherit = {avutil.class})
public class AVContentLightMetadata extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"unsigned"})
    public native int MaxCLL();

    public native AVContentLightMetadata MaxCLL(int i);

    @Cast({"unsigned"})
    public native int MaxFALL();

    public native AVContentLightMetadata MaxFALL(int i);

    static {
        Loader.load();
    }

    public AVContentLightMetadata() {
        super((Pointer) null);
        allocate();
    }

    public AVContentLightMetadata(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVContentLightMetadata(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVContentLightMetadata position(long position) {
        return (AVContentLightMetadata) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVContentLightMetadata getPointer(long i) {
        return (AVContentLightMetadata) new AVContentLightMetadata(this).offsetAddress(i);
    }
}
