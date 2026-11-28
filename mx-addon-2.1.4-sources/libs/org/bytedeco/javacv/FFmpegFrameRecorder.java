package org.bytedeco.javacv;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import org.bytedeco.ffmpeg.avcodec.AVCodec;
import org.bytedeco.ffmpeg.avcodec.AVCodecContext;
import org.bytedeco.ffmpeg.avcodec.AVPacket;
import org.bytedeco.ffmpeg.avformat.AVFormatContext;
import org.bytedeco.ffmpeg.avformat.AVIOContext;
import org.bytedeco.ffmpeg.avformat.AVIOInterruptCB;
import org.bytedeco.ffmpeg.avformat.AVOutputFormat;
import org.bytedeco.ffmpeg.avformat.AVStream;
import org.bytedeco.ffmpeg.avformat.Read_packet_Pointer_BytePointer_int;
import org.bytedeco.ffmpeg.avformat.Seek_Pointer_long_int;
import org.bytedeco.ffmpeg.avformat.Write_packet_Pointer_BytePointer_int;
import org.bytedeco.ffmpeg.avutil.AVChannelLayout;
import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.avutil.AVFrame;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.ffmpeg.global.avdevice;
import org.bytedeco.ffmpeg.global.avformat;
import org.bytedeco.ffmpeg.global.avutil;
import org.bytedeco.ffmpeg.global.swresample;
import org.bytedeco.ffmpeg.global.swscale;
import org.bytedeco.ffmpeg.swresample.SwrContext;
import org.bytedeco.ffmpeg.swscale.SwsContext;
import org.bytedeco.ffmpeg.swscale.SwsFilter;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.PointerScope;
import org.bytedeco.javacpp.ShortPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameRecorder.class */
public class FFmpegFrameRecorder extends FrameRecorder {
    private static Exception loadingException;
    static Map<Pointer, OutputStream> outputStreams;
    static WriteCallback writeCallback;
    static SeekCallback seekCallback;
    private OutputStream outputStream;
    private boolean closeOutputStream;
    private AVIOContext avio;
    private String filename;
    private AVFrame picture;
    private AVFrame tmp_picture;
    private BytePointer picture_buf;
    private BytePointer video_outbuf;
    private int video_outbuf_size;
    private AVFrame frame;
    private Pointer[] samples_in;
    private BytePointer[] samples_out;
    private BytePointer audio_outbuf;
    private int audio_outbuf_size;
    private int audio_input_frame_size;
    private AVOutputFormat oformat;
    private AVFormatContext oc;
    private AVCodec video_codec;
    private AVCodec audio_codec;
    private AVCodecContext video_c;
    private AVCodecContext audio_c;
    private AVStream video_st;
    private AVStream audio_st;
    private SwsContext img_convert_ctx;
    private SwrContext samples_convert_ctx;
    private int samples_channels;
    private int samples_format;
    private int samples_rate;
    private PointerPointer plane_ptr;
    private PointerPointer plane_ptr2;
    private AVPacket video_pkt;
    private AVPacket audio_pkt;
    private int[] got_video_packet;
    private int[] got_audio_packet;
    private boolean wrote_samples;
    private AVFormatContext ifmt_ctx;
    private IntPointer display_matrix;
    private AVChannelLayout default_layout;
    private volatile boolean started;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !FFmpegFrameRecorder.class.desiredAssertionStatus();
        loadingException = null;
        try {
            tryLoad();
        } catch (Exception e) {
        }
        outputStreams = Collections.synchronizedMap(new HashMap());
        writeCallback = (WriteCallback) new WriteCallback().retainReference();
        seekCallback = (SeekCallback) new SeekCallback().retainReference();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameRecorder$Exception.class */
    public static class Exception extends FrameRecorder.Exception {
        public Exception(String message) {
            super(message + " (For more details, make sure FFmpegLogCallback.set() has been called.)");
        }

        public Exception(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static FFmpegFrameRecorder createDefault(File f, int w, int h) throws Exception {
        return new FFmpegFrameRecorder(f, w, h);
    }

    public static FFmpegFrameRecorder createDefault(String f, int w, int h) throws Exception {
        return new FFmpegFrameRecorder(f, w, h);
    }

    public static void tryLoad() throws Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            Loader.load(avutil.class);
            Loader.load(swresample.class);
            Loader.load(avcodec.class);
            Loader.load(avformat.class);
            Loader.load(swscale.class);
            avcodec.av_jni_set_java_vm(Loader.getJavaVM(), null);
            avformat.avformat_network_init();
            Loader.load(avdevice.class);
            avdevice.avdevice_register_all();
        } catch (Throwable t) {
            if (t instanceof Exception) {
                Exception exception = (Exception) t;
                loadingException = exception;
                throw exception;
            }
            Exception exception2 = new Exception("Failed to load " + FFmpegFrameRecorder.class, t);
            loadingException = exception2;
            throw exception2;
        }
    }

    public FFmpegFrameRecorder(URL url, int audioChannels) {
        this(url.toString(), 0, 0, audioChannels);
    }

    public FFmpegFrameRecorder(File file, int audioChannels) {
        this(file, 0, 0, audioChannels);
    }

    public FFmpegFrameRecorder(String filename, int audioChannels) {
        this(filename, 0, 0, audioChannels);
    }

    public FFmpegFrameRecorder(URL url, int imageWidth, int imageHeight) {
        this(url.toString(), imageWidth, imageHeight, 0);
    }

    public FFmpegFrameRecorder(File file, int imageWidth, int imageHeight) {
        this(file, imageWidth, imageHeight, 0);
    }

    public FFmpegFrameRecorder(String filename, int imageWidth, int imageHeight) {
        this(filename, imageWidth, imageHeight, 0);
    }

    public FFmpegFrameRecorder(URL url, int imageWidth, int imageHeight, int audioChannels) {
        this(url.toString(), imageWidth, imageHeight, audioChannels);
    }

    public FFmpegFrameRecorder(File file, int imageWidth, int imageHeight, int audioChannels) {
        this(file.getAbsolutePath(), imageWidth, imageHeight, audioChannels);
    }

    public FFmpegFrameRecorder(String filename, int imageWidth, int imageHeight, int audioChannels) {
        this.wrote_samples = false;
        this.started = false;
        this.filename = filename;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        this.audioChannels = audioChannels;
        this.pixelFormat = -1;
        this.videoCodec = 0;
        this.videoBitrate = 400000;
        this.frameRate = 30.0d;
        this.sampleFormat = -1;
        this.audioCodec = 0;
        this.audioBitrate = 64000;
        this.sampleRate = 44100;
        this.interleaved = true;
    }

    public FFmpegFrameRecorder(OutputStream outputStream, int audioChannels) {
        this(outputStream.toString(), audioChannels);
        this.outputStream = outputStream;
        this.closeOutputStream = true;
    }

    public FFmpegFrameRecorder(OutputStream outputStream, int imageWidth, int imageHeight) {
        this(outputStream.toString(), imageWidth, imageHeight);
        this.outputStream = outputStream;
        this.closeOutputStream = true;
    }

