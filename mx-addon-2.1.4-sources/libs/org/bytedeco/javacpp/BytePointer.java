package org.bytedeco.javacpp;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.ValueGetter;
import org.bytedeco.javacpp.annotation.ValueSetter;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/BytePointer.class */
@Properties(inherit = {javacpp.class})
public class BytePointer extends Pointer {
    private static final Logger logger = Logger.create(BytePointer.class);

    private native void allocateArray(long j);

    public native byte get(long j);

    public native BytePointer put(long j, byte b);

    public native BytePointer get(byte[] bArr, int i, int i2);

    public native BytePointer put(byte[] bArr, int i, int i2);

    @Cast({"short"})
    @ValueGetter
    public native short getShort(long j);

    @ValueSetter
    @Cast({"short"})
    public native BytePointer putShort(long j, short s);

    @Cast({"int"})
    @ValueGetter
    public native int getInt(long j);

    @ValueSetter
    @Cast({"int"})
    public native BytePointer putInt(long j, int i);

    @Cast({"long long"})
    @ValueGetter
    public native long getLong(long j);

    @ValueSetter
    @Cast({"long long"})
    public native BytePointer putLong(long j, long j2);

    @Cast({"float"})
    @ValueGetter
    public native float getFloat(long j);

    @ValueSetter
    @Cast({"float"})
    public native BytePointer putFloat(long j, float f);

    @Cast({"double"})
    @ValueGetter
    public native double getDouble(long j);

    @ValueSetter
    @Cast({"double"})
    public native BytePointer putDouble(long j, double d);

    @Cast({"bool"})
    @ValueGetter
    public native boolean getBool(long j);

    @ValueSetter
    @Cast({"bool"})
    public native BytePointer putBool(long j, boolean z);

    @Cast({"short"})
    @ValueGetter
    public native char getChar(long j);

    @ValueSetter
    @Cast({"short"})
    public native BytePointer putChar(long j, char c);

    @Cast({"void*"})
    @ValueGetter
    public native Pointer getPointerValue(long j);

    @ValueSetter
    @Cast({"void*"})
    public native BytePointer putPointerValue(long j, Pointer pointer);

