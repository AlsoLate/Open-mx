package org.bytedeco.javacv;

import java.util.Arrays;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveColorTransformer.class */
public class ProjectiveColorTransformer extends ProjectiveTransformer {
    protected static ThreadLocal<CvMat> X24x4;
    protected static ThreadLocal<CvMat> temp3x1;
    protected CvMat X;
    protected int numGains;
    protected int numBiases;
    protected CvMat[] X2;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ProjectiveColorTransformer.class.desiredAssertionStatus();
        X24x4 = CvMat.createThreadLocal(4, 4);
        temp3x1 = CvMat.createThreadLocal(3, 1);
    }

    public ProjectiveColorTransformer(CvMat K1, CvMat K2, CvMat R, CvMat t, CvMat n, double[] referencePoints1, double[] referencePoints2, CvMat X, int numGains, int numBiases) {
        super(K1, K2, R, t, n, referencePoints1, referencePoints2);
        this.X = null;
        this.numGains = 0;
        this.numBiases = 0;
        this.X2 = null;
        this.X = X == null ? null : X.clone();
        this.numGains = numGains;
        this.numBiases = numBiases;
    }

    public CvMat getX() {
        return this.X;
    }

    public int getNumGains() {
        return this.numGains;
    }

    public int getNumBiases() {
        return this.numBiases;
    }

    public void transformColor(IplImage srcImage, IplImage dstImage, CvRect roi, int pyramidLevel, ImageTransformer.Parameters parameters, boolean inverse) {
        Parameters p = (Parameters) parameters;
        if ((Arrays.equals(p.getColorParameters(), p.getIdentityColorParameters()) && (this.X == null || p.fakeIdentity)) || (this.X == null && this.numGains == 0 && this.numBiases == 0)) {
            if (srcImage != dstImage) {
                opencv_core.cvCopy(srcImage, dstImage);
                return;
            }
            return;
        }
        CvMat X2 = X24x4.get();
        prepareColorTransform(X2, pyramidLevel, p, inverse);
        X2.rows(3);
        if (roi == null) {
            opencv_core.cvResetImageROI(dstImage);
        } else {
            opencv_core.cvSetImageROI(dstImage, roi);
        }
        X2.put(0, 3, X2.get(0, 3) * dstImage.highValue());
        X2.put(1, 3, X2.get(1, 3) * dstImage.highValue());
        X2.put(2, 3, X2.get(2, 3) * dstImage.highValue());
        opencv_core.cvTransform(srcImage, dstImage, X2, (CvMat) null);
        X2.rows(4);
    }

    protected void prepareColorTransform(CvMat X2, int pyramidLevel, Parameters p, boolean inverse) {
        CvMat A = p.getA();
        CvMat b = p.getB();
        opencv_core.cvSetIdentity(X2);
        X2.rows(3);
        X2.cols(3);
        if (p.fakeIdentity && !inverse) {
            X2.put(A);
        } else if (A != null && this.X != null) {
            opencv_core.cvMatMul(this.X, A, X2);
        } else if (this.X == null) {
            X2.put(A);
        } else if (A == null) {
            X2.put(this.X);
        }
        X2.rows(4);
        X2.cols(4);
        if (b != null) {
            X2.put(0, 3, b.get(0));
            X2.put(1, 3, b.get(1));
            X2.put(2, 3, b.get(2));
        }
        if (inverse) {
            opencv_core.cvInvert(X2, X2, 1);
        }
    }

    @Override // org.bytedeco.javacv.ProjectiveTransformer, org.bytedeco.javacv.ImageTransformer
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
        if (this.X2 == null || this.X2.length < data.length) {
            this.X2 = new CvMat[data.length];
            for (int i2 = 0; i2 < this.X2.length; i2++) {
                this.X2[i2] = CvMat.create(4, 4);
            }
        }
        for (int i3 = 0; i3 < data.length; i3++) {
            this.kernelData.position(i3);
            this.kernelData.srcImg(data[i3].srcImg);
            this.kernelData.srcImg2((IplImage) null);
            this.kernelData.subImg(data[i3].subImg);
            this.kernelData.srcDotImg(data[i3].srcDotImg);
            this.kernelData.mask(data[i3].mask);
            this.kernelData.zeroThreshold(data[i3].zeroThreshold);
            this.kernelData.outlierThreshold(data[i3].outlierThreshold);
            boolean inverse = inverses == null ? false : inverses[i3];
            prepareHomography(this.H[i3], data[i3].pyramidLevel, (Parameters) parameters[i3], inverse);
            prepareColorTransform(this.X2[i3], data[i3].pyramidLevel, (Parameters) parameters[i3], inverse);
            this.kernelData.H1(this.H[i3]);
            this.kernelData.H2((CvMat) null);
            this.kernelData.X(this.X2[i3]);
            this.kernelData.transImg(data[i3].transImg);
            this.kernelData.dstImg(data[i3].dstImg);
            this.kernelData.dstDstDot(data[i3].dstDstDot);
        }
        long fullCapacity = this.kernelData.capacity();
        this.kernelData.capacity(data.length);
        cvkernels.multiWarpColorTransform(this.kernelData, roi, getFillColor());
        this.kernelData.capacity(fullCapacity);
        for (int i4 = 0; i4 < data.length; i4++) {
            this.kernelData.position(i4);
            data[i4].dstCount = this.kernelData.dstCount();
            data[i4].dstCountZero = this.kernelData.dstCountZero();
            data[i4].dstCountOutlier = this.kernelData.dstCountOutlier();
            data[i4].srcDstDot = this.kernelData.srcDstDot();
        }
    }

    @Override // org.bytedeco.javacv.ProjectiveTransformer, org.bytedeco.javacv.ImageTransformer
    public Parameters createParameters() {
        return new Parameters();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveColorTransformer$Parameters.class */
    public class Parameters extends ProjectiveTransformer.Parameters {
        protected double[] colorParameters;
        protected double[] identityColorParameters;
        private CvMat A;
        private CvMat b;
        static final /* synthetic */ boolean $assertionsDisabled;

        static {
            $assertionsDisabled = !ProjectiveColorTransformer.class.desiredAssertionStatus();
        }

        protected Parameters() {
            super();
            this.colorParameters = null;
            this.identityColorParameters = null;
            this.A = null;
            this.b = null;
            this.identityColorParameters = new double[ProjectiveColorTransformer.this.numGains + ProjectiveColorTransformer.this.numBiases];
            if (ProjectiveColorTransformer.this.numGains > 0) {
                this.A = CvMat.create(3, 3);
                opencv_core.cvSetIdentity(this.A);
            }
            if (ProjectiveColorTransformer.this.numBiases > 0) {
                this.b = CvMat.create(3, 1);
                opencv_core.cvSetZero(this.b);
            }
            switch (ProjectiveColorTransformer.this.numGains) {
                case 0:
                    if (!$assertionsDisabled && this.A != null) {
                        throw new AssertionError();
                    }
                    break;
                case 1:
                    this.identityColorParameters[0] = ((this.A.get(0) + this.A.get(4)) + this.A.get(8)) / 3.0d;
                    break;
                case 2:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    break;
                case 3:
                    this.identityColorParameters[0] = this.A.get(0);
                    this.identityColorParameters[1] = this.A.get(4);
                    this.identityColorParameters[2] = this.A.get(8);
                    break;
                case 9:
                    this.A.get(0, this.identityColorParameters, 0, 9);
                    break;
            }
            switch (ProjectiveColorTransformer.this.numBiases) {
                case 0:
                    if (!$assertionsDisabled && this.b != null) {
                        throw new AssertionError();
                    }
                    break;
                case 1:
                    this.identityColorParameters[ProjectiveColorTransformer.this.numGains] = ((this.b.get(0) + this.b.get(1)) + this.b.get(2)) / 3.0d;
                    break;
                case 2:
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    break;
                case 3:
                    this.b.get(0, this.identityColorParameters, ProjectiveColorTransformer.this.numGains, 3);
                    break;
            }
            reset(false);
        }

        public double[] getColorParameters() {
            return this.colorParameters;
        }

        public double[] getIdentityColorParameters() {
            return this.identityColorParameters;
        }

        @Override // org.bytedeco.javacv.ProjectiveTransformer.Parameters, org.bytedeco.javacv.ImageTransformer.Parameters
        public int size() {
            return super.size() + ProjectiveColorTransformer.this.numGains + ProjectiveColorTransformer.this.numBiases;
        }

        @Override // org.bytedeco.javacv.ProjectiveTransformer.Parameters, org.bytedeco.javacv.ImageTransformer.Parameters
        public double get(int i) {
            int s = super.size();
            if (i < s) {
                return super.get(i);
            }
            return this.colorParameters[i - s];
        }

        @Override // org.bytedeco.javacv.ProjectiveTransformer.Parameters, org.bytedeco.javacv.ImageTransformer.Parameters
        public void set(int i, double p) {
            int s = super.size();
            if (i < s) {
                super.set(i, p);
            } else if (this.colorParameters[i - s] != p) {
                this.colorParameters[i - s] = p;
                setUpdateNeeded(true);
            }
        }

        @Override // org.bytedeco.javacv.ProjectiveTransformer.Parameters, org.bytedeco.javacv.ImageTransformer.Parameters
        public void reset(boolean asIdentity) {
            super.reset(asIdentity);
            resetColor(asIdentity);
        }

        public void resetColor(boolean asIdentity) {
            if (this.identityColorParameters != null) {
                if (!Arrays.equals(this.colorParameters, this.identityColorParameters) || this.fakeIdentity != asIdentity) {
                    this.fakeIdentity = asIdentity;
                    this.colorParameters = (double[]) this.identityColorParameters.clone();
                    setUpdateNeeded(true);
                }
            }
        }

        @Override // org.bytedeco.javacv.ProjectiveTransformer.Parameters, org.bytedeco.javacv.ImageTransformer.Parameters
        public void compose(ImageTransformer.Parameters p1, boolean inverse1, ImageTransformer.Parameters p2, boolean inverse2) {
            super.compose(p1, inverse1, p2, inverse2);
            composeColor(p1, inverse1, p2, inverse2);
        }

        public void composeColor(ImageTransformer.Parameters p1, boolean inverse1, ImageTransformer.Parameters p2, boolean inverse2) {
            if (!$assertionsDisabled && (inverse1 || inverse2)) {
                throw new AssertionError();
            }
            Parameters pp1 = (Parameters) p1;
            Parameters pp2 = (Parameters) p2;
            CvMat A1 = pp1.getA();
            CvArr b = pp1.getB();
            CvMat A2 = pp2.getA();
            CvMat b2 = pp2.getB();
            if (this.b != null) {
                if (pp1.fakeIdentity && ProjectiveColorTransformer.this.X != null) {
                    CvArr cvArr = (CvMat) ProjectiveColorTransformer.temp3x1.get();
                    opencv_core.cvMatMul(ProjectiveColorTransformer.this.X, b, cvArr);
                    b = cvArr;
                }
                if (A2 == null && b2 == null) {
                    opencv_core.cvCopy(b, this.b);
                } else if (b == null) {
                    opencv_core.cvCopy(b2, this.b);
                } else if (b2 == null) {
                    opencv_core.cvMatMul(A2, b, this.b);
                } else {
                    opencv_core.cvGEMM(A2, b, 1.0d, b2, 1.0d, this.b, 0);
                }
            }
            if (this.A != null) {
                if (A1 == null) {
                    opencv_core.cvCopy(A2, this.A);
                } else if (A2 == null) {
                    opencv_core.cvCopy(A1, this.A);
                } else {
                    opencv_core.cvMatMul(A2, A1, this.A);
                }
            }
            switch (ProjectiveColorTransformer.this.numGains) {
                case 0:
                    if (!$assertionsDisabled && this.A != null) {
                        throw new AssertionError();
                    }
                    break;
                case 1:
                    this.colorParameters[0] = ((this.A.get(0) + this.A.get(4)) + this.A.get(8)) / 3.0d;
                    break;
                case 2:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    break;
                case 3:
                    this.colorParameters[0] = this.A.get(0);
                    this.colorParameters[1] = this.A.get(4);
                    this.colorParameters[2] = this.A.get(8);
                    break;
                case 9:
                    this.A.get(0, this.colorParameters, 0, 9);
                    break;
            }
            switch (ProjectiveColorTransformer.this.numBiases) {
                case 0:
                    if (!$assertionsDisabled && this.b != null) {
                        throw new AssertionError();
                    }
                    return;
                case 1:
                    this.colorParameters[ProjectiveColorTransformer.this.numGains] = ((this.b.get(0) + this.b.get(1)) + this.b.get(2)) / 3.0d;
                    return;
                case 2:
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    return;
                case 3:
                    this.b.get(0, this.colorParameters, ProjectiveColorTransformer.this.numGains, 3);
                    return;
            }
        }

        public CvMat getA() {
            update();
            return this.A;
        }

        public CvMat getB() {
            update();
            return this.b;
        }

        @Override // org.bytedeco.javacv.ProjectiveTransformer.Parameters
        protected void update() {
            if (!isUpdateNeeded()) {
                return;
            }
            switch (ProjectiveColorTransformer.this.numGains) {
                case 0:
                    if (!$assertionsDisabled && this.A != null) {
                        throw new AssertionError();
                    }
                    break;
                case 1:
                    this.A.put(0, this.colorParameters[0]);
                    this.A.put(4, this.colorParameters[0]);
                    this.A.put(8, this.colorParameters[0]);
                    break;
                case 2:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    break;
                case 3:
                    this.A.put(0, this.colorParameters[0]);
                    this.A.put(4, this.colorParameters[1]);
                    this.A.put(8, this.colorParameters[2]);
                    break;
                case 9:
                    this.A.put(0, this.colorParameters, 0, 9);
                    break;
            }
            switch (ProjectiveColorTransformer.this.numBiases) {
                case 0:
                    if (!$assertionsDisabled && this.b != null) {
                        throw new AssertionError();
                    }
                    break;
                case 1:
                    this.b.put(0, this.colorParameters[ProjectiveColorTransformer.this.numGains]);
                    this.b.put(1, this.colorParameters[ProjectiveColorTransformer.this.numGains]);
                    this.b.put(2, this.colorParameters[ProjectiveColorTransformer.this.numGains]);
                    break;
                case 2:
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    break;
                case 3:
                    this.b.put(0, this.colorParameters, ProjectiveColorTransformer.this.numGains, 3);
                    break;
            }
            super.update();
            setUpdateNeeded(false);
        }

        @Override // org.bytedeco.javacv.ProjectiveTransformer.Parameters
        /* JADX INFO: renamed from: clone */
        public Parameters mo1549clone() {
            Parameters p = ProjectiveColorTransformer.this.new Parameters();
            p.set(this);
            return p;
        }
    }
}
