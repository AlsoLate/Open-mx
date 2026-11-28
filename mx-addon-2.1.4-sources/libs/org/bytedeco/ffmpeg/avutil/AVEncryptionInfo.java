package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVEncryptionInfo.class */
@Properties(inherit = {avutil.class})
public class AVEncryptionInfo extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint32_t"})
    public native int scheme();

    public native AVEncryptionInfo scheme(int i);

    @Cast({"uint32_t"})
    public native int crypt_byte_block();

    public native AVEncryptionInfo crypt_byte_block(int i);

    @Cast({"uint32_t"})
    public native int skip_byte_block();

    public native AVEncryptionInfo skip_byte_block(int i);

    @Cast({"uint8_t*"})
    public native BytePointer key_id();

    public native AVEncryptionInfo key_id(BytePointer bytePointer);

    @Cast({"uint32_t"})
    public native int key_id_size();

    public native AVEncryptionInfo key_id_size(int i);

    @Cast({"uint8_t*"})
    public native BytePointer iv();

    public native AVEncryptionInfo iv(BytePointer bytePointer);

    @Cast({"uint32_t"})
    public native int iv_size();

    public native AVEncryptionInfo iv_size(int i);

    public native AVSubsampleEncryptionInfo subsamples();

    public native AVEncryptionInfo subsamples(AVSubsampleEncryptionInfo aVSubsampleEncryptionInfo);

    @Cast({"uint32_t"})
    public native int subsample_count();

    public native AVEncryptionInfo subsample_count(int i);

    static {
        Loader.load();
    }

    public AVEncryptionInfo() {
        super((Pointer) null);
        allocate();
    }

    public AVEncryptionInfo(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVEncryptionInfo(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVEncryptionInfo position(long position) {
        return (AVEncryptionInfo) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVEncryptionInfo getPointer(long i) {
        return (AVEncryptionInfo) new AVEncryptionInfo(this).offsetAddress(i);
    }
}
