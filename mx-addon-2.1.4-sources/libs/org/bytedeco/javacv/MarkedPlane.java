package org.bytedeco.javacv;

import org.bytedeco.opencv.global.opencv_calib3d;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/MarkedPlane.class */
public class MarkedPlane {
    private Marker[] markers;
    private CvMat prewarp;
    private IplImage planeImage;
    private IplImage superPlaneImage;
    private CvScalar foregroundColor;
    private CvScalar backgroundColor;
    private ThreadLocal<CvMat> localSrcPts;
    private ThreadLocal<CvMat> localDstPts;
    private static ThreadLocal<CvMat> tempWarp3x3 = CvMat.createThreadLocal(3, 3);

    public MarkedPlane(int width, int height, Marker[] planeMarkers, double superScale) {
        this(width, height, planeMarkers, false, CvScalar.BLACK, CvScalar.WHITE, superScale);
    }

    public MarkedPlane(int width, int height, Marker[] markers, boolean initPrewarp, CvScalar foregroundColor, CvScalar backgroundColor, double superScale) {
        this.markers = null;
        this.planeImage = null;
        this.superPlaneImage = null;
        this.markers = markers;
        this.foregroundColor = foregroundColor;
        this.backgroundColor = backgroundColor;
        this.prewarp = null;
        if (initPrewarp) {
            this.prewarp = CvMat.create(3, 3);
            double minx = Double.MAX_VALUE;
            double miny = Double.MAX_VALUE;
            double maxx = Double.MIN_VALUE;
            double maxy = Double.MIN_VALUE;
            for (Marker m : markers) {
                double[] c = m.corners;
                minx = Math.min(Math.min(Math.min(Math.min(minx, c[0]), c[2]), c[4]), c[6]);
                miny = Math.min(Math.min(Math.min(Math.min(miny, c[1]), c[3]), c[5]), c[7]);
                maxx = Math.max(Math.max(Math.max(Math.max(maxx, c[0]), c[2]), c[4]), c[6]);
                maxy = Math.max(Math.max(Math.max(Math.max(maxy, c[1]), c[3]), c[5]), c[7]);
            }
            double aspect = (maxx - minx) / (maxy - miny);
            if (aspect > ((double) width) / ((double) height)) {
                double h = ((double) width) / aspect;
                JavaCV.getPerspectiveTransform(new double[]{minx, miny, maxx, miny, maxx, maxy, minx, maxy}, new double[]{0.0d, ((double) height) - h, width, ((double) height) - h, width, height, 0.0d, height}, this.prewarp);
            } else {
                double w = ((double) height) * aspect;
                JavaCV.getPerspectiveTransform(new double[]{minx, miny, maxx, miny, maxx, maxy, minx, maxy}, new double[]{0.0d, 0.0d, w, 0.0d, w, height, 0.0d, height}, this.prewarp);
            }
        }
        if (width > 0 && height > 0) {
            this.planeImage = IplImage.create(width, height, 8, 1);
            if (superScale == 1.0d) {
                this.superPlaneImage = null;
            } else {
                this.superPlaneImage = IplImage.create((int) Math.ceil(((double) width) * superScale), (int) Math.ceil(((double) height) * superScale), 8, 1);
            }
            setPrewarp(this.prewarp);
        }
        this.localSrcPts = CvMat.createThreadLocal(markers.length * 4, 2);
        this.localDstPts = CvMat.createThreadLocal(markers.length * 4, 2);
    }

    public CvScalar getForegroundColor() {
        return this.foregroundColor;
    }

    public void setForegroundColor(CvScalar foregroundColor) {
        this.foregroundColor = foregroundColor;
        setPrewarp(this.prewarp);
    }

    public CvScalar getBackgroundColor() {
        return this.backgroundColor;
    }

    public void setBackgroundColor(CvScalar backgroundColor) {
        this.backgroundColor = backgroundColor;
        setPrewarp(this.prewarp);
    }

    public Marker[] getMarkers() {
        return this.markers;
    }

