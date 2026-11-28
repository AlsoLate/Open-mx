package org.bytedeco.ffmpeg.swscale;

import org.bytedeco.ffmpeg.presets.swscale;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/swscale/SwsVector.class */
@Properties(inherit = {swscale.class})
public class SwsVector extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native DoublePointer coeff();

    public native SwsVector coeff(DoublePointer doublePointer);

    public native int length();

    public native SwsVector length(int i);

    static {
        Loader.load();
    }

    public SwsVector() {
        super((Pointer) null);
        allocate();
    }

    public SwsVector(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public SwsVector(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SwsVector position(long position) {
        return (SwsVector) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SwsVector getPointer(long i) {
        return (SwsVector) new SwsVector(this).offsetAddress(i);
    }
}
