package a.a.a.a.b.a;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/G.class */
final enum G extends t {
    @Override // a.a.a.a.b.a.t
    public double f(double progress) {
        return progress < 0.5d ? (1.0d - Math.sqrt(1.0d - Math.pow(2.0d * progress, 2.0d))) / 2.0d : (Math.sqrt(1.0d - Math.pow(((-2.0d) * progress) + 2.0d, 2.0d)) + 1.0d) / 2.0d;
    }

    static {
        ___.___(385, G.class);
        ____.___385_10(G.class);
    }

    private G(String str, int i) {
        super(str, i);
    }
}
