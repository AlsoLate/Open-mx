package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVBSFContext.class */
@Properties(inherit = {avcodec.class})
public class AVBSFContext extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVBSFContext av_class(AVClass aVClass);

    @Const
    public native AVBitStreamFilter filter();

    public native AVBSFContext filter(AVBitStreamFilter aVBitStreamFilter);

    public native Pointer priv_data();

    public native AVBSFContext priv_data(Pointer pointer);

    public native AVCodecParameters par_in();

    public native AVBSFContext par_in(AVCodecParameters aVCodecParameters);

    public native AVCodecParameters par_out();

    public native AVBSFContext par_out(AVCodecParameters aVCodecParameters);

    @ByRef
    public native AVRational time_base_in();

    public native AVBSFContext time_base_in(AVRational aVRational);

    @ByRef
    public native AVRational time_base_out();

    public native AVBSFContext time_base_out(AVRational aVRational);

    static {
        Loader.load();
    }

    public AVBSFContext() {
        super((Pointer) null);
        allocate();
    }

    public AVBSFContext(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVBSFContext(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBSFContext position(long position) {
        return (AVBSFContext) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVBSFContext getPointer(long i) {
        return (AVBSFContext) new AVBSFContext(this).offsetAddress(i);
    }
}
