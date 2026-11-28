package org.bytedeco.ffmpeg.presets;

import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.tools.Info;
import org.bytedeco.javacpp.tools.InfoMap;
import org.bytedeco.javacpp.tools.InfoMapper;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/presets/postproc.class */
@Properties(inherit = {avutil.class}, target = "org.bytedeco.ffmpeg.postproc", global = "org.bytedeco.ffmpeg.global.postproc", value = {@Platform(cinclude = {"<libpostproc/postprocess.h>", "<libpostproc/version_major.h>", "<libpostproc/version.h>"}, link = {"postproc@.58"}, extension = {"-gpl"}), @Platform(value = {"windows"}, preload = {"postproc-58"}, extension = {"-gpl"})})
public class postproc implements InfoMapper {
    @Override // org.bytedeco.javacpp.tools.InfoMapper
    public void map(InfoMap infoMap) {
        infoMap.put(new Info("QP_STORE_T").cppTypes(new String[0]).valueTypes("byte").pointerTypes("BytePointer")).put(new Info("LIBPOSTPROC_VERSION").cppTypes(new String[0])).put(new Info("LIBPOSTPROC_VERSION_INT", "LIBPOSTPROC_BUILD", "LIBPOSTPROC_IDENT").skip()).put(new Info("LIBPOSTPROC_VERSION_INT < (52<<16)").define(false));
    }
}
