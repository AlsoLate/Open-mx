package org.bytedeco.javacpp;

import java.nio.FloatBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/FloatPointer.class */
@Properties(inherit = {javacpp.class})
public class FloatPointer extends Pointer {
    private static final Logger logger = Logger.create(FloatPointer.class);

    private native void allocateArray(long j);

    public native float get(long j);

    public native FloatPointer put(long j, float f);

    public native FloatPointer get(float[] fArr, int i, int i2);

    public native FloatPointer put(float[] fArr, int i, int i2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load FloatPointer: " + t);
            }
        }
    }

    public FloatPointer(float... array) {
        this(array.length);
        put(array);
    }

    public FloatPointer(FloatBuffer buffer) {
        super(buffer);
        if (buffer != null && !buffer.isDirect() && buffer.hasArray()) {
            float[] array = buffer.array();
            allocateArray(array.length - buffer.arrayOffset());
            put(array, buffer.arrayOffset(), array.length - buffer.arrayOffset());
            position(buffer.position());
            limit(buffer.limit());
        }
    }

    public FloatPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new FloatPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public FloatPointer() {
    }

    public FloatPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FloatPointer position(long position) {
        return (FloatPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FloatPointer limit(long limit) {
        return (FloatPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FloatPointer capacity(long capacity) {
        return (FloatPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == FloatPointer.class) {
            return 4;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FloatPointer getPointer(long i) {
        return (FloatPointer) new FloatPointer(this).offsetAddress(i);
    }

    public float get() {
        return get(0L);
    }

    public FloatPointer put(float f) {
        return put(0L, f);
    }

    public FloatPointer get(float[] array) {
        return get(array, 0, array.length);
    }

    public FloatPointer put(float... array) {
        return put(array, 0, array.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final FloatBuffer asBuffer() {
        return asByteBuffer().asFloatBuffer();
    }
}
