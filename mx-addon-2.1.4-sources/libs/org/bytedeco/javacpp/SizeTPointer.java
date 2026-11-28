package org.bytedeco.javacpp;

import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/SizeTPointer.class */
@Name({"size_t"})
@Properties(inherit = {javacpp.class})
public class SizeTPointer extends Pointer {
    private static final Logger logger = Logger.create(SizeTPointer.class);

    private native void allocateArray(long j);

    @Cast({"size_t"})
    public native long get(long j);

    public native SizeTPointer put(long j, long j2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load SizeTPointer: " + t);
            }
        }
    }

    public SizeTPointer(long... array) {
        this(array.length);
        put(array);
    }

    public SizeTPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new SizeTPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public SizeTPointer() {
    }

    public SizeTPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SizeTPointer position(long position) {
        return (SizeTPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SizeTPointer limit(long limit) {
        return (SizeTPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SizeTPointer capacity(long capacity) {
        return (SizeTPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SizeTPointer getPointer(long i) {
        return (SizeTPointer) new SizeTPointer(this).offsetAddress(i);
    }

    public long get() {
        return get(0L);
    }

    public SizeTPointer put(long s) {
        return put(0L, s);
    }

    public SizeTPointer get(long[] array) {
        return get(array, 0, array.length);
    }

    public SizeTPointer put(long... array) {
        return put(array, 0, array.length);
    }

    public SizeTPointer get(long[] array, int offset, int length) {
        for (int i = offset; i < offset + length; i++) {
            array[i] = get(i);
        }
        return this;
    }

    public SizeTPointer put(long[] array, int offset, int length) {
        for (int i = offset; i < offset + length; i++) {
            put(i, array[i]);
        }
        return this;
    }
}
