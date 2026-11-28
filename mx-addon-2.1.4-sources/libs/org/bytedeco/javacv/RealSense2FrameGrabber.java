package org.bytedeco.javacv;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.librealsense2.presets.realsense2;
import org.bytedeco.librealsense2.rs2_config;
import org.bytedeco.librealsense2.rs2_context;
import org.bytedeco.librealsense2.rs2_device;
import org.bytedeco.librealsense2.rs2_device_list;
import org.bytedeco.librealsense2.rs2_error;
import org.bytedeco.librealsense2.rs2_frame;
import org.bytedeco.librealsense2.rs2_options;
import org.bytedeco.librealsense2.rs2_pipeline;
import org.bytedeco.librealsense2.rs2_pipeline_profile;
import org.bytedeco.librealsense2.rs2_sensor;
import org.bytedeco.librealsense2.rs2_sensor_list;
import org.bytedeco.librealsense2.rs2_stream_profile;
import org.bytedeco.librealsense2.rs2_stream_profile_list;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.bytedeco.opencv.opencv_core.Size;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/RealSense2FrameGrabber.class */
public class RealSense2FrameGrabber extends FrameGrabber {
    private static FrameGrabber.Exception loadingException = null;
    private static final int defaultFrameRate = 30;
    private static final int defaultWidth = 640;
    private static final int defaultHeight = 480;
    private rs2_error error;
    private rs2_context context;
    private rs2_device device;
    private rs2_pipeline pipeline;
    private rs2_config config;
    private rs2_pipeline_profile pipelineProfile;
    private rs2_frame frameset;
    private int deviceNumber;
    private List<RealSenseStream> streams;
    private FrameConverter converter;

    public static void tryLoad() throws FrameGrabber.Exception {
        if (loadingException != null) {
            loadingException.printStackTrace();
            throw loadingException;
        }
        try {
            Loader.load(realsense2.class);
            System.out.println("RealSense2 devices found: " + getDeviceDescriptions().length);
        } catch (Throwable t) {
            FrameGrabber.Exception exception = new FrameGrabber.Exception("Failed to load " + RealSense2FrameGrabber.class, t);
            loadingException = exception;
            throw exception;
        }
    }

    public RealSense2FrameGrabber() throws FrameGrabber.Exception {
        this(0);
    }

    public RealSense2FrameGrabber(int deviceNumber) throws FrameGrabber.Exception {
        this.error = new rs2_error();
        this.streams = new ArrayList();
        this.converter = new OpenCVFrameConverter.ToIplImage();
        this.deviceNumber = deviceNumber;
        this.context = createContext();
    }

    public List<RealSense2DeviceInfo> getDeviceInfos() throws FrameGrabber.Exception {
        List<RealSense2DeviceInfo> devices = new ArrayList<>();
        rs2_device_list deviceList = createDeviceList();
        int count = org.bytedeco.librealsense2.global.realsense2.rs2_get_device_count(deviceList, this.error);
        checkError(this.error);
        for (int i = 0; i < count; i++) {
            rs2_device device = createDevice(deviceList, i);
            devices.add(new RealSense2DeviceInfo(getDeviceInfo(device, 0), getDeviceInfo(device, 1), getDeviceInfo(device, 2), toBoolean(getDeviceInfo(device, 6)), toBoolean(getDeviceInfo(device, 8))));
            org.bytedeco.librealsense2.global.realsense2.rs2_delete_device(device);
        }
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_device_list(deviceList);
        return devices;
    }

    public static String[] getDeviceDescriptions() throws FrameGrabber.Exception {
        RealSense2FrameGrabber rs2 = new RealSense2FrameGrabber();
        List<RealSense2DeviceInfo> infos = rs2.getDeviceInfos();
        rs2.release();
        String[] deviceDescriptions = new String[infos.size()];
        for (int i = 0; i < deviceDescriptions.length; i++) {
            RealSense2DeviceInfo info = infos.get(i);
            deviceDescriptions[i] = info.toString();
        }
        return deviceDescriptions;
    }

    public void disableAllStreams() {
        this.streams.clear();
    }

    public List<RealSenseStream> getEnabledStreams() {
        return this.streams;
    }

