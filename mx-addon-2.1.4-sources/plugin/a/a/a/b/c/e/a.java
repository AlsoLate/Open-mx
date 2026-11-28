package a.a.a.b.c.e;

import java.awt.Color;
import net.minecraft.class_310;
import net.minecraft.class_332;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/e/a.class */
public abstract class a {
    protected class_310 g = class_310.method_1551();
    protected int d;
    protected int e;
    protected int c;
    protected int f;
    public static final int b = 15;

    public void n(int width) {
        this.e = width;
    }

    public int j() {
        return this.f;
    }

    public void m(int y) {
        this.d = y;
    }

    public int h() {
        return this.c;
    }

    public void o(int height) {
        this.f = height;
    }

    public void g(int x, int y) {
        this.c -= x;
        this.d -= y;
    }

    public abstract void a(double d, double d2);

    public int i() {
        return this.d;
    }

    public void l(int x) {
        this.c = x;
    }

    public abstract void b(class_332 class_332Var, float f, Color color);

    public int k() {
        return this.e;
    }
}
