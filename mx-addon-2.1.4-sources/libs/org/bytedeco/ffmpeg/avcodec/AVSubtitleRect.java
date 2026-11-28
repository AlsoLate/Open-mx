package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVSubtitleRect.class */
@Properties(inherit = {avcodec.class})
public class AVSubtitleRect extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int x();

    public native AVSubtitleRect x(int i);

    public native int y();

    public native AVSubtitleRect y(int i);

    public native int w();

    public native AVSubtitleRect w(int i);

    public native int h();

    public native AVSubtitleRect h(int i);

    public native int nb_colors();

    public native AVSubtitleRect nb_colors(int i);

    @Cast({"uint8_t*"})
    public native BytePointer data(int i);

    public native AVSubtitleRect data(int i, BytePointer bytePointer);

    @MemberGetter
    @Cast({"uint8_t**"})
    public native PointerPointer data();

    public native int linesize(int i);

    public native AVSubtitleRect linesize(int i, int i2);

    @MemberGetter
    public native IntPointer linesize();

    public native int flags();

    public native AVSubtitleRect flags(int i);

    @Cast({"AVSubtitleType"})
    public native int type();

    public native AVSubtitleRect type(int i);

    @Cast({"char*"})
    public native BytePointer text();

    public native AVSubtitleRect text(BytePointer bytePointer);

    @Cast({"char*"})
    public native BytePointer ass();

    public native AVSubtitleRect ass(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVSubtitleRect() {
        super((Pointer) null);
        allocate();
    }

    public AVSubtitleRect(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVSubtitleRect(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSubtitleRect position(long position) {
        return (AVSubtitleRect) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVSubtitleRect getPointer(long i) {
        return (AVSubtitleRect) new AVSubtitleRect(this).offsetAddress(i);
    }
}
