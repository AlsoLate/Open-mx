package org.bytedeco.javacv;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProCamGeometricCalibrator.class */
public class ProCamGeometricCalibrator {
    private final int MSB_IMAGE_SHIFT = 8;
    private final int LSB_IMAGE_SHIFT = 7;
    private Settings settings;
    private MarkerDetector.Settings detectorSettings;
    private GeometricCalibrator[] cameraCalibrators;
    private MarkerDetector[] markerDetectors;
    LinkedList<Marker[]>[] allImagedBoardMarkers;
    private IplImage[] grayscaleImage;
    private IplImage[] tempImage1;
    private IplImage[] tempImage2;
    private Marker[][] lastDetectedMarkers1;
    private Marker[][] lastDetectedMarkers2;
    private double[] rmseBoardWarp;
    private double[] rmseProjWarp;
    private CvMat[] boardWarp;
    private CvMat[] projWarp;
    private CvMat[] prevBoardWarp;
    private CvMat[] lastBoardWarp;
    private CvMat[] tempPts1;
    private CvMat[] tempPts2;
    private boolean updatePrewarp;
    private final MarkedPlane boardPlane;
    private final MarkedPlane projectorPlane;
    private final GeometricCalibrator projectorCalibrator;
    private final CvMat boardWarpSrcPts;
    private static ThreadLocal<CvMat> tempWarp3x3;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ProCamGeometricCalibrator.class.desiredAssertionStatus();
        tempWarp3x3 = CvMat.createThreadLocal(3, 3);
    }

    public ProCamGeometricCalibrator(Settings settings, MarkerDetector.Settings detectorSettings, MarkedPlane boardPlane, MarkedPlane projectorPlane, ProjectiveDevice camera, ProjectiveDevice projector) {
        this(settings, detectorSettings, boardPlane, projectorPlane, new GeometricCalibrator[]{new GeometricCalibrator(settings, detectorSettings, boardPlane, camera)}, new GeometricCalibrator(settings, detectorSettings, projectorPlane, projector));
    }

    public ProCamGeometricCalibrator(Settings settings, MarkerDetector.Settings detectorSettings, MarkedPlane boardPlane, MarkedPlane projectorPlane, GeometricCalibrator[] cameraCalibrators, GeometricCalibrator projectorCalibrator) {
        this.MSB_IMAGE_SHIFT = 8;
        this.LSB_IMAGE_SHIFT = 7;
        this.updatePrewarp = false;
        this.settings = settings;
        this.detectorSettings = detectorSettings;
        this.boardPlane = boardPlane;
        this.projectorPlane = projectorPlane;
        this.cameraCalibrators = cameraCalibrators;
        int n = cameraCalibrators.length;
        this.markerDetectors = new MarkerDetector[n];
        this.allImagedBoardMarkers = new LinkedList[n];
        this.grayscaleImage = new IplImage[n];
        this.tempImage1 = new IplImage[n];
        this.tempImage2 = new IplImage[n];
        this.lastDetectedMarkers1 = new Marker[n][];
        this.lastDetectedMarkers2 = new Marker[n][];
        this.rmseBoardWarp = new double[n];
        this.rmseProjWarp = new double[n];
        this.boardWarp = new CvMat[n];
        this.projWarp = new CvMat[n];
        this.prevBoardWarp = new CvMat[n];
        this.lastBoardWarp = new CvMat[n];
        this.tempPts1 = new CvMat[n];
        this.tempPts2 = new CvMat[n];
        for (int i = 0; i < n; i++) {
            this.markerDetectors[i] = new MarkerDetector(detectorSettings);
            this.allImagedBoardMarkers[i] = new LinkedList<>();
            this.grayscaleImage[i] = null;
            this.tempImage1[i] = null;
            this.tempImage2[i] = null;
            this.lastDetectedMarkers1[i] = null;
            this.lastDetectedMarkers2[i] = null;
            this.rmseBoardWarp[i] = Double.POSITIVE_INFINITY;
            this.rmseProjWarp[i] = Double.POSITIVE_INFINITY;
            this.boardWarp[i] = CvMat.create(3, 3);
            this.projWarp[i] = CvMat.create(3, 3);
            this.prevBoardWarp[i] = CvMat.create(3, 3);
            this.lastBoardWarp[i] = CvMat.create(3, 3);
            opencv_core.cvSetIdentity(this.prevBoardWarp[i]);
            opencv_core.cvSetIdentity(this.lastBoardWarp[i]);
            this.tempPts1[i] = CvMat.create(1, 4, 6, 2);
            this.tempPts2[i] = CvMat.create(1, 4, 6, 2);
        }
        this.projectorCalibrator = projectorCalibrator;
        this.boardWarpSrcPts = CvMat.create(1, 4, 6, 2);
        if (boardPlane != null) {
            int w = boardPlane.getImage().width();
            int h = boardPlane.getImage().height();
            this.boardWarpSrcPts.put(new double[]{0.0d, 0.0d, w, 0.0d, w, h, 0.0d, h});
        }
        if (projectorPlane != null) {
            int w2 = projectorPlane.getImage().width();
            int h2 = projectorPlane.getImage().height();
            projectorCalibrator.getProjectiveDevice().imageWidth = w2;
            projectorCalibrator.getProjectiveDevice().imageHeight = h2;
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProCamGeometricCalibrator$Settings.class */
    public static class Settings extends GeometricCalibrator.Settings {
        double detectedProjectorMin = 0.5d;
        boolean useOnlyIntersection = true;
        double prewarpUpdateErrorMax = 0.01d;

        public double getDetectedProjectorMin() {
            return this.detectedProjectorMin;
        }

        public void setDetectedProjectorMin(double detectedProjectorMin) {
            this.detectedProjectorMin = detectedProjectorMin;
        }

        public boolean isUseOnlyIntersection() {
            return this.useOnlyIntersection;
        }

        public void setUseOnlyIntersection(boolean useOnlyIntersection) {
            this.useOnlyIntersection = useOnlyIntersection;
        }

        public double getPrewarpUpdateErrorMax() {
            return this.prewarpUpdateErrorMax;
        }

        public void setPrewarpUpdateErrorMax(double prewarpUpdateErrorMax) {
            this.prewarpUpdateErrorMax = prewarpUpdateErrorMax;
        }
    }

    public MarkedPlane getBoardPlane() {
        return this.boardPlane;
    }

    public MarkedPlane getProjectorPlane() {
        return this.projectorPlane;
    }

    public GeometricCalibrator[] getCameraCalibrators() {
        return this.cameraCalibrators;
    }

    public GeometricCalibrator getProjectorCalibrator() {
        return this.projectorCalibrator;
    }

    public int getImageCount() {
        int n = this.projectorCalibrator.getImageCount() / this.cameraCalibrators.length;
        for (GeometricCalibrator c : this.cameraCalibrators) {
            if (!$assertionsDisabled && c.getImageCount() != n) {
                throw new AssertionError();
            }
        }
        return n;
    }

    public Marker[][] processCameraImage(IplImage cameraImage) {
        return processCameraImage(cameraImage, 0);
    }

    public Marker[][] processCameraImage(IplImage cameraImage, final int cameraNumber) {
        this.cameraCalibrators[cameraNumber].getProjectiveDevice().imageWidth = cameraImage.width();
        this.cameraCalibrators[cameraNumber].getProjectiveDevice().imageHeight = cameraImage.height();
        if (cameraImage.nChannels() > 1) {
            if (this.grayscaleImage[cameraNumber] == null || this.grayscaleImage[cameraNumber].width() != cameraImage.width() || this.grayscaleImage[cameraNumber].height() != cameraImage.height() || this.grayscaleImage[cameraNumber].depth() != cameraImage.depth()) {
                this.grayscaleImage[cameraNumber] = IplImage.create(cameraImage.width(), cameraImage.height(), cameraImage.depth(), 1, cameraImage.origin());
            }
            opencv_imgproc.cvCvtColor(cameraImage, this.grayscaleImage[cameraNumber], 6);
        } else {
            this.grayscaleImage[cameraNumber] = cameraImage;
        }
        final boolean boardWhiteMarkers = this.boardPlane.getForegroundColor().magnitude() > this.boardPlane.getBackgroundColor().magnitude();
        final boolean projWhiteMarkers = this.projectorPlane.getForegroundColor().magnitude() > this.projectorPlane.getBackgroundColor().magnitude();
        if (this.grayscaleImage[cameraNumber].depth() > 8) {
            if (this.tempImage1[cameraNumber] == null || this.tempImage1[cameraNumber].width() != this.grayscaleImage[cameraNumber].width() || this.tempImage1[cameraNumber].height() != this.grayscaleImage[cameraNumber].height()) {
                this.tempImage1[cameraNumber] = IplImage.create(this.grayscaleImage[cameraNumber].width(), this.grayscaleImage[cameraNumber].height(), 8, 1, this.grayscaleImage[cameraNumber].origin());
                this.tempImage2[cameraNumber] = IplImage.create(this.grayscaleImage[cameraNumber].width(), this.grayscaleImage[cameraNumber].height(), 8, 1, this.grayscaleImage[cameraNumber].origin());
            }
            Parallel.run(new Runnable() { // from class: org.bytedeco.javacv.ProCamGeometricCalibrator.1
                @Override // java.lang.Runnable
                public void run() {
                    opencv_core.cvConvertScale(ProCamGeometricCalibrator.this.grayscaleImage[cameraNumber], ProCamGeometricCalibrator.this.tempImage1[cameraNumber], 0.0078125d, 0.0d);
                    ProCamGeometricCalibrator.this.lastDetectedMarkers1[cameraNumber] = ProCamGeometricCalibrator.this.cameraCalibrators[cameraNumber].markerDetector.detect(ProCamGeometricCalibrator.this.tempImage1[cameraNumber], boardWhiteMarkers);
                }
            }, new Runnable() { // from class: org.bytedeco.javacv.ProCamGeometricCalibrator.2
                @Override // java.lang.Runnable
                public void run() {
                    opencv_core.cvConvertScale(ProCamGeometricCalibrator.this.grayscaleImage[cameraNumber], ProCamGeometricCalibrator.this.tempImage2[cameraNumber], 0.00390625d, 0.0d);
                    ProCamGeometricCalibrator.this.lastDetectedMarkers2[cameraNumber] = ProCamGeometricCalibrator.this.markerDetectors[cameraNumber].detect(ProCamGeometricCalibrator.this.tempImage2[cameraNumber], projWhiteMarkers);
                }
            });
        } else {
            Parallel.run(new Runnable() { // from class: org.bytedeco.javacv.ProCamGeometricCalibrator.3
                @Override // java.lang.Runnable
                public void run() {
                    ProCamGeometricCalibrator.this.lastDetectedMarkers1[cameraNumber] = ProCamGeometricCalibrator.this.cameraCalibrators[cameraNumber].markerDetector.detect(ProCamGeometricCalibrator.this.grayscaleImage[cameraNumber], boardWhiteMarkers);
                }
            }, new Runnable() { // from class: org.bytedeco.javacv.ProCamGeometricCalibrator.4
                @Override // java.lang.Runnable
                public void run() {
                    ProCamGeometricCalibrator.this.lastDetectedMarkers2[cameraNumber] = ProCamGeometricCalibrator.this.markerDetectors[cameraNumber].detect(ProCamGeometricCalibrator.this.grayscaleImage[cameraNumber], projWhiteMarkers);
                }
            });
        }
        return processMarkers(cameraNumber) ? new Marker[][]{this.lastDetectedMarkers1[cameraNumber], this.lastDetectedMarkers2[cameraNumber]} : (Marker[][]) null;
    }

    public void drawMarkers(IplImage image) {
        drawMarkers(image, 0);
    }

    public void drawMarkers(IplImage image, int cameraNumber) {
        this.cameraCalibrators[cameraNumber].markerDetector.draw(image, this.lastDetectedMarkers1[cameraNumber]);
        this.projectorCalibrator.markerDetector.draw(image, this.lastDetectedMarkers2[cameraNumber]);
    }

    public boolean processMarkers() {
        return processMarkers(0);
    }

    public boolean processMarkers(int cameraNumber) {
        return processMarkers(this.lastDetectedMarkers1[cameraNumber], this.lastDetectedMarkers2[cameraNumber], cameraNumber);
    }

    public boolean processMarkers(Marker[] imagedBoardMarkers, Marker[] imagedProjectorMarkers) {
        return processMarkers(imagedBoardMarkers, imagedProjectorMarkers, 0);
    }

    public boolean processMarkers(Marker[] imagedBoardMarkers, Marker[] imagedProjectorMarkers, int cameraNumber) {
        this.rmseBoardWarp[cameraNumber] = this.boardPlane.getTotalWarp(imagedBoardMarkers, this.boardWarp[cameraNumber]);
        this.rmseProjWarp[cameraNumber] = this.projectorPlane.getTotalWarp(imagedProjectorMarkers, this.projWarp[cameraNumber]);
        int imageSize = (this.cameraCalibrators[cameraNumber].getProjectiveDevice().imageWidth + this.cameraCalibrators[cameraNumber].getProjectiveDevice().imageHeight) / 2;
        if (this.rmseBoardWarp[cameraNumber] <= this.settings.prewarpUpdateErrorMax * ((double) imageSize) && this.rmseProjWarp[cameraNumber] <= this.settings.prewarpUpdateErrorMax * ((double) imageSize)) {
            this.updatePrewarp = true;
            if (imagedBoardMarkers.length < ((double) this.boardPlane.getMarkers().length) * this.settings.detectedBoardMin || imagedProjectorMarkers.length < ((double) this.projectorPlane.getMarkers().length) * this.settings.detectedProjectorMin) {
                return false;
            }
            opencv_core.cvPerspectiveTransform(this.boardWarpSrcPts, this.tempPts1[cameraNumber], this.boardWarp[cameraNumber]);
            opencv_core.cvPerspectiveTransform(this.boardWarpSrcPts, this.tempPts2[cameraNumber], this.prevBoardWarp[cameraNumber]);
            double rmsePrev = opencv_core.cvNorm(this.tempPts1[cameraNumber], this.tempPts2[cameraNumber]);
            opencv_core.cvPerspectiveTransform(this.boardWarpSrcPts, this.tempPts2[cameraNumber], this.lastBoardWarp[cameraNumber]);
            double rmseLast = opencv_core.cvNorm(this.tempPts1[cameraNumber], this.tempPts2[cameraNumber]);
            opencv_core.cvCopy(this.boardWarp[cameraNumber], this.prevBoardWarp[cameraNumber]);
            if (rmsePrev < this.settings.patternSteadySize * ((double) imageSize) && rmseLast > this.settings.patternMovedSize * ((double) imageSize)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void addMarkers() throws InterruptedException {
        addMarkers(0);
    }

    public void addMarkers(int cameraNumber) throws InterruptedException {
        addMarkers(this.lastDetectedMarkers1[cameraNumber], this.lastDetectedMarkers2[cameraNumber], cameraNumber);
    }

    public void addMarkers(Marker[] imagedBoardMarkers, Marker[] imagedProjectorMarkers) throws InterruptedException {
        addMarkers(imagedBoardMarkers, imagedProjectorMarkers, 0);
    }

    public void addMarkers(Marker[] imagedBoardMarkers, Marker[] imagedProjectorMarkers, int cameraNumber) throws InterruptedException {
        CvMat tempWarp = tempWarp3x3.get();
        if (!this.settings.useOnlyIntersection) {
            this.cameraCalibrators[cameraNumber].addMarkers(this.boardPlane.getMarkers(), imagedBoardMarkers);
            this.allImagedBoardMarkers[cameraNumber].add(imagedBoardMarkers);
        } else {
            Marker[] inProjectorBoardMarkers = new Marker[imagedBoardMarkers.length];
            for (int i = 0; i < inProjectorBoardMarkers.length; i++) {
                inProjectorBoardMarkers[i] = imagedBoardMarkers[i].m1531clone();
            }
            opencv_core.cvInvert(this.projWarp[cameraNumber], tempWarp);
            Marker.applyWarp(inProjectorBoardMarkers, tempWarp);
            int w = this.projectorPlane.getImage().width();
            int h = this.projectorPlane.getImage().height();
            Marker[] boardMarkersToAdd = new Marker[imagedBoardMarkers.length];
            int totalToAdd = 0;
            for (int i2 = 0; i2 < inProjectorBoardMarkers.length; i2++) {
                double[] c = inProjectorBoardMarkers[i2].corners;
                boolean outside = false;
                for (int j = 0; j < 4; j++) {
                    int margin = this.detectorSettings.subPixelWindow / 2;
                    if (c[2 * j] < margin || c[2 * j] >= w - margin || c[(2 * j) + 1] < margin || c[(2 * j) + 1] >= h - margin) {
                        outside = true;
                        break;
                    }
                }
                if (!outside) {
                    int i3 = totalToAdd;
                    totalToAdd++;
                    boardMarkersToAdd[i3] = imagedBoardMarkers[i2];
                }
            }
            Marker[] a2 = (Marker[]) Arrays.copyOf(boardMarkersToAdd, totalToAdd);
            this.cameraCalibrators[cameraNumber].addMarkers(this.boardPlane.getMarkers(), a2);
            this.allImagedBoardMarkers[cameraNumber].add(a2);
        }
        Marker[] prewrappedProjMarkers = new Marker[this.projectorPlane.getMarkers().length];
        for (int i4 = 0; i4 < prewrappedProjMarkers.length; i4++) {
            prewrappedProjMarkers[i4] = this.projectorPlane.getMarkers()[i4].m1531clone();
        }
        Marker.applyWarp(prewrappedProjMarkers, this.projectorPlane.getPrewarp());
        synchronized (this.projectorCalibrator) {
            while (this.projectorCalibrator.getImageCount() % this.cameraCalibrators.length < cameraNumber) {
                this.projectorCalibrator.wait();
            }
            this.projectorCalibrator.addMarkers(imagedProjectorMarkers, prewrappedProjMarkers);
            this.projectorCalibrator.notify();
        }
        opencv_core.cvCopy(this.boardWarp[cameraNumber], this.lastBoardWarp[cameraNumber]);
    }

    public IplImage getProjectorImage() {
        if (this.updatePrewarp) {
            double minRmse = Double.MAX_VALUE;
            int minCameraNumber = 0;
            for (int i = 0; i < this.cameraCalibrators.length; i++) {
                double rmse = this.rmseBoardWarp[i] + this.rmseProjWarp[i];
                if (rmse < minRmse) {
                    minRmse = rmse;
                    minCameraNumber = i;
                }
            }
            CvMat prewarp = this.projectorPlane.getPrewarp();
            opencv_core.cvInvert(this.projWarp[minCameraNumber], prewarp);
            opencv_core.cvMatMul(prewarp, this.boardWarp[minCameraNumber], prewarp);
            this.projectorPlane.setPrewarp(prewarp);
        }
        return this.projectorPlane.getImage();
    }

    public double[] calibrate(boolean useCenters, boolean calibrateCameras) {
        return calibrate(useCenters, calibrateCameras);
    }

    public double[] calibrate(boolean useCenters, boolean calibrateCameras, int cameraAtOrigin) {
        GeometricCalibrator calibratorAtOrigin = this.cameraCalibrators[cameraAtOrigin];
        if (calibrateCameras) {
            for (int cameraNumber = 0; cameraNumber < this.cameraCalibrators.length; cameraNumber++) {
                this.cameraCalibrators[cameraNumber].calibrate(useCenters);
                if (this.cameraCalibrators[cameraNumber] != calibratorAtOrigin) {
                    calibratorAtOrigin.calibrateStereo(useCenters, this.cameraCalibrators[cameraNumber]);
                }
            }
        }
        LinkedList<Marker[]> allDistortedProjectorMarkers = this.projectorCalibrator.getAllObjectMarkers();
        LinkedList<Marker[]> distortedProjectorMarkersAtOrigin = new LinkedList<>();
        LinkedList<Marker[]> allUndistortedProjectorMarkers = new LinkedList<>();
        LinkedList<Marker[]> undistortedProjectorMarkersAtOrigin = new LinkedList<>();
        Iterator<Marker[]>[] ib = new Iterator[this.cameraCalibrators.length];
        for (int cameraNumber2 = 0; cameraNumber2 < this.cameraCalibrators.length; cameraNumber2++) {
            ib[cameraNumber2] = this.allImagedBoardMarkers[cameraNumber2].iterator();
        }
        for (Marker[] distortedProjectorMarkers : allDistortedProjectorMarkers) {
            for (int cameraNumber3 = 0; cameraNumber3 < this.cameraCalibrators.length; cameraNumber3++) {
                double maxError = (this.settings.prewarpUpdateErrorMax * ((double) (this.cameraCalibrators[cameraNumber3].getProjectiveDevice().imageWidth + this.cameraCalibrators[cameraNumber3].getProjectiveDevice().imageHeight))) / 2.0d;
                Marker[] distortedBoardMarkers = ib[cameraNumber3].next();
                Marker[] undistortedBoardMarkers = new Marker[distortedBoardMarkers.length];
                Marker[] undistortedProjectorMarkers = new Marker[distortedProjectorMarkers.length];
                for (int i = 0; i < distortedBoardMarkers.length; i++) {
                    Marker m = distortedBoardMarkers[i].m1531clone();
                    undistortedBoardMarkers[i] = m;
                    m.corners = this.cameraCalibrators[cameraNumber3].getProjectiveDevice().undistort(m.corners);
                }
                for (int i2 = 0; i2 < distortedProjectorMarkers.length; i2++) {
                    Marker m2 = distortedProjectorMarkers[i2].m1531clone();
                    undistortedProjectorMarkers[i2] = m2;
                    m2.corners = this.cameraCalibrators[cameraNumber3].getProjectiveDevice().undistort(m2.corners);
                }
                if (this.boardPlane.getTotalWarp(undistortedBoardMarkers, this.boardWarp[cameraNumber3]) > maxError && !$assertionsDisabled) {
                    throw new AssertionError();
                }
                opencv_core.cvInvert(this.boardWarp[cameraNumber3], this.boardWarp[cameraNumber3]);
                Marker.applyWarp(undistortedProjectorMarkers, this.boardWarp[cameraNumber3]);
                allUndistortedProjectorMarkers.add(undistortedProjectorMarkers);
                if (this.cameraCalibrators[cameraNumber3] == calibratorAtOrigin) {
                    undistortedProjectorMarkersAtOrigin.add(undistortedProjectorMarkers);
                    distortedProjectorMarkersAtOrigin.add(distortedProjectorMarkers);
                } else {
                    undistortedProjectorMarkersAtOrigin.add(new Marker[0]);
                    distortedProjectorMarkersAtOrigin.add(new Marker[0]);
                }
            }
        }
        this.projectorCalibrator.setAllObjectMarkers(allUndistortedProjectorMarkers);
        double[] reprojErr = this.projectorCalibrator.calibrate(useCenters);
        LinkedList<Marker[]> om = calibratorAtOrigin.getAllObjectMarkers();
        LinkedList<Marker[]> im = calibratorAtOrigin.getAllImageMarkers();
        calibratorAtOrigin.setAllObjectMarkers(undistortedProjectorMarkersAtOrigin);
        calibratorAtOrigin.setAllImageMarkers(distortedProjectorMarkersAtOrigin);
        double[] epipolarErr = calibratorAtOrigin.calibrateStereo(useCenters, this.projectorCalibrator);
        this.projectorCalibrator.setAllObjectMarkers(allDistortedProjectorMarkers);
        calibratorAtOrigin.setAllObjectMarkers(om);
        calibratorAtOrigin.setAllImageMarkers(im);
        return new double[]{reprojErr[0], reprojErr[1], epipolarErr[0], epipolarErr[1]};
    }
}
