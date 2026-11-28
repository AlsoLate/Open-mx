package org.bytedeco.javacv;

import java.beans.PropertyEditorSupport;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.Buffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FrameGrabber.class */
public abstract class FrameGrabber implements Closeable {
    public static final List<String> list = new LinkedList(Arrays.asList("DC1394", "FlyCapture", "FlyCapture2", "OpenKinect", "OpenKinect2", "RealSense", "RealSense2", "PS3Eye", "VideoInput", "OpenCV", "FFmpeg", "IPCamera"));
    public static final long SENSOR_PATTERN_RGGB = 0;
    public static final long SENSOR_PATTERN_GBRG = 4294967296L;
    public static final long SENSOR_PATTERN_GRBG = 1;
    public static final long SENSOR_PATTERN_BGGR = 4294967297L;
    protected int videoCodec;
    protected int audioCodec;
    protected int videoStream = -1;
    protected int audioStream = -1;
    protected int videoDisposition = 0;
    protected int audioDisposition = 0;
    protected String format = null;
    protected String videoCodecName = null;
    protected String audioCodecName = null;
    protected int imageWidth = 0;
    protected int imageHeight = 0;
    protected int audioChannels = 0;
    protected ImageMode imageMode = ImageMode.COLOR;
    protected long sensorPattern = -1;
    protected int pixelFormat = -1;
    protected int videoBitrate = 0;
    protected int imageScalingFlags = 0;
    protected double aspectRatio = 0.0d;
    protected double frameRate = 0.0d;
    protected SampleMode sampleMode = SampleMode.SHORT;
    protected int sampleFormat = -1;
    protected int audioBitrate = 0;
    protected int sampleRate = 0;
    protected boolean triggerMode = false;
    protected int bpp = 0;
    protected int timeout = 10000;
    protected int numBuffers = 4;
    protected double gamma = 0.0d;
    protected boolean deinterlace = false;
    protected Charset charset = Charset.defaultCharset();
    protected Map<String, String> options = new HashMap();
    protected Map<String, String> videoOptions = new HashMap();
    protected Map<String, String> audioOptions = new HashMap();
    protected Map<String, String> metadata = new HashMap();
    protected Map<String, String> videoMetadata = new HashMap();
    protected Map<String, String> audioMetadata = new HashMap();
    protected Map<String, Buffer> videoSideData = new HashMap();
    protected Map<String, Buffer> audioSideData = new HashMap();
    protected int frameNumber = 0;
    protected long timestamp = 0;
    protected int maxDelay = -1;
    protected long startTime = 0;
    private ExecutorService executor = Executors.newSingleThreadExecutor();
    private Future<Void> future = null;
    private Frame delayedFrame = null;
    private long delayedTime = 0;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FrameGrabber$ImageMode.class */
    public enum ImageMode {
        COLOR,
        GRAY,
        RAW
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FrameGrabber$SampleMode.class */
    public enum SampleMode {
        SHORT,
        FLOAT,
        RAW
    }

    public abstract void start() throws Exception;

    public abstract void stop() throws Exception;

    public abstract void trigger() throws Exception;

    public abstract Frame grab() throws Exception;

    public abstract void release() throws Exception;

    public static void init() {
        for (String name : list) {
            Class<? extends FrameGrabber> c = get(name);
            c.getMethod("tryLoad", new Class[0]).invoke(null, new Object[0]);
        }
    }

    public static Class<? extends FrameGrabber> getDefault() {
        for (String name : list) {
            Class<? extends FrameGrabber> c = get(name);
            c.getMethod("tryLoad", new Class[0]).invoke(null, new Object[0]);
            boolean mayContainCameras = false;
            try {
                String[] s = (String[]) c.getMethod("getDeviceDescriptions", new Class[0]).invoke(null, new Object[0]);
                if (s.length > 0) {
                    mayContainCameras = true;
                }
            } catch (Throwable t) {
                if (t.getCause() instanceof UnsupportedOperationException) {
                    mayContainCameras = true;
                }
            }
            if (mayContainCameras) {
                return c;
            }
        }
        return null;
    }

