package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.avcodec.AVCodec;
import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVFormatContext.class */
@Properties(inherit = {avformat.class})
public class AVFormatContext extends Pointer {
    public static final int AVFMT_FLAG_GENPTS = 1;
    public static final int AVFMT_FLAG_IGNIDX = 2;
    public static final int AVFMT_FLAG_NONBLOCK = 4;
    public static final int AVFMT_FLAG_IGNDTS = 8;
    public static final int AVFMT_FLAG_NOFILLIN = 16;
    public static final int AVFMT_FLAG_NOPARSE = 32;
    public static final int AVFMT_FLAG_NOBUFFER = 64;
    public static final int AVFMT_FLAG_CUSTOM_IO = 128;
    public static final int AVFMT_FLAG_DISCARD_CORRUPT = 256;
    public static final int AVFMT_FLAG_FLUSH_PACKETS = 512;
    public static final int AVFMT_FLAG_BITEXACT = 1024;
    public static final int AVFMT_FLAG_SORT_DTS = 65536;
    public static final int AVFMT_FLAG_FAST_SEEK = 524288;
    public static final int AVFMT_FLAG_SHORTEST = 1048576;
    public static final int AVFMT_FLAG_AUTO_BSF = 2097152;
    public static final int FF_FDEBUG_TS = 1;
    public static final int AVFMT_EVENT_FLAG_METADATA_UPDATED = 1;
    public static final int AVFMT_AVOID_NEG_TS_AUTO = -1;
    public static final int AVFMT_AVOID_NEG_TS_DISABLED = 0;
    public static final int AVFMT_AVOID_NEG_TS_MAKE_NON_NEGATIVE = 1;
    public static final int AVFMT_AVOID_NEG_TS_MAKE_ZERO = 2;

    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVFormatContext av_class(AVClass aVClass);

    @Const
    public native AVInputFormat iformat();

    public native AVFormatContext iformat(AVInputFormat aVInputFormat);

    @Const
    public native AVOutputFormat oformat();

    public native AVFormatContext oformat(AVOutputFormat aVOutputFormat);

    public native Pointer priv_data();

    public native AVFormatContext priv_data(Pointer pointer);

    public native AVIOContext pb();

    public native AVFormatContext pb(AVIOContext aVIOContext);

    public native int ctx_flags();

    public native AVFormatContext ctx_flags(int i);

    @Cast({"unsigned int"})
    public native int nb_streams();

    public native AVFormatContext nb_streams(int i);

    public native AVStream streams(int i);

    public native AVFormatContext streams(int i, AVStream aVStream);

    @Cast({"AVStream**"})
    public native PointerPointer streams();

    public native AVFormatContext streams(PointerPointer pointerPointer);

    @Cast({"unsigned int"})
    public native int nb_stream_groups();

    public native AVFormatContext nb_stream_groups(int i);

    public native AVStreamGroup stream_groups(int i);

    public native AVFormatContext stream_groups(int i, AVStreamGroup aVStreamGroup);

    @Cast({"AVStreamGroup**"})
    public native PointerPointer stream_groups();

    public native AVFormatContext stream_groups(PointerPointer pointerPointer);

    @Cast({"unsigned int"})
    public native int nb_chapters();

    public native AVFormatContext nb_chapters(int i);

    public native AVChapter chapters(int i);

    public native AVFormatContext chapters(int i, AVChapter aVChapter);

    @Cast({"AVChapter**"})
    public native PointerPointer chapters();

    public native AVFormatContext chapters(PointerPointer pointerPointer);

    @Cast({"char*"})
    public native BytePointer url();

    public native AVFormatContext url(BytePointer bytePointer);

    @Cast({"int64_t"})
    public native long start_time();

    public native AVFormatContext start_time(long j);

    @Cast({"int64_t"})
    public native long duration();

    public native AVFormatContext duration(long j);

    @Cast({"int64_t"})
    public native long bit_rate();

    public native AVFormatContext bit_rate(long j);

    @Cast({"unsigned int"})
    public native int packet_size();

    public native AVFormatContext packet_size(int i);

    public native int max_delay();

    public native AVFormatContext max_delay(int i);

