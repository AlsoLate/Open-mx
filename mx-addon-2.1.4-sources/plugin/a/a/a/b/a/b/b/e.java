package a.a.a.b.a.b.b;

import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b/e.class */
public class e extends b {
    private boolean y;

    public boolean L() {
        return this.y;
    }

    @Override // a.a.a.b.a.b.a
    public boolean G() {
        return true;
    }

    public void M(boolean wasOn) {
        this.y = wasOn;
    }

    @Override // a.a.a.b.a.b.b.b, a.a.a.b.a.b.a
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public e l(String chinese) {
        super.l(chinese);
        return this;
    }

    public e(String name) {
        this(name, -1);
    }

    public e(String name, int value) {
        super(name, value);
        this.y = false;
    }

    @Override // a.a.a.b.a.b.b.b
    public String n() {
        return super.n();
    }

    public e(String name, int value, BooleanSupplier visibilityIn) {
        super(name, value, visibilityIn);
        this.y = false;
    }
}
