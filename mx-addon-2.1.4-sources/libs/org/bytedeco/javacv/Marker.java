package org.bytedeco.javacv;

import java.nio.ByteBuffer;
import java.util.Arrays;
import org.bytedeco.artoolkitplus.global.ARToolKitPlus;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvPoint;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/Marker.class */
public class Marker implements Cloneable {
    public int id;
    public double[] corners;
    public double confidence;
    private static IplImage[] imageCache = new IplImage[4096];
    private static final double[] src = {0.0d, 0.0d, 8.0d, 0.0d, 8.0d, 8.0d, 0.0d, 8.0d};
    private static ThreadLocal<CvMat> H3x3 = CvMat.createThreadLocal(3, 3);
    private static ThreadLocal<CvMat> srcPts4x1 = CvMat.createThreadLocal(4, 1, 6, 2);
    private static ThreadLocal<CvMat> dstPts4x1 = CvMat.createThreadLocal(4, 1, 6, 2);

    public Marker(int id, double[] corners, double confidence) {
        this.id = id;
        this.corners = corners;
        this.confidence = confidence;
    }

    public Marker(int id, double... corners) {
        this(id, corners, 1.0d);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Marker m1531clone() {
        return new Marker(this.id, (double[]) this.corners.clone(), this.confidence);
    }

    public int hashCode() {
        int hash = (37 * 7) + this.id;
        return (37 * hash) + (this.corners != null ? this.corners.hashCode() : 0);
    }

    public boolean equals(Object o) {
        if (o instanceof Marker) {
            Marker m = (Marker) o;
            return m.id == this.id && Arrays.equals(m.corners, this.corners);
        }
        return false;
    }

    public double[] getCenter() {
        double x = 0.0d;
        double y = 0.0d;
        for (int i = 0; i < 4; i++) {
            x += this.corners[2 * i];
            y += this.corners[(2 * i) + 1];
        }
        return new double[]{x / 4.0d, y / 4.0d};
    }

    public IplImage getImage() {
        return getImage(this.id);
    }

    public static IplImage getImage(int id) {
        if (imageCache[id] == null) {
            imageCache[id] = IplImage.create(8, 8, 8, 1);
            ARToolKitPlus.createImagePatternBCH(id, imageCache[id].getByteBuffer());
        }
        return imageCache[id];
    }

    public void draw(IplImage image) {
        draw(image, CvScalar.BLACK, 1.0d, null);
    }

    public void draw(IplImage image, CvScalar color, double scale, CvMat prewarp) {
        draw(image, color, scale, scale, prewarp);
    }

    public void draw(IplImage image, CvScalar color, double scaleX, double scaleY, CvMat prewarp) {
        CvMat H = H3x3.get();
        JavaCV.getPerspectiveTransform(src, this.corners, H);
        if (prewarp != null) {
            opencv_core.cvGEMM(prewarp, H, 1.0d, (CvArr) null, 0.0d, H, 0);
        }
        IplImage marker = getImage();
        ByteBuffer mbuf = marker.getByteBuffer();
        CvMat srcPts = srcPts4x1.get();
        CvMat dstPts = dstPts4x1.get();
        CvPoint tempPts = new CvPoint(4L);
        int h = marker.height();
        int w = marker.width();
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                if (mbuf.get((y * w) + x) == 0) {
                    srcPts.put(new double[]{x, y, x + 1, y, x + 1, y + 1, x, y + 1});
                    opencv_core.cvPerspectiveTransform(srcPts, dstPts, H);
                    double centerx = 0.0d;
                    double centery = 0.0d;
                    for (int i = 0; i < 4; i++) {
                        centerx += dstPts.get(i * 2);
                        centery += dstPts.get((i * 2) + 1);
                    }
                    double centerx2 = centerx / 4.0d;
                    double centery2 = centery / 4.0d;
                    for (int i2 = 0; i2 < 4; i2++) {
                        double a2 = dstPts.get(i2 * 2);
                        double b = dstPts.get((i2 * 2) + 1);
                        double dx = centerx2 - a2;
                        double dy = centery2 - b;
                        double dx2 = dx < 0.0d ? -1.0d : 0.0d;
                        double dy2 = dy < 0.0d ? -1.0d : 0.0d;
                        tempPts.position(i2).x((int) Math.round(((a2 * scaleX) + dx2) * 65536.0d));
                        tempPts.position(i2).y((int) Math.round(((b * scaleY) + dy2) * 65536.0d));
                    }
                    opencv_imgproc.cvFillConvexPoly(image, tempPts.position(0L), 4, color, 8, 16);
                }
            }
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/Marker$ArraySettings.class */
    public static class ArraySettings extends BaseChildSettings {
        int rows = 8;
        int columns = 12;
        double sizeX = 200.0d;
        double sizeY = 200.0d;
        double spacingX = 300.0d;
        double spacingY = 300.0d;
        boolean checkered = true;

        public int getRows() {
            return this.rows;
        }

        public void setRows(int rows) {
            Integer numValueOf = Integer.valueOf(this.rows);
            this.rows = rows;
            firePropertyChange("rows", numValueOf, Integer.valueOf(rows));
        }

        public int getColumns() {
            return this.columns;
        }

        public void setColumns(int columns) {
            Integer numValueOf = Integer.valueOf(this.columns);
            this.columns = columns;
            firePropertyChange("columns", numValueOf, Integer.valueOf(columns));
        }

        public double getSizeX() {
            return this.sizeX;
        }

        public void setSizeX(double sizeX) {
            Double dValueOf = Double.valueOf(this.sizeX);
            this.sizeX = sizeX;
            firePropertyChange("sizeX", dValueOf, Double.valueOf(sizeX));
        }

        public double getSizeY() {
            return this.sizeY;
        }

        public void setSizeY(double sizeY) {
            Double dValueOf = Double.valueOf(this.sizeY);
            this.sizeY = sizeY;
            firePropertyChange("sizeY", dValueOf, Double.valueOf(sizeY));
        }

        public double getSpacingX() {
            return this.spacingX;
        }

        public void setSpacingX(double spacingX) {
            Double dValueOf = Double.valueOf(this.spacingX);
            this.spacingX = spacingX;
            firePropertyChange("spacingX", dValueOf, Double.valueOf(spacingX));
        }

        public double getSpacingY() {
            return this.spacingY;
        }

        public void setSpacingY(double spacingY) {
            Double dValueOf = Double.valueOf(this.spacingY);
            this.spacingY = spacingY;
            firePropertyChange("spacingY", dValueOf, Double.valueOf(spacingY));
        }

        public boolean isCheckered() {
            return this.checkered;
        }

        public void setCheckered(boolean checkered) {
            Boolean boolValueOf = Boolean.valueOf(this.checkered);
            this.checkered = checkered;
            firePropertyChange("checkered", boolValueOf, Boolean.valueOf(checkered));
        }
    }

    public static Marker[][] createArray(ArraySettings settings) {
        return createArray(settings, 0.0d, 0.0d);
    }

    public static Marker[][] createArray(ArraySettings settings, double marginx, double marginy) {
        Marker[] markers = new Marker[settings.rows * settings.columns];
        int id = 0;
        for (int y = 0; y < settings.rows; y++) {
            for (int x = 0; x < settings.columns; x++) {
                double sx = settings.sizeX / 2.0d;
                double sy = settings.sizeY / 2.0d;
                double cx = (((double) x) * settings.spacingX) + sx + marginx;
                double cy = (((double) y) * settings.spacingY) + sy + marginy;
                markers[id] = new Marker(id, new double[]{cx - sx, cy - sy, cx + sx, cy - sy, cx + sx, cy + sy, cx - sx, cy + sy}, 1.0d);
                id++;
            }
        }
        if (!settings.checkered) {
            return new Marker[][]{markers};
        }
        Marker[] markers1 = new Marker[markers.length / 2];
        Marker[] markers2 = new Marker[markers.length / 2];
        for (int i = 0; i < markers.length; i++) {
            int x2 = i % settings.columns;
            int y2 = i / settings.columns;
            if ((x2 % 2 == 0) ^ (y2 % 2 == 0)) {
                markers2[i / 2] = markers[i];
            } else {
                markers1[i / 2] = markers[i];
            }
        }
        return new Marker[][]{markers2, markers1};
    }

    public static Marker[][] createArray(int rows, int columns, double sizeX, double sizeY, double spacingX, double spacingY, boolean checkered, double marginx, double marginy) {
        ArraySettings s = new ArraySettings();
        s.rows = rows;
        s.columns = columns;
        s.sizeX = sizeX;
        s.sizeY = sizeY;
        s.spacingX = spacingX;
        s.spacingY = spacingY;
        s.checkered = checkered;
        return createArray(s, marginx, marginy);
    }

    public static void applyWarp(Marker[] markers, CvMat warp) {
        CvMat pts = srcPts4x1.get();
        for (Marker m : markers) {
            opencv_core.cvPerspectiveTransform(pts.put(m.corners), pts, warp);
            pts.get(m.corners);
        }
    }

    public String toString() {
        String s = "[" + this.id + ": (" + this.corners[0] + ", " + this.corners[1] + ") (" + this.corners[2] + ", " + this.corners[3] + ") (" + this.corners[4] + ", " + this.corners[5] + ") (" + this.corners[6] + ", " + this.corners[7] + ")]";
        return s;
    }
}
