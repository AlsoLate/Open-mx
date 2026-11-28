package org.bytedeco.javacv;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_core.Mat;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/OpenCVFrameConverter.class */
public abstract class OpenCVFrameConverter<F> extends FrameConverter<F> {
    IplImage img;
    Mat mat;
    org.opencv.core.Mat orgOpenCvCoreMat;

    static {
        Loader.load(opencv_core.class);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/OpenCVFrameConverter$ToIplImage.class */
    public static class ToIplImage extends OpenCVFrameConverter<IplImage> {
        @Override // org.bytedeco.javacv.FrameConverter
        public Frame convert(IplImage img) {
            return super.convert(img);
        }

        @Override // org.bytedeco.javacv.FrameConverter
        public IplImage convert(Frame frame) {
            return convertToIplImage(frame);
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/OpenCVFrameConverter$ToMat.class */
    public static class ToMat extends OpenCVFrameConverter<Mat> {
        @Override // org.bytedeco.javacv.FrameConverter
        public Frame convert(Mat mat) {
            return super.convert(mat);
        }

        @Override // org.bytedeco.javacv.FrameConverter
        public Mat convert(Frame frame) {
            return convertToMat(frame);
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/OpenCVFrameConverter$ToOrgOpenCvCoreMat.class */
    public static class ToOrgOpenCvCoreMat extends OpenCVFrameConverter<org.opencv.core.Mat> {
        @Override // org.bytedeco.javacv.FrameConverter
        public Frame convert(org.opencv.core.Mat mat) {
            return super.convert(mat);
        }

        @Override // org.bytedeco.javacv.FrameConverter
        public org.opencv.core.Mat convert(Frame frame) {
            return convertToOrgOpenCvCoreMat(frame);
        }
    }

    public static int getFrameDepth(int depth) {
        switch (depth) {
            case -2147483640:
            case 1:
                return -8;
            case -2147483632:
            case 3:
                return -16;
            case -2147483616:
            case 4:
                return -32;
            case 0:
            case 8:
                return 8;
            case 2:
            case 16:
                return 16;
            case 5:
            case 32:
                return 32;
            case 6:
            case 64:
                return 64;
            default:
                return -1;
        }
    }

    public static int getIplImageDepth(int depth) {
        switch (depth) {
            case Frame.DEPTH_INT /* -32 */:
                return -2147483616;
            case -16:
                return -2147483632;
            case -8:
                return -2147483640;
            case 8:
                return 8;
            case 16:
                return 16;
            case 32:
                return 32;
            case 64:
                return 64;
            default:
                return -1;
        }
    }

    static boolean isEqual(Frame frame, IplImage img) {
        return img != null && frame != null && frame.image != null && frame.image.length > 0 && frame.imageWidth == img.width() && frame.imageHeight == img.height() && frame.imageChannels == img.nChannels() && getIplImageDepth(frame.imageDepth) == img.depth() && new Pointer(frame.image[0].position(0)).address() == img.imageData().address() && (frame.imageStride * Math.abs(frame.imageDepth)) / 8 == img.widthStep();
    }

    public IplImage convertToIplImage(Frame frame) {
        if (frame == null || frame.image == null) {
            return null;
        }
        if (frame.opaque instanceof IplImage) {
            return (IplImage) frame.opaque;
        }
        if (!isEqual(frame, this.img)) {
            int depth = getIplImageDepth(frame.imageDepth);
            if (this.img != null) {
                this.img.releaseReference();
            }
            this.img = depth < 0 ? null : IplImage.create(frame.imageWidth, frame.imageHeight, depth, frame.imageChannels, new Pointer(frame.image[0].position(0))).widthStep((frame.imageStride * Math.abs(frame.imageDepth)) / 8).imageSize((frame.image[0].capacity() * Math.abs(frame.imageDepth)) / 8).retainReference();
        }
        return this.img;
    }

    public Frame convert(IplImage img) {
        if (img == null) {
            return null;
        }
        if (!isEqual(this.frame, img)) {
            this.frame = new Frame();
            this.frame.imageWidth = img.width();
            this.frame.imageHeight = img.height();
            this.frame.imageDepth = getFrameDepth(img.depth());
            this.frame.imageChannels = img.nChannels();
            this.frame.imageStride = (img.widthStep() * 8) / Math.abs(this.frame.imageDepth);
            this.frame.image = new Buffer[]{img.createBuffer()};
        }
        this.frame.opaque = img;
        return this.frame;
    }

    public static int getMatDepth(int depth) {
        switch (depth) {
            case Frame.DEPTH_INT /* -32 */:
                return 4;
            case -16:
                return 3;
            case -8:
                return 1;
            case 8:
                return 0;
            case 16:
                return 2;
            case 32:
                return 5;
            case 64:
                return 6;
            default:
                return -1;
        }
    }

    static boolean isEqual(Frame frame, Mat mat) {
        return mat != null && frame != null && frame.image != null && frame.image.length > 0 && frame.imageWidth == mat.cols() && frame.imageHeight == mat.rows() && frame.imageChannels == mat.channels() && getMatDepth(frame.imageDepth) == mat.depth() && new Pointer(frame.image[0].position(0)).address() == mat.data().address() && (frame.imageStride * Math.abs(frame.imageDepth)) / 8 == ((int) mat.step());
    }

    public Mat convertToMat(Frame frame) {
        if (frame == null || frame.image == null) {
            return null;
        }
        if (frame.opaque instanceof Mat) {
            return (Mat) frame.opaque;
        }
        if (!isEqual(frame, this.mat)) {
            int depth = getMatDepth(frame.imageDepth);
            if (this.mat != null) {
                this.mat.releaseReference();
            }
            this.mat = depth < 0 ? null : new Mat(frame.imageHeight, frame.imageWidth, opencv_core.CV_MAKETYPE(depth, frame.imageChannels), new Pointer(frame.image[0].position(0)), (frame.imageStride * Math.abs(frame.imageDepth)) / 8).retainReference();
        }
        return this.mat;
    }

    public Frame convert(Mat mat) {
        if (mat == null) {
            return null;
        }
        if (!isEqual(this.frame, mat)) {
            this.frame = new Frame();
            this.frame.imageWidth = mat.cols();
            this.frame.imageHeight = mat.rows();
            this.frame.imageDepth = getFrameDepth(mat.depth());
            this.frame.imageChannels = mat.channels();
            this.frame.imageStride = (((int) mat.step()) * 8) / Math.abs(this.frame.imageDepth);
            this.frame.image = new Buffer[]{mat.createBuffer()};
        }
        this.frame.opaque = mat;
        return this.frame;
    }

    static boolean isEqual(Frame frame, org.opencv.core.Mat mat) {
        return mat != null && frame != null && frame.image != null && frame.image.length > 0 && frame.imageWidth == mat.cols() && frame.imageHeight == mat.rows() && frame.imageChannels == mat.channels() && getMatDepth(frame.imageDepth) == mat.depth() && new Pointer(frame.image[0].position(0)).address() == mat.dataAddr();
    }

    public org.opencv.core.Mat convertToOrgOpenCvCoreMat(Frame frame) {
        if (frame == null || frame.image == null) {
            return null;
        }
        if (frame.opaque instanceof org.opencv.core.Mat) {
            return (org.opencv.core.Mat) frame.opaque;
        }
        if (!isEqual(frame, this.mat)) {
            int depth = getMatDepth(frame.imageDepth);
            this.orgOpenCvCoreMat = depth < 0 ? null : new org.opencv.core.Mat(frame.imageHeight, frame.imageWidth, opencv_core.CV_MAKETYPE(depth, frame.imageChannels), new BytePointer(new Pointer(frame.image[0].position(0))).capacity((frame.image[0].capacity() * Math.abs(frame.imageDepth)) / 8).asByteBuffer(), (frame.imageStride * Math.abs(frame.imageDepth)) / 8);
        }
        return this.orgOpenCvCoreMat;
    }

    public Frame convert(final org.opencv.core.Mat mat) {
        if (mat == null) {
            return null;
        }
        if (!isEqual(this.frame, mat)) {
            this.frame = new Frame();
            this.frame.imageWidth = mat.cols();
            this.frame.imageHeight = mat.rows();
            this.frame.imageDepth = getFrameDepth(mat.depth());
            this.frame.imageChannels = mat.channels();
            this.frame.imageStride = (int) mat.step1();
            ByteBuffer byteBuffer = new BytePointer() { // from class: org.bytedeco.javacv.OpenCVFrameConverter.1
                {
                    this.address = mat.dataAddr();
                }
            }.capacity(((long) mat.rows()) * mat.step1() * mat.elemSize1()).asByteBuffer();
            switch (mat.depth()) {
                case 0:
                case 1:
                    this.frame.image = new Buffer[]{byteBuffer};
                    break;
                case 2:
                case 3:
                    this.frame.image = new Buffer[]{byteBuffer.asShortBuffer()};
                    break;
                case 4:
                    this.frame.image = new Buffer[]{byteBuffer.asIntBuffer()};
                    break;
                case 5:
                    this.frame.image = new Buffer[]{byteBuffer.asFloatBuffer()};
                    break;
                case 6:
                    this.frame.image = new Buffer[]{byteBuffer.asDoubleBuffer()};
                    break;
                default:
                    this.frame.image = null;
                    break;
            }
        }
        this.frame.opaque = mat;
        return this.frame;
    }

    @Override // org.bytedeco.javacv.FrameConverter, java.lang.AutoCloseable
    public void close() {
        super.close();
        if (this.img != null) {
            this.img.releaseReference();
            this.img = null;
        }
        if (this.mat != null) {
            this.mat.releaseReference();
            this.mat = null;
        }
        if (this.orgOpenCvCoreMat != null) {
            this.orgOpenCvCoreMat.release();
            this.orgOpenCvCoreMat = null;
        }
    }
}
