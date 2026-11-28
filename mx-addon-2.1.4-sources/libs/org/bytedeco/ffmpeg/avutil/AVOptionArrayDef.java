package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVOptionArrayDef.class */
@Properties(inherit = {avutil.class})
public class AVOptionArrayDef extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer def();

    public native AVOptionArrayDef def(BytePointer bytePointer);

    @Cast({"unsigned"})
    public native int size_min();

    public native AVOptionArrayDef size_min(int i);

    @Cast({"unsigned"})
    public native int size_max();

    public native AVOptionArrayDef size_max(int i);

    @Cast({"char"})
    public native byte sep();

    public native AVOptionArrayDef sep(byte b);

    static {
        Loader.load();
    }

    public AVOptionArrayDef() {
        super((Pointer) null);
        allocate();
    }

    public AVOptionArrayDef(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVOptionArrayDef(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOptionArrayDef position(long position) {
        return (AVOptionArrayDef) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVOptionArrayDef getPointer(long i) {
        return (AVOptionArrayDef) new AVOptionArrayDef(this).offsetAddress(i);
    }
}
