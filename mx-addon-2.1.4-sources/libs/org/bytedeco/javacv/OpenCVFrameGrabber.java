package org.bytedeco.javacv;

import java.io.File;
import java.util.Map;
import okhttp3.HttpUrl;
import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.global.opencv_highgui;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_videoio.VideoCapture;
import org.bytedeco.opencv.opencv_videoio.VideoWriter;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/OpenCVFrameGrabber.class */
public class OpenCVFrameGrabber extends FrameGrabber {
    private static FrameGrabber.Exception loadingException = null;
    private int deviceNumber;
    private String filename;
    private int apiPreference;
    private VideoCapture capture;
    private Mat returnMatrix;
    private final OpenCVFrameConverter converter;
    private final Mat mat;

    public static String[] getDeviceDescriptions() throws FrameGrabber.Exception {
        tryLoad();
        throw new UnsupportedOperationException("Device enumeration not support by OpenCV.");
    }

    public static OpenCVFrameGrabber createDefault(File deviceFile) throws FrameGrabber.Exception {
        return new OpenCVFrameGrabber(deviceFile);
    }

    public static OpenCVFrameGrabber createDefault(String devicePath) throws FrameGrabber.Exception {
        return new OpenCVFrameGrabber(devicePath);
    }

    public static OpenCVFrameGrabber createDefault(int deviceNumber) throws FrameGrabber.Exception {
        return new OpenCVFrameGrabber(deviceNumber);
    }

