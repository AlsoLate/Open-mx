package org.bytedeco.javacv;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/cvkernels.class */
public class cvkernels extends org.bytedeco.opencv.cvkernels {
    private static ThreadLocal<ParallelData[]> parallelData = new ThreadLocal<ParallelData[]>() { // from class: org.bytedeco.javacv.cvkernels.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public ParallelData[] initialValue() {
            ParallelData[] pd = new ParallelData[Parallel.getNumThreads()];
            for (int i = 0; i < pd.length; i++) {
                pd[i] = new ParallelData();
            }
            return pd;
        }
    };

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/cvkernels$ParallelData.class */
    private static class ParallelData {
        org.bytedeco.opencv.cvkernels.KernelData data;
        CvRect roi;

        private ParallelData() {
            this.data = null;
            this.roi = new CvRect();
        }
    }

    public static void multiWarpColorTransform(org.bytedeco.opencv.cvkernels.KernelData data, CvRect roi, final CvScalar fillColor) {
        int x;
        int y;
        int w;
        int h;
        final int size = (int) data.capacity();
        final ParallelData[] pd = parallelData.get();
        for (int i = 0; i < pd.length; i++) {
            if (pd[i].data == null || pd[i].data.capacity() < size) {
                pd[i].data = new org.bytedeco.opencv.cvkernels.KernelData(size);
                for (int j = 0; j < size; j++) {
                    org.bytedeco.opencv.cvkernels.KernelData d = pd[i].data.position(j);
                    data.position(j);
                    if (data.dstDstDot() != null) {
                        d.dstDstDot(ByteBuffer.allocateDirect(data.dstDstDot().capacity() * 8).order(ByteOrder.nativeOrder()).asDoubleBuffer());
                    }
                }
            }
            for (int j2 = 0; j2 < size; j2++) {
                org.bytedeco.opencv.cvkernels.KernelData d2 = pd[i].data.position(j2);
                d2.put(data.position(j2));
                d2.dstDstDot(d2.dstDstDot());
            }
        }
        IplImage img = data.position(0L).srcImg();
        final int depth = img.depth();
        if (roi != null) {
            x = roi.x();
            y = roi.y();
            w = roi.width();
            h = roi.height();
        } else {
            x = 0;
            y = 0;
            w = img.width();
            h = img.height();
        }
        final int i2 = x;
        final int i3 = w;
        Parallel.loop(y, y + h, pd.length, new Parallel.Looper() { // from class: org.bytedeco.javacv.cvkernels.2
            static final /* synthetic */ boolean $assertionsDisabled;

            static {
                $assertionsDisabled = !cvkernels.class.desiredAssertionStatus();
            }

            @Override // org.bytedeco.javacv.Parallel.Looper
            public void loop(int from, int to, int looperID) {
                CvRect r = pd[looperID].roi.x(i2).y(from).width(i3).height(to - from);
                if (depth == 32) {
                    org.bytedeco.opencv.cvkernels.multiWarpColorTransform32F(pd[looperID].data.position(0L), size, r, fillColor);
                } else if (depth == 8) {
                    org.bytedeco.opencv.cvkernels.multiWarpColorTransform8U(pd[looperID].data.position(0L), size, r, fillColor);
                } else if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
            }
        });
        for (int i4 = 0; i4 < size; i4++) {
            int dstCount = 0;
            int dstCountZero = 0;
            int dstCountOutlier = 0;
            double srcDstDot = 0.0d;
            double[] dstDstDot = null;
            if (data.dstDstDot() != null) {
                dstDstDot = new double[data.dstDstDot().capacity()];
            }
            for (ParallelData parallelData2 : pd) {
                org.bytedeco.opencv.cvkernels.KernelData d3 = parallelData2.data.position(i4);
                dstCount += d3.dstCount();
                dstCountZero += d3.dstCountZero();
                dstCountOutlier += d3.dstCountOutlier();
                srcDstDot += d3.srcDstDot();
                if (dstDstDot != null && d3.dstDstDot() != null) {
                    for (int k = 0; k < dstDstDot.length; k++) {
                        double[] dArr = dstDstDot;
                        int i5 = k;
                        dArr[i5] = dArr[i5] + d3.dstDstDot().get(k);
                    }
                }
            }
            data.position(i4);
            data.dstCount(dstCount);
            data.dstCountZero(dstCountZero);
            data.dstCountOutlier(dstCountOutlier);
            data.srcDstDot(srcDstDot);
            if (dstDstDot != null && data.dstDstDot() != null) {
                data.dstDstDot().position(0);
                data.dstDstDot().put(dstDstDot);
            }
        }
    }
}
