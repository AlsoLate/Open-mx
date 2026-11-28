package org.bytedeco.javacv;

import java.util.Arrays;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvPoint;
import org.bytedeco.opencv.opencv_core.CvRect;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_core.IplROI;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/GNImageAligner.class */
public class GNImageAligner implements ImageAligner {
    protected Settings settings;
    protected final int n;
    protected IplImage[] template;
    protected IplImage[] target;
    protected IplImage[] transformed;
    protected IplImage[] residual;
    protected IplImage[] mask;
    protected IplImage[] images;
    protected CvMat srcRoiPts;
    protected CvMat dstRoiPts;
    protected CvPoint dstRoiPtsArray;
    protected CvRect roi;
    protected CvRect temproi;
    protected ImageTransformer transformer;
    protected ImageTransformer.Data[] hessianGradientTransformerData;
    protected ImageTransformer.Data[] residualTransformerData;
    protected ImageTransformer.Parameters parameters;
    protected ImageTransformer.Parameters[] parametersArray;
    protected ImageTransformer.Parameters[] tempParameters;
    protected ImageTransformer.Parameters priorParameters;
    protected CvMat hessian;
    protected CvMat gradient;
    protected CvMat update;
    protected CvMat prior;
    protected double[] constraintGrad;
    protected double[] subspaceResidual;
    protected double[][] subspaceJacobian;
    protected double[] updateScale;
    protected boolean[] subspaceCorrelated;
    protected int pyramidLevel;
    protected double RMSE;
    protected boolean residualUpdateNeeded;
    protected int lastLinePosition;
    protected int trials;
    protected double[] subspaceParameters;
    protected double[][] tempSubspaceParameters;

    public GNImageAligner(ImageTransformer transformer, ImageTransformer.Parameters initialParameters, IplImage template0, double[] roiPts, IplImage target0) {
        this(transformer, initialParameters, template0, roiPts, target0, new Settings());
    }

    public GNImageAligner(ImageTransformer transformer, ImageTransformer.Parameters initialParameters, IplImage template0, double[] roiPts, IplImage target0, Settings settings) {
        this(transformer, initialParameters);
        setSettings(settings);
        int minLevel = settings.pyramidLevelMin;
        int maxLevel = settings.pyramidLevelMax;
        this.template = new IplImage[maxLevel + 1];
        this.target = new IplImage[maxLevel + 1];
        this.transformed = new IplImage[maxLevel + 1];
        this.residual = new IplImage[maxLevel + 1];
        this.mask = new IplImage[maxLevel + 1];
        int w = template0 != null ? template0.width() : target0.width();
        int h = template0 != null ? template0.height() : target0.height();
        int c = template0 != null ? template0.nChannels() : target0.nChannels();
        int o = template0 != null ? template0.origin() : target0.origin();
        for (int i = minLevel; i <= maxLevel; i++) {
            if (i == minLevel && template0 != null && template0.depth() == 32) {
                this.template[i] = template0;
            } else {
                this.template[i] = IplImage.create(w, h, 32, c, o);
            }
            if (i == minLevel && target0 != null && target0.depth() == 32) {
                this.target[i] = target0;
            } else {
                this.target[i] = IplImage.create(w, h, 32, c, o);
            }
            this.transformed[i] = IplImage.create(w, h, 32, c, o);
            this.residual[i] = IplImage.create(w, h, 32, c, o);
            this.mask[i] = IplImage.create(w, h, 8, 1, o);
            w /= 2;
            h /= 2;
        }
        this.hessianGradientTransformerData = new ImageTransformer.Data[this.n];
        for (int i2 = 0; i2 < this.n; i2++) {
            this.hessianGradientTransformerData[i2] = new ImageTransformer.Data(this.template[this.pyramidLevel], this.transformed[this.pyramidLevel], this.residual[this.pyramidLevel], this.mask[this.pyramidLevel], 0.0d, 0.0d, this.pyramidLevel, null, null, this.n);
        }
        this.residualTransformerData = new ImageTransformer.Data[]{new ImageTransformer.Data(this.template[this.pyramidLevel], this.target[this.pyramidLevel], null, this.mask[this.pyramidLevel], 0.0d, 0.0d, this.pyramidLevel, this.transformed[this.pyramidLevel], this.residual[this.pyramidLevel], 1)};
        setConstrained(settings.constrained);
        setTemplateImage(template0, roiPts);
        setTargetImage(target0);
    }

