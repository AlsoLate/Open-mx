package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVSubsampleEncryptionInfo.class */
@Properties(inherit = {avutil.class})
public class AVSubsampleEncryptionInfo extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"unsigned int"})
    public native int bytes_of_clear_data();

    public native AVSubsampleEncryptionInfo bytes_of_clear_data(int i);

    @Cast({"unsigned int"})
    public native int bytes_of_protected_data();

    public native AVSubsampleEncryptionInfo bytes_of_protected_data(int i);

    static {
        Loader.load();
    }

    public AVSubsampleEncryptionInfo() {
        super((Pointer) null);
        allocate();
    }

    public AVSubsampleEncryptionInfo(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVSubsampleEncryptionInfo(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSubsampleEncryptionInfo position(long position) {
        return (AVSubsampleEncryptionInfo) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSubsampleEncryptionInfo getPointer(long i) {
        return (AVSubsampleEncryptionInfo) new AVSubsampleEncryptionInfo(this).offsetAddress(i);
    }
}
