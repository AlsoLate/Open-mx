package org.bytedeco.javacv;

import java.awt.Dimension;
import java.awt.DisplayMode;
import java.beans.PropertyChangeListener;
import java.lang.reflect.InvocationTargetException;
import okhttp3.HttpUrl;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.opencv_core.CvArr;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.FileNode;
import org.bytedeco.opencv.opencv_core.FileNodeIterator;
import org.bytedeco.opencv.opencv_core.FileStorage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectorDevice.class */
public class ProjectorDevice extends ProjectiveDevice {
    private Settings settings;
    private static ThreadLocal<CvMat> B4x3 = CvMat.createThreadLocal(4, 3);
    private static ThreadLocal<CvMat> x23x1 = CvMat.createThreadLocal(3, 1);
    private static ThreadLocal<CvMat> x34x1 = CvMat.createThreadLocal(4, 1);

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectorDevice$Settings.class */
    public interface Settings {
        String getName();

        void setName(String str);

        double getResponseGamma();

        void setResponseGamma(double d);

        int getScreenNumber();

        void setScreenNumber(int i);

        long getLatency();

        void setLatency(long j);

        String getDescription();

        int getImageWidth();

        void setImageWidth(int i);

        int getImageHeight();

        void setImageHeight(int i);

        int getBitDepth();

        void setBitDepth(int i);

        int getRefreshRate();

        void setRefreshRate(int i);

        boolean isUseOpenGL();

        void setUseOpenGL(boolean z);

        void addPropertyChangeListener(PropertyChangeListener propertyChangeListener);

        void removePropertyChangeListener(PropertyChangeListener propertyChangeListener);
    }

    public ProjectorDevice(String name) {
        super(name);
    }

    public ProjectorDevice(String name, String filename) throws ProjectiveDevice.Exception {
        super(name, filename);
        this.settings.setImageWidth(this.imageWidth);
        this.settings.setImageHeight(this.imageHeight);
    }

