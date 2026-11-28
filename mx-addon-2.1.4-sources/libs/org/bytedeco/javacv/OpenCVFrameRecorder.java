package org.bytedeco.javacv;

import java.io.File;
import java.util.Map;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.global.opencv_highgui;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Size;
import org.bytedeco.opencv.opencv_videoio.VideoWriter;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/OpenCVFrameRecorder.class */
public class OpenCVFrameRecorder extends FrameRecorder {
    private static FrameRecorder.Exception loadingException = null;
    private static final boolean windows = Loader.getPlatform().startsWith("windows");
    private String filename;
    private VideoWriter writer;
    private OpenCVFrameConverter.ToMat converter;

    public static OpenCVFrameRecorder createDefault(File f, int w, int h) throws FrameRecorder.Exception {
        return new OpenCVFrameRecorder(f, w, h);
    }

    public static OpenCVFrameRecorder createDefault(String f, int w, int h) throws FrameRecorder.Exception {
        return new OpenCVFrameRecorder(f, w, h);
    }

    public static void tryLoad() throws FrameRecorder.Exception {
        if (loadingException != null) {
            throw loadingException;
        }
        try {
            Loader.load(opencv_highgui.class);
        } catch (Throwable t) {
            FrameRecorder.Exception exception = new FrameRecorder.Exception("Failed to load " + OpenCVFrameRecorder.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public OpenCVFrameRecorder(File file, int imageWidth, int imageHeight) {
        this(file.getAbsolutePath(), imageWidth, imageHeight);
    }

    public OpenCVFrameRecorder(String filename, int imageWidth, int imageHeight) {
        this.writer = null;
        this.converter = new OpenCVFrameConverter.ToMat();
        this.filename = filename;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        this.pixelFormat = 1;
        this.videoCodec = windows ? -1 : VideoWriter.fourcc((byte) 73, (byte) 89, (byte) 85, (byte) 86);
        this.frameRate = 30.0d;
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void release() throws FrameRecorder.Exception {
        if (this.writer != null) {
            this.writer.release();
            this.writer = null;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
    }

    public double getOption(int propId) {
        if (this.writer != null) {
            return this.writer.get(propId);
        }
        return Double.parseDouble(this.options.get(Integer.toString(propId)));
    }

    public void setOption(int propId, double value) {
        this.options.put(Integer.toString(propId), Double.toString(value));
        if (this.writer != null) {
            this.writer.set(propId, value);
        }
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void start() throws FrameRecorder.Exception {
        this.writer = new VideoWriter(this.filename, fourCCCodec(), this.frameRate, new Size(this.imageWidth, this.imageHeight), isColour());
        for (Map.Entry<String, String> e : this.options.entrySet()) {
            this.writer.set(Integer.parseInt(e.getKey()), Double.parseDouble(e.getValue()));
        }
    }

    private boolean isColour() {
        return this.pixelFormat != 0;
    }

    private int fourCCCodec() {
        return this.videoCodec;
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void flush() throws FrameRecorder.Exception {
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void stop() throws FrameRecorder.Exception {
        release();
    }

    @Override // org.bytedeco.javacv.FrameRecorder
    public void record(Frame frame) throws FrameRecorder.Exception {
        Mat mat = this.converter.convert(frame);
        if (this.writer != null) {
            this.writer.write(mat);
            frame.keyFrame = true;
            return;
        }
        throw new FrameRecorder.Exception("Cannot record: There is no writer (Has start() been called?)");
    }
}
