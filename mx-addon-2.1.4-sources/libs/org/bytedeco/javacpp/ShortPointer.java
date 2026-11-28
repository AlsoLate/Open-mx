package org.bytedeco.javacpp;

import java.nio.ShortBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/ShortPointer.class */
@Properties(inherit = {javacpp.class})
public class ShortPointer extends Pointer {
    private static final Logger logger = Logger.create(ShortPointer.class);

    private native void allocateArray(long j);

    public native short get(long j);

    public native ShortPointer put(long j, short s);

    public native ShortPointer get(short[] sArr, int i, int i2);

    public native ShortPointer put(short[] sArr, int i, int i2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load ShortPointer: " + t);
            }
        }
    }

    public ShortPointer(short... array) {
        this(array.length);
        put(array);
    }

    public ShortPointer(ShortBuffer buffer) {
        super(buffer);
        if (buffer != null && !buffer.isDirect() && buffer.hasArray()) {
            short[] array = buffer.array();
            allocateArray(array.length - buffer.arrayOffset());
            put(array, buffer.arrayOffset(), array.length - buffer.arrayOffset());
            position(buffer.position());
            limit(buffer.limit());
        }
    }

    public ShortPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new ShortPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public ShortPointer() {
    }

    public ShortPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ShortPointer position(long position) {
        return (ShortPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ShortPointer limit(long limit) {
        return (ShortPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ShortPointer capacity(long capacity) {
        return (ShortPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == ShortPointer.class) {
            return 2;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ShortPointer getPointer(long i) {
        return (ShortPointer) new ShortPointer(this).offsetAddress(i);
    }

    public short get() {
        return get(0L);
    }

    public ShortPointer put(short s) {
        return put(0L, s);
    }

    public ShortPointer get(short[] array) {
        return get(array, 0, array.length);
    }

    public ShortPointer put(short... array) {
        return put(array, 0, array.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final ShortBuffer asBuffer() {
        return asByteBuffer().asShortBuffer();
    }
}
