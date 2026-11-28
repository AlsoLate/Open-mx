package org.bytedeco.javacv;

import java.awt.Component;
import java.awt.EventQueue;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.opencv_core.CvErrorCallback;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/JavaCvErrorCallback.class */
public class JavaCvErrorCallback extends CvErrorCallback {
    static JavaCvErrorCallback instance;
    private long lastErrorTime;
    private Component parent;
    private boolean showDialog;
    private int rc;

    public JavaCvErrorCallback() {
        this(false);
    }

    public JavaCvErrorCallback(boolean showDialog) {
        this(showDialog, null);
    }

    public JavaCvErrorCallback(boolean showDialog, Component parent) {
        this(showDialog, parent, 0);
    }

    public JavaCvErrorCallback(boolean showDialog, Component parent, int rc) {
        this.lastErrorTime = 0L;
        instance = this;
        this.parent = parent;
        this.showDialog = showDialog;
        this.rc = rc;
    }

    public int call(int status, BytePointer func_name, BytePointer err_msg, BytePointer file_name, int line, Pointer userdata) {
        final String message = opencv_core.cvErrorStr(status) + " (" + err_msg.getString() + ")\nin function " + func_name.getString() + ", " + file_name.getString() + "(" + line + ")";
        Logger.getLogger(JavaCvErrorCallback.class.getName()).log(Level.SEVERE, "OpenCV Error: " + message, (Throwable) new Exception("Strack trace"));
        if (this.showDialog) {
            if (System.currentTimeMillis() - this.lastErrorTime > 1000) {
                EventQueue.invokeLater(new Runnable() { // from class: org.bytedeco.javacv.JavaCvErrorCallback.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JOptionPane.showMessageDialog(JavaCvErrorCallback.this.parent, message, "OpenCV Error", 0);
                    }
                });
            }
            this.lastErrorTime = System.currentTimeMillis();
        }
        return this.rc;
    }
}
