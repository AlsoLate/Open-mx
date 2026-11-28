package a.a.a.a.b.a;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/B.class */
final enum B extends t {
    @Override // a.a.a.a.b.a.t
    public double f(double progress) {
        return progress < 0.5d ? 16.0d * Math.pow(progress, 5.0d) : 1.0d - (Math.pow(((-2.0d) * progress) + 2.0d, 5.0d) / 2.0d);
    }

    static {
        ___.___(347, B.class);
        ____.___347_10(B.class);
    }

    private B(String str, int i) {
        super(str, i);
    }
}
