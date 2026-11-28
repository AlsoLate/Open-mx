package org.bytedeco.ffmpeg.swresample;

import org.bytedeco.ffmpeg.presets.swresample;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/swresample/SwrContext.class */
@Opaque
@Properties(inherit = {swresample.class})
public class SwrContext extends Pointer {
    public SwrContext() {
        super((Pointer) null);
    }

    public SwrContext(Pointer p) {
        super(p);
    }
}