    public static Class<? extends FrameGrabber> get(String className) throws Exception {
        String className2 = FrameGrabber.class.getPackage().getName() + "." + className;
        try {
            return Class.forName(className2).asSubclass(FrameGrabber.class);
        } catch (ClassNotFoundException e) {
            String className3 = className2 + "FrameGrabber";
            try {
                return Class.forName(className3).asSubclass(FrameGrabber.class);
            } catch (ClassNotFoundException e2) {
                throw new Exception("Could not get FrameGrabber class for " + className2 + " or " + className3, e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FrameGrabber create(Class<? extends FrameGrabber> cls, Class p, Object o) throws Exception {
        Throwable cause;
        try {
            return (FrameGrabber) cls.getConstructor(p).newInstance(o);
        } catch (IllegalAccessException ex) {
            cause = ex;
            throw new Exception("Could not create new " + cls.getSimpleName() + "(" + o + ")", cause);
        } catch (IllegalArgumentException ex2) {
            cause = ex2;
            throw new Exception("Could not create new " + cls.getSimpleName() + "(" + o + ")", cause);
        } catch (InstantiationException ex3) {
            cause = ex3;
            throw new Exception("Could not create new " + cls.getSimpleName() + "(" + o + ")", cause);
        } catch (NoSuchMethodException ex4) {
            cause = ex4;
            throw new Exception("Could not create new " + cls.getSimpleName() + "(" + o + ")", cause);
        } catch (InvocationTargetException ex5) {
            cause = ex5.getCause();
            throw new Exception("Could not create new " + cls.getSimpleName() + "(" + o + ")", cause);
        }
    }

    public static FrameGrabber createDefault(File deviceFile) throws Exception {
        return create(getDefault(), File.class, deviceFile);
    }

    public static FrameGrabber createDefault(String devicePath) throws Exception {
        return create(getDefault(), String.class, devicePath);
    }

    public static FrameGrabber createDefault(int deviceNumber) throws Exception {
        try {
            return create(getDefault(), Integer.TYPE, Integer.valueOf(deviceNumber));
        } catch (Exception e) {
            return create(getDefault(), Integer.class, Integer.valueOf(deviceNumber));
        }
    }

    public static FrameGrabber create(String className, File deviceFile) throws Exception {
        return create(get(className), File.class, deviceFile);
    }

    public static FrameGrabber create(String className, String devicePath) throws Exception {
        return create(get(className), String.class, devicePath);
    }

    public static FrameGrabber create(String className, int deviceNumber) throws Exception {
        try {
            return create(get(className), Integer.TYPE, Integer.valueOf(deviceNumber));
        } catch (Exception e) {
            return create(get(className), Integer.class, Integer.valueOf(deviceNumber));
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FrameGrabber$PropertyEditor.class */
    public static class PropertyEditor extends PropertyEditorSupport {
        public String getAsText() {
            Class c = (Class) getValue();
            return c == null ? "null" : c.getSimpleName().split("FrameGrabber")[0];
        }

        public void setAsText(String s) {
            if (s == null) {
                setValue(null);
            }
            try {
                setValue(FrameGrabber.get(s));
            } catch (Exception ex) {
                throw new IllegalArgumentException(ex);
            }
        }

        public String[] getTags() {
            return (String[]) FrameGrabber.list.toArray(new String[FrameGrabber.list.size()]);
        }
    }

    public int getVideoStream() {
        return this.videoStream;
    }

    public void setVideoStream(int videoStream) {
        this.videoStream = videoStream;
    }

    public int getAudioStream() {
        return this.audioStream;
    }

    public void setAudioStream(int audioStream) {
        this.audioStream = audioStream;
    }

    public void setVideoDisposition(int videoDisposition) {
        this.videoDisposition = videoDisposition;
    }

    public int getVideoDisposition() {
        return this.videoDisposition;
    }

    public void setAudioDisposition(int audioDisposition) {
        this.audioDisposition = audioDisposition;
    }

    public int getAudioDisposition() {
        return this.audioDisposition;
    }

    public String getFormat() {
        return this.format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getVideoCodecName() {
        return this.videoCodecName;
    }

    public void setVideoCodecName(String videoCodecName) {
        this.videoCodecName = videoCodecName;
    }

    public String getAudioCodecName() {
        return this.audioCodecName;
    }

    public void setAudioCodecName(String audioCodecName) {
        this.audioCodecName = audioCodecName;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public void setImageWidth(int imageWidth) {
        this.imageWidth = imageWidth;
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public void setImageHeight(int imageHeight) {
        this.imageHeight = imageHeight;
    }

    public int getAudioChannels() {
        return this.audioChannels;
    }

    public void setAudioChannels(int audioChannels) {
        this.audioChannels = audioChannels;
    }

    public ImageMode getImageMode() {
        return this.imageMode;
    }

    public void setImageMode(ImageMode imageMode) {
        this.imageMode = imageMode;
    }

    public long getSensorPattern() {
        return this.sensorPattern;
    }

    public void setSensorPattern(long sensorPattern) {
        this.sensorPattern = sensorPattern;
    }

    public int getPixelFormat() {
        return this.pixelFormat;
    }

    public void setPixelFormat(int pixelFormat) {
        this.pixelFormat = pixelFormat;
    }

    public int getVideoCodec() {
        return this.videoCodec;
    }

    public void setVideoCodec(int videoCodec) {
        this.videoCodec = videoCodec;
    }

    public int getVideoBitrate() {
        return this.videoBitrate;
    }

    public void setVideoBitrate(int videoBitrate) {
        this.videoBitrate = videoBitrate;
    }

    public int getImageScalingFlags() {
        return this.imageScalingFlags;
    }

    public void setImageScalingFlags(int imageScalingFlags) {
        this.imageScalingFlags = imageScalingFlags;
    }

    public double getAspectRatio() {
        return this.aspectRatio;
    }

    public void setAspectRatio(double aspectRatio) {
        this.aspectRatio = aspectRatio;
    }

    public double getFrameRate() {
        return this.frameRate;
    }

    public void setFrameRate(double frameRate) {
        this.frameRate = frameRate;
    }

    public int getAudioCodec() {
        return this.audioCodec;
    }

    public void setAudioCodec(int audioCodec) {
        this.audioCodec = audioCodec;
    }

    public int getAudioBitrate() {
        return this.audioBitrate;
    }

    public void setAudioBitrate(int audioBitrate) {
        this.audioBitrate = audioBitrate;
    }

    public SampleMode getSampleMode() {
        return this.sampleMode;
    }

    public void setSampleMode(SampleMode samplesMode) {
        this.sampleMode = samplesMode;
    }

    public int getSampleFormat() {
        return this.sampleFormat;
    }

    public void setSampleFormat(int sampleFormat) {
        this.sampleFormat = sampleFormat;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public void setSampleRate(int sampleRate) {
        this.sampleRate = sampleRate;
    }

    public boolean isTriggerMode() {
        return this.triggerMode;
    }

    public void setTriggerMode(boolean triggerMode) {
        this.triggerMode = triggerMode;
    }

    public int getBitsPerPixel() {
        return this.bpp;
    }

    public void setBitsPerPixel(int bitsPerPixel) {
        this.bpp = bitsPerPixel;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    public int getNumBuffers() {
        return this.numBuffers;
    }

    public void setNumBuffers(int numBuffers) {
        this.numBuffers = numBuffers;
    }

    public double getGamma() {
        return this.gamma;
    }

    public void setGamma(double gamma) {
        this.gamma = gamma;
    }

    public boolean isDeinterlace() {
        return this.deinterlace;
    }

    public void setDeinterlace(boolean deinterlace) {
        this.deinterlace = deinterlace;
    }

    public Charset getCharset() {
        return this.charset;
    }

    public void setCharset(Charset charset) {
        this.charset = charset;
    }

    public Map<String, String> getOptions() {
        return this.options;
    }

    public void setOptions(Map<String, String> options) {
        this.options = options;
    }

    public Map<String, String> getVideoOptions() {
        return this.videoOptions;
    }

    public void setVideoOptions(Map<String, String> options) {
        this.videoOptions = options;
    }

    public Map<String, String> getAudioOptions() {
        return this.audioOptions;
    }

    public void setAudioOptions(Map<String, String> options) {
        this.audioOptions = options;
    }

    public Map<String, String> getMetadata() {
        return this.metadata;
    }

    public void setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
    }

    public Map<String, String> getVideoMetadata() {
        return this.videoMetadata;
    }

    public void setVideoMetadata(Map<String, String> metadata) {
        this.videoMetadata = metadata;
    }

    public Map<String, String> getAudioMetadata() {
        return this.audioMetadata;
    }

    public void setAudioMetadata(Map<String, String> metadata) {
        this.audioMetadata = metadata;
    }

    public String getOption(String key) {
        return this.options.get(key);
    }

    public void setOption(String key, String value) {
        this.options.put(key, value);
    }

    public String getVideoOption(String key) {
        return this.videoOptions.get(key);
    }

    public void setVideoOption(String key, String value) {
        this.videoOptions.put(key, value);
    }

    public String getAudioOption(String key) {
        return this.audioOptions.get(key);
    }

    public void setAudioOption(String key, String value) {
        this.audioOptions.put(key, value);
    }

    public String getMetadata(String key) {
        return this.metadata.get(key);
    }

    public void setMetadata(String key, String value) {
        this.metadata.put(key, value);
    }

    public String getVideoMetadata(String key) {
        return this.videoMetadata.get(key);
    }

    public void setVideoMetadata(String key, String value) {
        this.videoMetadata.put(key, value);
    }

    public String getAudioMetadata(String key) {
        return this.audioMetadata.get(key);
    }

    public void setAudioMetadata(String key, String value) {
        this.audioMetadata.put(key, value);
    }

    public Map<String, Buffer> getVideoSideData() {
        return this.videoSideData;
    }

    public void setVideoSideData(Map<String, Buffer> videoSideData) {
        this.videoSideData = videoSideData;
    }

    public Buffer getVideoSideData(String key) {
        return this.videoSideData.get(key);
    }

    public void setVideoSideData(String key, Buffer value) {
        this.videoSideData.put(key, value);
    }

    public Map<String, Buffer> getAudioSideData() {
        return this.audioSideData;
    }

    public void setAudioSideData(Map<String, Buffer> audioSideData) {
        this.audioSideData = audioSideData;
    }

    public Buffer getAudioSideData(String key) {
        return this.audioSideData.get(key);
    }

    public void setAudioSideData(String key, Buffer value) {
        this.audioSideData.put(key, value);
    }

    public int getFrameNumber() {
        return this.frameNumber;
    }

    public void setFrameNumber(int frameNumber) throws Exception {
        this.frameNumber = frameNumber;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) throws Exception {
        this.timestamp = timestamp;
    }

    public int getMaxDelay() {
        return this.maxDelay;
    }

    public void setMaxDelay(int maxDelay) {
        this.maxDelay = maxDelay;
    }

    public int getLengthInFrames() {
        return 0;
    }

    public long getLengthInTime() {
        return 0L;
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FrameGrabber$Exception.class */
    public static class Exception extends IOException {
        public Exception(String message) {
            super(message);
        }

        public Exception(String message, Throwable cause) {
            super(message, cause);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        stop();
        release();
    }

    public Frame grabFrame() throws Exception {
        return grab();
    }

    public void restart() throws Exception {
        stop();
        start();
    }

    public void flush() throws Exception {
        for (int i = 0; i < this.numBuffers + 1; i++) {
            grab();
        }
    }

    public void delayedGrab(final long delayTime) {
        this.delayedFrame = null;
        this.delayedTime = 0L;
        final long start = System.nanoTime() / 1000;
        if (this.future != null && !this.future.isDone()) {
            return;
        }
        this.future = this.executor.submit(new Callable<Void>() { // from class: org.bytedeco.javacv.FrameGrabber.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                do {
                    FrameGrabber.this.delayedFrame = FrameGrabber.this.grab();
                    FrameGrabber.this.delayedTime = (System.nanoTime() / 1000) - start;
                } while (FrameGrabber.this.delayedTime < delayTime);
                return null;
            }
        });
    }

    public long getDelayedTime() throws ExecutionException, InterruptedException {
        if (this.future == null) {
            return 0L;
        }
        this.future.get();
        return this.delayedTime;
    }

    public Frame getDelayedFrame() throws ExecutionException, InterruptedException {
        if (this.future == null) {
            return null;
        }
        this.future.get();
        return this.delayedFrame;
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FrameGrabber$Array.class */
    public static class Array {
        private Frame[] grabbedFrames = null;
        private long[] latencies = null;
        private long[] bestLatencies = null;
        private long lastNewestTimestamp = 0;
        private long bestInterval = Long.MAX_VALUE;
        protected FrameGrabber[] frameGrabbers = null;

        protected Array(FrameGrabber[] frameGrabbers) {
            setFrameGrabbers(frameGrabbers);
        }

        public FrameGrabber[] getFrameGrabbers() {
            return this.frameGrabbers;
        }

        public void setFrameGrabbers(FrameGrabber[] frameGrabbers) {
            this.frameGrabbers = frameGrabbers;
            this.grabbedFrames = new Frame[frameGrabbers.length];
            this.latencies = new long[frameGrabbers.length];
            this.bestLatencies = null;
            this.lastNewestTimestamp = 0L;
        }

        public int size() {
            return this.frameGrabbers.length;
        }

        public void start() throws Exception {
            for (FrameGrabber f : this.frameGrabbers) {
                f.start();
            }
        }

        public void stop() throws Exception {
            for (FrameGrabber f : this.frameGrabbers) {
                f.stop();
            }
        }

        public void trigger() throws Exception {
            for (FrameGrabber f : this.frameGrabbers) {
                if (f.isTriggerMode()) {
                    f.trigger();
                }
            }
        }

        public Frame[] grab() throws Exception {
            if (this.frameGrabbers.length == 1) {
                this.grabbedFrames[0] = this.frameGrabbers[0].grab();
                return this.grabbedFrames;
            }
            long newestTimestamp = 0;
            boolean unsynchronized = false;
            for (int i = 0; i < this.frameGrabbers.length; i++) {
                this.grabbedFrames[i] = this.frameGrabbers[i].grab();
                if (this.grabbedFrames[i] != null) {
                    newestTimestamp = Math.max(newestTimestamp, this.frameGrabbers[i].getTimestamp());
                }
                if (this.frameGrabbers[i].getClass() != this.frameGrabbers[(i + 1) % this.frameGrabbers.length].getClass()) {
                    unsynchronized = true;
                }
            }
            if (unsynchronized) {
                return this.grabbedFrames;
            }
            for (int i2 = 0; i2 < this.frameGrabbers.length; i2++) {
                if (this.grabbedFrames[i2] != null) {
                    this.latencies[i2] = newestTimestamp - Math.max(0L, this.frameGrabbers[i2].getTimestamp());
                }
            }
            if (this.bestLatencies == null) {
                this.bestLatencies = Arrays.copyOf(this.latencies, this.latencies.length);
            } else {
                int sum1 = 0;
                int sum2 = 0;
                for (int i3 = 0; i3 < this.frameGrabbers.length; i3++) {
                    sum1 = (int) (((long) sum1) + this.latencies[i3]);
                    sum2 = (int) (((long) sum2) + this.bestLatencies[i3]);
                }
                if (sum1 < sum2) {
                    this.bestLatencies = Arrays.copyOf(this.latencies, this.latencies.length);
                }
            }
            this.bestInterval = Math.min(this.bestInterval, newestTimestamp - this.lastNewestTimestamp);
            for (int i4 = 0; i4 < this.bestLatencies.length; i4++) {
                this.bestLatencies[i4] = Math.min(this.bestLatencies[i4], (this.bestInterval * 9) / 10);
            }
            for (int j = 0; j < 2; j++) {
                for (int i5 = 0; i5 < this.frameGrabbers.length; i5++) {
                    if (!this.frameGrabbers[i5].isTriggerMode() && this.grabbedFrames[i5] != null) {
                        int latency = (int) (newestTimestamp - Math.max(0L, this.frameGrabbers[i5].getTimestamp()));
                        while (((long) latency) - this.bestLatencies[i5] > 0.1d * this.bestLatencies[i5]) {
                            this.grabbedFrames[i5] = this.frameGrabbers[i5].grab();
                            if (this.grabbedFrames[i5] == null) {
                                break;
                            }
                            latency = (int) (newestTimestamp - Math.max(0L, this.frameGrabbers[i5].getTimestamp()));
                            if (latency < 0) {
                                newestTimestamp = Math.max(0L, this.frameGrabbers[i5].getTimestamp());
                                break;
                            }
                        }
                    }
                }
            }
            this.lastNewestTimestamp = newestTimestamp;
            return this.grabbedFrames;
        }

        public void release() throws Exception {
            for (FrameGrabber f : this.frameGrabbers) {
                f.release();
            }
        }
    }

    public Array createArray(FrameGrabber[] frameGrabbers) {
        return new Array(frameGrabbers);
    }

    public Frame grabAtFrameRate() throws Exception, InterruptedException {
        Frame frame = grab();
        if (frame != null) {
            waitForTimestamp(frame);
        }
        return frame;
    }

    public boolean waitForTimestamp(Frame frame) throws InterruptedException {
        if (this.startTime == 0) {
            this.startTime = (System.nanoTime() / 1000) - frame.timestamp;
            return false;
        }
        long delay = frame.timestamp - ((System.nanoTime() / 1000) - this.startTime);
        if (delay > 0) {
            Thread.sleep(delay / 1000, ((int) (delay % 1000)) * 1000);
            return true;
        }
        return false;
    }

    public void resetStartTime() {
        this.startTime = 0L;
    }
}
