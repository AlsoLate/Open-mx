package org.bytedeco.javacpp;

import java.nio.DoubleBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/DoublePointer.class */
@Properties(inherit = {javacpp.class})
public class DoublePointer extends Pointer {
    private static final Logger logger = Logger.create(DoublePointer.class);

    private native void allocateArray(long j);

    public native double get(long j);

    public native DoublePointer put(long j, double d);

    public native DoublePointer get(double[] dArr, int i, int i2);

    public native DoublePointer put(double[] dArr, int i, int i2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load DoublePointer: " + t);
            }
        }
    }

    public DoublePointer(double... array) {
        this(array.length);
        put(array);
    }

    public DoublePointer(DoubleBuffer buffer) {
        super(buffer);
        if (buffer != null && !buffer.isDirect() && buffer.hasArray()) {
            double[] array = buffer.array();
            allocateArray(array.length - buffer.arrayOffset());
            put(array, buffer.arrayOffset(), array.length - buffer.arrayOffset());
            position(buffer.position());
            limit(buffer.limit());
        }
    }

    public DoublePointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new DoublePointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public DoublePointer() {
    }

    public DoublePointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public DoublePointer position(long position) {
        return (DoublePointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public DoublePointer limit(long limit) {
        return (DoublePointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public DoublePointer capacity(long capacity) {
        return (DoublePointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == DoublePointer.class) {
            return 8;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public DoublePointer getPointer(long i) {
        return (DoublePointer) new DoublePointer(this).offsetAddress(i);
    }

    public double get() {
        return get(0L);
    }

    public DoublePointer put(double d) {
        return put(0L, d);
    }

    public DoublePointer get(double[] array) {
        return get(array, 0, array.length);
    }

    public DoublePointer put(double... array) {
        return put(array, 0, array.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final DoubleBuffer asBuffer() {
        return asByteBuffer().asDoubleBuffer();
    }
}
