package org.bytedeco.ffmpeg.avdevice;

import org.bytedeco.ffmpeg.presets.avdevice;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avdevice/AVDeviceRect.class */
@Properties(inherit = {avdevice.class})
public class AVDeviceRect extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int x();

    public native AVDeviceRect x(int i);

    public native int y();

    public native AVDeviceRect y(int i);

    public native int width();

    public native AVDeviceRect width(int i);

    public native int height();

    public native AVDeviceRect height(int i);

    static {
        Loader.load();
    }

    public AVDeviceRect() {
        super((Pointer) null);
        allocate();
    }

    public AVDeviceRect(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVDeviceRect(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDeviceRect position(long position) {
        return (AVDeviceRect) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDeviceRect getPointer(long i) {
        return (AVDeviceRect) new AVDeviceRect(this).offsetAddress(i);
    }
}
