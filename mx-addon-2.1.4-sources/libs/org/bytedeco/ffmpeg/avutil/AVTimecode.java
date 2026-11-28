package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVTimecode.class */
@Properties(inherit = {avutil.class})
public class AVTimecode extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int start();

    public native AVTimecode start(int i);

    @Cast({"uint32_t"})
    public native int flags();

    public native AVTimecode flags(int i);

    @ByRef
    public native AVRational rate();

    public native AVTimecode rate(AVRational aVRational);

    @Cast({"unsigned"})
    public native int fps();

    public native AVTimecode fps(int i);

    static {
        Loader.load();
    }

    public AVTimecode() {
        super((Pointer) null);
        allocate();
    }

    public AVTimecode(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVTimecode(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVTimecode position(long position) {
        return (AVTimecode) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVTimecode getPointer(long i) {
        return (AVTimecode) new AVTimecode(this).offsetAddress(i);
    }
}
