package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVThreadMessageQueue.class */
@Opaque
@Properties(inherit = {avutil.class})
public class AVThreadMessageQueue extends Pointer {
    public AVThreadMessageQueue() {
        super((Pointer) null);
    }

    public AVThreadMessageQueue(Pointer p) {
        super(p);
    }
}
