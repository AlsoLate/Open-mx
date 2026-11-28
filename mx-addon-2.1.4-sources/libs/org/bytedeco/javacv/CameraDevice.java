package org.bytedeco.javacv;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyVetoException;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import okhttp3.HttpUrl;
import org.bytedeco.opencv.opencv_core.FileNode;
import org.bytedeco.opencv.opencv_core.FileNodeIterator;
import org.bytedeco.opencv.opencv_core.FileStorage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CameraDevice.class */
public class CameraDevice extends ProjectiveDevice {
    private Settings settings;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CameraDevice$Settings.class */
    public interface Settings {
        String getName();

        void setName(String str);

        double getResponseGamma();

        void setResponseGamma(double d);

        Integer getDeviceNumber();

        void setDeviceNumber(Integer num) throws PropertyVetoException;

        File getDeviceFile();

        void setDeviceFile(File file) throws PropertyVetoException;

        String getDeviceFilename();

        void setDeviceFilename(String str) throws PropertyVetoException;

        String getDevicePath();

        void setDevicePath(String str) throws PropertyVetoException;

        Class<? extends FrameGrabber> getFrameGrabber();

        void setFrameGrabber(Class<? extends FrameGrabber> cls);

        String getDescription();

        String getFormat();

        void setFormat(String str);

        int getImageWidth();

        void setImageWidth(int i);

        int getImageHeight();

        void setImageHeight(int i);

        double getFrameRate();

        void setFrameRate(double d);

        boolean isTriggerMode();

        void setTriggerMode(boolean z);

        int getBitsPerPixel();

        void setBitsPerPixel(int i);

        FrameGrabber.ImageMode getImageMode();

        void setImageMode(FrameGrabber.ImageMode imageMode);

        int getTimeout();

        void setTimeout(int i);

        int getNumBuffers();

        void setNumBuffers(int i);

        boolean isDeinterlace();

        void setDeinterlace(boolean z);

        void addPropertyChangeListener(PropertyChangeListener propertyChangeListener);

        void removePropertyChangeListener(PropertyChangeListener propertyChangeListener);
    }

    public CameraDevice(String name) {
        super(name);
    }

    public CameraDevice(String name, String filename) throws ProjectiveDevice.Exception {
        super(name, filename);
        this.settings.setImageWidth(this.imageWidth);
        this.settings.setImageHeight(this.imageHeight);
    }

