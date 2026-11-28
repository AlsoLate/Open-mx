package org.bytedeco.javacpp;

import java.nio.IntBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/IntPointer.class */
@Properties(inherit = {javacpp.class})
public class IntPointer extends Pointer {
    private static final Logger logger = Logger.create(IntPointer.class);

    private native void allocateArray(long j);

    public native int get(long j);

    public native IntPointer put(long j, int i);

    public native IntPointer get(int[] iArr, int i, int i2);

    public native IntPointer put(int[] iArr, int i, int i2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load IntPointer: " + t);
            }
        }
    }

    public IntPointer(String s) {
        this(s.length() + 1);
        putString(s);
    }

    public IntPointer(int... array) {
        this(array.length);
        put(array);
    }

    public IntPointer(IntBuffer buffer) {
        super(buffer);
        if (buffer != null && !buffer.isDirect() && buffer.hasArray()) {
            int[] array = buffer.array();
            allocateArray(array.length - buffer.arrayOffset());
            put(array, buffer.arrayOffset(), array.length - buffer.arrayOffset());
            position(buffer.position());
            limit(buffer.limit());
        }
    }

    public IntPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new IntPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public IntPointer() {
    }

    public IntPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IntPointer position(long position) {
        return (IntPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IntPointer limit(long limit) {
        return (IntPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IntPointer capacity(long capacity) {
        return (IntPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == IntPointer.class) {
            return 4;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IntPointer getPointer(long i) {
        return (IntPointer) new IntPointer(this).offsetAddress(i);
    }

    public int[] getStringCodePoints() {
        if (this.limit > this.position) {
            int[] array = new int[(int) Math.min(this.limit - this.position, 2147483647L)];
            get(array);
            return array;
        }
        int[] buffer = new int[16];
        int i = 0;
        while (true) {
            int i2 = get(i);
            buffer[i] = i2;
            if (i2 != 0) {
                i++;
                if (i >= buffer.length) {
                    int[] newbuffer = new int[2 * buffer.length];
                    System.arraycopy(buffer, 0, newbuffer, 0, buffer.length);
                    buffer = newbuffer;
                }
            } else {
                int[] newbuffer2 = new int[i];
                System.arraycopy(buffer, 0, newbuffer2, 0, i);
                return newbuffer2;
            }
        }
    }

    public String getString() {
        int[] codePoints = getStringCodePoints();
        return new String(codePoints, 0, codePoints.length);
    }

    public IntPointer putString(String s) {
        int[] codePoints = new int[s.length()];
        for (int i = 0; i < codePoints.length; i++) {
            codePoints[i] = s.codePointAt(i);
        }
        return put(codePoints).put(codePoints.length, 0).limit(codePoints.length);
    }

    public int get() {
        return get(0L);
    }

    public IntPointer put(int j) {
        return put(0L, j);
    }

    public IntPointer get(int[] array) {
        return get(array, 0, array.length);
    }

    public IntPointer put(int... array) {
        return put(array, 0, array.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final IntBuffer asBuffer() {
        return asByteBuffer().asIntBuffer();
    }
}
