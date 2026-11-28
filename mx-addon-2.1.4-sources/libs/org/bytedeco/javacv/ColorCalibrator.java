package org.bytedeco.javacv;

import java.awt.Color;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvScalar;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ColorCalibrator.class */
public class ColorCalibrator {
    private ProjectiveDevice device;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ColorCalibrator.class.desiredAssertionStatus();
    }

    public ColorCalibrator(ProjectiveDevice device) {
        this.device = device;
    }

    public double calibrate(Color[] referenceColors, Color[] deviceColors) {
        if (!$assertionsDisabled && referenceColors.length != deviceColors.length) {
            throw new AssertionError();
        }
        int[] order = this.device.getRGBColorOrder();
        CvMat A = CvMat.create(referenceColors.length * 3, 12);
        CvMat b = CvMat.create(referenceColors.length * 3, 1);
        CvMat x = CvMat.create(12, 1);
        double gamma = this.device.getSettings().getResponseGamma();
        for (int i = 0; i < referenceColors.length; i++) {
            float[] dc = deviceColors[i].getRGBColorComponents((float[]) null);
            float[] rc = referenceColors[i].getRGBColorComponents((float[]) null);
            double dc1 = Math.pow(dc[order[0]], gamma);
            double dc2 = Math.pow(dc[order[1]], gamma);
            double dc3 = Math.pow(dc[order[2]], gamma);
            for (int j = 0; j < 3; j++) {
                int k = (i * 36) + (j * 16);
                A.put(k, dc1);
                A.put(k + 1, dc2);
                A.put(k + 2, dc3);
                A.put(k + 3, 1.0d);
                if (j < 2) {
                    for (int m = 0; m < 12; m++) {
                        A.put(k + 4 + m, 0.0d);
                    }
                }
            }
            b.put(i * 3, rc[order[0]]);
            b.put((i * 3) + 1, rc[order[1]]);
            b.put((i * 3) + 2, rc[order[2]]);
        }
        if (opencv_core.cvSolve(A, b, x, 1) != 1.0d) {
            System.out.println("Error solving.");
        }
        CvMat b2 = CvMat.create(b.rows(), 1);
        opencv_core.cvMatMul(A, x, b2);
        double MSE = (opencv_core.cvNorm(b, b2) * opencv_core.cvNorm(b, b2)) / ((double) b.rows());
        double RMSE = Math.sqrt(MSE);
        CvScalar mean = new CvScalar();
        CvScalar stddev = new CvScalar();
        opencv_core.cvAvgSdv(b, mean, stddev, (CvArr) null);
        double R2 = 1.0d - (MSE / (stddev.val(0) * stddev.val(0)));
        this.device.colorMixingMatrix = CvMat.create(3, 3);
        this.device.additiveLight = CvMat.create(3, 1);
        for (int i2 = 0; i2 < 3; i2++) {
            double x0 = x.get(i2 * 4);
            double x1 = x.get((i2 * 4) + 1);
            double x2 = x.get((i2 * 4) + 2);
            double x3 = x.get((i2 * 4) + 3);
            this.device.colorMixingMatrix.put(i2 * 3, x0);
            this.device.colorMixingMatrix.put((i2 * 3) + 1, x1);
            this.device.colorMixingMatrix.put((i2 * 3) + 2, x2);
            this.device.additiveLight.put(i2, x3);
        }
        this.device.colorR2 = R2;
        this.device.avgColorErr = RMSE;
        return RMSE;
    }
}