    public CameraDevice(String name, FileStorage fs) throws ProjectiveDevice.Exception {
        super(name, fs);
        this.settings.setImageWidth(this.imageWidth);
        this.settings.setImageHeight(this.imageHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CameraDevice(Settings settings) throws ProjectiveDevice.Exception {
        super((ProjectiveDevice.Settings) settings);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CameraDevice$SettingsImplementation.class */
    public static class SettingsImplementation extends ProjectiveDevice.Settings implements Settings {
        Integer deviceNumber;
        File deviceFile;
        String devicePath;
        Class<? extends FrameGrabber> frameGrabber;
        String format;
        int imageWidth;
        int imageHeight;
        double frameRate;
        boolean triggerMode;
        int bpp;
        FrameGrabber.ImageMode imageMode;
        int timeout;
        int numBuffers;
        boolean deinterlace;

        public SettingsImplementation() {
            this.deviceNumber = null;
            this.deviceFile = null;
            this.devicePath = null;
            this.frameGrabber = null;
            this.format = HttpUrl.FRAGMENT_ENCODE_SET;
            this.imageWidth = 0;
            this.imageHeight = 0;
            this.frameRate = 0.0d;
            this.triggerMode = false;
            this.bpp = 0;
            this.imageMode = FrameGrabber.ImageMode.COLOR;
            this.timeout = 10000;
            this.numBuffers = 4;
            this.deinterlace = false;
            this.name = "Camera  0";
        }

        public SettingsImplementation(ProjectiveDevice.Settings settings) {
            super(settings);
            this.deviceNumber = null;
            this.deviceFile = null;
            this.devicePath = null;
            this.frameGrabber = null;
            this.format = HttpUrl.FRAGMENT_ENCODE_SET;
            this.imageWidth = 0;
            this.imageHeight = 0;
            this.frameRate = 0.0d;
            this.triggerMode = false;
            this.bpp = 0;
            this.imageMode = FrameGrabber.ImageMode.COLOR;
            this.timeout = 10000;
            this.numBuffers = 4;
            this.deinterlace = false;
            if (settings instanceof SettingsImplementation) {
                SettingsImplementation s = (SettingsImplementation) settings;
                this.deviceNumber = s.deviceNumber;
                this.deviceFile = s.deviceFile;
                this.devicePath = s.devicePath;
                this.frameGrabber = s.frameGrabber;
                this.format = s.format;
                this.imageWidth = s.imageWidth;
                this.imageHeight = s.imageHeight;
                this.frameRate = s.frameRate;
                this.triggerMode = s.triggerMode;
                this.bpp = s.bpp;
                this.imageMode = s.imageMode;
                this.timeout = s.timeout;
                this.numBuffers = s.numBuffers;
                this.deinterlace = s.deinterlace;
            }
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public Integer getDeviceNumber() {
            return this.deviceNumber;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceNumber(Integer deviceNumber) throws PropertyVetoException {
            if (deviceNumber != null) {
                try {
                    if (this.frameGrabber != null) {
                        try {
                            this.frameGrabber.getConstructor(Integer.TYPE);
                        } catch (NoSuchMethodException e) {
                            this.frameGrabber.getConstructor(Integer.class);
                        }
                    }
                    setDevicePath(null);
                    setDeviceFile(null);
                } catch (NoSuchMethodException e2) {
                    String str = this.frameGrabber.getSimpleName() + " does not accept a deviceNumber.";
                    Integer num = this.deviceNumber;
                    this.deviceNumber = null;
                    throw new BaseChildSettings.PropertyVetoExceptionThatNetBeansLikes(str, new PropertyChangeEvent(this, "deviceNumber", num, null));
                }
            }
            String oldDescription = getDescription();
            Integer num2 = this.deviceNumber;
            this.deviceNumber = deviceNumber;
            firePropertyChange("deviceNumber", num2, deviceNumber);
            firePropertyChange("description", oldDescription, getDescription());
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public File getDeviceFile() {
            return this.deviceFile;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceFile(File deviceFile) throws PropertyVetoException {
            if (deviceFile != null) {
                try {
                    if (this.frameGrabber != null) {
                        this.frameGrabber.getConstructor(File.class);
                    }
                    setDeviceNumber(null);
                    setDevicePath(null);
                } catch (NoSuchMethodException e) {
                    String str = this.frameGrabber.getSimpleName() + " does not accept a deviceFile.";
                    File file = this.deviceFile;
                    this.deviceFile = null;
                    throw new BaseChildSettings.PropertyVetoExceptionThatNetBeansLikes(str, new PropertyChangeEvent(this, "deviceFile", file, null));
                }
            }
            String oldDescription = getDescription();
            File file2 = this.deviceFile;
            this.deviceFile = deviceFile;
            firePropertyChange("deviceFile", file2, deviceFile);
            firePropertyChange("description", oldDescription, getDescription());
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDeviceFilename() {
            return getDeviceFile() == null ? HttpUrl.FRAGMENT_ENCODE_SET : getDeviceFile().getPath();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceFilename(String deviceFilename) throws PropertyVetoException {
            setDeviceFile((deviceFilename == null || deviceFilename.length() == 0) ? null : new File(deviceFilename));
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDevicePath() {
            return this.devicePath;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDevicePath(String devicePath) throws PropertyVetoException {
            if (devicePath != null) {
                try {
                    if (this.frameGrabber != null) {
                        this.frameGrabber.getConstructor(String.class);
                    }
                    setDeviceNumber(null);
                    setDeviceFile(null);
                } catch (NoSuchMethodException e) {
                    String str = this.frameGrabber.getSimpleName() + " does not accept a devicePath.";
                    String str2 = this.devicePath;
                    this.devicePath = null;
                    throw new BaseChildSettings.PropertyVetoExceptionThatNetBeansLikes(str, new PropertyChangeEvent(this, "devicePath", str2, null));
                }
            }
            String oldDescription = getDescription();
            String str3 = this.devicePath;
            this.devicePath = devicePath;
            firePropertyChange("devicePath", str3, devicePath);
            firePropertyChange("description", oldDescription, getDescription());
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public Class<? extends FrameGrabber> getFrameGrabber() {
            return this.frameGrabber;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFrameGrabber(Class<? extends FrameGrabber> frameGrabber) {
            String oldDescription = getDescription();
            Class<? extends FrameGrabber> cls = this.frameGrabber;
            this.frameGrabber = frameGrabber;
            firePropertyChange("frameGrabber", cls, frameGrabber);
            firePropertyChange("description", oldDescription, getDescription());
            if (frameGrabber == null) {
                Integer num = this.deviceNumber;
                this.deviceNumber = null;
                firePropertyChange("deviceNumber", num, null);
                File file = this.deviceFile;
                this.deviceFile = null;
                firePropertyChange("deviceFile", file, null);
                String str = this.devicePath;
                this.devicePath = null;
                firePropertyChange("devicePath", str, null);
                return;
            }
            boolean hasDeviceNumber = false;
            try {
                frameGrabber.getConstructor(Integer.TYPE);
                hasDeviceNumber = true;
            } catch (NoSuchMethodException e) {
                try {
                    frameGrabber.getConstructor(Integer.class);
                    hasDeviceNumber = true;
                } catch (NoSuchMethodException e2) {
                    Integer num2 = this.deviceNumber;
                    this.deviceNumber = null;
                    firePropertyChange("deviceNumber", num2, null);
                }
            }
            try {
                frameGrabber.getConstructor(File.class);
            } catch (NoSuchMethodException e3) {
                File file2 = this.deviceFile;
                this.deviceFile = null;
                firePropertyChange("deviceFile", file2, null);
            }
            try {
                frameGrabber.getConstructor(String.class);
            } catch (NoSuchMethodException e4) {
                String str2 = this.devicePath;
                this.devicePath = null;
                firePropertyChange("devicePath", str2, null);
            }
            if (hasDeviceNumber && this.deviceNumber == null && this.deviceFile == null && this.devicePath == null) {
                try {
                    setDeviceNumber(0);
                } catch (PropertyVetoException e5) {
                }
            }
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDescription() {
            String[] descriptions = null;
            try {
                Method m = this.frameGrabber.getMethod("getDeviceDescriptions", new Class[0]);
                descriptions = (String[]) m.invoke(null, new Object[0]);
            } catch (Exception e) {
            }
            if (descriptions != null && this.deviceNumber != null && this.deviceNumber.intValue() < descriptions.length) {
                return descriptions[this.deviceNumber.intValue()];
            }
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getFormat() {
            return this.format;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFormat(String format) {
            this.format = format;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getImageWidth() {
            return this.imageWidth;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageWidth(int imageWidth) {
            this.imageWidth = imageWidth;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getImageHeight() {
            return this.imageHeight;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageHeight(int imageHeight) {
            this.imageHeight = imageHeight;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public double getFrameRate() {
            return this.frameRate;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFrameRate(double frameRate) {
            this.frameRate = frameRate;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public boolean isTriggerMode() {
            return this.triggerMode;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setTriggerMode(boolean triggerMode) {
            this.triggerMode = triggerMode;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getBitsPerPixel() {
            return this.bpp;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setBitsPerPixel(int bitsPerPixel) {
            this.bpp = bitsPerPixel;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public FrameGrabber.ImageMode getImageMode() {
            return this.imageMode;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageMode(FrameGrabber.ImageMode imageMode) {
            this.imageMode = imageMode;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getTimeout() {
            return this.timeout;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setTimeout(int timeout) {
            this.timeout = timeout;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getNumBuffers() {
            return this.numBuffers;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setNumBuffers(int numBuffers) {
            this.numBuffers = numBuffers;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public boolean isDeinterlace() {
            return this.deinterlace;
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeinterlace(boolean deinterlace) {
            this.deinterlace = deinterlace;
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CameraDevice$CalibrationSettings.class */
    public static class CalibrationSettings extends ProjectiveDevice.CalibrationSettings implements Settings {
        SettingsImplementation si;

        public CalibrationSettings() {
            this.si = new SettingsImplementation() { // from class: org.bytedeco.javacv.CameraDevice.CalibrationSettings.1
                public void firePropertyChange(String propertyName, Object oldValue, Object newValue) {
                    CalibrationSettings.this.firePropertyChange(propertyName, oldValue, newValue);
                }
            };
        }

        public CalibrationSettings(ProjectiveDevice.CalibrationSettings settings) {
            super(settings);
            this.si = new SettingsImplementation() { // from class: org.bytedeco.javacv.CameraDevice.CalibrationSettings.1
                public void firePropertyChange(String propertyName, Object oldValue, Object newValue) {
                    CalibrationSettings.this.firePropertyChange(propertyName, oldValue, newValue);
                }
            };
            if (settings instanceof CalibrationSettings) {
                this.si = new SettingsImplementation(((CalibrationSettings) settings).si);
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

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public Integer getDeviceNumber() {
            return this.si.getDeviceNumber();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceNumber(Integer deviceNumber) throws PropertyVetoException {
            this.si.setDeviceNumber(deviceNumber);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public File getDeviceFile() {
            return this.si.getDeviceFile();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceFile(File deviceFile) throws PropertyVetoException {
            this.si.setDeviceFile(deviceFile);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDeviceFilename() {
            return this.si.getDeviceFilename();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceFilename(String deviceFilename) throws PropertyVetoException {
            this.si.setDeviceFilename(deviceFilename);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDevicePath() {
            return this.si.getDevicePath();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDevicePath(String devicePath) throws PropertyVetoException {
            this.si.setDevicePath(devicePath);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public Class<? extends FrameGrabber> getFrameGrabber() {
            return this.si.getFrameGrabber();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFrameGrabber(Class<? extends FrameGrabber> frameGrabber) {
            this.si.setFrameGrabber(frameGrabber);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDescription() {
            return this.si.getDescription();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getFormat() {
            return this.si.getFormat();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFormat(String format) {
            this.si.setFormat(format);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getImageWidth() {
            return this.si.getImageWidth();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageWidth(int imageWidth) {
            this.si.setImageWidth(imageWidth);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getImageHeight() {
            return this.si.getImageHeight();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageHeight(int imageHeight) {
            this.si.setImageHeight(imageHeight);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public double getFrameRate() {
            return this.si.getFrameRate();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFrameRate(double frameRate) {
            this.si.setFrameRate(frameRate);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public boolean isTriggerMode() {
            return this.si.isTriggerMode();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setTriggerMode(boolean triggerMode) {
            this.si.setTriggerMode(triggerMode);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getBitsPerPixel() {
            return this.si.getBitsPerPixel();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setBitsPerPixel(int bitsPerPixel) {
            this.si.setBitsPerPixel(bitsPerPixel);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public FrameGrabber.ImageMode getImageMode() {
            return this.si.getImageMode();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageMode(FrameGrabber.ImageMode imageMode) {
            this.si.setImageMode(imageMode);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getTimeout() {
            return this.si.getTimeout();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setTimeout(int timeout) {
            this.si.setTimeout(timeout);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getNumBuffers() {
            return this.si.getNumBuffers();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setNumBuffers(int numBuffers) {
            this.si.setNumBuffers(numBuffers);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public boolean isDeinterlace() {
            return this.si.isDeinterlace();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeinterlace(boolean deinterlace) {
            this.si.setDeinterlace(deinterlace);
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CameraDevice$CalibratedSettings.class */
    public static class CalibratedSettings extends ProjectiveDevice.CalibratedSettings implements Settings {
        SettingsImplementation si;

        public CalibratedSettings() {
            this.si = new SettingsImplementation() { // from class: org.bytedeco.javacv.CameraDevice.CalibratedSettings.1
                public void firePropertyChange(String propertyName, Object oldValue, Object newValue) {
                    CalibratedSettings.this.firePropertyChange(propertyName, oldValue, newValue);
                }
            };
        }

        public CalibratedSettings(ProjectiveDevice.CalibratedSettings settings) {
            super(settings);
            this.si = new SettingsImplementation() { // from class: org.bytedeco.javacv.CameraDevice.CalibratedSettings.1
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

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public Integer getDeviceNumber() {
            return this.si.getDeviceNumber();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceNumber(Integer deviceNumber) throws PropertyVetoException {
            this.si.setDeviceNumber(deviceNumber);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public File getDeviceFile() {
            return this.si.getDeviceFile();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceFile(File deviceFile) throws PropertyVetoException {
            this.si.setDeviceFile(deviceFile);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDeviceFilename() {
            return this.si.getDeviceFilename();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeviceFilename(String deviceFilename) throws PropertyVetoException {
            this.si.setDeviceFilename(deviceFilename);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDevicePath() {
            return this.si.getDevicePath();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDevicePath(String devicePath) throws PropertyVetoException {
            this.si.setDevicePath(devicePath);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public Class<? extends FrameGrabber> getFrameGrabber() {
            return this.si.getFrameGrabber();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFrameGrabber(Class<? extends FrameGrabber> frameGrabber) {
            this.si.setFrameGrabber(frameGrabber);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getDescription() {
            return this.si.getDescription();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public String getFormat() {
            return this.si.getFormat();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFormat(String format) {
            this.si.setFormat(format);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getImageWidth() {
            return this.si.getImageWidth();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageWidth(int imageWidth) {
            this.si.setImageWidth(imageWidth);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getImageHeight() {
            return this.si.getImageHeight();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageHeight(int imageHeight) {
            this.si.setImageHeight(imageHeight);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public double getFrameRate() {
            return this.si.getFrameRate();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setFrameRate(double frameRate) {
            this.si.setFrameRate(frameRate);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public boolean isTriggerMode() {
            return this.si.isTriggerMode();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setTriggerMode(boolean triggerMode) {
            this.si.setTriggerMode(triggerMode);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getBitsPerPixel() {
            return this.si.getBitsPerPixel();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setBitsPerPixel(int bitsPerPixel) {
            this.si.setBitsPerPixel(bitsPerPixel);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public FrameGrabber.ImageMode getImageMode() {
            return this.si.getImageMode();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setImageMode(FrameGrabber.ImageMode imageMode) {
            this.si.setImageMode(imageMode);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getTimeout() {
            return this.si.getTimeout();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setTimeout(int timeout) {
            this.si.setTimeout(timeout);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public int getNumBuffers() {
            return this.si.getNumBuffers();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setNumBuffers(int numBuffers) {
            this.si.setNumBuffers(numBuffers);
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public boolean isDeinterlace() {
            return this.si.isDeinterlace();
        }

        @Override // org.bytedeco.javacv.CameraDevice.Settings
        public void setDeinterlace(boolean deinterlace) {
            this.si.setDeinterlace(deinterlace);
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
            this.settings.setName("Camera " + String.format("%2d", this.settings.getDeviceNumber()));
        }
    }

    public FrameGrabber createFrameGrabber() throws FrameGrabber.Exception {
        FrameGrabber f;
        try {
            this.settings.getFrameGrabber().getMethod("tryLoad", new Class[0]).invoke(null, new Object[0]);
            if (this.settings.getDeviceFile() != null) {
                f = this.settings.getFrameGrabber().getConstructor(File.class).newInstance(this.settings.getDeviceFile());
            } else if (this.settings.getDevicePath() != null && this.settings.getDevicePath().length() > 0) {
                f = this.settings.getFrameGrabber().getConstructor(String.class).newInstance(this.settings.getDevicePath());
            } else {
                int number = this.settings.getDeviceNumber() == null ? 0 : this.settings.getDeviceNumber().intValue();
                try {
                    f = this.settings.getFrameGrabber().getConstructor(Integer.TYPE).newInstance(Integer.valueOf(number));
                } catch (NoSuchMethodException e) {
                    f = this.settings.getFrameGrabber().getConstructor(Integer.class).newInstance(Integer.valueOf(number));
                }
            }
            f.setFormat(this.settings.getFormat());
            f.setImageWidth(this.settings.getImageWidth());
            f.setImageHeight(this.settings.getImageHeight());
            f.setFrameRate(this.settings.getFrameRate());
            f.setTriggerMode(this.settings.isTriggerMode());
            f.setBitsPerPixel(this.settings.getBitsPerPixel());
            f.setImageMode(this.settings.getImageMode());
            f.setTimeout(this.settings.getTimeout());
            f.setNumBuffers(this.settings.getNumBuffers());
            f.setGamma(this.settings.getResponseGamma());
            f.setDeinterlace(this.settings.isDeinterlace());
            return f;
        } catch (Throwable th) {
            t = th;
            if (t instanceof InvocationTargetException) {
                t = ((InvocationTargetException) t).getCause();
            }
            if (t instanceof FrameGrabber.Exception) {
                throw ((FrameGrabber.Exception) t);
            }
            throw new FrameGrabber.Exception("Failed to create " + this.settings.getFrameGrabber(), t);
        }
    }

    public static CameraDevice[] read(String filename) throws ProjectiveDevice.Exception {
        FileStorage fs = new FileStorage(filename, 0);
        CameraDevice[] devices = read(fs);
        fs.release();
        return devices;
    }

    public static CameraDevice[] read(FileStorage fs) throws ProjectiveDevice.Exception {
        FileNode node = fs.get("Cameras");
        FileNodeIterator seq = node.begin();
        int count = (int) seq.remaining();
        CameraDevice[] devices = new CameraDevice[count];
        int i = 0;
        while (i < count) {
            FileNode n = seq.multiply();
            if (!n.empty()) {
                String name = n.asBytePointer().getString();
                devices[i] = new CameraDevice(name, fs);
            }
            i++;
            seq.increment();
        }
        return devices;
    }
}
