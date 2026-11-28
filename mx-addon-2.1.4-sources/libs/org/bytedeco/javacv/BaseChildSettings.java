package org.bytedeco.javacv;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyVetoException;
import java.beans.beancontext.BeanContextChildSupport;
import java.util.ListResourceBundle;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/BaseChildSettings.class */
public class BaseChildSettings extends BeanContextChildSupport implements Comparable<BaseChildSettings> {
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        this.pcSupport.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        this.pcSupport.removePropertyChangeListener(listener);
    }

    @Override // java.lang.Comparable
    public int compareTo(BaseChildSettings o) {
        return getName().compareTo(o.getName());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getName() {
        return HttpUrl.FRAGMENT_ENCODE_SET;
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/BaseChildSettings$PropertyVetoExceptionThatNetBeansLikes.class */
    public static class PropertyVetoExceptionThatNetBeansLikes extends PropertyVetoException implements Callable {
        public PropertyVetoExceptionThatNetBeansLikes(String mess, PropertyChangeEvent evt) {
            super(mess, evt);
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            LogRecord lg = new LogRecord(Level.ALL, getMessage());
            lg.setResourceBundle(new ListResourceBundle() { // from class: org.bytedeco.javacv.BaseChildSettings.PropertyVetoExceptionThatNetBeansLikes.1
                @Override // java.util.ListResourceBundle
                protected Object[][] getContents() {
                    return new Object[][]{new Object[]{PropertyVetoExceptionThatNetBeansLikes.this.getMessage(), PropertyVetoExceptionThatNetBeansLikes.this.getMessage()}};
                }
            });
            return new LogRecord[]{lg};
        }
    }
}
