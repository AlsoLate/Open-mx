package org.bytedeco.javacpp;

import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/BoolPointer.class */
@Name({"bool"})
@Properties(inherit = {javacpp.class})
public class BoolPointer extends Pointer {
    private static final Logger logger = Logger.create(BoolPointer.class);

    private native void allocateArray(long j);

    @Cast({"bool"})
    public native boolean get(long j);

    public native BoolPointer put(long j, boolean z);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load BoolPointer: " + t);
            }
        }
    }

    public BoolPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new BoolPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public BoolPointer() {
    }

    public BoolPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BoolPointer position(long position) {
        return (BoolPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BoolPointer limit(long limit) {
        return (BoolPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BoolPointer capacity(long capacity) {
        return (BoolPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BoolPointer getPointer(long i) {
        return (BoolPointer) new BoolPointer(this).offsetAddress(i);
    }

    public boolean get() {
        return get(0L);
    }

    public BoolPointer put(boolean b) {
        return put(0L, b);
    }
}
