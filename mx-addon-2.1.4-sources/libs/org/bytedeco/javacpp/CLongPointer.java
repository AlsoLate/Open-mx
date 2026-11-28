package org.bytedeco.javacpp;

import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/CLongPointer.class */
@Name({"long"})
@Properties(inherit = {javacpp.class})
public class CLongPointer extends Pointer {
    private static final Logger logger = Logger.create(CLongPointer.class);

    private native void allocateArray(long j);

    @Cast({"long"})
    public native long get(long j);

    public native CLongPointer put(long j, long j2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load CLongPointer: " + t);
            }
        }
    }

    public CLongPointer(long... array) {
        this(array.length);
        put(array);
    }

    public CLongPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new CLongPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public CLongPointer() {
    }

    public CLongPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CLongPointer position(long position) {
        return (CLongPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CLongPointer limit(long limit) {
        return (CLongPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CLongPointer capacity(long capacity) {
        return (CLongPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CLongPointer getPointer(long i) {
        return (CLongPointer) new CLongPointer(this).offsetAddress(i);
    }

    public long get() {
        return get(0L);
    }

    public CLongPointer put(long l) {
        return put(0L, l);
    }

    public CLongPointer get(long[] array) {
        return get(array, 0, array.length);
    }

    public CLongPointer put(long... array) {
        return put(array, 0, array.length);
    }

    public CLongPointer get(long[] array, int offset, int length) {
        for (int i = offset; i < offset + length; i++) {
            array[i] = get(i);
        }
        return this;
    }

    public CLongPointer put(long[] array, int offset, int length) {
        for (int i = offset; i < offset + length; i++) {
            put(i, array[i]);
        }
        return this;
    }
}
