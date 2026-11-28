package org.bytedeco.ffmpeg.presets;

import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.tools.Info;
import org.bytedeco.javacpp.tools.InfoMap;
import org.bytedeco.javacpp.tools.InfoMapper;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/presets/swscale.class */
@Properties(inherit = {avutil.class}, target = "org.bytedeco.ffmpeg.swscale", global = "org.bytedeco.ffmpeg.global.swscale", value = {@Platform(cinclude = {"<libswscale/swscale.h>", "<libswscale/version_major.h>", "<libswscale/version.h>"}, link = {"swscale@.8"}), @Platform(value = {"windows"}, preload = {"swscale-8"})})
public class swscale implements InfoMapper {
    @Override // org.bytedeco.javacpp.tools.InfoMapper
    public void map(InfoMap infoMap) {
        infoMap.put(new Info("LIBSWSCALE_VERSION").cppTypes(new String[0])).put(new Info("LIBSWSCALE_VERSION_INT", "LIBSWSCALE_IDENT").translate(false));
    }
}
