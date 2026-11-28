package org.bytedeco.ffmpeg;

import org.bytedeco.ffmpeg.presets.avdevice;
import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/ffprobe.class */
@Properties(inherit = {avdevice.class, avfilter.class}, value = {@Platform(executable = {"ffprobe"})})
public class ffprobe {
    static {
        Loader.load();
    }
}
