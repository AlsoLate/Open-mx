package org.bytedeco.javacpp;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/PointerPointer.class */
@Properties(inherit = {javacpp.class})
public class PointerPointer<P extends Pointer> extends Pointer {
    private static final Logger logger = Logger.create(PointerPointer.class);
    private P[] pointerArray;

    private native void allocateArray(long j);

    public native P get(Class<P> cls, long j);

    public native PointerPointer<P> put(long j, Pointer pointer);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load PointerPointer: " + t);
            }
        }
    }

    public PointerPointer(String... array) {
        this(array.length);
        putString(array);
    }

    public PointerPointer(String[] array, String charsetName) throws UnsupportedEncodingException {
        this(array.length);
        putString(array, charsetName);
    }

    public PointerPointer(String[] array, Charset charset) {
        this(array.length);
        putString(array, charset);
    }

    public PointerPointer(P... array) {
        this(array.length);
        put(array);
    }

    public PointerPointer(byte[]... array) {
        this(array.length);
        put(array);
    }

    public PointerPointer(short[]... array) {
        this(array.length);
        put(array);
    }

    public PointerPointer(int[]... array) {
        this(array.length);
        put(array);
    }

    public PointerPointer(long[]... array) {
        this(array.length);
        put(array);
    }

    public PointerPointer(float[]... array) {
        this(array.length);
        put(array);
    }

    public PointerPointer(double[]... array) {
        this(array.length);
        put(array);
    }

    public PointerPointer(char[]... array) {
        this(array.length);
        put(array);
    }

    public PointerPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new PointerPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public PointerPointer() {
    }

    public PointerPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> position(long position) {
        return (PointerPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> limit(long limit) {
        return (PointerPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> capacity(long capacity) {
        return (PointerPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> getPointer(long i) {
        return (PointerPointer) new PointerPointer(this).offsetAddress(i);
    }

    public String getString(long i) {
        BytePointer p = (BytePointer) get(BytePointer.class, i);
        if (p != null) {
            return p.getString();
        }
        return null;
    }

    public String getString(long i, String charsetName) throws UnsupportedEncodingException {
        BytePointer p = (BytePointer) get(BytePointer.class, i);
        if (p != null) {
            return p.getString(charsetName);
        }
        return null;
    }

    public String getString(long i, Charset charset) {
        BytePointer p = (BytePointer) get(BytePointer.class, i);
        if (p != null) {
            return p.getString(charset);
        }
        return null;
    }

    public PointerPointer<P> putString(String... array) {
        this.pointerArray = new BytePointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new BytePointer(array[i]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> putString(String[] array, String charsetName) throws UnsupportedEncodingException {
        this.pointerArray = new BytePointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new BytePointer(array[i], charsetName) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> putString(String[] array, Charset charset) {
        this.pointerArray = new BytePointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new BytePointer(array[i], charset) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(P... array) {
        this.pointerArray = array;
        for (int i = 0; i < array.length; i++) {
            put(i, array[i]);
        }
        return this;
    }

    public PointerPointer<P> put(byte[]... array) {
        this.pointerArray = new BytePointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new BytePointer(array[i]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(short[]... array) {
        this.pointerArray = new ShortPointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new ShortPointer(array[i]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(int[]... array) {
        this.pointerArray = new IntPointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new IntPointer(array[i]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(long[]... array) {
        this.pointerArray = new LongPointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new LongPointer(array[i]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(float[]... array) {
        this.pointerArray = new FloatPointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new FloatPointer(array[i]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(double[]... array) {
        this.pointerArray = new DoublePointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new DoublePointer(array[i]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(char[]... array) {
        this.pointerArray = new CharPointer[array.length];
        for (int i = 0; i < array.length; i++) {
            this.pointerArray[i] = array[i] != null ? new CharPointer(array[i]) : null;
        }
        return put(this.pointerArray);
    }

    public Pointer get() {
        return get(0L);
    }

    public P get(Class<P> cls) {
        return (P) get(cls, 0L);
    }

    public Pointer get(long i) {
        return get(Pointer.class, i);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> put(Pointer p) {
        return put(0L, p);
    }
}
