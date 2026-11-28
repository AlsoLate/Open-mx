package org.bytedeco.javacv;

import java.util.Arrays;
import org.bytedeco.artoolkitplus.ARMarkerInfo;
import org.bytedeco.artoolkitplus.MultiTracker;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvBox2D;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvMemStorage;
import org.bytedeco.opencv.opencv_core.CvPoint2D32f;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.CvSize;
import org.bytedeco.opencv.opencv_core.CvTermCriteria;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_imgproc.CvFont;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/MarkerDetector.class */
public class MarkerDetector {
    private Settings settings;
    private MultiTracker tracker;
    private IntPointer markerNum;
    private int width;
    private int height;
    private int depth;
    private int channels;
    private IplImage tempImage;
    private IplImage tempImage2;
    private IplImage sumImage;
    private IplImage sqSumImage;
    private IplImage thresholdedImage;
    private CvMat points;
    private CvPoint2D32f corners;
    private CvMemStorage memory;
    private CvSize subPixelSize;
    private CvSize subPixelZeroZone;
    private CvTermCriteria subPixelTermCriteria;
    private CvFont font;
    private CvSize textSize;

    public MarkerDetector(Settings settings) {
        this.tracker = null;
        this.markerNum = new IntPointer(1L);
        this.width = 0;
        this.height = 0;
        this.depth = 0;
        this.channels = 0;
        this.points = CvMat.create(1, 4, 5, 2);
        this.corners = new CvPoint2D32f(4L);
        this.memory = CvMemStorage.create();
        this.subPixelSize = null;
        this.subPixelZeroZone = null;
        this.subPixelTermCriteria = null;
        this.font = opencv_imgproc.cvFont(1.0d, 1);
        this.textSize = new CvSize();
        setSettings(settings);
    }

