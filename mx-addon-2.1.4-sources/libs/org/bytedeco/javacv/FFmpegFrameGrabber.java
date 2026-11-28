package org.bytedeco.javacv;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import org.bytedeco.ffmpeg.avcodec.AVCodec;
import org.bytedeco.ffmpeg.avcodec.AVCodecContext;
import org.bytedeco.ffmpeg.avcodec.AVCodecParameters;
import org.bytedeco.ffmpeg.avcodec.AVPacket;
import org.bytedeco.ffmpeg.avcodec.AVPacketSideData;
import org.bytedeco.ffmpeg.avformat.AVFormatContext;
import org.bytedeco.ffmpeg.avformat.AVIOContext;
import org.bytedeco.ffmpeg.avformat.AVInputFormat;
import org.bytedeco.ffmpeg.avformat.AVStream;
import org.bytedeco.ffmpeg.avformat.Read_packet_Pointer_BytePointer_int;
import org.bytedeco.ffmpeg.avformat.Seek_Pointer_long_int;
import org.bytedeco.ffmpeg.avformat.Write_packet_Pointer_BytePointer_int;
import org.bytedeco.ffmpeg.avutil.AVChannelLayout;
import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.avutil.AVDictionaryEntry;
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
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.PointerScope;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameGrabber.class */
public class FFmpegFrameGrabber extends FrameGrabber {
    private static Exception loadingException;
    static Map<Pointer, InputStream> inputStreams;
    static ReadCallback readCallback;
    static SeekCallback seekCallback;
    private InputStream inputStream;
    private boolean closeInputStream;
    private int maximumSize;
    private AVIOContext avio;
    private String filename;
    private AVFormatContext oc;
    private AVStream video_st;
    private AVStream audio_st;
    private AVCodecContext video_c;
    private AVCodecContext audio_c;
    private AVFrame picture;
    private AVFrame picture_rgb;
    private BytePointer[] image_ptr;
    private Buffer[] image_buf;
    private AVFrame samples_frame;
    private BytePointer[] samples_ptr;
    private Buffer[] samples_buf;
    private BytePointer[] samples_ptr_out;
    private Buffer[] samples_buf_out;
    private PointerPointer plane_ptr;
    private PointerPointer plane_ptr2;
    private AVPacket pkt;
    private SwsContext img_convert_ctx;
    private SwrContext samples_convert_ctx;
    private int samples_channels;
    private int samples_format;
    private int samples_rate;
    private boolean frameGrabbed;
    private Frame frame;
    private int[] streams;
    private AVChannelLayout default_layout;
    private volatile boolean started;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !FFmpegFrameGrabber.class.desiredAssertionStatus();
        loadingException = null;
        try {
            tryLoad();
        } catch (Exception e) {
        }
        inputStreams = Collections.synchronizedMap(new HashMap());
        readCallback = (ReadCallback) new ReadCallback().retainReference();
        seekCallback = (SeekCallback) new SeekCallback().retainReference();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameGrabber$Exception.class */
    public static class Exception extends FrameGrabber.Exception {
        public Exception(String message) {
            super(message + " (For more details, make sure FFmpegLogCallback.set() has been called.)");
        }

        public Exception(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static String[] getDeviceDescriptions() throws Exception {
        tryLoad();
        throw new UnsupportedOperationException("Device enumeration not support by FFmpeg.");
    }

    public static FFmpegFrameGrabber createDefault(File deviceFile) throws Exception {
        return new FFmpegFrameGrabber(deviceFile);
    }

    public static FFmpegFrameGrabber createDefault(String devicePath) throws Exception {
        return new FFmpegFrameGrabber(devicePath);
    }

    public static FFmpegFrameGrabber createDefault(int deviceNumber) throws Exception {
        throw new Exception(FFmpegFrameGrabber.class + " does not support device numbers.");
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
            Exception exception2 = new Exception("Failed to load " + FFmpegFrameGrabber.class, t);
            loadingException = exception2;
            throw exception2;
        }
    }

    public FFmpegFrameGrabber(URL url) {
        this(url.toString());
    }

    public FFmpegFrameGrabber(File file) {
        this(file.getAbsolutePath());
    }

    public FFmpegFrameGrabber(String filename) {
        this.started = false;
        this.filename = filename;
        this.pixelFormat = -1;
        this.sampleFormat = -1;
    }

    public FFmpegFrameGrabber(InputStream inputStream) {
        this(inputStream, 2147483639);
    }

