package a.a.a.b.c.c;

import a.a.a.a.b.b.o;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.E;
import a.a.a.b.a.a.i.EnumC0171l;
import a.a.a.b.c.i;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2IntArrayMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.awt.Color;
import java.awt.Font;
import java.io.Closeable;
import java.security.MessageDigest;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.bytedeco.ffmpeg.global.avcodec;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/c/b.class */
public class b implements Closeable {
    private int i;
    private Font L;
    private Future N;
    private boolean O;
    private final ObjectList e;
    private final int I;
    private final Char2ObjectArrayMap f;
    private final String K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Char2IntArrayMap f169a;
    private Font M;
    private static final ExecutorService G;
    private final int J;
    private final float d;
    private final Object2ObjectMap H;
    private int g;
    static Object P;

    public b(Font font, float sizePx) {
        this(font, sizePx, 256, 5, null);
    }

    @Nullable
    private e O(char glyph) {
        return (e) this.f.computeIfAbsent(glyph, this::N);
    }

    public b(Font font, Font secondFont, float sizePx, int charactersPerPage, int paddingBetweenCharacters, @Nullable String prebakeCharacters) {
        this(font, sizePx, charactersPerPage, paddingBetweenCharacters, prebakeCharacters);
        this.M = secondFont.deriveFont(sizePx * this.g);
    }

