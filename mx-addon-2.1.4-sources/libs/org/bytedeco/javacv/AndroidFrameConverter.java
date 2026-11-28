package org.bytedeco.javacv;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/AndroidFrameConverter.class */
public class AndroidFrameConverter extends FrameConverter<Bitmap> {
    Bitmap bitmap;
    ByteBuffer buffer;
    byte[] row;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !AndroidFrameConverter.class.desiredAssertionStatus();
    }

    public Frame convert(byte[] data, int width, int height) {
        if (this.frame == null || this.frame.imageWidth != width || this.frame.imageHeight != height || this.frame.imageChannels != 3) {
            if (this.frame != null) {
                this.frame.close();
            }
            this.frame = new Frame(width, height, 8, 3);
        }
        ByteBuffer out = (ByteBuffer) this.frame.image[0];
        int stride = this.frame.imageStride;
        int offset = height * width;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int Y = data[(i * width) + j] & 255;
                int V = data[offset + ((i / 2) * width) + (2 * (j / 2))] & 255;
                int Y2 = Y - 16;
                int U = (data[((offset + ((i / 2) * width)) + (2 * (j / 2))) + 1] & 255) - 128;
                int V2 = V - 128;
                if (Y2 < 0) {
                    Y2 = 0;
                }
                int B = (1192 * Y2) + (2066 * U);
                int G = ((1192 * Y2) - (833 * V2)) - (400 * U);
                int R = (1192 * Y2) + (1634 * V2);
                int R2 = Math.min(262143, Math.max(0, R));
                int G2 = Math.min(262143, Math.max(0, G));
                int B2 = Math.min(262143, Math.max(0, B));
                int R3 = (R2 >> 10) & avcodec.AV_CODEC_ID_SGA_VIDEO;
                int G3 = (G2 >> 10) & avcodec.AV_CODEC_ID_SGA_VIDEO;
                out.put((i * stride) + (3 * j), (byte) ((B2 >> 10) & avcodec.AV_CODEC_ID_SGA_VIDEO));
                out.put((i * stride) + (3 * j) + 1, (byte) G3);
                out.put((i * stride) + (3 * j) + 2, (byte) R3);
            }
        }
        return this.frame;
    }

    @Override // org.bytedeco.javacv.FrameConverter
    public Frame convert(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int channels = 0;
        switch (AnonymousClass1.$SwitchMap$android$graphics$Bitmap$Config[bitmap.getConfig().ordinal()]) {
            case 1:
                channels = 1;
                break;
            case 2:
            case 3:
                channels = 2;
                break;
            case 4:
                channels = 4;
                break;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
        }
        if (this.frame == null || this.frame.imageWidth != bitmap.getWidth() || this.frame.imageStride != bitmap.getRowBytes() || this.frame.imageHeight != bitmap.getHeight() || this.frame.imageChannels != channels) {
            if (this.frame != null) {
                this.frame.close();
            }
            this.frame = new Frame(bitmap.getWidth(), bitmap.getHeight(), 8, channels, bitmap.getRowBytes());
        }
        bitmap.copyPixelsToBuffer(this.frame.image[0].position(0));
        return this.frame;
    }

    /* JADX INFO: renamed from: org.bytedeco.javacv.AndroidFrameConverter$1, reason: invalid class name */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/AndroidFrameConverter$1.class */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$Config = new int[Bitmap.Config.values().length];

        static {
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_8888.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    ByteBuffer gray2rgba(ByteBuffer in, int width, int height, int stride, int rowBytes) {
        if (this.buffer == null || this.buffer.capacity() < height * rowBytes) {
            this.buffer = ByteBuffer.allocate(height * rowBytes);
        }
        if (this.row == null || this.row.length != stride) {
            this.row = new byte[stride];
        }
        for (int y = 0; y < height; y++) {
            in.position(y * stride);
            in.get(this.row);
            for (int x = 0; x < width; x++) {
                byte B = this.row[x];
                int rgba = ((B & 255) << 24) | ((B & 255) << 16) | ((B & 255) << 8) | avcodec.AV_CODEC_ID_SGA_VIDEO;
                this.buffer.putInt((y * rowBytes) + (4 * x), rgba);
            }
        }
        return this.buffer;
    }

    ByteBuffer bgr2rgba(ByteBuffer in, int width, int height, int stride, int rowBytes) {
        int i;
        if (!in.order().equals(ByteOrder.LITTLE_ENDIAN)) {
            in = in.order(ByteOrder.LITTLE_ENDIAN);
        }
        if (this.buffer == null || this.buffer.capacity() < height * rowBytes) {
            this.buffer = ByteBuffer.allocate(height * rowBytes);
        }
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (x < width - 1 || y < height - 1) {
                    i = in.getInt((y * stride) + (3 * x));
                } else {
                    int b = in.get((y * stride) + (3 * x)) & 255;
                    int g = in.get((y * stride) + (3 * x) + 1) & 255;
                    int r = in.get((y * stride) + (3 * x) + 2) & 255;
                    i = (r << 16) | (g << 8) | b;
                }
                int rgb = i;
                this.buffer.putInt((y * rowBytes) + (4 * x), (rgb << 8) | avcodec.AV_CODEC_ID_SGA_VIDEO);
            }
        }
        return this.buffer;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.bytedeco.javacv.FrameConverter
    public Bitmap convert(Frame frame) {
        if (frame == null || frame.image == null) {
            return null;
        }
        Bitmap.Config config = null;
        switch (frame.imageChannels) {
            case 1:
            case 3:
            case 4:
                config = Bitmap.Config.ARGB_8888;
                break;
            case 2:
                config = Bitmap.Config.RGB_565;
                break;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
        }
        if (this.bitmap == null || this.bitmap.getWidth() != frame.imageWidth || this.bitmap.getHeight() != frame.imageHeight || this.bitmap.getConfig() != config) {
            this.bitmap = Bitmap.createBitmap(frame.imageWidth, frame.imageHeight, config);
        }
        ByteBuffer in = (ByteBuffer) frame.image[0];
        int width = frame.imageWidth;
        int height = frame.imageHeight;
        int stride = frame.imageStride;
        int rowBytes = this.bitmap.getRowBytes();
        if (frame.imageChannels == 1) {
            gray2rgba(in, width, height, stride, rowBytes);
            this.bitmap.copyPixelsFromBuffer(this.buffer.position(0));
        } else if (frame.imageChannels == 3) {
            bgr2rgba(in, width, height, stride, rowBytes);
            this.bitmap.copyPixelsFromBuffer(this.buffer.position(0));
        } else {
            this.bitmap.copyPixelsFromBuffer(in.position(0));
        }
        return this.bitmap;
    }
}
