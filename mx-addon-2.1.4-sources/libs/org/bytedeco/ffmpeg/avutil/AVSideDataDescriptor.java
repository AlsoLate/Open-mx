package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVSideDataDescriptor.class */
@Properties(inherit = {avutil.class})
public class AVSideDataDescriptor extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVSideDataDescriptor name(BytePointer bytePointer);

    @Cast({"unsigned"})
    public native int props();

    public native AVSideDataDescriptor props(int i);

    static {
        Loader.load();
    }

    public AVSideDataDescriptor() {
        super((Pointer) null);
        allocate();
    }

    public AVSideDataDescriptor(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVSideDataDescriptor(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSideDataDescriptor position(long position) {
        return (AVSideDataDescriptor) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSideDataDescriptor getPointer(long i) {
        return (AVSideDataDescriptor) new AVSideDataDescriptor(this).offsetAddress(i);
    }
}
