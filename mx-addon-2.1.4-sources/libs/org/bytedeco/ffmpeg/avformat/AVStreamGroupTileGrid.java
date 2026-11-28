package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.avutil.AVClass;
import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVStreamGroupTileGrid.class */
@Properties(inherit = {avformat.class})
public class AVStreamGroupTileGrid extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVStreamGroupTileGrid av_class(AVClass aVClass);

    @Cast({"unsigned int"})
    public native int nb_tiles();

    public native AVStreamGroupTileGrid nb_tiles(int i);

    public native int coded_width();

    public native AVStreamGroupTileGrid coded_width(int i);

    public native int coded_height();

    public native AVStreamGroupTileGrid coded_height(int i);

    @Cast({"unsigned int"})
    @Name({"offsets", ".idx"})
    public native int offsets_idx(int i);

    public native AVStreamGroupTileGrid offsets_idx(int i, int i2);

    @Name({"offsets", ".horizontal"})
    public native int offsets_horizontal(int i);

    public native AVStreamGroupTileGrid offsets_horizontal(int i, int i2);

    @Name({"offsets", ".vertical"})
    public native int offsets_vertical(int i);

    public native AVStreamGroupTileGrid offsets_vertical(int i, int i2);

    @Cast({"uint8_t"})
    public native byte background(int i);

    public native AVStreamGroupTileGrid background(int i, byte b);

    @MemberGetter
    @Cast({"uint8_t*"})
    public native BytePointer background();

    public native int horizontal_offset();

    public native AVStreamGroupTileGrid horizontal_offset(int i);

    public native int vertical_offset();

    public native AVStreamGroupTileGrid vertical_offset(int i);

    public native int width();

    public native AVStreamGroupTileGrid width(int i);

    public native int height();

    public native AVStreamGroupTileGrid height(int i);

    static {
        Loader.load();
    }

    public AVStreamGroupTileGrid() {
        super((Pointer) null);
        allocate();
    }

    public AVStreamGroupTileGrid(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVStreamGroupTileGrid(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVStreamGroupTileGrid position(long position) {
        return (AVStreamGroupTileGrid) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVStreamGroupTileGrid getPointer(long i) {
        return (AVStreamGroupTileGrid) new AVStreamGroupTileGrid(this).offsetAddress(i);
    }
}
