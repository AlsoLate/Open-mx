package org.bytedeco.javacv;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_highgui;
import org.bytedeco.opencv.global.opencv_imgcodecs;
import org.bytedeco.opencv.opencv_core.Mat;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/IPCameraFrameGrabber.class */
public class IPCameraFrameGrabber extends FrameGrabber {
    private static FrameGrabber.Exception loadingException = null;
    private final FrameConverter converter;
    private final URL url;
    private final int connectionTimeout;
    private final int readTimeout;
    private DataInputStream input;
    private byte[] pixelBuffer;
    private Mat decoded;

    public static void tryLoad() throws FrameGrabber.Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            Loader.load(opencv_highgui.class);
        } catch (Throwable t) {
            FrameGrabber.Exception exception = new FrameGrabber.Exception("Failed to load " + IPCameraFrameGrabber.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public IPCameraFrameGrabber(URL url, int startTimeout, int grabTimeout, TimeUnit timeUnit) {
        this.converter = new OpenCVFrameConverter.ToMat();
        this.pixelBuffer = new byte[1024];
        this.decoded = null;
        if (url == null) {
            throw new IllegalArgumentException("URL can not be null");
        }
        this.url = url;
        if (timeUnit != null) {
            this.connectionTimeout = toIntExact(TimeUnit.MILLISECONDS.convert(startTimeout, timeUnit));
            this.readTimeout = toIntExact(TimeUnit.MILLISECONDS.convert(grabTimeout, timeUnit));
        } else {
            this.connectionTimeout = -1;
            this.readTimeout = -1;
        }
    }

    public IPCameraFrameGrabber(String urlstr, int connectionTimeout, int readTimeout, TimeUnit timeUnit) throws MalformedURLException {
        this(new URL(urlstr), connectionTimeout, readTimeout, timeUnit);
    }

    @Deprecated
    public IPCameraFrameGrabber(String urlstr) throws MalformedURLException {
        this(new URL(urlstr), -1, -1, (TimeUnit) null);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void start() throws FrameGrabber.Exception {
        try {
            URLConnection connection = this.url.openConnection();
            if (this.connectionTimeout >= 0) {
                connection.setConnectTimeout(this.connectionTimeout);
            }
            if (this.readTimeout >= 0) {
                connection.setReadTimeout(this.readTimeout);
            }
            this.input = new DataInputStream(connection.getInputStream());
        } catch (IOException e) {
            throw new FrameGrabber.Exception(e.getMessage(), e);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0028 */
    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws org.bytedeco.javacv.FrameGrabber.Exception {
    if (this.input != null) {
        try {
            this.input.close();
        } catch (IOException e) {
            throw new FrameGrabber.Exception(e.getMessage(), e);
        } finally {
            this.input = null;
            releaseUnsafe();
        }
    }
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void trigger() throws FrameGrabber.Exception {
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws FrameGrabber.Exception {
        try {
            byte[] b = readImage();
            Mat mat = new Mat(1, b.length, opencv_core.CV_8UC1, new BytePointer(b));
            releaseDecoded();
            FrameConverter frameConverter = this.converter;
            Mat matImdecode = opencv_imgcodecs.imdecode(mat, 1);
            this.decoded = matImdecode;
            return frameConverter.convert(matImdecode);
        } catch (IOException e) {
            throw new FrameGrabber.Exception(e.getMessage(), e);
        }
    }

    public BufferedImage grabBufferedImage() throws IOException {
        BufferedImage bi = ImageIO.read(new ByteArrayInputStream(readImage()));
        return bi;
    }

    private void releaseDecoded() {
        if (this.decoded != null) {
            this.decoded.release();
            this.decoded = null;
        }
    }

    private byte[] readImage() throws IOException {
        StringBuffer sb = new StringBuffer();
        while (true) {
            int c = this.input.read();
            if (c == -1) {
                break;
            }
            if (c > 0) {
                sb.append((char) c);
                if (c == 13) {
                    sb.append((char) this.input.read());
                    int c2 = this.input.read();
                    sb.append((char) c2);
                    if (c2 == 13) {
                        sb.append((char) this.input.read());
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        String subheader = sb.toString().toLowerCase();
        int c0 = subheader.indexOf("content-length: ");
        int c1 = subheader.indexOf(13, c0);
        if (c0 < 0) {
            throw new EOFException("The camera stream ended unexpectedly");
        }
        int contentLength = Integer.parseInt(subheader.substring(c0 + 16, c1).trim());
        ensureBufferCapacity(contentLength);
        this.input.readFully(this.pixelBuffer, 0, contentLength);
        this.input.read();
        this.input.read();
        this.input.read();
        this.input.read();
        return this.pixelBuffer;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void release() throws FrameGrabber.Exception {
    }

    private void ensureBufferCapacity(int desiredCapacity) {
        int capacity;
        int length = this.pixelBuffer.length;
        while (true) {
            capacity = length;
            if (capacity >= desiredCapacity) {
                break;
            } else {
                length = capacity * 2;
            }
        }
        if (capacity > this.pixelBuffer.length) {
            this.pixelBuffer = new byte[capacity];
        }
    }

    private static int toIntExact(long value) {
        if (((int) value) != value) {
            throw new ArithmeticException("integer overflow");
        }
        return (int) value;
    }
}