    public void T(class_4587 stack, String s, double x, double y, int color) {
        V(stack, s, (float) x, (float) y, ((color >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((color >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (color & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((color >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f);
    }

    public void S(class_4587 stack, String s, double x, double y, Color color, boolean shadow) {
        i(stack, s, (float) x, (float) y, color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha(), shadow);
    }

    public void X(class_4587 stack, String s, double x, double y, Color color) {
        V(stack, s, (float) (x - ((double) (Y(s) / 2.0f))), (float) y, color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
    }

    public float m(String text) {
        float fMax;
        char[] charArray = b(text).toCharArray();
        if (charArray.length == 0) {
            charArray = new char[]{' '};
        }
        float fAc = 0.0f;
        float f = 0.0f;
        for (char c : charArray) {
            if (c == '\n') {
                if (fAc == 0.0f) {
                    fAc = O(' ') == null ? 0.0f : ((e) Objects.requireNonNull(O(' '))).ac() / this.g;
                }
                f += fAc;
                fMax = 0.0f;
            } else {
                e eVarO = O(c);
                fMax = Math.max(eVarO == null ? 0.0f : eVarO.ac() / this.g, fAc);
            }
            fAc = fMax;
        }
        return fAc + f;
    }

    private Future L() {
        return G.submit(() -> {
            for (char c : this.K.toCharArray()) {
                if (Thread.interrupted()) {
                    return null;
                }
                O(c);
            }
            return null;
        });
    }

    private static String I() {
        return (String) IntStream.range(0, 32).mapToObj(operand -> {
            return String.valueOf((char) new Random().nextInt(97, 123));
        }).collect(Collectors.joining());
    }

    public void W(class_4587 stack, String s, double x, double y, int color) {
        V(stack, s, (float) (x - ((double) (Y(s) / 2.0f))), (float) y, ((color >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((color >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (color & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((color >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f);
    }

    public b(Font font, float sizePx, int charactersPerPage, int paddingBetweenCharacters, @Nullable String prebakeCharacters) {
        this.H = new Object2ObjectOpenHashMap();
        this.e = new ObjectArrayList();
        this.f = new Char2ObjectArrayMap();
        this.g = 0;
        this.i = -1;
        this.d = sizePx;
        this.I = charactersPerPage;
        this.J = paddingBetweenCharacters;
        this.K = prebakeCharacters;
        K(font, sizePx);
    }

    public void i(class_4587 stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec, boolean shadow) {
        if (this.N != null && !this.N.isDone()) {
            try {
                this.N.get();
            } catch (InterruptedException | ExecutionException e) {
            }
        }
        c();
        float red = r;
        float green = g;
        float blue = elementCodec;
        float f = r;
        float f2 = g;
        float f3 = elementCodec;
        boolean zAc = ac();
        if (zAc) {
            Color colorLX = C0170k.lH().lX(((double) y) / 10.0d);
            red = colorLX.getRed() / 255.0f;
            green = colorLX.getGreen() / 255.0f;
            blue = colorLX.getBlue() / 255.0f;
            f = red;
            f2 = green;
            f3 = blue;
        }
        stack.method_22903();
        stack.method_22904(J(x, 1), J(y, 1), 0.0d);
        stack.method_22905(1.0f / this.g, 1.0f / this.g, 1.0f);
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        GL11.glTexParameteri(3553, 10241, 9729);
        RenderSystem.setShader(class_757::method_34543);
        Matrix4f matrix4fMethod_23761 = stack.method_23760().method_23761();
        char[] charArray = s.toCharArray();
        float fAb = 0.0f;
        float fM = 0.0f;
        boolean z = false;
        int i = 0;
        synchronized (this.H) {
            for (int i2 = 0; i2 < charArray.length; i2++) {
                try {
                    char c = charArray[i2];
                    if (z) {
                        z = false;
                        char upperCase = Character.toUpperCase(c);
                        if (f169a.containsKey(upperCase)) {
                            int[] iArrO = o(f169a.get(upperCase));
                            f = iArrO[0] / 255.0f;
                            f2 = iArrO[1] / 255.0f;
                            f3 = iArrO[2] / 255.0f;
                        } else if (upperCase == 'R') {
                            f = red;
                            f2 = green;
                            f3 = blue;
                        }
                    } else if (c == 167) {
                        z = true;
                    } else if (c == '\n') {
                        fM += m(s.substring(i, i2)) * this.g;
                        fAb = 0.0f;
                        i = i2 + 1;
                        if (zAc) {
                            Color colorLX2 = C0170k.lH().lX(((double) (y + fM)) / 10.0d);
                            red = colorLX2.getRed() / 255.0f;
                            green = colorLX2.getGreen() / 255.0f;
                            blue = colorLX2.getBlue() / 255.0f;
                            f = red;
                            f2 = green;
                            f3 = blue;
                        }
                    } else {
                        e eVarO = O(c);
                        if (eVarO != null) {
                            if (eVarO.ad() != ' ') {
                                class_2960 class_2960Var = eVarO.ae().e;
                                if (shadow) {
                                    ((ObjectList) this.H.computeIfAbsent(class_2960Var, integer -> {
                                        return new ObjectArrayList();
                                    })).add(new d(fAb + 1.0f, fM + 1.0f, 0.0f, 0.0f, 0.0f, eVarO));
                                }
                                ((ObjectList) this.H.computeIfAbsent(class_2960Var, integer2 -> {
                                    return new ObjectArrayList();
                                })).add(new d(fAb, fM, f, f2, f3, eVarO));
                            }
                            fAb += eVarO.ab();
                        }
                    }
                } catch (Throwable th) {
                    this.H.clear();
                    throw th;
                }
            }
            ObjectIterator it = this.H.keySet().iterator();
            while (it.hasNext()) {
                class_2960 class_2960Var2 = (class_2960) it.next();
                RenderSystem.setShaderTexture(0, class_2960Var2);
                List<d> list = (List) this.H.get(class_2960Var2);
                class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
                for (d dVar : list) {
                    float f4 = dVar.f171a;
                    float f5 = dVar.b;
                    float f6 = dVar.c;
                    float f7 = dVar.d;
                    float f8 = dVar.z;
                    e eVar = dVar.A;
                    c cVarAe = eVar.ae();
                    float fAb2 = eVar.ab();
                    float fAc = eVar.ac();
                    float fZ = eVar.Z() / cVarAe.h;
                    float fAa = eVar.aa() / cVarAe.i;
                    float fZ2 = (eVar.Z() + eVar.ab()) / cVarAe.h;
                    float fAa2 = (eVar.aa() + eVar.ac()) / cVarAe.i;
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4 + 0.0f, f5 + fAc, 0.0f).method_22913(fZ, fAa2).method_22915(f6, f7, f8, keyCodec);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4 + fAb2, f5 + fAc, 0.0f).method_22913(fZ2, fAa2).method_22915(f6, f7, f8, keyCodec);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4 + fAb2, f5 + 0.0f, 0.0f).method_22913(fZ2, fAa).method_22915(f6, f7, f8, keyCodec);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4 + 0.0f, f5 + 0.0f, 0.0f).method_22913(fZ, fAa).method_22915(f6, f7, f8, keyCodec);
                }
                o.fn(class_287VarMethod_60827);
            }
            this.H.clear();
        }
        stack.method_22909();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            if (this.N != null && !this.N.isDone() && !this.N.isCancelled()) {
                this.N.cancel(true);
                this.N.get();
                this.N = null;
            }
            ObjectListIterator it = this.e.iterator();
            while (it.hasNext()) {
                ((c) it.next()).c();
            }
            this.e.clear();
            this.f.clear();
            this.O = false;
        } catch (Exception e) {
        }
    }

    private void K(Font font, float sizePx) {
        if (this.O) {
            throw new IllegalStateException((String) ah((char) 1486880768));
        }
        this.O = true;
        int iMethod_4495 = (a.a.a.a.b.a.Bh == null || a.a.a.a.b.a.Bh.method_22683() == null) ? 2 : (int) a.a.a.a.b.a.Bh.method_22683().method_4495();
        this.i = iMethod_4495;
        this.g = iMethod_4495;
        this.L = font.deriveFont(sizePx * this.g);
        if (this.K == null || this.K.isEmpty()) {
            return;
        }
        this.N = L();
    }

    @Contract(value = "-> new", pure = true)
    @NotNull
    public static class_2960 p() {
        return class_2960.method_60655((String) ah((char) (-804978687)), "temp/" + I());
    }

    public static String b(String text) {
        char[] charArray = text.toCharArray();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < charArray.length) {
            char c = charArray[i];
            if (c == 167) {
                i++;
            } else {
                sb.append(c);
            }
            i++;
        }
        return sb.toString();
    }

    public float aa() {
        return m((String) ah((char) (-875888638)));
    }

    public void ab(class_4587 matrices, String s, float x, float y) {
        j(matrices, s, x - (Y(s) / 2.0f), y);
    }

    @Contract(value = "_ -> new", pure = true)
    public static int[] o(int in) {
        return new int[]{(in >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO, (in >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO, in & avcodec.AV_CODEC_ID_SGA_VIDEO};
    }

    private static int H(int x, int n) {
        return n * ((int) Math.floor(((double) x) / ((double) n)));
    }

    public void Q(class_4587 stack, String s, double x, double y, Color color) {
        h(stack, s, (float) x, (float) y, color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha());
    }

    public float Y(String text) {
        float fAb;
        float f = 0.0f;
        float fMax = 0.0f;
        for (char c : b(text).toCharArray()) {
            if (c == '\n') {
                fMax = Math.max(f, fMax);
                fAb = 0.0f;
            } else {
                e eVarO = O(c);
                fAb = f + (eVarO == null ? 0.0f : eVarO.ab() / this.g);
            }
            f = fAb;
        }
        return Math.max(f, fMax);
    }

    public void j(class_4587 stack, String s, float x, float y) {
        h(stack, s, x, y, 255.0f, 255.0f, 255.0f, 255.0f);
    }

    public void V(class_4587 stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec) {
        i(stack, s, x, y, r, g, elementCodec, keyCodec, true);
    }

    public void k(class_4587 stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec) {
        V(stack, s, x - (Y(s) / 2.0f), y, r, g, elementCodec, keyCodec);
    }

    public void R(class_4587 stack, String s, double x, double y, int color, boolean shadow) {
        i(stack, s, (float) x, (float) y, ((color >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((color >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (color & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((color >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, shadow);
    }

    private void c() {
        if (((a.a.a.a.b.a.Bh == null || a.a.a.a.b.a.Bh.method_22683() == null) ? 2 : (int) a.a.a.a.b.a.Bh.method_22683().method_4495()) != this.i) {
            close();
            K(this.L, this.d);
            if (this.M != null) {
                this.M = this.M.deriveFont(this.d * this.g);
            }
        }
    }

    public void h(class_4587 stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec) {
        i(stack, s, x, y, r, g, elementCodec, keyCodec, false);
    }

    public float Z(String str) {
        return m(str);
    }

    private c M(char from, char to) {
        c cVar = this.M != null ? new c(from, to, this.L, this.M, p(), this.J) : new c(from, to, this.L, p(), this.J);
        this.e.add(cVar);
        return cVar;
    }

    public void U(class_4587 stack, String s, double x, double y, Color color) {
        V(stack, s, (float) x, (float) y, color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha());
    }

    public static double J(double n, int point) {
        if (point == 0) {
            return Math.floor(n);
        }
        double dPow = Math.pow(10.0d, point);
        return Math.round(n * dPow) / dPow;
    }

    public b(Font font, Font secondFont, float sizePx) {
        this(font, secondFont, sizePx, 256, 5, null);
    }

    static {
        int i;
        byte[] bytes = "É¯\u000f\u0097ÀgG\u0086V-/\u000bæ¾ÊUÅr|Ru*ÕÄ\u0095ä]A\u0089Ì\u007f\u008e-\u008f\u009bå\u008a\u0091±°À\u008d_\u00928Ë®LzÔC){\bùxû\t\u0090?):\u0081\u0002\u001bT·\u008eíó}¨".getBytes("ISO_8859_1");
        byte[] bytes2 = "çB$\u0085ïf*+".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 272752341;
                    break;
                case 1:
                    i = -1725742298;
                    break;
                case 2:
                    i = 397718258;
                    break;
                case 3:
                    i = -1107909076;
                    break;
                case 4:
                    i = -2027263386;
                    break;
                case 5:
                    i = 117391316;
                    break;
                case 6:
                    i = 2123244690;
                    break;
                case 7:
                    i = 888584699;
                    break;
                case 8:
                    i = 1657703223;
                    break;
                case 9:
                    i = -720022805;
                    break;
                case 10:
                    i = 339139375;
                    break;
                case 11:
                    i = -578306600;
                    break;
                case 12:
                    i = -375709746;
                    break;
                case 13:
                    i = 1984668190;
                    break;
                case 14:
                    i = 1195634108;
                    break;
                case 15:
                    i = -1186692594;
                    break;
                case 16:
                    i = 1314949811;
                    break;
                case 17:
                    i = 1266948062;
                    break;
                case 18:
                    i = -1438516093;
                    break;
                case 19:
                    i = 1678868793;
                    break;
                case 20:
                    i = 143153462;
                    break;
                case 21:
                    i = 1958765040;
                    break;
                case 22:
                    i = 27490125;
                    break;
                case 23:
                    i = 903054881;
                    break;
                case 24:
                    i = -1389880283;
                    break;
                case 25:
                    i = -716361289;
                    break;
                case 26:
                    i = -931249172;
                    break;
                case 27:
                    i = 835848303;
                    break;
                case 28:
                    i = 1418168406;
                    break;
                case 29:
                    i = 2144543007;
                    break;
                case 30:
                    i = 1232003077;
                    break;
                case 31:
                    i = -1540276174;
                    break;
                case 32:
                    i = 1920809845;
                    break;
                case 33:
                    i = 1343229010;
                    break;
                case 34:
                    i = 732337812;
                    break;
                case 35:
                    i = -1509000803;
                    break;
                case 36:
                    i = -1167677430;
                    break;
                case 37:
                    i = -891032862;
                    break;
                case 38:
                    i = 1250775400;
                    break;
                case 39:
                    i = -729076785;
                    break;
                case 40:
                    i = -1766518205;
                    break;
                case 41:
                    i = 243816100;
                    break;
                case 42:
                    i = -541644614;
                    break;
                case 43:
                    i = -323367041;
                    break;
                case 44:
                    i = 1632803855;
                    break;
                case 45:
                    i = -864393104;
                    break;
                case 46:
                    i = -1367819347;
                    break;
                case 47:
                    i = 1881772058;
                    break;
                case 48:
                    i = -1296055224;
                    break;
                case 49:
                    i = -653097807;
                    break;
                case 50:
                    i = -1385896510;
                    break;
                case 51:
                    i = 301741141;
                    break;
                case 52:
                    i = 721085636;
                    break;
                case 53:
                    i = -1170327626;
                    break;
                case 54:
                    i = -5149675;
                    break;
                case 55:
                    i = 893643936;
                    break;
                case 56:
                    i = 1044939616;
                    break;
                case 57:
                    i = -208902727;
                    break;
                case 58:
                    i = 1177005706;
                    break;
                case 59:
                    i = -518198850;
                    break;
                case 60:
                    i = 437032079;
                    break;
                case 61:
                    i = 1241267656;
                    break;
                case 62:
                    i = -266243581;
                    break;
                case 63:
                    i = 131127982;
                    break;
                case 64:
                    i = 1079112044;
                    break;
                case 65:
                    i = 1375980188;
                    break;
                case 66:
                    i = 1080124009;
                    break;
                case 67:
                    i = 43040078;
                    break;
                case 68:
                    i = 882812581;
                    break;
                case 69:
                    i = -968157066;
                    break;
                case 70:
                    i = -493237019;
                    break;
                case 71:
                    i = -2060215920;
                    break;
                case 72:
                    i = -2021072798;
                    break;
                case 73:
                    i = 568669998;
                    break;
                case 74:
                    i = -596919931;
                    break;
                case 75:
                    i = -1020323403;
                    break;
                case 76:
                    i = -781608582;
                    break;
                case 77:
                    i = 94411751;
                    break;
                case 78:
                    i = 852717290;
                    break;
                case 79:
                    i = -488040164;
                    break;
                case 80:
                    i = 751259826;
                    break;
                case 81:
                    i = 295479430;
                    break;
                case 82:
                    i = 446099116;
                    break;
                case 83:
                    i = 1825543604;
                    break;
                case 84:
                    i = 2145672769;
                    break;
                case 85:
                    i = 451566300;
                    break;
                case 86:
                    i = -90304248;
                    break;
                case 87:
                    i = 43424918;
                    break;
                case 88:
                    i = 931252703;
                    break;
                case 89:
                    i = 1289382025;
                    break;
                case 90:
                    i = -513590509;
                    break;
                case 91:
                    i = 517088063;
                    break;
                case 92:
                    i = -459237227;
                    break;
                case 93:
                    i = -1493481562;
                    break;
                case 94:
                    i = 2116475337;
                    break;
                case 95:
                    i = -803477124;
                    break;
                case 96:
                    i = -1189542851;
                    break;
                case 97:
                    i = -135400837;
                    break;
                case 98:
                    i = -763420365;
                    break;
                case 99:
                    i = -1554790935;
                    break;
                case 100:
                    i = -192927781;
                    break;
                case 101:
                    i = -1973396077;
                    break;
                case 102:
                    i = -58670069;
                    break;
                case 103:
                    i = 814418378;
                    break;
                case 104:
                    i = -1723212747;
                    break;
                case 105:
                    i = 283699901;
                    break;
                case 106:
                    i = -195787263;
                    break;
                case 107:
                    i = -737028272;
                    break;
                case 108:
                    i = -224523059;
                    break;
                case 109:
                    i = 1466850958;
                    break;
                case 110:
                    i = 1557721528;
                    break;
                case 111:
                    i = 52926790;
                    break;
                case 112:
                    i = -1690986279;
                    break;
                case 113:
                    i = 24910615;
                    break;
                case 114:
                    i = -2060542903;
                    break;
                case 115:
                    i = -1069684129;
                    break;
                case 116:
                    i = 1980011373;
                    break;
                case 117:
                    i = 1285201873;
                    break;
                case 118:
                    i = 335588795;
                    break;
                case 119:
                    i = -137384686;
                    break;
                case 120:
                    i = -675511570;
                    break;
                case 121:
                    i = -658468259;
                    break;
                case 122:
                    i = 608345332;
                    break;
                case 123:
                    i = -356244197;
                    break;
                case 124:
                    i = -2054499433;
                    break;
                case 125:
                    i = -814685113;
                    break;
                case 126:
                    i = -1455990515;
                    break;
                case 127:
                    i = 1215314803;
                    break;
                case 128:
                    i = 119851765;
                    break;
                case 129:
                    i = 408862623;
                    break;
                case 130:
                    i = -64662248;
                    break;
                case 131:
                    i = -1496954685;
                    break;
                case 132:
                    i = -1988919496;
                    break;
                case 133:
                    i = 1488473872;
                    break;
                case 134:
                    i = 1952324740;
                    break;
                case 135:
                    i = -1251532519;
                    break;
                case 136:
                    i = 2034746103;
                    break;
                case 137:
                    i = 1019587490;
                    break;
                case 138:
                    i = -1049133365;
                    break;
                case 139:
                    i = -833803265;
                    break;
                case 140:
                    i = 1806106326;
                    break;
                case 141:
                    i = -2103879439;
                    break;
                case 142:
                    i = -1962973648;
                    break;
                case 143:
                    i = 2129965772;
                    break;
                case 144:
                    i = -2000724396;
                    break;
                case 145:
                    i = -1402717946;
                    break;
                case 146:
                    i = 668133947;
                    break;
                case 147:
                    i = -848110774;
                    break;
                case 148:
                    i = -1063067644;
                    break;
                case 149:
                    i = 1909906688;
                    break;
                case 150:
                    i = 1423195933;
                    break;
                case 151:
                    i = 2015287375;
                    break;
                case 152:
                    i = -1429335806;
                    break;
                case 153:
                    i = -2045345500;
                    break;
                case 154:
                    i = -431850613;
                    break;
                case 155:
                    i = 1116160859;
                    break;
                case 156:
                    i = 1014537073;
                    break;
                case 157:
                    i = 594296615;
                    break;
                case 158:
                    i = -340693095;
                    break;
                case 159:
                    i = -1180187616;
                    break;
                case 160:
                    i = -84218302;
                    break;
                case 161:
                    i = -617009339;
                    break;
                case 162:
                    i = -2083589719;
                    break;
                case 163:
                    i = 1106338411;
                    break;
                case 164:
                    i = 141923898;
                    break;
                case 165:
                    i = 1076005169;
                    break;
                case 166:
                    i = 1040608268;
                    break;
                case 167:
                    i = -302371253;
                    break;
                case 168:
                    i = 1184637414;
                    break;
                case 169:
                    i = 1041562010;
                    break;
                case 170:
                    i = -336952322;
                    break;
                case 171:
                    i = -1563485998;
                    break;
                case 172:
                    i = -951153366;
                    break;
                case 173:
                    i = -135350749;
                    break;
                case 174:
                    i = -430432402;
                    break;
                case 175:
                    i = -1456658189;
                    break;
                case 176:
                    i = 701085285;
                    break;
                case 177:
                    i = 831791948;
                    break;
                case 178:
                    i = 969230102;
                    break;
                case 179:
                    i = -1751812591;
                    break;
                case 180:
                    i = 921188916;
                    break;
                case 181:
                    i = 254473085;
                    break;
                case 182:
                    i = -849250393;
                    break;
                case 183:
                    i = -1031701726;
                    break;
                case 184:
                    i = -999116719;
                    break;
                case 185:
                    i = -210495703;
                    break;
                case 186:
                    i = 1087665123;
                    break;
                case 187:
                    i = 1010020766;
                    break;
                case 188:
                    i = 1746359868;
                    break;
                case 189:
                    i = -1208155039;
                    break;
                case 190:
                    i = -138164252;
                    break;
                case 191:
                    i = 788175443;
                    break;
                case 192:
                    i = -342987500;
                    break;
                case 193:
                    i = 1315243206;
                    break;
                case 194:
                    i = 404119776;
                    break;
                case 195:
                    i = -1317366899;
                    break;
                case 196:
                    i = 1978788676;
                    break;
                case 197:
                    i = 175876985;
                    break;
                case 198:
                    i = 1399914233;
                    break;
                case 199:
                    i = 1861558464;
                    break;
                case 200:
                    i = 2141478016;
                    break;
                case 201:
                    i = -1647732596;
                    break;
                case 202:
                    i = 1423796691;
                    break;
                case 203:
                    i = -741701638;
                    break;
                case 204:
                    i = 2139876468;
                    break;
                case 205:
                    i = -295360633;
                    break;
                case 206:
                    i = -197548182;
                    break;
                case 207:
                    i = 987555242;
                    break;
                case 208:
                    i = -1088157320;
                    break;
                case 209:
                    i = -251085416;
                    break;
                case 210:
                    i = -1322543448;
                    break;
                case 211:
                    i = -1723191909;
                    break;
                case 212:
                    i = 1748575915;
                    break;
                case 213:
                    i = 293126637;
                    break;
                case 214:
                    i = -232211722;
                    break;
                case 215:
                    i = -1117480543;
                    break;
                case 216:
                    i = 4680969;
                    break;
                case 217:
                    i = 1218673022;
                    break;
                case 218:
                    i = -1863773376;
                    break;
                case 219:
                    i = -1440248687;
                    break;
                case 220:
                    i = -1951497520;
                    break;
                case 221:
                    i = 365258334;
                    break;
                case 222:
                    i = 127354071;
                    break;
                case 223:
                    i = 1407252855;
                    break;
                case 224:
                    i = 997825199;
                    break;
                case 225:
                    i = 998294975;
                    break;
                case 226:
                    i = 947879256;
                    break;
                case 227:
                    i = -744112477;
                    break;
                case 228:
                    i = 614239789;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 2071942853;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 539087325;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 2141817956;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 880520189;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -283013540;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1901855496;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1929821055;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1650630850;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -366026776;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1156167538;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1839265498;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -574483743;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 833532080;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -228971161;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -483076472;
                    break;
                case 244:
                    i = 1703919656;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1699359575;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1244912797;
                    break;
                case 247:
                    i = 994498649;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -960222724;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1324150801;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 91873223;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -943140518;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 700034241;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1467213305;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1971782526;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -353026005;
                    break;
                default:
                    i = 54008780;
                    break;
            }
            int i3 = i2;
            i2++;
            bytes[i3] = (byte) i;
        } while (i2 != length);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes2)), new IvParameterSpec(new byte[8]));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        int length2 = bArrDoFinal.length;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.reset();
        int i4 = length2 - 32;
        messageDigest.update(bArrDoFinal, 0, i4);
        byte[] bArrDigest = messageDigest.digest();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        do {
            i6 |= bArrDoFinal[i4 + i5] ^ bArrDigest[i5];
            i5++;
        } while (i5 != 32);
        if (i6 == 0) {
            Object[] objArr = new Object[3];
            P = objArr;
            int i8 = 0;
            do {
                int i9 = i8;
                int i10 = i8 + 1;
                int i11 = i10 + 1;
                int i12 = (bArrDoFinal[i9] & 255) | ((bArrDoFinal[i10] & 255) << 8);
                byte[] bArr = new byte[i12];
                System.arraycopy(bArrDoFinal, i11, bArr, 0, i12);
                i8 = i11 + i12;
                int i13 = i7;
                i7++;
                objArr[i13] = new String(bArr, "UTF-8").intern();
            } while (i8 != i4);
        }
        f169a = new a();
        G = Executors.newCachedThreadPool();
    }

    private boolean ac() {
        C0170k c0170kLH;
        return (a.a.a.a.b.a.Bh == null || a.a.a.a.b.a.Bh.field_1755 == null || !(a.a.a.a.b.a.Bh.field_1755 instanceof i) || (c0170kLH = C0170k.lH()) == null || c0170kLH.lt.al() == E.jy || !c0170kLH.mm.u() || c0170kLH.mn.al() != EnumC0171l.dA) ? false : true;
    }

    public void P(class_4587 stack, String s, double x, double y, int color) {
        h(stack, s, (float) x, (float) y, ((color >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((color >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (color & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((color >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f);
    }

    private e N(char glyph) {
        ObjectListIterator it = this.e.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.d(glyph)) {
                return cVar.b(glyph);
            }
        }
        int iH = H(glyph, this.I);
        return M((char) iH, (char) (iH + this.I)).b(glyph);
    }

    private static Object ah(char c) {
        return ((Object[]) P)[c];
    }
}
