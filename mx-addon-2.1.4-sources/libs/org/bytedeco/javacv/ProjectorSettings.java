package org.bytedeco.javacv;

import java.beans.PropertyChangeListener;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ProjectorSettings.class */
public class ProjectorSettings extends BaseSettings {
    boolean calibrated;

    public ProjectorSettings() {
        this(false);
    }

    public ProjectorSettings(boolean calibrated) {
        this.calibrated = false;
        this.calibrated = calibrated;
    }

    public int getQuantity() {
        return size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setQuantity(int quantity) {
        ProjectorDevice.Settings[] a2 = toArray();
        int i = a2.length;
        while (i > quantity) {
            remove(a2[i - 1]);
            i--;
        }
        while (i < quantity) {
            ProjectorDevice.Settings calibratedSettings = this.calibrated ? new ProjectorDevice.CalibratedSettings() : new ProjectorDevice.CalibrationSettings();
            calibratedSettings.setName("Projector " + String.format("%2d", Integer.valueOf(i)));
            calibratedSettings.setScreenNumber(calibratedSettings.getScreenNumber() + i);
            add(calibratedSettings);
            for (PropertyChangeListener l : this.pcSupport.getPropertyChangeListeners()) {
                ((BaseChildSettings) calibratedSettings).addPropertyChangeListener(l);
            }
            i++;
        }
        this.pcSupport.firePropertyChange("quantity", a2.length, quantity);
    }

    @Override // org.bytedeco.javacv.BaseSettings
    public ProjectorDevice.Settings[] toArray() {
        return (ProjectorDevice.Settings[]) toArray(new ProjectorDevice.Settings[size()]);
    }
}
