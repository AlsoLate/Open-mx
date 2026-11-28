package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVComponentDescriptor.class */
@Properties(inherit = {avutil.class})
public class AVComponentDescriptor extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int plane();

    public native AVComponentDescriptor plane(int i);

    public native int step();

    public native AVComponentDescriptor step(int i);

    public native int offset();

    public native AVComponentDescriptor offset(int i);

    public native int shift();

    public native AVComponentDescriptor shift(int i);

    public native int depth();

    public native AVComponentDescriptor depth(int i);

    static {
        Loader.load();
    }

    public AVComponentDescriptor() {
        super((Pointer) null);
        allocate();
    }

    public AVComponentDescriptor(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVComponentDescriptor(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVComponentDescriptor position(long position) {
        return (AVComponentDescriptor) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVComponentDescriptor getPointer(long i) {
        return (AVComponentDescriptor) new AVComponentDescriptor(this).offsetAddress(i);
    }
}