    public ProjectorDevice(String name, FileStorage fs) throws ProjectiveDevice.Exception {
        super(name, fs);
        this.settings.setImageWidth(this.imageWidth);
        this.settings.setImageHeight(this.imageHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProjectorDevice(Settings settings) throws ProjectiveDevice.Exception {
        super((ProjectiveDevice.Settings) settings);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectorDevice$SettingsImplementation.class */
    public static class SettingsImplementation extends ProjectiveDevice.Settings implements Settings {
        int screenNumber;
        long latency;
        int imageWidth;
        int imageHeight;
        int bitDepth;
        int refreshRate;
        private boolean useOpenGL;

        public SettingsImplementation() {
            this.screenNumber = CanvasFrame.getScreenDevices().length > 1 ? 1 : 0;
            this.latency = 200L;
            this.imageWidth = 0;
            this.imageHeight = 0;
            this.bitDepth = 0;
            this.refreshRate = 0;
            this.useOpenGL = false;
            this.name = "Projector  0";
            setScreenNumber(this.screenNumber);
        }

        public SettingsImplementation(ProjectiveDevice.Settings settings) {
            super(settings);
            this.screenNumber = CanvasFrame.getScreenDevices().length > 1 ? 1 : 0;
            this.latency = 200L;
            this.imageWidth = 0;
            this.imageHeight = 0;
            this.bitDepth = 0;
            this.refreshRate = 0;
            this.useOpenGL = false;
            if (settings instanceof SettingsImplementation) {
                SettingsImplementation s = (SettingsImplementation) settings;
                this.screenNumber = s.screenNumber;
                this.latency = s.latency;
                this.imageWidth = s.imageWidth;
                this.imageHeight = s.imageHeight;
                this.bitDepth = s.bitDepth;
                this.refreshRate = s.refreshRate;
                this.useOpenGL = s.useOpenGL;
            }
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getScreenNumber() {
            return this.screenNumber;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setScreenNumber(int screenNumber) {
            DisplayMode d = CanvasFrame.getDisplayMode(screenNumber);
            String oldDescription = getDescription();
            Integer numValueOf = Integer.valueOf(this.screenNumber);
            this.screenNumber = screenNumber;
            firePropertyChange("screenNumber", numValueOf, Integer.valueOf(screenNumber));
            firePropertyChange("description", oldDescription, getDescription());
            Integer numValueOf2 = Integer.valueOf(this.imageWidth);
            int width = d == null ? 0 : d.getWidth();
            this.imageWidth = width;
            firePropertyChange("imageWidth", numValueOf2, Integer.valueOf(width));
            Integer numValueOf3 = Integer.valueOf(this.imageHeight);
            int height = d == null ? 0 : d.getHeight();
            this.imageHeight = height;
            firePropertyChange("imageHeight", numValueOf3, Integer.valueOf(height));
            Integer numValueOf4 = Integer.valueOf(this.bitDepth);
            int bitDepth = d == null ? 0 : d.getBitDepth();
            this.bitDepth = bitDepth;
            firePropertyChange("bitDepth", numValueOf4, Integer.valueOf(bitDepth));
            Integer numValueOf5 = Integer.valueOf(this.refreshRate);
            int refreshRate = d == null ? 0 : d.getRefreshRate();
            this.refreshRate = refreshRate;
            firePropertyChange("refreshRate", numValueOf5, Integer.valueOf(refreshRate));
            Double dValueOf = Double.valueOf(this.responseGamma);
            double gamma = CanvasFrame.getGamma(screenNumber);
            this.responseGamma = gamma;
            firePropertyChange("responseGamma", dValueOf, Double.valueOf(gamma));
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public long getLatency() {
            return this.latency;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setLatency(long latency) {
            this.latency = latency;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public String getDescription() {
            String[] descriptions = CanvasFrame.getScreenDescriptions();
            if (descriptions != null && this.screenNumber >= 0 && this.screenNumber < descriptions.length) {
                return descriptions[this.screenNumber];
            }
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getImageWidth() {
            return this.imageWidth;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setImageWidth(int imageWidth) {
            Integer numValueOf = Integer.valueOf(this.imageWidth);
            this.imageWidth = imageWidth;
            firePropertyChange("imageWidth", numValueOf, Integer.valueOf(imageWidth));
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getImageHeight() {
            return this.imageHeight;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setImageHeight(int imageHeight) {
            Integer numValueOf = Integer.valueOf(this.imageHeight);
            this.imageHeight = imageHeight;
            firePropertyChange("imageHeight", numValueOf, Integer.valueOf(imageHeight));
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getBitDepth() {
            return this.bitDepth;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setBitDepth(int bitDepth) {
            this.bitDepth = bitDepth;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getRefreshRate() {
            return this.refreshRate;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setRefreshRate(int refreshRate) {
            this.refreshRate = refreshRate;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public boolean isUseOpenGL() {
            return this.useOpenGL;
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setUseOpenGL(boolean useOpenGL) {
            this.useOpenGL = useOpenGL;
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectorDevice$CalibrationSettings.class */
    public static class CalibrationSettings extends ProjectiveDevice.CalibrationSettings implements Settings {
        SettingsImplementation si;
        double brightnessBackground;
        double brightnessForeground;

        public CalibrationSettings() {
            this.si = new SettingsImplementation() { // from class: org.bytedeco.javacv.ProjectorDevice.CalibrationSettings.1
                public void firePropertyChange(String propertyName, Object oldValue, Object newValue) {
                    CalibrationSettings.this.firePropertyChange(propertyName, oldValue, newValue);
                }
            };
            this.brightnessBackground = 0.0d;
            this.brightnessForeground = 1.0d;
        }

        public CalibrationSettings(ProjectiveDevice.CalibrationSettings settings) {
            super(settings);
            this.si = new SettingsImplementation() { // from class: org.bytedeco.javacv.ProjectorDevice.CalibrationSettings.1
                public void firePropertyChange(String propertyName, Object oldValue, Object newValue) {
                    CalibrationSettings.this.firePropertyChange(propertyName, oldValue, newValue);
                }
            };
            this.brightnessBackground = 0.0d;
            this.brightnessForeground = 1.0d;
            if (settings instanceof CalibrationSettings) {
                CalibrationSettings s = (CalibrationSettings) settings;
                this.si = new SettingsImplementation(s.si);
                this.brightnessBackground = s.brightnessBackground;
                this.brightnessForeground = s.brightnessForeground;
            }
        }

        @Override // org.bytedeco.javacv.ProjectiveDevice.Settings, org.bytedeco.javacv.BaseChildSettings, org.bytedeco.javacv.CameraDevice.Settings
        public String getName() {
            return this.si.getName();
        }

        @Override // org.bytedeco.javacv.ProjectiveDevice.Settings, org.bytedeco.javacv.CameraDevice.Settings
        public void setName(String name) {
            this.si.setName(name);
        }

        @Override // org.bytedeco.javacv.ProjectiveDevice.Settings, org.bytedeco.javacv.CameraDevice.Settings
        public double getResponseGamma() {
            return this.si.getResponseGamma();
        }

        @Override // org.bytedeco.javacv.ProjectiveDevice.Settings, org.bytedeco.javacv.CameraDevice.Settings
        public void setResponseGamma(double responseGamma) {
            this.si.setResponseGamma(responseGamma);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getScreenNumber() {
            return this.si.getScreenNumber();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setScreenNumber(int screenNumber) {
            this.si.setScreenNumber(screenNumber);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public long getLatency() {
            return this.si.getLatency();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setLatency(long latency) {
            this.si.setLatency(latency);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public String getDescription() {
            return this.si.getDescription();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getImageWidth() {
            return this.si.getImageWidth();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setImageWidth(int imageWidth) {
            this.si.setImageWidth(imageWidth);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getImageHeight() {
            return this.si.getImageHeight();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setImageHeight(int imageHeight) {
            this.si.setImageHeight(imageHeight);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getBitDepth() {
            return this.si.getBitDepth();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setBitDepth(int bitDepth) {
            this.si.setBitDepth(bitDepth);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getRefreshRate() {
            return this.si.getRefreshRate();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setRefreshRate(int refreshRate) {
            this.si.setRefreshRate(refreshRate);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public boolean isUseOpenGL() {
            return this.si.isUseOpenGL();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setUseOpenGL(boolean useOpenGL) {
            this.si.setUseOpenGL(useOpenGL);
        }

        public double getBrightnessBackground() {
            return this.brightnessBackground;
        }

        public void setBrightnessBackground(double brightnessBackground) {
            Double dValueOf = Double.valueOf(this.brightnessBackground);
            this.brightnessBackground = brightnessBackground;
            firePropertyChange("brightnessBackground", dValueOf, Double.valueOf(brightnessBackground));
        }

        public double getBrightnessForeground() {
            return this.brightnessForeground;
        }

        public void setBrightnessForeground(double brightnessForeground) {
            Double dValueOf = Double.valueOf(this.brightnessForeground);
            this.brightnessForeground = brightnessForeground;
            firePropertyChange("brightnessForeground", dValueOf, Double.valueOf(brightnessForeground));
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectorDevice$CalibratedSettings.class */
    public static class CalibratedSettings extends ProjectiveDevice.CalibratedSettings implements Settings {
        SettingsImplementation si;

        public CalibratedSettings() {
            this.si = new SettingsImplementation() { // from class: org.bytedeco.javacv.ProjectorDevice.CalibratedSettings.1
                public void firePropertyChange(String propertyName, Object oldValue, Object newValue) {
                    CalibratedSettings.this.firePropertyChange(propertyName, oldValue, newValue);
                }
            };
        }

        public CalibratedSettings(ProjectiveDevice.CalibratedSettings settings) {
            super(settings);
            this.si = new SettingsImplementation() { // from class: org.bytedeco.javacv.ProjectorDevice.CalibratedSettings.1
                public void firePropertyChange(String propertyName, Object oldValue, Object newValue) {
                    CalibratedSettings.this.firePropertyChange(propertyName, oldValue, newValue);
                }
            };
            if (settings instanceof CalibratedSettings) {
                this.si = new SettingsImplementation(((CalibratedSettings) settings).si);
            }
        }

        @Override // org.bytedeco.javacv.ProjectiveDevice.Settings, org.bytedeco.javacv.BaseChildSettings, org.bytedeco.javacv.CameraDevice.Settings
        public String getName() {
            return this.si.getName();
        }

        @Override // org.bytedeco.javacv.ProjectiveDevice.Settings, org.bytedeco.javacv.CameraDevice.Settings
        public void setName(String name) {
            this.si.setName(name);
        }

        @Override // org.bytedeco.javacv.ProjectiveDevice.Settings, org.bytedeco.javacv.CameraDevice.Settings
        public double getResponseGamma() {
            return this.si.getResponseGamma();
        }

        @Override // org.bytedeco.javacv.ProjectiveDevice.Settings, org.bytedeco.javacv.CameraDevice.Settings
        public void setResponseGamma(double responseGamma) {
            this.si.setResponseGamma(responseGamma);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getScreenNumber() {
            return this.si.getScreenNumber();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setScreenNumber(int screenNumber) {
            this.si.setScreenNumber(screenNumber);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public long getLatency() {
            return this.si.getLatency();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setLatency(long latency) {
            this.si.setLatency(latency);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public String getDescription() {
            return this.si.getDescription();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getImageWidth() {
            return this.si.getImageWidth();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setImageWidth(int imageWidth) {
            this.si.setImageWidth(imageWidth);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getImageHeight() {
            return this.si.getImageHeight();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setImageHeight(int imageHeight) {
            this.si.setImageHeight(imageHeight);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getBitDepth() {
            return this.si.getBitDepth();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setBitDepth(int bitDepth) {
            this.si.setBitDepth(bitDepth);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public int getRefreshRate() {
            return this.si.getRefreshRate();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setRefreshRate(int refreshRate) {
            this.si.setRefreshRate(refreshRate);
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public boolean isUseOpenGL() {
            return this.si.isUseOpenGL();
        }

        @Override // org.bytedeco.javacv.ProjectorDevice.Settings
        public void setUseOpenGL(boolean useOpenGL) {
            this.si.setUseOpenGL(useOpenGL);
        }
    }

    @Override // org.bytedeco.javacv.ProjectiveDevice
    public ProjectiveDevice.Settings getSettings() {
        return (ProjectiveDevice.Settings) this.settings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSettings(Settings settings) {
        setSettings((ProjectiveDevice.Settings) settings);
    }

    @Override // org.bytedeco.javacv.ProjectiveDevice
    public void setSettings(ProjectiveDevice.Settings settings) {
        super.setSettings(settings);
        if (settings instanceof ProjectiveDevice.CalibrationSettings) {
            this.settings = new CalibrationSettings((ProjectiveDevice.CalibrationSettings) settings);
        } else if (settings instanceof ProjectiveDevice.CalibratedSettings) {
            this.settings = new CalibratedSettings((ProjectiveDevice.CalibratedSettings) settings);
        } else {
            this.settings = new SettingsImplementation(settings);
        }
        if (this.settings.getName() == null || this.settings.getName().length() == 0) {
            this.settings.setName("Projector " + String.format("%2d", Integer.valueOf(this.settings.getScreenNumber())));
        }
    }

    public CanvasFrame createCanvasFrame() throws CanvasFrame.Exception {
        if (this.settings.getScreenNumber() < 0) {
            return null;
        }
        DisplayMode d = new DisplayMode(this.settings.getImageWidth(), this.settings.getImageHeight(), this.settings.getBitDepth(), this.settings.getRefreshRate());
        CanvasFrame c = null;
        Throwable cause = null;
        try {
            c = (CanvasFrame) Class.forName(CanvasFrame.class.getPackage().getName() + (this.settings.isUseOpenGL() ? ".GLCanvasFrame" : ".CanvasFrame")).asSubclass(CanvasFrame.class).getConstructor(String.class, Integer.TYPE, DisplayMode.class, Double.TYPE).newInstance(this.settings.getName(), Integer.valueOf(this.settings.getScreenNumber()), d, Double.valueOf(this.settings.getResponseGamma()));
        } catch (ClassNotFoundException ex) {
            cause = ex;
        } catch (IllegalAccessException ex2) {
            cause = ex2;
        } catch (IllegalArgumentException ex3) {
            cause = ex3;
        } catch (InstantiationException ex4) {
            cause = ex4;
        } catch (NoSuchMethodException ex5) {
            cause = ex5;
        } catch (InvocationTargetException ex6) {
            cause = ex6.getCause();
        }
        if (cause != null) {
            if (cause instanceof CanvasFrame.Exception) {
                throw ((CanvasFrame.Exception) cause);
            }
            throw new CanvasFrame.Exception("Failed to create CanvasFrame", cause);
        }
        c.setLatency(this.settings.getLatency());
        Dimension size = c.getCanvasSize();
        if (size.width != this.imageWidth || size.height != this.imageHeight) {
            rescale(size.width, size.height);
        }
        return c;
    }

    public double getAttenuation(double x, double y, CvMat n, double d) {
        CvMat B = B4x3.get();
        CvMat x2 = x23x1.get();
        CvMat x3 = x34x1.get();
        getBackProjectionMatrix(n, d, B);
        x2.put(new double[]{x, y, 1.0d});
        opencv_core.cvMatMul(B, x2, x3);
        opencv_core.cvGEMM(this.R, this.T, -1.0d, (CvArr) null, 0.0d, x2, 1);
        x3.rows(3);
        opencv_core.cvAddWeighted(x3, 1.0d / x3.get(3), x2, -1.0d, 0.0d, x2);
        double distance2 = opencv_core.cvDotProduct(x2, x2);
        double distance = Math.sqrt(distance2);
        double cosangle = ((-Math.signum(d)) * opencv_core.cvDotProduct(x2, n)) / (distance * Math.sqrt(opencv_core.cvDotProduct(n, n)));
        double attenuation = cosangle / distance2;
        x3.rows(4);
        return attenuation;
    }

    public static ProjectorDevice[] read(String filename) throws ProjectiveDevice.Exception {
        FileStorage fs = new FileStorage(filename, 0);
        ProjectorDevice[] devices = read(fs);
        fs.release();
        return devices;
    }

    public static ProjectorDevice[] read(FileStorage fs) throws ProjectiveDevice.Exception {
        FileNode node = fs.get("Projectors");
        FileNodeIterator seq = node.begin();
        int count = (int) seq.remaining();
        ProjectorDevice[] devices = new ProjectorDevice[count];
        int i = 0;
        while (i < count) {
            FileNode n = seq.multiply();
            if (!n.empty()) {
                String name = n.asBytePointer().getString();
                devices[i] = new ProjectorDevice(name, fs);
            }
            i++;
            seq.increment();
        }
        return devices;
    }
}