    protected GNImageAligner(ImageTransformer transformer, ImageTransformer.Parameters initialParameters) {
        this.images = new IplImage[5];
        this.residualUpdateNeeded = true;
        this.lastLinePosition = 0;
        this.trials = 0;
        this.n = initialParameters.size();
        this.srcRoiPts = CvMat.create(4, 1, 6, 2);
        this.dstRoiPts = CvMat.create(4, 1, 6, 2);
        this.dstRoiPtsArray = new CvPoint(4L);
        this.roi = new CvRect();
        this.temproi = new CvRect();
        this.transformer = transformer;
        this.parameters = initialParameters.clone();
        this.parametersArray = new ImageTransformer.Parameters[]{this.parameters};
        this.tempParameters = new ImageTransformer.Parameters[this.n];
        for (int i = 0; i < this.tempParameters.length; i++) {
            this.tempParameters[i] = initialParameters.clone();
        }
        this.subspaceParameters = this.parameters.getSubspace();
        if (this.subspaceParameters != null) {
            this.tempSubspaceParameters = new double[Parallel.getNumThreads()][];
            for (int i2 = 0; i2 < this.tempSubspaceParameters.length; i2++) {
                this.tempSubspaceParameters[i2] = (double[]) this.subspaceParameters.clone();
            }
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/GNImageAligner$Settings.class */
    public static class Settings extends ImageAligner.Settings implements Cloneable {
        double stepSize;
        double[] lineSearch;
        double deltaMin;
        double deltaMax;
        double displacementMax;
        double alphaSubspace;
        double alphaTikhonov;
        CvMat gammaTgamma;
        boolean constrained;

        public Settings() {
            this.stepSize = 0.1d;
            this.lineSearch = new double[]{1.0d, 0.25d};
            this.deltaMin = 10.0d;
            this.deltaMax = 300.0d;
            this.displacementMax = 0.2d;
            this.alphaSubspace = 0.1d;
            this.alphaTikhonov = 0.0d;
            this.gammaTgamma = null;
            this.constrained = false;
        }

        public Settings(Settings s) {
            super(s);
            this.stepSize = 0.1d;
            this.lineSearch = new double[]{1.0d, 0.25d};
            this.deltaMin = 10.0d;
            this.deltaMax = 300.0d;
            this.displacementMax = 0.2d;
            this.alphaSubspace = 0.1d;
            this.alphaTikhonov = 0.0d;
            this.gammaTgamma = null;
            this.constrained = false;
            this.stepSize = s.stepSize;
            this.lineSearch = s.lineSearch;
            this.deltaMin = s.deltaMin;
            this.deltaMax = s.deltaMax;
            this.displacementMax = s.displacementMax;
            this.alphaSubspace = s.alphaSubspace;
            this.alphaTikhonov = s.alphaTikhonov;
            this.gammaTgamma = s.gammaTgamma;
            this.constrained = s.constrained;
        }

        public double getStepSize() {
            return this.stepSize;
        }

        public void setStepSize(double stepSize) {
            this.stepSize = stepSize;
        }

        public double[] getLineSearch() {
            return this.lineSearch;
        }

        public void setLineSearch(double[] lineSearch) {
            this.lineSearch = lineSearch;
        }

        public double getDeltaMin() {
            return this.deltaMin;
        }

        public void setDeltaMin(double deltaMin) {
            this.deltaMin = deltaMin;
        }

        public double getDeltaMax() {
            return this.deltaMax;
        }

        public void setDeltaMax(double deltaMax) {
            this.deltaMax = deltaMax;
        }

        public double getDisplacementMax() {
            return this.displacementMax;
        }

        public void setDisplacementMax(double displacementMax) {
            this.displacementMax = displacementMax;
        }

        public double getAlphaSubspace() {
            return this.alphaSubspace;
        }

        public void setAlphaSubspace(double alphaSubspace) {
            this.alphaSubspace = alphaSubspace;
        }

        public double getAlphaTikhonov() {
            return this.alphaTikhonov;
        }

        public void setAlphaTikhonov(double alphaTikhonov) {
            this.alphaTikhonov = alphaTikhonov;
        }

        public CvMat getGammaTgamma() {
            return this.gammaTgamma;
        }

        public void setGammaTgamma(CvMat gammaTgamma) {
            this.gammaTgamma = gammaTgamma;
        }

        @Override // org.bytedeco.javacv.ImageAligner.Settings
        /* JADX INFO: renamed from: clone */
        public Settings mo1518clone() {
            return new Settings(this);
        }
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public Settings getSettings() {
        return this.settings;
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public void setSettings(ImageAligner.Settings settings) {
        this.settings = (Settings) settings;
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public IplImage getTemplateImage() {
        return this.template[this.pyramidLevel];
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public void setTemplateImage(IplImage template0, double[] roiPts) {
        int minLevel = this.settings.pyramidLevelMin;
        int maxLevel = this.settings.pyramidLevelMax;
        if (roiPts == null && template0 != null) {
            int w = template0.width() << minLevel;
            int h = template0.height() << minLevel;
            this.srcRoiPts.put(new double[]{0.0d, 0.0d, w, 0.0d, w, h, 0.0d, h});
        } else if (roiPts != null) {
            this.srcRoiPts.put(roiPts);
        }
        if (template0 == null) {
            return;
        }
        if (template0.depth() == 32) {
            this.template[minLevel] = template0;
        } else {
            opencv_core.cvConvertScale(template0, this.template[minLevel], 1.0d / template0.highValue(), 0.0d);
        }
        for (int i = minLevel + 1; i <= maxLevel; i++) {
            opencv_imgproc.cvPyrDown(this.template[i - 1], this.template[i], 7);
        }
        setPyramidLevel(maxLevel);
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public IplImage getTargetImage() {
        return this.target[this.pyramidLevel];
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public void setTargetImage(IplImage target0) {
        int minLevel = this.settings.pyramidLevelMin;
        int maxLevel = this.settings.pyramidLevelMax;
        if (target0 == null) {
            return;
        }
        if (target0.depth() == 32) {
            this.target[minLevel] = target0;
        }
        if (this.settings.displacementMax > 0.0d) {
            this.transformer.transform(this.srcRoiPts, this.dstRoiPts, this.parameters, false);
            double[] pts = this.dstRoiPts.get();
            for (int i = 0; i < pts.length; i++) {
                int i2 = i;
                pts[i2] = pts[i2] / ((double) (1 << minLevel));
            }
            int width = this.target[minLevel].width();
            int height = this.target[minLevel].height();
            this.temproi.x(0).y(0).width(width).height(height);
            int padX = (int) Math.round(this.settings.displacementMax * ((double) width));
            int padY = (int) Math.round(this.settings.displacementMax * ((double) height));
            int align = 1 << (maxLevel + 1);
            JavaCV.boundingRect(pts, this.temproi, padX + 3, padY + 3, align, align);
            opencv_core.cvSetImageROI(target0, this.temproi);
            opencv_core.cvSetImageROI(this.target[minLevel], this.temproi);
        } else {
            opencv_core.cvResetImageROI(target0);
            opencv_core.cvResetImageROI(this.target[minLevel]);
        }
        if (target0.depth() != 32) {
            opencv_core.cvConvertScale(target0, this.target[minLevel], 1.0d / target0.highValue(), 0.0d);
            opencv_core.cvResetImageROI(target0);
        }
        for (int i3 = minLevel + 1; i3 <= maxLevel; i3++) {
            IplROI ir = this.target[i3 - 1].roi();
            if (ir != null) {
                this.temproi.x(ir.xOffset() / 2);
                this.temproi.width(ir.width() / 2);
                this.temproi.y(ir.yOffset() / 2);
                this.temproi.height(ir.height() / 2);
                opencv_core.cvSetImageROI(this.target[i3], this.temproi);
            } else {
                opencv_core.cvResetImageROI(this.target[i3]);
            }
            opencv_imgproc.cvPyrDown(this.target[i3 - 1], this.target[i3], 7);
        }
        setPyramidLevel(maxLevel);
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public int getPyramidLevel() {
        return this.pyramidLevel;
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public void setPyramidLevel(int pyramidLevel) {
        this.pyramidLevel = pyramidLevel;
        this.residualUpdateNeeded = true;
        this.trials = 0;
    }

    public boolean isConstrained() {
        return this.settings.constrained;
    }

    public void setConstrained(boolean constrained) {
        if (this.settings.constrained == constrained && this.hessian != null && this.gradient != null && this.update != null) {
            return;
        }
        this.settings.constrained = constrained;
        int m = constrained ? this.n + 1 : this.n;
        if (this.subspaceParameters != null && this.settings.alphaSubspace != 0.0d) {
            m += this.subspaceParameters.length;
        }
        this.hessian = CvMat.create(m, m);
        this.gradient = CvMat.create(m, 1);
        this.update = CvMat.create(m, 1);
        this.updateScale = new double[m];
        this.prior = CvMat.create(this.n, 1);
        this.constraintGrad = new double[this.n];
        this.subspaceResidual = new double[this.n];
        this.subspaceJacobian = new double[m][this.n];
        this.subspaceCorrelated = new boolean[this.n];
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public ImageTransformer.Parameters getParameters() {
        return this.parameters;
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public void setParameters(ImageTransformer.Parameters parameters) {
        this.parameters.set(parameters);
        this.subspaceParameters = parameters.getSubspace();
        if (this.subspaceParameters != null && this.settings.alphaSubspace != 0.0d) {
            for (int i = 0; i < this.tempSubspaceParameters.length; i++) {
                this.tempSubspaceParameters[i] = (double[]) this.subspaceParameters.clone();
            }
        }
        this.residualUpdateNeeded = true;
    }

    public ImageTransformer.Parameters getPriorParameters() {
        return this.priorParameters;
    }

    public void setPriorParameters(ImageTransformer.Parameters priorParameters) {
        this.priorParameters.set(priorParameters);
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public double[] getTransformedRoiPts() {
        if (this.residualUpdateNeeded) {
            doRoi();
            doResidual();
        }
        return this.dstRoiPts.get();
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public IplImage getTransformedImage() {
        if (this.residualUpdateNeeded) {
            doRoi();
            doResidual();
        }
        return this.transformed[this.pyramidLevel];
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public IplImage getResidualImage() {
        if (this.residualUpdateNeeded) {
            doRoi();
            doResidual();
        }
        return this.residual[this.pyramidLevel];
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public IplImage getMaskImage() {
        return this.mask[this.pyramidLevel];
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public double getRMSE() {
        if (this.residualUpdateNeeded) {
            doRoi();
            doResidual();
        }
        return this.RMSE;
    }

    public int getPixelCount() {
        if (this.residualUpdateNeeded) {
            doRoi();
            doResidual();
        }
        return this.residualTransformerData[0].dstCount;
    }

    public int getOutlierCount() {
        return this.hessianGradientTransformerData[0].dstCountOutlier;
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public CvRect getRoi() {
        if (this.residualUpdateNeeded) {
            doRoi();
        }
        return this.roi;
    }

    public int getLastLinePosition() {
        return this.lastLinePosition;
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public IplImage[] getImages() {
        this.images[0] = getTemplateImage();
        this.images[1] = getTargetImage();
        this.images[2] = getTransformedImage();
        this.images[3] = getResidualImage();
        this.images[4] = getMaskImage();
        return this.images;
    }

    @Override // org.bytedeco.javacv.ImageAligner
    public boolean iterate(double[] delta) {
        boolean converged = false;
        double prevRMSE = getRMSE();
        double[] prevParameters = this.parameters.get();
        double[] prevSubspaceParameters = this.subspaceParameters == null ? null : (double[]) this.subspaceParameters.clone();
        if (this.trials == 0 && this.parameters.preoptimize()) {
            setParameters(this.parameters);
            doResidual();
        }
        double[] resetParameters = this.parameters.get();
        double[] resetSubspaceParameters = this.subspaceParameters == null ? null : (double[]) this.subspaceParameters.clone();
        doHessianGradient(this.updateScale);
        this.lastLinePosition = 0;
        opencv_core.cvSolve(this.hessian, this.gradient, this.update, 1);
        for (int i = 0; i < this.n; i++) {
            this.parameters.set(i, this.parameters.get(i) + (this.settings.lineSearch[0] * this.update.get(i) * this.updateScale[i]));
        }
        for (int i2 = this.n; i2 < this.update.length(); i2++) {
            double[] dArr = this.subspaceParameters;
            int i3 = i2 - this.n;
            dArr[i3] = dArr[i3] + (this.settings.lineSearch[0] * this.update.get(i2) * this.updateScale[i2]);
        }
        this.residualUpdateNeeded = true;
        for (int j = 1; j < this.settings.lineSearch.length && getRMSE() > prevRMSE; j++) {
            this.RMSE = prevRMSE;
            this.parameters.set(resetParameters);
            if (this.subspaceParameters != null) {
                System.arraycopy(resetSubspaceParameters, 0, this.subspaceParameters, 0, this.subspaceParameters.length);
            }
            this.lastLinePosition = j;
            for (int i4 = 0; i4 < this.n; i4++) {
                this.parameters.set(i4, this.parameters.get(i4) + (this.settings.lineSearch[j] * this.update.get(i4) * this.updateScale[i4]));
            }
            for (int i5 = this.n; i5 < this.update.length(); i5++) {
                double[] dArr2 = this.subspaceParameters;
                int i6 = i5 - this.n;
                dArr2[i6] = dArr2[i6] + (this.settings.lineSearch[j] * this.update.get(i5) * this.updateScale[i5]);
            }
            this.residualUpdateNeeded = true;
        }
        double deltaNorm = 0.0d;
        if (delta != null) {
            for (int i7 = 0; i7 < delta.length && i7 < this.updateScale.length; i7++) {
                delta[i7] = this.settings.lineSearch[this.lastLinePosition] * this.update.get(i7) * this.updateScale[i7];
            }
            deltaNorm = JavaCV.norm(Arrays.copyOf(delta, this.n));
        }
        boolean invalid = getRMSE() > prevRMSE || deltaNorm > this.settings.deltaMax || Double.isNaN(this.RMSE) || Double.isInfinite(this.RMSE);
        if (invalid) {
            this.RMSE = prevRMSE;
            this.parameters.set(prevParameters);
            if (this.subspaceParameters != null) {
                System.arraycopy(prevSubspaceParameters, 0, this.subspaceParameters, 0, this.subspaceParameters.length);
            }
            this.residualUpdateNeeded = true;
        }
        if (invalid && deltaNorm > this.settings.deltaMin) {
            int i8 = this.trials + 1;
            this.trials = i8;
            if (i8 < 2) {
                return false;
            }
        }
        if (invalid || deltaNorm < this.settings.deltaMin) {
            this.trials = 0;
            if (this.pyramidLevel > this.settings.pyramidLevelMin) {
                setPyramidLevel(this.pyramidLevel - 1);
            } else {
                converged = true;
            }
        } else {
            this.trials = 0;
        }
        return converged;
    }

    protected void doHessianGradient(final double[] scale) {
        final double constraintError = this.parameters.getConstraintError();
        final double stepSize = this.settings.stepSize;
        opencv_core.cvSetZero(this.gradient);
        opencv_core.cvSetZero(this.hessian);
        Parallel.loop(0, this.n, new Parallel.Looper() { // from class: org.bytedeco.javacv.GNImageAligner.1
            @Override // org.bytedeco.javacv.Parallel.Looper
            public void loop(int from, int to, int looperID) {
                for (int i = from; i < to; i++) {
                    GNImageAligner.this.tempParameters[i].set(GNImageAligner.this.parameters);
                    GNImageAligner.this.tempParameters[i].set(i, GNImageAligner.this.tempParameters[i].get(i) + stepSize);
                    scale[i] = GNImageAligner.this.tempParameters[i].get(i) - GNImageAligner.this.parameters.get(i);
                    GNImageAligner.this.constraintGrad[i] = GNImageAligner.this.tempParameters[i].getConstraintError() - constraintError;
                }
            }
        });
        for (int i = 0; i < this.n; i++) {
            ImageTransformer.Data d = this.hessianGradientTransformerData[i];
            d.srcImg = this.template[this.pyramidLevel];
            d.subImg = this.transformed[this.pyramidLevel];
            d.srcDotImg = this.residual[this.pyramidLevel];
            d.transImg = null;
            d.dstImg = null;
            d.mask = this.mask[this.pyramidLevel];
            d.zeroThreshold = this.settings.thresholdsZero[Math.min(this.settings.thresholdsZero.length - 1, this.pyramidLevel)];
            d.outlierThreshold = this.settings.thresholdsOutlier[Math.min(this.settings.thresholdsOutlier.length - 1, this.pyramidLevel)];
            if (this.settings.thresholdsMulRMSE) {
                d.zeroThreshold *= this.RMSE;
                d.outlierThreshold *= this.RMSE;
            }
            d.pyramidLevel = this.pyramidLevel;
        }
        this.transformer.transform(this.hessianGradientTransformerData, this.roi, this.tempParameters, (boolean[]) null);
        for (int i2 = 0; i2 < this.n; i2++) {
            ImageTransformer.Data d2 = this.hessianGradientTransformerData[i2];
            this.gradient.put(i2, this.gradient.get(i2) - d2.srcDstDot);
            for (int j = 0; j < this.n; j++) {
                this.hessian.put(i2, j, this.hessian.get(i2, j) + d2.dstDstDot.get(j));
            }
        }
        doRegularization(this.updateScale);
    }

    protected void doRegularization(final double[] scale) {
        double constraintError = this.parameters.getConstraintError();
        final double stepSize = this.settings.stepSize;
        if ((this.settings.gammaTgamma != null || this.settings.alphaTikhonov != 0.0d) && this.prior != null && this.priorParameters != null) {
            for (int i = 0; i < this.n; i++) {
                this.prior.put(i, this.parameters.get(i) - this.priorParameters.get(i));
            }
            opencv_core.cvMatMul(this.hessian, this.prior, this.prior);
            for (int i2 = 0; i2 < this.n; i2++) {
                this.gradient.put(i2, this.gradient.get(i2) + this.prior.get(i2));
            }
        }
        if (this.settings.constrained) {
            double constraintGradSum = 0.0d;
            for (double d : this.constraintGrad) {
                constraintGradSum += d;
            }
            scale[this.n] = ((double) this.n) * constraintGradSum;
            for (int i3 = 0; i3 < this.n; i3++) {
                double c = this.constraintGrad[i3] * scale[this.n];
                this.hessian.put(i3, this.n, c);
                this.hessian.put(this.n, i3, c);
            }
            this.gradient.put(this.n, (-constraintError) * scale[this.n]);
        }
        if (this.subspaceParameters != null && this.subspaceParameters.length > 0 && this.settings.alphaSubspace != 0.0d) {
            final int m = this.subspaceParameters.length;
            Arrays.fill(this.subspaceCorrelated, false);
            this.tempParameters[0].set(this.parameters);
            this.tempParameters[0].setSubspace(this.subspaceParameters);
            Parallel.loop(0, this.n + m, this.tempSubspaceParameters.length, new Parallel.Looper() { // from class: org.bytedeco.javacv.GNImageAligner.2
                @Override // org.bytedeco.javacv.Parallel.Looper
                public void loop(int from, int to, int looperID) {
                    for (int i4 = from; i4 < to; i4++) {
                        if (i4 < GNImageAligner.this.n) {
                            Arrays.fill(GNImageAligner.this.subspaceJacobian[i4], 0.0d);
                            GNImageAligner.this.subspaceJacobian[i4][i4] = scale[i4];
                        } else {
                            System.arraycopy(GNImageAligner.this.subspaceParameters, 0, GNImageAligner.this.tempSubspaceParameters[looperID], 0, m);
                            double[] dArr = GNImageAligner.this.tempSubspaceParameters[looperID];
                            int i5 = i4 - GNImageAligner.this.n;
                            dArr[i5] = dArr[i5] + stepSize;
                            GNImageAligner.this.tempParameters[(i4 - GNImageAligner.this.n) + 1].set(GNImageAligner.this.parameters);
                            GNImageAligner.this.tempParameters[(i4 - GNImageAligner.this.n) + 1].setSubspace(GNImageAligner.this.tempSubspaceParameters[looperID]);
                            scale[i4] = GNImageAligner.this.tempSubspaceParameters[looperID][i4 - GNImageAligner.this.n] - GNImageAligner.this.subspaceParameters[i4 - GNImageAligner.this.n];
                            for (int j = 0; j < GNImageAligner.this.n; j++) {
                                GNImageAligner.this.subspaceJacobian[i4][j] = GNImageAligner.this.tempParameters[0].get(j) - GNImageAligner.this.tempParameters[(i4 - GNImageAligner.this.n) + 1].get(j);
                                boolean[] zArr = GNImageAligner.this.subspaceCorrelated;
                                int i6 = j;
                                zArr[i6] = zArr[i6] | (GNImageAligner.this.subspaceJacobian[i4][j] != 0.0d);
                            }
                        }
                    }
                }
            });
            int subspaceCorrelatedCount = 0;
            for (int i4 = 0; i4 < this.n; i4++) {
                this.subspaceResidual[i4] = this.parameters.get(i4) - this.tempParameters[0].get(i4);
                if (this.subspaceCorrelated[i4]) {
                    subspaceCorrelatedCount++;
                }
            }
            final double K = (((this.settings.alphaSubspace * this.settings.alphaSubspace) * this.RMSE) * this.RMSE) / ((double) subspaceCorrelatedCount);
            Parallel.loop(0, this.n + m, new Parallel.Looper() { // from class: org.bytedeco.javacv.GNImageAligner.3
                @Override // org.bytedeco.javacv.Parallel.Looper
                public void loop(int from, int to, int looperID) {
                    for (int i5 = from; i5 < to; i5++) {
                        if (i5 >= GNImageAligner.this.n || GNImageAligner.this.subspaceCorrelated[i5]) {
                            for (int j = i5; j < GNImageAligner.this.n + m; j++) {
                                if (j >= GNImageAligner.this.n || GNImageAligner.this.subspaceCorrelated[j]) {
                                    double h = 0.0d;
                                    for (int k = 0; k < GNImageAligner.this.n; k++) {
                                        h += GNImageAligner.this.subspaceJacobian[i5][k] * GNImageAligner.this.subspaceJacobian[j][k];
                                    }
                                    double h2 = GNImageAligner.this.hessian.get(i5, j) + (K * h);
                                    GNImageAligner.this.hessian.put(i5, j, h2);
                                    GNImageAligner.this.hessian.put(j, i5, h2);
                                }
                            }
                            double g = 0.0d;
                            for (int k2 = 0; k2 < GNImageAligner.this.n; k2++) {
                                g -= GNImageAligner.this.subspaceJacobian[i5][k2] * GNImageAligner.this.subspaceResidual[k2];
                            }
                            GNImageAligner.this.gradient.put(i5, GNImageAligner.this.gradient.get(i5) + (K * g));
                        }
                    }
                }
            });
        }
        int rows = this.hessian.rows();
        int cols = this.hessian.cols();
        for (int i5 = 0; i5 < rows; i5++) {
            for (int j = 0; j < cols; j++) {
                double h = this.hessian.get(i5, j);
                double g = 0.0d;
                if (this.settings.gammaTgamma != null && i5 < this.settings.gammaTgamma.rows() && j < this.settings.gammaTgamma.cols()) {
                    g = this.settings.gammaTgamma.get(i5, j);
                }
                double a2 = 0.0d;
                if (i5 == j && i5 < this.n) {
                    a2 = this.settings.alphaTikhonov * this.settings.alphaTikhonov;
                }
                this.hessian.put(i5, j, h + g + a2);
            }
        }
    }

    protected void doRoi() {
        this.transformer.transform(this.srcRoiPts, this.dstRoiPts, this.parameters, false);
        double[] pts = this.dstRoiPts.get();
        for (int i = 0; i < pts.length; i++) {
            int i2 = i;
            pts[i2] = pts[i2] / ((double) (1 << this.pyramidLevel));
        }
        this.roi.x(0).y(0).width(this.mask[this.pyramidLevel].width()).height(this.mask[this.pyramidLevel].height());
        JavaCV.boundingRect(pts, this.roi, 3, 3, 16, 1);
        opencv_core.cvSetZero(this.mask[this.pyramidLevel]);
        this.dstRoiPtsArray.put((byte) 16, pts);
        opencv_imgproc.cvFillConvexPoly(this.mask[this.pyramidLevel], this.dstRoiPtsArray, 4, CvScalar.WHITE, 8, 16);
    }

    protected void doResidual() {
        this.parameters.getConstraintError();
        ImageTransformer.Data d = this.residualTransformerData[0];
        d.srcImg = this.template[this.pyramidLevel];
        d.subImg = this.target[this.pyramidLevel];
        d.srcDotImg = null;
        d.transImg = this.transformed[this.pyramidLevel];
        d.dstImg = this.residual[this.pyramidLevel];
        d.mask = this.mask[this.pyramidLevel];
        d.zeroThreshold = this.settings.thresholdsZero[Math.min(this.settings.thresholdsZero.length - 1, this.pyramidLevel)];
        d.outlierThreshold = this.settings.thresholdsOutlier[Math.min(this.settings.thresholdsOutlier.length - 1, this.pyramidLevel)];
        if (this.settings.thresholdsMulRMSE) {
            d.zeroThreshold *= this.RMSE;
            d.outlierThreshold *= this.RMSE;
        }
        d.pyramidLevel = this.pyramidLevel;
        this.transformer.transform(this.residualTransformerData, this.roi, this.parametersArray, (boolean[]) null);
        double dstDstDot = this.residualTransformerData[0].dstDstDot.get(0);
        int dstCount = this.residualTransformerData[0].dstCount;
        this.RMSE = dstCount < this.n ? Double.NaN : Math.sqrt(dstDstDot / ((double) dstCount));
        this.residualUpdateNeeded = false;
    }
}
