package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVSubtitle.class */
@Properties(inherit = {avcodec.class})
public class AVSubtitle extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"uint16_t"})
    public native short format();

    public native AVSubtitle format(short s);

    @Cast({"uint32_t"})
    public native int start_display_time();

    public native AVSubtitle start_display_time(int i);

    @Cast({"uint32_t"})
    public native int end_display_time();

    public native AVSubtitle end_display_time(int i);

    @Cast({"unsigned"})
    public native int num_rects();

    public native AVSubtitle num_rects(int i);

    public native AVSubtitleRect rects(int i);

    public native AVSubtitle rects(int i, AVSubtitleRect aVSubtitleRect);

    @Cast({"AVSubtitleRect**"})
    public native PointerPointer rects();

    public native AVSubtitle rects(PointerPointer pointerPointer);

    @Cast({"int64_t"})
    public native long pts();

    public native AVSubtitle pts(long j);

    static {
        Loader.load();
    }

    public AVSubtitle() {
        super((Pointer) null);
        allocate();
    }

    public AVSubtitle(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVSubtitle(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSubtitle position(long position) {
        return (AVSubtitle) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSubtitle getPointer(long i) {
        return (AVSubtitle) new AVSubtitle(this).offsetAddress(i);
    }
}
