package org.bytedeco.javacv;

import java.io.File;
import java.nio.FloatBuffer;
import java.util.Arrays;
import okhttp3.HttpUrl;
import org.bytedeco.opencv.global.opencv_calib3d;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.FileNode;
import org.bytedeco.opencv.opencv_core.FileStorage;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Rect;
import org.bytedeco.opencv.opencv_core.Size;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveDevice.class */
public class ProjectiveDevice {
    private Settings settings;
    public int imageWidth;
    public int imageHeight;
    public CvMat cameraMatrix;
    public CvMat distortionCoeffs;
    public CvMat extrParams;
    public CvMat reprojErrs;
    public double avgReprojErr;
    public double maxReprojErr;
    public CvMat R;
    public CvMat T;
    public CvMat E;
    public CvMat F;
    public double avgEpipolarErr;
    public double maxEpipolarErr;
    public String colorOrder;
    public CvMat colorMixingMatrix;
    public CvMat additiveLight;
    public double avgColorErr;
    public double colorR2;
    private boolean fixedPointMaps;
    private int mapsPyramidLevel;
    private IplImage[] undistortMaps1;
    private IplImage[] undistortMaps2;
    private IplImage[] distortMaps1;
    private IplImage[] distortMaps2;
    private IplImage tempImage;
    private static ThreadLocal<CvMat> temp3x3;
    private static ThreadLocal<CvMat> B4x3;
    private static ThreadLocal<CvMat> a4x1;
    private static ThreadLocal<CvMat> t3x1;
    private static ThreadLocal<CvMat> relativeR3x3;
    private static ThreadLocal<CvMat> relativeT3x1;
    private static ThreadLocal<CvMat> R13x3;
    private static ThreadLocal<CvMat> P13x4;
    private static ThreadLocal<CvMat> R23x3;
    private static ThreadLocal<CvMat> P23x4;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ProjectiveDevice.class.desiredAssertionStatus();
        temp3x3 = CvMat.createThreadLocal(3, 3);
        B4x3 = CvMat.createThreadLocal(4, 3);
        a4x1 = CvMat.createThreadLocal(4, 1);
        t3x1 = CvMat.createThreadLocal(3, 1);
        relativeR3x3 = CvMat.createThreadLocal(3, 3);
        relativeT3x1 = CvMat.createThreadLocal(3, 1);
        R13x3 = CvMat.createThreadLocal(3, 3);
        P13x4 = CvMat.createThreadLocal(3, 4);
        R23x3 = CvMat.createThreadLocal(3, 3);
        P23x4 = CvMat.createThreadLocal(3, 4);
    }

    public ProjectiveDevice(String name) {
        this.imageWidth = 0;
        this.imageHeight = 0;
        this.cameraMatrix = null;
        this.distortionCoeffs = null;
        this.extrParams = null;
        this.reprojErrs = null;
        this.R = null;
        this.T = null;
        this.E = null;
        this.F = null;
        this.colorOrder = "BGR";
        this.colorMixingMatrix = null;
        this.additiveLight = null;
        this.colorR2 = 1.0d;
        this.fixedPointMaps = false;
        this.mapsPyramidLevel = 0;
        this.undistortMaps1 = new IplImage[]{null};
        this.undistortMaps2 = new IplImage[]{null};
        this.distortMaps1 = new IplImage[]{null};
        this.distortMaps2 = new IplImage[]{null};
        this.tempImage = null;
        Settings s = new Settings();
        s.name = name;
        setSettings(s);
    }

    public ProjectiveDevice(String name, File file) throws Exception {
        this(name);
        readParameters(file);
    }

    public ProjectiveDevice(String name, String filename) throws Exception {
        this(name);
        readParameters(filename);
    }

    public ProjectiveDevice(String name, FileStorage fs) throws Exception {
        this(name);
        readParameters(fs);
    }

    public ProjectiveDevice(Settings settings) throws Exception {
        this.imageWidth = 0;
        this.imageHeight = 0;
        this.cameraMatrix = null;
        this.distortionCoeffs = null;
        this.extrParams = null;
        this.reprojErrs = null;
        this.R = null;
        this.T = null;
        this.E = null;
        this.F = null;
        this.colorOrder = "BGR";
        this.colorMixingMatrix = null;
        this.additiveLight = null;
        this.colorR2 = 1.0d;
        this.fixedPointMaps = false;
        this.mapsPyramidLevel = 0;
        this.undistortMaps1 = new IplImage[]{null};
        this.undistortMaps2 = new IplImage[]{null};
        this.distortMaps1 = new IplImage[]{null};
        this.distortMaps2 = new IplImage[]{null};
        this.tempImage = null;
        setSettings(settings);
        if (settings instanceof CalibratedSettings) {
            readParameters(((CalibratedSettings) settings).parametersFile);
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveDevice$Settings.class */
    public static class Settings extends BaseChildSettings {
        String name;
        double responseGamma;

        public Settings() {
            this.name = HttpUrl.FRAGMENT_ENCODE_SET;
            this.responseGamma = 0.0d;
        }

        public Settings(Settings settings) {
            this.name = HttpUrl.FRAGMENT_ENCODE_SET;
            this.responseGamma = 0.0d;
            this.name = settings.name;
            this.responseGamma = settings.responseGamma;
        }

        @Override // org.bytedeco.javacv.BaseChildSettings, org.bytedeco.javacv.CameraDevice.Settings
        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            String str = this.name;
            this.name = name;
            firePropertyChange("name", str, name);
        }

        public double getResponseGamma() {
            return this.responseGamma;
        }

        public void setResponseGamma(double responseGamma) {
            this.responseGamma = responseGamma;
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveDevice$CalibrationSettings.class */
    public static class CalibrationSettings extends Settings {
        double initAspectRatio;
        int flags;

        public CalibrationSettings() {
            this.initAspectRatio = 1.0d;
            this.flags = 14720;
        }

        public CalibrationSettings(CalibrationSettings settings) {
            super(settings);
            this.initAspectRatio = 1.0d;
            this.flags = 14720;
            this.initAspectRatio = settings.initAspectRatio;
            this.flags = settings.flags;
        }

        public double getInitAspectRatio() {
            return this.initAspectRatio;
        }

        public void setInitAspectRatio(double initAspectRatio) {
            this.initAspectRatio = initAspectRatio;
        }

        public boolean isUseIntrinsicGuess() {
            return (this.flags & 1) != 0;
        }

        public void setUseIntrinsicGuess(boolean useIntrinsicGuess) {
            if (useIntrinsicGuess) {
                this.flags |= 1;
            } else {
                this.flags &= -2;
            }
        }

        public boolean isFixAspectRatio() {
            return (this.flags & 2) != 0;
        }

        public void setFixAspectRatio(boolean fixAspectRatio) {
            if (fixAspectRatio) {
                this.flags |= 2;
            } else {
                this.flags &= -3;
            }
        }

        public boolean isFixPrincipalPoint() {
            return (this.flags & 4) != 0;
        }

        public void setFixPrincipalPoint(boolean fixPrincipalPoint) {
            if (fixPrincipalPoint) {
                this.flags |= 4;
            } else {
                this.flags &= -5;
            }
        }

        public boolean isZeroTangentDist() {
            return (this.flags & 8) != 0;
        }

        public void setZeroTangentDist(boolean zeroTangentDist) {
            if (zeroTangentDist) {
                this.flags |= 8;
            } else {
                this.flags &= -9;
            }
        }

        public boolean isFixFocalLength() {
            return (this.flags & 16) != 0;
        }

        public void setFixFocalLength(boolean fixFocalLength) {
            if (fixFocalLength) {
                this.flags |= 16;
            } else {
                this.flags &= -17;
            }
        }

        public boolean isFixK1() {
            return (this.flags & 32) != 0;
        }

        public void setFixK1(boolean fixK1) {
            if (fixK1) {
                this.flags |= 32;
            } else {
                this.flags &= -33;
            }
        }

        public boolean isFixK2() {
            return (this.flags & 64) != 0;
        }

        public void setFixK2(boolean fixK2) {
            if (fixK2) {
                this.flags |= 64;
            } else {
                this.flags &= -65;
            }
        }

        public boolean isFixK3() {
            return (this.flags & 128) != 0;
        }

        public void setFixK3(boolean fixK3) {
            if (fixK3) {
                this.flags |= 128;
            } else {
                this.flags &= -129;
            }
        }

        public boolean isFixK4() {
            return (this.flags & 2048) != 0;
        }

        public void setFixK4(boolean fixK4) {
            if (fixK4) {
                this.flags |= 2048;
            } else {
                this.flags &= -2049;
            }
        }

        public boolean isFixK5() {
            return (this.flags & 4096) != 0;
        }

        public void setFixK5(boolean fixK5) {
            if (fixK5) {
                this.flags |= 4096;
            } else {
                this.flags &= -4097;
            }
        }

        public boolean isFixK6() {
            return (this.flags & 8192) != 0;
        }

        public void setFixK6(boolean fixK6) {
            if (fixK6) {
                this.flags |= 8192;
            } else {
                this.flags &= -8193;
            }
        }

        public boolean isRationalModel() {
            return (this.flags & 16384) != 0;
        }

        public void setRationalModel(boolean rationalModel) {
            if (rationalModel) {
                this.flags |= 16384;
            } else {
                this.flags &= -16385;
            }
        }

        public boolean isStereoFixIntrinsic() {
            return (this.flags & 256) != 0;
        }

        public void setStereoFixIntrinsic(boolean stereoFixIntrinsic) {
            if (stereoFixIntrinsic) {
                this.flags |= 256;
            } else {
                this.flags &= -257;
            }
        }

        public boolean isStereoSameFocalLength() {
            return (this.flags & 512) != 0;
        }

        public void setStereoSameFocalLength(boolean stereoSameFocalLength) {
            if (stereoSameFocalLength) {
                this.flags |= 512;
            } else {
                this.flags &= -513;
            }
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveDevice$CalibratedSettings.class */
    public static class CalibratedSettings extends Settings {
        File parametersFile;

        public CalibratedSettings() {
            this.parametersFile = new File("calibration.yaml");
        }

        public CalibratedSettings(CalibratedSettings settings) {
            super(settings);
            this.parametersFile = new File("calibration.yaml");
            this.parametersFile = settings.parametersFile;
        }

        public File getParametersFile() {
            return this.parametersFile;
        }

        public void setParametersFile(File parametersFile) {
            this.parametersFile = parametersFile;
        }

        public String getParametersFilename() {
            return this.parametersFile == null ? HttpUrl.FRAGMENT_ENCODE_SET : this.parametersFile.getPath();
        }

        public void setParametersFilename(String parametersFilename) {
            this.parametersFile = (parametersFilename == null || parametersFilename.length() == 0) ? null : new File(parametersFilename);
        }
    }

    public Settings getSettings() {
        return this.settings;
    }

    public void setSettings(Settings settings) {
        this.settings = settings;
    }

    public void rescale(int imageWidth, int imageHeight) {
        if ((imageWidth != this.imageWidth || imageHeight != this.imageHeight) && this.cameraMatrix != null) {
            double sx = ((double) imageWidth) / ((double) this.imageWidth);
            double sy = ((double) imageHeight) / ((double) this.imageHeight);
            this.cameraMatrix.put(0, sx * this.cameraMatrix.get(0));
            this.cameraMatrix.put(1, sx * this.cameraMatrix.get(1));
            this.cameraMatrix.put(2, sx * this.cameraMatrix.get(2));
            this.cameraMatrix.put(3, sy * this.cameraMatrix.get(3));
            this.cameraMatrix.put(4, sy * this.cameraMatrix.get(4));
            this.cameraMatrix.put(5, sy * this.cameraMatrix.get(5));
            this.imageWidth = imageWidth;
            this.imageHeight = imageHeight;
            int p = this.mapsPyramidLevel;
            IplImage[] iplImageArr = this.undistortMaps1;
            IplImage[] iplImageArr2 = this.undistortMaps2;
            IplImage[] iplImageArr3 = this.distortMaps1;
            this.distortMaps2[p] = null;
            iplImageArr3[p] = null;
            iplImageArr2[p] = null;
            iplImageArr[p] = null;
        }
    }

    public int[] getRGBColorOrder() {
        int[] order = new int[3];
        for (int i = 0; i < 3; i++) {
            switch (Character.toUpperCase(this.colorOrder.charAt(i))) {
                case 'B':
                    order[i] = 2;
                    break;
                case 'G':
                    order[i] = 1;
                    break;
                case 'R':
                    order[i] = 0;
                    break;
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    break;
                    break;
            }
        }
        return order;
    }

    public static double[] undistort(double[] xd, double[] k) {
        double k1 = k[0];
        double k2 = k[1];
        double k3 = k.length > 4 ? k[4] : 0.0d;
        double d = k.length > 5 ? k[5] : 0.0d;
        double d2 = k.length > 6 ? k[6] : 0.0d;
        double d3 = k.length > 7 ? k[7] : 0.0d;
        double p1 = k[2];
        double p2 = k[3];
        double[] xu = (double[]) xd.clone();
        for (int i = 0; i < xd.length / 2; i++) {
            double x = xu[i * 2];
            double y = xu[(i * 2) + 1];
            double xo = xd[i * 2];
            double yo = xd[(i * 2) + 1];
            for (int j = 0; j < 20; j++) {
                double r_2 = (x * x) + (y * y);
                double k_radial = 1.0d + (k1 * r_2) + (k2 * r_2 * r_2) + (k3 * r_2 * r_2 * r_2);
                double delta_x = (2.0d * p1 * x * y) + (p2 * (r_2 + (2.0d * x * x)));
                double delta_y = (p1 * (r_2 + (2.0d * y * y))) + (2.0d * p2 * x * y);
                x = (xo - delta_x) / k_radial;
                y = (yo - delta_y) / k_radial;
            }
            xu[i * 2] = x;
            xu[(i * 2) + 1] = y;
        }
        return xu;
    }

    public double[] undistort(double... x) {
        double[] xn = normalize(x, this.cameraMatrix);
        double[] xu = undistort(xn, this.distortionCoeffs.get());
        return unnormalize(xu, this.cameraMatrix);
    }

    public static double[] distort(double[] xu, double[] k) {
        double k1 = k[0];
        double k2 = k[1];
        double k3 = k.length > 4 ? k[4] : 0.0d;
        double d = k.length > 5 ? k[5] : 0.0d;
        double d2 = k.length > 6 ? k[6] : 0.0d;
        double d3 = k.length > 7 ? k[7] : 0.0d;
        double p1 = k[2];
        double p2 = k[3];
        double[] xd = (double[]) xu.clone();
        for (int i = 0; i < xu.length / 2; i++) {
            double x = xu[i * 2];
            double y = xu[(i * 2) + 1];
            double r_2 = (x * x) + (y * y);
            double k_radial = 1.0d + (k1 * r_2) + (k2 * r_2 * r_2) + (k3 * r_2 * r_2 * r_2);
            double delta_x = (2.0d * p1 * x * y) + (p2 * (r_2 + (2.0d * x * x)));
            double delta_y = (p1 * (r_2 + (2.0d * y * y))) + (2.0d * p2 * x * y);
            xd[i * 2] = (x * k_radial) + delta_x;
            xd[(i * 2) + 1] = (y * k_radial) + delta_y;
        }
        return xd;
    }

    public double[] distort(double... x) {
        double[] xn = normalize(x, this.cameraMatrix);
        double[] xd = distort(xn, this.distortionCoeffs.get());
        return unnormalize(xd, this.cameraMatrix);
    }

    public static double[] normalize(double[] xu, CvMat K) {
        double[] xn = (double[]) xu.clone();
        double fx = K.get(0) / K.get(8);
        double fy = K.get(4) / K.get(8);
        double dx = K.get(2) / K.get(8);
        double dy = K.get(5) / K.get(8);
        double s = K.get(1) / K.get(8);
        for (int i = 0; i < xu.length / 2; i++) {
            xn[i * 2] = ((xu[i * 2] - dx) / fx) - ((s * (xu[(i * 2) + 1] + dy)) / (fx * fy));
            xn[(i * 2) + 1] = (xu[(i * 2) + 1] - dy) / fy;
        }
        return xn;
    }

    public static double[] unnormalize(double[] xn, CvMat K) {
        double[] xu = (double[]) xn.clone();
        double fx = K.get(0) / K.get(8);
        double fy = K.get(4) / K.get(8);
        double dx = K.get(2) / K.get(8);
        double dy = K.get(5) / K.get(8);
        double s = K.get(1) / K.get(8);
        for (int i = 0; i < xn.length / 2; i++) {
            xu[i * 2] = (fx * xn[i * 2]) + dx + (s * xn[(i * 2) + 1]);
            xu[(i * 2) + 1] = (fy * xn[(i * 2) + 1]) + dy;
        }
        return xu;
    }

    public boolean isFixedPointMaps() {
        return this.fixedPointMaps;
    }

    public void setFixedPointMaps(boolean fixedPointMaps) {
        if (this.fixedPointMaps != fixedPointMaps) {
            this.fixedPointMaps = fixedPointMaps;
            int p = this.mapsPyramidLevel;
            IplImage[] iplImageArr = this.undistortMaps1;
            IplImage[] iplImageArr2 = this.undistortMaps2;
            IplImage[] iplImageArr3 = this.distortMaps1;
            this.distortMaps2[p] = null;
            iplImageArr3[p] = null;
            iplImageArr2[p] = null;
            iplImageArr[p] = null;
        }
    }

    public int getMapsPyramidLevel() {
        return this.mapsPyramidLevel;
    }

    public void setMapsPyramidLevel(int mapsPyramidLevel) {
        if (this.mapsPyramidLevel != mapsPyramidLevel) {
            this.mapsPyramidLevel = mapsPyramidLevel;
            if (mapsPyramidLevel >= this.undistortMaps1.length || mapsPyramidLevel >= this.undistortMaps2.length || mapsPyramidLevel >= this.distortMaps1.length || mapsPyramidLevel >= this.distortMaps2.length) {
                this.undistortMaps1 = (IplImage[]) Arrays.copyOf(this.undistortMaps1, mapsPyramidLevel + 1);
                this.undistortMaps2 = (IplImage[]) Arrays.copyOf(this.undistortMaps2, mapsPyramidLevel + 1);
                this.distortMaps1 = (IplImage[]) Arrays.copyOf(this.distortMaps1, mapsPyramidLevel + 1);
                this.distortMaps2 = (IplImage[]) Arrays.copyOf(this.distortMaps2, mapsPyramidLevel + 1);
            }
        }
    }

    private void initUndistortMaps() {
        int p = this.mapsPyramidLevel;
        if (this.undistortMaps1[p] == null || this.undistortMaps2[p] == null) {
            if (this.fixedPointMaps) {
                this.undistortMaps1[p] = IplImage.create(this.imageWidth, this.imageHeight, -2147483632, 2);
                this.undistortMaps2[p] = IplImage.create(this.imageWidth, this.imageHeight, 16, 1);
            } else {
                this.undistortMaps1[p] = IplImage.create(this.imageWidth, this.imageHeight, 32, 1);
                this.undistortMaps2[p] = IplImage.create(this.imageWidth, this.imageHeight, 32, 1);
            }
            Mat A = opencv_core.cvarrToMat(this.cameraMatrix);
            Mat m1 = opencv_core.cvarrToMat(this.undistortMaps1[p]);
            Mat m2 = opencv_core.cvarrToMat(this.undistortMaps2[p]);
            opencv_calib3d.initUndistortRectifyMap(A, opencv_core.cvarrToMat(this.distortionCoeffs), new Mat(), A, m1.size(), m1.type(), m1, m2);
            if (this.mapsPyramidLevel > 0) {
                IplImage map1 = this.undistortMaps1[p];
                IplImage map2 = this.undistortMaps2[p];
                int w = this.imageWidth >> p;
                int h = this.imageHeight >> p;
                this.undistortMaps1[p] = IplImage.create(w, h, map1.depth(), map1.nChannels());
                this.undistortMaps2[p] = IplImage.create(w, h, map2.depth(), map2.nChannels());
                opencv_imgproc.cvResize(map1, this.undistortMaps1[p], 0);
                opencv_imgproc.cvResize(map2, this.undistortMaps2[p], 0);
            }
        }
    }

    public IplImage getUndistortMap1() {
        initUndistortMaps();
        return this.undistortMaps1[this.mapsPyramidLevel];
    }

    public IplImage getUndistortMap2() {
        initUndistortMaps();
        return this.undistortMaps2[this.mapsPyramidLevel];
    }

    public void undistort(IplImage src, IplImage dst) {
        if (src != null && dst != null) {
            initUndistortMaps();
            opencv_imgproc.cvRemap(src, dst, this.undistortMaps1[this.mapsPyramidLevel], this.undistortMaps2[this.mapsPyramidLevel], 9, CvScalar.ZERO);
        }
    }

    public IplImage undistort(IplImage image) {
        if (image != null) {
            initUndistortMaps();
            this.tempImage = IplImage.createIfNotCompatible(this.tempImage, image);
            opencv_core.cvResetImageROI(this.tempImage);
            opencv_imgproc.cvRemap(image, this.tempImage, this.undistortMaps1[this.mapsPyramidLevel], this.undistortMaps2[this.mapsPyramidLevel], 9, CvScalar.ZERO);
            return this.tempImage;
        }
        return null;
    }

    private void initDistortMaps() {
        int p = this.mapsPyramidLevel;
        if (this.distortMaps1[p] == null || this.distortMaps2[p] == null) {
            IplImage mapx = IplImage.create(this.imageWidth, this.imageHeight, 32, 1);
            IplImage mapy = IplImage.create(this.imageWidth, this.imageHeight, 32, 1);
            FloatBuffer bufx = mapx.getFloatBuffer();
            FloatBuffer bufy = mapy.getFloatBuffer();
            int width = mapx.width();
            int height = mapx.height();
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    double[] distxy = undistort(x, y);
                    bufx.put((float) distxy[0]);
                    bufy.put((float) distxy[1]);
                }
            }
            if (this.fixedPointMaps) {
                this.distortMaps1[p] = IplImage.create(this.imageWidth, this.imageHeight, -2147483632, 2);
                this.distortMaps2[p] = IplImage.create(this.imageWidth, this.imageHeight, 16, 1);
                opencv_imgproc.cvConvertMaps(mapx, mapy, this.distortMaps1[p], this.distortMaps2[p]);
                mapx.release();
                mapy.release();
            } else {
                this.distortMaps1[p] = mapx;
                this.distortMaps2[p] = mapy;
            }
            if (this.mapsPyramidLevel > 0) {
                IplImage map1 = this.distortMaps1[p];
                IplImage map2 = this.distortMaps2[p];
                int w = this.imageWidth >> p;
                int h = this.imageHeight >> p;
                this.distortMaps1[p] = IplImage.create(w, h, map1.depth(), map1.nChannels());
                this.distortMaps2[p] = IplImage.create(w, h, map2.depth(), map2.nChannels());
                opencv_imgproc.cvResize(map1, this.distortMaps1[p], 0);
                opencv_imgproc.cvResize(map2, this.distortMaps2[p], 0);
            }
        }
    }

    public IplImage getDistortMap1() {
        initDistortMaps();
        return this.distortMaps1[this.mapsPyramidLevel];
    }

    public IplImage getDistortMap2() {
        initDistortMaps();
        return this.distortMaps2[this.mapsPyramidLevel];
    }

    public void distort(IplImage src, IplImage dst) {
        if (src != null && dst != null) {
            initDistortMaps();
            opencv_imgproc.cvRemap(src, dst, this.distortMaps1[this.mapsPyramidLevel], this.distortMaps2[this.mapsPyramidLevel], 9, CvScalar.ZERO);
        }
    }

    public IplImage distort(IplImage image) {
        if (image != null) {
            initDistortMaps();
            this.tempImage = IplImage.createIfNotCompatible(this.tempImage, image);
            opencv_imgproc.cvRemap(image, this.tempImage, this.distortMaps1[this.mapsPyramidLevel], this.distortMaps2[this.mapsPyramidLevel], 9, CvScalar.ZERO);
            return this.tempImage;
        }
        return null;
    }

    public CvMat getBackProjectionMatrix(CvMat n, double d, CvMat B) {
        CvMat temp = temp3x3.get();
        temp.cols(1);
        temp.step(temp.step() / 3);
        B.rows(3);
        opencv_core.cvGEMM(this.R, this.T, -1.0d, (CvArr) null, 0.0d, temp, 1);
        opencv_core.cvGEMM(temp, n, 1.0d, (CvArr) null, 0.0d, B, 2);
        double a2 = opencv_core.cvDotProduct(n, temp) + d;
        B.put(0, B.get(0) - a2);
        B.put(4, B.get(4) - a2);
        B.put(8, B.get(8) - a2);
        B.rows(4);
        temp.cols(3);
        temp.step(temp.step() * 3);
        B.put(9, n.get());
        opencv_core.cvMatMul(this.cameraMatrix, this.R, temp);
        opencv_core.cvInvert(temp, temp, 0);
        opencv_core.cvMatMul(B, temp, B);
        opencv_core.cvConvertScale(B, B, 1.0d / B.get(11), 0.0d);
        return B;
    }

    public CvMat getFrontoParallelH(double[] roipts, CvMat n, CvMat H) {
        CvMat B = B4x3.get();
        CvMat a2 = a4x1.get();
        CvMat t = t3x1.get();
        double s = Math.signum(n.get(2));
        double[] dir = JavaCV.unitize((-s) * n.get(1), s * n.get(0));
        double theta = Math.acos((s * n.get(2)) / JavaCV.norm(n.get()));
        t.put(new double[]{theta * dir[0], theta * dir[1], 0.0d});
        opencv_calib3d.Rodrigues(opencv_core.cvarrToMat(t), opencv_core.cvarrToMat(H), (Mat) null);
        opencv_core.cvMatMul(this.R, H, H);
        double x = 0.0d;
        double y = 0.0d;
        if (roipts != null) {
            double x1 = roipts[0];
            double y1 = roipts[1];
            double x2 = roipts[4];
            double y2 = roipts[5];
            double x3 = roipts[2];
            double y3 = roipts[3];
            double x4 = roipts[6];
            double y4 = roipts[7];
            double u = (((x4 - x3) * (y1 - y3)) - ((y4 - y3) * (x1 - x3))) / (((y4 - y3) * (x2 - x1)) - ((x4 - x3) * (y2 - y1)));
            x = x1 + (u * (x2 - x1));
            y = y1 + (u * (y2 - y1));
        }
        getBackProjectionMatrix(n, -1.0d, B);
        t.put(new double[]{x, y, 1.0d});
        opencv_core.cvMatMul(B, t, a2);
        H.put(2, a2.get(0) / a2.get(3));
        H.put(5, a2.get(1) / a2.get(3));
        H.put(8, a2.get(2) / a2.get(3));
        return H;
    }

    public CvMat getRectifyingHomography(ProjectiveDevice peer, CvMat H) {
        CvMat relativeR = relativeR3x3.get();
        CvMat relativeT = relativeT3x1.get();
        opencv_core.cvGEMM(this.R, peer.R, 1.0d, (CvArr) null, 0.0d, relativeR, 2);
        opencv_core.cvGEMM(relativeR, peer.T, -1.0d, this.T, 1.0d, relativeT, 0);
        CvMat R1 = R13x3.get();
        CvMat P1 = P13x4.get();
        CvMat R2 = R23x3.get();
        CvMat P2 = P23x4.get();
        Size imageSize = new Size((peer.imageWidth + this.imageWidth) / 2, (peer.imageHeight + this.imageHeight) / 2);
        opencv_calib3d.stereoRectify(opencv_core.cvarrToMat(peer.cameraMatrix), opencv_core.cvarrToMat(peer.distortionCoeffs), opencv_core.cvarrToMat(this.cameraMatrix), opencv_core.cvarrToMat(this.distortionCoeffs), imageSize, opencv_core.cvarrToMat(relativeR), opencv_core.cvarrToMat(relativeT), opencv_core.cvarrToMat(R1), opencv_core.cvarrToMat(R2), opencv_core.cvarrToMat(P1), opencv_core.cvarrToMat(P2), new Mat(), 0, -1.0d, new Size(), (Rect) null, (Rect) null);
        opencv_core.cvMatMul(this.cameraMatrix, R2, R2);
        opencv_core.cvInvert(this.cameraMatrix, R1);
        opencv_core.cvMatMul(R2, R1, H);
        return H;
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectiveDevice$Exception.class */
    public static class Exception extends java.lang.Exception {
        public Exception(String message) {
            super(message);
        }

        public Exception(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static ProjectiveDevice[] read(String filename) throws Exception {
        FileStorage fs = new FileStorage(filename, 0);
        ProjectiveDevice[] cameraDevices = CameraDevice.read(fs);
        ProjectiveDevice[] projectorDevices = ProjectorDevice.read(fs);
        ProjectiveDevice[] devices = new ProjectiveDevice[cameraDevices.length + projectorDevices.length];
        int i = 0;
        for (ProjectiveDevice d : cameraDevices) {
            int i2 = i;
            i++;
            devices[i2] = d;
        }
        for (ProjectiveDevice d2 : projectorDevices) {
            int i3 = i;
            i++;
            devices[i3] = d2;
        }
        fs.release();
        return devices;
    }

    public static void write(String filename, ProjectiveDevice[]... devices) {
        int totalLength = 0;
        for (ProjectiveDevice[] projectiveDeviceArr : devices) {
            totalLength += projectiveDeviceArr.length;
        }
        ProjectiveDevice[] allDevices = new ProjectiveDevice[totalLength];
        int i = 0;
        for (ProjectiveDevice[] ds : devices) {
            for (ProjectiveDevice d : ds) {
                int i2 = i;
                i++;
                allDevices[i2] = d;
            }
        }
        write(filename, allDevices);
    }

    public static void write(String filename, ProjectiveDevice... devices) {
        FileStorage fs = new FileStorage(filename, 1);
        opencv_core.shiftLeft(opencv_core.shiftLeft(fs, "Cameras"), "[");
        for (ProjectiveDevice d : devices) {
            if (d instanceof CameraDevice) {
                opencv_core.write(fs, d.getSettings().getName());
            }
        }
        opencv_core.shiftLeft(fs, "]");
        opencv_core.shiftLeft(opencv_core.shiftLeft(fs, "Projectors"), "[");
        for (ProjectiveDevice d2 : devices) {
            if (d2 instanceof ProjectorDevice) {
                opencv_core.write(fs, d2.getSettings().getName());
            }
        }
        opencv_core.shiftLeft(fs, "]");
        for (ProjectiveDevice projectiveDevice : devices) {
            projectiveDevice.writeParameters(fs);
        }
        fs.release();
    }

    public void writeParameters(File file) {
        writeParameters(file.getAbsolutePath());
    }

    public void writeParameters(String filename) {
        FileStorage fs = new FileStorage(filename, 1);
        writeParameters(fs);
        fs.release();
    }

    public void writeParameters(FileStorage fs) {
        opencv_core.shiftLeft(opencv_core.shiftLeft(fs, getSettings().getName()), "{");
        opencv_core.write(fs, "imageWidth", this.imageWidth);
        opencv_core.write(fs, "imageHeight", this.imageHeight);
        opencv_core.write(fs, "responseGamma", getSettings().getResponseGamma());
        if (this.cameraMatrix != null) {
            opencv_core.write(fs, "cameraMatrix", opencv_core.cvarrToMat(this.cameraMatrix));
        }
        if (this.distortionCoeffs != null) {
            opencv_core.write(fs, "distortionCoeffs", opencv_core.cvarrToMat(this.distortionCoeffs));
        }
        if (this.extrParams != null) {
            opencv_core.write(fs, "extrParams", opencv_core.cvarrToMat(this.extrParams));
        }
        if (this.reprojErrs != null) {
            opencv_core.write(fs, "reprojErrs", opencv_core.cvarrToMat(this.reprojErrs));
        }
        opencv_core.write(fs, "avgReprojErr", this.avgReprojErr);
        opencv_core.write(fs, "maxReprojErr", this.maxReprojErr);
        if (this.R != null) {
            opencv_core.write(fs, "R", opencv_core.cvarrToMat(this.R));
        }
        if (this.T != null) {
            opencv_core.write(fs, "T", opencv_core.cvarrToMat(this.T));
        }
        if (this.E != null) {
            opencv_core.write(fs, "E", opencv_core.cvarrToMat(this.E));
        }
        if (this.F != null) {
            opencv_core.write(fs, "F", opencv_core.cvarrToMat(this.F));
        }
        opencv_core.write(fs, "avgEpipolarErr", this.avgEpipolarErr);
        opencv_core.write(fs, "maxEpipolarErr", this.maxEpipolarErr);
        opencv_core.write(fs, "colorOrder", this.colorOrder);
        if (this.colorMixingMatrix != null) {
            opencv_core.write(fs, "colorMixingMatrix", opencv_core.cvarrToMat(this.colorMixingMatrix));
        }
        if (this.additiveLight != null) {
            opencv_core.write(fs, "additiveLight", opencv_core.cvarrToMat(this.additiveLight));
        }
        opencv_core.write(fs, "avgColorErr", this.avgColorErr);
        opencv_core.write(fs, "colorR2", this.colorR2);
        opencv_core.shiftLeft(fs, "}");
    }

    public void readParameters(File file) throws Exception {
        readParameters(file.getAbsolutePath());
    }

    public void readParameters(String filename) throws Exception {
        FileStorage fs = new FileStorage(filename, 0);
        readParameters(fs);
        fs.release();
    }

    public void readParameters(FileStorage fs) throws Exception {
        if (fs == null) {
            throw new Exception("Error: FileStorage is null, cannot read parameters for device " + getSettings().getName() + ". Is the parametersFile correct?");
        }
        FileNode fn = fs.get(getSettings().getName());
        if (fn == null) {
            throw new Exception("Error: FileNode is null, cannot read parameters for device " + getSettings().getName() + ". Is the name correct?");
        }
        FileNode n = fn.get("imageWidth");
        if (n.isInt()) {
            this.imageWidth = n.asInt();
        }
        FileNode n2 = fn.get("imageHeight");
        if (n2.isInt()) {
            this.imageHeight = n2.asInt();
        }
        FileNode n3 = fn.get("gamma");
        if (n3.isReal()) {
            getSettings().setResponseGamma(n3.asDouble());
        }
        Mat m = new Mat();
        opencv_core.read(fn.get("cameraMatrix"), m);
        this.cameraMatrix = m.empty() ? null : opencv_core.cvMat(m).clone();
        opencv_core.read(fn.get("distortionCoeffs"), m);
        this.distortionCoeffs = m.empty() ? null : opencv_core.cvMat(m).clone();
        opencv_core.read(fn.get("extrParams"), m);
        this.extrParams = m.empty() ? null : opencv_core.cvMat(m).clone();
        opencv_core.read(fn.get("reprojErrs"), m);
        this.reprojErrs = m.empty() ? null : opencv_core.cvMat(m).clone();
        FileNode n4 = fn.get("avgReprojErr");
        if (n4.isReal()) {
            this.avgReprojErr = n4.asDouble();
        }
        FileNode n5 = fn.get("maxReprojErr");
        if (n5.isReal()) {
            this.maxReprojErr = n5.asDouble();
        }
        opencv_core.read(fn.get("R"), m);
        this.R = m.empty() ? null : opencv_core.cvMat(m).clone();
        opencv_core.read(fn.get("T"), m);
        this.T = m.empty() ? null : opencv_core.cvMat(m).clone();
        opencv_core.read(fn.get("E"), m);
        this.E = m.empty() ? null : opencv_core.cvMat(m).clone();
        opencv_core.read(fn.get("F"), m);
        this.F = m.empty() ? null : opencv_core.cvMat(m).clone();
        FileNode n6 = fn.get("avgEpipolarErr");
        if (n6.isReal()) {
            this.avgEpipolarErr = n6.asDouble();
        }
        FileNode n7 = fn.get("maxEpipolarErr");
        if (n7.isReal()) {
            this.maxEpipolarErr = n7.asDouble();
        }
        FileNode n8 = fn.get("colorOrder");
        if (n8.isString()) {
            this.colorOrder = n8.asBytePointer().getString();
        }
        opencv_core.read(fn.get("colorMixingMatrix"), m);
        this.colorMixingMatrix = m.empty() ? null : opencv_core.cvMat(m).clone();
        opencv_core.read(fn.get("additiveLight"), m);
        this.additiveLight = m.empty() ? null : opencv_core.cvMat(m).clone();
        FileNode n9 = fn.get("avgColorErr");
        if (n9.isReal()) {
            this.avgColorErr = n9.asDouble();
        }
        FileNode n10 = fn.get("colorR2");
        if (n10.isReal()) {
            this.colorR2 = n10.asDouble();
        }
    }

    public String toString() {
        String s = getSettings().getName() + " (" + this.imageWidth + " x " + this.imageHeight + ")\n";
        for (int i = 0; i < getSettings().getName().length(); i++) {
            s = s + "=";
        }
        return s + "\nIntrinsics\n----------\ncamera matrix = " + (this.cameraMatrix == null ? "null" : this.cameraMatrix.toString(16)) + "\ndistortion coefficients = " + ((Object) (this.distortionCoeffs == null ? "null" : this.distortionCoeffs)) + "\nreprojection RMS/max error (pixels) = " + ((float) this.avgReprojErr) + " / " + ((float) this.maxReprojErr) + "\n\nExtrinsics\n----------\nrotation = " + (this.R == null ? "null" : this.R.toString(11)) + "\ntranslation = " + (this.T == null ? "null" : this.T.toString(14)) + "\nepipolar RMS/max error (pixels) = " + ((float) this.avgEpipolarErr) + " / " + ((float) this.maxEpipolarErr) + "\n\nColor\n-----\norder = " + this.colorOrder + "\nmixing matrix = " + (this.colorMixingMatrix == null ? "null" : this.colorMixingMatrix.toString(16)) + "\nadditive light = " + (this.additiveLight == null ? "null" : this.additiveLight.toString(17)) + "\nnormalized RMSE (intensity) = " + ((float) this.avgColorErr) + "\nR^2 (intensity) = " + ((float) this.colorR2);
    }
}