    public native int flags();

    public native AVFormatContext flags(int i);

    @Cast({"int64_t"})
    public native long probesize();

    public native AVFormatContext probesize(long j);

    @Cast({"int64_t"})
    public native long max_analyze_duration();

    public native AVFormatContext max_analyze_duration(long j);

    @Cast({"const uint8_t*"})
    public native BytePointer key();

    public native AVFormatContext key(BytePointer bytePointer);

    public native int keylen();

    public native AVFormatContext keylen(int i);

    @Cast({"unsigned int"})
    public native int nb_programs();

    public native AVFormatContext nb_programs(int i);

    public native AVProgram programs(int i);

    public native AVFormatContext programs(int i, AVProgram aVProgram);

    @Cast({"AVProgram**"})
    public native PointerPointer programs();

    public native AVFormatContext programs(PointerPointer pointerPointer);

    @Cast({"AVCodecID"})
    public native int video_codec_id();

    public native AVFormatContext video_codec_id(int i);

    @Cast({"AVCodecID"})
    public native int audio_codec_id();

    public native AVFormatContext audio_codec_id(int i);

    @Cast({"AVCodecID"})
    public native int subtitle_codec_id();

    public native AVFormatContext subtitle_codec_id(int i);

    @Cast({"AVCodecID"})
    public native int data_codec_id();

    public native AVFormatContext data_codec_id(int i);

    public native AVDictionary metadata();

    public native AVFormatContext metadata(AVDictionary aVDictionary);

    @Cast({"int64_t"})
    public native long start_time_realtime();

    public native AVFormatContext start_time_realtime(long j);

    public native int fps_probe_size();

    public native AVFormatContext fps_probe_size(int i);

    public native int error_recognition();

    public native AVFormatContext error_recognition(int i);

    @ByRef
    public native AVIOInterruptCB interrupt_callback();

    public native AVFormatContext interrupt_callback(AVIOInterruptCB aVIOInterruptCB);

    public native int debug();

    public native AVFormatContext debug(int i);

    public native int max_streams();

    public native AVFormatContext max_streams(int i);

    @Cast({"unsigned int"})
    public native int max_index_size();

    public native AVFormatContext max_index_size(int i);

    @Cast({"unsigned int"})
    public native int max_picture_buffer();

    public native AVFormatContext max_picture_buffer(int i);

    @Cast({"int64_t"})
    public native long max_interleave_delta();

    public native AVFormatContext max_interleave_delta(long j);

    public native int max_ts_probe();

    public native AVFormatContext max_ts_probe(int i);

    public native int max_chunk_duration();

    public native AVFormatContext max_chunk_duration(int i);

    public native int max_chunk_size();

    public native AVFormatContext max_chunk_size(int i);

    public native int max_probe_packets();

    public native AVFormatContext max_probe_packets(int i);

    public native int strict_std_compliance();

    public native AVFormatContext strict_std_compliance(int i);

    public native int event_flags();

    public native AVFormatContext event_flags(int i);

    public native int avoid_negative_ts();

    public native AVFormatContext avoid_negative_ts(int i);

    public native int audio_preload();

    public native AVFormatContext audio_preload(int i);

    public native int use_wallclock_as_timestamps();

    public native AVFormatContext use_wallclock_as_timestamps(int i);

    public native int skip_estimate_duration_from_pts();

    public native AVFormatContext skip_estimate_duration_from_pts(int i);

    public native int avio_flags();

    public native AVFormatContext avio_flags(int i);

    @Cast({"AVDurationEstimationMethod"})
    public native int duration_estimation_method();

    public native AVFormatContext duration_estimation_method(int i);

    @Cast({"int64_t"})
    public native long skip_initial_bytes();

    public native AVFormatContext skip_initial_bytes(long j);

    @Cast({"unsigned int"})
    public native int correct_ts_overflow();

    public native AVFormatContext correct_ts_overflow(int i);

    public native int seek2any();

    public native AVFormatContext seek2any(int i);

    public native int flush_packets();

    public native AVFormatContext flush_packets(int i);

    public native int probe_score();

    public native AVFormatContext probe_score(int i);

    public native int format_probesize();

