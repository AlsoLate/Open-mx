package org.bytedeco.javacpp;

import java.nio.LongBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/LongPointer.class */
@Properties(inherit = {javacpp.class})
public class LongPointer extends Pointer {
    private static final Logger logger = Logger.create(LongPointer.class);

    private native void allocateArray(long j);

    public native long get(long j);

    public native LongPointer put(long j, long j2);

    public native LongPointer get(long[] jArr, int i, int i2);

    public native LongPointer put(long[] jArr, int i, int i2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load LongPointer: " + t);
            }
        }
    }

    public LongPointer(long... array) {
        this(array.length);
        put(array);
    }

    public LongPointer(LongBuffer buffer) {
        super(buffer);
        if (buffer != null && !buffer.isDirect() && buffer.hasArray()) {
            long[] array = buffer.array();
            allocateArray(array.length - buffer.arrayOffset());
            put(array, buffer.arrayOffset(), array.length - buffer.arrayOffset());
            position(buffer.position());
            limit(buffer.limit());
        }
    }

    public LongPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new LongPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public LongPointer() {
    }

    public LongPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public LongPointer position(long position) {
        return (LongPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public LongPointer limit(long limit) {
        return (LongPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public LongPointer capacity(long capacity) {
        return (LongPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == LongPointer.class) {
            return 8;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public LongPointer getPointer(long i) {
        return (LongPointer) new LongPointer(this).offsetAddress(i);
    }

    public long get() {
        return get(0L);
    }

    public LongPointer put(long l) {
        return put(0L, l);
    }

    public LongPointer get(long[] array) {
        return get(array, 0, array.length);
    }

    public LongPointer put(long... array) {
        return put(array, 0, array.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final LongBuffer asBuffer() {
        return asByteBuffer().asLongBuffer();
    }
}