    public static void tryLoad() throws FrameGrabber.Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            Loader.load(opencv_highgui.class);
        } catch (Throwable t) {
            FrameGrabber.Exception exception = new FrameGrabber.Exception("Failed to load " + OpenCVFrameGrabber.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public OpenCVFrameGrabber(int deviceNumber) {
        this.deviceNumber = 0;
        this.filename = null;
        this.apiPreference = 0;
        this.capture = null;
        this.returnMatrix = null;
        this.converter = new OpenCVFrameConverter.ToMat();
        this.mat = new Mat();
        this.deviceNumber = deviceNumber;
    }

    public OpenCVFrameGrabber(File file) {
        this(file.getAbsolutePath());
    }

    public OpenCVFrameGrabber(File file, int apiPreference) {
        this(file.getAbsolutePath(), apiPreference);
    }

    public OpenCVFrameGrabber(String filename) {
        this.deviceNumber = 0;
        this.filename = null;
        this.apiPreference = 0;
        this.capture = null;
        this.returnMatrix = null;
        this.converter = new OpenCVFrameConverter.ToMat();
        this.mat = new Mat();
        this.filename = filename;
    }

    public OpenCVFrameGrabber(String filename, int apiPreference) {
        this.deviceNumber = 0;
        this.filename = null;
        this.apiPreference = 0;
        this.capture = null;
        this.returnMatrix = null;
        this.converter = new OpenCVFrameConverter.ToMat();
        this.mat = new Mat();
        this.filename = filename;
        this.apiPreference = apiPreference;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void release() throws FrameGrabber.Exception {
        stop();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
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
        if (this.capture == null) {
            return super.getFormat();
        }
        int fourcc = (int) this.capture.get(6);
        return HttpUrl.FRAGMENT_ENCODE_SET + ((char) (fourcc & avcodec.AV_CODEC_ID_SGA_VIDEO)) + ((char) ((fourcc >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO)) + ((char) ((fourcc >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO)) + ((char) ((fourcc >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO));
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getImageWidth() {
        if (this.returnMatrix != null) {
            return this.returnMatrix.cols();
        }
        return this.capture == null ? super.getImageWidth() : (int) this.capture.get(3);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getImageHeight() {
        if (this.returnMatrix != null) {
            return this.returnMatrix.rows();
        }
        return this.capture == null ? super.getImageHeight() : (int) this.capture.get(4);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getPixelFormat() {
        return this.capture == null ? super.getPixelFormat() : (int) this.capture.get(16);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public double getFrameRate() {
        return this.capture == null ? super.getFrameRate() : (int) this.capture.get(5);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void setImageMode(FrameGrabber.ImageMode imageMode) {
        if (imageMode != this.imageMode) {
            this.returnMatrix = null;
        }
        super.setImageMode(imageMode);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getFrameNumber() {
        return this.capture == null ? super.getFrameNumber() : (int) this.capture.get(1);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void setFrameNumber(int frameNumber) throws FrameGrabber.Exception {
        if (this.capture == null) {
            super.setFrameNumber(frameNumber);
        } else if (!this.capture.set(1, frameNumber)) {
            throw new FrameGrabber.Exception("set() Error: Could not set CAP_PROP_POS_FRAMES to " + frameNumber + ".");
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public long getTimestamp() {
        return this.capture == null ? super.getTimestamp() : Math.round(this.capture.get(0) * 1000.0d);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void setTimestamp(long timestamp) throws FrameGrabber.Exception {
        if (this.capture == null) {
            super.setTimestamp(timestamp);
        } else if (!this.capture.set(0, timestamp / 1000.0d)) {
            throw new FrameGrabber.Exception("set() Error: Could not set CAP_PROP_POS_MSEC to " + (timestamp / 1000.0d) + ".");
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getLengthInFrames() {
        return this.capture == null ? super.getLengthInFrames() : (int) this.capture.get(7);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public long getLengthInTime() {
        return Math.round((((long) getLengthInFrames()) * 1000000) / getFrameRate());
    }

    public double getOption(int propId) {
        if (this.capture != null) {
            return this.capture.get(propId);
        }
        return Double.parseDouble(this.options.get(Integer.toString(propId)));
    }

    public void setOption(int propId, double value) {
        this.options.put(Integer.toString(propId), Double.toString(value));
        if (this.capture != null) {
            this.capture.set(propId, value);
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void start() throws FrameGrabber.Exception {
        if (this.filename != null && this.filename.length() > 0) {
            if (this.apiPreference > 0) {
                this.capture = new VideoCapture(this.filename, this.apiPreference);
            } else {
                this.capture = new VideoCapture(this.filename);
            }
        } else {
            this.capture = new VideoCapture(this.deviceNumber);
        }
        if (this.format != null && this.format.length() >= 4) {
            this.format = this.format.toUpperCase();
            byte cc0 = (byte) this.format.charAt(0);
            byte cc1 = (byte) this.format.charAt(1);
            byte cc2 = (byte) this.format.charAt(2);
            byte cc3 = (byte) this.format.charAt(3);
            this.capture.set(6, VideoWriter.fourcc(cc0, cc1, cc2, cc3));
        }
        if (this.imageWidth > 0 && !this.capture.set(3, this.imageWidth)) {
            this.capture.set(3, this.imageWidth);
        }
        if (this.imageHeight > 0 && !this.capture.set(4, this.imageHeight)) {
            this.capture.set(4, this.imageHeight);
        }
        if (this.frameRate > 0.0d) {
            this.capture.set(5, this.frameRate);
        }
        if (this.bpp > 0) {
            this.capture.set(8, this.bpp);
        }
        if (this.imageMode == FrameGrabber.ImageMode.RAW) {
            this.capture.set(16, 0.0d);
        }
        for (Map.Entry<String, String> e : this.options.entrySet()) {
            this.capture.set(Integer.parseInt(e.getKey()), Double.parseDouble(e.getValue()));
        }
        Mat mat = new Mat();
        int count = 0;
        while (true) {
            try {
                int i = count;
                count++;
                if (i >= 100 || this.capture.read(mat)) {
                    break;
                } else {
                    Thread.sleep(100L);
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
            }
        }
        if (!this.capture.read(mat)) {
            throw new FrameGrabber.Exception("read() Error: Could not read frame in start().");
        }
        if (!this.triggerMode && !this.capture.grab()) {
            throw new FrameGrabber.Exception("grab() Error: Could not grab frame. (Has start() been called?)");
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws FrameGrabber.Exception {
        if (this.capture != null) {
            this.capture.release();
            this.capture = null;
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void trigger() throws FrameGrabber.Exception {
        Mat mat = new Mat();
        for (int i = 0; i < this.numBuffers + 1; i++) {
            this.capture.read(mat);
        }
        if (!this.capture.grab()) {
            throw new FrameGrabber.Exception("grab() Error: Could not grab frame. (Has start() been called?)");
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws FrameGrabber.Exception {
        if (!this.capture.retrieve(this.mat)) {
            throw new FrameGrabber.Exception("retrieve() Error: Could not retrieve frame. (Has start() been called?)");
        }
        if (!this.triggerMode && !this.capture.grab()) {
            throw new FrameGrabber.Exception("grab() Error: Could not grab frame. (Has start() been called?)");
        }
        if (this.imageMode == FrameGrabber.ImageMode.GRAY && this.mat.channels() > 1) {
            if (this.returnMatrix == null) {
                this.returnMatrix = new Mat(new int[]{this.mat.rows(), this.mat.cols(), this.mat.depth(), 1});
            }
            opencv_imgproc.cvtColor(this.mat, this.returnMatrix, 6);
        } else if (this.imageMode == FrameGrabber.ImageMode.COLOR && this.mat.channels() == 1) {
            if (this.returnMatrix == null) {
                this.returnMatrix = new Mat(new int[]{this.mat.rows(), this.mat.cols(), this.mat.depth(), 3});
            }
            opencv_imgproc.cvtColor(this.mat, this.returnMatrix, 8);
        } else {
            this.returnMatrix = this.mat;
        }
        return this.converter.convert(this.returnMatrix);
    }
}
