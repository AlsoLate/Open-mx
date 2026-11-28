package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVProducerReferenceTime.class */
@Properties(inherit = {avcodec.class})
public class AVProducerReferenceTime extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"int64_t"})
    public native long wallclock();

    public native AVProducerReferenceTime wallclock(long j);

    public native int flags();

    public native AVProducerReferenceTime flags(int i);

    static {
        Loader.load();
    }

    public AVProducerReferenceTime() {
        super((Pointer) null);
        allocate();
    }

    public AVProducerReferenceTime(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVProducerReferenceTime(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVProducerReferenceTime position(long position) {
        return (AVProducerReferenceTime) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVProducerReferenceTime getPointer(long i) {
        return (AVProducerReferenceTime) new AVProducerReferenceTime(this).offsetAddress(i);
    }
}
