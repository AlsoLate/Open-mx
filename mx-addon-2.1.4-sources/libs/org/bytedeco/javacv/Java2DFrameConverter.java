package org.bytedeco.javacv;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.ComponentColorModel;
import java.awt.image.ComponentSampleModel;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferDouble;
import java.awt.image.DataBufferFloat;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferShort;
import java.awt.image.DataBufferUShort;
import java.awt.image.ImageObserver;
import java.awt.image.MultiPixelPackedSampleModel;
import java.awt.image.Raster;
import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.awt.image.WritableRaster;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Hashtable;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/Java2DFrameConverter.class */
public class Java2DFrameConverter extends FrameConverter<BufferedImage> {
    public static final byte[] gamma22;
    public static final byte[] gamma22inv;
    protected BufferedImage bufferedImage = null;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !Java2DFrameConverter.class.desiredAssertionStatus();
        gamma22 = new byte[256];
        gamma22inv = new byte[256];
        for (int i = 0; i < 256; i++) {
            gamma22[i] = (byte) Math.round(Math.pow(((double) i) / 255.0d, 2.2d) * 255.0d);
            gamma22inv[i] = (byte) Math.round(Math.pow(((double) i) / 255.0d, 0.45454545454545453d) * 255.0d);
        }
    }

    @Override // org.bytedeco.javacv.FrameConverter
    public Frame convert(BufferedImage img) {
        return getFrame(img);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.bytedeco.javacv.FrameConverter
    public BufferedImage convert(Frame frame) {
        return getBufferedImage(frame);
    }

    public static BufferedImage cloneBufferedImage(BufferedImage source) {
        if (source == null) {
            return null;
        }
        int type = source.getType();
        if (type == 0) {
            return new BufferedImage(source.getColorModel(), source.copyData((WritableRaster) null), source.isAlphaPremultiplied(), (Hashtable) null);
        }
        BufferedImage copy = new BufferedImage(source.getWidth(), source.getHeight(), type);
        Graphics g = copy.getGraphics();
        g.drawImage(source, 0, 0, (ImageObserver) null);
        g.dispose();
        return copy;
    }

    public static int decodeGamma22(int value) {
        return gamma22[value & avcodec.AV_CODEC_ID_SGA_VIDEO] & 255;
    }

    public static int encodeGamma22(int value) {
        return gamma22inv[value & avcodec.AV_CODEC_ID_SGA_VIDEO] & 255;
    }

    public static void flipCopyWithGamma(ByteBuffer srcBuf, int srcBufferIndex, int srcStep, ByteBuffer dstBuf, int dstBufferIndex, int dstStep, boolean signed, double gamma, boolean flip, int channels) {
        int srcBufferIndex2;
        byte bRound;
        byte bRound2;
        int iRound;
        int iRound2;
        if (!$assertionsDisabled && srcBuf == dstBuf) {
            throw new AssertionError();
        }
        int w = Math.min(srcStep, dstStep);
        int srcLine = srcBufferIndex;
        int dstLine = dstBufferIndex;
        byte[] buffer = new byte[channels];
        while (srcLine < srcBuf.capacity() && dstLine < dstBuf.capacity()) {
            if (flip) {
                srcBufferIndex2 = (srcBuf.capacity() - srcLine) - srcStep;
            } else {
                srcBufferIndex2 = srcLine;
            }
            int dstBufferIndex2 = dstLine;
            w = Math.min(Math.min(w, srcBuf.capacity() - srcBufferIndex2), dstBuf.capacity() - dstBufferIndex2);
            if (signed) {
                if (channels > 1) {
                    int i = 0;
                    while (true) {
                        int x = i;
                        if (x < w) {
                            for (int z = 0; z < channels; z++) {
                                int i2 = srcBufferIndex2;
                                srcBufferIndex2++;
                                int in = srcBuf.get(i2);
                                if (gamma == 1.0d) {
                                    iRound2 = in;
                                } else {
                                    iRound2 = (int) Math.round(Math.pow(((double) in) / 127.0d, gamma) * 127.0d);
                                }
                                byte out = (byte) iRound2;
                                buffer[z] = out;
                            }
                            for (int z2 = channels - 1; z2 >= 0; z2--) {
                                int i3 = dstBufferIndex2;
                                dstBufferIndex2++;
                                dstBuf.put(i3, buffer[z2]);
                            }
                            i = x + channels;
                        }
                    }
                } else {
                    for (int x2 = 0; x2 < w; x2++) {
                        int i4 = srcBufferIndex2;
                        srcBufferIndex2++;
                        int in2 = srcBuf.get(i4);
                        if (gamma == 1.0d) {
                            iRound = in2;
                        } else {
                            iRound = (int) Math.round(Math.pow(((double) in2) / 127.0d, gamma) * 127.0d);
                        }
                        byte out2 = (byte) iRound;
                        int i5 = dstBufferIndex2;
                        dstBufferIndex2++;
                        dstBuf.put(i5, out2);
                    }
                }
            } else if (channels > 1) {
                int i6 = 0;
                while (true) {
                    int x3 = i6;
                    if (x3 < w) {
                        for (int z3 = 0; z3 < channels; z3++) {
                            int i7 = srcBufferIndex2;
                            srcBufferIndex2++;
                            int in3 = srcBuf.get(i7) & 255;
                            if (gamma == 1.0d) {
                                bRound2 = (byte) in3;
                            } else if (gamma == 2.2d) {
                                bRound2 = gamma22[in3];
                            } else if (gamma == 0.45454545454545453d) {
                                bRound2 = gamma22inv[in3];
                            } else {
                                bRound2 = (byte) Math.round(Math.pow(((double) in3) / 255.0d, gamma) * 255.0d);
                            }
                            byte out3 = bRound2;
                            buffer[z3] = out3;
                        }
                        for (int z4 = channels - 1; z4 >= 0; z4--) {
                            int i8 = dstBufferIndex2;
                            dstBufferIndex2++;
                            dstBuf.put(i8, buffer[z4]);
                        }
                        i6 = x3 + channels;
                    }
                }
            } else {
                for (int x4 = 0; x4 < w; x4++) {
                    int i9 = srcBufferIndex2;
                    srcBufferIndex2++;
                    int in4 = srcBuf.get(i9) & 255;
                    if (gamma == 1.0d) {
                        bRound = (byte) in4;
                    } else if (gamma == 2.2d) {
                        bRound = gamma22[in4];
                    } else if (gamma == 0.45454545454545453d) {
                        bRound = gamma22inv[in4];
                    } else {
                        bRound = (byte) Math.round(Math.pow(((double) in4) / 255.0d, gamma) * 255.0d);
                    }
                    byte out4 = bRound;
                    int i10 = dstBufferIndex2;
                    dstBufferIndex2++;
                    dstBuf.put(i10, out4);
                }
            }
            srcLine += srcStep;
            dstLine += dstStep;
        }
    }

    public static void flipCopyWithGamma(ShortBuffer srcBuf, int srcBufferIndex, int srcStep, ShortBuffer dstBuf, int dstBufferIndex, int dstStep, boolean signed, double gamma, boolean flip, int channels) {
        int srcBufferIndex2;
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        if (!$assertionsDisabled && srcBuf == dstBuf) {
            throw new AssertionError();
        }
        int w = Math.min(srcStep, dstStep);
        int srcLine = srcBufferIndex;
        int dstLine = dstBufferIndex;
        short[] buffer = new short[channels];
        while (srcLine < srcBuf.capacity() && dstLine < dstBuf.capacity()) {
            if (flip) {
                srcBufferIndex2 = (srcBuf.capacity() - srcLine) - srcStep;
            } else {
                srcBufferIndex2 = srcLine;
            }
            int dstBufferIndex2 = dstLine;
            w = Math.min(Math.min(w, srcBuf.capacity() - srcBufferIndex2), dstBuf.capacity() - dstBufferIndex2);
            if (signed) {
                if (channels > 1) {
                    int i = 0;
                    while (true) {
                        int x = i;
                        if (x < w) {
                            for (int z = 0; z < channels; z++) {
                                int i2 = srcBufferIndex2;
                                srcBufferIndex2++;
                                int in = srcBuf.get(i2);
                                if (gamma == 1.0d) {
                                    iRound4 = in;
                                } else {
                                    iRound4 = (int) Math.round(Math.pow(((double) in) / 32767.0d, gamma) * 32767.0d);
                                }
                                short out = (short) iRound4;
                                buffer[z] = out;
                            }
                            for (int z2 = channels - 1; z2 >= 0; z2--) {
                                int i3 = dstBufferIndex2;
                                dstBufferIndex2++;
                                dstBuf.put(i3, buffer[z2]);
                            }
                            i = x + channels;
                        }
                    }
                } else {
                    for (int x2 = 0; x2 < w; x2++) {
                        int i4 = srcBufferIndex2;
                        srcBufferIndex2++;
                        int in2 = srcBuf.get(i4);
                        if (gamma == 1.0d) {
                            iRound3 = in2;
                        } else {
                            iRound3 = (int) Math.round(Math.pow(((double) in2) / 32767.0d, gamma) * 32767.0d);
                        }
                        short out2 = (short) iRound3;
                        int i5 = dstBufferIndex2;
                        dstBufferIndex2++;
                        dstBuf.put(i5, out2);
                    }
                }
            } else if (channels > 1) {
                int i6 = 0;
                while (true) {
                    int x3 = i6;
                    if (x3 < w) {
                        for (int z3 = 0; z3 < channels; z3++) {
                            int i7 = srcBufferIndex2;
                            srcBufferIndex2++;
                            int in3 = srcBuf.get(i7);
                            if (gamma == 1.0d) {
                                iRound2 = in3;
                            } else {
                                iRound2 = (int) Math.round(Math.pow(((double) in3) / 65535.0d, gamma) * 65535.0d);
                            }
                            short out3 = (short) iRound2;
                            buffer[z3] = out3;
                        }
                        for (int z4 = channels - 1; z4 >= 0; z4--) {
                            int i8 = dstBufferIndex2;
                            dstBufferIndex2++;
                            dstBuf.put(i8, buffer[z4]);
                        }
                        i6 = x3 + channels;
                    }
                }
            } else {
                for (int x4 = 0; x4 < w; x4++) {
                    int i9 = srcBufferIndex2;
                    srcBufferIndex2++;
                    int in4 = srcBuf.get(i9) & 65535;
                    if (gamma == 1.0d) {
                        iRound = in4;
                    } else {
                        iRound = (int) Math.round(Math.pow(((double) in4) / 65535.0d, gamma) * 65535.0d);
                    }
                    short out4 = (short) iRound;
                    int i10 = dstBufferIndex2;
                    dstBufferIndex2++;
                    dstBuf.put(i10, out4);
                }
            }
            srcLine += srcStep;
            dstLine += dstStep;
        }
    }

    public static void flipCopyWithGamma(IntBuffer srcBuf, int srcBufferIndex, int srcStep, IntBuffer dstBuf, int dstBufferIndex, int dstStep, double gamma, boolean flip, int channels) {
        int srcBufferIndex2;
        int iRound;
        int iRound2;
        if (!$assertionsDisabled && srcBuf == dstBuf) {
            throw new AssertionError();
        }
        int w = Math.min(srcStep, dstStep);
        int srcLine = srcBufferIndex;
        int dstLine = dstBufferIndex;
        int[] buffer = new int[channels];
        while (srcLine < srcBuf.capacity() && dstLine < dstBuf.capacity()) {
            if (flip) {
                srcBufferIndex2 = (srcBuf.capacity() - srcLine) - srcStep;
            } else {
                srcBufferIndex2 = srcLine;
            }
            int dstBufferIndex2 = dstLine;
            w = Math.min(Math.min(w, srcBuf.capacity() - srcBufferIndex2), dstBuf.capacity() - dstBufferIndex2);
            if (channels > 1) {
                int i = 0;
                while (true) {
                    int x = i;
                    if (x < w) {
                        for (int z = 0; z < channels; z++) {
                            int i2 = srcBufferIndex2;
                            srcBufferIndex2++;
                            int in = srcBuf.get(i2);
                            if (gamma == 1.0d) {
                                iRound2 = in;
                            } else {
                                iRound2 = (int) Math.round(Math.pow(((double) in) / 2.147483647E9d, gamma) * 2.147483647E9d);
                            }
                            int out = iRound2;
                            buffer[z] = out;
                        }
                        for (int z2 = channels - 1; z2 >= 0; z2--) {
                            int i3 = dstBufferIndex2;
                            dstBufferIndex2++;
                            dstBuf.put(i3, buffer[z2]);
                        }
                        i = x + channels;
                    }
                }
            } else {
                for (int x2 = 0; x2 < w; x2++) {
                    int i4 = srcBufferIndex2;
                    srcBufferIndex2++;
                    int in2 = srcBuf.get(i4);
                    if (gamma == 1.0d) {
                        iRound = in2;
                    } else {
                        iRound = (int) Math.round(Math.pow(((double) in2) / 2.147483647E9d, gamma) * 2.147483647E9d);
                    }
                    int out2 = iRound;
                    int i5 = dstBufferIndex2;
                    dstBufferIndex2++;
                    dstBuf.put(i5, out2);
                }
            }
            srcLine += srcStep;
            dstLine += dstStep;
        }
    }

    public static void flipCopyWithGamma(FloatBuffer srcBuf, int srcBufferIndex, int srcStep, FloatBuffer dstBuf, int dstBufferIndex, int dstStep, double gamma, boolean flip, int channels) {
        int srcBufferIndex2;
        float fPow;
        float fPow2;
        if (!$assertionsDisabled && srcBuf == dstBuf) {
            throw new AssertionError();
        }
        int w = Math.min(srcStep, dstStep);
        int srcLine = srcBufferIndex;
        int dstLine = dstBufferIndex;
        float[] buffer = new float[channels];
        while (srcLine < srcBuf.capacity() && dstLine < dstBuf.capacity()) {
            if (flip) {
                srcBufferIndex2 = (srcBuf.capacity() - srcLine) - srcStep;
            } else {
                srcBufferIndex2 = srcLine;
            }
            int dstBufferIndex2 = dstLine;
            w = Math.min(Math.min(w, srcBuf.capacity() - srcBufferIndex2), dstBuf.capacity() - dstBufferIndex2);
            if (channels > 1) {
                int i = 0;
                while (true) {
                    int x = i;
                    if (x < w) {
                        for (int z = 0; z < channels; z++) {
                            int i2 = srcBufferIndex2;
                            srcBufferIndex2++;
                            float in = srcBuf.get(i2);
                            if (gamma == 1.0d) {
                                fPow2 = in;
                            } else {
                                fPow2 = (float) Math.pow(in, gamma);
                            }
                            float out = fPow2;
                            buffer[z] = out;
                        }
                        for (int z2 = channels - 1; z2 >= 0; z2--) {
                            int i3 = dstBufferIndex2;
                            dstBufferIndex2++;
                            dstBuf.put(i3, buffer[z2]);
                        }
                        i = x + channels;
                    }
                }
            } else {
                for (int x2 = 0; x2 < w; x2++) {
                    int i4 = srcBufferIndex2;
                    srcBufferIndex2++;
                    float in2 = srcBuf.get(i4);
                    if (gamma == 1.0d) {
                        fPow = in2;
                    } else {
                        fPow = (float) Math.pow(in2, gamma);
                    }
                    float out2 = fPow;
                    int i5 = dstBufferIndex2;
                    dstBufferIndex2++;
                    dstBuf.put(i5, out2);
                }
            }
            srcLine += srcStep;
            dstLine += dstStep;
        }
    }

    public static void flipCopyWithGamma(DoubleBuffer srcBuf, int srcBufferIndex, int srcStep, DoubleBuffer dstBuf, int dstBufferIndex, int dstStep, double gamma, boolean flip, int channels) {
        int srcBufferIndex2;
        double dPow;
        double dPow2;
        if (!$assertionsDisabled && srcBuf == dstBuf) {
            throw new AssertionError();
        }
        int w = Math.min(srcStep, dstStep);
        int srcLine = srcBufferIndex;
        int dstLine = dstBufferIndex;
        double[] buffer = new double[channels];
        while (srcLine < srcBuf.capacity() && dstLine < dstBuf.capacity()) {
            if (flip) {
                srcBufferIndex2 = (srcBuf.capacity() - srcLine) - srcStep;
            } else {
                srcBufferIndex2 = srcLine;
            }
            int dstBufferIndex2 = dstLine;
            w = Math.min(Math.min(w, srcBuf.capacity() - srcBufferIndex2), dstBuf.capacity() - dstBufferIndex2);
            if (channels > 1) {
                int i = 0;
                while (true) {
                    int x = i;
                    if (x < w) {
                        for (int z = 0; z < channels; z++) {
                            int i2 = srcBufferIndex2;
                            srcBufferIndex2++;
                            double in = srcBuf.get(i2);
                            if (gamma == 1.0d) {
                                dPow2 = in;
                            } else {
                                dPow2 = Math.pow(in, gamma);
                            }
                            double out = dPow2;
                            buffer[z] = out;
                        }
                        for (int z2 = channels - 1; z2 >= 0; z2--) {
                            int i3 = dstBufferIndex2;
                            dstBufferIndex2++;
                            dstBuf.put(i3, buffer[z2]);
                        }
                        i = x + channels;
                    }
                }
            } else {
                for (int x2 = 0; x2 < w; x2++) {
                    int i4 = srcBufferIndex2;
                    srcBufferIndex2++;
                    double in2 = srcBuf.get(i4);
                    if (gamma == 1.0d) {
                        dPow = in2;
                    } else {
                        dPow = Math.pow(in2, gamma);
                    }
                    double out2 = dPow;
                    int i5 = dstBufferIndex2;
                    dstBufferIndex2++;
                    dstBuf.put(i5, out2);
                }
            }
            srcLine += srcStep;
            dstLine += dstStep;
        }
    }

    public static void applyGamma(Frame frame, double gamma) {
        applyGamma(frame.image[0], frame.imageDepth, frame.imageStride, gamma);
    }

    public static void applyGamma(Buffer buffer, int depth, int stride, double gamma) {
        if (gamma == 1.0d) {
            return;
        }
        switch (depth) {
            case Frame.DEPTH_INT /* -32 */:
                flipCopyWithGamma(((IntBuffer) buffer).asReadOnlyBuffer(), 0, stride, (IntBuffer) buffer, 0, stride, gamma, false, 0);
                return;
            case -16:
                flipCopyWithGamma(((ShortBuffer) buffer).asReadOnlyBuffer(), 0, stride, (ShortBuffer) buffer, 0, stride, true, gamma, false, 0);
                return;
            case -8:
                flipCopyWithGamma(((ByteBuffer) buffer).asReadOnlyBuffer(), 0, stride, (ByteBuffer) buffer, 0, stride, true, gamma, false, 0);
                return;
            case 8:
                flipCopyWithGamma(((ByteBuffer) buffer).asReadOnlyBuffer(), 0, stride, (ByteBuffer) buffer, 0, stride, false, gamma, false, 0);
                return;
            case 16:
                flipCopyWithGamma(((ShortBuffer) buffer).asReadOnlyBuffer(), 0, stride, (ShortBuffer) buffer, 0, stride, false, gamma, false, 0);
                return;
            case 32:
                flipCopyWithGamma(((FloatBuffer) buffer).asReadOnlyBuffer(), 0, stride, (FloatBuffer) buffer, 0, stride, gamma, false, 0);
                return;
            case 64:
                flipCopyWithGamma(((DoubleBuffer) buffer).asReadOnlyBuffer(), 0, stride, (DoubleBuffer) buffer, 0, stride, gamma, false, 0);
                return;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                return;
        }
    }

    public static void copy(Frame frame, BufferedImage bufferedImage) {
        copy(frame, bufferedImage, 1.0d);
    }

    public static void copy(Frame frame, BufferedImage bufferedImage, double gamma) {
        copy(frame, bufferedImage, gamma, false, (Rectangle) null);
    }

    public static void copy(Frame frame, BufferedImage bufferedImage, double gamma, boolean flipChannels, Rectangle roi) {
        Buffer in = frame.image[0];
        int bufferIndex = roi == null ? 0 : (roi.y * frame.imageStride) + (roi.x * frame.imageChannels);
        ComponentSampleModel sampleModel = bufferedImage.getSampleModel();
        WritableRaster raster = bufferedImage.getRaster();
        DataBufferByte dataBuffer = raster.getDataBuffer();
        int x = -raster.getSampleModelTranslateX();
        int y = -raster.getSampleModelTranslateY();
        int step = sampleModel.getWidth() * sampleModel.getNumBands();
        int channels = sampleModel.getNumBands();
        if (sampleModel instanceof ComponentSampleModel) {
            step = sampleModel.getScanlineStride();
            channels = sampleModel.getPixelStride();
        } else if (sampleModel instanceof SinglePixelPackedSampleModel) {
            step = ((SinglePixelPackedSampleModel) sampleModel).getScanlineStride();
            channels = 1;
        } else if (sampleModel instanceof MultiPixelPackedSampleModel) {
            step = ((MultiPixelPackedSampleModel) sampleModel).getScanlineStride();
            channels = ((MultiPixelPackedSampleModel) sampleModel).getPixelBitStride() / 8;
        }
        int start = (y * step) + (x * channels);
        if (dataBuffer instanceof DataBufferByte) {
            byte[] a2 = dataBuffer.getData();
            flipCopyWithGamma((ByteBuffer) in, bufferIndex, frame.imageStride, ByteBuffer.wrap(a2), start, step, false, gamma, false, flipChannels ? channels : 0);
            return;
        }
        if (dataBuffer instanceof DataBufferDouble) {
            double[] a3 = ((DataBufferDouble) dataBuffer).getData();
            flipCopyWithGamma((DoubleBuffer) in, bufferIndex, frame.imageStride, DoubleBuffer.wrap(a3), start, step, gamma, false, flipChannels ? channels : 0);
            return;
        }
        if (dataBuffer instanceof DataBufferFloat) {
            float[] a4 = ((DataBufferFloat) dataBuffer).getData();
            flipCopyWithGamma((FloatBuffer) in, bufferIndex, frame.imageStride, FloatBuffer.wrap(a4), start, step, gamma, false, flipChannels ? channels : 0);
            return;
        }
        if (dataBuffer instanceof DataBufferInt) {
            int[] a5 = ((DataBufferInt) dataBuffer).getData();
            int stride = frame.imageStride;
            if (in instanceof ByteBuffer) {
                in = ((ByteBuffer) in).order(flipChannels ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN).asIntBuffer();
                stride /= 4;
            }
            flipCopyWithGamma((IntBuffer) in, bufferIndex, stride, IntBuffer.wrap(a5), start, step, gamma, false, flipChannels ? channels : 0);
            return;
        }
        if (dataBuffer instanceof DataBufferShort) {
            short[] a6 = ((DataBufferShort) dataBuffer).getData();
            flipCopyWithGamma((ShortBuffer) in, bufferIndex, frame.imageStride, ShortBuffer.wrap(a6), start, step, true, gamma, false, flipChannels ? channels : 0);
        } else if (dataBuffer instanceof DataBufferUShort) {
            short[] a7 = ((DataBufferUShort) dataBuffer).getData();
            flipCopyWithGamma((ShortBuffer) in, bufferIndex, frame.imageStride, ShortBuffer.wrap(a7), start, step, false, gamma, false, flipChannels ? channels : 0);
        } else if (!$assertionsDisabled) {
            throw new AssertionError();
        }
    }

    public static void copy(BufferedImage image, Frame frame) {
        copy(image, frame, 1.0d);
    }

    public static void copy(BufferedImage image, Frame frame, double gamma) {
        copy(image, frame, gamma, false, (Rectangle) null);
    }

    public static void copy(BufferedImage image, Frame frame, double gamma, boolean flipChannels, Rectangle roi) {
        Buffer out = frame.image[0];
        int bufferIndex = roi == null ? 0 : (roi.y * frame.imageStride) + (roi.x * frame.imageChannels);
        ComponentSampleModel sampleModel = image.getSampleModel();
        WritableRaster raster = image.getRaster();
        DataBufferByte dataBuffer = raster.getDataBuffer();
        int x = -raster.getSampleModelTranslateX();
        int y = -raster.getSampleModelTranslateY();
        int step = sampleModel.getWidth() * sampleModel.getNumBands();
        int channels = sampleModel.getNumBands();
        if (sampleModel instanceof ComponentSampleModel) {
            step = sampleModel.getScanlineStride();
            channels = sampleModel.getPixelStride();
        } else if (sampleModel instanceof SinglePixelPackedSampleModel) {
            step = ((SinglePixelPackedSampleModel) sampleModel).getScanlineStride();
            channels = 1;
        } else if (sampleModel instanceof MultiPixelPackedSampleModel) {
            step = ((MultiPixelPackedSampleModel) sampleModel).getScanlineStride();
            channels = ((MultiPixelPackedSampleModel) sampleModel).getPixelBitStride() / 8;
        }
        int start = (y * step) + (x * channels);
        if (dataBuffer instanceof DataBufferByte) {
            byte[] a2 = dataBuffer.getData();
            flipCopyWithGamma(ByteBuffer.wrap(a2), start, step, (ByteBuffer) out, bufferIndex, frame.imageStride, false, gamma, false, flipChannels ? channels : 0);
            return;
        }
        if (dataBuffer instanceof DataBufferDouble) {
            double[] a3 = ((DataBufferDouble) dataBuffer).getData();
            flipCopyWithGamma(DoubleBuffer.wrap(a3), start, step, (DoubleBuffer) out, bufferIndex, frame.imageStride, gamma, false, flipChannels ? channels : 0);
            return;
        }
        if (dataBuffer instanceof DataBufferFloat) {
            float[] a4 = ((DataBufferFloat) dataBuffer).getData();
            flipCopyWithGamma(FloatBuffer.wrap(a4), start, step, (FloatBuffer) out, bufferIndex, frame.imageStride, gamma, false, flipChannels ? channels : 0);
            return;
        }
        if (dataBuffer instanceof DataBufferInt) {
            int[] a5 = ((DataBufferInt) dataBuffer).getData();
            int stride = frame.imageStride;
            if (out instanceof ByteBuffer) {
                out = ((ByteBuffer) out).order(flipChannels ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN).asIntBuffer();
                stride /= 4;
            }
            flipCopyWithGamma(IntBuffer.wrap(a5), start, step, (IntBuffer) out, bufferIndex, stride, gamma, false, flipChannels ? channels : 0);
            return;
        }
        if (dataBuffer instanceof DataBufferShort) {
            short[] a6 = ((DataBufferShort) dataBuffer).getData();
            flipCopyWithGamma(ShortBuffer.wrap(a6), start, step, (ShortBuffer) out, bufferIndex, frame.imageStride, true, gamma, false, flipChannels ? channels : 0);
        } else if (dataBuffer instanceof DataBufferUShort) {
            short[] a7 = ((DataBufferUShort) dataBuffer).getData();
            flipCopyWithGamma(ShortBuffer.wrap(a7), start, step, (ShortBuffer) out, bufferIndex, frame.imageStride, false, gamma, false, flipChannels ? channels : 0);
        } else if (!$assertionsDisabled) {
            throw new AssertionError();
        }
    }

    public static int getBufferedImageType(Frame frame) {
        int type = 0;
        if (frame.imageChannels == 1) {
            if (frame.imageDepth == 8 || frame.imageDepth == -8) {
                type = 10;
            } else if (frame.imageDepth == 16) {
                type = 11;
            }
        } else if (frame.imageChannels == 3) {
            if (frame.imageDepth == 8 || frame.imageDepth == -8) {
                type = 5;
            }
        } else if (frame.imageChannels == 4 && (frame.imageDepth == 8 || frame.imageDepth == -8)) {
            type = 6;
        }
        return type;
    }

    public BufferedImage getBufferedImage(Frame frame) {
        return getBufferedImage(frame, 1.0d);
    }

    public BufferedImage getBufferedImage(Frame frame, double gamma) {
        return getBufferedImage(frame, gamma, false, null);
    }

    public BufferedImage getBufferedImage(Frame frame, double gamma, boolean flipChannels, ColorSpace cs) {
        if (frame == null || frame.image == null) {
            return null;
        }
        int type = getBufferedImageType(frame);
        if (this.bufferedImage == null || this.bufferedImage.getWidth() != frame.imageWidth || this.bufferedImage.getHeight() != frame.imageHeight || this.bufferedImage.getType() != type) {
            this.bufferedImage = (type == 0 || cs != null) ? null : new BufferedImage(frame.imageWidth, frame.imageHeight, type);
        }
        if (this.bufferedImage == null) {
            boolean alpha = false;
            int[] offsets = null;
            if (frame.imageChannels == 1) {
                alpha = false;
                if (cs == null) {
                    cs = ColorSpace.getInstance(1003);
                }
                offsets = new int[]{0};
            } else if (frame.imageChannels == 3) {
                alpha = false;
                if (cs == null) {
                    cs = ColorSpace.getInstance(1004);
                }
                offsets = new int[]{2, 1, 0};
            } else if (frame.imageChannels == 4) {
                alpha = true;
                if (cs == null) {
                    cs = ColorSpace.getInstance(1004);
                }
                offsets = new int[]{0, 1, 2, 3};
            } else if (!$assertionsDisabled) {
                throw new AssertionError();
            }
            ComponentColorModel componentColorModel = null;
            WritableRaster wr = null;
            if (frame.imageDepth == 8 || frame.imageDepth == -8) {
                componentColorModel = new ComponentColorModel(cs, alpha, false, 1, 0);
                wr = Raster.createWritableRaster(new ComponentSampleModel(0, frame.imageWidth, frame.imageHeight, frame.imageChannels, frame.imageStride, offsets), (Point) null);
            } else if (frame.imageDepth == 16) {
                componentColorModel = new ComponentColorModel(cs, alpha, false, 1, 1);
                wr = Raster.createWritableRaster(new ComponentSampleModel(1, frame.imageWidth, frame.imageHeight, frame.imageChannels, frame.imageStride, offsets), (Point) null);
            } else if (frame.imageDepth == -16) {
                componentColorModel = new ComponentColorModel(cs, alpha, false, 1, 2);
                wr = Raster.createWritableRaster(new ComponentSampleModel(2, frame.imageWidth, frame.imageHeight, frame.imageChannels, frame.imageStride, offsets), (Point) null);
            } else if (frame.imageDepth == -32) {
                componentColorModel = new ComponentColorModel(cs, alpha, false, 1, 3);
                wr = Raster.createWritableRaster(new ComponentSampleModel(3, frame.imageWidth, frame.imageHeight, frame.imageChannels, frame.imageStride, offsets), (Point) null);
            } else if (frame.imageDepth == 32) {
                componentColorModel = new ComponentColorModel(cs, alpha, false, 1, 4);
                wr = Raster.createWritableRaster(new ComponentSampleModel(4, frame.imageWidth, frame.imageHeight, frame.imageChannels, frame.imageStride, offsets), (Point) null);
            } else if (frame.imageDepth == 64) {
                componentColorModel = new ComponentColorModel(cs, alpha, false, 1, 5);
                wr = Raster.createWritableRaster(new ComponentSampleModel(5, frame.imageWidth, frame.imageHeight, frame.imageChannels, frame.imageStride, offsets), (Point) null);
            } else if (!$assertionsDisabled) {
                throw new AssertionError();
            }
            this.bufferedImage = new BufferedImage(componentColorModel, wr, false, (Hashtable) null);
        }
        if (this.bufferedImage != null) {
            copy(frame, this.bufferedImage, gamma, flipChannels, (Rectangle) null);
        }
        return this.bufferedImage;
    }

    public Frame getFrame(BufferedImage image) {
        return getFrame(image, 1.0d);
    }

    public Frame getFrame(BufferedImage image, double gamma) {
        return getFrame(image, gamma, false);
    }

    public Frame getFrame(BufferedImage image, double gamma, boolean flipChannels) {
        if (image == null) {
            return null;
        }
        SampleModel sm = image.getSampleModel();
        int depth = 0;
        int numChannels = sm.getNumBands();
        switch (image.getType()) {
            case 1:
            case 2:
            case 3:
            case 4:
                depth = 8;
                numChannels = 4;
                break;
        }
        if (depth == 0 || numChannels == 0) {
            switch (sm.getDataType()) {
                case 0:
                    depth = 8;
                    break;
                case 1:
                    depth = 16;
                    break;
                case 2:
                    depth = -16;
                    break;
                case 3:
                    depth = -32;
                    break;
                case 4:
                    depth = 32;
                    break;
                case 5:
                    depth = 64;
                    break;
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    break;
            }
        }
        if (this.frame == null || this.frame.imageWidth != image.getWidth() || this.frame.imageHeight != image.getHeight() || this.frame.imageDepth != depth || this.frame.imageChannels != numChannels) {
            if (this.frame != null) {
                this.frame.close();
            }
            this.frame = new Frame(image.getWidth(), image.getHeight(), depth, numChannels);
        }
        copy(image, this.frame, gamma, flipChannels, (Rectangle) null);
        return this.frame;
    }
}
