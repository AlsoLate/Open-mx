package org.bytedeco.ffmpeg.avdevice;

import org.bytedeco.ffmpeg.presets.avdevice;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avdevice/AVDeviceInfoList.class */
@Properties(inherit = {avdevice.class})
public class AVDeviceInfoList extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native AVDeviceInfo devices(int i);

    public native AVDeviceInfoList devices(int i, AVDeviceInfo aVDeviceInfo);

    @Cast({"AVDeviceInfo**"})
    public native PointerPointer devices();

    public native AVDeviceInfoList devices(PointerPointer pointerPointer);

    public native int nb_devices();

    public native AVDeviceInfoList nb_devices(int i);

    public native int default_device();

    public native AVDeviceInfoList default_device(int i);

    static {
        Loader.load();
    }

    public AVDeviceInfoList() {
        super((Pointer) null);
        allocate();
    }

    public AVDeviceInfoList(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVDeviceInfoList(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDeviceInfoList position(long position) {
        return (AVDeviceInfoList) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDeviceInfoList getPointer(long i) {
        return (AVDeviceInfoList) new AVDeviceInfoList(this).offsetAddress(i);
    }
}
