package a.a.a.a.b.a;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/l.class */
final enum l extends t {
    @Override // a.a.a.a.b.a.t
    public double f(double progress) {
        return progress < 0.5d ? 8.0d * Math.pow(progress, 4.0d) : 1.0d - (Math.pow(((-2.0d) * progress) + 2.0d, 4.0d) / 2.0d);
    }

    static {
        ___.___(102, l.class);
        ____.___102_10(l.class);
    }

    private l(String str, int i) {
        super(str, i);
    }
}
