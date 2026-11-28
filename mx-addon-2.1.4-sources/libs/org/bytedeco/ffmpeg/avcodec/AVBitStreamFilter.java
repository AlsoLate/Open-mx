package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVBitStreamFilter.class */
@Properties(inherit = {avcodec.class})
public class AVBitStreamFilter extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer name();

    public native AVBitStreamFilter name(BytePointer bytePointer);

    @Cast({"const AVCodecID*"})
    public native IntPointer codec_ids();

    public native AVBitStreamFilter codec_ids(IntPointer intPointer);

    @Const
    public native AVClass priv_class();

    public native AVBitStreamFilter priv_class(AVClass aVClass);

    static {
        Loader.load();
    }

    public AVBitStreamFilter() {
        super((Pointer) null);
        allocate();
    }

    public AVBitStreamFilter(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVBitStreamFilter(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBitStreamFilter position(long position) {
        return (AVBitStreamFilter) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBitStreamFilter getPointer(long i) {
        return (AVBitStreamFilter) new AVBitStreamFilter(this).offsetAddress(i);
    }
}
