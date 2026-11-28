package org.bytedeco.ffmpeg.avdevice;

import org.bytedeco.ffmpeg.presets.avdevice;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avdevice/AVDeviceInfo.class */
@Properties(inherit = {avdevice.class})
public class AVDeviceInfo extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"char*"})
    public native BytePointer device_name();

    public native AVDeviceInfo device_name(BytePointer bytePointer);

    @Cast({"char*"})
    public native BytePointer device_description();

    public native AVDeviceInfo device_description(BytePointer bytePointer);

    @Cast({"AVMediaType*"})
    public native IntPointer media_types();

    public native AVDeviceInfo media_types(IntPointer intPointer);

    public native int nb_media_types();

    public native AVDeviceInfo nb_media_types(int i);

    static {
        Loader.load();
    }

    public AVDeviceInfo() {
        super((Pointer) null);
        allocate();
    }

    public AVDeviceInfo(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVDeviceInfo(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDeviceInfo position(long position) {
        return (AVDeviceInfo) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDeviceInfo getPointer(long i) {
        return (AVDeviceInfo) new AVDeviceInfo(this).offsetAddress(i);
    }
}
