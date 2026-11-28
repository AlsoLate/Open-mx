package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVChapter.class */
@Properties(inherit = {avformat.class})
public class AVChapter extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"int64_t"})
    public native long id();

    public native AVChapter id(long j);

    @ByRef
    public native AVRational time_base();

    public native AVChapter time_base(AVRational aVRational);

    @Cast({"int64_t"})
    public native long start();

    public native AVChapter start(long j);

    @Cast({"int64_t"})
    public native long end();

    public native AVChapter end(long j);

    public native AVDictionary metadata();

    public native AVChapter metadata(AVDictionary aVDictionary);

    static {
        Loader.load();
    }

    public AVChapter() {
        super((Pointer) null);
        allocate();
    }

    public AVChapter(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVChapter(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVChapter position(long position) {
        return (AVChapter) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVChapter getPointer(long i) {
        return (AVChapter) new AVChapter(this).offsetAddress(i);
    }
}
