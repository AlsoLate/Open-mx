package a.a.a.a.b.h;

import java.util.ArrayList;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/h/h.class */
public class h {
    private double f;
    private ArrayList c;
    private double d;
    private h b;
    private double e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f62a;

    public void h(double squareDistanceToFromTarget) {
        this.d = squareDistanceToFromTarget;
    }

    public void b(e loc) {
        this.f62a = loc;
    }

    public h(e loc, h parent, ArrayList path, double squareDistanceToFromTarget, double cost, double totalCost) {
        this.f62a = loc;
        this.b = parent;
        this.c = path;
        this.d = squareDistanceToFromTarget;
        this.e = cost;
        this.f = totalCost;
    }

    public ArrayList e() {
        return this.c;
    }

    public void d(h parent) {
        this.b = parent;
    }

    public void j(double cost) {
        this.e = cost;
    }

    public double k() {
        return this.f;
    }

    public h c() {
        return this.b;
    }

    public double i() {
        return this.e;
    }

    public void f(ArrayList path) {
        this.c = path;
    }

    public e a() {
        return this.f62a;
    }

    public double g() {
        return this.d;
    }

    public void l(double totalCost) {
        this.f = totalCost;
    }
}
