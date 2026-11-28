package org.bytedeco.javacv;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.leptonica.PIX;
import org.bytedeco.leptonica.global.leptonica;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/LeptonicaFrameConverter.class */
public class LeptonicaFrameConverter extends FrameConverter<PIX> {
    PIX pix;
    BytePointer frameData;
    BytePointer pixData;
    ByteBuffer frameBuffer;
    ByteBuffer pixBuffer;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !LeptonicaFrameConverter.class.desiredAssertionStatus();
        Loader.load(leptonica.class);
    }

    static boolean isEqual(Frame frame, PIX pix) {
        return pix != null && frame != null && frame.image != null && frame.image.length > 0 && frame.imageWidth == pix.w() && frame.imageHeight == pix.h() && frame.imageChannels == pix.d() / 8 && frame.imageDepth == 8 && (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) || new Pointer(frame.image[0]).address() == pix.data().address()) && (frame.imageStride * Math.abs(frame.imageDepth)) / 8 == pix.wpl() * 4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.bytedeco.javacv.FrameConverter
    public PIX convert(Frame frame) {
        Pointer data;
        if (frame == null || frame.image == null) {
            return null;
        }
        if (frame.opaque instanceof PIX) {
            return (PIX) frame.opaque;
        }
        if (!isEqual(frame, this.pix)) {
            if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN)) {
                if (this.pixData == null || this.pixData.capacity() < frame.imageHeight * frame.imageStride) {
                    if (this.pixData != null) {
                        this.pixData.releaseReference();
                    }
                    this.pixData = (BytePointer) new BytePointer(frame.imageHeight * frame.imageStride).retainReference();
                }
                data = this.pixData;
                this.pixBuffer = data.asByteBuffer().order(ByteOrder.BIG_ENDIAN);
            } else {
                data = new Pointer(frame.image[0].position(0));
            }
            if (this.pix != null) {
                this.pix.releaseReference();
            }
            this.pix = PIX.create(frame.imageWidth, frame.imageHeight, frame.imageChannels * 8, data).wpl(((frame.imageStride / 4) * Math.abs(frame.imageDepth)) / 8).retainReference();
        }
        if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN)) {
            ((ByteBuffer) this.pixBuffer.position(0)).asIntBuffer().put(((ByteBuffer) frame.image[0].position(0)).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer());
        }
        return this.pix;
    }

    @Override // org.bytedeco.javacv.FrameConverter
    public Frame convert(PIX pix) {
        if (pix == null) {
            return null;
        }
        PIX tempPix = null;
        if (pix.colormap() != null) {
            PIX pixPixRemoveColormap = leptonica.pixRemoveColormap(pix, 2);
            pix = pixPixRemoveColormap;
            tempPix = pixPixRemoveColormap;
        } else if (pix.d() < 8) {
            switch (pix.d()) {
                case 1:
                    PIX pixPixConvert1To8 = leptonica.pixConvert1To8((PIX) null, pix, (byte) 0, (byte) -1);
                    pix = pixPixConvert1To8;
                    tempPix = pixPixConvert1To8;
                    break;
                case 2:
                    PIX pixPixConvert2To8 = leptonica.pixConvert2To8(pix, (byte) 0, (byte) 85, (byte) -86, (byte) -1, 0);
                    pix = pixPixConvert2To8;
                    tempPix = pixPixConvert2To8;
                    break;
                case 3:
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    break;
                case 4:
                    PIX pixPixConvert4To8 = leptonica.pixConvert4To8(pix, 0);
                    pix = pixPixConvert4To8;
                    tempPix = pixPixConvert4To8;
                    break;
            }
        }
        if (!isEqual(this.frame, pix)) {
            this.frame = new Frame();
            this.frame.imageWidth = pix.w();
            this.frame.imageHeight = pix.h();
            this.frame.imageDepth = 8;
            this.frame.imageChannels = pix.d() / 8;
            this.frame.imageStride = pix.wpl() * 4;
            if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN)) {
                if (this.frameData == null || this.frameData.capacity() < this.frame.imageHeight * this.frame.imageStride) {
                    if (this.frameData != null) {
                        this.frameData.releaseReference();
                    }
                    this.frameData = (BytePointer) new BytePointer(this.frame.imageHeight * this.frame.imageStride).retainReference();
                }
                this.frameBuffer = this.frameData.asByteBuffer().order(ByteOrder.LITTLE_ENDIAN);
                this.frame.opaque = this.frameData;
                this.frame.image = new Buffer[]{this.frameBuffer};
            } else {
                if (tempPix != null) {
                    if (this.pix != null) {
                        this.pix.releaseReference();
                    }
                    PIX pixClone = pix.clone();
                    pix = pixClone;
                    this.pix = pixClone;
                }
                this.frame.opaque = pix;
                this.frame.image = new Buffer[]{pix.createBuffer()};
            }
        }
        if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN)) {
            ((ByteBuffer) this.frameBuffer.position(0)).asIntBuffer().put(pix.createBuffer().order(ByteOrder.BIG_ENDIAN).asIntBuffer());
        }
        if (tempPix != null) {
            leptonica.pixDestroy(tempPix);
        }
        return this.frame;
    }

    @Override // org.bytedeco.javacv.FrameConverter, java.lang.AutoCloseable
    public void close() {
        super.close();
        if (this.pix != null) {
            this.pix.releaseReference();
            this.pix = null;
        }
        if (this.pixData != null) {
            this.pixData.releaseReference();
            this.pixData = null;
        }
        if (this.frameData != null) {
            this.frameData.releaseReference();
            this.frameData = null;
        }
    }
}
