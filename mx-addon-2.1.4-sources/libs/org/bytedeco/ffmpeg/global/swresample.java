package org.bytedeco.ffmpeg.global;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.IntBuffer;
import org.bytedeco.ffmpeg.avutil.AVChannelLayout;
import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.avutil.AVFrame;
import org.bytedeco.ffmpeg.swresample.SwrContext;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.ByPtrPtr;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.NoException;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/global/swresample.class */
public class swresample extends org.bytedeco.ffmpeg.presets.swresample {
    public static final int SWR_FLAG_RESAMPLE = 1;
    public static final int SWR_DITHER_NONE = 0;
    public static final int SWR_DITHER_RECTANGULAR = 1;
    public static final int SWR_DITHER_TRIANGULAR = 2;
    public static final int SWR_DITHER_TRIANGULAR_HIGHPASS = 3;
    public static final int SWR_DITHER_NS = 64;
    public static final int SWR_DITHER_NS_LIPSHITZ = 65;
    public static final int SWR_DITHER_NS_F_WEIGHTED = 66;
    public static final int SWR_DITHER_NS_MODIFIED_E_WEIGHTED = 67;
    public static final int SWR_DITHER_NS_IMPROVED_E_WEIGHTED = 68;
    public static final int SWR_DITHER_NS_SHIBATA = 69;
    public static final int SWR_DITHER_NS_LOW_SHIBATA = 70;
    public static final int SWR_DITHER_NS_HIGH_SHIBATA = 71;
    public static final int SWR_DITHER_NB = 72;
    public static final int SWR_ENGINE_SWR = 0;
    public static final int SWR_ENGINE_SOXR = 1;
    public static final int SWR_ENGINE_NB = 2;
    public static final int SWR_FILTER_TYPE_CUBIC = 0;
    public static final int SWR_FILTER_TYPE_BLACKMAN_NUTTALL = 1;
    public static final int SWR_FILTER_TYPE_KAISER = 2;
    public static final int LIBSWRESAMPLE_VERSION_MAJOR = 5;
    public static final int LIBSWRESAMPLE_VERSION_MINOR = 3;
    public static final int LIBSWRESAMPLE_VERSION_MICRO = 100;
    public static final int LIBSWRESAMPLE_VERSION_INT;
    public static final int LIBSWRESAMPLE_BUILD;
    public static final String LIBSWRESAMPLE_IDENT;

    @Const
    @NoException
    public static native AVClass swr_get_class();

    @NoException
    public static native SwrContext swr_alloc();

    @NoException
    public static native int swr_init(SwrContext swrContext);

    @NoException
    public static native int swr_is_initialized(SwrContext swrContext);

    @NoException
    public static native int swr_alloc_set_opts2(@Cast({"SwrContext**"}) PointerPointer pointerPointer, @Const AVChannelLayout aVChannelLayout, @Cast({"AVSampleFormat"}) int i, int i2, @Const AVChannelLayout aVChannelLayout2, @Cast({"AVSampleFormat"}) int i3, int i4, int i5, Pointer pointer);

    @NoException
    public static native int swr_alloc_set_opts2(@ByPtrPtr SwrContext swrContext, @Const AVChannelLayout aVChannelLayout, @Cast({"AVSampleFormat"}) int i, int i2, @Const AVChannelLayout aVChannelLayout2, @Cast({"AVSampleFormat"}) int i3, int i4, int i5, Pointer pointer);

    @NoException
    public static native void swr_free(@Cast({"SwrContext**"}) PointerPointer pointerPointer);

    @NoException
    public static native void swr_free(@ByPtrPtr SwrContext swrContext);

    @NoException
    public static native void swr_close(SwrContext swrContext);

    @NoException
    public static native int swr_convert(SwrContext swrContext, @Cast({"uint8_t*const*"}) PointerPointer pointerPointer, int i, @Cast({"const uint8_t*const*"}) PointerPointer pointerPointer2, int i2);

    @NoException
    public static native int swr_convert(SwrContext swrContext, @Cast({"uint8_t*const*"}) @ByPtrPtr BytePointer bytePointer, int i, @Cast({"const uint8_t*const*"}) @ByPtrPtr BytePointer bytePointer2, int i2);

