package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVStreamGroupLCEVC.class */
@Properties(inherit = {avformat.class})
public class AVStreamGroupLCEVC extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVStreamGroupLCEVC av_class(AVClass aVClass);

    @Cast({"unsigned int"})
    public native int lcevc_index();

    public native AVStreamGroupLCEVC lcevc_index(int i);

    public native int width();

    public native AVStreamGroupLCEVC width(int i);

    public native int height();

    public native AVStreamGroupLCEVC height(int i);

    static {
        Loader.load();
    }

    public AVStreamGroupLCEVC() {
        super((Pointer) null);
        allocate();
    }

    public AVStreamGroupLCEVC(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVStreamGroupLCEVC(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVStreamGroupLCEVC position(long position) {
        return (AVStreamGroupLCEVC) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVStreamGroupLCEVC getPointer(long i) {
        return (AVStreamGroupLCEVC) new AVStreamGroupLCEVC(this).offsetAddress(i);
    }
}
