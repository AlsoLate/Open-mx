package a.a.a.a.b.a;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/p.class */
final enum p extends t {
    @Override // a.a.a.a.b.a.t
    public double f(double progress) {
        return progress < 0.5d ? 8.0d * Math.pow(progress, 4.0d) : 1.0d - (Math.pow(((-2.0d) * progress) + 2.0d, 4.0d) / 2.0d);
    }

    static {
        ___.___(135, p.class);
        ____.___135_10(p.class);
    }

    private p(String str, int i) {
        super(str, i);
    }
}
