package org.bytedeco.javacv;

import java.beans.PropertyChangeListener;
import java.beans.beancontext.BeanContextSupport;
import java.util.Arrays;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/BaseSettings.class */
public class BaseSettings extends BeanContextSupport implements Comparable<BaseSettings> {
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        this.pcSupport.addPropertyChangeListener(listener);
        for (Object s : toArray()) {
            if (s instanceof BaseChildSettings) {
                ((BaseChildSettings) s).addPropertyChangeListener(listener);
            } else if (s instanceof BaseSettings) {
                ((BaseSettings) s).addPropertyChangeListener(listener);
            }
        }
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        this.pcSupport.removePropertyChangeListener(listener);
        for (Object s : toArray()) {
            if (s instanceof BaseChildSettings) {
                ((BaseChildSettings) s).removePropertyChangeListener(listener);
            } else if (s instanceof BaseSettings) {
                ((BaseSettings) s).addPropertyChangeListener(listener);
            }
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(BaseSettings o) {
        return getName().compareTo(o.getName());
    }

    protected String getName() {
        return HttpUrl.FRAGMENT_ENCODE_SET;
    }

    public Object[] toArray() {
        Object[] a2 = super.toArray();
        Arrays.sort(a2);
        return a2;
    }

    public Object[] toArray(Object[] a2) {
        Object[] a3 = super.toArray(a2);
        Arrays.sort(a3);
        return a3;
    }
}
