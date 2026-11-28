package org.bytedeco.javacv;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Locale;
import org.bytedeco.ffmpeg.avfilter.AVFilter;
import org.bytedeco.ffmpeg.avfilter.AVFilterContext;
import org.bytedeco.ffmpeg.avfilter.AVFilterGraph;
import org.bytedeco.ffmpeg.avfilter.AVFilterInOut;
import org.bytedeco.ffmpeg.avutil.AVChannelLayout;
import org.bytedeco.ffmpeg.avutil.AVFrame;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.ffmpeg.global.avfilter;
import org.bytedeco.ffmpeg.global.avformat;
import org.bytedeco.ffmpeg.global.avutil;
import org.bytedeco.ffmpeg.global.postproc;
import org.bytedeco.ffmpeg.global.swresample;
import org.bytedeco.ffmpeg.global.swscale;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.PointerScope;
import org.bytedeco.javacpp.ShortPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameFilter.class */
public class FFmpegFrameFilter extends FrameFilter {
    private static Exception loadingException;
    AVFilterContext buffersink_ctx;
    AVFilterContext[] buffersrc_ctx;
    AVFilterContext[] setpts_ctx;
    AVFilterGraph filter_graph;
    AVRational time_base;
    AVFilterContext abuffersink_ctx;
    AVFilterContext[] abuffersrc_ctx;
    AVFilterContext[] asetpts_ctx;
    AVFilterGraph afilter_graph;
    AVRational atime_base;
    AVFrame image_frame;
    AVFrame samples_frame;
    AVFrame filt_frame;
    BytePointer[] image_ptr;
    BytePointer[] image_ptr2;
    BytePointer[] samples_ptr;
    Buffer[] image_buf;
    Buffer[] image_buf2;
    Buffer[] samples_buf;
    Frame frame;
    Frame inframe;
    AVChannelLayout default_layout;
    private volatile boolean started;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !FFmpegFrameFilter.class.desiredAssertionStatus();
        loadingException = null;
        try {
            tryLoad();
        } catch (Exception e) {
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegFrameFilter$Exception.class */
    public static class Exception extends FrameFilter.Exception {
        public Exception(String message) {
            super(message + " (For more details, make sure FFmpegLogCallback.set() has been called.)");
        }

        public Exception(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static void tryLoad() throws Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            Loader.load(avutil.class);
            Loader.load(avcodec.class);
            Loader.load(avformat.class);
            Loader.load(postproc.class);
            Loader.load(swresample.class);
            Loader.load(swscale.class);
            Loader.load(avfilter.class);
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

    public FFmpegFrameFilter(String videoFilters, String audioFilters, int imageWidth, int imageHeight, int audioChannels) {
        this.started = false;
        this.filters = videoFilters;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        this.pixelFormat = 3;
        this.frameRate = 30.0d;
        this.aspectRatio = 0.0d;
        this.videoInputs = 1;
        this.afilters = audioFilters;
        this.audioChannels = audioChannels;
        this.sampleFormat = 1;
        this.sampleRate = 44100;
        this.audioInputs = 1;
    }

    public FFmpegFrameFilter(String filters, int imageWidth, int imageHeight) {
        this(filters, null, imageWidth, imageHeight, 0);
    }

    public FFmpegFrameFilter(String afilters, int audioChannels) {
        this(null, afilters, 0, 0, audioChannels);
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public void release() throws Exception {
        synchronized (avfilter.class) {
            releaseUnsafe();
        }
    }

    public synchronized void releaseUnsafe() throws Exception {
        this.started = false;
        if (this.default_layout != null) {
            this.default_layout.releaseReference();
            this.default_layout = null;
        }
        if (this.image_ptr2 != null) {
            for (int i = 0; i < this.image_ptr2.length; i++) {
                avutil.av_free(this.image_ptr2[i]);
            }
            this.image_ptr2 = null;
        }
        if (this.filter_graph != null) {
            avfilter.avfilter_graph_free(this.filter_graph);
            this.buffersink_ctx.releaseReference();
            for (int i2 = 0; i2 < this.buffersrc_ctx.length; i2++) {
                this.buffersrc_ctx[i2].releaseReference();
                this.setpts_ctx[i2].releaseReference();
            }
            this.time_base.releaseReference();
            this.buffersink_ctx = null;
            this.buffersrc_ctx = null;
            this.setpts_ctx = null;
            this.filter_graph = null;
            this.time_base = null;
        }
        if (this.afilter_graph != null) {
            avfilter.avfilter_graph_free(this.afilter_graph);
            this.abuffersink_ctx.releaseReference();
            for (int i3 = 0; i3 < this.abuffersrc_ctx.length; i3++) {
                this.abuffersrc_ctx[i3].releaseReference();
                this.asetpts_ctx[i3].releaseReference();
            }
            this.atime_base.releaseReference();
            this.abuffersink_ctx = null;
            this.abuffersrc_ctx = null;
            this.asetpts_ctx = null;
            this.afilter_graph = null;
            this.atime_base = null;
        }
        if (this.image_frame != null) {
            avutil.av_frame_free(this.image_frame);
            this.image_frame = null;
        }
        if (this.samples_frame != null) {
            avutil.av_frame_free(this.samples_frame);
            this.samples_frame = null;
        }
        if (this.filt_frame != null) {
            avutil.av_frame_free(this.filt_frame);
            this.filt_frame = null;
        }
        this.frame = null;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public int getImageWidth() {
        return this.buffersink_ctx != null ? avfilter.av_buffersink_get_w(this.buffersink_ctx) : super.getImageWidth();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public int getImageHeight() {
        return this.buffersink_ctx != null ? avfilter.av_buffersink_get_h(this.buffersink_ctx) : super.getImageHeight();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public int getPixelFormat() {
        return this.buffersink_ctx != null ? avfilter.av_buffersink_get_format(this.buffersink_ctx) : super.getPixelFormat();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public double getFrameRate() {
        if (this.buffersink_ctx != null) {
            AVRational r = avfilter.av_buffersink_get_frame_rate(this.buffersink_ctx);
            if (r.num() == 0 && r.den() == 0) {
                AVRational r2 = avfilter.av_buffersink_get_time_base(this.buffersink_ctx);
                return ((double) r2.den()) / ((double) r2.num());
            }
            return ((double) r.num()) / ((double) r.den());
        }
        return super.getFrameRate();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public double getAspectRatio() {
        if (this.buffersink_ctx != null) {
            AVRational r = avfilter.av_buffersink_get_sample_aspect_ratio(this.buffersink_ctx);
            double a2 = ((double) r.num()) / ((double) r.den());
            if (a2 == 0.0d) {
                return 1.0d;
            }
            return a2;
        }
        return super.getAspectRatio();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public int getAudioChannels() {
        return this.abuffersink_ctx != null ? avfilter.av_buffersink_get_channels(this.abuffersink_ctx) : super.getAudioChannels();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public int getSampleFormat() {
        return this.abuffersink_ctx != null ? avfilter.av_buffersink_get_format(this.abuffersink_ctx) : super.getSampleFormat();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public int getSampleRate() {
        return this.abuffersink_ctx != null ? avfilter.av_buffersink_get_sample_rate(this.abuffersink_ctx) : super.getSampleRate();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public void start() throws Exception {
        synchronized (avfilter.class) {
            startUnsafe();
        }
    }

    public synchronized void startUnsafe() throws Exception {
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (this.frame != null) {
                throw new Exception("start() has already been called: Call stop() before calling start() again.");
            }
            this.image_frame = avutil.av_frame_alloc();
            this.samples_frame = avutil.av_frame_alloc();
            this.filt_frame = avutil.av_frame_alloc();
            this.image_ptr = new BytePointer[]{null};
            this.image_ptr2 = new BytePointer[]{null};
            this.image_buf = new Buffer[]{null};
            this.image_buf2 = new Buffer[]{null};
            this.samples_ptr = new BytePointer[]{null};
            this.samples_buf = new Buffer[]{null};
            this.frame = new Frame();
            this.default_layout = (AVChannelLayout) new AVChannelLayout().retainReference();
            if (this.videoFilterArgs != null && this.videoInputs != this.videoFilterArgs.length) {
                throw new Exception("The length of videoFilterArgs is different from videoInputs");
            }
            if (this.audioFilterArgs != null && this.audioInputs != this.audioFilterArgs.length) {
                throw new Exception("The length of audioFilterArgs is different from audioInputs");
            }
            if (this.image_frame == null || this.samples_frame == null || this.filt_frame == null) {
                throw new Exception("Could not allocate frames");
            }
            if (this.filters != null && this.imageWidth > 0 && this.imageHeight > 0 && this.videoInputs > 0) {
                startVideoUnsafe();
            }
            if (this.afilters != null && this.audioChannels > 0 && this.audioInputs > 0) {
                startAudioUnsafe();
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

    private void startVideoUnsafe() throws Exception {
        AVFilter buffersrc = avfilter.avfilter_get_by_name("buffer");
        AVFilter buffersink = avfilter.avfilter_get_by_name("buffersink");
        AVFilter setpts = avfilter.avfilter_get_by_name("setpts");
        AVFilterInOut[] outputs = new AVFilterInOut[this.videoInputs];
        AVFilterInOut inputs = avfilter.avfilter_inout_alloc();
        AVRational frame_rate = avutil.av_d2q(this.frameRate, 1001000);
        AVRational time_base = avutil.av_inv_q(frame_rate);
        int[] iArr = {this.pixelFormat, -1};
        try {
            this.filter_graph = avfilter.avfilter_graph_alloc();
            if (outputs == null || inputs == null || this.filter_graph == null) {
                throw new Exception("Could not allocate video filter graph: Out of memory?");
            }
            AVRational r = avutil.av_d2q(this.aspectRatio > 0.0d ? this.aspectRatio : 1.0d, avcodec.AV_CODEC_ID_SGA_VIDEO);
            this.buffersrc_ctx = new AVFilterContext[this.videoInputs];
            this.setpts_ctx = new AVFilterContext[this.videoInputs];
            for (int i = 0; i < this.videoInputs; i++) {
                String name = this.videoInputs > 1 ? i + ":v" : "in";
                outputs[i] = avfilter.avfilter_inout_alloc();
                String args = (this.videoFilterArgs == null || this.videoFilterArgs[i] == null) ? String.format(Locale.ROOT, "video_size=%dx%d:pix_fmt=%d:time_base=%d/%d:pixel_aspect=%d/%d:frame_rate=%d/%d", Integer.valueOf(this.imageWidth), Integer.valueOf(this.imageHeight), Integer.valueOf(this.pixelFormat), Integer.valueOf(time_base.num()), Integer.valueOf(time_base.den()), Integer.valueOf(r.num()), Integer.valueOf(r.den()), Integer.valueOf(frame_rate.num()), Integer.valueOf(frame_rate.den())) : this.videoFilterArgs[i];
                AVFilterContext aVFilterContext = (AVFilterContext) new AVFilterContext().retainReference();
                this.buffersrc_ctx[i] = aVFilterContext;
                int ret = avfilter.avfilter_graph_create_filter(aVFilterContext, buffersrc, name, args, (Pointer) null, this.filter_graph);
                if (ret < 0) {
                    throw new Exception("avfilter_graph_create_filter() error " + ret + ": Cannot create video buffer source.");
                }
                AVFilterContext aVFilterContext2 = (AVFilterContext) new AVFilterContext().retainReference();
                this.setpts_ctx[i] = aVFilterContext2;
                int ret2 = avfilter.avfilter_graph_create_filter(aVFilterContext2, setpts, this.videoInputs > 1 ? "setpts" + i : "setpts", "N", (Pointer) null, this.filter_graph);
                if (ret2 < 0) {
                    throw new Exception("avfilter_graph_create_filter() error " + ret2 + ": Cannot create setpts filter.");
                }
                int ret3 = avfilter.avfilter_link(this.buffersrc_ctx[i], 0, this.setpts_ctx[i], 0);
                if (ret3 < 0) {
                    throw new Exception("avfilter_graph_create_filter() error " + ret3 + ": Cannot link setpts filter.");
                }
                outputs[i].name(avutil.av_strdup(new BytePointer(name)));
                outputs[i].filter_ctx(this.setpts_ctx[i]);
                outputs[i].pad_idx(0);
                outputs[i].next(null);
                if (i > 0) {
                    outputs[i - 1].next(outputs[i]);
                }
            }
            String name2 = this.videoInputs > 1 ? "v" : "out";
            AVFilterContext aVFilterContext3 = (AVFilterContext) new AVFilterContext().retainReference();
            this.buffersink_ctx = aVFilterContext3;
            int ret4 = avfilter.avfilter_graph_create_filter(aVFilterContext3, buffersink, name2, (String) null, (Pointer) null, this.filter_graph);
            if (ret4 < 0) {
                throw new Exception("avfilter_graph_create_filter() error " + ret4 + ": Cannot create video buffer sink.");
            }
            inputs.name(avutil.av_strdup(new BytePointer(name2)));
            inputs.filter_ctx(this.buffersink_ctx);
            inputs.pad_idx(0);
            inputs.next(null);
            int ret5 = avfilter.avfilter_graph_parse_ptr(this.filter_graph, this.filters, inputs, outputs[0], (Pointer) null);
            if (ret5 < 0) {
                throw new Exception("avfilter_graph_parse_ptr() error " + ret5);
            }
            int ret6 = avfilter.avfilter_graph_config(this.filter_graph, null);
            if (ret6 < 0) {
                throw new Exception("avfilter_graph_config() error " + ret6);
            }
            this.time_base = (AVRational) avfilter.av_buffersink_get_time_base(this.buffersink_ctx).retainReference();
            avfilter.avfilter_inout_free(inputs);
            avfilter.avfilter_inout_free(outputs[0]);
        } catch (Throwable th) {
            avfilter.avfilter_inout_free(inputs);
            avfilter.avfilter_inout_free(outputs[0]);
            throw th;
        }
    }

    private void startAudioUnsafe() throws Exception {
        AVFilter abuffersrc = avfilter.avfilter_get_by_name("abuffer");
        AVFilter abuffersink = avfilter.avfilter_get_by_name("abuffersink");
        AVFilter asetpts = avfilter.avfilter_get_by_name("asetpts");
        AVFilterInOut[] aoutputs = new AVFilterInOut[this.audioInputs];
        AVFilterInOut ainputs = avfilter.avfilter_inout_alloc();
        int[] iArr = {this.sampleFormat, -1};
        try {
            this.afilter_graph = avfilter.avfilter_graph_alloc();
            if (aoutputs == null || ainputs == null || this.afilter_graph == null) {
                throw new Exception("Could not allocate audio filter graph: Out of memory?");
            }
            this.abuffersrc_ctx = new AVFilterContext[this.audioInputs];
            this.asetpts_ctx = new AVFilterContext[this.audioInputs];
            for (int i = 0; i < this.audioInputs; i++) {
                String name = this.audioInputs > 1 ? i + ":a" : "in";
                aoutputs[i] = avfilter.avfilter_inout_alloc();
                avutil.av_channel_layout_default(this.default_layout, this.audioChannels);
                String aargs = (this.audioFilterArgs == null || this.audioFilterArgs[i] == null) ? String.format(Locale.ROOT, "channels=%d:sample_fmt=%d:sample_rate=%d:channel_layout=%d", Integer.valueOf(this.audioChannels), Integer.valueOf(this.sampleFormat), Integer.valueOf(this.sampleRate), Long.valueOf(this.default_layout.u_mask())) : this.audioFilterArgs[i];
                AVFilterContext aVFilterContext = (AVFilterContext) new AVFilterContext().retainReference();
                this.abuffersrc_ctx[i] = aVFilterContext;
                int ret = avfilter.avfilter_graph_create_filter(aVFilterContext, abuffersrc, name, aargs, (Pointer) null, this.afilter_graph);
                if (ret < 0) {
                    throw new Exception("avfilter_graph_create_filter() error " + ret + ": Cannot create audio buffer source.");
                }
                AVFilterContext aVFilterContext2 = (AVFilterContext) new AVFilterContext().retainReference();
                this.asetpts_ctx[i] = aVFilterContext2;
                int ret2 = avfilter.avfilter_graph_create_filter(aVFilterContext2, asetpts, this.audioInputs > 1 ? "asetpts" + i : "asetpts", "N", (Pointer) null, this.afilter_graph);
                if (ret2 < 0) {
                    throw new Exception("avfilter_graph_create_filter() error " + ret2 + ": Cannot create asetpts filter.");
                }
                int ret3 = avfilter.avfilter_link(this.abuffersrc_ctx[i], 0, this.asetpts_ctx[i], 0);
                if (ret3 < 0) {
                    throw new Exception("avfilter_graph_create_filter() error " + ret3 + ": Cannot link asetpts filter.");
                }
                aoutputs[i].name(avutil.av_strdup(new BytePointer(name)));
                aoutputs[i].filter_ctx(this.asetpts_ctx[i]);
                aoutputs[i].pad_idx(0);
                aoutputs[i].next(null);
                if (i > 0) {
                    aoutputs[i - 1].next(aoutputs[i]);
                }
            }
            String name2 = this.audioInputs > 1 ? "a" : "out";
            AVFilterContext aVFilterContext3 = (AVFilterContext) new AVFilterContext().retainReference();
            this.abuffersink_ctx = aVFilterContext3;
            int ret4 = avfilter.avfilter_graph_create_filter(aVFilterContext3, abuffersink, name2, (String) null, (Pointer) null, this.afilter_graph);
            if (ret4 < 0) {
                throw new Exception("avfilter_graph_create_filter() error " + ret4 + ": Cannot create audio buffer sink.");
            }
            ainputs.name(avutil.av_strdup(new BytePointer(name2)));
            ainputs.filter_ctx(this.abuffersink_ctx);
            ainputs.pad_idx(0);
            ainputs.next(null);
            int ret5 = avfilter.avfilter_graph_parse_ptr(this.afilter_graph, this.afilters, ainputs, aoutputs[0], (Pointer) null);
            if (ret5 < 0) {
                throw new Exception("avfilter_graph_parse_ptr() error " + ret5);
            }
            int ret6 = avfilter.avfilter_graph_config(this.afilter_graph, null);
            if (ret6 < 0) {
                throw new Exception("avfilter_graph_config() error " + ret6);
            }
            this.atime_base = (AVRational) avfilter.av_buffersink_get_time_base(this.abuffersink_ctx).retainReference();
            avfilter.avfilter_inout_free(ainputs);
            avfilter.avfilter_inout_free(aoutputs[0]);
        } catch (Throwable th) {
            avfilter.avfilter_inout_free(ainputs);
            avfilter.avfilter_inout_free(aoutputs[0]);
            throw th;
        }
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public void stop() throws Exception {
        release();
    }

    @Override // org.bytedeco.javacv.FrameFilter
    public void push(Frame frame) throws Exception {
        push(frame, (frame == null || !(frame.opaque instanceof AVFrame)) ? -1 : ((AVFrame) frame.opaque).format());
    }

    public void push(Frame frame, int pixelFormat) throws Exception {
        push(0, frame, pixelFormat);
    }

    public void push(int n, Frame frame) throws Exception {
        push(n, frame, (frame == null || !(frame.opaque instanceof AVFrame)) ? -1 : ((AVFrame) frame.opaque).format());
    }

    public synchronized void push(int n, Frame frame, int pixelFormat) throws Exception {
        if (!this.started) {
            throw new Exception("start() was not called successfully!");
        }
        this.inframe = frame;
        if (frame != null && frame.image != null && this.buffersrc_ctx != null) {
            this.image_frame.pts((frame.timestamp * ((long) this.time_base.den())) / (1000000 * ((long) this.time_base.num())));
            pushImage(n, frame.imageWidth, frame.imageHeight, frame.imageDepth, frame.imageChannels, frame.imageStride, pixelFormat, frame.image);
        }
        if (frame != null && frame.samples != null && this.abuffersrc_ctx != null) {
            this.samples_frame.pts((frame.timestamp * ((long) this.atime_base.den())) / (1000000 * ((long) this.atime_base.num())));
            pushSamples(n, frame.audioChannels, this.sampleRate, this.sampleFormat, frame.samples);
        }
        if (frame == null || (frame.image == null && frame.samples == null)) {
            if (this.buffersrc_ctx != null && n < this.buffersrc_ctx.length) {
                avfilter.av_buffersrc_add_frame_flags(this.buffersrc_ctx[n], null, 4);
            }
            if (this.abuffersrc_ctx != null && n < this.abuffersrc_ctx.length) {
                avfilter.av_buffersrc_add_frame_flags(this.abuffersrc_ctx[n], null, 4);
            }
        }
    }

    public synchronized void pushImage(int n, int width, int height, int depth, int channels, int stride, int pixelFormat, Buffer... image) throws Exception {
        BytePointer bytePointer;
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (!this.started) {
                throw new Exception("start() was not called successfully!");
            }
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
            avutil.av_image_fill_arrays(new PointerPointer(this.image_frame), this.image_frame.linesize(), data, pixelFormat, width, height, 1);
            this.image_frame.linesize(0, step);
            this.image_frame.format(pixelFormat);
            this.image_frame.width(width);
            this.image_frame.height(height);
            int ret = avfilter.av_buffersrc_add_frame_flags(this.buffersrc_ctx[n], this.image_frame, 12);
            if (ret < 0) {
                throw new Exception("av_buffersrc_add_frame_flags() error " + ret + ": Error while feeding the filtergraph.");
            }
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

    public synchronized void pushSamples(int n, int audioChannels, int sampleRate, int sampleFormat, Buffer... samples) throws Exception {
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (!this.started) {
                throw new Exception("start() was not called successfully!");
            }
            Pointer[] data = new Pointer[samples.length];
            int sampleSize = samples != null ? (samples[0].limit() - samples[0].position()) / (samples.length > 1 ? 1 : audioChannels) : 0;
            if (samples != null && (samples[0] instanceof ByteBuffer)) {
                sampleFormat = data.length > 1 ? 5 : 0;
                for (int i = 0; i < data.length; i++) {
                    data[i] = new BytePointer((ByteBuffer) samples[i]);
                }
            } else if (samples != null && (samples[0] instanceof ShortBuffer)) {
                sampleFormat = data.length > 1 ? 6 : 1;
                for (int i2 = 0; i2 < data.length; i2++) {
                    data[i2] = new ShortPointer((ShortBuffer) samples[i2]);
                }
            } else if (samples != null && (samples[0] instanceof IntBuffer)) {
                sampleFormat = data.length > 1 ? 7 : 2;
                for (int i3 = 0; i3 < data.length; i3++) {
                    data[i3] = new IntPointer((IntBuffer) samples[i3]);
                }
            } else if (samples != null && (samples[0] instanceof FloatBuffer)) {
                sampleFormat = data.length > 1 ? 8 : 3;
                for (int i4 = 0; i4 < data.length; i4++) {
                    data[i4] = new FloatPointer((FloatBuffer) samples[i4]);
                }
            } else if (samples != null && (samples[0] instanceof DoubleBuffer)) {
                sampleFormat = data.length > 1 ? 9 : 4;
                for (int i5 = 0; i5 < data.length; i5++) {
                    data[i5] = new DoublePointer((DoubleBuffer) samples[i5]);
                }
            } else if (samples != null) {
                for (int i6 = 0; i6 < data.length; i6++) {
                    data[i6] = new Pointer(samples[i6]);
                }
            }
            avutil.av_samples_fill_arrays(new PointerPointer(this.samples_frame), this.samples_frame.linesize(), new BytePointer(data[0]), audioChannels, sampleSize, sampleFormat, 1);
            for (int i7 = 0; i7 < samples.length; i7++) {
                this.samples_frame.data(i7, new BytePointer(data[i7]));
            }
            avutil.av_channel_layout_default(this.default_layout, audioChannels);
            this.samples_frame.ch_layout(this.default_layout);
            this.samples_frame.nb_samples(sampleSize);
            this.samples_frame.format(sampleFormat);
            this.samples_frame.sample_rate(sampleRate);
            int ret = avfilter.av_buffersrc_add_frame_flags(this.abuffersrc_ctx[n], this.samples_frame, 12);
            if (ret < 0) {
                throw new Exception("av_buffersrc_add_frame_flags() error " + ret + ": Error while feeding the filtergraph.");
            }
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

    @Override // org.bytedeco.javacv.FrameFilter
    public synchronized Frame pull() throws Exception {
        if (!this.started) {
            throw new Exception("start() was not called successfully!");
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
        this.frame.opaque = null;
        Frame f = null;
        if (0 == 0 && this.buffersrc_ctx != null) {
            f = pullImage();
        }
        if (f == null && this.abuffersrc_ctx != null) {
            f = pullSamples();
        }
        if (f == null && this.inframe != null && ((this.inframe.image != null && this.buffersrc_ctx == null) || (this.inframe.samples != null && this.abuffersrc_ctx == null))) {
            f = this.inframe;
        }
        this.inframe = null;
        return f;
    }

    public synchronized Frame pullImage() throws Exception {
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (!this.started) {
                throw new Exception("start() was not called successfully!");
            }
            avutil.av_frame_unref(this.filt_frame);
            int ret = avfilter.av_buffersink_get_frame(this.buffersink_ctx, this.filt_frame);
            if (ret != avutil.AVERROR_EAGAIN() && ret != avutil.AVERROR_EOF()) {
                if (ret < 0) {
                    throw new Exception("av_buffersink_get_frame(): Error occurred: " + avutil.av_make_error_string(new BytePointer(256L), 256L, ret).getString());
                }
                this.frame.imageWidth = this.filt_frame.width();
                this.frame.imageHeight = this.filt_frame.height();
                this.frame.imageDepth = 8;
                if (this.filt_frame.data(1) == null) {
                    this.frame.imageStride = this.filt_frame.linesize(0);
                    BytePointer ptr = this.filt_frame.data(0);
                    if (ptr != null && !ptr.equals(this.image_ptr[0])) {
                        this.image_ptr[0] = ptr.capacity(this.frame.imageHeight * Math.abs(this.frame.imageStride));
                        this.image_buf[0] = ptr.asBuffer();
                    }
                    this.frame.image = this.image_buf;
                    this.frame.image[0].position(0).limit(this.frame.imageHeight * Math.abs(this.frame.imageStride));
                    this.frame.imageChannels = Math.abs(this.frame.imageStride) / this.frame.imageWidth;
                    this.frame.opaque = this.filt_frame;
                } else {
                    this.frame.imageStride = this.frame.imageWidth;
                    int size = avutil.av_image_get_buffer_size(this.filt_frame.format(), this.frame.imageWidth, this.frame.imageHeight, 1);
                    if (this.image_ptr2[0] == null || this.image_ptr2[0].capacity() < size) {
                        avutil.av_free(this.image_ptr2[0]);
                        this.image_ptr2[0] = new BytePointer(avutil.av_malloc(size)).capacity(size);
                        this.image_buf2[0] = this.image_ptr2[0].asBuffer();
                    }
                    this.frame.image = this.image_buf2;
                    this.frame.image[0].position(0).limit(size);
                    this.frame.imageChannels = ((size + (this.frame.imageWidth * this.frame.imageHeight)) - 1) / (this.frame.imageWidth * this.frame.imageHeight);
                    int ret2 = avutil.av_image_copy_to_buffer(this.image_ptr2[0].position(0L), (int) this.image_ptr2[0].capacity(), new PointerPointer(this.filt_frame), this.filt_frame.linesize(), this.filt_frame.format(), this.frame.imageWidth, this.frame.imageHeight, 1);
                    if (ret2 < 0) {
                        throw new Exception("av_image_copy_to_buffer() error " + ret2 + ": Cannot pull image.");
                    }
                    this.frame.opaque = this.image_ptr2[0];
                }
                this.frame.timestamp = ((1000000 * this.filt_frame.pts()) * ((long) this.time_base.num())) / ((long) this.time_base.den());
                Frame frame = this.frame;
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
                return frame;
            }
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
            return null;
        } catch (Throwable th4) {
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
            throw th4;
        }
    }

    public synchronized Frame pullSamples() throws Exception {
        PointerScope scope = new PointerScope();
        Throwable th = null;
        try {
            if (!this.started) {
                throw new Exception("start() was not called successfully!");
            }
            avutil.av_frame_unref(this.filt_frame);
            int ret = avfilter.av_buffersink_get_frame(this.abuffersink_ctx, this.filt_frame);
            if (ret != avutil.AVERROR_EAGAIN() && ret != avutil.AVERROR_EOF()) {
                if (ret < 0) {
                    throw new Exception("av_buffersink_get_frame(): Error occurred: " + avutil.av_make_error_string(new BytePointer(256L), 256L, ret).getString());
                }
                int sample_format = this.filt_frame.format();
                int planes = avutil.av_sample_fmt_is_planar(sample_format) != 0 ? this.filt_frame.ch_layout().nb_channels() : 1;
                int data_size = avutil.av_samples_get_buffer_size((IntPointer) null, this.filt_frame.ch_layout().nb_channels(), this.filt_frame.nb_samples(), this.filt_frame.format(), 1) / planes;
                if (this.samples_buf == null || this.samples_buf.length != planes) {
                    this.samples_ptr = new BytePointer[planes];
                    this.samples_buf = new Buffer[planes];
                }
                this.frame.audioChannels = this.filt_frame.ch_layout().nb_channels();
                this.frame.sampleRate = this.filt_frame.sample_rate();
                this.frame.samples = this.samples_buf;
                this.frame.opaque = this.filt_frame;
                int sample_size = data_size / avutil.av_get_bytes_per_sample(sample_format);
                for (int i = 0; i < planes; i++) {
                    BytePointer p = this.filt_frame.data(i);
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
                this.frame.timestamp = ((1000000 * this.filt_frame.pts()) * ((long) this.atime_base.num())) / ((long) this.atime_base.den());
                Frame frame = this.frame;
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
                return frame;
            }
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
            return null;
        } catch (Throwable th4) {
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
            throw th4;
        }
    }
}
