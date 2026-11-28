package org.bytedeco.javacv;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.logging.Logger;
import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.opencv.global.opencv_calib3d;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgcodecs;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_core.KeyPoint;
import org.bytedeco.opencv.opencv_core.KeyPointVector;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Point;
import org.bytedeco.opencv.opencv_core.Point2f;
import org.bytedeco.opencv.opencv_core.Scalar;
import org.bytedeco.opencv.opencv_features2d.AKAZE;
import org.bytedeco.opencv.opencv_flann.Index;
import org.bytedeco.opencv.opencv_flann.IndexParams;
import org.bytedeco.opencv.opencv_flann.LshIndexParams;
import org.bytedeco.opencv.opencv_flann.SearchParams;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ObjectFinder.class */
public class ObjectFinder {
    Settings settings;
    static final Logger logger;
    KeyPointVector objectKeypoints;
    KeyPointVector imageKeypoints;
    Mat objectDescriptors;
    Mat imageDescriptors;
    Mat indicesMat;
    Mat distsMat;
    Index flannIndex;
    IndexParams indexParams;
    SearchParams searchParams;
    Mat pt1;
    Mat pt2;
    Mat mask;
    Mat H;
    ArrayList<Integer> ptpairs;
    static final int[] bits;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ObjectFinder.class.desiredAssertionStatus();
        logger = Logger.getLogger(ObjectFinder.class.getName());
        bits = new int[256];
        for (int i = 0; i < bits.length; i++) {
            int i2 = i;
            while (true) {
                int j = i2;
                if (j != 0) {
                    int[] iArr = bits;
                    int i3 = i;
                    iArr[i3] = iArr[i3] + (j & 1);
                    i2 = j >> 1;
                }
            }
        }
    }

    public ObjectFinder(IplImage objectImage) {
        this.objectKeypoints = null;
        this.imageKeypoints = null;
        this.objectDescriptors = null;
        this.imageDescriptors = null;
        this.flannIndex = null;
        this.indexParams = null;
        this.searchParams = null;
        this.pt1 = null;
        this.pt2 = null;
        this.mask = null;
        this.H = null;
        this.ptpairs = null;
        this.settings = new Settings();
        this.settings.objectImage = objectImage;
        setSettings(this.settings);
    }

    public ObjectFinder(Settings settings) {
        this.objectKeypoints = null;
        this.imageKeypoints = null;
        this.objectDescriptors = null;
        this.imageDescriptors = null;
        this.flannIndex = null;
        this.indexParams = null;
        this.searchParams = null;
        this.pt1 = null;
        this.pt2 = null;
        this.mask = null;
        this.H = null;
        this.ptpairs = null;
        setSettings(settings);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ObjectFinder$Settings.class */
    public static class Settings extends BaseChildSettings {
        IplImage objectImage = null;
        AKAZE detector = AKAZE.create();
        double distanceThreshold = 0.75d;
        int matchesMin = 4;
        double ransacReprojThreshold = 1.0d;
        boolean useFLANN = false;

        public IplImage getObjectImage() {
            return this.objectImage;
        }

        public void setObjectImage(IplImage objectImage) {
            this.objectImage = objectImage;
        }

        public int getDescriptorType() {
            return this.detector.getDescriptorType();
        }

        public void setDescriptorType(int dtype) {
            this.detector.setDescriptorType(dtype);
        }

        public int getDescriptorSize() {
            return this.detector.getDescriptorSize();
        }

        public void setDescriptorSize(int dsize) {
            this.detector.setDescriptorSize(dsize);
        }

        public int getDescriptorChannels() {
            return this.detector.getDescriptorChannels();
        }

        public void setDescriptorChannels(int dch) {
            this.detector.setDescriptorChannels(dch);
        }

        public double getThreshold() {
            return this.detector.getThreshold();
        }

        public void setThreshold(double threshold) {
            this.detector.setThreshold(threshold);
        }

        public int getNOctaves() {
            return this.detector.getNOctaves();
        }

        public void setNOctaves(int nOctaves) {
            this.detector.setNOctaves(nOctaves);
        }

        public int getNOctaveLayers() {
            return this.detector.getNOctaveLayers();
        }

        public void setNOctaveLayers(int nOctaveLayers) {
            this.detector.setNOctaveLayers(nOctaveLayers);
        }

        public double getDistanceThreshold() {
            return this.distanceThreshold;
        }

        public void setDistanceThreshold(double distanceThreshold) {
            this.distanceThreshold = distanceThreshold;
        }

        public int getMatchesMin() {
            return this.matchesMin;
        }

        public void setMatchesMin(int matchesMin) {
            this.matchesMin = matchesMin;
        }

        public double getRansacReprojThreshold() {
            return this.ransacReprojThreshold;
        }

        public void setRansacReprojThreshold(double ransacReprojThreshold) {
            this.ransacReprojThreshold = ransacReprojThreshold;
        }

        public boolean isUseFLANN() {
            return this.useFLANN;
        }

        public void setUseFLANN(boolean useFLANN) {
            this.useFLANN = useFLANN;
        }
    }

    public Settings getSettings() {
        return this.settings;
    }

    public void setSettings(Settings settings) {
        this.settings = settings;
        this.objectKeypoints = new KeyPointVector();
        this.objectDescriptors = new Mat();
        settings.detector.detectAndCompute(opencv_core.cvarrToMat(settings.objectImage), new Mat(), this.objectKeypoints, this.objectDescriptors, false);
        int total = (int) this.objectKeypoints.size();
        if (settings.useFLANN) {
            this.indicesMat = new Mat(total, 2, opencv_core.CV_32SC1);
            this.distsMat = new Mat(total, 2, opencv_core.CV_32FC1);
            this.flannIndex = new Index();
            this.indexParams = new LshIndexParams(12, 20, 2);
            this.searchParams = new SearchParams(64, 0.0f, true);
            this.searchParams.deallocate(false);
        }
        this.pt1 = new Mat(total, 1, opencv_core.CV_32FC2);
        this.pt2 = new Mat(total, 1, opencv_core.CV_32FC2);
        this.mask = new Mat(total, 1, opencv_core.CV_8UC1);
        this.H = new Mat(3, 3, opencv_core.CV_64FC1);
        this.ptpairs = new ArrayList<>(2 * this.objectDescriptors.rows());
        logger.info(total + " object descriptors");
    }

    public double[] find(IplImage image) {
        if (this.objectDescriptors.rows() < this.settings.getMatchesMin()) {
            return null;
        }
        this.imageKeypoints = new KeyPointVector();
        this.imageDescriptors = new Mat();
        this.settings.detector.detectAndCompute(opencv_core.cvarrToMat(image), new Mat(), this.imageKeypoints, this.imageDescriptors, false);
        if (this.imageDescriptors.rows() < this.settings.getMatchesMin()) {
            return null;
        }
        int total = (int) this.imageKeypoints.size();
        logger.info(total + " image descriptors");
        int w = this.settings.objectImage.width();
        int h = this.settings.objectImage.height();
        double[] srcCorners = {0.0d, 0.0d, w, 0.0d, w, h, 0.0d, h};
        double[] dstCorners = locatePlanarObject(this.objectKeypoints, this.objectDescriptors, this.imageKeypoints, this.imageDescriptors, srcCorners);
        return dstCorners;
    }

    int compareDescriptors(ByteBuffer d1, ByteBuffer d2, int best) {
        int totalCost = 0;
        if (!$assertionsDisabled && d1.limit() - d1.position() != d2.limit() - d2.position()) {
            throw new AssertionError();
        }
        while (d1.position() < d1.limit()) {
            totalCost += bits[(d1.get() ^ d2.get()) & avcodec.AV_CODEC_ID_SGA_VIDEO];
            if (totalCost > best) {
                break;
            }
        }
        return totalCost;
    }

    int naiveNearestNeighbor(ByteBuffer vec, ByteBuffer modelDescriptors) {
        int neighbor = -1;
        int dist1 = Integer.MAX_VALUE;
        int dist2 = Integer.MAX_VALUE;
        int size = vec.limit() - vec.position();
        for (int i = 0; i * size < modelDescriptors.capacity(); i++) {
            ByteBuffer mvec = (ByteBuffer) modelDescriptors.position(i * size).limit((i + 1) * size);
            int d = compareDescriptors((ByteBuffer) vec.reset(), mvec, dist2);
            if (d < dist1) {
                dist2 = dist1;
                dist1 = d;
                neighbor = i;
            } else if (d < dist2) {
                dist2 = d;
            }
        }
        if (dist1 < this.settings.distanceThreshold * ((double) dist2)) {
            return neighbor;
        }
        return -1;
    }

    void findPairs(Mat objectDescriptors, Mat imageDescriptors) {
        int size = imageDescriptors.cols();
        ByteBuffer objectBuf = (ByteBuffer) objectDescriptors.createBuffer();
        ByteBuffer imageBuf = (ByteBuffer) imageDescriptors.createBuffer();
        for (int i = 0; i * size < objectBuf.capacity(); i++) {
            ByteBuffer descriptor = (ByteBuffer) objectBuf.position(i * size).limit((i + 1) * size).mark();
            int nearestNeighbor = naiveNearestNeighbor(descriptor, imageBuf);
            if (nearestNeighbor >= 0) {
                this.ptpairs.add(Integer.valueOf(i));
                this.ptpairs.add(Integer.valueOf(nearestNeighbor));
            }
        }
    }

    void flannFindPairs(Mat objectDescriptors, Mat imageDescriptors) {
        int length = objectDescriptors.rows();
        this.flannIndex.build(imageDescriptors, this.indexParams, 9);
        this.flannIndex.knnSearch(objectDescriptors, this.indicesMat, this.distsMat, 2, this.searchParams);
        IntBuffer indicesBuf = (IntBuffer) this.indicesMat.createBuffer();
        IntBuffer distsBuf = (IntBuffer) this.distsMat.createBuffer();
        for (int i = 0; i < length; i++) {
            if (distsBuf.get(2 * i) < this.settings.distanceThreshold * ((double) distsBuf.get((2 * i) + 1))) {
                this.ptpairs.add(Integer.valueOf(i));
                this.ptpairs.add(Integer.valueOf(indicesBuf.get(2 * i)));
            }
        }
    }

    double[] locatePlanarObject(KeyPointVector objectKeypoints, Mat objectDescriptors, KeyPointVector imageKeypoints, Mat imageDescriptors, double[] srcCorners) {
        this.ptpairs.clear();
        if (this.settings.useFLANN) {
            flannFindPairs(objectDescriptors, imageDescriptors);
        } else {
            findPairs(objectDescriptors, imageDescriptors);
        }
        int n = this.ptpairs.size() / 2;
        logger.info(n + " matching pairs found");
        if (n < this.settings.matchesMin) {
            return null;
        }
        this.pt1.resize(n);
        this.pt2.resize(n);
        this.mask.resize(n);
        FloatBuffer pt1Idx = (FloatBuffer) this.pt1.createBuffer();
        FloatBuffer pt2Idx = (FloatBuffer) this.pt2.createBuffer();
        for (int i = 0; i < n; i++) {
            Point2f p1 = objectKeypoints.get(this.ptpairs.get(2 * i).intValue()).pt();
            pt1Idx.put(2 * i, p1.x());
            pt1Idx.put((2 * i) + 1, p1.y());
            Point2f p2 = imageKeypoints.get(this.ptpairs.get((2 * i) + 1).intValue()).pt();
            pt2Idx.put(2 * i, p2.x());
            pt2Idx.put((2 * i) + 1, p2.y());
        }
        this.H = opencv_calib3d.findHomography(this.pt1, this.pt2, 8, this.settings.ransacReprojThreshold, this.mask, 2000, 0.995d);
        if (this.H.empty() || opencv_core.countNonZero(this.mask) < this.settings.matchesMin) {
            return null;
        }
        double[] h = (double[]) this.H.createIndexer(false).array();
        double[] dstCorners = new double[srcCorners.length];
        for (int i2 = 0; i2 < srcCorners.length / 2; i2++) {
            double x = srcCorners[2 * i2];
            double y = srcCorners[(2 * i2) + 1];
            double Z = 1.0d / (((h[6] * x) + (h[7] * y)) + h[8]);
            double X = ((h[0] * x) + (h[1] * y) + h[2]) * Z;
            double Y = ((h[3] * x) + (h[4] * y) + h[5]) * Z;
            dstCorners[2 * i2] = X;
            dstCorners[(2 * i2) + 1] = Y;
        }
        return dstCorners;
    }

    public static void main(String[] args) throws Exception {
        String objectFilename = args.length == 2 ? args[0] : "/usr/local/share/OpenCV/samples/c/box.png";
        String sceneFilename = args.length == 2 ? args[1] : "/usr/local/share/OpenCV/samples/c/box_in_scene.png";
        IplImage object = opencv_imgcodecs.cvLoadImage(objectFilename, 0);
        IplImage image = opencv_imgcodecs.cvLoadImage(sceneFilename, 0);
        if (object == null || image == null) {
            System.err.println("Can not load " + objectFilename + " and/or " + sceneFilename);
            System.exit(-1);
        }
        IplImage objectColor = IplImage.create(object.width(), object.height(), 8, 3);
        opencv_imgproc.cvCvtColor(object, objectColor, 8);
        IplImage correspond = IplImage.create(image.width(), object.height() + image.height(), 8, 1);
        opencv_core.cvSetImageROI(correspond, opencv_core.cvRect(0, 0, object.width(), object.height()));
        opencv_core.cvCopy(object, correspond);
        opencv_core.cvSetImageROI(correspond, opencv_core.cvRect(0, object.height(), correspond.width(), correspond.height()));
        opencv_core.cvCopy(image, correspond);
        opencv_core.cvResetImageROI(correspond);
        Settings settings = new Settings();
        settings.objectImage = object;
        settings.useFLANN = true;
        settings.ransacReprojThreshold = 5.0d;
        ObjectFinder finder = new ObjectFinder(settings);
        long start = System.currentTimeMillis();
        double[] dst_corners = finder.find(image);
        System.out.println("Finding time = " + (System.currentTimeMillis() - start) + " ms");
        if (dst_corners != null) {
            for (int i = 0; i < 4; i++) {
                int j = (i + 1) % 4;
                int x1 = (int) Math.round(dst_corners[2 * i]);
                int y1 = (int) Math.round(dst_corners[(2 * i) + 1]);
                int x2 = (int) Math.round(dst_corners[2 * j]);
                int y2 = (int) Math.round(dst_corners[(2 * j) + 1]);
                opencv_imgproc.line(opencv_core.cvarrToMat(correspond), new Point(x1, y1 + object.height()), new Point(x2, y2 + object.height()), Scalar.WHITE, 1, 8, 0);
            }
        }
        for (int i2 = 0; i2 < finder.ptpairs.size(); i2 += 2) {
            Point2f pt1 = finder.objectKeypoints.get(finder.ptpairs.get(i2).intValue()).pt();
            Point2f pt2 = finder.imageKeypoints.get(finder.ptpairs.get(i2 + 1).intValue()).pt();
            opencv_imgproc.line(opencv_core.cvarrToMat(correspond), new Point(Math.round(pt1.x()), Math.round(pt1.y())), new Point(Math.round(pt2.x()), Math.round(pt2.y() + object.height())), Scalar.WHITE, 1, 8, 0);
        }
        CanvasFrame objectFrame = new CanvasFrame("Object");
        CanvasFrame correspondFrame = new CanvasFrame("Object Correspond");
        OpenCVFrameConverter converter = new OpenCVFrameConverter.ToIplImage();
        correspondFrame.showImage(converter.convert(correspond));
        for (int i3 = 0; i3 < finder.objectKeypoints.size(); i3++) {
            KeyPoint r = finder.objectKeypoints.get(i3);
            Point center = new Point(Math.round(r.pt().x()), Math.round(r.pt().y()));
            int radius = Math.round(r.size() / 2.0f);
            opencv_imgproc.circle(opencv_core.cvarrToMat(objectColor), center, radius, Scalar.RED, 1, 8, 0);
        }
        objectFrame.showImage(converter.convert(objectColor));
        objectFrame.waitKey();
        objectFrame.dispose();
        correspondFrame.dispose();
    }
}
