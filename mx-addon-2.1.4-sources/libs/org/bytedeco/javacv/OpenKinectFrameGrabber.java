package org.bytedeco.javacv;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.libfreenect.freenect_context;
import org.bytedeco.libfreenect.freenect_usb_context;
import org.bytedeco.libfreenect.global.freenect;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/OpenKinectFrameGrabber.class */
public class OpenKinectFrameGrabber extends FrameGrabber {
    private static FrameGrabber.Exception loadingException;
    private int deviceNumber;
    private boolean depth = false;
    private BytePointer rawDepthImageData = new BytePointer((Pointer) null);
    private BytePointer rawVideoImageData = new BytePointer((Pointer) null);
    private BytePointer rawIRImageData = new BytePointer((Pointer) null);
    private IplImage rawDepthImage = null;
    private IplImage rawVideoImage = null;
    private IplImage rawIRImage = null;
    private IplImage returnImage = null;
    private FrameConverter converter = new OpenCVFrameConverter.ToIplImage();
    private int[] timestamp = {0};
    private ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    private int depthFormat = -1;
    private int videoFormat = -1;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !OpenKinectFrameGrabber.class.desiredAssertionStatus();
        loadingException = null;
    }

    public static String[] getDeviceDescriptions() throws FrameGrabber.Exception {
        tryLoad();
        freenect_context ctx = new freenect_context((Pointer) null);
        int err = freenect.freenect_init(ctx, (freenect_usb_context) null);
        if (err < 0) {
            throw new FrameGrabber.Exception("freenect_init() Error " + err + ": Failed to init context.");
        }
        int count = freenect.freenect_num_devices(ctx);
        if (count < 0) {
            throw new FrameGrabber.Exception("freenect_num_devices() Error " + err + ": Failed to get number of devices.");
        }
        String[] descriptions = new String[count];
        for (int i = 0; i < descriptions.length; i++) {
            descriptions[i] = "Kinect #" + i;
        }
        int err2 = freenect.freenect_shutdown(ctx);
        if (err2 < 0) {
            throw new FrameGrabber.Exception("freenect_shutdown() Error " + err2 + ": Failed to shutdown context.");
        }
        return descriptions;
    }

    public static OpenKinectFrameGrabber createDefault(File deviceFile) throws FrameGrabber.Exception {
        throw new FrameGrabber.Exception(OpenKinectFrameGrabber.class + " does not support device files.");
    }

    public static OpenKinectFrameGrabber createDefault(String devicePath) throws FrameGrabber.Exception {
        throw new FrameGrabber.Exception(OpenKinectFrameGrabber.class + " does not support device paths.");
    }

    public static OpenKinectFrameGrabber createDefault(int deviceNumber) throws FrameGrabber.Exception {
        return new OpenKinectFrameGrabber(deviceNumber);
    }

    public static void tryLoad() throws FrameGrabber.Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            Loader.load(freenect.class);
        } catch (Throwable t) {
            FrameGrabber.Exception exception = new FrameGrabber.Exception("Failed to load " + OpenKinectFrameGrabber.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public OpenKinectFrameGrabber(int deviceNumber) {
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

    public ByteOrder getByteOrder() {
        return this.byteOrder;
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.byteOrder = byteOrder;
    }

    public int getDepthFormat() {
        return this.depthFormat;
    }

    public void setDepthFormat(int depthFormat) {
        this.depthFormat = depthFormat;
    }

    public int getVideoFormat() {
        return this.videoFormat;
    }

    public void setVideoFormat(int videoFormat) {
        this.videoFormat = videoFormat;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public double getGamma() {
        if (this.gamma == 0.0d) {
            return 2.2d;
        }
        return this.gamma;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void setImageMode(FrameGrabber.ImageMode imageMode) {
        if (imageMode != this.imageMode) {
            this.returnImage = null;
        }
        super.setImageMode(imageMode);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void start() throws FrameGrabber.Exception {
        this.depth = "depth".equalsIgnoreCase(this.format);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws FrameGrabber.Exception {
        freenect.freenect_sync_stop();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void trigger() throws FrameGrabber.Exception {
        for (int i = 0; i < this.numBuffers + 1; i++) {
            if (this.depth) {
                int fmt = this.depthFormat < 0 ? this.bpp : this.depthFormat;
                int err = freenect.freenect_sync_get_depth(this.rawDepthImageData, this.timestamp, this.deviceNumber, fmt);
                if (err != 0) {
                    throw new FrameGrabber.Exception("freenect_sync_get_depth() Error " + err + ": Failed to get depth synchronously.");
                }
            } else {
                int fmt2 = this.videoFormat < 0 ? this.bpp : this.videoFormat;
                int err2 = freenect.freenect_sync_get_video(this.rawVideoImageData, this.timestamp, this.deviceNumber, fmt2);
                if (err2 != 0) {
                    throw new FrameGrabber.Exception("freenect_sync_get_video() Error " + err2 + ": Failed to get video synchronously.");
                }
            }
        }
    }

    public IplImage grabDepth() throws FrameGrabber.Exception {
        int fmt = this.depthFormat < 0 ? this.bpp : this.depthFormat;
        int iplDepth = 16;
        int channels = 1;
        switch (fmt) {
            case 0:
            case 1:
            case 4:
            case 5:
                iplDepth = 16;
                channels = 1;
                break;
            case 2:
            case 3:
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
        }
        int err = freenect.freenect_sync_get_depth(this.rawDepthImageData, this.timestamp, this.deviceNumber, fmt);
        if (err != 0) {
            throw new FrameGrabber.Exception("freenect_sync_get_depth() Error " + err + ": Failed to get depth synchronously.");
        }
        if (this.rawDepthImage == null || this.rawDepthImage.width() != 640 || this.rawDepthImage.height() != 480) {
            this.rawDepthImage = IplImage.createHeader(640, 480, iplDepth, channels);
        }
        opencv_core.cvSetData(this.rawDepthImage, this.rawDepthImageData, ((640 * channels) * iplDepth) / 8);
        if (iplDepth > 8 && !ByteOrder.nativeOrder().equals(this.byteOrder)) {
            ByteBuffer bb = this.rawDepthImage.getByteBuffer();
            ShortBuffer in = bb.order(ByteOrder.BIG_ENDIAN).asShortBuffer();
            ShortBuffer out = bb.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
            out.put(in);
        }
        super.timestamp = this.timestamp[0];
        return this.rawDepthImage;
    }

    public IplImage grabVideo() throws FrameGrabber.Exception {
        int fmt = this.videoFormat < 0 ? this.bpp : this.videoFormat;
        int iplDepth = 8;
        int channels = 3;
        switch (fmt) {
            case 0:
                iplDepth = 8;
                channels = 3;
                break;
            case 1:
            case 2:
                iplDepth = 8;
                channels = 1;
                break;
            case 3:
                iplDepth = 16;
                channels = 1;
                break;
            case 4:
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
            case 5:
                iplDepth = 8;
                channels = 3;
                break;
            case 6:
                iplDepth = 8;
                channels = 2;
                break;
        }
        int err = freenect.freenect_sync_get_video(this.rawVideoImageData, this.timestamp, this.deviceNumber, fmt);
        if (err != 0) {
            throw new FrameGrabber.Exception("freenect_sync_get_video() Error " + err + ": Failed to get video synchronously.");
        }
        if (this.rawVideoImage == null || this.rawVideoImage.width() != 640 || this.rawVideoImage.height() != 480) {
            this.rawVideoImage = IplImage.createHeader(640, 480, iplDepth, channels);
        }
        opencv_core.cvSetData(this.rawVideoImage, this.rawVideoImageData, ((640 * channels) * iplDepth) / 8);
        if (iplDepth > 8 && !ByteOrder.nativeOrder().equals(this.byteOrder)) {
            ByteBuffer bb = this.rawVideoImage.getByteBuffer();
            ShortBuffer in = bb.order(ByteOrder.BIG_ENDIAN).asShortBuffer();
            ShortBuffer out = bb.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
            out.put(in);
        }
        if (channels == 3) {
            opencv_imgproc.cvCvtColor(this.rawVideoImage, this.rawVideoImage, 4);
        }
        super.timestamp = this.timestamp[0];
        return this.rawVideoImage;
    }

    public IplImage grabIR() throws FrameGrabber.Exception {
        int err = freenect.freenect_sync_get_video(this.rawIRImageData, this.timestamp, this.deviceNumber, 2);
        if (err != 0) {
            throw new FrameGrabber.Exception("freenect_sync_get_video() Error " + err + ": Failed to get video synchronously.");
        }
        if (this.rawIRImage == null || this.rawIRImage.width() != 640 || this.rawIRImage.height() != 480) {
            this.rawIRImage = IplImage.createHeader(640, 480, 8, 1);
        }
        opencv_core.cvSetData(this.rawIRImage, this.rawIRImageData, ((640 * 1) * 8) / 8);
        super.timestamp = this.timestamp[0];
        return this.rawIRImage;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws FrameGrabber.Exception {
        IplImage image = this.depth ? grabDepth() : grabVideo();
        int w = image.width();
        int h = image.height();
        int iplDepth = image.depth();
        int channels = image.nChannels();
        if (this.imageMode == FrameGrabber.ImageMode.COLOR && channels == 1) {
            if (this.returnImage == null) {
                this.returnImage = IplImage.create(w, h, iplDepth, 3);
            }
            opencv_imgproc.cvCvtColor(image, this.returnImage, 8);
            return this.converter.convert(this.returnImage);
        }
        if (this.imageMode == FrameGrabber.ImageMode.GRAY && channels == 3) {
            if (this.returnImage == null) {
                this.returnImage = IplImage.create(w, h, iplDepth, 1);
            }
            opencv_imgproc.cvCvtColor(image, this.returnImage, 6);
            return this.converter.convert(this.returnImage);
        }
        return this.converter.convert(image);
    }
}
