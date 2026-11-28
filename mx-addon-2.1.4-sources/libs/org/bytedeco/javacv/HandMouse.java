package org.bytedeco.javacv;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvContour;
import org.bytedeco.opencv.opencv_core.CvMemStorage;
import org.bytedeco.opencv.opencv_core.CvPoint;
import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.CvSeq;
import org.bytedeco.opencv.opencv_core.IplConvKernel;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_imgproc.CvMoments;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/HandMouse.class */
public class HandMouse {
    private Settings settings;
    private IplImage relativeResidual;
    private IplImage binaryImage;
    private CvRect roi;
    private CvMemStorage storage;
    private int contourPointsSize;
    private IntPointer intPointer;
    private CvPoint contourPoints;
    private IntBuffer contourPointsBuffer;
    private CvMoments moments;
    private double edgeX;
    private double edgeY;
    private double centerX;
    private double centerY;
    private double imageTipX;
    private double tipX;
    private double prevTipX;
    private double imageTipY;
    private double tipY;
    private double prevTipY;
    private long tipTime;
    private long prevTipTime;
    private CvPoint pt1;
    private CvPoint pt2;
    private boolean imageUpdateNeeded;

    public HandMouse() {
        this(new Settings());
    }

    public HandMouse(Settings settings) {
        this.relativeResidual = null;
        this.binaryImage = null;
        this.roi = null;
        this.storage = CvMemStorage.create();
        this.contourPointsSize = 0;
        this.intPointer = new IntPointer(1L);
        this.contourPoints = null;
        this.contourPointsBuffer = null;
        this.moments = new CvMoments();
        this.edgeX = 0.0d;
        this.edgeY = 0.0d;
        this.centerX = 0.0d;
        this.centerY = 0.0d;
        this.imageTipX = -1.0d;
        this.tipX = -1.0d;
        this.prevTipX = -1.0d;
        this.imageTipY = -1.0d;
        this.tipY = -1.0d;
        this.prevTipY = -1.0d;
        this.tipTime = 0L;
        this.prevTipTime = 0L;
        this.pt1 = new CvPoint();
        this.pt2 = new CvPoint();
        this.imageUpdateNeeded = false;
        setSettings(settings);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/HandMouse$Settings.class */
    public static class Settings extends BaseChildSettings {
        int mopIterations;
        double clickSteadySize;
        long clickSteadyTime;
        double edgeAreaMin;
        double edgeAreaMax;
        double thresholdHigh;
        double thresholdLow;
        double brightnessMin;
        double updateAlpha;

        public Settings() {
            this.mopIterations = 1;
            this.clickSteadySize = 0.05d;
            this.clickSteadyTime = 250L;
            this.edgeAreaMin = 0.001d;
            this.edgeAreaMax = 0.1d;
            this.thresholdHigh = 0.5d;
            this.thresholdLow = 0.25d;
            this.brightnessMin = 0.1d;
            this.updateAlpha = 0.5d;
        }

        public Settings(Settings s) {
            this.mopIterations = 1;
            this.clickSteadySize = 0.05d;
            this.clickSteadyTime = 250L;
            this.edgeAreaMin = 0.001d;
            this.edgeAreaMax = 0.1d;
            this.thresholdHigh = 0.5d;
            this.thresholdLow = 0.25d;
            this.brightnessMin = 0.1d;
            this.updateAlpha = 0.5d;
            s.mopIterations = this.mopIterations;
            s.clickSteadySize = this.clickSteadySize;
            s.clickSteadyTime = this.clickSteadyTime;
            s.edgeAreaMin = this.edgeAreaMin;
            s.edgeAreaMax = this.edgeAreaMax;
            s.thresholdHigh = this.thresholdHigh;
            s.thresholdLow = this.thresholdLow;
            s.brightnessMin = this.brightnessMin;
            s.updateAlpha = this.updateAlpha;
        }

        public int getMopIterations() {
            return this.mopIterations;
        }

        public void setMopIterations(int mopIterations) {
            this.mopIterations = mopIterations;
        }

        public double getClickSteadySize() {
            return this.clickSteadySize;
        }

        public void setClickSteadySize(double clickSteadySize) {
            this.clickSteadySize = clickSteadySize;
        }

        public long getClickSteadyTime() {
            return this.clickSteadyTime;
        }

        public void setClickSteadyTime(long clickSteadyTime) {
            this.clickSteadyTime = clickSteadyTime;
        }

        public double getEdgeAreaMin() {
            return this.edgeAreaMin;
        }

        public void setEdgeAreaMin(double edgeAreaMin) {
            this.edgeAreaMin = edgeAreaMin;
        }

        public double getEdgeAreaMax() {
            return this.edgeAreaMax;
        }

        public void setEdgeAreaMax(double edgeAreaMax) {
            this.edgeAreaMax = edgeAreaMax;
        }

        public double getThresholdHigh() {
            return this.thresholdHigh;
        }

        public void setThresholdHigh(double thresholdHigh) {
            this.thresholdHigh = thresholdHigh;
        }

        public double getThresholdLow() {
            return this.thresholdLow;
        }

        public void setThresholdLow(double thresholdLow) {
            this.thresholdLow = thresholdLow;
        }

        public double getBrightnessMin() {
            return this.brightnessMin;
        }

        public void setBrightnessMin(double brightnessMin) {
            this.brightnessMin = brightnessMin;
        }

        public double getUpdateAlpha() {
            return this.updateAlpha;
        }

        public void setUpdateAlpha(double updateAlpha) {
            this.updateAlpha = updateAlpha;
        }
    }

    public Settings getSettings() {
        return this.settings;
    }

    public void setSettings(Settings settings) {
        this.settings = settings;
    }

    public void reset() {
        this.prevTipY = -1.0d;
        this.prevTipX = -1.0d;
        this.tipY = -1.0d;
        this.tipX = -1.0d;
    }

    public void update(IplImage[] images, int pyramidLevel, CvRect roi, double[] roiPts) {
        this.roi = roi;
        IplImage target = images[1];
        IplImage transformed = images[2];
        IplImage residual = images[3];
        IplImage mask = images[4];
        int width = roi.width();
        int height = roi.height();
        int channels = residual.nChannels();
        this.relativeResidual = IplImage.createIfNotCompatible(this.relativeResidual, mask);
        this.binaryImage = IplImage.createIfNotCompatible(this.binaryImage, mask);
        opencv_core.cvResetImageROI(this.relativeResidual);
        opencv_core.cvResetImageROI(this.binaryImage);
        double brightnessMin = ((double) (channels > 3 ? 3 : channels)) * this.settings.brightnessMin;
        double contourEdgeAreaMax = ((double) (((width + height) / 2) * width * height)) * this.settings.edgeAreaMax;
        double contourEdgeAreaMin = ((double) (((width + height) / 2) * width * height)) * this.settings.edgeAreaMin;
        ByteBuffer maskBuf = mask.getByteBuffer();
        FloatBuffer residualBuf = residual.getFloatBuffer();
        FloatBuffer targetBuf = target.getFloatBuffer();
        FloatBuffer transformedBuf = transformed.getFloatBuffer();
        ByteBuffer relResBuf = this.relativeResidual.getByteBuffer();
        while (maskBuf.hasRemaining() && residualBuf.hasRemaining() && targetBuf.hasRemaining() && transformedBuf.hasRemaining() && relResBuf.hasRemaining()) {
            byte m = maskBuf.get();
            if (m == 0) {
                residualBuf.position(residualBuf.position() + channels);
                targetBuf.position(targetBuf.position() + channels);
                transformedBuf.position(transformedBuf.position() + channels);
                relResBuf.put((byte) 0);
            } else {
                double relativeNorm = 0.0d;
                double brightness = 0.0d;
                for (int z = 0; z < channels; z++) {
                    float r = Math.abs(residualBuf.get());
                    float c = targetBuf.get();
                    float t = transformedBuf.get();
                    if (z < 3) {
                        float maxct = Math.max(c, t);
                        brightness += (double) maxct;
                        relativeNorm = Math.max(r / maxct, relativeNorm);
                    }
                }
                if (brightness < brightnessMin) {
                    relResBuf.put((byte) 0);
                } else {
                    relResBuf.put((byte) Math.round((255.0d / this.settings.thresholdHigh) * Math.min(relativeNorm, this.settings.thresholdHigh)));
                }
            }
        }
        JavaCV.hysteresisThreshold(this.relativeResidual, this.binaryImage, 255.0d, (255.0d * this.settings.thresholdLow) / this.settings.thresholdHigh, 255.0d);
        int roiX = roi.x();
        int roiY = roi.y();
        opencv_core.cvSetImageROI(this.binaryImage, roi);
        if (this.settings.mopIterations > 0) {
            opencv_imgproc.cvMorphologyEx(this.binaryImage, this.binaryImage, (CvArr) null, (IplConvKernel) null, 2, this.settings.mopIterations);
            opencv_imgproc.cvMorphologyEx(this.binaryImage, this.binaryImage, (CvArr) null, (IplConvKernel) null, 3, this.settings.mopIterations);
        }
        CvSeq contour = new CvContour((Pointer) null);
        opencv_imgproc.cvFindContours(this.binaryImage, this.storage, contour, Loader.sizeof(CvContour.class), 0, 1);
        double largestContourEdgeArea = 0.0d;
        CvSeq largestContour = null;
        while (contour != null && !contour.isNull()) {
            this.contourPointsSize = contour.total();
            if (this.contourPoints == null || this.contourPoints.capacity() < this.contourPointsSize) {
                this.contourPoints = new CvPoint(this.contourPointsSize);
                this.contourPointsBuffer = this.contourPoints.asByteBuffer().asIntBuffer();
            }
            opencv_core.cvCvtSeqToArray(contour, this.contourPoints.position(0L));
            double[] edgePts = new double[roiPts.length];
            for (int i = 0; i < roiPts.length / 2; i++) {
                edgePts[2 * i] = (roiPts[2 * i] / ((double) (1 << pyramidLevel))) - ((double) roiX);
                edgePts[(2 * i) + 1] = (roiPts[(2 * i) + 1] / ((double) (1 << pyramidLevel))) - ((double) roiY);
            }
            double m00 = 0.0d;
            double m10 = 0.0d;
            double m01 = 0.0d;
            for (int i2 = 0; i2 < this.contourPointsSize; i2++) {
                int x = this.contourPointsBuffer.get(2 * i2);
                int y = this.contourPointsBuffer.get((2 * i2) + 1);
                for (int j = 0; j < roiPts.length / 2; j++) {
                    double x1 = edgePts[2 * j];
                    double y1 = edgePts[(2 * j) + 1];
                    double x2 = edgePts[((2 * j) + 2) % edgePts.length];
                    double y2 = edgePts[((2 * j) + 3) % edgePts.length];
                    double dx = x2 - x1;
                    double dy = y2 - y1;
                    double u = (((((double) x) - x1) * dx) + ((((double) y) - y1) * dy)) / ((dx * dx) + (dy * dy));
                    double px = x1 + (u * dx);
                    double py = y1 + (u * dy);
                    double dx2 = px - ((double) x);
                    double dy2 = py - ((double) y);
                    if ((dx2 * dx2) + (dy2 * dy2) < 2.0d) {
                        m00 += 1.0d;
                        m10 += (double) x;
                        m01 += (double) y;
                        break;
                    }
                }
            }
            double contourEdgeArea = m00 * Math.abs(opencv_imgproc.cvContourArea(contour, opencv_core.CV_WHOLE_SEQ, 0));
            if (contourEdgeArea > contourEdgeAreaMin && contourEdgeArea < contourEdgeAreaMax && contourEdgeArea > largestContourEdgeArea) {
                largestContourEdgeArea = contourEdgeArea;
                largestContour = contour;
                double inv_m00 = 1.0d / m00;
                this.edgeX = m10 * inv_m00;
                this.edgeY = m01 * inv_m00;
            }
            contour = contour.h_next();
        }
        if (isClick()) {
            this.prevTipX = -1.0d;
            this.prevTipY = -1.0d;
            this.prevTipTime = 0L;
        } else if (!isSteady()) {
            this.prevTipX = this.tipX;
            this.prevTipY = this.tipY;
            this.prevTipTime = System.currentTimeMillis();
        }
        if (largestContour == null) {
            this.tipX = -1.0d;
            this.tipY = -1.0d;
            this.tipTime = 0L;
            this.imageUpdateNeeded = false;
        } else {
            opencv_imgproc.cvMoments(largestContour, this.moments, 0);
            double inv_m01 = 1.0d / this.moments.m00();
            this.centerX = this.moments.m10() * inv_m01;
            this.centerY = this.moments.m01() * inv_m01;
            this.contourPointsSize = largestContour.total();
            opencv_core.cvCvtSeqToArray(largestContour, this.contourPoints.position(0L));
            double tipDist2 = 0.0d;
            int tipIndex = 0;
            for (int i3 = 0; i3 < this.contourPointsSize; i3++) {
                int x3 = this.contourPointsBuffer.get(2 * i3);
                int y3 = this.contourPointsBuffer.get((2 * i3) + 1);
                double dx3 = this.centerX - this.edgeX;
                double dy3 = this.centerY - this.edgeY;
                double u2 = (((((double) x3) - this.edgeX) * dx3) + ((((double) y3) - this.edgeY) * dy3)) / ((dx3 * dx3) + (dy3 * dy3));
                double px2 = this.edgeX + (u2 * dx3);
                double py2 = this.edgeY + (u2 * dy3);
                double dx4 = px2 - this.edgeX;
                double dy4 = py2 - this.edgeY;
                double d2 = (dx4 * dx4) + (dy4 * dy4);
                if (d2 > tipDist2) {
                    tipIndex = i3;
                    tipDist2 = d2;
                }
            }
            double a2 = (this.imageTipX < 0.0d || this.imageTipY < 0.0d) ? 1.0d : this.settings.updateAlpha;
            this.imageTipX = (a2 * ((double) this.contourPointsBuffer.get(2 * tipIndex))) + ((1.0d - a2) * this.imageTipX);
            this.imageTipY = (a2 * ((double) this.contourPointsBuffer.get((2 * tipIndex) + 1))) + ((1.0d - a2) * this.imageTipY);
            this.tipX = (this.imageTipX + ((double) roiX)) * ((double) (1 << pyramidLevel));
            this.tipY = (this.imageTipY + ((double) roiY)) * ((double) (1 << pyramidLevel));
            this.tipTime = System.currentTimeMillis();
            this.imageUpdateNeeded = true;
        }
        opencv_core.cvClearMemStorage(this.storage);
    }

    public IplImage getRelativeResidual() {
        return this.relativeResidual;
    }

    public IplImage getResultImage() {
        if (this.imageUpdateNeeded) {
            opencv_core.cvSetZero(this.binaryImage);
            opencv_imgproc.cvFillPoly(this.binaryImage, this.contourPoints, this.intPointer.put(this.contourPointsSize), 1, CvScalar.WHITE, 8, 0);
            this.pt1.put((byte) 16, new double[]{this.edgeX, this.edgeY});
            opencv_imgproc.cvCircle(this.binaryImage, this.pt1, 327680, CvScalar.GRAY, 2, 8, 16);
            this.pt1.put((byte) 16, new double[]{this.centerX - 5.0d, this.centerY - 5.0d});
            this.pt2.put((byte) 16, new double[]{this.centerX + 5.0d, this.centerY + 5.0d});
            opencv_imgproc.cvRectangle(this.binaryImage, this.pt1, this.pt2, CvScalar.GRAY, 2, 8, 16);
            this.pt1.put((byte) 16, new double[]{this.imageTipX - 5.0d, this.imageTipY - 5.0d});
            this.pt2.put((byte) 16, new double[]{this.imageTipX + 5.0d, this.imageTipY + 5.0d});
            opencv_imgproc.cvLine(this.binaryImage, this.pt1, this.pt2, CvScalar.GRAY, 2, 8, 16);
            this.pt1.put((byte) 16, new double[]{this.imageTipX - 5.0d, this.imageTipY + 5.0d});
            this.pt2.put((byte) 16, new double[]{this.imageTipX + 5.0d, this.imageTipY - 5.0d});
            opencv_imgproc.cvLine(this.binaryImage, this.pt1, this.pt2, CvScalar.GRAY, 2, 8, 16);
            opencv_core.cvResetImageROI(this.binaryImage);
            this.imageUpdateNeeded = false;
        }
        return this.binaryImage;
    }

    public double getX() {
        return this.tipX;
    }

    public double getY() {
        return this.tipY;
    }

    public boolean isSteady() {
        if (this.tipX >= 0.0d && this.tipY >= 0.0d && this.prevTipX >= 0.0d && this.prevTipY >= 0.0d) {
            double dx = this.tipX - this.prevTipX;
            double dy = this.tipY - this.prevTipY;
            int imageSize = (this.roi.width() + this.roi.height()) / 2;
            double steadySize = this.settings.clickSteadySize * ((double) imageSize);
            return (dx * dx) + (dy * dy) < steadySize * steadySize;
        }
        return false;
    }

    public boolean isClick() {
        return isSteady() && this.tipTime - this.prevTipTime > this.settings.clickSteadyTime;
    }
}
