package org.bytedeco.javacv;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/SeekableByteArrayOutputStream.class */
public class SeekableByteArrayOutputStream extends ByteArrayOutputStream implements Seekable {
    long position;

    @Override // org.bytedeco.javacv.Seekable
    public void seek(long position, int whence) {
        if (position < 0 || position > this.count || whence != 0) {
            throw new IllegalArgumentException();
        }
        this.position = position;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int b) {
        if (this.position < this.count) {
            this.buf[(int) this.position] = (byte) b;
        } else {
            super.write(b);
        }
        this.position++;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] b, int off, int len) {
        if (this.position < this.count) {
            for (int i = 0; i < len; i++) {
                write(b[off + i]);
            }
            return;
        }
        super.write(b, off, len);
        this.position = this.count;
    }
}