    @NoException
    public static native int swr_convert(SwrContext swrContext, @Cast({"uint8_t*const*"}) @ByPtrPtr ByteBuffer byteBuffer, int i, @Cast({"const uint8_t*const*"}) @ByPtrPtr ByteBuffer byteBuffer2, int i2);

    @NoException
    public static native int swr_convert(SwrContext swrContext, @Cast({"uint8_t*const*"}) @ByPtrPtr byte[] bArr, int i, @Cast({"const uint8_t*const*"}) @ByPtrPtr byte[] bArr2, int i2);

    @Cast({"int64_t"})
    @NoException
    public static native long swr_next_pts(SwrContext swrContext, @Cast({"int64_t"}) long j);

    @NoException
    public static native int swr_set_compensation(SwrContext swrContext, int i, int i2);

    @NoException
    public static native int swr_set_channel_mapping(SwrContext swrContext, @Const IntPointer intPointer);

    @NoException
    public static native int swr_set_channel_mapping(SwrContext swrContext, @Const IntBuffer intBuffer);

    @NoException
    public static native int swr_set_channel_mapping(SwrContext swrContext, @Const int[] iArr);

    @NoException
    public static native int swr_build_matrix2(@Const AVChannelLayout aVChannelLayout, @Const AVChannelLayout aVChannelLayout2, double d, double d2, double d3, double d4, double d5, DoublePointer doublePointer, @Cast({"ptrdiff_t"}) long j, @Cast({"AVMatrixEncoding"}) int i, Pointer pointer);

    @NoException
    public static native int swr_build_matrix2(@Const AVChannelLayout aVChannelLayout, @Const AVChannelLayout aVChannelLayout2, double d, double d2, double d3, double d4, double d5, DoubleBuffer doubleBuffer, @Cast({"ptrdiff_t"}) long j, @Cast({"AVMatrixEncoding"}) int i, Pointer pointer);

    @NoException
    public static native int swr_build_matrix2(@Const AVChannelLayout aVChannelLayout, @Const AVChannelLayout aVChannelLayout2, double d, double d2, double d3, double d4, double d5, double[] dArr, @Cast({"ptrdiff_t"}) long j, @Cast({"AVMatrixEncoding"}) int i, Pointer pointer);

    @NoException
    public static native int swr_set_matrix(SwrContext swrContext, @Const DoublePointer doublePointer, int i);

    @NoException
    public static native int swr_set_matrix(SwrContext swrContext, @Const DoubleBuffer doubleBuffer, int i);

    @NoException
    public static native int swr_set_matrix(SwrContext swrContext, @Const double[] dArr, int i);

    @NoException
    public static native int swr_drop_output(SwrContext swrContext, int i);

    @NoException
    public static native int swr_inject_silence(SwrContext swrContext, int i);

    @Cast({"int64_t"})
    @NoException
    public static native long swr_get_delay(SwrContext swrContext, @Cast({"int64_t"}) long j);

    @NoException
    public static native int swr_get_out_samples(SwrContext swrContext, int i);

    @Cast({"unsigned"})
    @NoException
    public static native int swresample_version();

    @Cast({"const char*"})
    @NoException
    public static native BytePointer swresample_configuration();

    @Cast({"const char*"})
    @NoException
    public static native BytePointer swresample_license();

    @NoException
    public static native int swr_convert_frame(SwrContext swrContext, AVFrame aVFrame, @Const AVFrame aVFrame2);

    @NoException
    public static native int swr_config_frame(SwrContext swrContext, @Const AVFrame aVFrame, @Const AVFrame aVFrame2);

    @MemberGetter
    public static native int LIBSWRESAMPLE_VERSION_INT();

    @MemberGetter
    public static native String LIBSWRESAMPLE_IDENT();

    static {
        Loader.load();
        LIBSWRESAMPLE_VERSION_INT = LIBSWRESAMPLE_VERSION_INT();
        LIBSWRESAMPLE_BUILD = LIBSWRESAMPLE_VERSION_INT;
        LIBSWRESAMPLE_IDENT = LIBSWRESAMPLE_IDENT();
    }
}
