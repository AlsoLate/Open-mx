package org.bytedeco.javacv;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import java.util.EnumSet;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.LongPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.ShortPointer;
import org.bytedeco.javacpp.indexer.ByteIndexer;
import org.bytedeco.javacpp.indexer.DoubleIndexer;
import org.bytedeco.javacpp.indexer.FloatIndexer;
import org.bytedeco.javacpp.indexer.Indexable;
import org.bytedeco.javacpp.indexer.Indexer;
import org.bytedeco.javacpp.indexer.IntIndexer;
import org.bytedeco.javacpp.indexer.LongIndexer;
import org.bytedeco.javacpp.indexer.ShortIndexer;
import org.bytedeco.javacpp.indexer.UByteIndexer;
import org.bytedeco.javacpp.indexer.UShortIndexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/Frame.class */
public class Frame implements AutoCloseable, Indexable {
    public boolean keyFrame;
    public char pictType;
    public static final int DEPTH_BYTE = -8;
    public static final int DEPTH_UBYTE = 8;
    public static final int DEPTH_SHORT = -16;
    public static final int DEPTH_USHORT = 16;
    public static final int DEPTH_INT = -32;
    public static final int DEPTH_LONG = -64;
    public static final int DEPTH_FLOAT = 32;
    public static final int DEPTH_DOUBLE = 64;
    public int imageWidth;
    public int imageHeight;
    public int imageDepth;
    public int imageChannels;
    public int imageStride;
    public Buffer[] image;
    public int sampleRate;
    public int audioChannels;
    public Buffer[] samples;
    public ByteBuffer data;
    public int streamIndex;
    public Type type;
    public Object opaque;
    public long timestamp;
    static final /* synthetic */ boolean $assertionsDisabled;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/Frame$Type.class */
    public enum Type {
        VIDEO,
        AUDIO,
        DATA,
        SUBTITLE,
        ATTACHMENT
    }

    static {
        $assertionsDisabled = !Frame.class.desiredAssertionStatus();
    }

    public static int pixelSize(int depth) {
        return Math.abs(depth) / 8;
    }

    public Frame() {
    }

    public Frame(int width, int height, int depth, int channels) {
        this(width, height, depth, channels, ((((width * channels) * pixelSize(depth)) + 7) & (-8)) / pixelSize(depth));
    }

    public Frame(int width, int height, int depth, int channels, int imageStride) {
        this.imageWidth = width;
        this.imageHeight = height;
        this.imageDepth = depth;
        this.imageChannels = channels;
        this.imageStride = imageStride;
        this.pictType = (char) 0;
        this.image = new Buffer[1];
        this.data = null;
        this.streamIndex = -1;
        this.type = null;
        Pointer pointer = new BytePointer(this.imageHeight * imageStride * pixelSize(depth));
        ByteBuffer buffer = pointer.asByteBuffer();
        switch (this.imageDepth) {
            case DEPTH_LONG /* -64 */:
                this.image[0] = buffer.asLongBuffer();
                break;
            case DEPTH_INT /* -32 */:
                this.image[0] = buffer.asIntBuffer();
                break;
            case -16:
            case 16:
                this.image[0] = buffer.asShortBuffer();
                break;
            case -8:
            case 8:
                this.image[0] = buffer;
                break;
            case 32:
                this.image[0] = buffer.asFloatBuffer();
                break;
            case 64:
                this.image[0] = buffer.asDoubleBuffer();
                break;
            default:
                throw new UnsupportedOperationException("Unsupported depth value: " + this.imageDepth);
        }
        this.opaque = new Pointer[]{pointer.retainReference()};
    }

