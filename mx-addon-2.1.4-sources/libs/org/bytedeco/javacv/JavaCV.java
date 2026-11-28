package org.bytedeco.javacv;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvBox2D;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvPoint2D32f;
import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.CvSize2D32f;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_imgproc.CvMoments;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/JavaCV.class */
public class JavaCV {
    public static final double SQRT2 = 1.4142135623730951d;
    public static final double FLT_EPSILON = 1.1920928955078125E-7d;
    public static final double DBL_EPSILON = 2.220446049250313E-16d;
    private static ThreadLocal<CvMoments> moments;
    private static ThreadLocal<CvMat> A8x8;
    private static ThreadLocal<CvMat> b8x1;
    private static ThreadLocal<CvMat> x8x1;
    private static ThreadLocal<CvMat> A3x3;
    private static ThreadLocal<CvMat> b3x1;
    private static ThreadLocal<CvMat> n3x1;
    private static ThreadLocal<CvMat> H3x3;
    private static ThreadLocal<CvMat> M3x2;
    private static ThreadLocal<CvMat> S2x2;
    private static ThreadLocal<CvMat> U3x2;
    private static ThreadLocal<CvMat> V2x2;
    private static ThreadLocal<CvMat> R13x3;
    private static ThreadLocal<CvMat> R23x3;
    private static ThreadLocal<CvMat> t13x1;
    private static ThreadLocal<CvMat> t23x1;
    private static ThreadLocal<CvMat> n13x1;
    private static ThreadLocal<CvMat> n23x1;
    private static ThreadLocal<CvMat> H13x3;
    private static ThreadLocal<CvMat> H23x3;
    private static ThreadLocal<CvMat> S3x3;
    private static ThreadLocal<CvMat> U3x3;
    private static ThreadLocal<CvMat> V3x3;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !JavaCV.class.desiredAssertionStatus();
        moments = CvMoments.createThreadLocal();
        A8x8 = CvMat.createThreadLocal(8, 8);
        b8x1 = CvMat.createThreadLocal(8, 1);
        x8x1 = CvMat.createThreadLocal(8, 1);
        A3x3 = CvMat.createThreadLocal(3, 3);
        b3x1 = CvMat.createThreadLocal(3, 1);
        n3x1 = CvMat.createThreadLocal(3, 1);
        H3x3 = CvMat.createThreadLocal(3, 3);
        M3x2 = CvMat.createThreadLocal(3, 2);
        S2x2 = CvMat.createThreadLocal(2, 2);
        U3x2 = CvMat.createThreadLocal(3, 2);
        V2x2 = CvMat.createThreadLocal(2, 2);
        R13x3 = CvMat.createThreadLocal(3, 3);
        R23x3 = CvMat.createThreadLocal(3, 3);
        t13x1 = CvMat.createThreadLocal(3, 1);
        t23x1 = CvMat.createThreadLocal(3, 1);
        n13x1 = CvMat.createThreadLocal(3, 1);
        n23x1 = CvMat.createThreadLocal(3, 1);
        H13x3 = CvMat.createThreadLocal(3, 3);
        H23x3 = CvMat.createThreadLocal(3, 3);
        S3x3 = CvMat.createThreadLocal(3, 3);
        U3x3 = CvMat.createThreadLocal(3, 3);
        V3x3 = CvMat.createThreadLocal(3, 3);
    }

    public static double distanceToLine(double x1, double y1, double x2, double y2, double x3, double y3) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double d2 = (dx * dx) + (dy * dy);
        double u = (((x3 - x1) * dx) + ((y3 - y1) * dy)) / d2;
        double x = x1 + (u * dx);
        double y = y1 + (u * dy);
        double dx2 = x - x3;
        double dy2 = y - y3;
        return (dx2 * dx2) + (dy2 * dy2);
    }

    public static CvBox2D boundedRect(CvMat contour, CvBox2D box) {
        int contourLength = contour.length();
        CvMoments m = moments.get();
        opencv_imgproc.cvMoments(contour, m, 0);
        double inv_m00 = 1.0d / m.m00();
        double centerX = m.m10() * inv_m00;
        double centerY = m.m01() * inv_m00;
        float[] pts = new float[8];
        CvPoint2D32f center = box.center();
        CvSize2D32f size = box.size();
        center.put(centerX, centerY);
        opencv_imgproc.cvBoxPoints(box, pts);
        float scale = Float.POSITIVE_INFINITY;
        for (int i = 0; i < 4; i++) {
            double x2 = pts[2 * i];
            double y2 = pts[(2 * i) + 1];
            for (int j = 0; j < contourLength; j++) {
                int k = (j + 1) % contourLength;
                double x3 = contour.get(2 * j);
                double y3 = contour.get((2 * j) + 1);
                double x4 = contour.get(2 * k);
                double y4 = contour.get((2 * k) + 1);
                double d = ((y4 - y3) * (x2 - centerX)) - ((x4 - x3) * (y2 - centerY));
                double ua = (((x4 - x3) * (centerY - y3)) - ((y4 - y3) * (centerX - x3))) / d;
                double ub = (((x2 - centerX) * (centerY - y3)) - ((y2 - centerY) * (centerX - x3))) / d;
                if (ub >= 0.0d && ub <= 1.0d && ua >= 0.0d && ua < scale) {
                    scale = (float) ua;
                }
            }
        }
        size.width(scale * size.width()).height(scale * size.height());
        return box;
    }

    public static CvRect boundingRect(double[] contour, CvRect rect, int padX, int padY, int alignX, int alignY) {
        double minX = contour[0];
        double minY = contour[1];
        double maxX = contour[0];
        double maxY = contour[1];
        for (int i = 1; i < contour.length / 2; i++) {
            double x = contour[2 * i];
            double y = contour[(2 * i) + 1];
            minX = Math.min(minX, x);
            minY = Math.min(minY, y);
            maxX = Math.max(maxX, x);
            maxY = Math.max(maxY, y);
        }
        int x2 = ((int) Math.floor(Math.max(rect.x(), minX - ((double) padX)) / ((double) alignX))) * alignX;
        int y2 = ((int) Math.floor(Math.max(rect.y(), minY - ((double) padY)) / ((double) alignY))) * alignY;
        int width = (((int) Math.ceil(Math.min(rect.width(), maxX + ((double) padX)) / ((double) alignX))) * alignX) - x2;
        int height = (((int) Math.ceil(Math.min(rect.height(), maxY + ((double) padY)) / ((double) alignY))) * alignY) - y2;
        return rect.x(x2).y(y2).width(Math.max(0, width)).height(Math.max(0, height));
    }

    public static CvMat getPerspectiveTransform(double[] src, double[] dst, CvMat map_matrix) {
        CvMat A = A8x8.get();
        CvMat b = b8x1.get();
        CvMat x = x8x1.get();
        for (int i = 0; i < 4; i++) {
            A.put((i * 8) + 0, src[i * 2]);
            A.put(((i + 4) * 8) + 3, src[i * 2]);
            A.put((i * 8) + 1, src[(i * 2) + 1]);
            A.put(((i + 4) * 8) + 4, src[(i * 2) + 1]);
            A.put((i * 8) + 2, 1.0d);
            A.put(((i + 4) * 8) + 5, 1.0d);
            A.put((i * 8) + 3, 0.0d);
            A.put((i * 8) + 4, 0.0d);
            A.put((i * 8) + 5, 0.0d);
            A.put(((i + 4) * 8) + 0, 0.0d);
            A.put(((i + 4) * 8) + 1, 0.0d);
            A.put(((i + 4) * 8) + 2, 0.0d);
            A.put((i * 8) + 6, (-src[i * 2]) * dst[i * 2]);
            A.put((i * 8) + 7, (-src[(i * 2) + 1]) * dst[i * 2]);
            A.put(((i + 4) * 8) + 6, (-src[i * 2]) * dst[(i * 2) + 1]);
            A.put(((i + 4) * 8) + 7, (-src[(i * 2) + 1]) * dst[(i * 2) + 1]);
            b.put(i, dst[i * 2]);
            b.put(i + 4, dst[(i * 2) + 1]);
        }
        opencv_core.cvSolve(A, b, x, 0);
        map_matrix.put(x.get());
        map_matrix.put(8, 1.0d);
        return map_matrix;
    }

    public static void perspectiveTransform(double[] src, double[] dst, CvMat map_matrix) {
        double[] mat = map_matrix.get();
        for (int j = 0; j < src.length; j += 2) {
            double x = src[j];
            double y = src[j + 1];
            double w = (x * mat[6]) + (y * mat[7]) + mat[8];
            if (Math.abs(w) > 1.1920928955078125E-7d) {
                double w2 = 1.0d / w;
                dst[j] = ((x * mat[0]) + (y * mat[1]) + mat[2]) * w2;
                dst[j + 1] = ((x * mat[3]) + (y * mat[4]) + mat[5]) * w2;
            } else {
                dst[j + 1] = 0.0d;
                dst[j] = 0.0d;
            }
        }
    }

    public static CvMat getPlaneParameters(double[] src, double[] dst, CvMat invSrcK, CvMat dstK, CvMat R, CvMat t, CvMat n) {
        CvMat A = A3x3.get();
        CvMat b = b3x1.get();
        double[] x = new double[6];
        double[] y = new double[6];
        perspectiveTransform(src, x, invSrcK);
        opencv_core.cvInvert(dstK, A);
        perspectiveTransform(dst, y, A);
        for (int i = 0; i < 3; i++) {
            A.put(i, 0, ((t.get(2) * y[i * 2]) - t.get(0)) * x[i * 2]);
            A.put(i, 1, ((t.get(2) * y[i * 2]) - t.get(0)) * x[(i * 2) + 1]);
            A.put(i, 2, (t.get(2) * y[i * 2]) - t.get(0));
            b.put(i, ((((R.get(2, 0) * x[i * 2]) + (R.get(2, 1) * x[(i * 2) + 1])) + R.get(2, 2)) * y[i * 2]) - (((R.get(0, 0) * x[i * 2]) + (R.get(0, 1) * x[(i * 2) + 1])) + R.get(0, 2)));
        }
        opencv_core.cvSolve(A, b, n, 0);
        return n;
    }

    public static CvMat getPerspectiveTransform(double[] src, double[] dst, CvMat invSrcK, CvMat dstK, CvMat R, CvMat t, CvMat H) {
        CvMat n = n3x1.get();
        getPlaneParameters(src, dst, invSrcK, dstK, R, t, n);
        opencv_core.cvGEMM(t, n, -1.0d, R, 1.0d, H, 2);
        opencv_core.cvMatMul(dstK, H, H);
        opencv_core.cvMatMul(H, invSrcK, H);
        return H;
    }

    public static void perspectiveTransform(double[] src, double[] dst, CvMat invSrcK, CvMat dstK, CvMat R, CvMat t, CvMat n, boolean invert) {
        CvMat H = H3x3.get();
        opencv_core.cvGEMM(t, n, -1.0d, R, 1.0d, H, 2);
        opencv_core.cvMatMul(dstK, H, H);
        opencv_core.cvMatMul(H, invSrcK, H);
        if (invert) {
            opencv_core.cvInvert(H, H);
        }
        perspectiveTransform(src, dst, H);
    }

    public static void HtoRt(CvMat H, CvMat R, CvMat t) {
        CvMat M = M3x2.get();
        CvMat S = S2x2.get();
        CvMat U = U3x2.get();
        CvMat V = V2x2.get();
        M.put(new double[]{H.get(0), H.get(1), H.get(3), H.get(4), H.get(6), H.get(7)});
        opencv_core.cvSVD(M, S, U, V, 4);
        double lambda = S.get(3);
        t.put(new double[]{H.get(2) / lambda, H.get(5) / lambda, H.get(8) / lambda});
        opencv_core.cvMatMul(U, V, M);
        R.put(new double[]{M.get(0), M.get(1), (M.get(2) * M.get(5)) - (M.get(3) * M.get(4)), M.get(2), M.get(3), (M.get(1) * M.get(4)) - (M.get(0) * M.get(5)), M.get(4), M.get(5), (M.get(0) * M.get(3)) - (M.get(1) * M.get(2))});
    }

    public static double HnToRt(CvMat H, CvMat n, CvMat R, CvMat t) {
        double err;
        CvMat S = S3x3.get();
        CvMat U = U3x3.get();
        CvMat V = V3x3.get();
        opencv_core.cvSVD(H, S, U, V, 0);
        CvMat R1 = R13x3.get();
        CvMat R2 = R23x3.get();
        CvMat t1 = t13x1.get();
        CvMat t2 = t23x1.get();
        CvMat n1 = n13x1.get();
        CvMat n2 = n23x1.get();
        CvMat H1 = H13x3.get();
        CvMat H2 = H23x3.get();
        homogToRt(S, U, V, R1, t1, n1, R2, t2, n2);
        opencv_core.cvGEMM(R1, H, 1.0d / S.get(4), (CvArr) null, 0.0d, H1, 1);
        opencv_core.cvGEMM(R2, H, 1.0d / S.get(4), (CvArr) null, 0.0d, H2, 1);
        H1.put(0, H1.get(0) - 1.0d);
        H1.put(4, H1.get(4) - 1.0d);
        H1.put(8, H1.get(8) - 1.0d);
        H2.put(0, H2.get(0) - 1.0d);
        H2.put(4, H2.get(4) - 1.0d);
        H2.put(8, H2.get(8) - 1.0d);
        double d = Math.abs(n.get(0)) + Math.abs(n.get(1)) + Math.abs(n.get(2));
        double[] s = {-Math.signum(n.get(0)), -Math.signum(n.get(1)), -Math.signum(n.get(2))};
        t1.put(new double[]{0.0d, 0.0d, 0.0d});
        t2.put(new double[]{0.0d, 0.0d, 0.0d});
        for (int i = 0; i < 3; i++) {
            t1.put(0, t1.get(0) + ((s[i] * H1.get(i)) / d));
            t1.put(1, t1.get(1) + ((s[i] * H1.get(i + 3)) / d));
            t1.put(2, t1.get(2) + ((s[i] * H1.get(i + 6)) / d));
            t2.put(0, t2.get(0) + ((s[i] * H2.get(i)) / d));
            t2.put(1, t2.get(1) + ((s[i] * H2.get(i + 3)) / d));
            t2.put(2, t2.get(2) + ((s[i] * H2.get(i + 6)) / d));
        }
        opencv_core.cvGEMM(t1, n, 1.0d, H1, 1.0d, H1, 2);
        opencv_core.cvGEMM(t2, n, 1.0d, H2, 1.0d, H2, 2);
        double err1 = opencv_core.cvNorm(H1);
        double err2 = opencv_core.cvNorm(H2);
        if (err1 < err2) {
            if (R != null) {
                R.put(R1);
            }
            if (t != null) {
                t.put(t1);
            }
            err = err1;
        } else {
            if (R != null) {
                R.put(R2);
            }
            if (t != null) {
                t.put(t2);
            }
            err = err2;
        }
        return err;
    }

    public static double homogToRt(CvMat H, CvMat R1, CvMat t1, CvMat n1, CvMat R2, CvMat t2, CvMat n2) {
        CvMat S = S3x3.get();
        CvMat U = U3x3.get();
        CvMat V = V3x3.get();
        opencv_core.cvSVD(H, S, U, V, 0);
        double zeta = homogToRt(S, U, V, R1, t1, n1, R2, t2, n2);
        return zeta;
    }

    public static double homogToRt(CvMat S, CvMat U, CvMat V, CvMat R1, CvMat t1, CvMat n1, CvMat R2, CvMat t2, CvMat n2) {
        double s1 = S.get(0) / S.get(4);
        double s3 = S.get(8) / S.get(4);
        double zeta = s1 - s3;
        double a1 = Math.sqrt(1.0d - (s3 * s3));
        double b1 = Math.sqrt((s1 * s1) - 1.0d);
        double[] ab = unitize(a1, b1);
        double[] cd = unitize(1.0d + (s1 * s3), a1 * b1);
        double[] ef = unitize((-ab[1]) / s1, (-ab[0]) / s3);
        R1.put(new double[]{cd[0], 0.0d, cd[1], 0.0d, 1.0d, 0.0d, -cd[1], 0.0d, cd[0]});
        opencv_core.cvGEMM(U, R1, 1.0d, (CvArr) null, 0.0d, R1, 0);
        opencv_core.cvGEMM(R1, V, 1.0d, (CvArr) null, 0.0d, R1, 2);
        R2.put(new double[]{cd[0], 0.0d, -cd[1], 0.0d, 1.0d, 0.0d, cd[1], 0.0d, cd[0]});
        opencv_core.cvGEMM(U, R2, 1.0d, (CvArr) null, 0.0d, R2, 0);
        opencv_core.cvGEMM(R2, V, 1.0d, (CvArr) null, 0.0d, R2, 2);
        double[] v1 = {V.get(0), V.get(3), V.get(6)};
        double[] v3 = {V.get(2), V.get(5), V.get(8)};
        double sign1 = 1.0d;
        double sign2 = 1.0d;
        for (int i = 2; i >= 0; i--) {
            n1.put(i, sign1 * ((ab[1] * v1[i]) - (ab[0] * v3[i])));
            n2.put(i, sign2 * ((ab[1] * v1[i]) + (ab[0] * v3[i])));
            t1.put(i, sign1 * ((ef[0] * v1[i]) + (ef[1] * v3[i])));
            t2.put(i, sign2 * ((ef[0] * v1[i]) - (ef[1] * v3[i])));
            if (i == 2) {
                if (n1.get(2) < 0.0d) {
                    n1.put(2, -n1.get(2));
                    t1.put(2, -t1.get(2));
                    sign1 = -1.0d;
                }
                if (n2.get(2) < 0.0d) {
                    n2.put(2, -n2.get(2));
                    t2.put(2, -t2.get(2));
                    sign2 = -1.0d;
                }
            }
        }
        return zeta;
    }

    public static double[] unitize(double a2, double b) {
        double norm = Math.sqrt((a2 * a2) + (b * b));
        if (norm > 1.1920928955078125E-7d) {
            a2 /= norm;
            b /= norm;
        }
        return new double[]{a2, b};
    }

    public static void adaptiveThreshold(IplImage srcImage, IplImage sumImage, IplImage sqSumImage, IplImage dstImage, final boolean invert, final int windowMax, final int windowMin, double varMultiplier, final double k) {
        final int w = srcImage.width();
        final int h = srcImage.height();
        int srcChannels = srcImage.nChannels();
        final int srcDepth = srcImage.depth();
        int dstDepth = dstImage.depth();
        if (srcChannels > 1 && dstDepth == 8) {
            opencv_imgproc.cvCvtColor(srcImage, dstImage, srcChannels == 4 ? 11 : 6);
            srcImage = dstImage;
        }
        final ByteBuffer srcBuf = srcImage.getByteBuffer();
        final ByteBuffer dstBuf = dstImage.getByteBuffer();
        final DoubleBuffer sumBuf = sumImage.getDoubleBuffer();
        final DoubleBuffer sqSumBuf = sqSumImage.getDoubleBuffer();
        final int srcStep = srcImage.widthStep();
        final int dstStep = dstImage.widthStep();
        final int sumStep = sumImage.widthStep();
        final int sqSumStep = sqSumImage.widthStep();
        opencv_imgproc.cvIntegral(srcImage, sumImage, sqSumImage, (CvArr) null);
        double totalMean = (((sumBuf.get((((h - 1) * sumStep) / 8) + (w - 1)) - sumBuf.get(((h - 1) * sumStep) / 8)) - sumBuf.get(w - 1)) + sumBuf.get(0)) / ((double) (w * h));
        double totalSqMean = ((sqSumBuf.get((((h - 1) * sqSumStep) / 8) + (w - 1)) - sqSumBuf.get(((h - 1) * sqSumStep) / 8)) - sqSumBuf.get(w - 1)) + sqSumBuf.get(0);
        double totalVar = (totalSqMean / ((double) (w * h))) - (totalMean * totalMean);
        final double targetVar = totalVar * varMultiplier;
        Parallel.loop(0, h, new Parallel.Looper() { // from class: org.bytedeco.javacv.JavaCV.1
            static final /* synthetic */ boolean $assertionsDisabled;

            static {
                $assertionsDisabled = !JavaCV.class.desiredAssertionStatus();
            }

            @Override // org.bytedeco.javacv.Parallel.Looper
            public void loop(int from, int to, int looperID) {
                for (int y = from; y < to; y++) {
                    for (int x = 0; x < w; x++) {
                        double mean = 0.0d;
                        int upperLimit = windowMax;
                        int lowerLimit = windowMin;
                        int i = upperLimit;
                        while (true) {
                            int window = i;
                            if (upperLimit - lowerLimit <= 2) {
                                break;
                            }
                            int x1 = Math.max(x - (window / 2), 0);
                            int x2 = Math.min(x + (window / 2) + 1, w);
                            int y1 = Math.max(y - (window / 2), 0);
                            int y2 = Math.min(y + (window / 2) + 1, h);
                            double mean2 = ((sumBuf.get(((y2 * sumStep) / 8) + x2) - sumBuf.get(((y2 * sumStep) / 8) + x1)) - sumBuf.get(((y1 * sumStep) / 8) + x2)) + sumBuf.get(((y1 * sumStep) / 8) + x1);
                            mean = mean2 / ((double) (window * window));
                            double sqMean = ((sqSumBuf.get(((y2 * sqSumStep) / 8) + x2) - sqSumBuf.get(((y2 * sqSumStep) / 8) + x1)) - sqSumBuf.get(((y1 * sqSumStep) / 8) + x2)) + sqSumBuf.get(((y1 * sqSumStep) / 8) + x1);
                            double var = (sqMean / ((double) (window * window))) - (mean * mean);
                            if (window == upperLimit && var < targetVar) {
                                break;
                            }
                            if (var > targetVar) {
                                upperLimit = window;
                            } else {
                                lowerLimit = window;
                            }
                            i = (((lowerLimit + ((upperLimit - lowerLimit) / 2)) / 2) * 2) + 1;
                        }
                        double value = 0.0d;
                        if (srcDepth == 8) {
                            value = srcBuf.get((y * srcStep) + x) & 255;
                        } else if (srcDepth == 32) {
                            value = srcBuf.getFloat((y * srcStep) + (4 * x));
                        } else if (srcDepth == 64) {
                            value = srcBuf.getDouble((y * srcStep) + (8 * x));
                        } else if (!$assertionsDisabled) {
                            throw new AssertionError();
                        }
                        if (invert) {
                            double threshold = 255.0d - ((255.0d - mean) * k);
                            dstBuf.put((y * dstStep) + x, value < threshold ? (byte) -1 : (byte) 0);
                        } else {
                            double threshold2 = mean * k;
                            dstBuf.put((y * dstStep) + x, value > threshold2 ? (byte) -1 : (byte) 0);
                        }
                    }
                }
            }
        });
    }

    public static void hysteresisThreshold(IplImage srcImage, IplImage dstImage, double highThresh, double lowThresh, double maxValue) {
        int highThreshold = (int) Math.round(highThresh);
        int lowThreshold = (int) Math.round(lowThresh);
        byte medValue = (byte) Math.round(maxValue / 2.0d);
        byte highValue = (byte) Math.round(maxValue);
        int height = srcImage.height();
        int width = srcImage.width();
        ByteBuffer srcData = srcImage.getByteBuffer();
        ByteBuffer dstData = dstImage.getByteBuffer();
        int srcStep = srcImage.widthStep();
        int dstStep = dstImage.widthStep();
        int srcIndex = 0;
        int dstIndex = 0;
        int in = srcData.get(0 + 0) & 255;
        if (in >= highThreshold) {
            dstData.put(0 + 0, highValue);
        } else if (in < lowThreshold) {
            dstData.put(0 + 0, (byte) 0);
        } else {
            dstData.put(0 + 0, medValue);
        }
        for (int i = 1; i < width - 1; i++) {
            int in2 = srcData.get(0 + i) & 255;
            if (in2 >= highThreshold) {
                dstData.put(0 + i, highValue);
            } else if (in2 < lowThreshold) {
                dstData.put(0 + i, (byte) 0);
            } else {
                byte prev = dstData.get((0 + i) - 1);
                if (prev == highValue) {
                    dstData.put(0 + i, highValue);
                } else {
                    dstData.put(0 + i, medValue);
                }
            }
        }
        int i2 = width - 1;
        int in3 = srcData.get(0 + i2) & 255;
        if (in3 >= highThreshold) {
            dstData.put(0 + i2, highValue);
        } else if (in3 < lowThreshold) {
            dstData.put(0 + i2, (byte) 0);
        } else {
            byte prev2 = dstData.get((0 + i2) - 1);
            if (prev2 == highValue) {
                dstData.put(0 + i2, highValue);
            } else {
                dstData.put(0 + i2, medValue);
            }
        }
        int height2 = height - 1;
        while (true) {
            int i3 = height2;
            height2--;
            if (i3 <= 0) {
                break;
            }
            srcIndex += srcStep;
            dstIndex += dstStep;
            int in4 = srcData.get(srcIndex + 0) & 255;
            if (in4 >= highThreshold) {
                dstData.put(dstIndex + 0, highValue);
            } else if (in4 < lowThreshold) {
                dstData.put(dstIndex + 0, (byte) 0);
            } else {
                byte prev1 = dstData.get((dstIndex + 0) - dstStep);
                byte prev3 = dstData.get(((dstIndex + 0) - dstStep) + 1);
                if (prev1 == highValue || prev3 == highValue) {
                    dstData.put(dstIndex + 0, highValue);
                } else {
                    dstData.put(dstIndex + 0, medValue);
                }
            }
            for (int i4 = 1; i4 < width - 1; i4++) {
                int in5 = srcData.get(srcIndex + i4) & 255;
                if (in5 >= highThreshold) {
                    dstData.put(dstIndex + i4, highValue);
                } else if (in5 < lowThreshold) {
                    dstData.put(dstIndex + i4, (byte) 0);
                } else {
                    byte prev4 = dstData.get((dstIndex + i4) - 1);
                    byte prev5 = dstData.get(((dstIndex + i4) - dstStep) - 1);
                    byte prev6 = dstData.get((dstIndex + i4) - dstStep);
                    byte prev7 = dstData.get(((dstIndex + i4) - dstStep) + 1);
                    if (prev4 == highValue || prev5 == highValue || prev6 == highValue || prev7 == highValue) {
                        dstData.put(dstIndex + i4, highValue);
                    } else {
                        dstData.put(dstIndex + i4, medValue);
                    }
                }
            }
            int i5 = width - 1;
            int in6 = srcData.get(srcIndex + i5) & 255;
            if (in6 >= highThreshold) {
                dstData.put(dstIndex + i5, highValue);
            } else if (in6 < lowThreshold) {
                dstData.put(dstIndex + i5, (byte) 0);
            } else {
                byte prev8 = dstData.get((dstIndex + i5) - 1);
                byte prev9 = dstData.get(((dstIndex + i5) - dstStep) - 1);
                byte prev10 = dstData.get((dstIndex + i5) - dstStep);
                if (prev8 == highValue || prev9 == highValue || prev10 == highValue) {
                    dstData.put(dstIndex + i5, highValue);
                } else {
                    dstData.put(dstIndex + i5, medValue);
                }
            }
        }
        int height3 = srcImage.height();
        int width2 = srcImage.width();
        int dstIndex2 = (height3 - 1) * dstStep;
        int i6 = width2 - 1;
        if (dstData.get(dstIndex2 + i6) == medValue) {
            dstData.put(dstIndex2 + i6, (byte) 0);
        }
        for (int i7 = width2 - 2; i7 > 0; i7--) {
            if (dstData.get(dstIndex2 + i7) == medValue) {
                if (dstData.get(dstIndex2 + i7 + 1) == highValue) {
                    dstData.put(dstIndex2 + i7, highValue);
                } else {
                    dstData.put(dstIndex2 + i7, (byte) 0);
                }
            }
        }
        if (dstData.get(dstIndex2 + 0) == medValue) {
            if (dstData.get(dstIndex2 + 0 + 1) == highValue) {
                dstData.put(dstIndex2 + 0, highValue);
            } else {
                dstData.put(dstIndex2 + 0, (byte) 0);
            }
        }
        int height4 = height3 - 1;
        while (true) {
            int i8 = height4;
            height4--;
            if (i8 > 0) {
                dstIndex2 -= dstStep;
                int i9 = width2 - 1;
                if (dstData.get(dstIndex2 + i9) == medValue) {
                    if (dstData.get(dstIndex2 + i9 + dstStep) == highValue || dstData.get(((dstIndex2 + i9) + dstStep) - 1) == highValue) {
                        dstData.put(dstIndex2 + i9, highValue);
                    } else {
                        dstData.put(dstIndex2 + i9, (byte) 0);
                    }
                }
                for (int i10 = width2 - 2; i10 > 0; i10--) {
                    if (dstData.get(dstIndex2 + i10) == medValue) {
                        if (dstData.get(dstIndex2 + i10 + 1) == highValue || dstData.get(dstIndex2 + i10 + dstStep + 1) == highValue || dstData.get(dstIndex2 + i10 + dstStep) == highValue || dstData.get(((dstIndex2 + i10) + dstStep) - 1) == highValue) {
                            dstData.put(dstIndex2 + i10, highValue);
                        } else {
                            dstData.put(dstIndex2 + i10, (byte) 0);
                        }
                    }
                }
                if (dstData.get(dstIndex2 + 0) == medValue) {
                    if (dstData.get(dstIndex2 + 0 + 1) == highValue || dstData.get(dstIndex2 + 0 + dstStep + 1) == highValue || dstData.get(dstIndex2 + 0 + dstStep) == highValue) {
                        dstData.put(dstIndex2 + 0, highValue);
                    } else {
                        dstData.put(dstIndex2 + 0, (byte) 0);
                    }
                }
            } else {
                return;
            }
        }
    }

    public static void clamp(IplImage src, IplImage dst, double min, double max) {
        switch (src.depth()) {
            case -2147483640:
                ByteBuffer sb = src.getByteBuffer();
                ByteBuffer db = dst.getByteBuffer();
                for (int i = 0; i < sb.capacity(); i++) {
                    db.put(i, (byte) Math.max(Math.min(sb.get(i), max), min));
                }
                return;
            case -2147483632:
                ShortBuffer sb2 = src.getShortBuffer();
                ShortBuffer db2 = dst.getShortBuffer();
                for (int i2 = 0; i2 < sb2.capacity(); i2++) {
                    db2.put(i2, (short) Math.max(Math.min(sb2.get(i2), max), min));
                }
                return;
            case -2147483616:
                IntBuffer sb3 = src.getIntBuffer();
                IntBuffer db3 = dst.getIntBuffer();
                for (int i3 = 0; i3 < sb3.capacity(); i3++) {
                    db3.put(i3, (int) Math.max(Math.min(sb3.get(i3), max), min));
                }
                return;
            case 8:
                ByteBuffer sb4 = src.getByteBuffer();
                ByteBuffer db4 = dst.getByteBuffer();
                for (int i4 = 0; i4 < sb4.capacity(); i4++) {
                    db4.put(i4, (byte) Math.max(Math.min(sb4.get(i4) & 255, max), min));
                }
                return;
            case 16:
                ShortBuffer sb5 = src.getShortBuffer();
                ShortBuffer db5 = dst.getShortBuffer();
                for (int i5 = 0; i5 < sb5.capacity(); i5++) {
                    db5.put(i5, (short) Math.max(Math.min(sb5.get(i5) & 65535, max), min));
                }
                return;
            case 32:
                FloatBuffer sb6 = src.getFloatBuffer();
                FloatBuffer db6 = dst.getFloatBuffer();
                for (int i6 = 0; i6 < sb6.capacity(); i6++) {
                    db6.put(i6, (float) Math.max(Math.min(sb6.get(i6), max), min));
                }
                return;
            case 64:
                DoubleBuffer sb7 = src.getDoubleBuffer();
                DoubleBuffer db7 = dst.getDoubleBuffer();
                for (int i7 = 0; i7 < sb7.capacity(); i7++) {
                    db7.put(i7, Math.max(Math.min(sb7.get(i7), max), min));
                }
                return;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                return;
        }
    }

    public static double norm(double[] v) {
        return norm(v, 2.0d);
    }

    public static double norm(double[] v, double p) {
        double norm = 0.0d;
        if (p == 1.0d) {
            for (double e : v) {
                norm += Math.abs(e);
            }
        } else if (p == 2.0d) {
            for (double e2 : v) {
                norm += e2 * e2;
            }
            norm = Math.sqrt(norm);
        } else if (p == Double.POSITIVE_INFINITY) {
            for (double e3 : v) {
                double e4 = Math.abs(e3);
                if (e4 > norm) {
                    norm = e4;
                }
            }
        } else if (p == Double.NEGATIVE_INFINITY) {
            norm = Double.MAX_VALUE;
            for (double e5 : v) {
                double e6 = Math.abs(e5);
                if (e6 < norm) {
                    norm = e6;
                }
            }
        } else {
            for (double e7 : v) {
                norm += Math.pow(Math.abs(e7), p);
            }
            norm = Math.pow(norm, 1.0d / p);
        }
        return norm;
    }

    public static double norm(CvMat A) {
        return norm(A, 2.0d);
    }

    public static double norm(CvMat A, double p) {
        return norm(A, p, null);
    }

    public static double norm(CvMat A, double p, CvMat W) {
        double norm = -1.0d;
        if (p == 1.0d) {
            int cols = A.cols();
            int rows = A.rows();
            for (int j = 0; j < cols; j++) {
                double n = 0.0d;
                for (int i = 0; i < rows; i++) {
                    n += Math.abs(A.get(i, j));
                }
                norm = Math.max(n, norm);
            }
        } else if (p == 2.0d) {
            int size = Math.min(A.rows(), A.cols());
            if (W == null || W.rows() != size || W.cols() != 1) {
                W = CvMat.create(size, 1);
            }
            opencv_core.cvSVD(A, W, (CvArr) null, (CvArr) null, 0);
            norm = W.get(0);
        } else if (p == Double.POSITIVE_INFINITY) {
            int rows2 = A.rows();
            int cols2 = A.cols();
            for (int i2 = 0; i2 < rows2; i2++) {
                double n2 = 0.0d;
                for (int j2 = 0; j2 < cols2; j2++) {
                    n2 += Math.abs(A.get(i2, j2));
                }
                norm = Math.max(n2, norm);
            }
        } else if (!$assertionsDisabled) {
            throw new AssertionError();
        }
        return norm;
    }

    public static double cond(CvMat A) {
        return cond(A, 2.0d);
    }

    public static double cond(CvMat A, double p) {
        return cond(A, p, null);
    }

    public static double cond(CvMat A, double p, CvMat W) {
        double cond;
        if (p == 2.0d) {
            int size = Math.min(A.rows(), A.cols());
            if (W == null || W.rows() != size || W.cols() != 1) {
                W = CvMat.create(size, 1);
            }
            opencv_core.cvSVD(A, W, (CvArr) null, (CvArr) null, 0);
            cond = W.get(0) / W.get(W.length() - 1);
        } else {
            int rows = A.rows();
            int cols = A.cols();
            if (W == null || W.rows() != rows || W.cols() != cols) {
                W = CvMat.create(rows, cols);
            }
            CvMat Ainv = W;
            opencv_core.cvInvert(A, Ainv);
            cond = norm(A, p) * norm(Ainv, p);
        }
        return cond;
    }

    public static double median(double[] doubles) {
        double[] sorted = (double[]) doubles.clone();
        Arrays.sort(sorted);
        if (doubles.length % 2 == 0) {
            return (sorted[(doubles.length / 2) - 1] + sorted[doubles.length / 2]) / 2.0d;
        }
        return sorted[doubles.length / 2];
    }

    public static <T> T median(T[] tArr) {
        Object[] objArr = (Object[]) tArr.clone();
        Arrays.sort(objArr);
        return (T) objArr[objArr.length / 2];
    }

    public static void fractalTriangleWave(double[] line, int i, int j, double a2) {
        fractalTriangleWave(line, i, j, a2, -1);
    }

    public static void fractalTriangleWave(double[] line, int i, int j, double a2, int roughness) {
        int m = ((j - i) / 2) + i;
        if (i == j || i == m) {
            return;
        }
        line[m] = ((line[i] + line[j]) / 2.0d) + a2;
        if (roughness > 0 && line.length > roughness * (j - i)) {
            fractalTriangleWave(line, i, m, 0.0d, roughness);
            fractalTriangleWave(line, m, j, 0.0d, roughness);
        } else {
            fractalTriangleWave(line, i, m, a2 / 1.4142135623730951d, roughness);
            fractalTriangleWave(line, m, j, (-a2) / 1.4142135623730951d, roughness);
        }
    }

    public static void fractalTriangleWave(IplImage image, CvMat H) {
        fractalTriangleWave(image, H, -1);
    }

    public static void fractalTriangleWave(IplImage image, CvMat H, int roughness) {
        double x2;
        double d;
        if (!$assertionsDisabled && image.depth() != 32) {
            throw new AssertionError();
        }
        double[] line = new double[image.width()];
        fractalTriangleWave(line, 0, line.length / 2, 1.0d, roughness);
        fractalTriangleWave(line, line.length / 2, line.length - 1, -1.0d, roughness);
        double[] minMax = {Double.MAX_VALUE, Double.MIN_VALUE};
        int height = image.height();
        int width = image.width();
        int channels = image.nChannels();
        int step = image.widthStep();
        int start = 0;
        if (image.roi() != null) {
            height = image.roi().height();
            width = image.roi().width();
            start = ((image.roi().yOffset() * step) / 4) + (image.roi().xOffset() * channels);
        }
        FloatBuffer fb = image.getFloatBuffer(start);
        double[] h = H == null ? null : H.get();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                for (int z = 0; z < channels; z++) {
                    if (h == null) {
                        d = line[x];
                    } else {
                        double length = (((h[0] * ((double) x)) + (h[1] * ((double) y))) + h[2]) / (((h[6] * ((double) x)) + (h[7] * ((double) y))) + h[8]);
                        while (true) {
                            x2 = length;
                            if (x2 >= 0.0d) {
                                break;
                            } else {
                                length = x2 + ((double) line.length);
                            }
                        }
                        int xi2 = (int) x2;
                        double xn = x2 - ((double) xi2);
                        d = (line[xi2 % line.length] * (1.0d - xn)) + (line[(xi2 + 1) % line.length] * xn);
                    }
                    double sum = 0.0d + d;
                    minMax[0] = Math.min(minMax[0], sum);
                    minMax[1] = Math.max(minMax[1], sum);
                    fb.put(((y * step) / 4) + (x * channels) + z, (float) sum);
                }
            }
        }
        opencv_core.cvConvertScale(image, image, 1.0d / (minMax[1] - minMax[0]), (-minMax[0]) / (minMax[1] - minMax[0]));
    }

    public static void main(String[] args) {
        String version = JavaCV.class.getPackage().getImplementationVersion();
        if (version == null) {
            version = "unknown";
        }
        System.out.println("JavaCV version " + version + "\nCopyright (C) 2009-2018 Samuel Audet <samuel.audet@gmail.com>\nProject site: https://github.com/bytedeco/javacv");
        System.exit(0);
    }
}