    public FFmpegFrameRecorder(OutputStream outputStream, int imageWidth, int imageHeight, int audioChannels) {
        this(outputStream.toString(), imageWidth, imageHeight, audioChannels);
        this.outputStream = outputStream;
        this.closeOutputStream = true;
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void release() throws Exception {
        synchronized (avcodec.class) {
            releaseUnsafe();
        }
    }

    public synchronized void releaseUnsafe() throws Exception {
        this.started = false;
        if (this.display_matrix != null) {
            this.display_matrix.releaseReference();
        }
        if (this.plane_ptr != null && this.plane_ptr2 != null) {
            this.plane_ptr.releaseReference();
            this.plane_ptr2.releaseReference();
            this.plane_ptr2 = null;
            this.plane_ptr = null;
        }
        if (this.video_pkt != null && this.audio_pkt != null) {
            this.video_pkt.releaseReference();
            this.audio_pkt.releaseReference();
            this.audio_pkt = null;
            this.video_pkt = null;
        }
        if (this.default_layout != null) {
            this.default_layout.releaseReference();
            this.default_layout = null;
        }
        if (this.video_c != null) {
            avcodec.avcodec_free_context(this.video_c);
            this.video_c = null;
        }
        if (this.audio_c != null) {
            avcodec.avcodec_free_context(this.audio_c);
            this.audio_c = null;
        }
        if (this.picture_buf != null) {
            avutil.av_free(this.picture_buf);
            this.picture_buf = null;
        }
        if (this.picture != null) {
            avutil.av_frame_free(this.picture);
            this.picture = null;
        }
        if (this.tmp_picture != null) {
            avutil.av_frame_free(this.tmp_picture);
            this.tmp_picture = null;
        }
        if (this.video_outbuf != null) {
            avutil.av_free(this.video_outbuf);
            this.video_outbuf = null;
        }
        if (this.frame != null) {
            avutil.av_frame_free(this.frame);
            this.frame = null;
        }
        if (this.samples_in != null) {
            for (int i = 0; i < this.samples_in.length; i++) {
                if (this.samples_in[i] != null) {
                    this.samples_in[i].releaseReference();
                }
            }
            this.samples_in = null;
        }
        if (this.samples_out != null) {
            for (int i2 = 0; i2 < this.samples_out.length; i2++) {
                avutil.av_free(this.samples_out[i2].position(0L));
            }
            this.samples_out = null;
        }
        if (this.audio_outbuf != null) {
            avutil.av_free(this.audio_outbuf);
            this.audio_outbuf = null;
        }
        if (this.video_st != null && this.video_st.metadata() != null) {
            avutil.av_dict_free(this.video_st.metadata());
            this.video_st.metadata(null);
        }
        if (this.audio_st != null && this.audio_st.metadata() != null) {
            avutil.av_dict_free(this.audio_st.metadata());
            this.audio_st.metadata(null);
        }
        this.video_st = null;
        this.audio_st = null;
        this.filename = null;
        AVFormatContext outputStreamKey = this.oc;
        if (this.oc != null && !this.oc.isNull()) {
            if (this.outputStream == null && (this.oformat.flags() & 1) == 0) {
                avformat.avio_close(this.oc.pb());
            }
            avformat.avformat_free_context(this.oc);
            this.oc = null;
        }
        if (this.img_convert_ctx != null) {
            swscale.sws_freeContext(this.img_convert_ctx);
            this.img_convert_ctx = null;
        }
        if (this.samples_convert_ctx != null) {
            swresample.swr_free(this.samples_convert_ctx);
            this.samples_convert_ctx.releaseReference();
            this.samples_convert_ctx = null;
        }
        try {
            if (this.outputStream != null) {
                try {
                    if (this.closeOutputStream) {
                        this.outputStream.close();
                    }
                    this.outputStream = null;
                    outputStreams.remove(outputStreamKey);
                    if (this.avio != null) {
                        if (this.avio.buffer() != null) {
                            avutil.av_free(this.avio.buffer());
                            this.avio.buffer(null);
                        }
                        avutil.av_free(this.avio);
                        this.avio = null;
                    }
                } catch (IOException ex) {
                    throw new Exception("Error on OutputStream.close(): ", ex);
                }
            }
        } catch (Throwable th) {
            this.outputStream = null;
            outputStreams.remove(outputStreamKey);
            if (this.avio != null) {
                if (this.avio.buffer() != null) {
                    avutil.av_free(this.avio.buffer());
                    this.avio.buffer(null);
                }
                avutil.av_free(this.avio);
                this.avio = null;
            }
            throw th;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameRecorder$WriteCallback.class */
    static class WriteCallback extends Write_packet_Pointer_BytePointer_int {
        WriteCallback() {
        }

        @Override // org.bytedeco.ffmpeg.avformat.Write_packet_Pointer_BytePointer_int
        public int call(Pointer opaque, BytePointer buf, int buf_size) {
            try {
                byte[] b = new byte[buf_size];
                OutputStream os = FFmpegFrameRecorder.outputStreams.get(opaque);
                buf.get(b, 0, buf_size);
                os.write(b, 0, buf_size);
                return buf_size;
            } catch (Throwable t) {
                System.err.println("Error on OutputStream.write(): " + t);
                return -1;
            }
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameRecorder$SeekCallback.class */
    static class SeekCallback extends Seek_Pointer_long_int {
        SeekCallback() {
        }

        @Override // org.bytedeco.ffmpeg.avformat.Seek_Pointer_long_int
        public long call(Pointer opaque, long offset, int whence) {
            try {
                ((Seekable) ((OutputStream) FFmpegFrameRecorder.outputStreams.get(opaque))).seek(offset, whence);
                return 0L;
            } catch (Throwable t) {
                System.err.println("Error on OutputStream.seek(): " + t);
                return -1L;
            }
        }
    }

    public boolean isCloseOutputStream() {
        return this.closeOutputStream;
    }

    public void setCloseOutputStream(boolean closeOutputStream) {
        this.closeOutputStream = closeOutputStream;
    }

    public void setDisplayRotation(double angle) {
        if (this.display_matrix == null) {
            this.display_matrix = (IntPointer) new IntPointer(9L).retainReference();
        }
        avutil.av_display_rotation_set(this.display_matrix, -angle);
        setVideoSideData("Display Matrix", this.display_matrix.asByteBuffer());
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public int getFrameNumber() {
        return this.picture == null ? super.getFrameNumber() : (int) this.picture.pts();
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void setFrameNumber(int frameNumber) {
        if (this.picture == null) {
            super.setFrameNumber(frameNumber);
        } else {
            this.picture.pts(frameNumber);
        }
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public long getTimestamp() {
        return Math.round((((long) getFrameNumber()) * 1000000) / getFrameRate());
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void setTimestamp(long timestamp) {
        setFrameNumber((int) Math.round((timestamp * getFrameRate()) / 1000000.0d));
    }

    public void start(AVFormatContext inputFormatContext) throws Exception {
        this.ifmt_ctx = inputFormatContext;
        start();
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void start() throws Exception {
        synchronized (avcodec.class) {
            startUnsafe();
        }
    }

    public synchronized void startUnsafe() throws Exception {
        BytePointer b;
        BytePointer b2;
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (this.oc != null && !this.oc.isNull()) {
                throw new Exception("start() has already been called: Call stop() before calling start() again.");
            }
            this.picture = null;
            this.tmp_picture = null;
            this.picture_buf = null;
            this.frame = null;
            this.video_outbuf = null;
            this.audio_outbuf = null;
            this.oc = new AVFormatContext((Pointer) null);
            this.video_c = null;
            this.audio_c = null;
            this.video_st = null;
            this.audio_st = null;
            this.plane_ptr = (PointerPointer) new PointerPointer(8L).retainReference();
            this.plane_ptr2 = (PointerPointer) new PointerPointer(8L).retainReference();
            this.video_pkt = (AVPacket) new AVPacket().retainReference();
            this.audio_pkt = (AVPacket) new AVPacket().retainReference();
            this.wrote_samples = false;
            this.got_video_packet = new int[1];
            this.got_audio_packet = new int[1];
            this.default_layout = (AVChannelLayout) new AVChannelLayout().retainReference();
            String format_name = (this.format == null || this.format.length() == 0) ? null : this.format;
            AVOutputFormat aVOutputFormatAv_guess_format = avformat.av_guess_format(format_name, this.filename, (String) null);
            this.oformat = aVOutputFormatAv_guess_format;
            if (aVOutputFormatAv_guess_format == null) {
                int proto = this.filename.indexOf("://");
                if (proto > 0) {
                    format_name = this.filename.substring(0, proto);
                }
                AVOutputFormat aVOutputFormatAv_guess_format2 = avformat.av_guess_format(format_name, this.filename, (String) null);
                this.oformat = aVOutputFormatAv_guess_format2;
                if (aVOutputFormatAv_guess_format2 == null) {
                    throw new Exception("av_guess_format() error: Could not guess output format for \"" + this.filename + "\" and " + this.format + " format.");
                }
            }
            if (avformat.avformat_alloc_output_context2(this.oc, (AVOutputFormat) null, this.oformat.name().getString(), this.filename) < 0) {
                throw new Exception("avformat_alloc_context2() error:\tCould not allocate format context");
            }
            if (this.outputStream != null) {
                this.avio = avformat.avio_alloc_context(new BytePointer(avutil.av_malloc(avutil.AV_CH_TOP_FRONT_LEFT)), 4096, 1, this.oc, (Read_packet_Pointer_BytePointer_int) null, writeCallback, this.outputStream instanceof Seekable ? seekCallback : null);
                this.oc.pb(this.avio);
                this.filename = this.outputStream.toString();
                outputStreams.put(this.oc, this.outputStream);
            }
            this.oc.oformat(this.oformat);
            this.oc.url(new BytePointer(avutil.av_malloc(this.filename.getBytes().length + 1)).putString(this.filename));
            this.oc.max_delay(this.maxDelay);
            AVStream inpVideoStream = null;
            AVStream inpAudioStream = null;
            if (this.ifmt_ctx != null) {
                for (int idx = 0; idx < this.ifmt_ctx.nb_streams(); idx++) {
                    AVStream inputStream = this.ifmt_ctx.streams(idx);
                    if (inputStream.codecpar().codec_type() == 0) {
                        inpVideoStream = inputStream;
                        this.videoCodec = inpVideoStream.codecpar().codec_id();
                        if (inpVideoStream.r_frame_rate().num() != avutil.AV_NOPTS_VALUE && inpVideoStream.r_frame_rate().den() != 0) {
                            this.frameRate = (((double) inpVideoStream.r_frame_rate().num()) * 1.0d) / ((double) inpVideoStream.r_frame_rate().den());
                        }
                    } else if (inputStream.codecpar().codec_type() == 1) {
                        inpAudioStream = inputStream;
                        this.audioCodec = inpAudioStream.codecpar().codec_id();
                    }
                }
            }
            if (this.imageWidth > 0 && this.imageHeight > 0) {
                if (this.videoCodec == 0) {
                    this.videoCodec = this.oformat.video_codec();
                }
                AVCodec aVCodecAvcodec_find_encoder_by_name = avcodec.avcodec_find_encoder_by_name(this.videoCodecName);
                this.video_codec = aVCodecAvcodec_find_encoder_by_name;
                if (aVCodecAvcodec_find_encoder_by_name == null) {
                    AVCodec aVCodecAvcodec_find_encoder = avcodec.avcodec_find_encoder(this.videoCodec);
                    this.video_codec = aVCodecAvcodec_find_encoder;
                    if (aVCodecAvcodec_find_encoder == null) {
                        releaseUnsafe();
                        throw new Exception("avcodec_find_encoder() error: Video codec not found.");
                    }
                }
                AVRational frame_rate = avutil.av_d2q(this.frameRate, 1001000);
                AVRational supported_framerates = this.video_codec.supported_framerates();
                if (supported_framerates != null) {
                    int idx2 = avutil.av_find_nearest_q_idx(frame_rate, supported_framerates);
                    frame_rate = supported_framerates.position(idx2);
                }
                AVStream aVStreamAvformat_new_stream = avformat.avformat_new_stream(this.oc, null);
                this.video_st = aVStreamAvformat_new_stream;
                if (aVStreamAvformat_new_stream == null) {
                    releaseUnsafe();
                    throw new Exception("avformat_new_stream() error: Could not allocate video stream.");
                }
                AVCodecContext aVCodecContextAvcodec_alloc_context3 = avcodec.avcodec_alloc_context3(this.video_codec);
                this.video_c = aVCodecContextAvcodec_alloc_context3;
                if (aVCodecContextAvcodec_alloc_context3 == null) {
                    releaseUnsafe();
                    throw new Exception("avcodec_alloc_context3() error: Could not allocate video encoding context.");
                }
                if (inpVideoStream != null) {
                    int ret = avcodec.avcodec_parameters_copy(this.video_st.codecpar(), inpVideoStream.codecpar());
                    if (ret < 0) {
                        releaseUnsafe();
                        throw new Exception("avcodec_parameters_copy() error " + ret + ": Failed to copy video stream codec parameters from input to output");
                    }
                    this.videoBitrate = (int) inpVideoStream.codecpar().bit_rate();
                    this.pixelFormat = inpVideoStream.codecpar().format();
                    this.aspectRatio = (((double) inpVideoStream.codecpar().sample_aspect_ratio().num()) * 1.0d) / ((double) inpVideoStream.codecpar().sample_aspect_ratio().den());
                    this.video_c.codec_tag(0);
                }
                this.video_c.codec_id(this.video_codec.id());
                this.video_c.codec_type(0);
                this.video_c.bit_rate(this.videoBitrate);
                if (this.imageWidth % 2 == 1) {
                    int roundedWidth = this.imageWidth + 1;
                    this.imageHeight = ((roundedWidth * this.imageHeight) + (this.imageWidth / 2)) / this.imageWidth;
                    this.imageWidth = roundedWidth;
                }
                this.video_c.width(this.imageWidth);
                this.video_c.height(this.imageHeight);
                if (this.aspectRatio > 0.0d) {
                    AVRational r = avutil.av_d2q(this.aspectRatio, avcodec.AV_CODEC_ID_SGA_VIDEO);
                    this.video_c.sample_aspect_ratio(r);
                    this.video_st.sample_aspect_ratio(r);
                }
                AVRational time_base = avutil.av_inv_q(frame_rate);
                this.video_c.time_base(time_base);
                this.video_st.time_base(time_base);
                this.video_st.avg_frame_rate(frame_rate);
                if (this.gopSize >= 0) {
                    this.video_c.gop_size(this.gopSize);
                }
                if (this.videoQuality >= 0.0d) {
                    this.video_c.flags(this.video_c.flags() | 2);
                    this.video_c.global_quality((int) Math.round(118.0d * this.videoQuality));
                }
                if (this.pixelFormat != -1) {
                    this.video_c.pix_fmt(this.pixelFormat);
                } else if (this.video_c.codec_id() == 13 || this.video_c.codec_id() == 61 || this.video_c.codec_id() == 25 || this.video_c.codec_id() == 33) {
                    this.video_c.pix_fmt(avutil.AV_PIX_FMT_RGB32);
                } else if (this.video_c.codec_id() == 11) {
                    this.video_c.pix_fmt(3);
                } else if (this.video_c.codec_id() == 7 || this.video_c.codec_id() == 8) {
                    this.video_c.pix_fmt(12);
                } else {
                    this.video_c.pix_fmt(0);
                }
                if (this.video_c.codec_id() == 2) {
                    this.video_c.max_b_frames(2);
                } else if (this.video_c.codec_id() == 1) {
                    this.video_c.mb_decision(2);
                } else if (this.video_c.codec_id() == 4) {
                    if (this.imageWidth <= 128 && this.imageHeight <= 96) {
                        this.video_c.width(128).height(96);
                    } else if (this.imageWidth <= 176 && this.imageHeight <= 144) {
                        this.video_c.width(176).height(144);
                    } else if (this.imageWidth <= 352 && this.imageHeight <= 288) {
                        this.video_c.width(352).height(288);
                    } else if (this.imageWidth <= 704 && this.imageHeight <= 576) {
                        this.video_c.width(704).height(576);
                    } else {
                        this.video_c.width(1408).height(1152);
                    }
                } else if (this.video_c.codec_id() == 27) {
                    this.video_c.profile(578);
                }
                if ((this.oformat.flags() & 64) != 0) {
                    this.video_c.flags(this.video_c.flags() | 4194304);
                }
                if ((this.video_codec.capabilities() & 512) != 0) {
                    this.video_c.strict_std_compliance(-2);
                }
                if (this.maxBFrames >= 0) {
                    this.video_c.max_b_frames(this.maxBFrames);
                    this.video_c.has_b_frames(this.maxBFrames == 0 ? 0 : 1);
                }
                if (this.trellis >= 0) {
                    this.video_c.trellis(this.trellis);
                }
            }
            if (this.audioChannels > 0 && this.audioBitrate > 0 && this.sampleRate > 0) {
                if (this.audioCodec == 0) {
                    this.audioCodec = this.oformat.audio_codec();
                }
                AVCodec aVCodecAvcodec_find_encoder_by_name2 = avcodec.avcodec_find_encoder_by_name(this.audioCodecName);
                this.audio_codec = aVCodecAvcodec_find_encoder_by_name2;
                if (aVCodecAvcodec_find_encoder_by_name2 == null) {
                    AVCodec aVCodecAvcodec_find_encoder2 = avcodec.avcodec_find_encoder(this.audioCodec);
                    this.audio_codec = aVCodecAvcodec_find_encoder2;
                    if (aVCodecAvcodec_find_encoder2 == null) {
                        releaseUnsafe();
                        throw new Exception("avcodec_find_encoder() error: Audio codec not found.");
                    }
                }
                AVRational sample_rate = avutil.av_d2q(this.sampleRate, 1001000);
                AVStream aVStreamAvformat_new_stream2 = avformat.avformat_new_stream(this.oc, null);
                this.audio_st = aVStreamAvformat_new_stream2;
                if (aVStreamAvformat_new_stream2 == null) {
                    releaseUnsafe();
                    throw new Exception("avformat_new_stream() error: Could not allocate audio stream.");
                }
                AVCodecContext aVCodecContextAvcodec_alloc_context4 = avcodec.avcodec_alloc_context3(this.audio_codec);
                this.audio_c = aVCodecContextAvcodec_alloc_context4;
                if (aVCodecContextAvcodec_alloc_context4 == null) {
                    releaseUnsafe();
                    throw new Exception("avcodec_alloc_context3() error: Could not allocate audio encoding context.");
                }
                if (inpAudioStream != null && this.audioChannels > 0) {
                    int ret2 = avcodec.avcodec_parameters_copy(this.audio_st.codecpar(), inpAudioStream.codecpar());
                    if (ret2 < 0) {
                        throw new Exception("avcodec_parameters_copy() error " + ret2 + ": Failed to copy audio stream codec parameters from input to output");
                    }
                    this.audioBitrate = (int) inpAudioStream.codecpar().bit_rate();
                    this.sampleRate = inpAudioStream.codecpar().sample_rate();
                    this.audioChannels = inpAudioStream.codecpar().ch_layout().nb_channels();
                    this.sampleFormat = inpAudioStream.codecpar().format();
                    this.audio_c.codec_tag(0);
                    this.audio_st.duration(inpAudioStream.duration());
                    this.audio_st.time_base().num(inpAudioStream.time_base().num());
                    this.audio_st.time_base().den(inpAudioStream.time_base().den());
                }
                this.audio_c.codec_id(this.audio_codec.id());
                this.audio_c.codec_type(1);
                this.audio_c.bit_rate(this.audioBitrate);
                this.audio_c.sample_rate(this.sampleRate);
                avutil.av_channel_layout_default(this.default_layout, this.audioChannels);
                this.audio_c.ch_layout(this.default_layout);
                if (this.sampleFormat != -1) {
                    this.audio_c.sample_fmt(this.sampleFormat);
                } else {
                    this.audio_c.sample_fmt(8);
                    IntPointer formats = this.audio_c.codec().sample_fmts();
                    for (int i = 0; formats.get(i) != -1; i++) {
                        if (formats.get(i) == 1) {
                            this.audio_c.sample_fmt(1);
                            break;
                        }
                    }
                }
                AVRational time_base2 = avutil.av_inv_q(sample_rate);
                this.audio_c.time_base(time_base2);
                this.audio_st.time_base(time_base2);
                switch (this.audio_c.sample_fmt()) {
                    case 0:
                    case 5:
                        this.audio_c.bits_per_raw_sample(8);
                        break;
                    case 1:
                    case 6:
                        this.audio_c.bits_per_raw_sample(16);
                        break;
                    case 2:
                    case 7:
                        this.audio_c.bits_per_raw_sample(32);
                        break;
                    case 3:
                    case 8:
                        this.audio_c.bits_per_raw_sample(32);
                        break;
                    case 4:
                    case 9:
                        this.audio_c.bits_per_raw_sample(64);
                        break;
                    default:
                        if (!$assertionsDisabled) {
                            throw new AssertionError();
                        }
                        break;
                }
                if (this.audioQuality >= 0.0d) {
                    this.audio_c.flags(this.audio_c.flags() | 2);
                    this.audio_c.global_quality((int) Math.round(118.0d * this.audioQuality));
                }
                if ((this.oformat.flags() & 64) != 0) {
                    this.audio_c.flags(this.audio_c.flags() | 4194304);
                }
                if ((this.audio_codec.capabilities() & 512) != 0) {
                    this.audio_c.strict_std_compliance(-2);
                }
            }
            if (this.video_st != null && inpVideoStream == null) {
                AVDictionary options = new AVDictionary(null);
                if (this.videoQuality >= 0.0d) {
                    avutil.av_dict_set(options, "crf", HttpUrl.FRAGMENT_ENCODE_SET + this.videoQuality, 0);
                }
                for (Map.Entry<String, String> e : this.videoOptions.entrySet()) {
                    avutil.av_dict_set(options, e.getKey(), e.getValue(), 0);
                }
                this.video_c.thread_count(0);
                int ret3 = avcodec.avcodec_open2(this.video_c, this.video_codec, options);
                if (ret3 < 0) {
                    releaseUnsafe();
                    avutil.av_dict_free(options);
                    throw new Exception("avcodec_open2() error " + ret3 + ": Could not open video codec.");
                }
                FFmpegLogCallback.logRejectedOptions(options, "avcodec_open2");
                avutil.av_dict_free(options);
                this.video_outbuf = null;
                AVFrame aVFrameAv_frame_alloc = avutil.av_frame_alloc();
                this.picture = aVFrameAv_frame_alloc;
                if (aVFrameAv_frame_alloc == null) {
                    releaseUnsafe();
                    throw new Exception("av_frame_alloc() error: Could not allocate picture.");
                }
                this.picture.pts(0L);
                int size = avutil.av_image_get_buffer_size(this.video_c.pix_fmt(), this.video_c.width(), this.video_c.height(), 1);
                BytePointer bytePointer = new BytePointer(avutil.av_malloc(size));
                this.picture_buf = bytePointer;
                if (bytePointer.isNull()) {
                    releaseUnsafe();
                    throw new Exception("av_malloc() error: Could not allocate picture buffer.");
                }
                AVFrame aVFrameAv_frame_alloc2 = avutil.av_frame_alloc();
                this.tmp_picture = aVFrameAv_frame_alloc2;
                if (aVFrameAv_frame_alloc2 == null) {
                    releaseUnsafe();
                    throw new Exception("av_frame_alloc() error: Could not allocate temporary picture.");
                }
                int ret4 = avcodec.avcodec_parameters_from_context(this.video_st.codecpar(), this.video_c);
                if (ret4 < 0) {
                    releaseUnsafe();
                    throw new Exception("avcodec_parameters_from_context() error " + ret4 + ": Could not copy the video stream parameters.");
                }
                AVDictionary metadata = new AVDictionary(null);
                for (Map.Entry<String, String> e2 : this.videoMetadata.entrySet()) {
                    avutil.av_dict_set(metadata, new BytePointer(e2.getKey(), this.charset), new BytePointer(e2.getValue(), this.charset), 0);
                }
                this.video_st.metadata(metadata);
                for (Map.Entry<String, Buffer> e3 : this.videoSideData.entrySet()) {
                    int type = -1;
                    for (int i2 = 0; i2 < 38; i2++) {
                        BytePointer s = avcodec.av_packet_side_data_name(i2);
                        if (s != null && !s.isNull() && e3.getKey().equals(s.getString())) {
                            type = i2;
                            Pointer p = new Pointer(e3.getValue());
                            b2 = avformat.av_stream_new_side_data(this.video_st, type, p.capacity());
                            if (b2 == null && !b2.isNull()) {
                                b2.capacity(p.capacity()).put(p);
                            }
                        }
                    }
                    Pointer p2 = new Pointer(e3.getValue());
                    b2 = avformat.av_stream_new_side_data(this.video_st, type, p2.capacity());
                    if (b2 == null) {
                    }
                }
            }
            if (this.audio_st != null && inpAudioStream == null) {
                AVDictionary options2 = new AVDictionary(null);
                if (this.audioQuality >= 0.0d) {
                    avutil.av_dict_set(options2, "crf", HttpUrl.FRAGMENT_ENCODE_SET + this.audioQuality, 0);
                }
                for (Map.Entry<String, String> e4 : this.audioOptions.entrySet()) {
                    avutil.av_dict_set(options2, e4.getKey(), e4.getValue(), 0);
                }
                this.audio_c.thread_count(0);
                int ret5 = avcodec.avcodec_open2(this.audio_c, this.audio_codec, options2);
                if (ret5 < 0) {
                    releaseUnsafe();
                    avutil.av_dict_free(options2);
                    throw new Exception("avcodec_open2() error " + ret5 + ": Could not open audio codec.");
                }
                FFmpegLogCallback.logRejectedOptions(options2, "avcodec_open2");
                avutil.av_dict_free(options2);
                this.audio_outbuf_size = 262144;
                this.audio_outbuf = new BytePointer(avutil.av_malloc(this.audio_outbuf_size));
                if (this.audio_c.frame_size() <= 1) {
                    this.audio_outbuf_size = 16384;
                    this.audio_input_frame_size = this.audio_outbuf_size / this.audio_c.ch_layout().nb_channels();
                    switch (this.audio_c.codec_id()) {
                        case 65536:
                        case avcodec.AV_CODEC_ID_PCM_S16BE /* 65537 */:
                        case avcodec.AV_CODEC_ID_PCM_U16LE /* 65538 */:
                        case avcodec.AV_CODEC_ID_PCM_U16BE /* 65539 */:
                            this.audio_input_frame_size >>= 1;
                            break;
                    }
                } else {
                    this.audio_input_frame_size = this.audio_c.frame_size();
                }
                int planes = avutil.av_sample_fmt_is_planar(this.audio_c.sample_fmt()) != 0 ? this.audio_c.ch_layout().nb_channels() : 1;
                int data_size = avutil.av_samples_get_buffer_size((IntPointer) null, this.audio_c.ch_layout().nb_channels(), this.audio_input_frame_size, this.audio_c.sample_fmt(), 1) / planes;
                this.samples_out = new BytePointer[planes];
                for (int i3 = 0; i3 < this.samples_out.length; i3++) {
                    this.samples_out[i3] = new BytePointer(avutil.av_malloc(data_size)).capacity(data_size);
                }
                this.samples_in = new Pointer[8];
                AVFrame aVFrameAv_frame_alloc3 = avutil.av_frame_alloc();
                this.frame = aVFrameAv_frame_alloc3;
                if (aVFrameAv_frame_alloc3 == null) {
                    releaseUnsafe();
                    throw new Exception("av_frame_alloc() error: Could not allocate audio frame.");
                }
                this.frame.pts(0L);
                int ret6 = avcodec.avcodec_parameters_from_context(this.audio_st.codecpar(), this.audio_c);
                if (ret6 < 0) {
                    releaseUnsafe();
                    throw new Exception("avcodec_parameters_from_context() error " + ret6 + ": Could not copy the audio stream parameters.");
                }
                AVDictionary metadata2 = new AVDictionary(null);
                for (Map.Entry<String, String> e5 : this.audioMetadata.entrySet()) {
                    avutil.av_dict_set(metadata2, new BytePointer(e5.getKey(), this.charset), new BytePointer(e5.getValue(), this.charset), 0);
                }
                this.audio_st.metadata(metadata2);
                for (Map.Entry<String, Buffer> e6 : this.audioSideData.entrySet()) {
                    int type2 = -1;
                    for (int i4 = 0; i4 < 38; i4++) {
                        BytePointer s2 = avcodec.av_packet_side_data_name(i4);
                        if (s2 != null && !s2.isNull() && e6.getKey().equals(s2.getString())) {
                            type2 = i4;
                            Pointer p3 = new Pointer(e6.getValue());
                            b = avformat.av_stream_new_side_data(this.audio_st, type2, p3.capacity());
                            if (b == null && !b.isNull()) {
                                b.capacity(p3.capacity()).put(p3);
                            }
                        }
                    }
                    Pointer p4 = new Pointer(e6.getValue());
                    b = avformat.av_stream_new_side_data(this.audio_st, type2, p4.capacity());
                    if (b == null) {
                    }
                }
            }
            AVDictionary options3 = new AVDictionary(null);
            for (Map.Entry<String, String> e7 : this.options.entrySet()) {
                avutil.av_dict_set(options3, e7.getKey(), e7.getValue(), 0);
            }
            if (this.outputStream == null && (this.oformat.flags() & 1) == 0) {
                AVIOContext pb = new AVIOContext((Pointer) null);
                int ret7 = avformat.avio_open2(pb, this.filename, 2, (AVIOInterruptCB) null, options3);
                if (ret7 < 0) {
                    String errorMsg = "avio_open2 error() error " + ret7 + ": Could not open '" + this.filename + "'";
                    releaseUnsafe();
                    avutil.av_dict_free(options3);
                    throw new Exception(errorMsg);
                }
                FFmpegLogCallback.logRejectedOptions(options3, "avio_open2");
                this.oc.pb(pb);
            }
            AVDictionary metadata3 = new AVDictionary(null);
            for (Map.Entry<String, String> e8 : this.metadata.entrySet()) {
                avutil.av_dict_set(metadata3, new BytePointer(e8.getKey(), this.charset), new BytePointer(e8.getValue(), this.charset), 0);
            }
            int ret8 = avformat.avformat_write_header(this.oc.metadata(metadata3), options3);
            if (ret8 < 0) {
                String errorMsg2 = "avformat_write_header error() error " + ret8 + ": Could not write header to '" + this.filename + "'";
                releaseUnsafe();
                avutil.av_dict_free(options3);
                throw new Exception(errorMsg2);
            }
            FFmpegLogCallback.logRejectedOptions(options3, "avformat_write_header");
            avutil.av_dict_free(options3);
            if (avutil.av_log_get_level() >= 32) {
                avformat.av_dump_format(this.oc, 0, this.filename, 1);
            }
            this.started = true;
            if (scope != null) {
                if (0 != 0) {
                    try {
                        scope.close();
                        return;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        return;
                    }
                }
                scope.close();
            }
        } catch (Throwable th3) {
            if (scope != null) {
                if (0 != 0) {
                    try {
                        scope.close();
                    } catch (Throwable th4) {
                        th.addSuppressed(th4);
                    }
                } else {
                    scope.close();
                }
            }
            throw th3;
        }
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public synchronized void flush() throws Exception {
        synchronized (this.oc) {
            while (this.video_st != null && this.ifmt_ctx == null && recordImage(0, 0, 0, 0, 0, -1, (Buffer[]) null)) {
            }
            while (this.audio_st != null && this.ifmt_ctx == null && recordSamples(0, 0, (Buffer[]) null)) {
            }
            if (this.interleaved && (this.video_st != null || this.audio_st != null)) {
                avformat.av_interleaved_write_frame(this.oc, null);
            } else {
                avformat.av_write_frame(this.oc, null);
            }
        }
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void stop() throws Exception {
        if (this.oc != null) {
            try {
                flush();
                avformat.av_write_trailer(this.oc);
            } finally {
                release();
            }
        }
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void record(Frame frame) throws Exception {
        record(frame, (frame == null || !(frame.opaque instanceof AVFrame)) ? -1 : ((AVFrame) frame.opaque).format());
    }

    public synchronized void record(Frame frame, int pixelFormat) throws Exception {
        if (frame == null || (frame.image == null && frame.samples == null && frame.data == null)) {
            recordImage(0, 0, 0, 0, 0, pixelFormat, (Buffer[]) null);
            return;
        }
        if (frame.image != null) {
            frame.keyFrame = recordImage(frame.imageWidth, frame.imageHeight, frame.imageDepth, frame.imageChannels, frame.imageStride, pixelFormat, frame.image);
        }
        if (frame.samples != null) {
            frame.keyFrame = recordSamples(frame.sampleRate, frame.audioChannels, frame.samples);
        }
    }

    public synchronized boolean recordImage(int width, int height, int depth, int channels, int stride, int pixelFormat, Buffer... image) throws Exception {
        boolean z;
        BytePointer bytePointer;
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (this.video_st == null) {
                throw new Exception("No video output stream (Is imageWidth > 0 && imageHeight > 0 and has start() been called?)");
            }
            if (!this.started) {
                throw new Exception("start() was not called successfully!");
            }
            if (image != null && image.length != 0) {
                int step = (stride * Math.abs(depth)) / 8;
                if (image[0] instanceof ByteBuffer) {
                    bytePointer = new BytePointer((ByteBuffer) image[0]).position(0L);
                } else {
                    bytePointer = new BytePointer(new Pointer(image[0]).position(0L));
                }
                BytePointer data = bytePointer;
                if (pixelFormat == -1) {
                    if ((depth == 8 || depth == -8) && channels == 3) {
                        pixelFormat = 3;
                    } else if ((depth == 8 || depth == -8) && channels == 1) {
                        pixelFormat = 8;
                    } else if ((depth == 16 || depth == -16) && channels == 1) {
                        pixelFormat = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN) ? 29 : 30;
                    } else if ((depth == 8 || depth == -8) && channels == 4) {
                        pixelFormat = 26;
                    } else if ((depth == 8 || depth == -8) && channels == 2) {
                        pixelFormat = 24;
                    } else {
                        throw new Exception("Could not guess pixel format of image: depth=" + depth + ", channels=" + channels);
                    }
                }
                if (pixelFormat == 24) {
                    step = width;
                }
                if (this.video_c.pix_fmt() != pixelFormat || this.video_c.width() != width || this.video_c.height() != height) {
                    this.img_convert_ctx = swscale.sws_getCachedContext(this.img_convert_ctx, width, height, pixelFormat, this.video_c.width(), this.video_c.height(), this.video_c.pix_fmt(), this.imageScalingFlags != 0 ? this.imageScalingFlags : 2, (SwsFilter) null, (SwsFilter) null, (DoublePointer) null);
                    if (this.img_convert_ctx == null) {
                        throw new Exception("sws_getCachedContext() error: Cannot initialize the conversion context.");
                    }
                    avutil.av_image_fill_arrays(new PointerPointer(this.tmp_picture), this.tmp_picture.linesize(), data, pixelFormat, width, height, 1);
                    avutil.av_image_fill_arrays(new PointerPointer(this.picture), this.picture.linesize(), this.picture_buf, this.video_c.pix_fmt(), this.video_c.width(), this.video_c.height(), 1);
                    this.tmp_picture.linesize(0, step);
                    this.tmp_picture.format(pixelFormat);
                    this.tmp_picture.width(width);
                    this.tmp_picture.height(height);
                    this.picture.format(this.video_c.pix_fmt());
                    this.picture.width(this.video_c.width());
                    this.picture.height(this.video_c.height());
                    swscale.sws_scale(this.img_convert_ctx, new PointerPointer(this.tmp_picture), this.tmp_picture.linesize(), 0, height, new PointerPointer(this.picture), this.picture.linesize());
                } else {
                    avutil.av_image_fill_arrays(new PointerPointer(this.picture), this.picture.linesize(), data, pixelFormat, width, height, 1);
                    this.picture.linesize(0, step);
                    this.picture.format(pixelFormat);
                    this.picture.width(width);
                    this.picture.height(height);
                }
            }
            this.picture.quality(this.video_c.global_quality());
            int iAvcodec_send_frame = avcodec.avcodec_send_frame(this.video_c, (image == null || image.length == 0) ? null : this.picture);
            int ret = iAvcodec_send_frame;
            if (iAvcodec_send_frame < 0 && image != null && image.length != 0) {
                throw new Exception("avcodec_send_frame() error " + ret + ": Error sending a video frame for encoding.");
            }
            this.picture.pts(this.picture.pts() + 1);
            this.got_video_packet[0] = 0;
            while (ret >= 0) {
                avcodec.av_new_packet(this.video_pkt, this.video_outbuf_size);
                ret = avcodec.avcodec_receive_packet(this.video_c, this.video_pkt);
                if (ret == avutil.AVERROR_EAGAIN() || ret == avutil.AVERROR_EOF()) {
                    avcodec.av_packet_unref(this.video_pkt);
                    break;
                }
                if (ret < 0) {
                    avcodec.av_packet_unref(this.video_pkt);
                    throw new Exception("avcodec_receive_packet() error " + ret + ": Error during video encoding.");
                }
                this.got_video_packet[0] = 1;
                if (this.video_pkt.pts() != avutil.AV_NOPTS_VALUE) {
                    this.video_pkt.pts(avutil.av_rescale_q(this.video_pkt.pts(), this.video_c.time_base(), this.video_st.time_base()));
                }
                if (this.video_pkt.dts() != avutil.AV_NOPTS_VALUE) {
                    this.video_pkt.dts(avutil.av_rescale_q(this.video_pkt.dts(), this.video_c.time_base(), this.video_st.time_base()));
                }
                this.video_pkt.stream_index(this.video_st.index());
                writePacket(0, this.video_pkt);
            }
            if (image != null) {
                z = (this.video_pkt.flags() & 1) != 0;
            } else {
                z = this.got_video_packet[0] != 0;
            }
            boolean z2 = z;
            if (scope != null) {
                if (0 != 0) {
                    try {
                        scope.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                } else {
                    scope.close();
                }
            }
            return z2;
        } catch (Throwable th3) {
            if (scope != null) {
                if (0 != 0) {
                    try {
                        scope.close();
                    } catch (Throwable th4) {
                        th.addSuppressed(th4);
                    }
                } else {
                    scope.close();
                }
            }
            throw th3;
        }
    }

    public boolean recordSamples(Buffer... samples) throws Exception {
        return recordSamples(0, 0, samples);
    }

    public synchronized boolean recordSamples(int sampleRate, int audioChannels, Buffer... samples) throws Exception {
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (this.audio_st == null) {
                throw new Exception("No audio output stream (Is audioChannels > 0 and has start() been called?)");
            }
            if (!this.started) {
                throw new Exception("start() was not called successfully!");
            }
            if (samples == null && this.samples_convert_ctx == null) {
                if (scope != null) {
                    if (0 != 0) {
                        try {
                            scope.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    } else {
                        scope.close();
                    }
                }
                return false;
            }
            if (sampleRate <= 0) {
                sampleRate = this.audio_c.sample_rate();
            }
            if (audioChannels <= 0) {
                audioChannels = this.audio_c.ch_layout().nb_channels();
            }
            int inputSize = samples != null ? samples[0].limit() - samples[0].position() : 0;
            int inputFormat = this.samples_format;
            int inputChannels = (samples == null || samples.length <= 1) ? audioChannels : 1;
            int inputDepth = 0;
            int outputFormat = this.audio_c.sample_fmt();
            int outputChannels = this.samples_out.length > 1 ? 1 : this.audio_c.ch_layout().nb_channels();
            int outputDepth = avutil.av_get_bytes_per_sample(outputFormat);
            if (samples != null && (samples[0] instanceof ByteBuffer)) {
                inputFormat = samples.length > 1 ? 5 : 0;
                inputDepth = 1;
                for (int i = 0; i < samples.length; i++) {
                    ByteBuffer b = (ByteBuffer) samples[i];
                    if ((this.samples_in[i] instanceof BytePointer) && this.samples_in[i].capacity() >= inputSize && b.hasArray()) {
                        ((BytePointer) this.samples_in[i]).position(0L).put(b.array(), b.position(), inputSize);
                    } else {
                        if (this.samples_in[i] != null) {
                            this.samples_in[i].releaseReference();
                        }
                        this.samples_in[i] = new BytePointer(b).retainReference();
                    }
                }
            } else if (samples != null && (samples[0] instanceof ShortBuffer)) {
                inputFormat = samples.length > 1 ? 6 : 1;
                inputDepth = 2;
                for (int i2 = 0; i2 < samples.length; i2++) {
                    ShortBuffer b2 = (ShortBuffer) samples[i2];
                    if ((this.samples_in[i2] instanceof ShortPointer) && this.samples_in[i2].capacity() >= inputSize && b2.hasArray()) {
                        ((ShortPointer) this.samples_in[i2]).position(0L).put(b2.array(), samples[i2].position(), inputSize);
                    } else {
                        if (this.samples_in[i2] != null) {
                            this.samples_in[i2].releaseReference();
                        }
                        this.samples_in[i2] = new ShortPointer(b2).retainReference();
                    }
                }
            } else if (samples != null && (samples[0] instanceof IntBuffer)) {
                inputFormat = samples.length > 1 ? 7 : 2;
                inputDepth = 4;
                for (int i3 = 0; i3 < samples.length; i3++) {
                    IntBuffer b3 = (IntBuffer) samples[i3];
                    if ((this.samples_in[i3] instanceof IntPointer) && this.samples_in[i3].capacity() >= inputSize && b3.hasArray()) {
                        ((IntPointer) this.samples_in[i3]).position(0L).put(b3.array(), samples[i3].position(), inputSize);
                    } else {
                        if (this.samples_in[i3] != null) {
                            this.samples_in[i3].releaseReference();
                        }
                        this.samples_in[i3] = new IntPointer(b3).retainReference();
                    }
                }
            } else if (samples != null && (samples[0] instanceof FloatBuffer)) {
                inputFormat = samples.length > 1 ? 8 : 3;
                inputDepth = 4;
                for (int i4 = 0; i4 < samples.length; i4++) {
                    FloatBuffer b4 = (FloatBuffer) samples[i4];
                    if ((this.samples_in[i4] instanceof FloatPointer) && this.samples_in[i4].capacity() >= inputSize && b4.hasArray()) {
                        ((FloatPointer) this.samples_in[i4]).position(0L).put(b4.array(), b4.position(), inputSize);
                    } else {
                        if (this.samples_in[i4] != null) {
                            this.samples_in[i4].releaseReference();
                        }
                        this.samples_in[i4] = new FloatPointer(b4).retainReference();
                    }
                }
            } else if (samples != null && (samples[0] instanceof DoubleBuffer)) {
                inputFormat = samples.length > 1 ? 9 : 4;
                inputDepth = 8;
                for (int i5 = 0; i5 < samples.length; i5++) {
                    DoubleBuffer b5 = (DoubleBuffer) samples[i5];
                    if ((this.samples_in[i5] instanceof DoublePointer) && this.samples_in[i5].capacity() >= inputSize && b5.hasArray()) {
                        ((DoublePointer) this.samples_in[i5]).position(0L).put(b5.array(), b5.position(), inputSize);
                    } else {
                        if (this.samples_in[i5] != null) {
                            this.samples_in[i5].releaseReference();
                        }
                        this.samples_in[i5] = new DoublePointer(b5).retainReference();
                    }
                }
            } else if (samples != null) {
                throw new Exception("Audio samples Buffer has unsupported type: " + samples);
            }
            boolean formatChanged = (this.samples_channels == audioChannels && this.samples_format == inputFormat && this.samples_rate == sampleRate) ? false : true;
            if (samples != null && (this.samples_convert_ctx == null || formatChanged)) {
                if (this.samples_convert_ctx == null) {
                    this.samples_convert_ctx = (SwrContext) new SwrContext().retainReference();
                }
                int ret = swresample.swr_alloc_set_opts2(this.samples_convert_ctx, this.audio_c.ch_layout(), outputFormat, this.audio_c.sample_rate(), this.default_layout, inputFormat, sampleRate, 0, (Pointer) null);
                if (ret < 0) {
                    throw new Exception("swr_alloc_set_opts2() error " + ret + ": Cannot allocate the conversion context.");
                }
                int ret2 = swresample.swr_init(this.samples_convert_ctx);
                if (ret2 < 0) {
                    throw new Exception("swr_init() error " + ret2 + ": Cannot initialize the conversion context.");
                }
                this.samples_channels = audioChannels;
                this.samples_format = inputFormat;
                this.samples_rate = sampleRate;
            }
            for (int i6 = 0; samples != null && i6 < samples.length; i6++) {
                this.samples_in[i6].position(this.samples_in[i6].position() * ((long) inputDepth)).limit((this.samples_in[i6].position() + ((long) inputSize)) * ((long) inputDepth));
            }
            while (true) {
                int inputCount = (int) Math.min(samples != null ? (this.samples_in[0].limit() - this.samples_in[0].position()) / ((long) (inputChannels * inputDepth)) : 0L, 2147483647L);
                int outputCount = (int) Math.min((this.samples_out[0].limit() - this.samples_out[0].position()) / ((long) (outputChannels * outputDepth)), 2147483647L);
                int inputCount2 = Math.min(inputCount, (((outputCount * sampleRate) + this.audio_c.sample_rate()) - 1) / this.audio_c.sample_rate());
                for (int i7 = 0; samples != null && i7 < samples.length; i7++) {
                    this.plane_ptr.put(i7, this.samples_in[i7]);
                }
                for (int i8 = 0; i8 < this.samples_out.length; i8++) {
                    this.plane_ptr2.put(i8, this.samples_out[i8]);
                }
                if (samples == null && inputCount2 == 0 && this.plane_ptr != null) {
                    this.plane_ptr.releaseReference();
                    this.plane_ptr = null;
                }
                int ret3 = swresample.swr_convert(this.samples_convert_ctx, this.plane_ptr2, outputCount, this.plane_ptr, inputCount2);
                if (ret3 < 0) {
                    throw new Exception("swr_convert() error " + ret3 + ": Cannot convert audio samples.");
                }
                if (ret3 == 0 && inputCount2 == 0) {
                    if (samples == null && this.samples_out[0].position() > 0) {
                        double sampleDivisor = Math.floor(((int) Math.min(this.samples_out[0].limit(), 2147483647L)) / this.audio_input_frame_size);
                        writeSamples((int) Math.floor(((double) ((int) this.samples_out[0].position())) / sampleDivisor));
                        boolean zWriteFrame = writeFrame((AVFrame) null);
                        if (scope != null) {
                            if (0 != 0) {
                                try {
                                    scope.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                            } else {
                                scope.close();
                            }
                        }
                        return zWriteFrame;
                    }
                    boolean zWriteFrame2 = samples != null ? this.frame.key_frame() != 0 : writeFrame((AVFrame) null);
                    if (scope != null) {
                        if (0 != 0) {
                            try {
                                scope.close();
                            } catch (Throwable th4) {
                                th.addSuppressed(th4);
                            }
                        } else {
                            scope.close();
                        }
                    }
                    return zWriteFrame2;
                }
                for (int i9 = 0; samples != null && i9 < samples.length; i9++) {
                    this.samples_in[i9].position(this.samples_in[i9].position() + ((long) (inputCount2 * inputChannels * inputDepth)));
                }
                for (int i10 = 0; i10 < this.samples_out.length; i10++) {
                    this.samples_out[i10].position(this.samples_out[i10].position() + ((long) (ret3 * outputChannels * outputDepth)));
                }
                if (samples == null || this.samples_out[0].position() >= this.samples_out[0].limit()) {
                    writeSamples(this.audio_input_frame_size);
                }
            }
        } catch (Throwable th5) {
            if (scope != null) {
                if (0 != 0) {
                    try {
                        scope.close();
                    } catch (Throwable th6) {
                        th.addSuppressed(th6);
                    }
                } else {
                    scope.close();
                }
            }
            throw th5;
        }
    }

    private void writeSamples(int nb_samples) throws Exception {
        int iMin;
        if (this.samples_out == null || this.samples_out.length == 0) {
            return;
        }
        this.frame.nb_samples(nb_samples);
        avcodec.avcodec_fill_audio_frame(this.frame, this.audio_c.ch_layout().nb_channels(), this.audio_c.sample_fmt(), this.samples_out[0], (int) this.samples_out[0].position(), 0);
        for (int i = 0; i < this.samples_out.length; i++) {
            if (this.samples_out[0].position() > 0 && this.samples_out[0].position() < this.samples_out[0].limit()) {
                iMin = (((int) this.samples_out[i].position()) + 31) & (-32);
            } else {
                iMin = (int) Math.min(this.samples_out[i].limit(), 2147483647L);
            }
            int linesize = iMin;
            this.frame.data(i, this.samples_out[i].position(0L));
            this.frame.linesize(i, linesize);
        }
        this.frame.ch_layout(this.audio_c.ch_layout());
        this.frame.format(this.audio_c.sample_fmt());
        this.frame.quality(this.audio_c.global_quality());
        writeFrame(this.frame);
        this.wrote_samples = true;
    }

    private boolean writeFrame(AVFrame frame) throws Exception {
        int iAvcodec_send_frame = avcodec.avcodec_send_frame(this.audio_c, frame);
        int ret = iAvcodec_send_frame;
        if (iAvcodec_send_frame < 0 && frame != null) {
            throw new Exception("avcodec_send_frame() error " + ret + ": Error sending an audio frame for encoding.");
        }
        if (frame != null) {
            frame.pts(frame.pts() + ((long) frame.nb_samples()));
        }
        this.got_audio_packet[0] = 0;
        while (ret >= 0) {
            avcodec.av_new_packet(this.audio_pkt, this.audio_outbuf_size);
            ret = avcodec.avcodec_receive_packet(this.audio_c, this.audio_pkt);
            if (ret == avutil.AVERROR_EAGAIN() || ret == avutil.AVERROR_EOF()) {
                avcodec.av_packet_unref(this.audio_pkt);
                break;
            }
            if (ret < 0) {
                avcodec.av_packet_unref(this.audio_pkt);
                throw new Exception("avcodec_receive_packet() error " + ret + ": Error during audio encoding.");
            }
            this.got_audio_packet[0] = 1;
            if (this.audio_pkt.pts() != avutil.AV_NOPTS_VALUE) {
                this.audio_pkt.pts(avutil.av_rescale_q(this.audio_pkt.pts(), this.audio_c.time_base(), this.audio_st.time_base()));
            }
            if (this.audio_pkt.dts() != avutil.AV_NOPTS_VALUE) {
                this.audio_pkt.dts(avutil.av_rescale_q(this.audio_pkt.dts(), this.audio_c.time_base(), this.audio_st.time_base()));
            }
            this.audio_pkt.flags(this.audio_pkt.flags() | 1);
            this.audio_pkt.stream_index(this.audio_st.index());
            writePacket(1, this.audio_pkt);
            if (frame == null && !this.wrote_samples) {
                break;
            }
        }
        return this.got_audio_packet[0] != 0;
    }

    private void writePacket(int mediaType, AVPacket avPacket) throws Exception {
        AVStream aVStream;
        String str;
        if (mediaType == 0) {
            aVStream = this.video_st;
        } else {
            aVStream = mediaType == 1 ? this.audio_st : null;
        }
        AVStream avStream = aVStream;
        if (mediaType == 0) {
            str = "video";
        } else {
            str = mediaType == 1 ? "audio" : "unsupported media stream type";
        }
        String mediaTypeStr = str;
        synchronized (this.oc) {
            if (this.interleaved && avStream != null) {
                int ret = avformat.av_interleaved_write_frame(this.oc, avPacket);
                if (ret < 0) {
                    avcodec.av_packet_unref(avPacket);
                    throw new Exception("av_interleaved_write_frame() error " + ret + " while writing interleaved " + mediaTypeStr + " packet.");
                }
            } else {
                int ret2 = avformat.av_write_frame(this.oc, avPacket);
                if (ret2 < 0) {
                    avcodec.av_packet_unref(avPacket);
                    throw new Exception("av_write_frame() error " + ret2 + " while writing " + mediaTypeStr + " packet.");
                }
            }
        }
        avcodec.av_packet_unref(avPacket);
    }

    public synchronized boolean recordPacket(AVPacket pkt) throws Exception {
        if (this.ifmt_ctx == null) {
            throw new Exception("No input format context (Has start(AVFormatContext) been called?)");
        }
        if (!this.started) {
            throw new Exception("start() was not called successfully!");
        }
        if (pkt == null) {
            return false;
        }
        AVStream in_stream = this.ifmt_ctx.streams(pkt.stream_index());
        pkt.pos(-1L);
        if (in_stream.codecpar().codec_type() == 0 && this.video_st != null) {
            pkt.stream_index(this.video_st.index());
            pkt.duration((int) avutil.av_rescale_q(pkt.duration(), in_stream.time_base(), this.video_st.time_base()));
            pkt.pts(avutil.av_rescale_q_rnd(pkt.pts(), in_stream.time_base(), this.video_st.time_base(), 8197));
            pkt.dts(avutil.av_rescale_q_rnd(pkt.dts(), in_stream.time_base(), this.video_st.time_base(), 8197));
            writePacket(0, pkt);
            return true;
        }
        if (in_stream.codecpar().codec_type() == 1 && this.audio_st != null && this.audioChannels > 0) {
            pkt.stream_index(this.audio_st.index());
            pkt.duration((int) avutil.av_rescale_q(pkt.duration(), in_stream.time_base(), this.audio_st.time_base()));
            pkt.pts(avutil.av_rescale_q_rnd(pkt.pts(), in_stream.time_base(), this.audio_st.time_base(), 8197));
            pkt.dts(avutil.av_rescale_q_rnd(pkt.dts(), in_stream.time_base(), this.audio_st.time_base(), 8197));
            writePacket(1, pkt);
            return true;
        }
        return true;
    }
}