    public <I extends Indexer> I createIndexer() {
        return (I) createIndexer(true, 0);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexable
    public <I extends Indexer> I createIndexer(boolean z) {
        return (I) createIndexer(z, 0);
    }

    public <I extends Indexer> I createIndexer(boolean z, int i) {
        long[] jArr = {this.imageHeight, this.imageWidth, this.imageChannels};
        long[] jArr2 = {this.imageStride, this.imageChannels, 1};
        Buffer buffer = this.image[i];
        Object objArray = buffer.hasArray() ? buffer.array() : null;
        switch (this.imageDepth) {
            case DEPTH_LONG /* -64 */:
                if (objArray != null) {
                    return (I) LongIndexer.create((long[]) objArray, jArr, jArr2).indexable(this);
                }
                if (z) {
                    return (I) LongIndexer.create((LongBuffer) buffer, jArr, jArr2).indexable(this);
                }
                return (I) LongIndexer.create(new LongPointer((LongBuffer) buffer), jArr, jArr2, false).indexable(this);
            case DEPTH_INT /* -32 */:
                if (objArray != null) {
                    return (I) IntIndexer.create((int[]) objArray, jArr, jArr2).indexable(this);
                }
                if (z) {
                    return (I) IntIndexer.create((IntBuffer) buffer, jArr, jArr2).indexable(this);
                }
                return (I) IntIndexer.create(new IntPointer((IntBuffer) buffer), jArr, jArr2, false).indexable(this);
            case -16:
                if (objArray != null) {
                    return (I) ShortIndexer.create((short[]) objArray, jArr, jArr2).indexable(this);
                }
                if (z) {
                    return (I) ShortIndexer.create((ShortBuffer) buffer, jArr, jArr2).indexable(this);
                }
                return (I) ShortIndexer.create(new ShortPointer((ShortBuffer) buffer), jArr, jArr2, false).indexable(this);
            case -8:
                if (objArray != null) {
                    return (I) ByteIndexer.create((byte[]) objArray, jArr, jArr2).indexable(this);
                }
                if (z) {
                    return (I) ByteIndexer.create((ByteBuffer) buffer, jArr, jArr2).indexable(this);
                }
                return (I) ByteIndexer.create(new BytePointer((ByteBuffer) buffer), jArr, jArr2, false).indexable(this);
            case 8:
                if (objArray != null) {
                    return (I) UByteIndexer.create((byte[]) objArray, jArr, jArr2).indexable(this);
                }
                if (z) {
                    return (I) UByteIndexer.create((ByteBuffer) buffer, jArr, jArr2).indexable(this);
                }
                return (I) UByteIndexer.create(new BytePointer((ByteBuffer) buffer), jArr, jArr2, false).indexable(this);
            case 16:
                if (objArray != null) {
                    return (I) UShortIndexer.create((short[]) objArray, jArr, jArr2).indexable(this);
                }
                if (z) {
                    return (I) UShortIndexer.create((ShortBuffer) buffer, jArr, jArr2).indexable(this);
                }
                return (I) UShortIndexer.create(new ShortPointer((ShortBuffer) buffer), jArr, jArr2, false).indexable(this);
            case 32:
                if (objArray != null) {
                    return (I) FloatIndexer.create((float[]) objArray, jArr, jArr2).indexable(this);
                }
                if (z) {
                    return (I) FloatIndexer.create((FloatBuffer) buffer, jArr, jArr2).indexable(this);
                }
                return (I) FloatIndexer.create(new FloatPointer((FloatBuffer) buffer), jArr, jArr2, false).indexable(this);
            case 64:
                if (objArray != null) {
                    return (I) DoubleIndexer.create((double[]) objArray, jArr, jArr2).indexable(this);
                }
                if (z) {
                    return (I) DoubleIndexer.create((DoubleBuffer) buffer, jArr, jArr2).indexable(this);
                }
                return (I) DoubleIndexer.create(new DoublePointer((DoubleBuffer) buffer), jArr, jArr2, false).indexable(this);
            default:
                if ($assertionsDisabled) {
                    return null;
                }
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Frame m1510clone() {
        Frame newFrame = new Frame();
        newFrame.imageWidth = this.imageWidth;
        newFrame.imageHeight = this.imageHeight;
        newFrame.imageDepth = this.imageDepth;
        newFrame.imageChannels = this.imageChannels;
        newFrame.imageStride = this.imageStride;
        newFrame.keyFrame = this.keyFrame;
        newFrame.pictType = this.pictType;
        newFrame.streamIndex = this.streamIndex;
        newFrame.type = this.type;
        newFrame.opaque = new Pointer[3];
        if (this.image != null) {
            newFrame.image = new Buffer[this.image.length];
            ((Pointer[]) newFrame.opaque)[0] = cloneBufferArray(this.image, newFrame.image);
        }
        newFrame.audioChannels = this.audioChannels;
        newFrame.sampleRate = this.sampleRate;
        if (this.samples != null) {
            newFrame.samples = new Buffer[this.samples.length];
            ((Pointer[]) newFrame.opaque)[1] = cloneBufferArray(this.samples, newFrame.samples);
        }
        if (this.data != null) {
            ByteBuffer[] dst = new ByteBuffer[1];
            ((Pointer[]) newFrame.opaque)[2] = cloneBufferArray(new ByteBuffer[]{this.data}, dst);
            newFrame.data = dst[0];
        }
        newFrame.timestamp = this.timestamp;
        return newFrame;
    }

    private static Pointer cloneBufferArray(Buffer[] srcBuffers, Buffer[] clonedBuffers) {
        Pointer opaque = null;
        if (srcBuffers != null && srcBuffers.length > 0) {
            int totalCapacity = 0;
            for (int i = 0; i < srcBuffers.length; i++) {
                srcBuffers[i].rewind();
                totalCapacity += srcBuffers[i].capacity();
            }
            if (srcBuffers[0] instanceof ByteBuffer) {
                BytePointer pointer = new BytePointer(totalCapacity);
                for (int i2 = 0; i2 < srcBuffers.length; i2++) {
                    clonedBuffers[i2] = pointer.limit(pointer.position() + ((long) srcBuffers[i2].limit())).asBuffer().put((ByteBuffer) srcBuffers[i2]);
                    pointer.position(pointer.limit());
                }
                opaque = pointer;
            } else if (srcBuffers[0] instanceof ShortBuffer) {
                ShortPointer pointer2 = new ShortPointer(totalCapacity);
                for (int i3 = 0; i3 < srcBuffers.length; i3++) {
                    clonedBuffers[i3] = pointer2.limit(pointer2.position() + ((long) srcBuffers[i3].limit())).asBuffer().put((ShortBuffer) srcBuffers[i3]);
                    pointer2.position(pointer2.limit());
                }
                opaque = pointer2;
            } else if (srcBuffers[0] instanceof IntBuffer) {
                IntPointer pointer3 = new IntPointer(totalCapacity);
                for (int i4 = 0; i4 < srcBuffers.length; i4++) {
                    clonedBuffers[i4] = pointer3.limit(pointer3.position() + ((long) srcBuffers[i4].limit())).asBuffer().put((IntBuffer) srcBuffers[i4]);
                    pointer3.position(pointer3.limit());
                }
                opaque = pointer3;
            } else if (srcBuffers[0] instanceof LongBuffer) {
                LongPointer pointer4 = new LongPointer(totalCapacity);
                for (int i5 = 0; i5 < srcBuffers.length; i5++) {
                    clonedBuffers[i5] = pointer4.limit(pointer4.position() + ((long) srcBuffers[i5].limit())).asBuffer().put((LongBuffer) srcBuffers[i5]);
                    pointer4.position(pointer4.limit());
                }
                opaque = pointer4;
            } else if (srcBuffers[0] instanceof FloatBuffer) {
                FloatPointer pointer5 = new FloatPointer(totalCapacity);
                for (int i6 = 0; i6 < srcBuffers.length; i6++) {
                    clonedBuffers[i6] = pointer5.limit(pointer5.position() + ((long) srcBuffers[i6].limit())).asBuffer().put((FloatBuffer) srcBuffers[i6]);
                    pointer5.position(pointer5.limit());
                }
                opaque = pointer5;
            } else if (srcBuffers[0] instanceof DoubleBuffer) {
                DoublePointer pointer6 = new DoublePointer(totalCapacity);
                for (int i7 = 0; i7 < srcBuffers.length; i7++) {
                    clonedBuffers[i7] = pointer6.limit(pointer6.position() + ((long) srcBuffers[i7].limit())).asBuffer().put((DoubleBuffer) srcBuffers[i7]);
                    pointer6.position(pointer6.limit());
                }
                opaque = pointer6;
            }
            for (int i8 = 0; i8 < srcBuffers.length; i8++) {
                srcBuffers[i8].rewind();
                clonedBuffers[i8].rewind();
            }
        }
        if (opaque != null) {
            opaque.retainReference();
        }
        return opaque;
    }

    public EnumSet<Type> getTypes() {
        EnumSet<Type> type = EnumSet.noneOf(Type.class);
        if (this.image != null) {
            type.add(Type.VIDEO);
        }
        if (this.samples != null) {
            type.add(Type.AUDIO);
        }
        if (this.data != null) {
            type.add(Type.DATA);
        }
        return type;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.opaque instanceof Pointer[]) {
            for (Pointer p : (Pointer[]) this.opaque) {
                if (p != null) {
                    p.releaseReference();
                }
            }
            this.opaque = null;
        }
    }
}
