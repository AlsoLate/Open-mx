package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVDictionaryEntry.class */
@Properties(inherit = {avutil.class})
public class AVDictionaryEntry extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"char*"})
    public native BytePointer key();

    public native AVDictionaryEntry key(BytePointer bytePointer);

    @Cast({"char*"})
    public native BytePointer value();

    public native AVDictionaryEntry value(BytePointer bytePointer);

    static {
        Loader.load();
    }

    public AVDictionaryEntry() {
        super((Pointer) null);
        allocate();
    }

    public AVDictionaryEntry(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVDictionaryEntry(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDictionaryEntry position(long position) {
        return (AVDictionaryEntry) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVDictionaryEntry getPointer(long i) {
        return (AVDictionaryEntry) new AVDictionaryEntry(this).offsetAddress(i);
    }
}
