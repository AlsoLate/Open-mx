package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVChannelLayout.class */
@Properties(inherit = {avutil.class})
public class AVChannelLayout extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"AVChannelOrder"})
    public native int order();

    public native AVChannelLayout order(int i);

    public native int nb_channels();

    public native AVChannelLayout nb_channels(int i);

    @Cast({"uint64_t"})
    @Name({"u.mask"})
    public native long u_mask();

    public native AVChannelLayout u_mask(long j);

    @Name({"u.map"})
    public native AVChannelCustom u_map();

    public native AVChannelLayout u_map(AVChannelCustom aVChannelCustom);

    public native Pointer opaque();

    public native AVChannelLayout opaque(Pointer pointer);

    static {
        Loader.load();
    }

    public AVChannelLayout() {
        super((Pointer) null);
        allocate();
    }

    public AVChannelLayout(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVChannelLayout(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVChannelLayout position(long position) {
        return (AVChannelLayout) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVChannelLayout getPointer(long i) {
        return (AVChannelLayout) new AVChannelLayout(this).offsetAddress(i);
    }
}
