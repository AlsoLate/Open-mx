package org.bytedeco.javacv;

import java.io.File;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.videoinput.global.videoInputLib;
import org.bytedeco.videoinput.videoInput;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/VideoInputFrameGrabber.class */
public class VideoInputFrameGrabber extends FrameGrabber {
    private static FrameGrabber.Exception loadingException = null;
    private int deviceNumber;
    private videoInput myVideoInput = null;
    private IplImage bgrImage = null;
    private IplImage grayImage = null;
    private BytePointer bgrImageData = null;
    private FrameConverter converter = new OpenCVFrameConverter.ToIplImage();

    public static String[] getDeviceDescriptions() throws FrameGrabber.Exception {
        tryLoad();
        int count = videoInput.listDevices();
        String[] descriptions = new String[count];
        for (int i = 0; i < descriptions.length; i++) {
            descriptions[i] = videoInput.getDeviceName(i).getString();
        }
        return descriptions;
    }

    public static VideoInputFrameGrabber createDefault(File deviceFile) throws FrameGrabber.Exception {
        throw new FrameGrabber.Exception(VideoInputFrameGrabber.class + " does not support device files.");
    }

    public static VideoInputFrameGrabber createDefault(String devicePath) throws FrameGrabber.Exception {
        throw new FrameGrabber.Exception(VideoInputFrameGrabber.class + " does not support device paths.");
    }

    public static VideoInputFrameGrabber createDefault(int deviceNumber) throws FrameGrabber.Exception {
        return new VideoInputFrameGrabber(deviceNumber);
    }

    public static void tryLoad() throws FrameGrabber.Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            Loader.load(videoInputLib.class);
        } catch (Throwable t) {
            FrameGrabber.Exception exception = new FrameGrabber.Exception("Failed to load " + VideoInputFrameGrabber.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public VideoInputFrameGrabber(int deviceNumber) {
        this.deviceNumber = 0;
        this.deviceNumber = deviceNumber;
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
    public int getImageWidth() {
        return this.myVideoInput == null ? super.getImageWidth() : this.myVideoInput.getWidth(this.deviceNumber);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getImageHeight() {
        return this.myVideoInput == null ? super.getImageHeight() : this.myVideoInput.getHeight(this.deviceNumber);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void start() throws FrameGrabber.Exception {
        start(-1);
    }

    public void start(int connection) throws FrameGrabber.Exception {
        int i;
        this.myVideoInput = new videoInput();
        if (this.frameRate > 0.0d) {
            this.myVideoInput.setIdealFramerate(this.deviceNumber, (int) this.frameRate);
        }
        if (!this.myVideoInput.setupDevice(this.deviceNumber, this.imageWidth > 0 ? this.imageWidth : 640, this.imageHeight > 0 ? this.imageHeight : 480, connection)) {
            this.myVideoInput = null;
            throw new FrameGrabber.Exception("videoInput.setupDevice() Error: Could not setup device.");
        }
        if (this.format != null && this.format.length() > 0) {
            if (this.format.equals("VI_NTSC_M")) {
                i = 0;
            } else if (this.format.equals("VI_PAL_B")) {
                i = 1;
            } else if (this.format.equals("VI_PAL_D")) {
                i = 2;
            } else if (this.format.equals("VI_PAL_G")) {
                i = 3;
            } else if (this.format.equals("VI_PAL_H")) {
                i = 4;
            } else if (this.format.equals("VI_PAL_I")) {
                i = 5;
            } else if (this.format.equals("VI_PAL_M")) {
                i = 6;
            } else if (this.format.equals("VI_PAL_N")) {
                i = 7;
            } else if (this.format.equals("VI_PAL_NC")) {
                i = 8;
            } else if (this.format.equals("VI_SECAM_B")) {
                i = 9;
            } else if (this.format.equals("VI_SECAM_D")) {
                i = 10;
            } else if (this.format.equals("VI_SECAM_G")) {
                i = 11;
            } else if (this.format.equals("VI_SECAM_H")) {
                i = 12;
            } else if (this.format.equals("VI_SECAM_K")) {
                i = 13;
            } else if (this.format.equals("VI_SECAM_K1")) {
                i = 14;
            } else if (this.format.equals("VI_SECAM_L")) {
                i = 15;
            } else if (this.format.equals("VI_NTSC_M_J")) {
                i = 16;
            } else {
                i = this.format.equals("VI_NTSC_433") ? 17 : -1;
            }
            int f = i;
            if (f >= 0 && !this.myVideoInput.setFormat(this.deviceNumber, f)) {
                throw new FrameGrabber.Exception("videoInput.setFormat() Error: Could not set format " + this.format + ".");
            }
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws FrameGrabber.Exception {
        if (this.myVideoInput != null) {
            this.myVideoInput.stopDevice(this.deviceNumber);
            this.myVideoInput = null;
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void trigger() throws FrameGrabber.Exception {
        if (this.myVideoInput == null) {
            throw new FrameGrabber.Exception("videoInput is null. (Has start() been called?)");
        }
        int w = this.myVideoInput.getWidth(this.deviceNumber);
        int h = this.myVideoInput.getHeight(this.deviceNumber);
        if (this.bgrImage == null || this.bgrImage.width() != w || this.bgrImage.height() != h) {
            this.bgrImage = IplImage.create(w, h, 8, 3);
            this.bgrImageData = this.bgrImage.imageData();
        }
        for (int i = 0; i < this.numBuffers + 1; i++) {
            this.myVideoInput.getPixels(this.deviceNumber, this.bgrImageData, false, true);
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws FrameGrabber.Exception {
        if (this.myVideoInput == null) {
            throw new FrameGrabber.Exception("videoInput is null. (Has start() been called?)");
        }
        int w = this.myVideoInput.getWidth(this.deviceNumber);
        int h = this.myVideoInput.getHeight(this.deviceNumber);
        if (this.bgrImage == null || this.bgrImage.width() != w || this.bgrImage.height() != h) {
            this.bgrImage = IplImage.create(w, h, 8, 3);
            this.bgrImageData = this.bgrImage.imageData();
        }
        if (!this.myVideoInput.getPixels(this.deviceNumber, this.bgrImageData, false, true)) {
            throw new FrameGrabber.Exception("videoInput.getPixels() Error: Could not get pixels.");
        }
        this.timestamp = System.nanoTime() / 1000;
        if (this.imageMode == FrameGrabber.ImageMode.GRAY) {
            if (this.grayImage == null) {
                this.grayImage = IplImage.create(w, h, 8, 1);
            }
            opencv_imgproc.cvCvtColor(this.bgrImage, this.grayImage, 6);
            return this.converter.convert(this.grayImage);
        }
        return this.converter.convert(this.bgrImage);
    }
}
