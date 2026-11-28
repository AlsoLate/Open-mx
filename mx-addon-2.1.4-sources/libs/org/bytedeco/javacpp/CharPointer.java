package org.bytedeco.javacpp;

import java.nio.CharBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/CharPointer.class */
@Properties(inherit = {javacpp.class})
public class CharPointer extends Pointer {
    private static final Logger logger = Logger.create(CharPointer.class);

    private native void allocateArray(long j);

    public native char get(long j);

    public native CharPointer put(long j, char c);

    public native CharPointer get(char[] cArr, int i, int i2);

    public native CharPointer put(char[] cArr, int i, int i2);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load CharPointer: " + t);
            }
        }
    }

    public CharPointer(String s) {
        this(s.toCharArray().length + 1);
        putString(s);
    }

    public CharPointer(char... array) {
        this(array.length);
        put(array);
    }

    public CharPointer(CharBuffer buffer) {
        super(buffer);
        if (buffer != null && !buffer.isDirect() && buffer.hasArray()) {
            char[] array = buffer.array();
            allocateArray(array.length - buffer.arrayOffset());
            put(array, buffer.arrayOffset(), array.length - buffer.arrayOffset());
            position(buffer.position());
            limit(buffer.limit());
        }
    }

    public CharPointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new CharPointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public CharPointer() {
    }

    public CharPointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CharPointer position(long position) {
        return (CharPointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CharPointer limit(long limit) {
        return (CharPointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CharPointer capacity(long capacity) {
        return (CharPointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == CharPointer.class) {
            return 2;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CharPointer getPointer(long i) {
        return (CharPointer) new CharPointer(this).offsetAddress(i);
    }

    public char[] getStringChars() {
        if (this.limit > this.position) {
            char[] array = new char[(int) Math.min(this.limit - this.position, 2147483647L)];
            get(array);
            return array;
        }
        char[] buffer = new char[16];
        int i = 0;
        while (true) {
            char c = get(i);
            buffer[i] = c;
            if (c != 0) {
                i++;
                if (i >= buffer.length) {
                    char[] newbuffer = new char[2 * buffer.length];
                    System.arraycopy(buffer, 0, newbuffer, 0, buffer.length);
                    buffer = newbuffer;
                }
            } else {
                char[] newbuffer2 = new char[i];
                System.arraycopy(buffer, 0, newbuffer2, 0, i);
                return newbuffer2;
            }
        }
    }

    public String getString() {
        return new String(getStringChars());
    }

    public CharPointer putString(String s) {
        char[] chars = s.toCharArray();
        return put(chars).put(chars.length, (char) 0).limit(chars.length);
    }

    public char get() {
        return get(0L);
    }

    public CharPointer put(char c) {
        return put(0L, c);
    }

    public CharPointer get(char[] array) {
        return get(array, 0, array.length);
    }

    public CharPointer put(char... array) {
        return put(array, 0, array.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final CharBuffer asBuffer() {
        return asByteBuffer().asCharBuffer();
    }
}
