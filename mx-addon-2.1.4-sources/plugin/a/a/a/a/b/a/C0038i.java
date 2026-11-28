package a.a.a.a.b.a;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.a.b.a.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/i.class */
final enum C0038i extends t {
    @Override // a.a.a.a.b.a.t
    public double f(double progress) {
        if (progress < 0.36363636363636365d) {
            return 7.5625d * progress * progress;
        }
        if (progress < 0.7272727272727273d) {
            return (7.5625d * (progress - 0.5454545454545454d) * 7.5625d) + 0.75d;
        }
        return progress < 0.9090909090909091d ? (7.5625d * (progress - 0.8181818181818182d) * 7.5625d) + 0.9375d : (7.5625d * (progress - 0.9545454545454546d) * 7.5625d) + 0.984375d;
    }

    static {
        ___.___(80, C0038i.class);
        ____.___80_10(C0038i.class);
    }

    private C0038i(String str, int i) {
        super(str, i);
    }
}