    @Cast({"char*"})
    public static native BytePointer strcat(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strchr(@Cast({"char*"}) BytePointer bytePointer, int i);

    public static native int strcmp(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    public static native int strcoll(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strcpy(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"size_t"})
    public static native long strcspn(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strerror(int i);

    @Cast({"size_t"})
    public static native long strlen(@Cast({"char*"}) BytePointer bytePointer);

    @Cast({"char*"})
    public static native BytePointer strncat(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2, @Cast({"size_t"}) long j);

    public static native int strncmp(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2, @Cast({"size_t"}) long j);

    @Cast({"char*"})
    public static native BytePointer strncpy(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2, @Cast({"size_t"}) long j);

    @Cast({"char*"})
    public static native BytePointer strpbrk(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strrchr(@Cast({"char*"}) BytePointer bytePointer, int i);

    @Cast({"size_t"})
    public static native long strspn(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strstr(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strtok(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"size_t"})
    public static native long strxfrm(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2, @Cast({"size_t"}) long j);

    static {
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load BytePointer: " + t);
            }
        }
    }

    public BytePointer(String s, String charsetName) throws UnsupportedEncodingException {
        this(s.getBytes(charsetName).length + 1);
        putString(s, charsetName);
    }

    public BytePointer(String s, Charset charset) {
        this(s.getBytes(charset).length + 1);
        putString(s, charset);
    }

    public BytePointer(String s) {
        this(s.getBytes().length + 1);
        putString(s);
    }

    public BytePointer(byte... array) {
        this(array.length);
        put(array);
    }

    public BytePointer(ByteBuffer buffer) {
        super(buffer);
        if (buffer != null && !buffer.isDirect() && buffer.hasArray()) {
            byte[] array = buffer.array();
            allocateArray(array.length - buffer.arrayOffset());
            put(array, buffer.arrayOffset(), array.length - buffer.arrayOffset());
            position(buffer.position());
            limit(buffer.limit());
        }
    }

    public BytePointer(long size) {
        try {
            allocateArray(size);
            if (size > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e) {
            OutOfMemoryError e2 = new OutOfMemoryError("Cannot allocate new BytePointer(" + size + "): totalBytes = " + formatBytes(totalBytes()) + ", physicalBytes = " + formatBytes(physicalBytes()));
            e2.initCause(e);
            throw e2;
        } catch (UnsatisfiedLinkError e3) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e3);
        }
    }

    public BytePointer() {
    }

    public BytePointer(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BytePointer position(long position) {
        return (BytePointer) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BytePointer limit(long limit) {
        return (BytePointer) super.limit(limit);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BytePointer capacity(long capacity) {
        return (BytePointer) super.capacity(capacity);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == BytePointer.class) {
            return 1;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BytePointer getPointer(long i) {
        return (BytePointer) new BytePointer(this).offsetAddress(i);
    }

    public byte[] getStringBytes() {
        long size = this.limit - this.position;
        if (size <= 0) {
            size = strlen(this);
        }
        byte[] array = new byte[(int) Math.min(size, 2147483647L)];
        get(array);
        return array;
    }

    public String getString(String charsetName) throws UnsupportedEncodingException {
        return new String(getStringBytes(), charsetName);
    }

    public String getString(Charset charset) {
        return new String(getStringBytes(), charset);
    }

    public String getString() {
        return new String(getStringBytes());
    }

    public BytePointer putString(String s, String charsetName) throws UnsupportedEncodingException {
        byte[] bytes = s.getBytes(charsetName);
        return put(bytes).put(bytes.length, (byte) 0).limit(bytes.length);
    }

    public BytePointer putString(String s, Charset charset) {
        byte[] bytes = s.getBytes(charset);
        return put(bytes).put(bytes.length, (byte) 0).limit(bytes.length);
    }

    public BytePointer putString(String s) {
        byte[] bytes = s.getBytes();
        return put(bytes).put(bytes.length, (byte) 0).limit(bytes.length);
    }

    public byte get() {
        return get(0L);
    }

    public BytePointer put(byte b) {
        return put(0L, b);
    }

    public BytePointer get(byte[] array) {
        return get(array, 0, array.length);
    }

    public BytePointer put(byte... array) {
        return put(array, 0, array.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final ByteBuffer asBuffer() {
        return asByteBuffer();
    }

    public int getUnsigned() {
        return getUnsigned(0L);
    }

    public int getUnsigned(long i) {
        return get(i) & 255;
    }

    public BytePointer putUnsigned(int b) {
        return putUnsigned(0L, b);
    }

    public BytePointer putUnsigned(long i, int b) {
        return put(i, (byte) b);
    }

    public short getShort() {
        return getShort(0L);
    }

    public BytePointer putShort(short s) {
        return putShort(0L, s);
    }

    public int getInt() {
        return getInt(0L);
    }

    public BytePointer putInt(int j) {
        return putInt(0L, j);
    }

    public long getLong() {
        return getLong(0L);
    }

    public BytePointer putLong(long j) {
        return putLong(0L, j);
    }

    public float getFloat() {
        return getFloat(0L);
    }

    public BytePointer putFloat(float f) {
        return putFloat(0L, f);
    }

    public double getDouble() {
        return getDouble(0L);
    }

    public BytePointer putDouble(double d) {
        return putDouble(0L, d);
    }

    public boolean getBool() {
        return getBool(0L);
    }

    public BytePointer putBool(boolean b) {
        return putBool(0L, b);
    }

    public char getChar() {
        return getChar(0L);
    }

    public BytePointer putChar(char c) {
        return putChar(0L, c);
    }

    public Pointer getPointerValue() {
        return getPointerValue(0L);
    }

    public BytePointer putPointerValue(Pointer p) {
        return putPointerValue(0L, p);
    }
}
