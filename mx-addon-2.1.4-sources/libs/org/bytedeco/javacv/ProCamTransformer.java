package org.bytedeco.javacv;

import org.bytedeco.opencv.global.opencv_calib3d;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_core.IplROI;
import org.bytedeco.opencv.opencv_core.Mat;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProCamTransformer.class */
public class ProCamTransformer implements ImageTransformer {
    protected CameraDevice camera;
    protected ProjectorDevice projector;
    protected ProjectiveColorTransformer surfaceTransformer;
    protected ProjectiveColorTransformer projectorTransformer;
    protected IplImage[] projectorImage;
    protected IplImage[] surfaceImage;
    protected CvScalar fillColor;
    protected CvRect roi;
    protected CvMat frontoParallelH;
    protected CvMat invFrontoParallelH;
    protected CvMat invCameraMatrix;
    protected org.bytedeco.opencv.cvkernels.KernelData kernelData;
    protected CvMat[] H1;
    protected CvMat[] H2;
    protected CvMat[] X;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ProCamTransformer.class.desiredAssertionStatus();
    }

    public ProCamTransformer(double[] referencePoints, CameraDevice camera, ProjectorDevice projector) {
        this(referencePoints, camera, projector, null);
    }

    public ProCamTransformer(double[] referencePoints, CameraDevice camera, ProjectorDevice projector, CvMat n) {
        this.camera = null;
        this.projector = null;
        this.surfaceTransformer = null;
        this.projectorTransformer = null;
        this.projectorImage = null;
        this.surfaceImage = null;
        this.fillColor = opencv_core.cvScalar(0.0d, 0.0d, 0.0d, 1.0d);
        this.roi = new CvRect();
        this.frontoParallelH = null;
        this.invFrontoParallelH = null;
        this.invCameraMatrix = null;
        this.kernelData = null;
        this.H1 = null;
        this.H2 = null;
        this.X = null;
        this.camera = camera;
        this.projector = projector;
        if (referencePoints != null) {
            this.surfaceTransformer = new ProjectiveColorTransformer(camera.cameraMatrix, camera.cameraMatrix, null, null, n, referencePoints, null, null, 3, 0);
        }
        double[] referencePoints1 = {0.0d, 0.0d, camera.imageWidth / 2, camera.imageHeight, camera.imageWidth, 0.0d};
        double[] referencePoints2 = {0.0d, 0.0d, projector.imageWidth / 2, projector.imageHeight, projector.imageWidth, 0.0d};
        if (n != null) {
            this.invCameraMatrix = CvMat.create(3, 3);
            opencv_core.cvInvert(camera.cameraMatrix, this.invCameraMatrix);
            JavaCV.perspectiveTransform(referencePoints2, referencePoints1, this.invCameraMatrix, projector.cameraMatrix, projector.R, projector.T, n, true);
        }
        this.projectorTransformer = new ProjectiveColorTransformer(camera.cameraMatrix, projector.cameraMatrix, projector.R, projector.T, null, referencePoints1, referencePoints2, projector.colorMixingMatrix, 1, 3);
        if (referencePoints != null && n != null) {
            this.frontoParallelH = camera.getFrontoParallelH(referencePoints, n, CvMat.create(3, 3));
            this.invFrontoParallelH = this.frontoParallelH.clone();
            opencv_core.cvInvert(this.frontoParallelH, this.invFrontoParallelH);
        }
    }

    public int getNumGains() {
        return this.projectorTransformer.getNumGains();
    }

    public int getNumBiases() {
        return this.projectorTransformer.getNumBiases();
    }

    public CvScalar getFillColor() {
        return this.fillColor;
    }

    public void setFillColor(CvScalar fillColor) {
        this.fillColor = fillColor;
    }

    public ProjectiveColorTransformer getSurfaceTransformer() {
        return this.surfaceTransformer;
    }

    public ProjectiveColorTransformer getProjectorTransformer() {
        return this.projectorTransformer;
    }

    public IplImage getProjectorImage(int pyramidLevel) {
        return this.projectorImage[pyramidLevel];
    }

    public void setProjectorImage(IplImage projectorImage0, int minLevel, int maxLevel) {
        setProjectorImage(projectorImage0, minLevel, maxLevel, true);
    }

    public void setProjectorImage(IplImage projectorImage0, int minLevel, int maxLevel, boolean convertToFloat) {
        if (this.projectorImage == null || this.projectorImage.length != maxLevel + 1) {
            this.projectorImage = new IplImage[maxLevel + 1];
        }
        if (projectorImage0.depth() == 32 || !convertToFloat) {
            this.projectorImage[minLevel] = projectorImage0;
        } else {
            if (this.projectorImage[minLevel] == null) {
                this.projectorImage[minLevel] = IplImage.create(projectorImage0.width(), projectorImage0.height(), 32, projectorImage0.nChannels(), projectorImage0.origin());
            }
            IplROI ir = projectorImage0.roi();
            if (ir != null) {
                int align = 1 << (maxLevel + 1);
                this.roi.x(Math.max(0, ((int) Math.floor(((double) ir.xOffset()) / ((double) align))) * align));
                this.roi.y(Math.max(0, ((int) Math.floor(((double) ir.yOffset()) / ((double) align))) * align));
                this.roi.width(Math.min(projectorImage0.width(), ((int) Math.ceil(((double) ir.width()) / ((double) align))) * align));
                this.roi.height(Math.min(projectorImage0.height(), ((int) Math.ceil(((double) ir.height()) / ((double) align))) * align));
                opencv_core.cvSetImageROI(projectorImage0, this.roi);
                opencv_core.cvSetImageROI(this.projectorImage[minLevel], this.roi);
            } else {
                opencv_core.cvResetImageROI(projectorImage0);
                opencv_core.cvResetImageROI(this.projectorImage[minLevel]);
            }
            opencv_core.cvConvertScale(projectorImage0, this.projectorImage[minLevel], 0.00392156862745098d, 0.0d);
        }
        for (int i = minLevel + 1; i <= maxLevel; i++) {
            int w = this.projectorImage[i - 1].width() / 2;
            int h = this.projectorImage[i - 1].height() / 2;
            int d = this.projectorImage[i - 1].depth();
            int c = this.projectorImage[i - 1].nChannels();
            int o = this.projectorImage[i - 1].origin();
            if (this.projectorImage[i] == null) {
                this.projectorImage[i] = IplImage.create(w, h, d, c, o);
            }
            IplROI ir2 = this.projectorImage[i - 1].roi();
            if (ir2 != null) {
                this.roi.x(ir2.xOffset() / 2);
                this.roi.width(ir2.width() / 2);
                this.roi.y(ir2.yOffset() / 2);
                this.roi.height(ir2.height() / 2);
                opencv_core.cvSetImageROI(this.projectorImage[i], this.roi);
            } else {
                opencv_core.cvResetImageROI(this.projectorImage[i]);
            }
            opencv_imgproc.cvPyrDown(this.projectorImage[i - 1], this.projectorImage[i], 7);
            opencv_core.cvResetImageROI(this.projectorImage[i - 1]);
        }
    }

    public IplImage getSurfaceImage(int pyramidLevel) {
        return this.surfaceImage[pyramidLevel];
    }

    public void setSurfaceImage(IplImage surfaceImage0, int pyramidLevels) {
        if (this.surfaceImage == null || this.surfaceImage.length != pyramidLevels) {
            this.surfaceImage = new IplImage[pyramidLevels];
        }
        this.surfaceImage[0] = surfaceImage0;
        opencv_core.cvResetImageROI(surfaceImage0);
        for (int i = 1; i < pyramidLevels; i++) {
            int w = this.surfaceImage[i - 1].width() / 2;
            int h = this.surfaceImage[i - 1].height() / 2;
            int d = this.surfaceImage[i - 1].depth();
            int c = this.surfaceImage[i - 1].nChannels();
            int o = this.surfaceImage[i - 1].origin();
            if (this.surfaceImage[i] == null) {
                this.surfaceImage[i] = IplImage.create(w, h, d, c, o);
            } else {
                opencv_core.cvResetImageROI(this.surfaceImage[i]);
            }
            opencv_imgproc.cvPyrDown(this.surfaceImage[i - 1], this.surfaceImage[i], 7);
        }
    }

    protected void prepareTransforms(CvMat H1, CvMat H2, CvMat X, int pyramidLevel, Parameters p) {
        ProjectiveColorTransformer.Parameters cameraParameters = p.getSurfaceParameters();
        ProjectiveColorTransformer.Parameters projectorParameters = p.getProjectorParameters();
        if (this.surfaceTransformer != null) {
            opencv_core.cvInvert(cameraParameters.getH(), H1);
        }
        opencv_core.cvInvert(projectorParameters.getH(), H2);
        if (pyramidLevel > 0) {
            int scale = 1 << pyramidLevel;
            if (this.surfaceTransformer != null) {
                H1.put(2, H1.get(2) / ((double) scale));
                H1.put(5, H1.get(5) / ((double) scale));
                H1.put(6, H1.get(6) * ((double) scale));
                H1.put(7, H1.get(7) * ((double) scale));
            }
            H2.put(2, H2.get(2) / ((double) scale));
            H2.put(5, H2.get(5) / ((double) scale));
            H2.put(6, H2.get(6) * ((double) scale));
            H2.put(7, H2.get(7) * ((double) scale));
        }
        double[] x = this.projector.colorMixingMatrix.get();
        double[] a2 = projectorParameters.getColorParameters();
        double a3 = a2[0];
        X.put(new double[]{a3 * x[0], a3 * x[1], a3 * x[2], a2[1], a3 * x[3], a3 * x[4], a3 * x[5], a2[2], a3 * x[6], a3 * x[7], a3 * x[8], a2[3], 0.0d, 0.0d, 0.0d, 1.0d});
    }

    public void transform(IplImage srcImage, IplImage dstImage, CvRect roi, int pyramidLevel, ImageTransformer.Parameters parameters, boolean inverse) {
        if (inverse) {
            throw new UnsupportedOperationException("Inverse transform not supported.");
        }
        Parameters p = (Parameters) parameters;
        ProjectiveTransformer.Parameters cameraParameters = p.getSurfaceParameters();
        ProjectiveTransformer.Parameters projectorParameters = p.getProjectorParameters();
        if (p.tempImage == null || p.tempImage.length <= pyramidLevel) {
            p.tempImage = new IplImage[pyramidLevel + 1];
        }
        p.tempImage[pyramidLevel] = IplImage.createIfNotCompatible(p.tempImage[pyramidLevel], dstImage);
        if (roi == null) {
            opencv_core.cvResetImageROI(p.tempImage[pyramidLevel]);
        } else {
            opencv_core.cvSetImageROI(p.tempImage[pyramidLevel], roi);
        }
        if (this.surfaceTransformer != null) {
            this.surfaceTransformer.transform(srcImage, p.tempImage[pyramidLevel], roi, pyramidLevel, cameraParameters, false);
        }
        this.projectorTransformer.transform(this.projectorImage[pyramidLevel], dstImage, roi, pyramidLevel, projectorParameters, false);
        if (this.surfaceTransformer != null) {
            opencv_core.cvMul(dstImage, p.tempImage[pyramidLevel], dstImage, 1.0d / dstImage.highValue());
        } else {
            opencv_core.cvCopy(p.tempImage[pyramidLevel], dstImage);
        }
    }

    @Override // org.bytedeco.javacv.ImageTransformer
    public void transform(CvMat srcPts, CvMat dstPts, ImageTransformer.Parameters parameters, boolean inverse) {
        if (this.surfaceTransformer == null) {
            if (dstPts != srcPts) {
                dstPts.put(srcPts);
                return;
            }
            return;
        }
        this.surfaceTransformer.transform(srcPts, dstPts, ((Parameters) parameters).surfaceParameters, inverse);
    }

    @Override // org.bytedeco.javacv.ImageTransformer
    public void transform(ImageTransformer.Data[] data, CvRect roi, ImageTransformer.Parameters[] parameters, boolean[] inverses) {
        if (!$assertionsDisabled && data.length != parameters.length) {
            throw new AssertionError();
        }
        if (this.kernelData == null || this.kernelData.capacity() < data.length) {
            this.kernelData = new org.bytedeco.opencv.cvkernels.KernelData(data.length);
        }
        if ((this.H1 == null || this.H1.length < data.length) && this.surfaceTransformer != null) {
            this.H1 = new CvMat[data.length];
            for (int i = 0; i < this.H1.length; i++) {
                this.H1[i] = CvMat.create(3, 3);
            }
        }
        if (this.H2 == null || this.H2.length < data.length) {
            this.H2 = new CvMat[data.length];
            for (int i2 = 0; i2 < this.H2.length; i2++) {
                this.H2[i2] = CvMat.create(3, 3);
            }
        }
        if (this.X == null || this.X.length < data.length) {
            this.X = new CvMat[data.length];
            for (int i3 = 0; i3 < this.X.length; i3++) {
                this.X[i3] = CvMat.create(4, 4);
            }
        }
        for (int i4 = 0; i4 < data.length; i4++) {
            this.kernelData.position(i4);
            this.kernelData.srcImg(this.projectorImage[data[i4].pyramidLevel]);
            this.kernelData.srcImg2(this.surfaceTransformer == null ? null : data[i4].srcImg);
            this.kernelData.subImg(data[i4].subImg);
            this.kernelData.srcDotImg(data[i4].srcDotImg);
            this.kernelData.mask(data[i4].mask);
            this.kernelData.zeroThreshold(data[i4].zeroThreshold);
            this.kernelData.outlierThreshold(data[i4].outlierThreshold);
            if (inverses != null && inverses[i4]) {
                throw new UnsupportedOperationException("Inverse transform not supported.");
            }
            prepareTransforms(this.surfaceTransformer == null ? null : this.H1[i4], this.H2[i4], this.X[i4], data[i4].pyramidLevel, (Parameters) parameters[i4]);
            this.kernelData.H1(this.H2[i4]);
            this.kernelData.H2(this.surfaceTransformer == null ? null : this.H1[i4]);
            this.kernelData.X(this.X[i4]);
            this.kernelData.transImg(data[i4].transImg);
            this.kernelData.dstImg(data[i4].dstImg);
            this.kernelData.dstDstDot(data[i4].dstDstDot);
        }
        long fullCapacity = this.kernelData.capacity();
        this.kernelData.capacity(data.length);
        cvkernels.multiWarpColorTransform(this.kernelData, roi, getFillColor());
        this.kernelData.capacity(fullCapacity);
        for (int i5 = 0; i5 < data.length; i5++) {
            this.kernelData.position(i5);
            data[i5].dstCount = this.kernelData.dstCount();
            data[i5].dstCountZero = this.kernelData.dstCountZero();
            data[i5].dstCountOutlier = this.kernelData.dstCountOutlier();
            data[i5].srcDstDot = this.kernelData.srcDstDot();
        }
    }

    @Override // org.bytedeco.javacv.ImageTransformer
    public Parameters createParameters() {
        return new Parameters();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProCamTransformer$Parameters.class */
    public class Parameters implements ImageTransformer.Parameters {
        private ProjectiveColorTransformer.Parameters surfaceParameters = null;
        private ProjectiveColorTransformer.Parameters projectorParameters = null;
        private IplImage[] tempImage = null;
        private CvMat H = CvMat.create(3, 3);
        private CvMat R = CvMat.create(3, 3);
        private CvMat n = CvMat.create(3, 1);
        private CvMat t = CvMat.create(3, 1);

        protected Parameters() {
            reset(false);
        }

        protected Parameters(ProjectiveColorTransformer.Parameters surfaceParameters, ProjectiveColorTransformer.Parameters projectorParameters) {
            reset(surfaceParameters, projectorParameters);
        }

        public ProjectiveColorTransformer.Parameters getSurfaceParameters() {
            return this.surfaceParameters;
        }

        public ProjectiveColorTransformer.Parameters getProjectorParameters() {
            return this.projectorParameters;
        }

        private int getSizeForSurface() {
            if (ProCamTransformer.this.surfaceTransformer == null) {
                return 0;
            }
            return (this.surfaceParameters.size() - ProCamTransformer.this.surfaceTransformer.getNumGains()) - ProCamTransformer.this.surfaceTransformer.getNumBiases();
        }

        private int getSizeForProjector() {
            return this.projectorParameters.size();
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public int size() {
            return getSizeForSurface() + getSizeForProjector();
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
            if (i < getSizeForSurface()) {
                return this.surfaceParameters.get(i);
            }
            return this.projectorParameters.get(i - getSizeForSurface());
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void set(double... p) {
            for (int i = 0; i < p.length; i++) {
                set(i, p[i]);
            }
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void set(int i, double p) {
            if (i < getSizeForSurface()) {
                this.surfaceParameters.set(i, p);
            } else {
                this.projectorParameters.set(i - getSizeForSurface(), p);
            }
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void set(ImageTransformer.Parameters p) {
            Parameters pcp = (Parameters) p;
            if (ProCamTransformer.this.surfaceTransformer != null) {
                this.surfaceParameters.set(pcp.getSurfaceParameters());
                this.surfaceParameters.resetColor(false);
            }
            this.projectorParameters.set(pcp.getProjectorParameters());
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void reset(boolean asIdentity) {
            reset(null, null);
        }

        public void reset(ProjectiveColorTransformer.Parameters surfaceParameters, ProjectiveColorTransformer.Parameters projectorParameters) {
            if (surfaceParameters == null && ProCamTransformer.this.surfaceTransformer != null) {
                surfaceParameters = ProCamTransformer.this.surfaceTransformer.createParameters();
            }
            if (projectorParameters == null) {
                projectorParameters = ProCamTransformer.this.projectorTransformer.createParameters();
            }
            this.surfaceParameters = surfaceParameters;
            this.projectorParameters = projectorParameters;
            setSubspace(getSubspace());
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public double getConstraintError() {
            double error = ProCamTransformer.this.surfaceTransformer == null ? 0.0d : this.surfaceParameters.getConstraintError();
            this.projectorParameters.update();
            return error;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void compose(ImageTransformer.Parameters p1, boolean inverse1, ImageTransformer.Parameters p2, boolean inverse2) {
            throw new UnsupportedOperationException("Compose operation not supported.");
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public boolean preoptimize() {
            double[] p = setSubspaceInternal(getSubspaceInternal());
            if (p != null) {
                set(8, p[8]);
                set(9, p[9]);
                set(10, p[10]);
                return true;
            }
            return false;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public void setSubspace(double... p) {
            double[] dst = setSubspaceInternal(p);
            if (dst != null) {
                set(dst);
            }
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        public double[] getSubspace() {
            return getSubspaceInternal();
        }

        private double[] setSubspaceInternal(double... p) {
            if (ProCamTransformer.this.invFrontoParallelH == null) {
                return null;
            }
            double[] dst = new double[11];
            this.t.put(new double[]{p[0], p[1], p[2]});
            opencv_calib3d.Rodrigues(opencv_core.cvarrToMat(this.t), opencv_core.cvarrToMat(this.R), (Mat) null);
            this.t.put(new double[]{p[3], p[4], p[5]});
            this.H.put(new double[]{this.R.get(0), this.R.get(1), this.t.get(0), this.R.get(3), this.R.get(4), this.t.get(1), this.R.get(6), this.R.get(7), this.t.get(2)});
            opencv_core.cvMatMul(this.H, ProCamTransformer.this.invFrontoParallelH, this.H);
            opencv_core.cvMatMul(ProCamTransformer.this.surfaceTransformer.getK2(), this.H, this.H);
            opencv_core.cvMatMul(this.H, ProCamTransformer.this.surfaceTransformer.getInvK1(), this.H);
            opencv_core.cvGEMM(this.R, this.t, 1.0d, (CvArr) null, 0.0d, this.t, 1);
            double scale = 1.0d / this.t.get(2);
            this.n.put(new double[]{0.0d, 0.0d, 1.0d});
            opencv_core.cvGEMM(this.R, this.n, scale, (CvArr) null, 0.0d, this.n, 0);
            double[] src = ProCamTransformer.this.projectorTransformer.getReferencePoints2();
            JavaCV.perspectiveTransform(src, dst, ProCamTransformer.this.projectorTransformer.getInvK1(), ProCamTransformer.this.projectorTransformer.getK2(), ProCamTransformer.this.projectorTransformer.getR(), ProCamTransformer.this.projectorTransformer.getT(), this.n, true);
            dst[8] = dst[0];
            dst[9] = dst[2];
            dst[10] = dst[4];
            JavaCV.perspectiveTransform(ProCamTransformer.this.surfaceTransformer.getReferencePoints1(), dst, this.H);
            return dst;
        }

        private double[] getSubspaceInternal() {
            if (ProCamTransformer.this.frontoParallelH == null) {
                return null;
            }
            opencv_core.cvMatMul(ProCamTransformer.this.surfaceTransformer.getK1(), ProCamTransformer.this.frontoParallelH, this.H);
            opencv_core.cvMatMul(this.surfaceParameters.getH(), this.H, this.H);
            opencv_core.cvMatMul(ProCamTransformer.this.surfaceTransformer.getInvK2(), this.H, this.H);
            JavaCV.HtoRt(this.H, this.R, this.t);
            opencv_calib3d.Rodrigues(opencv_core.cvarrToMat(this.R), opencv_core.cvarrToMat(this.n), (Mat) null);
            double[] p = {this.n.get(0), this.n.get(1), this.n.get(2), this.t.get(0), this.t.get(1), this.t.get(2)};
            return p;
        }

        public CvMat getN() {
            double[] src = ProCamTransformer.this.projectorTransformer.getReferencePoints2();
            double[] dst = (double[]) ProCamTransformer.this.projectorTransformer.getReferencePoints1().clone();
            dst[0] = this.projectorParameters.get(0);
            dst[2] = this.projectorParameters.get(1);
            dst[4] = this.projectorParameters.get(2);
            opencv_core.cvTranspose(ProCamTransformer.this.projectorTransformer.getR(), this.R);
            opencv_core.cvGEMM(this.R, ProCamTransformer.this.projectorTransformer.getT(), -1.0d, (CvArr) null, 0.0d, this.t, 0);
            JavaCV.getPlaneParameters(src, dst, ProCamTransformer.this.projectorTransformer.getInvK2(), ProCamTransformer.this.projectorTransformer.getK1(), this.R, this.t, this.n);
            double d = 1.0d + opencv_core.cvDotProduct(this.n, ProCamTransformer.this.projectorTransformer.getT());
            opencv_core.cvGEMM(this.R, this.n, 1.0d / d, (CvArr) null, 0.0d, this.n, 0);
            return this.n;
        }

        public CvMat getN0() {
            this.n = getN();
            if (ProCamTransformer.this.surfaceTransformer == null) {
                return this.n;
            }
            ProCamTransformer.this.camera.getFrontoParallelH(this.surfaceParameters.get(), this.n, this.R);
            opencv_core.cvInvert(this.surfaceParameters.getH(), this.H);
            opencv_core.cvMatMul(this.H, ProCamTransformer.this.surfaceTransformer.getK2(), this.H);
            opencv_core.cvMatMul(this.H, this.R, this.H);
            opencv_core.cvMatMul(ProCamTransformer.this.surfaceTransformer.getInvK1(), this.H, this.H);
            JavaCV.HtoRt(this.H, this.R, this.t);
            opencv_core.cvGEMM(this.R, this.t, 1.0d, (CvArr) null, 0.0d, this.t, 1);
            double scale = 1.0d / this.t.get(2);
            this.n.put(new double[]{0.0d, 0.0d, 1.0d});
            opencv_core.cvGEMM(this.R, this.n, scale, (CvArr) null, 0.0d, this.n, 0);
            return this.n;
        }

        @Override // org.bytedeco.javacv.ImageTransformer.Parameters
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Parameters m1545clone() {
            Parameters p = ProCamTransformer.this.new Parameters();
            p.surfaceParameters = this.surfaceParameters == null ? null : this.surfaceParameters.m1545clone();
            p.projectorParameters = this.projectorParameters.m1545clone();
            return p;
        }

        public String toString() {
            if (this.surfaceParameters != null) {
                return this.surfaceParameters.toString() + this.projectorParameters.toString();
            }
            return this.projectorParameters.toString();
        }
    }
}
