package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVIndexEntry.class */
@Properties(inherit = {avformat.class})
public class AVIndexEntry extends Pointer {
    public static final int AVINDEX_KEYFRAME = 1;
    public static final int AVINDEX_DISCARD_FRAME = 2;

    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"int64_t"})
    public native long pos();

    public native AVIndexEntry pos(long j);

    @Cast({"int64_t"})
    public native long timestamp();

    public native AVIndexEntry timestamp(long j);

    @NoOffset
    public native int flags();

    public native AVIndexEntry flags(int i);

    @NoOffset
    public native int size();

    public native AVIndexEntry size(int i);

    public native int min_distance();

    public native AVIndexEntry min_distance(int i);

    static {
        Loader.load();
    }

    public AVIndexEntry() {
        super((Pointer) null);
        allocate();
    }

    public AVIndexEntry(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVIndexEntry(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVIndexEntry position(long position) {
        return (AVIndexEntry) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVIndexEntry getPointer(long i) {
        return (AVIndexEntry) new AVIndexEntry(this).offsetAddress(i);
    }
}
