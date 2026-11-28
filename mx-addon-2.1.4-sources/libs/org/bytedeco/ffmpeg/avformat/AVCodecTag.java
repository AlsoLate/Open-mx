package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVCodecTag.class */
@Opaque
@Properties(inherit = {avformat.class})
public class AVCodecTag extends Pointer {
    public AVCodecTag() {
        super((Pointer) null);
    }

    public AVCodecTag(Pointer p) {
        super(p);
    }
}
