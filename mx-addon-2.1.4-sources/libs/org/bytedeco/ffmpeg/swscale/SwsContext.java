package org.bytedeco.ffmpeg.swscale;

import org.bytedeco.ffmpeg.presets.swscale;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/swscale/SwsContext.class */
@Opaque
@Properties(inherit = {swscale.class})
public class SwsContext extends Pointer {
    public SwsContext() {
        super((Pointer) null);
    }

    public SwsContext(Pointer p) {
        super(p);
    }
}
