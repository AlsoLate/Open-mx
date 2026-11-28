package org.bytedeco.javacv;

import java.awt.image.BufferedImage;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_core.Mat;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/Java2DFrameUtils.class */
public class Java2DFrameUtils {
    private static OpenCVFrameConverter.ToIplImage iplConv = new OpenCVFrameConverter.ToIplImage();
    private static OpenCVFrameConverter.ToMat matConv = new OpenCVFrameConverter.ToMat();
    private static Java2DFrameConverter biConv = new Java2DFrameConverter();

    public static BufferedImage deepCopy(BufferedImage source) {
        return Java2DFrameConverter.cloneBufferedImage(source);
    }

    public static synchronized BufferedImage toBufferedImage(IplImage src) {
        Frame f = iplConv.convert(src).m1510clone();
        Throwable th = null;
        try {
            BufferedImage bufferedImageDeepCopy = deepCopy(biConv.getBufferedImage(f));
            if (f != null) {
                if (0 != 0) {
                    try {
                        f.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                } else {
                    f.close();
                }
            }
            return bufferedImageDeepCopy;
        } catch (Throwable th3) {
            if (f != null) {
                if (0 != 0) {
                    try {
                        f.close();
                    } catch (Throwable th4) {
                        th.addSuppressed(th4);
                    }
                } else {
                    f.close();
                }
            }
            throw th3;
        }
    }

    public static synchronized BufferedImage toBufferedImage(Mat src) {
        Frame f = matConv.convert(src).m1510clone();
        Throwable th = null;
        try {
            BufferedImage bufferedImageDeepCopy = deepCopy(biConv.getBufferedImage(f));
            if (f != null) {
                if (0 != 0) {
                    try {
                        f.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                } else {
                    f.close();
                }
            }
            return bufferedImageDeepCopy;
        } catch (Throwable th3) {
            if (f != null) {
                if (0 != 0) {
                    try {
                        f.close();
                    } catch (Throwable th4) {
                        th.addSuppressed(th4);
                    }
                } else {
                    f.close();
                }
            }
            throw th3;
        }
    }

    public static synchronized BufferedImage toBufferedImage(Frame src) {
        Frame f = src.m1510clone();
        Throwable th = null;
        try {
            BufferedImage bufferedImageDeepCopy = deepCopy(biConv.getBufferedImage(f));
            if (f != null) {
                if (0 != 0) {
                    try {
                        f.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                } else {
                    f.close();
                }
            }
            return bufferedImageDeepCopy;
        } catch (Throwable th3) {
            if (f != null) {
                if (0 != 0) {
                    try {
                        f.close();
                    } catch (Throwable th4) {
                        th.addSuppressed(th4);
                    }
                } else {
                    f.close();
                }
            }
            throw th3;
        }
    }

    public static synchronized IplImage toIplImage(Mat src) {
        return iplConv.convertToIplImage(matConv.convert(src)).clone();
    }

    public static synchronized IplImage toIplImage(Frame src) {
        return iplConv.convertToIplImage(src).clone();
    }

    public static synchronized IplImage toIplImage(BufferedImage src) {
        return iplConv.convertToIplImage(biConv.convert(src)).clone();
    }

    public static synchronized Mat toMat(IplImage src) {
        return matConv.convertToMat(iplConv.convert(src).m1510clone());
    }

    public static synchronized Mat toMat(Frame src) {
        return matConv.convertToMat(src).clone();
    }

    public static synchronized Mat toMat(BufferedImage src) {
        return matConv.convertToMat(biConv.convert(src)).clone();
    }

    public static synchronized Frame toFrame(IplImage src) {
        return iplConv.convert(src).m1510clone();
    }

    public static synchronized Frame toFrame(Mat src) {
        return matConv.convert(src).m1510clone();
    }

    public static synchronized Frame toFrame(BufferedImage src) {
        return biConv.convert(src).m1510clone();
    }
}
