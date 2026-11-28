package org.bytedeco.javacv;

import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageAligner.class */
public interface ImageAligner {
    Settings getSettings();

    void setSettings(Settings settings);

    IplImage getTemplateImage();

    void setTemplateImage(IplImage iplImage, double[] dArr);

    IplImage getTargetImage();

    void setTargetImage(IplImage iplImage);

    int getPyramidLevel();

    void setPyramidLevel(int i);

    ImageTransformer.Parameters getParameters();

    void setParameters(ImageTransformer.Parameters parameters);

    double[] getTransformedRoiPts();

    IplImage getTransformedImage();

    IplImage getResidualImage();

    IplImage getMaskImage();

    double getRMSE();

    CvRect getRoi();

    IplImage[] getImages();

    boolean iterate(double[] dArr);

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageAligner$Settings.class */
    public static class Settings extends BaseChildSettings implements Cloneable {
        int pyramidLevelMin;
        int pyramidLevelMax;
        double[] thresholdsZero;
        double[] thresholdsOutlier;
        boolean thresholdsMulRMSE;

        public Settings() {
            this.pyramidLevelMin = 0;
            this.pyramidLevelMax = 4;
            this.thresholdsZero = new double[]{0.04d, 0.03d, 0.02d, 0.01d, 0.0d};
            this.thresholdsOutlier = new double[]{0.2d};
            this.thresholdsMulRMSE = false;
        }

        public Settings(Settings s) {
            this.pyramidLevelMin = 0;
            this.pyramidLevelMax = 4;
            this.thresholdsZero = new double[]{0.04d, 0.03d, 0.02d, 0.01d, 0.0d};
            this.thresholdsOutlier = new double[]{0.2d};
            this.thresholdsMulRMSE = false;
            this.pyramidLevelMin = s.pyramidLevelMin;
            this.pyramidLevelMax = s.pyramidLevelMax;
            this.thresholdsZero = s.thresholdsZero;
            this.thresholdsOutlier = s.thresholdsOutlier;
            this.thresholdsMulRMSE = s.thresholdsMulRMSE;
        }

        public int getPyramidLevelMin() {
            return this.pyramidLevelMin;
        }

        public void setPyramidLevelMin(int pyramidLevelMin) {
            this.pyramidLevelMin = pyramidLevelMin;
        }

        public int getPyramidLevelMax() {
            return this.pyramidLevelMax;
        }

        public void setPyramidLevelMax(int pyramidLevelMax) {
            this.pyramidLevelMax = pyramidLevelMax;
        }

        public double[] getThresholdsZero() {
            return this.thresholdsZero;
        }

        public void setThresholdsZero(double[] thresholdsZero) {
            this.thresholdsZero = thresholdsZero;
        }

        public double[] getThresholdsOutlier() {
            return this.thresholdsOutlier;
        }

        public void setThresholdsOutlier(double[] thresholdsOutlier) {
            this.thresholdsOutlier = thresholdsOutlier;
        }

        public boolean isThresholdsMulRMSE() {
            return this.thresholdsMulRMSE;
        }

        public void setThresholdsMulRMSE(boolean thresholdsMulRMSE) {
            this.thresholdsMulRMSE = thresholdsMulRMSE;
        }

        @Override // 
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Settings mo1518clone() {
            return new Settings(this);
        }
    }
}
