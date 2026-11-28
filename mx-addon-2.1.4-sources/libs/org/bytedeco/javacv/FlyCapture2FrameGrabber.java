package org.bytedeco.javacv;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import org.bytedeco.ffmpeg.global.avutil;
import org.bytedeco.flycapture.FlyCapture2.BusManager;
import org.bytedeco.flycapture.FlyCapture2.Camera;
import org.bytedeco.flycapture.FlyCapture2.CameraInfo;
import org.bytedeco.flycapture.FlyCapture2.Error;
import org.bytedeco.flycapture.FlyCapture2.FC2Config;
import org.bytedeco.flycapture.FlyCapture2.Image;
import org.bytedeco.flycapture.FlyCapture2.PGRGuid;
import org.bytedeco.flycapture.FlyCapture2.Property;
import org.bytedeco.flycapture.FlyCapture2.TimeStamp;
import org.bytedeco.flycapture.FlyCapture2.TriggerMode;
import org.bytedeco.flycapture.global.FlyCapture2;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FlyCapture2FrameGrabber.class */
public class FlyCapture2FrameGrabber extends FrameGrabber {
    private static FrameGrabber.Exception loadingException = null;
    public static final int INITIALIZE = 0;
    public static final int TRIGGER_INQ = 1328;
    public static final int IS_CAMERA_POWER = 1024;
    public static final int CAMERA_POWER = 1552;
    public static final int SOFTWARE_TRIGGER = 1580;
    public static final int SOFT_ASYNC_TRIGGER = 4140;
    public static final int IMAGE_DATA_FORMAT = 4168;
    private Camera camera;
    private CameraInfo cameraInfo;
    private IplImage temp_image;
    static final int VIDEOMODE_ANY = -1;
    private BusManager busMgr = new BusManager();
    private Image raw_image = new Image();
    private Image conv_image = new Image();
    private IplImage return_image = null;
    private FrameConverter converter = new OpenCVFrameConverter.ToIplImage();
    private final int[] regOut = new int[1];
    private final float[] outFloat = new float[1];
    private final float[] gammaOut = new float[1];

    public static String[] getDeviceDescriptions() throws FrameGrabber.Exception {
        tryLoad();
        BusManager busMgr = new BusManager();
        int[] numCameras = new int[1];
        busMgr.GetNumOfCameras(numCameras);
        String[] descriptions = new String[numCameras[0]];
        for (int i = 0; i < numCameras[0]; i++) {
            PGRGuid guid = new PGRGuid();
            Error error = busMgr.GetCameraFromIndex(i, guid);
            if (error.notEquals(0)) {
                PrintError(error);
                System.exit(-1);
            }
            Camera cam = new Camera();
            Error error2 = cam.Connect(guid);
            if (error2.notEquals(0)) {
                PrintError(error2);
            }
            CameraInfo camInfo = new CameraInfo();
            Error error3 = cam.GetCameraInfo(camInfo);
            if (error3.notEquals(0)) {
                PrintError(error3);
            }
            descriptions[i] = CameraInfo(camInfo);
        }
        return descriptions;
    }

    static void PrintError(Error error) {
        error.PrintErrorTrace();
    }

    static String CameraInfo(CameraInfo pCamInfo) {
        return "\n*** CAMERA INFORMATION ***\nSerial number - " + pCamInfo.serialNumber() + "\nCamera model - " + pCamInfo.modelName().getString() + "\nCamera vendor - " + pCamInfo.vendorName().getString() + "\nSensor - " + pCamInfo.sensorInfo().getString() + "\nResolution - " + pCamInfo.sensorResolution().getString() + "\nFirmware version - " + pCamInfo.firmwareVersion().getString() + "\nFirmware build time - " + pCamInfo.firmwareBuildTime().getString() + "\n";
    }

    public static FlyCapture2FrameGrabber createDefault(File deviceFile) throws FrameGrabber.Exception {
        return null;
    }

    public static FlyCapture2FrameGrabber createDefault(String devicePath) throws FrameGrabber.Exception {
        return null;
    }

    public static FlyCapture2FrameGrabber createDefault(int deviceNumber) throws FrameGrabber.Exception {
        return new FlyCapture2FrameGrabber(deviceNumber);
    }

