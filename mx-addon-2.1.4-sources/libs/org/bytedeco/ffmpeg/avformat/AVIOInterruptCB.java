package org.bytedeco.ffmpeg.avformat;

import org.bytedeco.ffmpeg.presets.avformat;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVIOInterruptCB.class */
@Properties(inherit = {avformat.class})
public class AVIOInterruptCB extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native Callback_Pointer callback();

    public native AVIOInterruptCB callback(Callback_Pointer callback_Pointer);

    public native Pointer opaque();

    public native AVIOInterruptCB opaque(Pointer pointer);

    static {
        Loader.load();
    }

    public AVIOInterruptCB() {
        super((Pointer) null);
        allocate();
    }

    public AVIOInterruptCB(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVIOInterruptCB(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVIOInterruptCB position(long position) {
        return (AVIOInterruptCB) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVIOInterruptCB getPointer(long i) {
        return (AVIOInterruptCB) new AVIOInterruptCB(this).offsetAddress(i);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avformat/AVIOInterruptCB$Callback_Pointer.class */
    public static class Callback_Pointer extends FunctionPointer {
        private native void allocate();

        public native int call(Pointer pointer);

        static {
            Loader.load();
        }

        public Callback_Pointer(Pointer p) {
            super(p);
        }

        protected Callback_Pointer() {
            allocate();
        }
    }
}
