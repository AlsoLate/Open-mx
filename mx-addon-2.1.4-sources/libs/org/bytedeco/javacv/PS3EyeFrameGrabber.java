package org.bytedeco.javacv;

import cl.eye.CLCamera;
import java.io.File;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/PS3EyeFrameGrabber.class */
public class PS3EyeFrameGrabber extends FrameGrabber {
    private static FrameGrabber.Exception loadingException = null;
    CLCamera camera;
    int cameraIndex;
    int[] ps3_frame;
    byte[] ipl_frame;
    IplImage image_4ch;
    IplImage image_1ch;
    FrameConverter converter;
    String stat;
    String uuid;
    protected Triggered triggered;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/PS3EyeFrameGrabber$Triggered.class */
    protected enum Triggered {
        NO_TRIGGER,
        HAS_FRAME,
        NO_FRAME
    }

    public static String[] getDeviceDescriptions() throws FrameGrabber.Exception {
        tryLoad();
        String[] descriptions = new String[CLCamera.cameraCount()];
        for (int i = 0; i < descriptions.length; i++) {
            descriptions[i] = CLCamera.cameraUUID(i);
        }
        return descriptions;
    }

    public static PS3EyeFrameGrabber createDefault(File deviceFile) throws FrameGrabber.Exception {
        throw new FrameGrabber.Exception(PS3EyeFrameGrabber.class + " does not support device files.");
    }

    public static PS3EyeFrameGrabber createDefault(String devicePath) throws FrameGrabber.Exception {
        throw new FrameGrabber.Exception(PS3EyeFrameGrabber.class + " does not support device paths.");
    }

    public static PS3EyeFrameGrabber createDefault(int deviceNumber) throws FrameGrabber.Exception {
        return new PS3EyeFrameGrabber(deviceNumber);
    }