    public static void tryLoad() throws FrameGrabber.Exception {
        if (loadingException != null) {
            loadingException.printStackTrace();
            throw loadingException;
        }
        try {
            Loader.load(FlyCapture2.class);
        } catch (Throwable t) {
            FrameGrabber.Exception exception = new FrameGrabber.Exception("Failed to load " + FlyCapture2FrameGrabber.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public FlyCapture2FrameGrabber(int deviceNumber) throws FrameGrabber.Exception {
        int[] numCameras = new int[1];
        this.busMgr.GetNumOfCameras(numCameras);
        PGRGuid guid = new PGRGuid();
        Error error = this.busMgr.GetCameraFromIndex(deviceNumber, guid);
        if (error.notEquals(0)) {
            PrintError(error);
            System.exit(-1);
        }
        this.camera = new Camera();
        Error error2 = this.camera.Connect(guid);
        if (error2.notEquals(0)) {
            PrintError(error2);
        }
        this.cameraInfo = new CameraInfo();
        Error error3 = this.camera.GetCameraInfo(this.cameraInfo);
        if (error3.notEquals(0)) {
            PrintError(error3);
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void release() throws FrameGrabber.Exception {
        if (this.camera != null) {
            stop();
            this.camera.Disconnect();
            this.camera = null;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public double getGamma() {
        if (Float.isNaN(this.gammaOut[0]) || Float.isInfinite(this.gammaOut[0]) || this.gammaOut[0] == 0.0f) {
            return 2.2d;
        }
        return this.gammaOut[0];
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getImageWidth() {
        return this.return_image == null ? super.getImageWidth() : this.return_image.width();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public int getImageHeight() {
        return this.return_image == null ? super.getImageHeight() : this.return_image.height();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public double getFrameRate() {
        if (this.camera == null || this.camera.isNull()) {
            return super.getFrameRate();
        }
        IntPointer videoMode = new IntPointer(1L);
        IntPointer frameRate = new IntPointer(1L);
        this.camera.GetVideoModeAndFrameRate(videoMode, frameRate);
        return frameRate.get(0L);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void setImageMode(FrameGrabber.ImageMode imageMode) {
        if (imageMode != this.imageMode) {
            this.temp_image = null;
            this.return_image = null;
        }
        super.setImageMode(imageMode);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void start() throws FrameGrabber.Exception {
        int reg;
        if (this.frameRate > 0.0d && this.frameRate > 1.876d && this.frameRate > 3.76d && this.frameRate > 7.51d && this.frameRate > 15.01d && this.frameRate > 30.01d && this.frameRate > 60.01d && this.frameRate > 120.01d && this.frameRate <= 240.01d) {
        }
        if (this.imageMode == FrameGrabber.ImageMode.COLOR || this.imageMode == FrameGrabber.ImageMode.RAW) {
            if (this.imageWidth > 0 && this.imageHeight > 0) {
                if ((this.imageWidth <= 640 && this.imageHeight <= 480) || ((this.imageWidth > 800 || this.imageHeight > 600) && ((this.imageWidth <= 1024 && this.imageHeight <= 768) || ((this.imageWidth > 1280 || this.imageHeight > 960) && this.imageWidth <= 1600 && this.imageHeight <= 1200)))) {
                }
            }
        } else if (this.imageMode == FrameGrabber.ImageMode.GRAY) {
            if (this.imageWidth > 0 && this.imageHeight > 0) {
                if (this.imageWidth <= 640 && this.imageHeight <= 480) {
                    int i = this.bpp > 8 ? 6 : 5;
                } else if (this.imageWidth <= 800 && this.imageHeight <= 600) {
                    int i2 = this.bpp > 8 ? 10 : 9;
                } else if (this.imageWidth <= 1024 && this.imageHeight <= 768) {
                    int i3 = this.bpp > 8 ? 14 : 13;
                } else if (this.imageWidth <= 1280 && this.imageHeight <= 960) {
                    int i4 = this.bpp > 8 ? 18 : 17;
                } else if (this.imageWidth <= 1600 && this.imageHeight <= 1200) {
                    int i5 = this.bpp > 8 ? 22 : 21;
                }
            }
        }
        TriggerMode tm = new TriggerMode();
        Error error = this.camera.GetTriggerMode(tm);
        if (error.notEquals(0)) {
            PrintError(error);
            throw new FrameGrabber.Exception("GetTriggerMode() Error " + error.GetDescription());
        }
        tm.onOff(this.triggerMode);
        tm.source(7);
        tm.mode(14);
        tm.parameter(0);
        if (this.camera.SetTriggerMode(tm).notEquals(0)) {
            tm.onOff(true);
            tm.source(7);
            tm.mode(0);
            tm.parameter(0);
            Error error2 = this.camera.SetTriggerMode(tm);
            if (error2.notEquals(0)) {
                PrintError(error2);
                throw new FrameGrabber.Exception("SetTriggerMode() Error " + error2.GetDescription());
            }
        }
        if (this.triggerMode) {
            waitForTriggerReady();
        }
        Error error3 = this.camera.ReadRegister(IMAGE_DATA_FORMAT, this.regOut);
        if (error3.notEquals(0)) {
            PrintError(error3);
            throw new FrameGrabber.Exception("ReadRegister(IMAGE_DATA_FORMAT, regOut) Error " + error3.GetDescription());
        }
        if (ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN)) {
            reg = this.regOut[0] | 1;
        } else {
            reg = this.regOut[0] & (-2);
        }
        Error error4 = this.camera.WriteRegister(IMAGE_DATA_FORMAT, reg);
        if (error4.notEquals(0)) {
            PrintError(error4);
            throw new FrameGrabber.Exception("WriteRegister(IMAGE_DATA_FORMAT, reg) Error " + error4.GetDescription());
        }
        Property gammaProp = new Property(6);
        if (this.gamma != 0.0d) {
            Error error5 = this.camera.GetProperty(gammaProp);
            if (error5.notEquals(0)) {
                throw new FrameGrabber.Exception("GetProperty(gammaProp) Error " + error5.GetDescription());
            }
            gammaProp.onOff(true);
            gammaProp.absControl(true);
            gammaProp.absValue((float) this.gamma);
            this.camera.SetProperty(gammaProp);
            Error error6 = this.camera.SetProperty(gammaProp);
            if (error6.notEquals(0)) {
                PrintError(error6);
                throw new FrameGrabber.Exception("SetProperty(gammaProp) Error " + error6.GetDescription());
            }
        }
        if (this.camera.GetProperty(gammaProp).notEquals(0)) {
            this.gammaOut[0] = 2.2f;
        } else {
            this.gammaOut[0] = gammaProp.absValue();
        }
        Error error7 = this.camera.StartCapture();
        if (error7.notEquals(0)) {
            PrintError(error7);
            throw new FrameGrabber.Exception("StartCapture() Error " + error7.GetDescription());
        }
        FC2Config config = new FC2Config();
        Error error8 = this.camera.GetConfiguration(config);
        if (error8.notEquals(0)) {
            PrintError(error8);
            throw new FrameGrabber.Exception("GetConfiguration() Error " + error8.GetDescription());
        }
        config.grabTimeout(this.timeout);
        Error error9 = this.camera.SetConfiguration(config);
        if (error9.notEquals(0)) {
            PrintError(error9);
            throw new FrameGrabber.Exception("SetConfiguration() Error " + error9.GetDescription());
        }
    }

    private void waitForTriggerReady() throws FrameGrabber.Exception {
        long time = System.currentTimeMillis();
        do {
            Error error = this.camera.ReadRegister(SOFTWARE_TRIGGER, this.regOut);
            if (error.notEquals(0)) {
                PrintError(error);
                throw new FrameGrabber.Exception("GetTriggerMode() Error " + error.GetDescription());
            }
            if (System.currentTimeMillis() - time > this.timeout) {
                return;
            }
        } while ((this.regOut[0] >>> 31) != 0);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws FrameGrabber.Exception {
        Error error = this.camera.StopCapture();
        if (error.notEquals(0)) {
            PrintError(error);
            throw new FrameGrabber.Exception("flycapture camera StopCapture() Error " + error);
        }
        this.temp_image = null;
        this.return_image = null;
        this.timestamp = 0L;
        this.frameNumber = 0;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void trigger() throws FrameGrabber.Exception {
        waitForTriggerReady();
        Error error = this.camera.FireSoftwareTrigger();
        if (error.notEquals(0)) {
            throw new FrameGrabber.Exception("flycaptureSetCameraRegister() Error " + error);
        }
    }

    private int getNumChannels(int pixelFormat) {
        switch (pixelFormat) {
            case Integer.MIN_VALUE:
            case 2097152:
            case 4194304:
            case 16777216:
            case 67108864:
                return 1;
            case -2147483640:
            case 8388608:
            case avutil.AV_CPU_FLAG_SLOW_GATHER /* 33554432 */:
            case avutil.AV_CPU_FLAG_AVXSLOW /* 134217728 */:
                return 3;
            case 268435456:
            case 536870912:
            case 1073741824:
            default:
                return -1;
            case 1073741832:
                return 4;
        }
    }

    private int getDepth(int pixelFormat) {
        switch (pixelFormat) {
            case Integer.MIN_VALUE:
            case -2147483640:
            case 4194304:
            case avutil.AV_CPU_FLAG_AVXSLOW /* 134217728 */:
            case 1073741832:
                return 8;
            case 2097152:
            case avutil.AV_CPU_FLAG_SLOW_GATHER /* 33554432 */:
            case 67108864:
                return 16;
            case 8388608:
            case 16777216:
                return -2147483632;
            case 268435456:
            case 536870912:
            case 1073741824:
            default:
                return 8;
        }
    }

    private void setPixelFormat(Image image, int pixelFormat) {
        image.SetDimensions(image.GetRows(), image.GetCols(), image.GetStride(), pixelFormat, image.GetBayerTileFormat());
    }

    private void setStride(Image image, int stride) {
        image.SetDimensions(image.GetRows(), image.GetCols(), stride, image.GetPixelFormat(), image.GetBayerTileFormat());
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws FrameGrabber.Exception {
        int i;
        int i2;
        Error error = this.camera.RetrieveBuffer(this.raw_image);
        if (error.notEquals(0)) {
            throw new FrameGrabber.Exception("flycaptureGrabImage2() Error " + error + " (Has start() been called?)");
        }
        int w = this.raw_image.GetCols();
        int h = this.raw_image.GetRows();
        int format = this.raw_image.GetPixelFormat();
        int depth = getDepth(format);
        int stride = this.raw_image.GetStride();
        int size = h * stride;
        int numChannels = getNumChannels(format);
        Error error2 = this.camera.ReadRegister(IMAGE_DATA_FORMAT, this.regOut);
        if (error2.notEquals(0)) {
            throw new FrameGrabber.Exception("flycaptureGetCameraRegister() Error " + error2);
        }
        ByteOrder frameEndian = (this.regOut[0] & 1) != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN;
        boolean alreadySwapped = false;
        boolean colorbayer = this.raw_image.GetBayerTileFormat() != 0;
        boolean colorrgb = format == 134217728 || format == 33554432 || format == -2147483640 || format == 1073741832;
        boolean coloryuv = format == 1073741824 || format == 536870912 || format == 268435456;
        BytePointer imageData = this.raw_image.GetData().capacity(this.raw_image.GetDataSize());
        if ((depth == 8 || frameEndian.equals(ByteOrder.nativeOrder())) && (this.imageMode == FrameGrabber.ImageMode.RAW || ((this.imageMode == FrameGrabber.ImageMode.COLOR && numChannels == 3) || (this.imageMode == FrameGrabber.ImageMode.GRAY && numChannels == 1 && !colorbayer)))) {
            if (this.return_image == null) {
                this.return_image = IplImage.createHeader(w, h, depth, numChannels);
            }
            this.return_image.widthStep(stride);
            this.return_image.imageSize(size);
            this.return_image.imageData(imageData);
        } else {
            if (this.return_image == null) {
                this.return_image = IplImage.create(w, h, depth, this.imageMode == FrameGrabber.ImageMode.COLOR ? 3 : 1);
            }
            if (this.temp_image == null) {
                if (this.imageMode == FrameGrabber.ImageMode.COLOR && ((numChannels > 1 || depth > 8) && !coloryuv && !colorbayer)) {
                    this.temp_image = IplImage.create(w, h, depth, numChannels);
                } else if (this.imageMode == FrameGrabber.ImageMode.GRAY && colorbayer) {
                    this.temp_image = IplImage.create(w, h, depth, 3);
                } else if (this.imageMode == FrameGrabber.ImageMode.GRAY && colorrgb) {
                    this.temp_image = IplImage.createHeader(w, h, depth, 3);
                } else if (this.imageMode == FrameGrabber.ImageMode.COLOR && numChannels == 1 && !coloryuv && !colorbayer) {
                    this.temp_image = IplImage.createHeader(w, h, depth, 1);
                } else {
                    this.temp_image = this.return_image;
                }
            }
            setStride(this.conv_image, this.temp_image.widthStep());
            this.conv_image.SetData(this.temp_image.imageData(), this.temp_image.width() * this.temp_image.height() * this.temp_image.depth());
            if (depth == 8) {
                Image image = this.conv_image;
                if (this.imageMode == FrameGrabber.ImageMode.RAW) {
                    i2 = 4194304;
                } else {
                    i2 = this.temp_image.nChannels() == 1 ? Integer.MIN_VALUE : -2147483640;
                }
                setPixelFormat(image, i2);
            } else {
                Image image2 = this.conv_image;
                if (this.imageMode == FrameGrabber.ImageMode.RAW) {
                    i = 2097152;
                } else {
                    i = this.temp_image.nChannels() == 1 ? 67108864 : avutil.AV_CPU_FLAG_SLOW_GATHER;
                }
                setPixelFormat(image2, i);
            }
            if (depth != 8 && this.conv_image.GetPixelFormat() == format && this.conv_image.GetStride() == stride) {
                ShortBuffer in = imageData.asByteBuffer().order(frameEndian).asShortBuffer();
                ShortBuffer out = this.temp_image.getByteBuffer().order(ByteOrder.nativeOrder()).asShortBuffer();
                out.put(in);
                alreadySwapped = true;
            } else if ((this.imageMode == FrameGrabber.ImageMode.GRAY && colorrgb) || (this.imageMode == FrameGrabber.ImageMode.COLOR && numChannels == 1 && !coloryuv && !colorbayer)) {
                this.temp_image.widthStep(stride);
                this.temp_image.imageSize(size);
                this.temp_image.imageData(imageData);
            } else if (!colorrgb && (colorbayer || coloryuv || numChannels > 1)) {
                Error error3 = this.raw_image.Convert(this.conv_image);
                if (error3.notEquals(0)) {
                    PrintError(error3);
                    throw new FrameGrabber.Exception("raw_image.Convert Error " + error3);
                }
            }
            if (!alreadySwapped && depth != 8 && !frameEndian.equals(ByteOrder.nativeOrder())) {
                ByteBuffer bb = this.temp_image.getByteBuffer();
                ShortBuffer in2 = bb.order(frameEndian).asShortBuffer();
                ShortBuffer out2 = bb.order(ByteOrder.nativeOrder()).asShortBuffer();
                out2.put(in2);
            }
            if (this.imageMode == FrameGrabber.ImageMode.COLOR && numChannels == 1 && !coloryuv && !colorbayer) {
                opencv_imgproc.cvCvtColor(this.temp_image, this.return_image, 8);
            } else if (this.imageMode == FrameGrabber.ImageMode.GRAY && (colorbayer || colorrgb)) {
                opencv_imgproc.cvCvtColor(this.temp_image, this.return_image, 6);
            }
        }
        int bayerFormat = this.cameraInfo.bayerTileFormat();
        switch (bayerFormat) {
            case 1:
                this.sensorPattern = 0L;
                break;
            case 2:
                this.sensorPattern = 1L;
                break;
            case 3:
                this.sensorPattern = 4294967296L;
                break;
            case 4:
                this.sensorPattern = FrameGrabber.SENSOR_PATTERN_BGGR;
                break;
            default:
                this.sensorPattern = -1L;
                break;
        }
        TimeStamp timeStamp = this.raw_image.GetTimeStamp();
        this.timestamp = (timeStamp.seconds() * 1000000) + ((long) timeStamp.microSeconds());
        return this.converter.convert(this.return_image);
    }
}
