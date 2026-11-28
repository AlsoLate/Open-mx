package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVHMAC.class */
@Opaque
@Properties(inherit = {avutil.class})
public class AVHMAC extends Pointer {
    public AVHMAC() {
        super((Pointer) null);
    }

    public AVHMAC(Pointer p) {
        super(p);
    }
}
