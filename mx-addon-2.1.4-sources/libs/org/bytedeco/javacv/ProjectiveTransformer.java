package org.bytedeco.javacv;

import org.bytedeco.opencv.global.opencv_calib3d;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_core.Mat;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveTransformer.class */
public class ProjectiveTransformer implements ImageTransformer {
    protected static ThreadLocal<CvMat> H3x3;
    protected static ThreadLocal<CvMat> pts4x1;
    protected CvMat K1;
    protected CvMat K2;
    protected CvMat invK1;
    protected CvMat invK2;
    protected CvMat R;
    protected CvMat t;
    protected CvMat n;
    protected double[] referencePoints1;
    protected double[] referencePoints2;
    protected CvScalar fillColor;
    protected org.bytedeco.opencv.cvkernels.KernelData kernelData;
    protected CvMat[] H;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ProjectiveTransformer.class.desiredAssertionStatus();
        H3x3 = CvMat.createThreadLocal(3, 3);
        pts4x1 = CvMat.createThreadLocal(4, 1, 6, 2);
    }

    public ProjectiveTransformer() {
        this(null, null, null, null, null, new double[0], null);
    }

    public ProjectiveTransformer(double[] referencePoints) {
        this(null, null, null, null, null, referencePoints, null);
    }

    public ProjectiveTransformer(ProjectiveDevice d1, ProjectiveDevice d2, CvMat n, double[] referencePoints1, double[] referencePoints2) {
        this(d1.cameraMatrix, d2.cameraMatrix, d2.R, d2.T, n, referencePoints1, referencePoints2);
    }

    public ProjectiveTransformer(CvMat K1, CvMat K2, CvMat R, CvMat t, CvMat n, double[] referencePoints1, double[] referencePoints2) {
        this.K1 = null;
        this.K2 = null;
        this.invK1 = null;
        this.invK2 = null;
        this.R = null;
        this.t = null;
        this.n = null;
        this.referencePoints1 = null;
        this.referencePoints2 = null;
        this.fillColor = opencv_core.cvScalar(0.0d, 0.0d, 0.0d, 1.0d);
        this.kernelData = null;
        this.H = null;
        this.K1 = K1 == null ? null : K1.clone();
        this.K2 = K2 == null ? null : K2.clone();
        this.invK1 = K1 == null ? null : K1.clone();
        this.invK2 = K2 == null ? null : K2.clone();
        if (K1 != null) {
            opencv_core.cvInvert(K1, this.invK1);
        }
        if (K2 != null) {
            opencv_core.cvInvert(K2, this.invK2);
        }
        this.R = R == null ? null : R.clone();
        this.t = t == null ? null : t.clone();
        this.n = n == null ? null : n.clone();
        this.referencePoints1 = referencePoints1 == null ? null : (double[]) referencePoints1.clone();
        this.referencePoints2 = referencePoints2 == null ? null : (double[]) referencePoints2.clone();
    }

    public CvScalar getFillColor() {
        return this.fillColor;
    }

    public void setFillColor(CvScalar fillColor) {
        this.fillColor = fillColor;
    }

    public double[] getReferencePoints1() {
        return this.referencePoints1;
    }

    public double[] getReferencePoints2() {
        return this.referencePoints2;
    }

    public CvMat getK1() {
        return this.K1;
    }

    public CvMat getK2() {
        return this.K2;
    }

    public CvMat getInvK1() {
        return this.invK1;
    }

    public CvMat getInvK2() {
        return this.invK2;
    }

    public CvMat getR() {
        return this.R;
    }

    public CvMat getT() {
        return this.t;
    }

    public CvMat getN() {
        return this.n;
    }

    protected void prepareHomography(CvMat H, int pyramidLevel, Parameters p, boolean inverse) {
        if (this.K2 != null && this.invK1 != null && this.R != null && this.t != null && p.fakeIdentity) {
            opencv_core.cvSetIdentity(H);
            return;
        }
        if (inverse) {
            H.put(p.getH());
        } else {
            opencv_core.cvInvert(p.getH(), H);
        }
        if (pyramidLevel > 0) {
            int scale = 1 << pyramidLevel;
            H.put(2, H.get(2) / ((double) scale));
            H.put(5, H.get(5) / ((double) scale));
            H.put(6, H.get(6) * ((double) scale));
            H.put(7, H.get(7) * ((double) scale));
        }
    }

    public void transform(IplImage srcImage, IplImage dstImage, CvRect roi, int pyramidLevel, ImageTransformer.Parameters parameters, boolean inverse) {
        Parameters p = (Parameters) parameters;
        if (this.K2 != null && this.invK1 != null && this.R != null && this.t != null && p.fakeIdentity) {
            if (srcImage != dstImage) {
                opencv_core.cvCopy(srcImage, dstImage);
                return;
            }
            return;
        }
        CvMat H = H3x3.get();
        prepareHomography(H, pyramidLevel, p, true);
        if (roi != null && (roi.x() != 0 || roi.y() != 0)) {
            int x = roi.x();
            int y = roi.y();
            if (inverse) {
                H.put(2, (H.get(0) * ((double) x)) + (H.get(1) * ((double) y)) + H.get(2));
                H.put(5, (H.get(3) * ((double) x)) + (H.get(4) * ((double) y)) + H.get(5));
                H.put(8, (H.get(6) * ((double) x)) + (H.get(7) * ((double) y)) + H.get(8));
            } else {
                H.put(0, H.get(0) - (((double) x) * H.get(6)));
                H.put(1, H.get(1) - (((double) x) * H.get(7)));
                H.put(2, H.get(2) - (((double) x) * H.get(8)));
                H.put(3, H.get(3) - (((double) y) * H.get(6)));
                H.put(4, H.get(4) - (((double) y) * H.get(7)));
                H.put(5, H.get(5) - (((double) y) * H.get(8)));
            }
        }
        dstImage.origin(srcImage.origin());
        if (roi == null) {
            opencv_core.cvResetImageROI(dstImage);
        } else {
            opencv_core.cvSetImageROI(dstImage, roi);
        }
        opencv_imgproc.cvWarpPerspective(srcImage, dstImage, H, 9 | (inverse ? 16 : 0), getFillColor());
    }

    @Override // org.bytedeco.javacv.ImageTransformer
    public void transform(CvMat srcPts, CvMat dstPts, ImageTransformer.Parameters parameters, boolean inverse) {
        CvArr h;
        Parameters p = (Parameters) parameters;
        if (inverse) {
            h = (CvMat) H3x3.get();
            opencv_core.cvInvert(p.getH(), h);
        } else {
            h = p.getH();
        }
        opencv_core.cvPerspectiveTransform(srcPts, dstPts, h);
    }

    @Override // org.bytedeco.javacv.ImageTransformer
    public void transform(ImageTransformer.Data[] data, CvRect roi, ImageTransformer.Parameters[] parameters, boolean[] inverses) {
        if (!$assertionsDisabled && data.length != parameters.length) {
            throw new AssertionError();
        }
        if (this.kernelData == null || this.kernelData.capacity() < data.length) {
            this.kernelData = new org.bytedeco.opencv.cvkernels.KernelData(data.length);
        }
        if (this.H == null || this.H.length < data.length) {
            this.H = new CvMat[data.length];
            for (int i = 0; i < this.H.length; i++) {
                this.H[i] = CvMat.create(3, 3);
            }
        }
        for (int i2 = 0; i2 < data.length; i2++) {
            this.kernelData.position(i2);
            this.kernelData.srcImg(data[i2].srcImg);
            this.kernelData.srcImg2((IplImage) null);
            this.kernelData.subImg(data[i2].subImg);
            this.kernelData.srcDotImg(data[i2].srcDotImg);
            this.kernelData.mask(data[i2].mask);
            this.kernelData.zeroThreshold(data[i2].zeroThreshold);
            this.kernelData.outlierThreshold(data[i2].outlierThreshold);
            prepareHomography(this.H[i2], data[i2].pyramidLevel, (Parameters) parameters[i2], inverses == null ? false : inverses[i2]);
            this.kernelData.H1(this.H[i2]);
            this.kernelData.H2((CvMat) null);
            this.kernelData.X((CvMat) null);
            this.kernelData.transImg(data[i2].transImg);
            this.kernelData.dstImg(data[i2].dstImg);
            this.kernelData.dstDstDot(data[i2].dstDstDot);
        }
        long fullCapacity = this.kernelData.capacity();
        this.kernelData.capacity(data.length);
        cvkernels.multiWarpColorTransform(this.kernelData, roi, getFillColor());
        this.kernelData.capacity(fullCapacity);
        for (int i3 = 0; i3 < data.length; i3++) {
            this.kernelData.position(i3);
            data[i3].dstCount = this.kernelData.dstCount();
            data[i3].dstCountZero = this.kernelData.dstCountZero();
            data[i3].dstCountOutlier = this.kernelData.dstCountOutlier();
            data[i3].srcDstDot = this.kernelData.srcDstDot();
        }
    }

    @Override // org.bytedeco.javacv.ImageTransformer
    public Parameters createParameters() {
        return new Parameters();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveTransformer$Parameters.class */
    public class Parameters implements ImageTransformer.Parameters {
        protected double[] projectiveParameters = null;
        private CvMat H = CvMat.create(3, 3);
        private CvMat n2 = null;
        private CvMat R2 = null;
        private CvMat t2 = null;
        private double constraintError = 0.0d;
        private boolean updateNeeded = true;
        protected boolean fakeIdentity = false;

        protected Parameters() {
            reset(false);
        }

        public boolean isUpdateNeeded() {
            return this.updateNeeded;
        }

        public void setUpdateNeeded(boolean updateNeeded) {
            this.updateNeeded = updateNeeded;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public int size() {
            return this.projectiveParameters.length;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public double[] get() {
            double[] p = new double[size()];
            for (int i = 0; i < p.length; i++) {
                p[i] = get(i);
            }
            return p;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public double get(int i) {
            return this.projectiveParameters[i];
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void set(double... p) {
            for (int i = 0; i < p.length; i++) {
                set(i, p[i]);
            }
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void set(int i, double p) {
            if (this.projectiveParameters[i] != p) {
                this.projectiveParameters[i] = p;
                setUpdateNeeded(true);
            }
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void set(ImageTransformer.Parameters p) {
            set(p.get());
            this.fakeIdentity = ((Parameters) p).fakeIdentity;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void reset(boolean asIdentity) {
            setUpdateNeeded(true);
            if (ProjectiveTransformer.this.referencePoints1 != null && (ProjectiveTransformer.this.referencePoints1.length == 0 || ProjectiveTransformer.this.referencePoints1.length == 8)) {
                if (ProjectiveTransformer.this.referencePoints1.length == 0) {
                    this.projectiveParameters = new double[]{1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 0.0d};
                    return;
                } else {
                    this.projectiveParameters = (double[]) ProjectiveTransformer.this.referencePoints1.clone();
                    return;
                }
            }
            if (ProjectiveTransformer.this.K2 != null && ProjectiveTransformer.this.invK1 != null) {
                if (ProjectiveTransformer.this.R != null && ProjectiveTransformer.this.t != null) {
                    this.projectiveParameters = new double[]{ProjectiveTransformer.this.referencePoints1[0], ProjectiveTransformer.this.referencePoints1[2], ProjectiveTransformer.this.referencePoints1[4]};
                } else if (ProjectiveTransformer.this.n != null) {
                    this.projectiveParameters = new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
                } else {
                    this.projectiveParameters = new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
                }
            }
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public double getConstraintError() {
            update();
            return this.constraintError;
        }

        public void set(CvMat setH, boolean inverse) {
            if (this.projectiveParameters.length == 8 && ProjectiveTransformer.this.referencePoints1 != null) {
                if (inverse) {
                    opencv_core.cvInvert(setH, this.H);
                } else if (setH != this.H) {
                    opencv_core.cvCopy(setH, this.H);
                }
                if (ProjectiveTransformer.this.referencePoints1.length == 0) {
                    for (int i = 0; i < 8; i++) {
                        this.projectiveParameters[i] = this.H.get(i) / this.H.get(8);
                    }
                } else {
                    CvMat pts = ProjectiveTransformer.pts4x1.get().put(ProjectiveTransformer.this.referencePoints1);
                    opencv_core.cvPerspectiveTransform(pts, pts, this.H);
                    pts.get(this.projectiveParameters);
                }
                setUpdateNeeded(true);
                return;
            }
            throw new UnsupportedOperationException("Set homography operation not supported.");
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void compose(ImageTransformer.Parameters p1, boolean inverse1, ImageTransformer.Parameters p2, boolean inverse2) {
            Parameters pp1 = (Parameters) p1;
            Parameters pp2 = (Parameters) p2;
            if (ProjectiveTransformer.this.K2 != null && ProjectiveTransformer.this.invK1 != null && ProjectiveTransformer.this.R != null && ProjectiveTransformer.this.t != null && pp1.fakeIdentity) {
                return;
            }
            compose(pp1.getH(), inverse1, pp2.getH(), inverse2);
        }

        public void compose(CvMat H1, boolean inverse1, CvMat H2, boolean inverse2) {
            if (inverse1 && inverse2) {
                opencv_core.cvMatMul(H2, H1, this.H);
                opencv_core.cvInvert(this.H, this.H);
            } else if (inverse1) {
                opencv_core.cvInvert(H1, this.H);
                opencv_core.cvMatMul(this.H, H2, this.H);
            } else if (inverse2) {
                opencv_core.cvInvert(H2, this.H);
                opencv_core.cvMatMul(H1, this.H, this.H);
            } else {
                opencv_core.cvMatMul(H1, H2, this.H);
            }
            set(this.H, false);
        }

        public CvMat getH() {
            update();
            return this.H;
        }

        public CvMat getN() {
            update();
            return this.n2;
        }

        public CvMat getR() {
            update();
            return this.R2;
        }

        public CvMat getT() {
            update();
            return this.t2;
        }

        protected void update() {
            if (!isUpdateNeeded()) {
                return;
            }
            if (ProjectiveTransformer.this.referencePoints1 != null && (ProjectiveTransformer.this.referencePoints1.length == 0 || ProjectiveTransformer.this.referencePoints1.length == 8)) {
                if (ProjectiveTransformer.this.referencePoints1.length == 0) {
                    this.H.put(0, this.projectiveParameters, 0, 8);
                    this.H.put(8, 1.0d);
                } else {
                    JavaCV.getPerspectiveTransform(ProjectiveTransformer.this.referencePoints1, this.projectiveParameters, this.H);
                }
            } else if (ProjectiveTransformer.this.K2 != null && ProjectiveTransformer.this.invK1 != null) {
                if (ProjectiveTransformer.this.R != null && ProjectiveTransformer.this.t != null) {
                    double[] src = ProjectiveTransformer.this.referencePoints2;
                    double[] dst = {this.projectiveParameters[0], ProjectiveTransformer.this.referencePoints1[1], this.projectiveParameters[1], ProjectiveTransformer.this.referencePoints1[3], this.projectiveParameters[2], ProjectiveTransformer.this.referencePoints1[5]};
                    if (this.R2 == null) {
                        this.R2 = CvMat.create(3, 3);
                    }
                    if (this.t2 == null) {
                        this.t2 = CvMat.create(3, 1);
                    }
                    opencv_core.cvTranspose(ProjectiveTransformer.this.R, this.R2);
                    opencv_core.cvGEMM(this.R2, ProjectiveTransformer.this.t, -1.0d, (CvArr) null, 0.0d, this.t2, 0);
                    JavaCV.getPerspectiveTransform(src, dst, ProjectiveTransformer.this.invK2, ProjectiveTransformer.this.K1, this.R2, this.t2, this.H);
                } else {
                    if (ProjectiveTransformer.this.n != null) {
                        this.n2 = ProjectiveTransformer.this.n;
                    } else {
                        if (this.n2 == null) {
                            this.n2 = CvMat.create(3, 1);
                        }
                        this.n2.put(0, this.projectiveParameters, 8, 3);
                    }
                    if (this.R2 == null) {
                        this.R2 = CvMat.create(3, 3);
                    }
                    if (this.t2 == null) {
                        this.t2 = CvMat.create(3, 1);
                    }
                    this.t2.put(0, this.projectiveParameters, 0, 3);
                    opencv_calib3d.Rodrigues(opencv_core.cvarrToMat(this.t2), opencv_core.cvarrToMat(this.R2), (Mat) null);
                    this.t2.put(0, this.projectiveParameters, 3, 3);
                    opencv_core.cvGEMM(this.t2, this.n2, -1.0d, this.R2, 1.0d, this.H, 2);
                }
            }
            setUpdateNeeded(false);
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public boolean preoptimize() {
            return false;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public double[] getSubspace() {
            return null;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void setSubspace(double... p) {
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Parameters mo1549clone() {
            Parameters p = ProjectiveTransformer.this.new Parameters();
            p.set(this);
            return p;
        }

        public String toString() {
            String s = "[";
            double[] p = get();
            for (int i = 0; i < p.length; i++) {
                s = s + ((float) p[i]);
                if (i < p.length - 1) {
                    s = s + ", ";
                }
            }
            return s + "]";
        }
    }
}
