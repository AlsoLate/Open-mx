package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVReplayGain.class */
@Properties(inherit = {avutil.class})
public class AVReplayGain extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int track_gain();

    public native AVReplayGain track_gain(int i);

    @Cast({"uint32_t"})
    public native int track_peak();

    public native AVReplayGain track_peak(int i);

    public native int album_gain();

    public native AVReplayGain album_gain(int i);

    @Cast({"uint32_t"})
    public native int album_peak();

    public native AVReplayGain album_peak(int i);

    static {
        Loader.load();
    }

    public AVReplayGain() {
        super((Pointer) null);
        allocate();
    }

    public AVReplayGain(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVReplayGain(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVReplayGain position(long position) {
        return (AVReplayGain) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVReplayGain getPointer(long i) {
        return (AVReplayGain) new AVReplayGain(this).offsetAddress(i);
    }
}