    public MarkerDetector() {
        this(new Settings());
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/MarkerDetector$Settings.class */
    public static class Settings extends BaseChildSettings {
        int thresholdWindowMin = 5;
        int thresholdWindowMax = 63;
        double thresholdVarMultiplier = 1.0d;
        double thresholdKBlackMarkers = 0.6d;
        double thresholdKWhiteMarkers = 1.0d;
        int subPixelWindow = 11;

        public int getThresholdWindowMin() {
            return this.thresholdWindowMin;
        }

        public void setThresholdWindowMin(int thresholdWindowMin) {
            this.thresholdWindowMin = thresholdWindowMin;
        }

        public int getThresholdWindowMax() {
            return this.thresholdWindowMax;
        }

        public void setThresholdWindowMax(int thresholdWindowMax) {
            this.thresholdWindowMax = thresholdWindowMax;
        }

        public double getThresholdVarMultiplier() {
            return this.thresholdVarMultiplier;
        }

        public void setThresholdVarMultiplier(double thresholdVarMultiplier) {
            this.thresholdVarMultiplier = thresholdVarMultiplier;
        }

        public double getThresholdKBlackMarkers() {
            return this.thresholdKBlackMarkers;
        }

        public void setThresholdKBlackMarkers(double thresholdKBlackMarkers) {
            this.thresholdKBlackMarkers = thresholdKBlackMarkers;
        }

        public double getThresholdKWhiteMarkers() {
            return this.thresholdKWhiteMarkers;
        }

        public void setThresholdKWhiteMarkers(double thresholdKWhiteMarkers) {
            this.thresholdKWhiteMarkers = thresholdKWhiteMarkers;
        }

        public int getSubPixelWindow() {
            return this.subPixelWindow;
        }

        public void setSubPixelWindow(int subPixelWindow) {
            this.subPixelWindow = subPixelWindow;
        }
    }

    public Settings getSettings() {
        return this.settings;
    }

    public void setSettings(Settings settings) {
        this.settings = settings;
        this.subPixelSize = opencv_core.cvSize(settings.subPixelWindow / 2, settings.subPixelWindow / 2);
        this.subPixelZeroZone = opencv_core.cvSize(-1, -1);
        this.subPixelTermCriteria = opencv_core.cvTermCriteria(2, 100, 0.001d);
    }

    public IplImage getThresholdedImage() {
        return this.thresholdedImage;
    }

    private void init(IplImage image) {
        if (this.tracker != null && image.width() == this.width && image.height() == this.height && image.depth() == this.depth && image.nChannels() == this.channels) {
            return;
        }
        this.width = image.width();
        this.height = image.height();
        this.depth = image.depth();
        this.channels = image.nChannels();
        if (this.depth != 8 || this.channels > 1) {
            this.tempImage = IplImage.create(this.width, this.height, 8, 1);
        }
        if (this.depth != 8 && this.channels > 1) {
            this.tempImage2 = IplImage.create(this.width, this.height, 8, 3);
        }
        this.sumImage = IplImage.create(this.width + 1, this.height + 1, 64, 1);
        this.sqSumImage = IplImage.create(this.width + 1, this.height + 1, 64, 1);
        this.thresholdedImage = IplImage.create(this.width, this.height, 8, 1);
        this.tracker = new MultiTracker(this.thresholdedImage.widthStep(), this.thresholdedImage.height());
        this.tracker.setPixelFormat(7);
        this.tracker.setBorderWidth(0.125f);
        this.tracker.setUndistortionMode(0);
        this.tracker.setMarkerMode(2);
        this.tracker.setImageProcessingMode(1);
    }

    public Marker[] detect(IplImage image, boolean whiteMarkers) {
        init(image);
        if (this.depth != 8 && this.channels > 1) {
            opencv_core.cvConvertScale(image, this.tempImage2, 255.0d / image.highValue(), 0.0d);
            opencv_imgproc.cvCvtColor(this.tempImage2, this.tempImage, this.channels > 3 ? 11 : 6);
            image = this.tempImage;
        } else if (this.depth != 8) {
            opencv_core.cvConvertScale(image, this.tempImage, 255.0d / image.highValue(), 0.0d);
            image = this.tempImage;
        } else if (this.channels > 1) {
            opencv_imgproc.cvCvtColor(image, this.tempImage, this.channels > 3 ? 11 : 6);
            image = this.tempImage;
        }
        JavaCV.adaptiveThreshold(image, this.sumImage, this.sqSumImage, this.thresholdedImage, whiteMarkers, this.settings.thresholdWindowMax, this.settings.thresholdWindowMin, this.settings.thresholdVarMultiplier, whiteMarkers ? this.settings.thresholdKWhiteMarkers : this.settings.thresholdKBlackMarkers);
        int n = 0;
        ARMarkerInfo markers = new ARMarkerInfo((Pointer) null);
        this.tracker.arDetectMarkerLite(this.thresholdedImage.imageData(), 128, markers, this.markerNum);
        Marker[] markers2 = new Marker[this.markerNum.get(0L)];
        for (int i = 0; i < markers2.length && !markers.isNull(); i++) {
            markers.position(i);
            int id = markers.id();
            if (id >= 0) {
                int dir = markers.dir();
                float confidence = markers.cf();
                float[] vertex = new float[8];
                markers.vertex().get(vertex);
                int w = (this.settings.subPixelWindow / 2) + 1;
                if (vertex[0] - w >= 0.0f && vertex[0] + w < this.width && vertex[1] - w >= 0.0f && vertex[1] + w < this.height && vertex[2] - w >= 0.0f && vertex[2] + w < this.width && vertex[3] - w >= 0.0f && vertex[3] + w < this.height && vertex[4] - w >= 0.0f && vertex[4] + w < this.width && vertex[5] - w >= 0.0f && vertex[5] + w < this.height && vertex[6] - w >= 0.0f && vertex[6] + w < this.width && vertex[7] - w >= 0.0f && vertex[7] + w < this.height) {
                    this.points.getFloatBuffer().put(vertex);
                    CvBox2D box = opencv_imgproc.cvMinAreaRect2(this.points, this.memory);
                    float bw = box.size().width();
                    float bh = box.size().height();
                    opencv_core.cvClearMemStorage(this.memory);
                    if (bw > 0.0f && bh > 0.0f && bw / bh >= 0.1d && bw / bh <= 10.0f) {
                        for (int j = 0; j < 4; j++) {
                            this.corners.position(j).put(vertex[2 * j], vertex[(2 * j) + 1]);
                        }
                        opencv_imgproc.cvFindCornerSubPix(image, this.corners.position(0L), 4, this.subPixelSize, this.subPixelZeroZone, this.subPixelTermCriteria);
                        double[] d = {this.corners.position((4 - dir) % 4).x(), this.corners.position((4 - dir) % 4).y(), this.corners.position((5 - dir) % 4).x(), this.corners.position((5 - dir) % 4).y(), this.corners.position((6 - dir) % 4).x(), this.corners.position((6 - dir) % 4).y(), this.corners.position((7 - dir) % 4).x(), this.corners.position((7 - dir) % 4).y()};
                        int i2 = n;
                        n++;
                        markers2[i2] = new Marker(id, d, confidence);
                    }
                }
            }
        }
        return (Marker[]) Arrays.copyOf(markers2, n);
    }

    public void draw(IplImage image, Marker[] markers) {
        for (Marker m : markers) {
            int cx = 0;
            int cy = 0;
            int[] pts = new int[8];
            for (int i = 0; i < 4; i++) {
                int x = (int) Math.round(m.corners[i * 2] * 65536.0d);
                int y = (int) Math.round(m.corners[(i * 2) + 1] * 65536.0d);
                pts[2 * i] = x;
                pts[(2 * i) + 1] = y;
                cx += x;
                cy += y;
            }
            int cx2 = cx / 4;
            int cy2 = cy / 4;
            opencv_imgproc.cvPolyLine(image, pts, new int[]{pts.length / 2}, 1, 1, opencv_core.CV_RGB(0.0d, 0.0d, image.highValue()), 1, 16, 16);
            String text = Integer.toString(m.id);
            int[] baseline = new int[1];
            opencv_imgproc.cvGetTextSize(text, this.font, this.textSize, baseline);
            int[] pt1 = {cx2 - ((((this.textSize.width() * 3) / 2) << 16) / 2), cy2 + ((((this.textSize.height() * 3) / 2) << 16) / 2)};
            int[] pt2 = {cx2 + ((((this.textSize.width() * 3) / 2) << 16) / 2), cy2 - ((((this.textSize.height() * 3) / 2) << 16) / 2)};
            opencv_imgproc.cvRectangle(image, pt1, pt2, opencv_core.CV_RGB(0.0d, image.highValue(), 0.0d), -1, 16, 16);
            int[] pt = {(int) Math.round((((double) cx2) / 65536.0d) - ((double) (this.textSize.width() / 2))), ((int) Math.round((((double) cy2) / 65536.0d) + ((double) (this.textSize.height() / 2)))) + 1};
            opencv_imgproc.cvPutText(image, text, pt, this.font, CvScalar.BLACK);
        }
    }
}
