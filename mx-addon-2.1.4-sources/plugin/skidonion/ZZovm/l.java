package skidonion.ZZovm;

import java.io.IOException;
import java.io.Writer;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/l.class */
class l extends Writer {
    private final Writer aJ;
    private final char[] aK;
    private int aL;

    l(Writer writer) {
        this(writer, 16);
    }

    l(Writer writer, int i) {
        this.aL = 0;
        this.aJ = writer;
        this.aK = new char[i];
    }

    @Override // java.io.Writer
    public native void write(int i) throws IOException;

    @Override // java.io.Writer
    public native void write(char[] cArr, int i, int i2) throws IOException;

    @Override // java.io.Writer
    public native void write(String str, int i, int i2) throws IOException;

    @Override // java.io.Writer, java.io.Flushable
    public native void flush() throws IOException;

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public native void close() throws IOException;

    static {
        ___.___(502, l.class);
        ____.___502_70(l.class);
    }
}
