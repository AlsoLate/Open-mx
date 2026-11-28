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

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVInputFormat.class */
@Properties(inherit = {avformat.class})
public class AVInputFormat extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVInputFormat name(BytePointer bytePointer);

    @Cast({"const char*"})
    public native BytePointer long_name();

    public native AVInputFormat long_name(BytePointer bytePointer);

    public native int flags();

    public native AVInputFormat flags(int i);

    @Cast({"const char*"})
    public native BytePointer extensions();

    public native AVInputFormat extensions(BytePointer bytePointer);

    @MemberGetter
    @Const
    public native AVCodecTag codec_tag(int i);

    @MemberGetter
    @Cast({"const AVCodecTag*const*"})
    public native PointerPointer codec_tag();

    @Const
    public native AVClass priv_class();

    public native AVInputFormat priv_class(AVClass aVClass);

    @Cast({"const char*"})
    public native BytePointer mime_type();

    public native AVInputFormat mime_type(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVInputFormat() {
        super((Pointer) null);
        allocate();
    }

    public AVInputFormat(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVInputFormat(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVInputFormat position(long position) {
        return (AVInputFormat) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVInputFormat getPointer(long i) {
        return (AVInputFormat) new AVInputFormat(this).offsetAddress(i);
    }
}
