package a.a.a.b.c.c;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/c/c.class */
class c {
    final int f;
    boolean k;
    int i;
    int h;
    boolean j;
    private final Char2ObjectArrayMap g;
    Font d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final char f170a;
    final char b;
    final class_2960 e;
    final Font c;

    public void f() {
        if (this.j || this.k) {
            return;
        }
        int i = (this.b - this.f170a) - 1;
        int iCeil = (int) (Math.ceil(Math.sqrt(i)) * 1.5d);
        this.g.clear();
        int i2 = 0;
        int i3 = 0;
        int iMax = 0;
        int iMax2 = 0;
        int i4 = 0;
        int i5 = 0;
        int iMax3 = 0;
        ArrayList<e> arrayList = new ArrayList();
        FontRenderContext fontRenderContext = new FontRenderContext(new AffineTransform(), true, false);
        while (i2 <= i) {
            char c = (char) (this.f170a + i2);
            Rectangle2D stringBounds = e(c).getStringBounds(String.valueOf(c), fontRenderContext);
            int iCeil2 = (int) Math.ceil(stringBounds.getWidth());
            int iCeil3 = (int) Math.ceil(stringBounds.getHeight());
            i2++;
            iMax = Math.max(iMax, i4 + iCeil2);
            iMax2 = Math.max(iMax2, i5 + iCeil3);
            if (i3 >= iCeil) {
                i4 = 0;
                i5 += iMax3 + this.f;
                i3 = 0;
                iMax3 = 0;
            }
            iMax3 = Math.max(iMax3, iCeil3);
            arrayList.add(new e(i4, i5, iCeil2, iCeil3, c, this));
            i4 += iCeil2 + this.f;
            i3++;
        }
        BufferedImage bufferedImage = new BufferedImage(Math.max(iMax + this.f, 1), Math.max(iMax2 + this.f, 1), 2);
        this.h = bufferedImage.getWidth();
        this.i = bufferedImage.getHeight();
        Graphics2D graphics2DCreateGraphics = bufferedImage.createGraphics();
        graphics2DCreateGraphics.setColor(new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 0));
        graphics2DCreateGraphics.fillRect(0, 0, this.h, this.i);
        graphics2DCreateGraphics.setColor(Color.WHITE);
        graphics2DCreateGraphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
        graphics2DCreateGraphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        graphics2DCreateGraphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        for (e eVar : arrayList) {
            graphics2DCreateGraphics.setFont(e(eVar.ad()));
            graphics2DCreateGraphics.drawString(String.valueOf(eVar.ad()), eVar.Z(), eVar.aa() + graphics2DCreateGraphics.getFontMetrics().getAscent());
            this.g.put(eVar.ad(), eVar);
        }
        if (a(this.e, bufferedImage)) {
            this.j = true;
        } else {
            this.k = true;
        }
    }

    public c(char from, char to, Font font, class_2960 identifier, int padding) {
        this.g = new Char2ObjectArrayMap();
        this.j = false;
        this.k = false;
        this.f170a = from;
        this.b = to;
        this.c = font;
        this.e = identifier;
        this.f = padding;
    }

    private Font e(char c) {
        return this.c.canDisplay(c) ? this.c : (Font) Objects.requireNonNullElse(this.d, this.c);
    }

    public c(char from, char to, Font font, Font secondFont, class_2960 identifier, int padding) {
        this(from, to, font, identifier, padding);
        this.d = secondFont;
    }

    public static boolean a(class_2960 i, BufferedImage bi) {
        Object obj;
        class_1011 class_1011Var = null;
        class_1043 class_1043Var = null;
        try {
            int width = bi.getWidth();
            int height = bi.getHeight();
            class_1011 class_1011Var2 = new class_1011(class_1011.class_1012.field_4997, width, height, false);
            WritableRaster raster = bi.getRaster();
            ColorModel colorModel = bi.getColorModel();
            int numBands = raster.getNumBands();
            int dataType = raster.getDataBuffer().getDataType();
            switch (dataType) {
                case 0:
                    obj = new byte[numBands];
                    break;
                case 1:
                    obj = new short[numBands];
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown data buffer type: " + dataType);
                case 3:
                    obj = new int[numBands];
                    break;
                case 4:
                    obj = new float[numBands];
                    break;
                case 5:
                    obj = new double[numBands];
                    break;
            }
            Object obj2 = obj;
            for (int i2 = 0; i2 < height; i2++) {
                for (int i3 = 0; i3 < width; i3++) {
                    raster.getDataElements(i3, i2, obj2);
                    int alpha = colorModel.getAlpha(obj2);
                    class_1011Var2.method_4305(i3, i2, (alpha << 24) | (colorModel.getBlue(obj2) << 16) | (colorModel.getGreen(obj2) << 8) | colorModel.getRed(obj2));
                }
            }
            class_1043 class_1043Var2 = new class_1043(class_1011Var2);
            if (!RenderSystem.isOnRenderThread()) {
                RenderSystem.recordRenderCall(() -> {
                    class_1043Var2.method_4524();
                    class_310.method_1551().method_1531().method_4616(i, class_1043Var2);
                });
                return true;
            }
            class_1043Var2.method_4524();
            class_310.method_1551().method_1531().method_4616(i, class_1043Var2);
            return true;
        } catch (Throwable th) {
            if (0 != 0) {
                class_1043Var.close();
            } else if (0 != 0) {
                class_1011Var.close();
            }
            th.printStackTrace();
            return false;
        }
    }

    public e b(char c) {
        if (!this.j && !this.k) {
            f();
        }
        if (this.j) {
            return (e) this.g.get(c);
        }
        return null;
    }

    public boolean d(char c) {
        return c >= this.f170a && c < this.b;
    }

    public void c() {
        class_310.method_1551().method_1531().method_4615(this.e);
        this.g.clear();
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
    }
}