    public static void tryLoad() throws FrameGrabber.Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            CLCamera.IsLibraryLoaded();
        } catch (Throwable t) {
            FrameGrabber.Exception exception = new FrameGrabber.Exception("Failed to load " + PS3EyeFrameGrabber.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public PS3EyeFrameGrabber() throws FrameGrabber.Exception {
        this(0);
    }

    public PS3EyeFrameGrabber(int cameraIndex) throws FrameGrabber.Exception {
        this(cameraIndex, 640, 480, 60);
    }

    public PS3EyeFrameGrabber(int cameraIndex, int imageWidth, int imageHeight, int framerate) throws FrameGrabber.Exception {
        this(cameraIndex, 640, 480, 60, null);
    }

    public PS3EyeFrameGrabber(int cameraIndex, int imageWidth, int imageHeight, int framerate, Object applet) throws FrameGrabber.Exception {
        this.cameraIndex = 0;
        this.ps3_frame = null;
        this.ipl_frame = null;
        this.image_4ch = null;
        this.image_1ch = null;
        this.converter = new OpenCVFrameConverter.ToIplImage();
        this.triggered = Triggered.NO_TRIGGER;
        this.camera = null;
        if (!CLCamera.IsLibraryLoaded()) {
            throw new FrameGrabber.Exception("CLEye multicam dll not loaded");
        }
        this.camera = new CLCamera();
        this.cameraIndex = cameraIndex;
        this.stat = "created";
        this.uuid = CLCamera.cameraUUID(cameraIndex);
        if ((imageWidth == 640 && imageHeight == 480) || (imageWidth == 320 && imageHeight == 240)) {
            setImageWidth(imageWidth);
            setImageHeight(imageHeight);
            setImageMode(FrameGrabber.ImageMode.COLOR);
            setFrameRate(framerate);
            setTimeout(1 + (1000 / framerate));
            setBitsPerPixel(8);
            setTriggerMode(false);
            setNumBuffers(4);
            return;
        }
        throw new FrameGrabber.Exception("Only 640x480 or 320x240 images supported");
    }

    public static int getCameraCount() {
        return CLCamera.cameraCount();
    }

    public static String[] listPS3Cameras() {
        int no = getCameraCount();
        if (no > 0) {
            String[] uuids = new String[no];
            while (true) {
                no--;
                if (no < 0) {
                    return uuids;
                }
                uuids[no] = CLCamera.cameraUUID(no);
            }
        } else {
            return null;
        }
    }

    public IplImage makeImage(int[] frame) {
        this.image_4ch.getIntBuffer().put(this.ps3_frame);
        return this.image_4ch;
    }

    public int[] grab_raw() {
        if (this.camera.getCameraFrame(this.ps3_frame, this.timeout)) {
            return this.ps3_frame;
        }
        return null;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void trigger() throws FrameGrabber.Exception {
        for (int i = 0; i < this.numBuffers + 1; i++) {
            grab_raw();
        }
        int[] iArrGrab_raw = grab_raw();
        this.ps3_frame = iArrGrab_raw;
        if (iArrGrab_raw != null) {
            this.triggered = Triggered.HAS_FRAME;
            this.timestamp = System.nanoTime() / 1000;
        } else {
            this.triggered = Triggered.NO_FRAME;
        }
    }

    public IplImage grab_RGB4() {
        if (this.camera.getCameraFrame(this.ps3_frame, this.timeout)) {
            this.timestamp = System.nanoTime() / 1000;
            this.image_4ch.getIntBuffer().put(this.ps3_frame);
            return this.image_4ch;
        }
        return null;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws FrameGrabber.Exception {
        IplImage img;
        switch (this.triggered) {
            case NO_TRIGGER:
                img = grab_RGB4();
                break;
            case HAS_FRAME:
                this.triggered = Triggered.NO_TRIGGER;
                img = makeImage(this.ps3_frame);
                break;
            case NO_FRAME:
                this.triggered = Triggered.NO_TRIGGER;
                return null;
            default:
                throw new FrameGrabber.Exception("Int. error - unknown triggering state");
        }
        if (img != null && this.imageMode == FrameGrabber.ImageMode.GRAY) {
            opencv_imgproc.cvCvtColor(img, this.image_1ch, 7);
            img = this.image_1ch;
        }
        return this.converter.convert(img);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void start() throws FrameGrabber.Exception {
        if (this.ps3_frame == null) {
            this.ps3_frame = new int[this.imageWidth * this.imageHeight];
            this.image_4ch = IplImage.create(this.imageWidth, this.imageHeight, 8, 4);
            this.image_1ch = IplImage.create(this.imageWidth, this.imageHeight, 8, 1);
        }
        boolean b = this.camera.createCamera(this.cameraIndex, this.imageMode == FrameGrabber.ImageMode.GRAY ? CLCamera.CLEYE_MONO_PROCESSED : CLCamera.CLEYE_COLOR_PROCESSED, (this.imageWidth == 320 && this.imageHeight == 240) ? CLCamera.CLEYE_QVGA : CLCamera.CLEYE_VGA, (int) this.frameRate);
        if (!b) {
            throw new FrameGrabber.Exception("Low level createCamera() failed");
        }
        boolean b2 = this.camera.startCamera();
        if (!b2) {
            throw new FrameGrabber.Exception("Camera start() failed");
        }
        this.stat = "started";
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws FrameGrabber.Exception {
        boolean b = this.camera.stopCamera();
        if (!b) {
            throw new FrameGrabber.Exception("Camera stop() failed");
        }
        this.stat = "stopped";
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void release() {
        if (this.camera != null) {
            this.camera.dispose();
            this.camera = null;
        }
        if (this.image_4ch != null) {
            this.image_4ch.release();
            this.image_4ch = null;
        }
        if (this.image_1ch != null) {
            this.image_1ch.release();
            this.image_1ch = null;
        }
        if (this.ipl_frame != null) {
            this.ipl_frame = null;
        }
        if (this.ps3_frame != null) {
            this.ps3_frame = null;
        }
        this.stat = "released";
    }

    public void dispose() {
        release();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
    }

    public CLCamera getCamera() {
        return this.camera;
    }

    public String getUUID() {
        return this.uuid;
    }

    public String toString() {
        return "UUID=" + this.uuid + "; status=" + this.stat + "; timeout=" + this.timeout + "; " + (this.camera != null ? this.camera.toString() : "<no camera>");
    }

    public static void main(String[] argv) {
        String[] uuids = listPS3Cameras();
        for (int i = 0; i < uuids.length; i++) {
            System.out.println(i + ": " + uuids[i]);
        }
    }
}
