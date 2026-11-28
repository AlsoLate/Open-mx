package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVHWDeviceContext.class */
@Properties(inherit = {avutil.class})
public class AVHWDeviceContext extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVHWDeviceContext av_class(AVClass aVClass);

    @Cast({"AVHWDeviceType"})
    public native int type();

    public native AVHWDeviceContext type(int i);

    public native Pointer hwctx();

    public native AVHWDeviceContext hwctx(Pointer pointer);

    @Name({"free"})
    public native Free_AVHWDeviceContext _free();

    public native AVHWDeviceContext _free(Free_AVHWDeviceContext free_AVHWDeviceContext);

    public native Pointer user_opaque();

    public native AVHWDeviceContext user_opaque(Pointer pointer);

    static {
        Loader.load();
    }

    public AVHWDeviceContext() {
        super((Pointer) null);
        allocate();
    }

    public AVHWDeviceContext(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVHWDeviceContext(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHWDeviceContext position(long position) {
        return (AVHWDeviceContext) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHWDeviceContext getPointer(long i) {
        return (AVHWDeviceContext) new AVHWDeviceContext(this).offsetAddress(i);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVHWDeviceContext$Free_AVHWDeviceContext.class */
    public static class Free_AVHWDeviceContext extends FunctionPointer {
        private native void allocate();

        public native void call(AVHWDeviceContext aVHWDeviceContext);

        static {
            Loader.load();
        }

        public Free_AVHWDeviceContext(Pointer p) {
            super(p);
        }

        protected Free_AVHWDeviceContext() {
            allocate();
        }
    }
}
