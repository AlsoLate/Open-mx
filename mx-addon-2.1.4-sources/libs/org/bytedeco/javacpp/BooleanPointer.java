package org.bytedeco.javacpp;

import java.nio.ByteBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/BooleanPointer.class */
@Properties(inherit = {javacpp.class})
public class BooleanPointer extends Pointer {
    private static final Logger logger = Logger.create(BooleanPointer.class);

    private native void allocateArray(long j);

    public native boolean get(long j);

    public native BooleanPointer put(long j, boolean z);

    public native BooleanPointer get(boolean[] zArr, int i, int i2);

    public native BooleanPointer put(boolean[] zArr, int i, int i2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load BooleanPointer: " + t);
            }
        }
    }

    public BooleanPointer(boolean... array) {
        this(array.length);
        put(array);
    }

    public BooleanPointer(ByteBuffer buffer) {
        super(buffer);
        if (buffer != null && !buffer.isDirect() && buffer.hasArray()) {
            byte[] array = buffer.array();
            allocateArray(array.length - buffer.arrayOffset());
            for (int i = buffer.arrayOffset(); i < array.length; i++) {
                put(i - buffer.arrayOffset(), array[i] != 0);
            }
            position(buffer.position());
            limit(buffer.limit());
        }
    }

    public BooleanPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new BooleanPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public BooleanPointer() {
    }

    public BooleanPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BooleanPointer position(long position) {
        return (BooleanPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BooleanPointer limit(long limit) {
        return (BooleanPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BooleanPointer capacity(long capacity) {
        return (BooleanPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == BooleanPointer.class) {
            return 1;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BooleanPointer getPointer(long i) {
        return (BooleanPointer) new BooleanPointer(this).offsetAddress(i);
    }

    public boolean get() {
        return get(0L);
    }

    public BooleanPointer put(boolean b) {
        return put(0L, b);
    }

    public BooleanPointer get(boolean[] array) {
        return get(array, 0, array.length);
    }

    public BooleanPointer put(boolean... array) {
        return put(array, 0, array.length);
    }
}
