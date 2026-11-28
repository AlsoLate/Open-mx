package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVOutputFormat.class */
@Properties(inherit = {avformat.class})
public class AVOutputFormat extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVOutputFormat name(BytePointer bytePointer);

    @Cast({"const char*"})
    public native BytePointer long_name();

    public native AVOutputFormat long_name(BytePointer bytePointer);

    @Cast({"const char*"})
    public native BytePointer mime_type();

    public native AVOutputFormat mime_type(BytePointer bytePointer);

    @Cast({"const char*"})
    public native BytePointer extensions();

    public native AVOutputFormat extensions(BytePointer bytePointer);

    @Cast({"AVCodecID"})
    public native int audio_codec();

    public native AVOutputFormat audio_codec(int i);

    @Cast({"AVCodecID"})
    public native int video_codec();

    public native AVOutputFormat video_codec(int i);

    @Cast({"AVCodecID"})
    public native int subtitle_codec();

    public native AVOutputFormat subtitle_codec(int i);

    public native int flags();

    public native AVOutputFormat flags(int i);

    @MemberGetter
    @Const
    public native AVCodecTag codec_tag(int i);

    @MemberGetter
    @Cast({"const AVCodecTag*const*"})
    public native PointerPointer codec_tag();

    @Const
    public native AVClass priv_class();

    public native AVOutputFormat priv_class(AVClass aVClass);

    static {
        Loader.load();
    }

    public AVOutputFormat() {
        super((Pointer) null);
        allocate();
    }

    public AVOutputFormat(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVOutputFormat(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOutputFormat position(long position) {
        return (AVOutputFormat) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOutputFormat getPointer(long i) {
        return (AVOutputFormat) new AVOutputFormat(this).offsetAddress(i);
    }
}
