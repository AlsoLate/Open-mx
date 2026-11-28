package org.bytedeco.javacv;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageTransformer.class */
public interface ImageTransformer {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageTransformer$Parameters.class */
    public interface Parameters extends Cloneable {
        int size();

        double[] get();

        double get(int i);

        void set(double... dArr);

        void set(int i, double d);

        void set(Parameters parameters);

        void reset(boolean z);

        double getConstraintError();

        void compose(Parameters parameters, boolean z, Parameters parameters2, boolean z2);

        boolean preoptimize();

        double[] getSubspace();

        void setSubspace(double... dArr);

        Parameters clone();
    }

    Parameters createParameters();

    void transform(Data[] dataArr, CvRect cvRect, Parameters[] parametersArr, boolean[] zArr);

    void transform(CvMat cvMat, CvMat cvMat2, Parameters parameters, boolean z);

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageTransformer$Data.class */
    public static class Data {
        public IplImage srcImg;
        public IplImage subImg;
        public IplImage srcDotImg;
        public IplImage mask;
        public double zeroThreshold;
        public double outlierThreshold;
        public int pyramidLevel;
        public IplImage transImg;
        public IplImage dstImg;
        public int dstCount;
        public int dstCountZero;
        public int dstCountOutlier;
        public double srcDstDot;
        public DoubleBuffer dstDstDot;

        public Data() {
            this(null, null, null, null, 0.0d, 0.0d, 0, null, null, 0);
        }

        public Data(IplImage srcImg, IplImage subImg, IplImage srcDotImg, IplImage mask, double zeroThreshold, double outlierThreshold, int pyramidLevel, IplImage transImg, IplImage dstImg, int dstDstDotLength) {
            this.srcImg = srcImg;
            this.subImg = subImg;
            this.srcDotImg = srcDotImg;
            this.mask = mask;
            this.zeroThreshold = zeroThreshold;
            this.outlierThreshold = outlierThreshold;
            this.pyramidLevel = pyramidLevel;
            this.transImg = transImg;
            this.dstImg = dstImg;
            this.dstDstDot = dstDstDotLength == 0 ? null : ByteBuffer.allocateDirect(dstDstDotLength * 8).order(ByteOrder.nativeOrder()).asDoubleBuffer();
        }
    }
}