    public void setColors(CvScalar foregroundColor, CvScalar backgroundColor) {
        this.foregroundColor = foregroundColor;
        this.backgroundColor = backgroundColor;
        setPrewarp(this.prewarp);
    }

    public CvMat getPrewarp() {
        return this.prewarp;
    }

    public void setPrewarp(CvMat prewarp) {
        this.prewarp = prewarp;
        if (this.superPlaneImage == null) {
            opencv_core.cvSet(this.planeImage, this.backgroundColor);
        } else {
            opencv_core.cvSet(this.superPlaneImage, this.backgroundColor);
        }
        for (int i = 0; i < this.markers.length; i++) {
            if (this.superPlaneImage == null) {
                this.markers[i].draw(this.planeImage, this.foregroundColor, 1.0d, prewarp);
            } else {
                this.markers[i].draw(this.superPlaneImage, this.foregroundColor, ((double) this.superPlaneImage.width()) / ((double) this.planeImage.width()), prewarp);
            }
        }
        if (this.superPlaneImage != null) {
            opencv_imgproc.cvResize(this.superPlaneImage, this.planeImage, 3);
        }
    }

    public IplImage getImage() {
        return this.planeImage;
    }

    public int getWidth() {
        return this.planeImage.width();
    }

    public int getHeight() {
        return this.planeImage.height();
    }

    public double getTotalWarp(Marker[] imagedMarkers, CvMat totalWarp) {
        return getTotalWarp(imagedMarkers, totalWarp, false);
    }

    public double getTotalWarp(Marker[] imagedMarkers, CvMat totalWarp, boolean useCenters) {
        double rmse = Double.POSITIVE_INFINITY;
        int pointsPerMarker = useCenters ? 1 : 4;
        CvMat srcPts = this.localSrcPts.get();
        srcPts.rows(this.markers.length * pointsPerMarker);
        CvMat dstPts = this.localDstPts.get();
        dstPts.rows(this.markers.length * pointsPerMarker);
        int numPoints = 0;
        for (Marker m1 : this.markers) {
            for (Marker m2 : imagedMarkers) {
                if (m1.id == m2.id) {
                    if (useCenters) {
                        srcPts.put(numPoints * 2, m1.getCenter());
                        dstPts.put(numPoints * 2, m2.getCenter());
                    } else {
                        srcPts.put(numPoints * 2, m1.corners);
                        dstPts.put(numPoints * 2, m2.corners);
                    }
                    numPoints += pointsPerMarker;
                    break;
                }
            }
        }
        if (numPoints > 4 || (srcPts.rows() == 4 && numPoints == 4)) {
            srcPts.rows(numPoints);
            dstPts.rows(numPoints);
            if (numPoints == 4) {
                JavaCV.getPerspectiveTransform(srcPts.get(), dstPts.get(), totalWarp);
            } else {
                opencv_core.cvCopy(opencv_core.cvMat(opencv_calib3d.findHomography(opencv_core.cvarrToMat(srcPts), opencv_core.cvarrToMat(dstPts))), totalWarp);
            }
            srcPts.cols(1);
            srcPts.type(6, 2);
            dstPts.cols(1);
            dstPts.type(6, 2);
            opencv_core.cvPerspectiveTransform(srcPts, srcPts, totalWarp);
            srcPts.cols(2);
            srcPts.type(6, 1);
            dstPts.cols(2);
            dstPts.type(6, 1);
            double rmse2 = 0.0d;
            for (int i = 0; i < numPoints; i++) {
                double dx = dstPts.get(i * 2) - srcPts.get(i * 2);
                double dy = dstPts.get((i * 2) + 1) - srcPts.get((i * 2) + 1);
                rmse2 += (dx * dx) + (dy * dy);
            }
            rmse = Math.sqrt(rmse2 / ((double) numPoints));
            if (this.prewarp != null) {
                CvMat tempWarp = tempWarp3x3.get();
                opencv_core.cvInvert(this.prewarp, tempWarp);
                opencv_core.cvMatMul(totalWarp, tempWarp, totalWarp);
            }
        }
        return rmse;
    }
}
