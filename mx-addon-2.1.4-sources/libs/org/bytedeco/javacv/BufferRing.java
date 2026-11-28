package org.bytedeco.javacv;

import org.bytedeco.javacv.BufferRing.ReleasableBuffer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/BufferRing.class */
public class BufferRing<B extends ReleasableBuffer> {
    private Object[] buffers;
    private int position;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/BufferRing$BufferFactory.class */
    public interface BufferFactory<B extends ReleasableBuffer> {
        B create();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/BufferRing$ReleasableBuffer.class */
    public interface ReleasableBuffer {
        void release();
    }

    public BufferRing(BufferFactory<B> factory, int size) {
        this.buffers = new Object[size];
        for (int i = 0; i < size; i++) {
            this.buffers[i] = factory.create();
        }
        this.position = 0;
    }

    public int capacity() {
        return this.buffers.length;
    }

    public int position() {
        return this.position;
    }

    public BufferRing position(int position) {
        this.position = ((position % this.buffers.length) + this.buffers.length) % this.buffers.length;
        return this;
    }

    public B get() {
        return (B) this.buffers[this.position];
    }

    public B get(int offset) {
        return (B) this.buffers[(((this.position + offset) % this.buffers.length) + this.buffers.length) % this.buffers.length];
    }

    public void release() {
        for (int i = 0; i < this.buffers.length; i++) {
            ((ReleasableBuffer) this.buffers[i]).release();
        }
        this.buffers = null;
    }
}