    public native AVFormatContext format_probesize(int i);

    @Cast({"char*"})
    public native BytePointer codec_whitelist();

    public native AVFormatContext codec_whitelist(BytePointer bytePointer);

    @Cast({"char*"})
    public native BytePointer format_whitelist();

    public native AVFormatContext format_whitelist(BytePointer bytePointer);

    @Cast({"char*"})
    public native BytePointer protocol_whitelist();

    public native AVFormatContext protocol_whitelist(BytePointer bytePointer);

    @Cast({"char*"})
    public native BytePointer protocol_blacklist();

    public native AVFormatContext protocol_blacklist(BytePointer bytePointer);

    public native int io_repositioned();

    public native AVFormatContext io_repositioned(int i);

    @Const
    public native AVCodec video_codec();

    public native AVFormatContext video_codec(AVCodec aVCodec);

    @Const
    public native AVCodec audio_codec();

    public native AVFormatContext audio_codec(AVCodec aVCodec);

    @Const
    public native AVCodec subtitle_codec();

    public native AVFormatContext subtitle_codec(AVCodec aVCodec);

    @Const
    public native AVCodec data_codec();

    public native AVFormatContext data_codec(AVCodec aVCodec);

    public native int metadata_header_padding();

    public native AVFormatContext metadata_header_padding(int i);

    public native Pointer opaque();

    public native AVFormatContext opaque(Pointer pointer);

    public native av_format_control_message control_message_cb();

    public native AVFormatContext control_message_cb(av_format_control_message av_format_control_messageVar);

    @Cast({"int64_t"})
    public native long output_ts_offset();

    public native AVFormatContext output_ts_offset(long j);

    @Cast({"uint8_t*"})
    public native BytePointer dump_separator();

    public native AVFormatContext dump_separator(BytePointer bytePointer);

    public native Io_open_AVFormatContext_PointerPointer_BytePointer_int_PointerPointer io_open();

    public native AVFormatContext io_open(Io_open_AVFormatContext_PointerPointer_BytePointer_int_PointerPointer io_open_AVFormatContext_PointerPointer_BytePointer_int_PointerPointer);

    public native Io_close2_AVFormatContext_AVIOContext io_close2();

    public native AVFormatContext io_close2(Io_close2_AVFormatContext_AVIOContext io_close2_AVFormatContext_AVIOContext);

    @Cast({"int64_t"})
    public native long duration_probesize();

    public native AVFormatContext duration_probesize(long j);

    static {
        Loader.load();
    }

    public AVFormatContext() {
        super((Pointer) null);
        allocate();
    }

    public AVFormatContext(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVFormatContext(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFormatContext position(long position) {
        return (AVFormatContext) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVFormatContext getPointer(long i) {
        return (AVFormatContext) new AVFormatContext(this).offsetAddress(i);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVFormatContext$Io_open_AVFormatContext_PointerPointer_BytePointer_int_PointerPointer.class */
    public static class Io_open_AVFormatContext_PointerPointer_BytePointer_int_PointerPointer extends FunctionPointer {
        private native void allocate();

        public native int call(AVFormatContext aVFormatContext, @Cast({"AVIOContext**"}) PointerPointer pointerPointer, @Cast({"const char*"}) BytePointer bytePointer, int i, @Cast({"AVDictionary**"}) PointerPointer pointerPointer2);

        static {
            Loader.load();
        }

        public Io_open_AVFormatContext_PointerPointer_BytePointer_int_PointerPointer(Pointer p) {
            super(p);
        }

        protected Io_open_AVFormatContext_PointerPointer_BytePointer_int_PointerPointer() {
            allocate();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVFormatContext$Io_close2_AVFormatContext_AVIOContext.class */
    public static class Io_close2_AVFormatContext_AVIOContext extends FunctionPointer {
        private native void allocate();

        public native int call(AVFormatContext aVFormatContext, AVIOContext aVIOContext);

        static {
            Loader.load();
        }

        public Io_close2_AVFormatContext_AVIOContext(Pointer p) {
            super(p);
        }

        protected Io_close2_AVFormatContext_AVIOContext() {
            allocate();
        }
    }
}
