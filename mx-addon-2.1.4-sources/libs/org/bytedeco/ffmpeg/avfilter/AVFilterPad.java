package org.bytedeco.ffmpeg.avfilter;

import org.bytedeco.ffmpeg.presets.avfilter;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avfilter/AVFilterPad.class */
@Opaque
@Properties(inherit = {avfilter.class})
public class AVFilterPad extends Pointer {
    public AVFilterPad() {
        super((Pointer) null);
    }

    public AVFilterPad(Pointer p) {
        super(p);
    }
}
