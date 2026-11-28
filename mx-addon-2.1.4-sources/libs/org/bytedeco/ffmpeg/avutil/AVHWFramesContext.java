package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVHWFramesContext.class */
@Properties(inherit = {avutil.class})
public class AVHWFramesContext extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Const
    public native AVClass av_class();

    public native AVHWFramesContext av_class(AVClass aVClass);

    public native AVBufferRef device_ref();

    public native AVHWFramesContext device_ref(AVBufferRef aVBufferRef);

    public native AVHWDeviceContext device_ctx();

    public native AVHWFramesContext device_ctx(AVHWDeviceContext aVHWDeviceContext);

    public native Pointer hwctx();

    public native AVHWFramesContext hwctx(Pointer pointer);

    @Name({"free"})
    public native Free_AVHWFramesContext _free();

    public native AVHWFramesContext _free(Free_AVHWFramesContext free_AVHWFramesContext);

    public native Pointer user_opaque();

    public native AVHWFramesContext user_opaque(Pointer pointer);

    public native AVBufferPool pool();

    public native AVHWFramesContext pool(AVBufferPool aVBufferPool);

    public native int initial_pool_size();

    public native AVHWFramesContext initial_pool_size(int i);

    @Cast({"AVPixelFormat"})
    public native int format();

    public native AVHWFramesContext format(int i);

    @Cast({"AVPixelFormat"})
    public native int sw_format();

    public native AVHWFramesContext sw_format(int i);

    public native int width();

    public native AVHWFramesContext width(int i);

    public native int height();

    public native AVHWFramesContext height(int i);

    static {
        Loader.load();
    }

    public AVHWFramesContext() {
        super((Pointer) null);
        allocate();
    }

    public AVHWFramesContext(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVHWFramesContext(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHWFramesContext position(long position) {
        return (AVHWFramesContext) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVHWFramesContext getPointer(long i) {
        return (AVHWFramesContext) new AVHWFramesContext(this).offsetAddress(i);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVHWFramesContext$Free_AVHWFramesContext.class */
    public static class Free_AVHWFramesContext extends FunctionPointer {
        private native void allocate();

        public native void call(AVHWFramesContext aVHWFramesContext);

        static {
            Loader.load();
        }

        public Free_AVHWFramesContext(Pointer p) {
            super(p);
        }

        protected Free_AVHWFramesContext() {
            allocate();
        }
    }
}