    public FFmpegFrameGrabber(InputStream inputStream, int maximumSize) {
        this.started = false;
        this.inputStream = inputStream;
        this.closeInputStream = true;
        this.pixelFormat = -1;
        this.sampleFormat = -1;
        this.maximumSize = maximumSize;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void release() throws Exception {
        synchronized (avcodec.class) {
            releaseUnsafe();
        }
    }

    public synchronized void releaseUnsafe() throws org.bytedeco.javacv.FFmpegFrameGrabber.Exception {
    this.started = false;
    if (this.plane_ptr != null && this.plane_ptr2 != null) {
        this.plane_ptr.releaseReference();
        this.plane_ptr2.releaseReference();
        this.plane_ptr = null;
        this.plane_ptr2 = null;
    }
    if (this.pkt != null) {
        if (this.pkt.stream_index() != -1) {
            avcodec.av_packet_unref(this.pkt);
        }
        this.pkt.releaseReference();
        this.pkt = null;
    }
    if (this.default_layout != null) {
        this.default_layout.releaseReference();
        this.default_layout = null;
    }
    if (this.image_ptr != null) {
        for (int i = 0; i < this.image_ptr.length; i++) {
            if (this.imageMode != FrameGrabber.ImageMode.RAW) {
                avutil.av_free(this.image_ptr[i]);
            }
        }
        this.image_ptr = null;
    }
    if (this.picture_rgb != null) {
        avutil.av_frame_free(this.picture_rgb);
        this.picture_rgb = null;
    }
    if (this.picture != null) {
        avutil.av_frame_free(this.picture);
        this.picture = null;
    }
    if (this.video_c != null) {
        avcodec.avcodec_free_context(this.video_c);
        this.video_c = null;
    }
    if (this.samples_frame != null) {
        avutil.av_frame_free(this.samples_frame);
        this.samples_frame = null;
    }
    if (this.audio_c != null) {
        avcodec.avcodec_free_context(this.audio_c);
        this.audio_c = null;
    }
    if (this.inputStream == null && this.oc != null && !this.oc.isNull()) {
        avformat.avformat_close_input(this.oc);
        this.oc = null;
    }
    if (this.img_convert_ctx != null) {
        swscale.sws_freeContext(this.img_convert_ctx);
        this.img_convert_ctx = null;
    }
    if (this.samples_ptr_out != null) {
        for (int i2 = 0; i2 < this.samples_ptr_out.length; i2++) {
            avutil.av_free(this.samples_ptr_out[i2].position(0L));
        }
        this.samples_ptr_out = null;
        this.samples_buf_out = null;
    }
    if (this.samples_convert_ctx != null) {
        swresample.swr_free(this.samples_convert_ctx);
        this.samples_convert_ctx.releaseReference();
        this.samples_convert_ctx = null;
    }
    this.frameGrabbed = false;
    this.frame = null;
    this.timestamp = 0L;
    this.frameNumber = 0;
    if (this.inputStream != null) {
        try {
            if (this.oc == null) {
                if (this.closeInputStream) {
                    this.inputStream.close();
                }
            } else if (this.maximumSize > 0) {
                try {
                    this.inputStream.reset();
                } catch (IOException ex) {
                    System.err.println("Error on InputStream.reset(): " + ex);
                }
            }
        } catch (IOException ex2) {
            throw new Exception("Error on InputStream.close(): ", ex2);
        } finally {
            inputStreams.remove(this.oc);
            if (this.avio != null) {
                if (this.avio.buffer() != null) {
                    avutil.av_free(this.avio.buffer());
                    this.avio.buffer(null);
                }
                avutil.av_free(this.avio);
                this.avio = null;
            }
            if (this.oc != null) {
                avformat.avformat_close_input(this.oc);
                this.oc = null;
            }
        }
    }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameGrabber$ReadCallback.class */
    static class ReadCallback extends Read_packet_Pointer_BytePointer_int {
        ReadCallback() {
        }

        @Override // org.bytedeco.ffmpeg.avformat.Read_packet_Pointer_BytePointer_int
        public int call(Pointer opaque, BytePointer buf, int buf_size) {
            try {
                byte[] b = new byte[buf_size];
                InputStream is = FFmpegFrameGrabber.inputStreams.get(opaque);
                int size = is.read(b, 0, buf_size);
                if (size < 0) {
                    return avutil.AVERROR_EOF();
                }
                buf.put(b, 0, size);
                return size;
            } catch (Throwable t) {
                System.err.println("Error on InputStream.read(): " + t);
                return -1;
            }
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameGrabber$SeekCallback.class */
    static class SeekCallback extends Seek_Pointer_long_int {
        SeekCallback() {
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:35:0x0100 A[ORIG_RETURN, RETURN] */
        @Override // org.bytedeco.ffmpeg.avformat.Seek_Pointer_long_int
        public long call(Pointer opaque, long offset, int whence) {
            try {
                InputStream is = FFmpegFrameGrabber.inputStreams.get(opaque);
                long size = 0;
                switch (whence) {
                    case 0:
                        is.reset();
                        break;
                    case 1:
                        break;
                    case 2:
                        is.reset();
                        while (true) {
                            long n = is.skip(Long.MAX_VALUE);
                            if (n != 0) {
                                size += n;
                            } else {
                                offset += size;
                                is.reset();
                            }
                            break;
                        }
                        break;
                    case 65536:
                        long remaining = 0;
                        while (true) {
                            long n2 = is.skip(Long.MAX_VALUE);
                            if (n2 != 0) {
                                remaining += n2;
                            } else {
                                is.reset();
                                while (true) {
                                    long n3 = is.skip(Long.MAX_VALUE);
                                    if (n3 != 0) {
                                        size += n3;
                                    } else {
                                        offset = size - remaining;
                                        is.reset();
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        return -1L;
                }
                long remaining2 = offset;
                while (remaining2 > 0) {
                    long skipped = is.skip(remaining2);
                    if (skipped != 0) {
                        remaining2 -= skipped;
                    } else {
                        if (whence == 65536) {
                            return size;
                        }
                        return 0L;
                    }
                }
                if (whence == 65536) {
                    return size;
                }
                return 0L;
            } catch (Throwable t) {
                System.err.println("Error on InputStream.reset() or skip(): " + t);
                return -1L;
            }
        }
    }

    public boolean isCloseInputStream() {
        return this.closeInputStream;
    }

    public void setCloseInputStream(boolean closeInputStream) {
        this.closeInputStream = closeInputStream;
    }

    public boolean hasVideo() {
        return this.video_st != null;
    }

    public boolean hasAudio() {
        return this.audio_st != null;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public double getGamma() {
        if (this.gamma == 0.0d) {
            return 2.2d;
        }
        return this.gamma;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public String getFormat() {
        if (this.oc == null) {
            return super.getFormat();
        }
        return this.oc.iformat().name().getString();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getImageWidth() {
        return (this.imageWidth > 0 || this.video_c == null) ? super.getImageWidth() : this.video_c.width();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getImageHeight() {
        return (this.imageHeight > 0 || this.video_c == null) ? super.getImageHeight() : this.video_c.height();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getAudioChannels() {
        return (this.audioChannels > 0 || this.audio_c == null) ? super.getAudioChannels() : this.audio_c.ch_layout().nb_channels();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getPixelFormat() {
        if (this.imageMode == FrameGrabber.ImageMode.COLOR || this.imageMode == FrameGrabber.ImageMode.GRAY) {
            if (this.pixelFormat == -1) {
                return this.imageMode == FrameGrabber.ImageMode.COLOR ? 3 : 8;
            }
            return this.pixelFormat;
        }
        if (this.video_c != null) {
            return this.video_c.pix_fmt();
        }
        return super.getPixelFormat();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getVideoCodec() {
        return this.video_c == null ? super.getVideoCodec() : this.video_c.codec_id();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public String getVideoCodecName() {
        return this.video_c == null ? super.getVideoCodecName() : this.video_c.codec().name().getString();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getVideoBitrate() {
        return this.video_c == null ? super.getVideoBitrate() : (int) this.video_c.bit_rate();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public double getAspectRatio() {
        if (this.video_st == null) {
            return super.getAspectRatio();
        }
        AVRational r = avformat.av_guess_sample_aspect_ratio(this.oc, this.video_st, this.picture);
        double a2 = ((double) r.num()) / ((double) r.den());
        if (a2 == 0.0d) {
            return 1.0d;
        }
        return a2;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public double getFrameRate() {
        return getVideoFrameRate();
    }

    public double getAudioFrameRate() {
        if (this.audio_st == null) {
            return 0.0d;
        }
        if (this.samples_frame == null || this.samples_frame.nb_samples() == 0) {
            try {
                grabFrame(true, false, false, false, false);
                this.frameGrabbed = true;
            } catch (Exception e) {
                return 0.0d;
            }
        }
        if (this.samples_frame != null && this.samples_frame.nb_samples() != 0) {
            return ((double) getSampleRate()) / ((double) this.samples_frame.nb_samples());
        }
        return 0.0d;
    }

    public double getVideoFrameRate() {
        if (this.video_st == null) {
            return super.getFrameRate();
        }
        AVRational r = this.video_st.avg_frame_rate();
        if (r.num() == 0 && r.den() == 0) {
            r = this.video_st.r_frame_rate();
        }
        return ((double) r.num()) / ((double) r.den());
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getAudioCodec() {
        return this.audio_c == null ? super.getAudioCodec() : this.audio_c.codec_id();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public String getAudioCodecName() {
        return this.audio_c == null ? super.getAudioCodecName() : this.audio_c.codec().name().getString();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getAudioBitrate() {
        return this.audio_c == null ? super.getAudioBitrate() : (int) this.audio_c.bit_rate();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getSampleFormat() {
        if (this.sampleMode == FrameGrabber.SampleMode.SHORT || this.sampleMode == FrameGrabber.SampleMode.FLOAT) {
            if (this.sampleFormat == -1) {
                return this.sampleMode == FrameGrabber.SampleMode.SHORT ? 1 : 3;
            }
            return this.sampleFormat;
        }
        if (this.audio_c != null) {
            return this.audio_c.sample_fmt();
        }
        return super.getSampleFormat();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getSampleRate() {
        return (this.sampleRate > 0 || this.audio_c == null) ? super.getSampleRate() : this.audio_c.sample_rate();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Map<String, String> getMetadata() {
        if (this.oc == null) {
            return super.getMetadata();
        }
        AVDictionaryEntry entry = null;
        Map<String, String> metadata = new HashMap<>();
        while (true) {
            AVDictionaryEntry aVDictionaryEntryAv_dict_get = avutil.av_dict_get(this.oc.metadata(), HttpUrl.FRAGMENT_ENCODE_SET, entry, 2);
            entry = aVDictionaryEntryAv_dict_get;
            if (aVDictionaryEntryAv_dict_get != null) {
                metadata.put(entry.key().getString(this.charset), entry.value().getString(this.charset));
            } else {
                return metadata;
            }
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Map<String, String> getVideoMetadata() {
        if (this.video_st == null) {
            return super.getVideoMetadata();
        }
        AVDictionaryEntry entry = null;
        Map<String, String> metadata = new HashMap<>();
        while (true) {
            AVDictionaryEntry aVDictionaryEntryAv_dict_get = avutil.av_dict_get(this.video_st.metadata(), HttpUrl.FRAGMENT_ENCODE_SET, entry, 2);
            entry = aVDictionaryEntryAv_dict_get;
            if (aVDictionaryEntryAv_dict_get != null) {
                metadata.put(entry.key().getString(this.charset), entry.value().getString(this.charset));
            } else {
                return metadata;
            }
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Map<String, String> getAudioMetadata() {
        if (this.audio_st == null) {
            return super.getAudioMetadata();
        }
        AVDictionaryEntry entry = null;
        Map<String, String> metadata = new HashMap<>();
        while (true) {
            AVDictionaryEntry aVDictionaryEntryAv_dict_get = avutil.av_dict_get(this.audio_st.metadata(), HttpUrl.FRAGMENT_ENCODE_SET, entry, 2);
            entry = aVDictionaryEntryAv_dict_get;
            if (aVDictionaryEntryAv_dict_get != null) {
                metadata.put(entry.key().getString(this.charset), entry.value().getString(this.charset));
            } else {
                return metadata;
            }
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public String getMetadata(String key) {
        if (this.oc == null) {
            return super.getMetadata(key);
        }
        AVDictionaryEntry entry = avutil.av_dict_get(this.oc.metadata(), key, (AVDictionaryEntry) null, 0);
        if (entry == null || entry.value() == null) {
            return null;
        }
        return entry.value().getString(this.charset);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public String getVideoMetadata(String key) {
        if (this.video_st == null) {
            return super.getVideoMetadata(key);
        }
        AVDictionaryEntry entry = avutil.av_dict_get(this.video_st.metadata(), key, (AVDictionaryEntry) null, 0);
        if (entry == null || entry.value() == null) {
            return null;
        }
        return entry.value().getString(this.charset);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public String getAudioMetadata(String key) {
        if (this.audio_st == null) {
            return super.getAudioMetadata(key);
        }
        AVDictionaryEntry entry = avutil.av_dict_get(this.audio_st.metadata(), key, (AVDictionaryEntry) null, 0);
        if (entry == null || entry.value() == null) {
            return null;
        }
        return entry.value().getString(this.charset);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Map<String, Buffer> getVideoSideData() {
        if (this.video_st == null) {
            return super.getVideoSideData();
        }
        this.videoSideData = new HashMap();
        for (int i = 0; i < this.video_st.nb_side_data(); i++) {
            AVPacketSideData sd = this.video_st.side_data().position(i);
            String key = avcodec.av_packet_side_data_name(sd.type()).getString();
            Buffer value = sd.data().capacity(sd.size()).asBuffer();
            this.videoSideData.put(key, value);
        }
        return this.videoSideData;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Buffer getVideoSideData(String key) {
        return getVideoSideData().get(key);
    }

    public double getDisplayRotation() {
        ByteBuffer b = (ByteBuffer) getVideoSideData("Display Matrix");
        if (b != null) {
            return avutil.av_display_rotation_get(new IntPointer(new BytePointer(b)));
        }
        return 0.0d;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Map<String, Buffer> getAudioSideData() {
        if (this.audio_st == null) {
            return super.getAudioSideData();
        }
        this.audioSideData = new HashMap();
        for (int i = 0; i < this.audio_st.nb_side_data(); i++) {
            AVPacketSideData sd = this.audio_st.side_data().position(i);
            String key = avcodec.av_packet_side_data_name(sd.type()).getString();
            Buffer value = sd.data().capacity(sd.size()).asBuffer();
            this.audioSideData.put(key, value);
        }
        return this.audioSideData;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Buffer getAudioSideData(String key) {
        return getAudioSideData().get(key);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void setFrameNumber(int frameNumber) throws Exception {
        if (!hasVideo()) {
            this.frameNumber = frameNumber;
        } else {
            setTimestamp(Math.round(((1000000 * ((long) frameNumber)) + 500000) / getFrameRate()));
        }
    }

    public void setVideoFrameNumber(int frameNumber) throws Exception {
        if (!hasVideo()) {
            this.frameNumber = frameNumber;
        } else {
            setVideoTimestamp(Math.round(((1000000 * ((long) frameNumber)) + 500000) / getFrameRate()));
        }
    }

    public void setAudioFrameNumber(int frameNumber) throws Exception {
        if (hasAudio()) {
            setAudioTimestamp(Math.round(((1000000 * ((long) frameNumber)) + 500000) / getAudioFrameRate()));
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void setTimestamp(long timestamp) throws Exception {
        setTimestamp(timestamp, false);
    }

    public void setTimestamp(long timestamp, boolean checkFrame) throws Exception {
        setTimestamp(timestamp, checkFrame ? EnumSet.of(Frame.Type.VIDEO, Frame.Type.AUDIO) : null);
    }

    public void setVideoTimestamp(long timestamp) throws Exception {
        setTimestamp(timestamp, EnumSet.of(Frame.Type.VIDEO));
    }

    public void setAudioTimestamp(long timestamp) throws Exception {
        setTimestamp(timestamp, EnumSet.of(Frame.Type.AUDIO));
    }

    private synchronized void setTimestamp(long timestamp, EnumSet<Frame.Type> frameTypesToSeek) throws Exception {
        Frame seekFrame;
        long initialSeekPosition;
        if (this.oc == null) {
            this.timestamp = timestamp;
            return;
        }
        long timestamp2 = (timestamp * 1000000) / 1000000;
        long ts0 = this.oc.start_time() != avutil.AV_NOPTS_VALUE ? this.oc.start_time() : 0L;
        if (frameTypesToSeek != null && ((frameTypesToSeek.contains(Frame.Type.VIDEO) || frameTypesToSeek.contains(Frame.Type.AUDIO)) && (hasVideo() || hasAudio()))) {
            if ((frameTypesToSeek.contains(Frame.Type.VIDEO) && !hasVideo()) || (frameTypesToSeek.contains(Frame.Type.AUDIO) && !hasAudio())) {
                frameTypesToSeek = EnumSet.of(Frame.Type.VIDEO, Frame.Type.AUDIO);
            }
            if (frameTypesToSeek.size() == 1) {
                if (frameTypesToSeek.contains(Frame.Type.VIDEO)) {
                    if (this.video_st != null && this.video_st.start_time() != avutil.AV_NOPTS_VALUE) {
                        AVRational time_base = this.video_st.time_base();
                        ts0 = ((1000000 * this.video_st.start_time()) * ((long) time_base.num())) / ((long) time_base.den());
                    }
                } else if (frameTypesToSeek.contains(Frame.Type.AUDIO) && this.audio_st != null && this.audio_st.start_time() != avutil.AV_NOPTS_VALUE) {
                    AVRational time_base2 = this.audio_st.time_base();
                    ts0 = ((1000000 * this.audio_st.start_time()) * ((long) time_base2.num())) / ((long) time_base2.den());
                }
            }
            long timestamp3 = timestamp2 + ts0;
            long early_ts = timestamp2 + ts0;
            long maxSeekSteps = 0;
            do {
                int ret = avformat.avformat_seek_file(this.oc, -1, 0L, early_ts, early_ts, 1);
                if (ret < 0) {
                    throw new Exception("avformat_seek_file() error " + ret + ": Could not seek file to timestamp " + timestamp3 + ".");
                }
                if (this.video_c != null) {
                    avcodec.avcodec_flush_buffers(this.video_c);
                }
                if (this.audio_c != null) {
                    avcodec.avcodec_flush_buffers(this.audio_c);
                }
                if (this.pkt.stream_index() != -1) {
                    avcodec.av_packet_unref(this.pkt);
                    this.pkt.stream_index(-1);
                }
                seekFrame = grabFrame(frameTypesToSeek.contains(Frame.Type.AUDIO), frameTypesToSeek.contains(Frame.Type.VIDEO), false, false, false);
                if (seekFrame == null) {
                    return;
                }
                initialSeekPosition = seekFrame.timestamp;
                if (early_ts == 0) {
                    break;
                }
                early_ts -= 500000;
                if (early_ts < 0) {
                    early_ts = 0;
                }
            } while (initialSeekPosition > timestamp3);
            double frameDuration = 0.0d;
            if (seekFrame.image != null && getFrameRate() > 0.0d) {
                frameDuration = 1000000.0d / getFrameRate();
            } else if (seekFrame.samples != null && this.samples_frame != null && getSampleRate() > 0) {
                frameDuration = ((double) (avutil.AV_TIME_BASE * this.samples_frame.nb_samples())) / ((double) getSampleRate());
            }
            if (frameDuration > 0.0d) {
                maxSeekSteps = 0;
                if ((timestamp3 - initialSeekPosition) + 1 > frameDuration) {
                    maxSeekSteps = (long) ((10 * (timestamp3 - initialSeekPosition)) / frameDuration);
                }
            } else if (initialSeekPosition < timestamp3) {
                maxSeekSteps = 1000;
            }
            long count = 0;
            while (count < maxSeekSteps) {
                Frame seekFrame2 = grabFrame(frameTypesToSeek.contains(Frame.Type.AUDIO), frameTypesToSeek.contains(Frame.Type.VIDEO), false, false, false);
                if (seekFrame2 == null) {
                    return;
                }
                count++;
                double ts = seekFrame2.timestamp;
                double frameDuration2 = 0.0d;
                if (seekFrame2.image != null && getFrameRate() > 0.0d) {
                    frameDuration2 = 1000000.0d / getFrameRate();
                } else if (seekFrame2.samples != null && this.samples_frame != null && getSampleRate() > 0) {
                    frameDuration2 = ((double) (avutil.AV_TIME_BASE * this.samples_frame.nb_samples())) / ((double) getSampleRate());
                }
                double delta = 0.0d;
                if (frameDuration2 > 0.0d) {
                    delta = ((ts - ts0) / frameDuration2) - Math.round((ts - ts0) / frameDuration2);
                    if (Math.abs(delta) > 0.2d) {
                        delta = 0.0d;
                    }
                }
                if ((ts - (delta * frameDuration2)) + frameDuration2 > timestamp3) {
                    break;
                }
            }
        } else {
            long timestamp4 = timestamp2 + ts0;
            int ret2 = avformat.avformat_seek_file(this.oc, -1, Long.MIN_VALUE, timestamp4, Long.MAX_VALUE, 1);
            if (ret2 < 0) {
                throw new Exception("avformat_seek_file() error " + ret2 + ": Could not seek file to timestamp " + timestamp4 + ".");
            }
            if (this.video_c != null) {
                avcodec.avcodec_flush_buffers(this.video_c);
            }
            if (this.audio_c != null) {
                avcodec.avcodec_flush_buffers(this.audio_c);
            }
            if (this.pkt.stream_index() != -1) {
                avcodec.av_packet_unref(this.pkt);
                this.pkt.stream_index(-1);
            }
            int count2 = 0;
            while (this.timestamp > timestamp4 + 1 && grabFrame(true, true, false, false) != null) {
                int i = count2;
                count2++;
                if (i >= 1000) {
                    break;
                }
            }
            int count3 = 0;
            while (this.timestamp < timestamp4 - 1 && grabFrame(true, true, false, false) != null) {
                int i2 = count3;
                count3++;
                if (i2 >= 1000) {
                    break;
                }
            }
        }
        this.frameGrabbed = true;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getLengthInFrames() {
        return getLengthInVideoFrames();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public long getLengthInTime() {
        return (this.oc.duration() * 1000000) / 1000000;
    }

    public int getLengthInVideoFrames() {
        return (int) Math.round((getLengthInTime() * getFrameRate()) / 1000000.0d);
    }

    public int getLengthInAudioFrames() {
        double afr = getAudioFrameRate();
        if (afr > 0.0d) {
            return (int) ((getLengthInTime() * afr) / 1000000.0d);
        }
        return 0;
    }

    public AVFormatContext getFormatContext() {
        return this.oc;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void start() throws Exception {
        start(true);
    }

    public void start(boolean findStreamInfo) throws Exception {
        synchronized (avcodec.class) {
            startUnsafe(findStreamInfo);
        }
    }

    public void startUnsafe() throws Exception {
        startUnsafe(true);
    }

    public synchronized void startUnsafe(boolean findStreamInfo) throws Exception {
        int ret;
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (this.oc != null && !this.oc.isNull()) {
                throw new Exception("start() has already been called: Call stop() before calling start() again.");
            }
            this.img_convert_ctx = null;
            this.oc = new AVFormatContext((Pointer) null);
            this.video_c = null;
            this.audio_c = null;
            this.plane_ptr = (PointerPointer) new PointerPointer(8L).retainReference();
            this.plane_ptr2 = (PointerPointer) new PointerPointer(8L).retainReference();
            this.pkt = (AVPacket) new AVPacket().retainReference();
            this.frameGrabbed = false;
            this.frame = new Frame();
            this.timestamp = 0L;
            this.frameNumber = 0;
            this.default_layout = (AVChannelLayout) new AVChannelLayout().retainReference();
            this.pkt.stream_index(-1);
            AVInputFormat f = null;
            if (this.format != null && this.format.length() > 0) {
                AVInputFormat aVInputFormatAv_find_input_format = avformat.av_find_input_format(this.format);
                f = aVInputFormatAv_find_input_format;
                if (aVInputFormatAv_find_input_format == null) {
                    throw new Exception("av_find_input_format() error: Could not find input format \"" + this.format + "\".");
                }
            }
            AVDictionary options = new AVDictionary(null);
            if (this.frameRate > 0.0d) {
                AVRational r = avutil.av_d2q(this.frameRate, 1001000);
                avutil.av_dict_set(options, "framerate", r.num() + "/" + r.den(), 0);
            }
            if (this.pixelFormat >= 0) {
                avutil.av_dict_set(options, "pixel_format", avutil.av_get_pix_fmt_name(this.pixelFormat).getString(), 0);
            } else if (this.imageMode != FrameGrabber.ImageMode.RAW) {
                avutil.av_dict_set(options, "pixel_format", this.imageMode == FrameGrabber.ImageMode.COLOR ? "bgr24" : "gray8", 0);
            }
            if (this.imageWidth > 0 && this.imageHeight > 0) {
                avutil.av_dict_set(options, "video_size", this.imageWidth + "x" + this.imageHeight, 0);
            }
            if (this.sampleRate > 0) {
                avutil.av_dict_set(options, "sample_rate", HttpUrl.FRAGMENT_ENCODE_SET + this.sampleRate, 0);
            }
            if (this.audioChannels > 0) {
                avutil.av_dict_set(options, "channels", HttpUrl.FRAGMENT_ENCODE_SET + this.audioChannels, 0);
            }
            for (Map.Entry<String, String> e : this.options.entrySet()) {
                avutil.av_dict_set(options, e.getKey(), e.getValue(), 0);
            }
            if (this.inputStream != null) {
                if (!this.inputStream.markSupported()) {
                    this.inputStream = new BufferedInputStream(this.inputStream);
                }
                this.inputStream.mark(this.maximumSize);
                this.oc = avformat.avformat_alloc_context();
                this.avio = avformat.avio_alloc_context(new BytePointer(avutil.av_malloc(avutil.AV_CH_TOP_FRONT_LEFT)), 4096, 0, this.oc, readCallback, (Write_packet_Pointer_BytePointer_int) null, this.maximumSize > 0 ? seekCallback : null);
                this.oc.pb(this.avio);
                this.filename = this.inputStream.toString();
                inputStreams.put(this.oc, this.inputStream);
            }
            if (avformat.avformat_open_input(this.oc, this.filename, f, options) < 0) {
                avutil.av_dict_set(options, "pixel_format", (String) null, 0);
                int ret2 = avformat.avformat_open_input(this.oc, this.filename, f, options);
                if (ret2 < 0) {
                    throw new Exception("avformat_open_input() error " + ret2 + ": Could not open input \"" + this.filename + "\". (Has setFormat() been called?)");
                }
            }
            FFmpegLogCallback.logRejectedOptions(options, "avformat_open_input");
            avutil.av_dict_free(options);
            this.oc.max_delay(this.maxDelay);
            if (findStreamInfo && (ret = avformat.avformat_find_stream_info(this.oc, (PointerPointer) null)) < 0) {
                throw new Exception("avformat_find_stream_info() error " + ret + ": Could not find stream information.");
            }
            if (avutil.av_log_get_level() >= 32) {
                avformat.av_dump_format(this.oc, 0, this.filename, 0);
            }
            int nb_streams = this.oc.nb_streams();
            for (int i = 0; i < nb_streams; i++) {
                AVStream st = this.oc.streams(i);
                AVCodecParameters par = st.codecpar();
                if (this.videoStream < 0 && par.codec_type() == 0 && st.disposition() == this.videoDisposition) {
                    this.videoStream = i;
                } else if (this.audioStream < 0 && par.codec_type() == 1 && st.disposition() == this.audioDisposition) {
                    this.audioStream = i;
                }
            }
            this.audio_st = null;
            this.video_st = null;
            AVCodecParameters video_par = null;
            AVCodecParameters audio_par = null;
            this.streams = new int[nb_streams];
            for (int i2 = 0; i2 < nb_streams; i2++) {
                AVStream st2 = this.oc.streams(i2);
                AVCodecParameters par2 = st2.codecpar();
                this.streams[i2] = par2.codec_type();
                if (this.video_st == null && par2.codec_type() == 0 && par2.codec_id() != 0 && (this.videoStream < 0 || this.videoStream == i2)) {
                    this.video_st = st2;
                    video_par = par2;
                    this.videoStream = i2;
                } else if (this.audio_st == null && par2.codec_type() == 1 && par2.codec_id() != 0 && (this.audioStream < 0 || this.audioStream == i2)) {
                    this.audio_st = st2;
                    audio_par = par2;
                    this.audioStream = i2;
                }
            }
            if (this.video_st == null && this.audio_st == null) {
                throw new Exception("Did not find a video or audio stream inside \"" + this.filename + "\" for videoStream == " + this.videoStream + " and audioStream == " + this.audioStream + ".");
            }
            if (this.video_st != null) {
                AVCodec codec = avcodec.avcodec_find_decoder_by_name(this.videoCodecName);
                if (codec == null) {
                    codec = avcodec.avcodec_find_decoder(video_par.codec_id());
                }
                if (codec == null) {
                    throw new Exception("avcodec_find_decoder() error: Unsupported video format or codec not found: " + video_par.codec_id() + ".");
                }
                AVCodecContext aVCodecContextAvcodec_alloc_context3 = avcodec.avcodec_alloc_context3(codec);
                this.video_c = aVCodecContextAvcodec_alloc_context3;
                if (aVCodecContextAvcodec_alloc_context3 == null) {
                    throw new Exception("avcodec_alloc_context3() error: Could not allocate video decoding context.");
                }
                int ret3 = avcodec.avcodec_parameters_to_context(this.video_c, this.video_st.codecpar());
                if (ret3 < 0) {
                    releaseUnsafe();
                    throw new Exception("avcodec_parameters_to_context() error " + ret3 + ": Could not copy the video stream parameters.");
                }
                AVDictionary options2 = new AVDictionary(null);
                for (Map.Entry<String, String> e2 : this.videoOptions.entrySet()) {
                    avutil.av_dict_set(options2, e2.getKey(), e2.getValue(), 0);
                }
                this.video_c.thread_count(0);
                int ret4 = avcodec.avcodec_open2(this.video_c, codec, options2);
                if (ret4 < 0) {
                    throw new Exception("avcodec_open2() error " + ret4 + ": Could not open video codec.");
                }
                FFmpegLogCallback.logRejectedOptions(options2, "avcodec_open2");
                avutil.av_dict_free(options2);
                if (this.video_c.time_base().num() > 1000 && this.video_c.time_base().den() == 1) {
                    this.video_c.time_base().den(1000);
                }
                AVFrame aVFrameAv_frame_alloc = avutil.av_frame_alloc();
                this.picture = aVFrameAv_frame_alloc;
                if (aVFrameAv_frame_alloc == null) {
                    throw new Exception("av_frame_alloc() error: Could not allocate raw picture frame.");
                }
                AVFrame aVFrameAv_frame_alloc2 = avutil.av_frame_alloc();
                this.picture_rgb = aVFrameAv_frame_alloc2;
                if (aVFrameAv_frame_alloc2 == null) {
                    throw new Exception("av_frame_alloc() error: Could not allocate RGB picture frame.");
                }
                initPictureRGB();
            }
            if (this.audio_st != null) {
                AVCodec codec2 = avcodec.avcodec_find_decoder_by_name(this.audioCodecName);
                if (codec2 == null) {
                    codec2 = avcodec.avcodec_find_decoder(audio_par.codec_id());
                }
                if (codec2 == null) {
                    throw new Exception("avcodec_find_decoder() error: Unsupported audio format or codec not found: " + audio_par.codec_id() + ".");
                }
                AVCodecContext aVCodecContextAvcodec_alloc_context4 = avcodec.avcodec_alloc_context3(codec2);
                this.audio_c = aVCodecContextAvcodec_alloc_context4;
                if (aVCodecContextAvcodec_alloc_context4 == null) {
                    throw new Exception("avcodec_alloc_context3() error: Could not allocate audio decoding context.");
                }
                int ret5 = avcodec.avcodec_parameters_to_context(this.audio_c, this.audio_st.codecpar());
                if (ret5 < 0) {
                    releaseUnsafe();
                    throw new Exception("avcodec_parameters_to_context() error " + ret5 + ": Could not copy the audio stream parameters.");
                }
                AVDictionary options3 = new AVDictionary(null);
                for (Map.Entry<String, String> e3 : this.audioOptions.entrySet()) {
                    avutil.av_dict_set(options3, e3.getKey(), e3.getValue(), 0);
                }
                this.audio_c.thread_count(0);
                int ret6 = avcodec.avcodec_open2(this.audio_c, codec2, options3);
                if (ret6 < 0) {
                    throw new Exception("avcodec_open2() error " + ret6 + ": Could not open audio codec.");
                }
                FFmpegLogCallback.logRejectedOptions(options3, "avcodec_open2");
                avutil.av_dict_free(options3);
                AVFrame aVFrameAv_frame_alloc3 = avutil.av_frame_alloc();
                this.samples_frame = aVFrameAv_frame_alloc3;
                if (aVFrameAv_frame_alloc3 == null) {
                    throw new Exception("av_frame_alloc() error: Could not allocate audio frame.");
                }
                this.samples_ptr = new BytePointer[]{null};
                this.samples_buf = new Buffer[]{null};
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

    private void initPictureRGB() {
        int width = this.imageWidth > 0 ? this.imageWidth : this.video_c.width();
        int height = this.imageHeight > 0 ? this.imageHeight : this.video_c.height();
        switch (this.imageMode) {
            case COLOR:
            case GRAY:
                if (this.image_ptr != null) {
                    this.image_buf = null;
                    BytePointer[] temp = this.image_ptr;
                    this.image_ptr = null;
                    avutil.av_free(temp[0]);
                }
                int fmt = getPixelFormat();
                int stride = width;
                int i = 1;
                while (true) {
                    int i2 = i;
                    if (i2 <= 64) {
                        stride = (width + (i2 - 1)) & ((i2 - 1) ^ (-1));
                        avutil.av_image_fill_linesizes(this.picture_rgb.linesize(), fmt, stride);
                        if ((this.picture_rgb.linesize(0) & (64 - 1)) != 0) {
                            i = i2 + i2;
                        }
                    }
                }
                int size = avutil.av_image_get_buffer_size(fmt, stride, height, 1);
                this.image_ptr = new BytePointer[]{new BytePointer(avutil.av_malloc(size)).capacity(size)};
                this.image_buf = new Buffer[]{this.image_ptr[0].asBuffer()};
                avutil.av_image_fill_arrays(new PointerPointer(this.picture_rgb), this.picture_rgb.linesize(), this.image_ptr[0], fmt, stride, height, 1);
                this.picture_rgb.format(fmt);
                this.picture_rgb.width(width);
                this.picture_rgb.height(height);
                return;
            case RAW:
                this.image_ptr = new BytePointer[]{null};
                this.image_buf = new Buffer[]{null};
                return;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                return;
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws Exception {
        release();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public synchronized void trigger() throws Exception {
        if (this.oc == null || this.oc.isNull()) {
            throw new Exception("Could not trigger: No AVFormatContext. (Has start() been called?)");
        }
        if (this.pkt.stream_index() != -1) {
            avcodec.av_packet_unref(this.pkt);
            this.pkt.stream_index(-1);
        }
        for (int i = 0; i < this.numBuffers + 1 && avformat.av_read_frame(this.oc, this.pkt) >= 0; i++) {
            avcodec.av_packet_unref(this.pkt);
        }
    }

    private void processImage() throws Exception {
        this.frame.imageWidth = this.imageWidth > 0 ? this.imageWidth : this.video_c.width();
        this.frame.imageHeight = this.imageHeight > 0 ? this.imageHeight : this.video_c.height();
        this.frame.imageDepth = 8;
        switch (this.imageMode) {
            case COLOR:
            case GRAY:
                if (this.deinterlace) {
                    throw new Exception("Cannot deinterlace: Functionality moved to FFmpegFrameFilter.");
                }
                if (this.frame.imageWidth != this.picture_rgb.width() || this.frame.imageHeight != this.picture_rgb.height()) {
                    initPictureRGB();
                }
                avutil.av_frame_copy_props(this.picture_rgb, this.picture);
                this.img_convert_ctx = swscale.sws_getCachedContext(this.img_convert_ctx, this.video_c.width(), this.video_c.height(), this.video_c.pix_fmt(), this.frame.imageWidth, this.frame.imageHeight, getPixelFormat(), this.imageScalingFlags != 0 ? this.imageScalingFlags : 2, (SwsFilter) null, (SwsFilter) null, (DoublePointer) null);
                if (this.img_convert_ctx == null) {
                    throw new Exception("sws_getCachedContext() error: Cannot initialize the conversion context.");
                }
                swscale.sws_scale(this.img_convert_ctx, new PointerPointer(this.picture), this.picture.linesize(), 0, this.video_c.height(), new PointerPointer(this.picture_rgb), this.picture_rgb.linesize());
                this.frame.imageStride = this.picture_rgb.linesize(0);
                this.frame.image = this.image_buf;
                this.frame.opaque = this.picture_rgb;
                break;
                break;
            case RAW:
                this.frame.imageStride = this.picture.linesize(0);
                BytePointer ptr = this.picture.data(0);
                if (ptr != null && !ptr.equals(this.image_ptr[0])) {
                    this.image_ptr[0] = ptr.capacity(this.frame.imageHeight * this.frame.imageStride);
                    this.image_buf[0] = ptr.asBuffer();
                }
                this.frame.image = this.image_buf;
                this.frame.opaque = this.picture;
                break;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
        }
        this.frame.image[0].limit(this.frame.imageHeight * this.frame.imageStride);
        this.frame.imageChannels = this.frame.imageStride / this.frame.imageWidth;
    }

    private void processSamples() throws Exception {
        int sample_format = this.samples_frame.format();
        int planes = avutil.av_sample_fmt_is_planar(sample_format) != 0 ? this.samples_frame.ch_layout().nb_channels() : 1;
        int data_size = avutil.av_samples_get_buffer_size((IntPointer) null, this.audio_c.ch_layout().nb_channels(), this.samples_frame.nb_samples(), this.audio_c.sample_fmt(), 1) / planes;
        if (this.samples_buf == null || this.samples_buf.length != planes) {
            this.samples_ptr = new BytePointer[planes];
            this.samples_buf = new Buffer[planes];
        }
        this.frame.sampleRate = this.audio_c.sample_rate();
        this.frame.audioChannels = this.audio_c.ch_layout().nb_channels();
        this.frame.samples = this.samples_buf;
        this.frame.opaque = this.samples_frame;
        int sample_size = data_size / avutil.av_get_bytes_per_sample(sample_format);
        for (int i = 0; i < planes; i++) {
            BytePointer p = this.samples_frame.data(i);
            if (!p.equals(this.samples_ptr[i]) || this.samples_ptr[i].capacity() < data_size) {
                this.samples_ptr[i] = p.capacity(data_size);
                ByteBuffer b = p.asBuffer();
                switch (sample_format) {
                    case 0:
                    case 5:
                        this.samples_buf[i] = b;
                        break;
                    case 1:
                    case 6:
                        this.samples_buf[i] = b.asShortBuffer();
                        break;
                    case 2:
                    case 7:
                        this.samples_buf[i] = b.asIntBuffer();
                        break;
                    case 3:
                    case 8:
                        this.samples_buf[i] = b.asFloatBuffer();
                        break;
                    case 4:
                    case 9:
                        this.samples_buf[i] = b.asDoubleBuffer();
                        break;
                    default:
                        if (!$assertionsDisabled) {
                            throw new AssertionError();
                        }
                        break;
                        break;
                }
            }
            this.samples_buf[i].position(0).limit(sample_size);
        }
        if (this.audio_c.ch_layout().nb_channels() != getAudioChannels() || this.audio_c.sample_fmt() != getSampleFormat() || this.audio_c.sample_rate() != getSampleRate()) {
            if (this.samples_convert_ctx == null || this.samples_channels != getAudioChannels() || this.samples_format != getSampleFormat() || this.samples_rate != getSampleRate()) {
                if (this.samples_convert_ctx == null) {
                    this.samples_convert_ctx = (SwrContext) new SwrContext().retainReference();
                }
                avutil.av_channel_layout_default(this.default_layout, getAudioChannels());
                int ret = swresample.swr_alloc_set_opts2(this.samples_convert_ctx, this.default_layout, getSampleFormat(), getSampleRate(), this.audio_c.ch_layout(), this.audio_c.sample_fmt(), this.audio_c.sample_rate(), 0, (Pointer) null);
                if (ret < 0) {
                    throw new Exception("swr_alloc_set_opts2() error " + ret + ": Cannot allocate the conversion context.");
                }
                int ret2 = swresample.swr_init(this.samples_convert_ctx);
                if (ret2 < 0) {
                    throw new Exception("swr_init() error " + ret2 + ": Cannot initialize the conversion context.");
                }
                this.samples_channels = getAudioChannels();
                this.samples_format = getSampleFormat();
                this.samples_rate = getSampleRate();
            }
            int sample_size_in = this.samples_frame.nb_samples();
            int planes_out = avutil.av_sample_fmt_is_planar(this.samples_format) != 0 ? this.samples_frame.ch_layout().nb_channels() : 1;
            int sample_size_out = swresample.swr_get_out_samples(this.samples_convert_ctx, sample_size_in);
            int sample_bytes_out = avutil.av_get_bytes_per_sample(this.samples_format);
            int buffer_size_out = sample_size_out * sample_bytes_out * (planes_out > 1 ? 1 : this.samples_channels);
            if (this.samples_buf_out == null || this.samples_buf.length != planes_out || this.samples_ptr_out[0].capacity() < buffer_size_out) {
                for (int i2 = 0; this.samples_ptr_out != null && i2 < this.samples_ptr_out.length; i2++) {
                    avutil.av_free(this.samples_ptr_out[i2].position(0L));
                }
                this.samples_ptr_out = new BytePointer[planes_out];
                this.samples_buf_out = new Buffer[planes_out];
                for (int i3 = 0; i3 < planes_out; i3++) {
                    this.samples_ptr_out[i3] = new BytePointer(avutil.av_malloc(buffer_size_out)).capacity(buffer_size_out);
                    ByteBuffer b2 = this.samples_ptr_out[i3].asBuffer();
                    switch (this.samples_format) {
                        case 0:
                        case 5:
                            this.samples_buf_out[i3] = b2;
                            break;
                        case 1:
                        case 6:
                            this.samples_buf_out[i3] = b2.asShortBuffer();
                            break;
                        case 2:
                        case 7:
                            this.samples_buf_out[i3] = b2.asIntBuffer();
                            break;
                        case 3:
                        case 8:
                            this.samples_buf_out[i3] = b2.asFloatBuffer();
                            break;
                        case 4:
                        case 9:
                            this.samples_buf_out[i3] = b2.asDoubleBuffer();
                            break;
                        default:
                            if (!$assertionsDisabled) {
                                throw new AssertionError();
                            }
                            break;
                            break;
                    }
                }
            }
            this.frame.sampleRate = this.samples_rate;
            this.frame.audioChannels = this.samples_channels;
            this.frame.samples = this.samples_buf_out;
            int ret3 = swresample.swr_convert(this.samples_convert_ctx, this.plane_ptr.put(this.samples_ptr_out), sample_size_out, this.plane_ptr2.put(this.samples_ptr), sample_size_in);
            if (ret3 < 0) {
                throw new Exception("swr_convert() error " + ret3 + ": Cannot convert audio samples.");
            }
            for (int i4 = 0; i4 < planes_out; i4++) {
                this.samples_ptr_out[i4].position(0L).limit(ret3 * (planes_out > 1 ? 1 : this.samples_channels));
                this.samples_buf_out[i4].position(0).limit(ret3 * (planes_out > 1 ? 1 : this.samples_channels));
            }
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws Exception {
        return grabFrame(true, true, true, false, true);
    }

    public Frame grabImage() throws Exception {
        return grabFrame(false, true, true, false, false);
    }

    public Frame grabSamples() throws Exception {
        return grabFrame(true, false, true, false, false);
    }

    public Frame grabKeyFrame() throws Exception {
        return grabFrame(false, true, true, true, false);
    }

    public Frame grabFrame(boolean doAudio, boolean doVideo, boolean doProcessing, boolean keyFrames) throws Exception {
        return grabFrame(doAudio, doVideo, doProcessing, keyFrames, true);
    }

    public synchronized Frame grabFrame(boolean doAudio, boolean doVideo, boolean doProcessing, boolean keyFrames, boolean doData) throws Exception {
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (this.oc == null || this.oc.isNull()) {
                throw new Exception("Could not grab: No AVFormatContext. (Has start() been called?)");
            }
            if ((!doVideo || this.video_st == null) && ((!doAudio || this.audio_st == null) && !doData)) {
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
                return null;
            }
            if (!this.started) {
                throw new Exception("start() was not called successfully!");
            }
            boolean videoFrameGrabbed = this.frameGrabbed && this.frame.image != null;
            boolean audioFrameGrabbed = this.frameGrabbed && this.frame.samples != null;
            boolean dataFrameGrabbed = this.frameGrabbed && this.frame.data != null;
            this.frameGrabbed = false;
            if (doVideo && videoFrameGrabbed) {
                if (doProcessing) {
                    processImage();
                }
                this.frame.keyFrame = this.picture.key_frame() != 0;
                Frame frame = this.frame;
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
                return frame;
            }
            if (doAudio && audioFrameGrabbed) {
                if (doProcessing) {
                    processSamples();
                }
                this.frame.keyFrame = this.samples_frame.key_frame() != 0;
                Frame frame2 = this.frame;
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
                return frame2;
            }
            if (doData && dataFrameGrabbed) {
                Frame frame3 = this.frame;
                if (scope != null) {
                    if (0 != 0) {
                        try {
                            scope.close();
                        } catch (Throwable th5) {
                            th.addSuppressed(th5);
                        }
                    } else {
                        scope.close();
                    }
                }
                return frame3;
            }
            this.frame.keyFrame = false;
            this.frame.imageWidth = 0;
            this.frame.imageHeight = 0;
            this.frame.imageDepth = 0;
            this.frame.imageChannels = 0;
            this.frame.imageStride = 0;
            this.frame.image = null;
            this.frame.sampleRate = 0;
            this.frame.audioChannels = 0;
            this.frame.samples = null;
            this.frame.data = null;
            this.frame.opaque = null;
            this.frame.type = null;
            boolean done = false;
            boolean readPacket = this.pkt.stream_index() == -1;
            while (!done) {
                if (readPacket) {
                    if (this.pkt.stream_index() != -1) {
                        avcodec.av_packet_unref(this.pkt);
                        this.pkt.stream_index(-1);
                    }
                    int ret = avformat.av_read_frame(this.oc, this.pkt);
                    if (ret < 0) {
                        if (ret == avutil.AVERROR_EAGAIN()) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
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
                                return null;
                            }
                        } else {
                            if ((!doVideo || this.video_st == null) && (!doAudio || this.audio_st == null)) {
                                this.pkt.stream_index(-1);
                                if (scope != null) {
                                    if (0 != 0) {
                                        try {
                                            scope.close();
                                        } catch (Throwable th7) {
                                            th.addSuppressed(th7);
                                        }
                                    } else {
                                        scope.close();
                                    }
                                }
                                return null;
                            }
                            this.pkt.stream_index((!doVideo || this.video_st == null) ? this.audio_st.index() : this.video_st.index());
                            this.pkt.flags(1);
                            this.pkt.data(null);
                            this.pkt.size(0);
                        }
                    }
                }
                this.frame.streamIndex = this.pkt.stream_index();
                if (doVideo && this.video_st != null && this.frame.streamIndex == this.video_st.index() && (!keyFrames || this.pkt.flags() == 1)) {
                    if (readPacket) {
                        int ret2 = avcodec.avcodec_send_packet(this.video_c, this.pkt);
                        if (this.pkt.data() == null && this.pkt.size() == 0) {
                            this.pkt.stream_index(-1);
                        }
                        if (ret2 == avutil.AVERROR_EAGAIN() || ret2 == avutil.AVERROR_EOF() || ret2 < 0) {
                        }
                    }
                    while (!done) {
                        int ret3 = avcodec.avcodec_receive_frame(this.video_c, this.picture);
                        if (ret3 == avutil.AVERROR_EAGAIN() || ret3 == avutil.AVERROR_EOF()) {
                            if (this.pkt.data() == null && this.pkt.size() == 0) {
                                this.pkt.stream_index(-1);
                                doVideo = false;
                                if (!doAudio) {
                                    if (scope != null) {
                                        if (0 != 0) {
                                            try {
                                                scope.close();
                                            } catch (Throwable th8) {
                                                th.addSuppressed(th8);
                                            }
                                        } else {
                                            scope.close();
                                        }
                                    }
                                    return null;
                                }
                                readPacket = false;
                            } else {
                                readPacket = true;
                            }
                        } else if (ret3 < 0) {
                            readPacket = true;
                        } else if (!keyFrames || this.picture.pict_type() == 1) {
                            long pts = this.picture.best_effort_timestamp();
                            AVRational time_base = this.video_st.time_base();
                            this.timestamp = ((1000000 * pts) * ((long) time_base.num())) / ((long) time_base.den());
                            long ts0 = this.oc.start_time() != avutil.AV_NOPTS_VALUE ? this.oc.start_time() : 0L;
                            this.frameNumber = (int) Math.round(((this.timestamp - ts0) * getFrameRate()) / 1000000.0d);
                            this.frame.image = this.image_buf;
                            if (doProcessing) {
                                processImage();
                            }
                            done = true;
                            this.frame.timestamp = this.timestamp;
                            this.frame.keyFrame = this.picture.key_frame() != 0;
                            this.frame.pictType = (char) avutil.av_get_picture_type_char(this.picture.pict_type());
                            this.frame.type = Frame.Type.VIDEO;
                        }
                    }
                } else if (!doAudio || this.audio_st == null || this.frame.streamIndex != this.audio_st.index()) {
                    if (readPacket && doData && this.frame.streamIndex > -1 && this.frame.streamIndex < this.streams.length && this.streams[this.frame.streamIndex] != 0 && this.streams[this.frame.streamIndex] != 1) {
                        this.frame.data = this.pkt.data().position(0L).capacity(this.pkt.size()).asByteBuffer();
                        this.frame.opaque = this.pkt;
                        done = true;
                        switch (this.streams[this.frame.streamIndex]) {
                            case 2:
                                this.frame.type = Frame.Type.DATA;
                                break;
                            case 3:
                                this.frame.type = Frame.Type.SUBTITLE;
                                break;
                            case 4:
                                this.frame.type = Frame.Type.ATTACHMENT;
                                break;
                            default:
                                this.frame.type = null;
                                break;
                        }
                    } else {
                        readPacket = true;
                    }
                } else {
                    if (!readPacket || avcodec.avcodec_send_packet(this.audio_c, this.pkt) < 0) {
                    }
                    while (!done) {
                        int ret4 = avcodec.avcodec_receive_frame(this.audio_c, this.samples_frame);
                        if (ret4 == avutil.AVERROR_EAGAIN() || ret4 == avutil.AVERROR_EOF()) {
                            if (this.pkt.data() == null && this.pkt.size() == 0) {
                                this.pkt.stream_index(-1);
                                if (scope != null) {
                                    if (0 != 0) {
                                        try {
                                            scope.close();
                                        } catch (Throwable th9) {
                                            th.addSuppressed(th9);
                                        }
                                    } else {
                                        scope.close();
                                    }
                                }
                                return null;
                            }
                            readPacket = true;
                        } else if (ret4 < 0) {
                            readPacket = true;
                        } else {
                            long pts2 = this.samples_frame.best_effort_timestamp();
                            AVRational time_base2 = this.audio_st.time_base();
                            this.timestamp = ((1000000 * pts2) * ((long) time_base2.num())) / ((long) time_base2.den());
                            this.frame.samples = this.samples_buf;
                            if (doProcessing) {
                                processSamples();
                            }
                            done = true;
                            this.frame.timestamp = this.timestamp;
                            this.frame.keyFrame = this.samples_frame.key_frame() != 0;
                            this.frame.type = Frame.Type.AUDIO;
                        }
                    }
                }
            }
            Frame frame4 = this.frame;
            if (scope != null) {
                if (0 != 0) {
                    try {
                        scope.close();
                    } catch (Throwable th10) {
                        th.addSuppressed(th10);
                    }
                } else {
                    scope.close();
                }
            }
            return frame4;
        } catch (Throwable th11) {
            if (scope != null) {
                if (0 != 0) {
                    try {
                        scope.close();
                    } catch (Throwable th12) {
                        th.addSuppressed(th12);
                    }
                } else {
                    scope.close();
                }
            }
            throw th11;
        }
    }

    public synchronized AVPacket grabPacket() throws Exception {
        if (this.oc == null || this.oc.isNull()) {
            throw new Exception("Could not grab: No AVFormatContext. (Has start() been called?)");
        }
        if (!this.started) {
            throw new Exception("start() was not called successfully!");
        }
        if (avformat.av_read_frame(this.oc, this.pkt) < 0) {
            return null;
        }
        return this.pkt;
    }
}
