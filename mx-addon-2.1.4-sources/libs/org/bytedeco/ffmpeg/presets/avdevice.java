package org.bytedeco.ffmpeg.presets;

import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.tools.Info;
import org.bytedeco.javacpp.tools.InfoMap;
import org.bytedeco.javacpp.tools.InfoMapper;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/presets/avdevice.class */
@Properties(inherit = {avfilter.class}, target = "org.bytedeco.ffmpeg.avdevice", global = "org.bytedeco.ffmpeg.global.avdevice", value = {@Platform(cinclude = {"<libavdevice/avdevice.h>", "<libavdevice/version_major.h>", "<libavdevice/version.h>"}, link = {"avdevice@.61"}), @Platform(value = {"windows"}, preload = {"avdevice-61"})})
public class avdevice implements InfoMapper {
    @Override // org.bytedeco.javacpp.tools.InfoMapper
    public void map(InfoMap infoMap) {
        infoMap.putFirst(new Info("AVDeviceInfoList").pointerTypes("AVDeviceInfoList")).putFirst(new Info("AVDeviceCapabilitiesQuery").pointerTypes("AVDeviceCapabilitiesQuery")).put(new Info("LIBAVDEVICE_VERSION").cppTypes(new String[0])).put(new Info("LIBAVDEVICE_VERSION_INT", "LIBAVDEVICE_IDENT").translate(false)).put(new Info("FF_API_DEVICE_CAPABILITIES", "FF_API_BKTR_DEVICE", "FF_API_OPENGL_DEVICE", "FF_API_SDL2_DEVICE").define().translate().cppTypes("bool")).put(new Info("av_device_capabilities").skip());
    }
}
