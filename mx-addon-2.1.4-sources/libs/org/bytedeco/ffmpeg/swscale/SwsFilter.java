package org.bytedeco.ffmpeg.swscale;

import org.bytedeco.ffmpeg.presets.swscale;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/swscale/SwsFilter.class */
@Properties(inherit = {swscale.class})
public class SwsFilter extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native SwsVector lumH();

    public native SwsFilter lumH(SwsVector swsVector);

    public native SwsVector lumV();

    public native SwsFilter lumV(SwsVector swsVector);

    public native SwsVector chrH();

    public native SwsFilter chrH(SwsVector swsVector);

    public native SwsVector chrV();

    public native SwsFilter chrV(SwsVector swsVector);

    static {
        Loader.load();
    }

    public SwsFilter() {
        super((Pointer) null);
        allocate();
    }

    public SwsFilter(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public SwsFilter(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SwsFilter position(long position) {
        return (SwsFilter) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SwsFilter getPointer(long i) {
        return (SwsFilter) new SwsFilter(this).offsetAddress(i);
    }
}