    public void enableStream(RealSenseStream stream) {
        this.streams.add(stream);
    }

    public void enableColorStream(int width, int height, int frameRate) {
        enableStream(new RealSenseStream(2, 0, new Size(width, height), frameRate, 6));
    }

    public void enableDepthStream(int width, int height, int frameRate) {
        enableStream(new RealSenseStream(1, 0, new Size(width, height), frameRate, 1));
    }

    public void enableIRStream(int width, int height, int frameRate, int index) {
        enableStream(new RealSenseStream(3, index, new Size(width, height), frameRate, 9));
    }

    public void enableIRStream(int width, int height, int frameRate) {
        enableIRStream(width, height, frameRate, 1);
    }

    public void open() throws FrameGrabber.Exception {
        if (getDeviceCount() <= 0) {
            throw new FrameGrabber.Exception("No realsense2 device is connected.");
        }
        rs2_device_list devices = createDeviceList();
        this.device = createDevice(devices, this.deviceNumber);
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_device_list(devices);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void start() throws FrameGrabber.Exception {
        if (this.device == null) {
            open();
        }
        this.pipeline = createPipeline();
        this.config = createConfig();
        if (this.streams.isEmpty()) {
            enableAllVideoStreams();
            Collections.sort(this.streams);
        }
        for (RealSenseStream stream : this.streams) {
            org.bytedeco.librealsense2.global.realsense2.rs2_config_enable_stream(this.config, stream.type, stream.index, stream.size.width(), stream.size.height(), stream.format, stream.frameRate, this.error);
            checkError(this.error);
        }
        RealSenseStream largestStream = getLargestStreamByArea();
        this.imageWidth = largestStream.size.width();
        this.imageHeight = largestStream.size.height();
        this.pipelineProfile = org.bytedeco.librealsense2.global.realsense2.rs2_pipeline_start_with_config(this.pipeline, this.config, this.error);
        checkError(this.error);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void stop() throws FrameGrabber.Exception {
        org.bytedeco.librealsense2.global.realsense2.rs2_pipeline_stop(this.pipeline, this.error);
        checkError(this.error);
        org.bytedeco.librealsense2.global.realsense2.rs2_release_frame(this.frameset);
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_pipeline_profile(this.pipelineProfile);
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_config(this.config);
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_pipeline(this.pipeline);
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_device(this.device);
        this.device = null;
    }

    private void readNextFrameSet() throws FrameGrabber.Exception {
        org.bytedeco.librealsense2.global.realsense2.rs2_release_frame(this.frameset);
        this.frameset = org.bytedeco.librealsense2.global.realsense2.rs2_pipeline_wait_for_frames(this.pipeline, 15000, this.error);
        checkError(this.error);
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void trigger() throws FrameGrabber.Exception {
        if (!this.triggerMode) {
            this.triggerMode = true;
        }
        readNextFrameSet();
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public Frame grab() throws FrameGrabber.Exception {
        int videoStreamId = Math.max(0, this.videoStream);
        RealSenseStream stream = this.streams.get(videoStreamId);
        switch (stream.type) {
            case 1:
                return grabDepth();
            case 3:
                return grabIR();
            default:
                return grabColor();
        }
    }

    public Frame grab(int streamType, int streamIndex, int iplDepth, int channels) throws FrameGrabber.Exception {
        if (!this.triggerMode) {
            readNextFrameSet();
        }
        return grabCVFrame(streamType, streamIndex, iplDepth, channels);
    }

    public float getDistance(int x, int y) throws FrameGrabber.Exception {
        rs2_frame frame = findFrameByStreamType(this.frameset, 1, 0);
        if (frame == null) {
            return -1.0f;
        }
        float distance = org.bytedeco.librealsense2.global.realsense2.rs2_depth_frame_get_distance(frame, x, y, this.error);
        checkError(this.error);
        org.bytedeco.librealsense2.global.realsense2.rs2_release_frame(frame);
        return distance;
    }

    public Frame grabColor() throws FrameGrabber.Exception {
        if (!this.triggerMode) {
            readNextFrameSet();
        }
        return grabCVFrame(2, 0, 8, 3);
    }

    public Frame grabDepth() throws FrameGrabber.Exception {
        if (!this.triggerMode) {
            readNextFrameSet();
        }
        return grabCVFrame(1, 0, 16, 1);
    }

    public Frame grabIR() throws FrameGrabber.Exception {
        return grabIR(0);
    }

    public Frame grabIR(int streamIndex) throws FrameGrabber.Exception {
        if (!this.triggerMode) {
            readNextFrameSet();
        }
        return grabCVFrame(3, streamIndex, 8, 1);
    }

    private RealSenseStream getLargestStreamByArea() {
        RealSenseStream largest = this.streams.get(0);
        for (RealSenseStream rs : this.streams) {
            if (rs.size.area() > largest.size.area()) {
                largest = rs;
            }
        }
        return largest;
    }

    private Frame grabCVFrame(int streamType, int streamIndex, int iplDepth, int iplChannels) throws FrameGrabber.Exception {
        rs2_frame frame = findFrameByStreamType(this.frameset, streamType, streamIndex);
        if (frame == null) {
            return null;
        }
        Pointer frameData = getFrameData(frame);
        Size size = getFrameSize(frame);
        IplImage image = IplImage.createHeader(size.width(), size.height(), iplDepth, iplChannels);
        opencv_core.cvSetData(image, frameData, ((size.width() * iplChannels) * iplDepth) / 8);
        Frame outputFrame = this.converter.convert(image);
        double timestamp = getFrameTimeStamp(frame);
        outputFrame.timestamp = Math.round(timestamp);
        org.bytedeco.librealsense2.global.realsense2.rs2_release_frame(frame);
        return outputFrame;
    }

    private rs2_frame findFrameByStreamType(rs2_frame frameset, int streamType, int index) throws FrameGrabber.Exception {
        rs2_frame result = null;
        int frameCount = org.bytedeco.librealsense2.global.realsense2.rs2_embedded_frames_count(frameset, this.error);
        checkError(this.error);
        int searchIndex = 0;
        for (int i = 0; i < frameCount; i++) {
            rs2_frame frame = org.bytedeco.librealsense2.global.realsense2.rs2_extract_frame(frameset, i, this.error);
            checkError(this.error);
            rs2_stream_profile streamProfile = getStreamProfile(frame);
            StreamProfileData streamProfileData = getStreamProfileData(streamProfile);
            if (streamType == streamProfileData.nativeStreamIndex.get()) {
                if (searchIndex == index) {
                    result = frame;
                    break;
                }
                searchIndex++;
            }
            org.bytedeco.librealsense2.global.realsense2.rs2_release_frame(frame);
        }
        return result;
    }

    @Override // org.bytedeco.javacv.FrameGrabber
    public void release() {
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_device(this.device);
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_context(this.context);
    }

    public void setSensorOption(Rs2SensorType sensorType, int optionIndex, boolean value) throws FrameGrabber.Exception {
        setSensorOption(sensorType, optionIndex, value ? 1.0f : 0.0f);
    }

    public void setSensorOption(Rs2SensorType sensorType, int optionIndex, float value) throws FrameGrabber.Exception {
        rs2_sensor[] sensors = getSensors(this.device);
        for (rs2_sensor sensor : sensors) {
            checkError(this.error);
            String name = getSensorInfo(sensor, 0);
            if (sensorType.getName().equals(name)) {
                rs2_options options = new rs2_options(sensor);
                setRs2Option(options, optionIndex, value);
            }
            org.bytedeco.librealsense2.global.realsense2.rs2_delete_sensor(sensor);
        }
    }

    private rs2_context createContext() throws FrameGrabber.Exception {
        rs2_context context = org.bytedeco.librealsense2.global.realsense2.rs2_create_context(25301, this.error);
        checkError(this.error);
        return context;
    }

    private rs2_device_list createDeviceList() throws FrameGrabber.Exception {
        rs2_device_list deviceList = org.bytedeco.librealsense2.global.realsense2.rs2_query_devices(this.context, this.error);
        checkError(this.error);
        return deviceList;
    }

    private rs2_device createDevice(rs2_device_list deviceList, int index) throws FrameGrabber.Exception {
        rs2_device device = org.bytedeco.librealsense2.global.realsense2.rs2_create_device(deviceList, index, this.error);
        checkError(this.error);
        return device;
    }

    private rs2_pipeline createPipeline() throws FrameGrabber.Exception {
        rs2_pipeline pipeline = org.bytedeco.librealsense2.global.realsense2.rs2_create_pipeline(this.context, this.error);
        checkError(this.error);
        return pipeline;
    }

    private rs2_config createConfig() throws FrameGrabber.Exception {
        rs2_config config = org.bytedeco.librealsense2.global.realsense2.rs2_create_config(this.error);
        checkError(this.error);
        return config;
    }

    private double getFrameTimeStamp(rs2_frame frame) throws FrameGrabber.Exception {
        double timestamp = org.bytedeco.librealsense2.global.realsense2.rs2_get_frame_timestamp(frame, this.error);
        checkError(this.error);
        return timestamp;
    }

    private int getDeviceCount() throws FrameGrabber.Exception {
        rs2_device_list deviceList = createDeviceList();
        int count = org.bytedeco.librealsense2.global.realsense2.rs2_get_device_count(deviceList, this.error);
        checkError(this.error);
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_device_list(deviceList);
        return count;
    }

    private String getDeviceInfo(rs2_device device, int info) throws FrameGrabber.Exception {
        rs2_error error = new rs2_error();
        boolean isSupported = toBoolean(org.bytedeco.librealsense2.global.realsense2.rs2_supports_device_info(device, info, error));
        checkError(error);
        if (!isSupported) {
            return null;
        }
        String infoText = org.bytedeco.librealsense2.global.realsense2.rs2_get_device_info(device, info, error).getString();
        checkError(error);
        return infoText;
    }

    private String getSensorInfo(rs2_sensor sensor, int info) throws FrameGrabber.Exception {
        rs2_error error = new rs2_error();
        boolean isSupported = toBoolean(org.bytedeco.librealsense2.global.realsense2.rs2_supports_sensor_info(sensor, info, error));
        checkError(error);
        if (!isSupported) {
            return null;
        }
        String infoText = org.bytedeco.librealsense2.global.realsense2.rs2_get_sensor_info(sensor, info, error).getString();
        checkError(error);
        return infoText;
    }

    private Pointer getFrameData(rs2_frame frame) throws FrameGrabber.Exception {
        Pointer frameData = org.bytedeco.librealsense2.global.realsense2.rs2_get_frame_data(frame, this.error);
        checkError(this.error);
        return frameData;
    }

    private Size getFrameSize(rs2_frame frame) throws FrameGrabber.Exception {
        int width = org.bytedeco.librealsense2.global.realsense2.rs2_get_frame_width(frame, this.error);
        checkError(this.error);
        int height = org.bytedeco.librealsense2.global.realsense2.rs2_get_frame_height(frame, this.error);
        checkError(this.error);
        return new Size(width, height);
    }

    private rs2_stream_profile getStreamProfile(rs2_frame frame) throws FrameGrabber.Exception {
        rs2_stream_profile streamProfile = org.bytedeco.librealsense2.global.realsense2.rs2_get_frame_stream_profile(frame, this.error);
        checkError(this.error);
        return streamProfile;
    }

    private StreamProfileData getStreamProfileData(rs2_stream_profile streamProfile) throws FrameGrabber.Exception {
        StreamProfileData profileData = new StreamProfileData();
        if (isStreamProfile(streamProfile, 15)) {
            VideoStreamProfileData videoStreamProfileData = new VideoStreamProfileData();
            org.bytedeco.librealsense2.global.realsense2.rs2_get_video_stream_resolution(streamProfile, videoStreamProfileData.width, videoStreamProfileData.height, this.error);
            checkError(this.error);
            profileData = videoStreamProfileData;
        }
        org.bytedeco.librealsense2.global.realsense2.rs2_get_stream_profile_data(streamProfile, profileData.nativeStreamIndex, profileData.nativeFormatIndex, profileData.index, profileData.uniqueId, profileData.frameRate, this.error);
        checkError(this.error);
        return profileData;
    }

    private boolean isSensorExtendableTo(rs2_sensor sensor, int extension) throws FrameGrabber.Exception {
        boolean isExtandable = toBoolean(org.bytedeco.librealsense2.global.realsense2.rs2_is_sensor_extendable_to(sensor, extension, this.error));
        checkError(this.error);
        return isExtandable;
    }

    private boolean isStreamProfile(rs2_stream_profile profile, int type) throws FrameGrabber.Exception {
        boolean isOfType = toBoolean(org.bytedeco.librealsense2.global.realsense2.rs2_stream_profile_is(profile, type, this.error));
        checkError(this.error);
        return isOfType;
    }

    private boolean matchesVideoStreamProfile(rs2_stream_profile profile, int streamType, int streamFormat, int frameRate, int width, int height) throws FrameGrabber.Exception {
        VideoStreamProfileData data = (VideoStreamProfileData) getStreamProfileData(profile);
        return streamType == data.nativeStreamIndex.get() && streamFormat == data.nativeFormatIndex.get() && frameRate == data.frameRate.get() && width == data.width.get() && height == data.height.get();
    }

    private void setRs2Option(rs2_options options, int optionIndex, float value) throws FrameGrabber.Exception {
        boolean isSupported = toBoolean(org.bytedeco.librealsense2.global.realsense2.rs2_supports_option(options, optionIndex, this.error));
        checkError(this.error);
        if (!isSupported) {
            throw new FrameGrabber.Exception("Option " + optionIndex + " is not supported!");
        }
        org.bytedeco.librealsense2.global.realsense2.rs2_set_option(options, optionIndex, value, this.error);
        checkError(this.error);
    }

    private rs2_sensor[] getSensors(rs2_device device) throws FrameGrabber.Exception {
        rs2_sensor_list sensorList = org.bytedeco.librealsense2.global.realsense2.rs2_query_sensors(device, this.error);
        checkError(this.error);
        int sensorCount = org.bytedeco.librealsense2.global.realsense2.rs2_get_sensors_count(sensorList, this.error);
        checkError(this.error);
        rs2_sensor[] sensors = new rs2_sensor[sensorCount];
        for (int i = 0; i < sensorCount; i++) {
            rs2_sensor sensor = org.bytedeco.librealsense2.global.realsense2.rs2_create_sensor(sensorList, i, this.error);
            checkError(this.error);
            sensors[i] = sensor;
        }
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_sensor_list(sensorList);
        return sensors;
    }

    private rs2_stream_profile[] getStreamProfiles(rs2_sensor sensor) throws FrameGrabber.Exception {
        rs2_stream_profile_list streamList = org.bytedeco.librealsense2.global.realsense2.rs2_get_stream_profiles(sensor, this.error);
        checkError(this.error);
        int streamProfileCount = org.bytedeco.librealsense2.global.realsense2.rs2_get_stream_profiles_count(streamList, this.error);
        checkError(this.error);
        rs2_stream_profile[] profiles = new rs2_stream_profile[streamProfileCount];
        for (int i = 0; i < streamProfileCount; i++) {
            rs2_stream_profile profile = org.bytedeco.librealsense2.global.realsense2.rs2_get_stream_profile(streamList, i, this.error);
            checkError(this.error);
            profiles[i] = profile;
        }
        org.bytedeco.librealsense2.global.realsense2.rs2_delete_stream_profiles_list(streamList);
        return profiles;
    }

    private void enableAllVideoStreams() throws FrameGrabber.Exception {
        for (rs2_sensor sensor : getSensors(this.device)) {
            if (!isSensorExtendableTo(sensor, 5)) {
                org.bytedeco.librealsense2.global.realsense2.rs2_delete_sensor(sensor);
            } else {
                for (rs2_stream_profile profile : getStreamProfiles(sensor)) {
                    int rsFrameRate = this.frameRate > 0.0d ? (int) this.frameRate : 30;
                    int rsWidth = this.imageWidth > 0 ? this.imageWidth : defaultWidth;
                    int rsHeight = this.imageWidth > 0 ? this.imageWidth : defaultHeight;
                    if (matchesVideoStreamProfile(profile, 1, 1, rsFrameRate, rsWidth, rsHeight)) {
                        enableDepthStream(this.imageWidth, this.imageHeight, rsFrameRate);
                    } else if (matchesVideoStreamProfile(profile, 2, 5, rsFrameRate, rsWidth, rsHeight)) {
                        enableColorStream(this.imageWidth, this.imageHeight, rsFrameRate);
                    } else if (matchesVideoStreamProfile(profile, 3, 9, rsFrameRate, rsWidth, rsHeight)) {
                        enableIRStream(this.imageWidth, this.imageHeight, rsFrameRate);
                    }
                }
                org.bytedeco.librealsense2.global.realsense2.rs2_delete_sensor(sensor);
            }
        }
    }

    private static void checkError(rs2_error e) throws FrameGrabber.Exception {
        if (!e.isNull()) {
            throw new FrameGrabber.Exception(String.format("rs_error was raised when calling %s(%s):\n%s\n", org.bytedeco.librealsense2.global.realsense2.rs2_get_failed_function(e).getString(), org.bytedeco.librealsense2.global.realsense2.rs2_get_failed_args(e).getString(), org.bytedeco.librealsense2.global.realsense2.rs2_get_error_message(e).getString()));
        }
    }

    private static boolean toBoolean(int value) {
        return value >= 1;
    }

    private static boolean toBoolean(String value) {
        if (value == null) {
            return false;
        }
        return value.equals("YES");
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/RealSense2FrameGrabber$StreamProfileData.class */
    static class StreamProfileData {
        IntPointer nativeStreamIndex = new IntPointer(1);
        IntPointer nativeFormatIndex = new IntPointer(1);
        IntPointer index = new IntPointer(1);
        IntPointer uniqueId = new IntPointer(1);
        IntPointer frameRate = new IntPointer(1);

        StreamProfileData() {
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/RealSense2FrameGrabber$VideoStreamProfileData.class */
    static class VideoStreamProfileData extends StreamProfileData {
        IntPointer width = new IntPointer(1);
        IntPointer height = new IntPointer(1);

        VideoStreamProfileData() {
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/RealSense2FrameGrabber$RealSenseStream.class */
    public static class RealSenseStream implements Comparable<RealSenseStream> {
        private int type;
        private int index;
        private Size size;
        private int frameRate;
        private int format;

        public RealSenseStream(int type, int index, Size size, int frameRate, int format) {
            this.type = type;
            this.index = index;
            this.size = size;
            this.frameRate = frameRate;
            this.format = format;
        }

        public int getType() {
            return this.type;
        }

        public int getIndex() {
            return this.index;
        }

        public Size getSize() {
            return this.size;
        }

        public int getFrameRate() {
            return this.frameRate;
        }

        public int getFormat() {
            return this.format;
        }

        @Override // java.lang.Comparable
        public int compareTo(RealSenseStream o) {
            return Integer.compare(getType(), o.getType());
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/RealSense2FrameGrabber$RealSense2DeviceInfo.class */
    public static class RealSense2DeviceInfo {
        private String name;
        private String serialNumber;
        private String firmware;
        private boolean inAdvancedMode;
        private boolean locked;

        RealSense2DeviceInfo(String name, String serialNumber, String firmware, boolean inAdvancedMode, boolean locked) {
            this.name = name;
            this.serialNumber = serialNumber;
            this.firmware = firmware;
            this.inAdvancedMode = inAdvancedMode;
            this.locked = locked;
        }

        public String getName() {
            return this.name;
        }

        public String getSerialNumber() {
            return this.serialNumber;
        }

        public String getFirmware() {
            return this.firmware;
        }

        public boolean isInAdvancedMode() {
            return this.inAdvancedMode;
        }

        public boolean isLocked() {
            return this.locked;
        }

        public String toString() {
            return String.format("%s", this.name);
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/RealSense2FrameGrabber$Rs2SensorType.class */
    public enum Rs2SensorType {
        StereoModule("Stereo Module"),
        RGBCamera("RGB Camera");

        private String name;

        Rs2SensorType(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }
    }
}
