package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVStreamGroup.class */
@Properties(inherit = {avformat.class})
public class AVStreamGroup extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVStreamGroup av_class(AVClass aVClass);

    public native Pointer priv_data();

    public native AVStreamGroup priv_data(Pointer pointer);

    @Cast({"unsigned int"})
    public native int index();

    public native AVStreamGroup index(int i);

    @Cast({"int64_t"})
    public native long id();

    public native AVStreamGroup id(long j);

    @Cast({"AVStreamGroupParamsType"})
    public native int type();

    public native AVStreamGroup type(int i);

    @Name({"params.iamf_audio_element"})
    public native AVIAMFAudioElement params_iamf_audio_element();

    public native AVStreamGroup params_iamf_audio_element(AVIAMFAudioElement aVIAMFAudioElement);

    @Name({"params.iamf_mix_presentation"})
    public native AVIAMFMixPresentation params_iamf_mix_presentation();

    public native AVStreamGroup params_iamf_mix_presentation(AVIAMFMixPresentation aVIAMFMixPresentation);

    @Name({"params.tile_grid"})
    public native AVStreamGroupTileGrid params_tile_grid();

    public native AVStreamGroup params_tile_grid(AVStreamGroupTileGrid aVStreamGroupTileGrid);

    @Name({"params.lcevc"})
    public native AVStreamGroupLCEVC params_lcevc();

    public native AVStreamGroup params_lcevc(AVStreamGroupLCEVC aVStreamGroupLCEVC);

    public native AVDictionary metadata();

    public native AVStreamGroup metadata(AVDictionary aVDictionary);

    @Cast({"unsigned int"})
    public native int nb_streams();

    public native AVStreamGroup nb_streams(int i);

    public native AVStream streams(int i);

    public native AVStreamGroup streams(int i, AVStream aVStream);

    @Cast({"AVStream**"})
    public native PointerPointer streams();

    public native AVStreamGroup streams(PointerPointer pointerPointer);

    public native int disposition();

    public native AVStreamGroup disposition(int i);

    static {
        Loader.load();
    }

    public AVStreamGroup() {
        super((Pointer) null);
        allocate();
    }

    public AVStreamGroup(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVStreamGroup(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVStreamGroup position(long position) {
        return (AVStreamGroup) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVStreamGroup getPointer(long i) {
        return (AVStreamGroup) new AVStreamGroup(this).offsetAddress(i);
    }
}
