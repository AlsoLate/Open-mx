package org.bytedeco.javacv;

import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CameraSettings.class */
public class CameraSettings extends BaseSettings {
    boolean calibrated;
    double monitorWindowsScale;
    Class<? extends FrameGrabber> frameGrabber;

    public CameraSettings() {
        this(false);
    }

    public CameraSettings(boolean calibrated) {
        this.calibrated = false;
        this.monitorWindowsScale = 1.0d;
        this.frameGrabber = null;
        this.calibrated = calibrated;
    }

    public int getQuantity() {
        return size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
    public void setQuantity(int quantity) throws PropertyVetoException {
        int quantity2 = Math.max(1, quantity);
        Object[] a2 = toArray();
        int i = a2.length;
        while (i > quantity2) {
            remove(a2[i - 1]);
            i--;
        }
        while (i < quantity2) {
            CameraDevice.Settings c = this.calibrated ? new CameraDevice.CalibratedSettings() : new CameraDevice.CalibrationSettings();
            c.setName("Camera " + String.format("%2d", Integer.valueOf(i)));
            c.setDeviceNumber(Integer.valueOf(i));
            c.setFrameGrabber(this.frameGrabber);
            add(c);
            i++;
        }
        this.pcSupport.firePropertyChange("quantity", a2.length, quantity2);
    }

    public double getMonitorWindowsScale() {
        return this.monitorWindowsScale;
    }

    public void setMonitorWindowsScale(double monitorWindowsScale) {
        this.monitorWindowsScale = monitorWindowsScale;
    }

    public Class<? extends FrameGrabber> getFrameGrabber() {
        return this.frameGrabber;
    }

    public void setFrameGrabber(Class<? extends FrameGrabber> frameGrabber) {
        PropertyChangeSupport propertyChangeSupport = this.pcSupport;
        Class<? extends FrameGrabber> cls = this.frameGrabber;
        this.frameGrabber = frameGrabber;
        propertyChangeSupport.firePropertyChange("frameGrabber", cls, frameGrabber);
    }

    @Override // org.bytedeco.javacv.BaseSettings
    public CameraDevice.Settings[] toArray() {
        return (CameraDevice.Settings[]) toArray(new CameraDevice.Settings[size()]);
    }
}
