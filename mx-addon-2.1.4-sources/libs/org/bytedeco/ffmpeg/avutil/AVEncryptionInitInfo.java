package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVEncryptionInitInfo.class */
@Properties(inherit = {avutil.class})
public class AVEncryptionInitInfo extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint8_t*"})
    public native BytePointer system_id();

    public native AVEncryptionInitInfo system_id(BytePointer bytePointer);

    @Cast({"uint32_t"})
    public native int system_id_size();

    public native AVEncryptionInitInfo system_id_size(int i);

    @Cast({"uint8_t*"})
    public native BytePointer key_ids(int i);

    public native AVEncryptionInitInfo key_ids(int i, BytePointer bytePointer);

    @Cast({"uint8_t**"})
    public native PointerPointer key_ids();

    public native AVEncryptionInitInfo key_ids(PointerPointer pointerPointer);

    @Cast({"uint32_t"})
    public native int num_key_ids();

    public native AVEncryptionInitInfo num_key_ids(int i);

    @Cast({"uint32_t"})
    public native int key_id_size();

    public native AVEncryptionInitInfo key_id_size(int i);

    @Cast({"uint8_t*"})
    public native BytePointer data();

    public native AVEncryptionInitInfo data(BytePointer bytePointer);

    @Cast({"uint32_t"})
    public native int data_size();

    public native AVEncryptionInitInfo data_size(int i);

    public native AVEncryptionInitInfo next();

    public native AVEncryptionInitInfo next(AVEncryptionInitInfo aVEncryptionInitInfo);

    static {
        Loader.load();
    }

    public AVEncryptionInitInfo() {
        super((Pointer) null);
        allocate();
    }

    public AVEncryptionInitInfo(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVEncryptionInitInfo(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVEncryptionInitInfo position(long position) {
        return (AVEncryptionInitInfo) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVEncryptionInitInfo getPointer(long i) {
        return (AVEncryptionInitInfo) new AVEncryptionInitInfo(this).offsetAddress(i);
    }
}
