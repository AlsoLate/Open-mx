package org.bytedeco.javacv;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.libdc1394.dc1394_t;
import org.bytedeco.libdc1394.dc1394camera_id_t;
import org.bytedeco.libdc1394.dc1394camera_list_t;
import org.bytedeco.libdc1394.dc1394camera_t;
import org.bytedeco.libdc1394.dc1394video_frame_t;
import org.bytedeco.libdc1394.presets.dc1394;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/DC1394FrameGrabber.class */
public class DC1394FrameGrabber extends FrameGrabber {
    private static FrameGrabber.Exception loadingException;
    private static final boolean linux;
    private dc1394_t d;
    private dc1394camera_t camera;
    private dc1394.pollfd fds;
    private boolean oneShotMode;
    private boolean resetDone;
    private dc1394video_frame_t[] raw_image;
    private dc1394video_frame_t conv_image;
    private dc1394video_frame_t frame;
    private dc1394video_frame_t enqueue_image;
    private IplImage temp_image;
    private IplImage return_image;
    private FrameConverter converter;
    private final int[] out;
    private final float[] outFloat;
    private final float[] gammaOut;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !DC1394FrameGrabber.class.desiredAssertionStatus();
        loadingException = null;
        linux = Loader.getPlatform().startsWith("linux");
    }

    public static String[] getDeviceDescriptions() throws FrameGrabber.Exception {
        tryLoad();
        dc1394_t d = org.bytedeco.libdc1394.global.dc1394.dc1394_new();
        if (d == null) {
            throw new FrameGrabber.Exception("dc1394_new() Error: Failed to initialize libdc1394.");
        }
        dc1394camera_list_t list = new dc1394camera_list_t((Pointer) null);
        int err = org.bytedeco.libdc1394.global.dc1394.dc1394_camera_enumerate(d, list);
        if (err != 0) {
            throw new FrameGrabber.Exception("dc1394_camera_enumerate() Error " + err + ": Failed to enumerate cameras.");
        }
        int num = list.num();
        String[] descriptions = new String[num];
        if (num > 0) {
            dc1394camera_id_t ids = list.ids();
            for (int i = 0; i < num; i++) {
                ids.position(i);
                dc1394camera_t camera = org.bytedeco.libdc1394.global.dc1394.dc1394_camera_new_unit(d, ids.guid(), ids.unit());
                if (camera == null) {
                    throw new FrameGrabber.Exception("dc1394_camera_new_unit() Error: Failed to initialize camera with GUID 0x" + Long.toHexString(ids.guid()) + " / " + camera.unit() + ".");
                }
                descriptions[i] = camera.vendor().getString() + " " + camera.model().getString() + " 0x" + Long.toHexString(camera.guid()) + " / " + camera.unit();
                org.bytedeco.libdc1394.global.dc1394.dc1394_camera_free(camera);
            }
        }
        org.bytedeco.libdc1394.global.dc1394.dc1394_camera_free_list(list);
        org.bytedeco.libdc1394.global.dc1394.dc1394_free(d);
        return descriptions;
    }

    public static DC1394FrameGrabber createDefault(File deviceFile) throws FrameGrabber.Exception {
        throw new FrameGrabber.Exception(DC1394FrameGrabber.class + " does not support device files.");
    }

    public static DC1394FrameGrabber createDefault(String devicePath) throws FrameGrabber.Exception {
        throw new FrameGrabber.Exception(DC1394FrameGrabber.class + " does not support device paths.");
    }

    public static DC1394FrameGrabber createDefault(int deviceNumber) throws FrameGrabber.Exception {
        return new DC1394FrameGrabber(deviceNumber);
    }

    public static void tryLoad() throws FrameGrabber.Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            Loader.load(org.bytedeco.libdc1394.global.dc1394.class);
        } catch (Throwable t) {
            FrameGrabber.Exception exception = new FrameGrabber.Exception("Failed to load " + DC1394FrameGrabber.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public DC1394FrameGrabber(int deviceNumber) throws FrameGrabber.Exception {
        this.d = null;
        this.camera = null;
        this.fds = linux ? new dc1394.pollfd() : null;
        this.oneShotMode = false;
        this.resetDone = false;
        this.raw_image = new dc1394video_frame_t[]{new dc1394video_frame_t((Pointer) null), new dc1394video_frame_t((Pointer) null)};
        this.conv_image = new dc1394video_frame_t();
        this.frame = null;
        this.enqueue_image = null;
        this.return_image = null;
        this.converter = new OpenCVFrameConverter.ToIplImage();
        this.out = new int[1];
        this.outFloat = new float[1];
        this.gammaOut = new float[1];
        this.d = org.bytedeco.libdc1394.global.dc1394.dc1394_new();
        dc1394camera_list_t list = new dc1394camera_list_t((Pointer) null);
        int err = org.bytedeco.libdc1394.global.dc1394.dc1394_camera_enumerate(this.d, list);
        if (err != 0) {
            throw new FrameGrabber.Exception("dc1394_camera_enumerate() Error " + err + ": Failed to enumerate cameras.");
        }
        int num = list.num();
        if (num <= deviceNumber) {
            throw new FrameGrabber.Exception("DC1394Grabber() Error: Camera number " + deviceNumber + " not found. There are only " + num + " devices.");
        }
        dc1394camera_id_t ids = list.ids().position(deviceNumber);
        this.camera = org.bytedeco.libdc1394.global.dc1394.dc1394_camera_new_unit(this.d, ids.guid(), ids.unit());
        if (this.camera == null) {
            throw new FrameGrabber.Exception("dc1394_camera_new_unit() Error: Failed to initialize camera with GUID 0x" + Long.toHexString(ids.guid()) + " / " + this.camera.unit() + ".");
        }
        org.bytedeco.libdc1394.global.dc1394.dc1394_camera_free_list(list);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void release() throws FrameGrabber.Exception {
        if (this.camera != null) {
            stop();
            org.bytedeco.libdc1394.global.dc1394.dc1394_camera_free(this.camera);
            this.camera = null;
        }
        if (this.d != null) {
            org.bytedeco.libdc1394.global.dc1394.dc1394_free(this.d);
            this.d = null;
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
        if (this.camera == null) {
            return super.getFrameRate();
        }
        if (org.bytedeco.libdc1394.global.dc1394.dc1394_feature_get_absolute_value(this.camera, 431, this.outFloat) != 0) {
            org.bytedeco.libdc1394.global.dc1394.dc1394_video_get_framerate(this.camera, this.out);
            org.bytedeco.libdc1394.global.dc1394.dc1394_framerate_as_float(this.out[0], this.outFloat);
        }
        return this.outFloat[0];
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
        start(true, true);
    }

    public void start(boolean tryReset, boolean try1394b) throws FrameGrabber.Exception {
        int err;
        int err2;
        int err3;
        int c = -1;
        if (this.imageMode == FrameGrabber.ImageMode.COLOR || this.imageMode == FrameGrabber.ImageMode.RAW) {
            if (this.imageWidth <= 0 || this.imageHeight <= 0) {
                c = -1;
            } else if (this.imageWidth <= 640 && this.imageHeight <= 480) {
                c = 68;
            } else if (this.imageWidth <= 800 && this.imageHeight <= 600) {
                c = 72;
            } else if (this.imageWidth <= 1024 && this.imageHeight <= 768) {
                c = 75;
            } else if (this.imageWidth <= 1280 && this.imageHeight <= 960) {
                c = 80;
            } else if (this.imageWidth <= 1600 && this.imageHeight <= 1200) {
                c = 83;
            }
        } else if (this.imageMode == FrameGrabber.ImageMode.GRAY) {
            if (this.imageWidth <= 0 || this.imageHeight <= 0) {
                c = -1;
            } else if (this.imageWidth <= 640 && this.imageHeight <= 480) {
                c = this.bpp > 8 ? 70 : 69;
            } else if (this.imageWidth <= 800 && this.imageHeight <= 600) {
                c = this.bpp > 8 ? 77 : 73;
            } else if (this.imageWidth <= 1024 && this.imageHeight <= 768) {
                c = this.bpp > 8 ? 78 : 76;
            } else if (this.imageWidth <= 1280 && this.imageHeight <= 960) {
                c = this.bpp > 8 ? 85 : 81;
            } else if (this.imageWidth <= 1600 && this.imageHeight <= 1200) {
                c = this.bpp > 8 ? 86 : 84;
            }
        }
        if (c == -1) {
            org.bytedeco.libdc1394.global.dc1394.dc1394_video_get_mode(this.camera, this.out);
            c = this.out[0];
        }
        int f = -1;
        if (this.frameRate <= 0.0d) {
            f = -1;
        } else if (this.frameRate <= 1.876d) {
            f = 32;
        } else if (this.frameRate <= 3.76d) {
            f = 33;
        } else if (this.frameRate <= 7.51d) {
            f = 34;
        } else if (this.frameRate <= 15.01d) {
            f = 35;
        } else if (this.frameRate <= 30.01d) {
            f = 36;
        } else if (this.frameRate <= 60.01d) {
            f = 37;
        } else if (this.frameRate <= 120.01d) {
            f = 38;
        } else if (this.frameRate <= 240.01d) {
            f = 39;
        }
        if (f == -1) {
            org.bytedeco.libdc1394.global.dc1394.dc1394_video_get_framerate(this.camera, this.out);
            f = this.out[0];
        }
        try {
            try {
                this.oneShotMode = false;
                if (this.triggerMode) {
                    int err4 = org.bytedeco.libdc1394.global.dc1394.dc1394_external_trigger_set_power(this.camera, 1);
                    if (err4 != 0) {
                        this.oneShotMode = true;
                    } else {
                        int err5 = org.bytedeco.libdc1394.global.dc1394.dc1394_external_trigger_set_mode(this.camera, 390);
                        if (err5 != 0) {
                            org.bytedeco.libdc1394.global.dc1394.dc1394_external_trigger_set_mode(this.camera, 384);
                        }
                        int err6 = org.bytedeco.libdc1394.global.dc1394.dc1394_external_trigger_set_source(this.camera, 580);
                        if (err6 != 0) {
                            this.oneShotMode = true;
                            org.bytedeco.libdc1394.global.dc1394.dc1394_external_trigger_set_power(this.camera, 0);
                        }
                    }
                }
                int err7 = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_operation_mode(this.camera, 480);
                if (try1394b) {
                    err7 = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_operation_mode(this.camera, 481);
                    if (err7 == 0) {
                        err7 = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_iso_speed(this.camera, 3);
                    }
                }
                if ((err7 != 0 || !try1394b) && (err = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_iso_speed(this.camera, 2)) != 0) {
                    throw new FrameGrabber.Exception("dc1394_video_set_iso_speed() Error " + err + ": Could not set maximum iso speed.");
                }
                int err8 = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_mode(this.camera, c);
                if (err8 != 0) {
                    throw new FrameGrabber.Exception("dc1394_video_set_mode() Error " + err8 + ": Could not set video mode.");
                }
                if (org.bytedeco.libdc1394.global.dc1394.dc1394_is_video_mode_scalable(c) == 1) {
                    int err9 = org.bytedeco.libdc1394.global.dc1394.dc1394_format7_set_roi(this.camera, c, -1, -1, -1, -1, -1, -1);
                    if (err9 != 0) {
                        throw new FrameGrabber.Exception("dc1394_format7_set_roi() Error " + err9 + ": Could not set format7 mode.");
                    }
                } else {
                    int err10 = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_framerate(this.camera, f);
                    if (err10 != 0) {
                        throw new FrameGrabber.Exception("dc1394_video_set_framerate() Error " + err10 + ": Could not set framerate.");
                    }
                }
                int err11 = org.bytedeco.libdc1394.global.dc1394.dc1394_capture_setup(this.camera, this.numBuffers, 4);
                if (err11 != 0) {
                    throw new FrameGrabber.Exception("dc1394_capture_setup() Error " + err11 + ": Could not setup camera-\nmake sure that the video mode and framerate are\nsupported by your camera.");
                }
                if (this.gamma != 0.0d && (err3 = org.bytedeco.libdc1394.global.dc1394.dc1394_feature_set_absolute_value(this.camera, 422, (float) this.gamma)) != 0) {
                    throw new FrameGrabber.Exception("dc1394_feature_set_absolute_value() Error " + err3 + ": Could not set gamma.");
                }
                int err12 = org.bytedeco.libdc1394.global.dc1394.dc1394_feature_get_absolute_value(this.camera, 422, this.gammaOut);
                if (err12 != 0) {
                    this.gammaOut[0] = 2.2f;
                }
                if (linux) {
                    this.fds.fd(org.bytedeco.libdc1394.global.dc1394.dc1394_capture_get_fileno(this.camera));
                }
                if (!this.oneShotMode && (err2 = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_transmission(this.camera, 1)) != 0) {
                    throw new FrameGrabber.Exception("dc1394_video_set_transmission() Error " + err2 + ": Could not start camera iso transmission.");
                }
                this.resetDone = false;
                if (linux && try1394b) {
                    if (this.triggerMode) {
                        trigger();
                    }
                    this.fds.events((short) 1);
                    if (org.bytedeco.libdc1394.global.dc1394.poll(this.fds, 1L, this.timeout) == 0) {
                        stop();
                        start(tryReset, false);
                    } else if (this.triggerMode) {
                        grab();
                        enqueue();
                    }
                }
            } catch (FrameGrabber.Exception e) {
                if (tryReset && !this.resetDone) {
                    try {
                        org.bytedeco.libdc1394.global.dc1394.dc1394_reset_bus(this.camera);
                        Thread.sleep(100L);
                        this.resetDone = true;
                        start(false, try1394b);
                        this.resetDone = false;
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        throw new FrameGrabber.Exception("dc1394_reset_bus() Error: Could not reset bus and try to start again.", ex);
                    }
                } else {
                    throw e;
                }
            }
        } catch (Throwable th) {
            this.resetDone = false;
            throw th;
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws FrameGrabber.Exception {
        int err;
        this.enqueue_image = null;
        this.temp_image = null;
        this.return_image = null;
        this.timestamp = 0L;
        this.frameNumber = 0;
        int err2 = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_transmission(this.camera, 0);
        if (err2 != 0) {
            throw new FrameGrabber.Exception("dc1394_video_set_transmission() Error " + err2 + ": Could not stop the camera?");
        }
        int err3 = org.bytedeco.libdc1394.global.dc1394.dc1394_capture_stop(this.camera);
        if (err3 != 0 && err3 != -10) {
            throw new FrameGrabber.Exception("dc1394_capture_stop() Error " + err3 + ": Could not stop the camera?");
        }
        if (org.bytedeco.libdc1394.global.dc1394.dc1394_external_trigger_get_mode(this.camera, this.out) == 0 && this.out[0] >= 384 && (err = org.bytedeco.libdc1394.global.dc1394.dc1394_external_trigger_set_power(this.camera, 0)) != 0) {
            throw new FrameGrabber.Exception("dc1394_external_trigger_set_power() Error " + err + ": Could not switch off external trigger.");
        }
    }

    private void enqueue() throws FrameGrabber.Exception {
        enqueue(this.enqueue_image);
        this.enqueue_image = null;
    }

    private void enqueue(dc1394video_frame_t image) throws FrameGrabber.Exception {
        int err;
        if (image != null && (err = org.bytedeco.libdc1394.global.dc1394.dc1394_capture_enqueue(this.camera, image)) != 0) {
            throw new FrameGrabber.Exception("dc1394_capture_enqueue() Error " + err + ": Could not release a frame.");
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void trigger() throws FrameGrabber.Exception {
        enqueue();
        if (this.oneShotMode) {
            int err = org.bytedeco.libdc1394.global.dc1394.dc1394_video_set_one_shot(this.camera, 1);
            if (err != 0) {
                throw new FrameGrabber.Exception("dc1394_video_set_one_shot() Error " + err + ": Could not set camera into one-shot mode.");
            }
            return;
        }
        long time = System.currentTimeMillis();
        do {
            org.bytedeco.libdc1394.global.dc1394.dc1394_software_trigger_get_power(this.camera, this.out);
            if (System.currentTimeMillis() - time > this.timeout) {
                break;
            }
        } while (this.out[0] == 1);
        int err2 = org.bytedeco.libdc1394.global.dc1394.dc1394_software_trigger_set_power(this.camera, 1);
        if (err2 != 0) {
            throw new FrameGrabber.Exception("dc1394_software_trigger_set_power() Error " + err2 + ": Could not trigger camera.");
        }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws FrameGrabber.Exception {
        int i;
        int err;
        int i2;
        enqueue();
        if (linux) {
            this.fds.events((short) 1);
            if (org.bytedeco.libdc1394.global.dc1394.poll(this.fds, 1L, this.timeout) == 0) {
                throw new FrameGrabber.Exception("poll() Error: Timeout occured. (Has start() been called?)");
            }
        }
        int i3 = 0;
        int err2 = org.bytedeco.libdc1394.global.dc1394.dc1394_capture_dequeue(this.camera, 672, this.raw_image[0]);
        if (err2 != 0) {
            throw new FrameGrabber.Exception("dc1394_capture_dequeue(WAIT) Error " + err2 + ": Could not capture a frame. (Has start() been called?)");
        }
        int numDequeued = 0;
        while (!this.raw_image[i3].isNull()) {
            enqueue();
            this.enqueue_image = this.raw_image[i3];
            i3 = (i3 + 1) % 2;
            numDequeued++;
            int err3 = org.bytedeco.libdc1394.global.dc1394.dc1394_capture_dequeue(this.camera, 673, this.raw_image[i3]);
            if (err3 != 0) {
                throw new FrameGrabber.Exception("dc1394_capture_dequeue(POLL) Error " + err3 + ": Could not capture a frame.");
            }
        }
        this.frame = this.raw_image[(i3 + 1) % 2];
        int w = this.frame.size(0);
        int h = this.frame.size(1);
        int depth = this.frame.data_depth();
        int iplDepth = 0;
        switch (depth) {
            case 8:
                iplDepth = 8;
                break;
            case 16:
                iplDepth = 16;
                break;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
        }
        int stride = this.frame.stride();
        int size = this.frame.image_bytes();
        int numChannels = ((stride / w) * 8) / depth;
        ByteOrder frameEndian = this.frame.little_endian() != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
        boolean alreadySwapped = false;
        int color_coding = this.frame.color_coding();
        boolean colorbayer = color_coding == 361 || color_coding == 362;
        boolean colorrgb = color_coding == 356 || color_coding == 358;
        boolean coloryuv = color_coding == 353 || color_coding == 354 || color_coding == 355;
        BytePointer imageData = this.frame.image();
        if ((depth <= 8 || frameEndian.equals(ByteOrder.nativeOrder())) && !coloryuv && (this.imageMode == FrameGrabber.ImageMode.RAW || ((this.imageMode == FrameGrabber.ImageMode.COLOR && numChannels == 3) || (this.imageMode == FrameGrabber.ImageMode.GRAY && numChannels == 1 && !colorbayer)))) {
            if (this.return_image == null) {
                this.return_image = IplImage.createHeader(w, h, iplDepth, numChannels);
            }
            this.return_image.widthStep(stride);
            this.return_image.imageSize(size);
            this.return_image.imageData(imageData);
        } else {
            int padding_bytes = this.frame.padding_bytes();
            int padding1 = (int) Math.ceil(((double) padding_bytes) / ((double) ((w * depth) / 8)));
            int padding3 = (int) Math.ceil(((double) padding_bytes) / ((double) (((w * 3) * depth) / 8)));
            if (this.return_image == null) {
                int c = this.imageMode == FrameGrabber.ImageMode.COLOR ? 3 : 1;
                int padding = this.imageMode == FrameGrabber.ImageMode.COLOR ? padding3 : padding1;
                this.return_image = IplImage.create(w, h + padding, iplDepth, c);
                this.return_image.height(this.return_image.height() - padding);
            }
            if (this.temp_image == null) {
                if (this.imageMode == FrameGrabber.ImageMode.COLOR && ((numChannels > 1 || depth > 8) && !coloryuv && !colorbayer)) {
                    this.temp_image = IplImage.create(w, h + padding1, iplDepth, numChannels);
                    this.temp_image.height(this.temp_image.height() - padding1);
                } else if (this.imageMode == FrameGrabber.ImageMode.GRAY && (coloryuv || colorbayer || (colorrgb && depth > 8))) {
                    this.temp_image = IplImage.create(w, h + padding3, iplDepth, 3);
                    this.temp_image.height(this.temp_image.height() - padding3);
                } else if (this.imageMode == FrameGrabber.ImageMode.GRAY && colorrgb) {
                    this.temp_image = IplImage.createHeader(w, h, iplDepth, 3);
                } else if (this.imageMode == FrameGrabber.ImageMode.COLOR && numChannels == 1 && !coloryuv && !colorbayer) {
                    this.temp_image = IplImage.createHeader(w, h, iplDepth, 1);
                } else {
                    this.temp_image = this.return_image;
                }
            }
            this.conv_image.size(0, this.temp_image.width());
            this.conv_image.size(1, this.temp_image.height());
            if (depth > 8) {
                dc1394video_frame_t dc1394video_frame_tVar = this.conv_image;
                if (this.imageMode == FrameGrabber.ImageMode.RAW) {
                    i2 = 362;
                } else {
                    i2 = this.temp_image.nChannels() == 1 ? 357 : 358;
                }
                dc1394video_frame_tVar.color_coding(i2);
                this.conv_image.data_depth(16);
            } else {
                dc1394video_frame_t dc1394video_frame_tVar2 = this.conv_image;
                if (this.imageMode == FrameGrabber.ImageMode.RAW) {
                    i = 361;
                } else {
                    i = this.temp_image.nChannels() == 1 ? 352 : 356;
                }
                dc1394video_frame_tVar2.color_coding(i);
                this.conv_image.data_depth(8);
            }
            this.conv_image.stride(this.temp_image.widthStep());
            int temp_size = this.temp_image.imageSize();
            this.conv_image.allocated_image_bytes(temp_size).total_bytes(temp_size).image_bytes(temp_size);
            this.conv_image.image(this.temp_image.imageData());
            if (colorbayer) {
                int c2 = this.frame.color_filter();
                if (c2 == 512) {
                    this.frame.color_filter(515);
                } else if (c2 == 513) {
                    this.frame.color_filter(514);
                } else if (c2 == 514) {
                    this.frame.color_filter(513);
                } else if (c2 == 515) {
                    this.frame.color_filter(512);
                } else if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                int err4 = org.bytedeco.libdc1394.global.dc1394.dc1394_debayer_frames(this.frame, this.conv_image, 1);
                this.frame.color_filter(c2);
                if (err4 != 0) {
                    throw new FrameGrabber.Exception("dc1394_debayer_frames() Error " + err4 + ": Could not debayer frame.");
                }
            } else if (depth > 8 && this.frame.data_depth() == this.conv_image.data_depth() && this.frame.color_coding() == this.conv_image.color_coding() && this.frame.stride() == this.conv_image.stride()) {
                ShortBuffer in = this.frame.getByteBuffer().order(frameEndian).asShortBuffer();
                ShortBuffer out = this.temp_image.getByteBuffer().order(ByteOrder.nativeOrder()).asShortBuffer();
                out.put(in);
                alreadySwapped = true;
            } else if ((this.imageMode == FrameGrabber.ImageMode.GRAY && colorrgb) || (this.imageMode == FrameGrabber.ImageMode.COLOR && numChannels == 1 && !coloryuv && !colorbayer)) {
                this.temp_image.widthStep(stride);
                this.temp_image.imageSize(size);
                this.temp_image.imageData(imageData);
            } else if (!colorrgb && ((colorbayer || coloryuv || numChannels > 1) && (err = org.bytedeco.libdc1394.global.dc1394.dc1394_convert_frames(this.frame, this.conv_image)) != 0)) {
                throw new FrameGrabber.Exception("dc1394_convert_frames() Error " + err + ": Could not convert frame.");
            }
            if (!alreadySwapped && depth > 8 && !frameEndian.equals(ByteOrder.nativeOrder())) {
                ByteBuffer bb = this.temp_image.getByteBuffer();
                ShortBuffer in2 = bb.order(frameEndian).asShortBuffer();
                ShortBuffer out2 = bb.order(ByteOrder.nativeOrder()).asShortBuffer();
                out2.put(in2);
            }
            if (this.imageMode == FrameGrabber.ImageMode.COLOR && numChannels == 1 && !coloryuv && !colorbayer) {
                opencv_imgproc.cvCvtColor(this.temp_image, this.return_image, 8);
            } else if (this.imageMode == FrameGrabber.ImageMode.GRAY && (colorbayer || colorrgb || coloryuv)) {
                opencv_imgproc.cvCvtColor(this.temp_image, this.return_image, 6);
            }
        }
        switch (this.frame.color_filter()) {
            case 512:
                this.sensorPattern = 0L;
                break;
            case 513:
                this.sensorPattern = 4294967296L;
                break;
            case 514:
                this.sensorPattern = 1L;
                break;
            case 515:
                this.sensorPattern = FrameGrabber.SENSOR_PATTERN_BGGR;
                break;
            default:
                this.sensorPattern = -1L;
                break;
        }
        this.enqueue_image = this.frame;
        this.timestamp = this.frame.timestamp();
        this.frameNumber += numDequeued;
        return this.converter.convert(this.return_image);
    }
}
