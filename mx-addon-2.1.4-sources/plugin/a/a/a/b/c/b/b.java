package a.a.a.b.c.b;

import a.a.a.a.b.a.o;
import a.a.a.a.b.a.t;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.c.a.l;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_1109;
import net.minecraft.class_332;
import net.minecraft.class_3417;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/b/b.class */
public class b extends a.a.a.b.a {
    private final o Bi;
    protected int yV;
    protected int yW;
    public static class_332 yJ;
    protected float U;
    protected float V;
    private boolean yX;

    public void sC(boolean hidden) {
        this.yX = hidden;
    }

    public void oj(char typedChar, int keyCode) {
    }

    public int lj() {
        return this.yW;
    }

    public void ce() {
    }

    public float uw() {
        return this.U;
    }

    public void ok(int key) {
    }

    public b(String name) {
        super(name);
        this.Bi = new o();
    }

    public void oa(int mouseX, int mouseY, int releaseButton) {
    }

    public void sz(int width) {
        this.yV = width;
    }

    protected double sq() {
        return ((double) this.V) / 10.0d;
    }

    protected void sN(String text, double x, double y, int color) {
        boolean zB = l.b();
        if (l.a()) {
            l.f189a.R(yJ.method_51448(), text, (int) x, (int) y, color, zB);
        } else {
            yJ.method_51433(Bh.field_1772, text, (int) x, (int) y, color, zB);
        }
    }

    public int sy() {
        return this.yV;
    }

    public double uy() {
        return this.Bi.a(this.yX ? 0.0d : lj(), 200L, t.gR);
    }

    public void cd(class_332 context, int mouseX, int mouseY, float partialTicks) {
    }

    public void cf(int mouseX, int mouseY, int mouseButton) {
    }

    public static void uv() {
        if (C0170k.lH().lw.u()) {
            Bh.method_1483().method_4873(class_1109.method_47978(class_3417.field_15015, C0170k.lH().lx.P()));
        }
    }

    public void uz() {
        double dLj = this.yX ? 0.0d : lj();
        this.Bi.b = dLj;
        this.Bi.c = dLj;
        this.Bi.b();
        this.Bi.b = dLj;
        this.Bi.c = dLj;
    }

    public float ux() {
        return this.V;
    }

    protected int oS() {
        if (l.a()) {
            return (int) l.f189a.aa();
        }
        Objects.requireNonNull(Bh.field_1772);
        return 9;
    }

    public boolean sB() {
        return this.yX;
    }

    protected float uA(float baseY, float boxHeight) {
        return baseY + ((boxHeight - oS()) / 2.0f) + C0170k.lH().lD.Q();
    }

    public void sA(int height) {
        this.yW = height;
    }

    public void uu(float x, float y) {
        this.U = x;
        this.V = y;
    }

    protected int oO(String s) {
        return l.a() ? (int) l.f189a.Y(s) : Bh.field_1772.method_1727(s);
    }

    protected void sM(String text, double x, double y, Color color) {
        sN(text, x, y, color.hashCode());
    }
}
