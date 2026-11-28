package org.bytedeco.ffmpeg.postproc;

import org.bytedeco.ffmpeg.presets.postproc;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/postproc/pp_mode.class */
@Opaque
@Properties(inherit = {postproc.class})
public class pp_mode extends Pointer {
    public pp_mode() {
        super((Pointer) null);
    }

    public pp_mode(Pointer p) {
        super(p);
    }
}
