package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVRegionOfInterest.class */
@Properties(inherit = {avutil.class})
public class AVRegionOfInterest extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint32_t"})
    public native int self_size();

    public native AVRegionOfInterest self_size(int i);

    public native int top();

    public native AVRegionOfInterest top(int i);

    public native int bottom();

    public native AVRegionOfInterest bottom(int i);

    public native int left();

    public native AVRegionOfInterest left(int i);

    public native int right();

    public native AVRegionOfInterest right(int i);

    @ByRef
    public native AVRational qoffset();

    public native AVRegionOfInterest qoffset(AVRational aVRational);

    static {
        Loader.load();
    }

    public AVRegionOfInterest() {
        super((Pointer) null);
        allocate();
    }

    public AVRegionOfInterest(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVRegionOfInterest(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVRegionOfInterest position(long position) {
        return (AVRegionOfInterest) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVRegionOfInterest getPointer(long i) {
        return (AVRegionOfInterest) new AVRegionOfInterest(this).offsetAddress(i);
    }
}
