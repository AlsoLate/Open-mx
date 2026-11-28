package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/FFTContext.class */
@Opaque
@Properties(inherit = {avcodec.class})
public class FFTContext extends Pointer {
    public FFTContext() {
        super((Pointer) null);
    }

    public FFTContext(Pointer p) {
        super(p);
    }
}
