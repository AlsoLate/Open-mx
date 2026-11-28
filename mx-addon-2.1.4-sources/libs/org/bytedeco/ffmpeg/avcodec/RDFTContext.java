package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/RDFTContext.class */
@Opaque
@Properties(inherit = {avcodec.class})
public class RDFTContext extends Pointer {
    public RDFTContext() {
        super((Pointer) null);
    }

    public RDFTContext(Pointer p) {
        super(p);
    }
}
