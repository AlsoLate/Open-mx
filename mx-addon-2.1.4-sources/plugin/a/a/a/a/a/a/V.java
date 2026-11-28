package a.a.a.a.a.a;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/V.class */
public class V extends a.a.a.a.a.a {
    private double H;
    private double I;
    public boolean af;
    private static final V ae = new V();
    private double J;

    public void N(double x) {
        this.af = true;
        this.H = x;
    }

    public double K() {
        return this.H;
    }

    public double M() {
        return this.J;
    }

    public void O(double y) {
        this.af = true;
        this.I = y;
    }

    public double L() {
        return this.I;
    }

    public void P(double z) {
        this.af = true;
        this.J = z;
    }

    public static V al(double x, double y, double z) {
        ae.af = false;
        ae.H = x;
        ae.I = y;
        ae.J = z;
        ae.r(false);
        return ae;
    }

    private V() {
    }
}
