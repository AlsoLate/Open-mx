package a.a.a.b.a.b.b;

import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b/d.class */
public class d extends a.a.a.b.a.b.a {
    private boolean u;
    private boolean r;
    private boolean s;
    private boolean q;
    private Runnable t;
    private final boolean p;

    public boolean E() {
        return this.p;
    }

    public d C(Runnable task) {
        this.t = task;
        this.u = true;
        return this;
    }

    public void w(boolean value) {
        this.q = value;
    }

    public boolean y() {
        if (this.r) {
            return this.s;
        }
        return true;
    }

    public void x(boolean value) {
        this.q = value;
    }

    public boolean A() {
        return this.r;
    }

    public d(String name, boolean defaultValue) {
        super(name);
        this.r = false;
        this.s = false;
        this.t = null;
        this.u = false;
        this.p = defaultValue;
        this.q = defaultValue;
    }

    @Override // a.a.a.b.a.b.a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public d l(String chinese) {
        super.l(chinese);
        return this;
    }

    public d(String name, boolean defaultValue, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.r = false;
        this.s = false;
        this.t = null;
        this.u = false;
        this.p = defaultValue;
        this.q = defaultValue;
    }

    public void z(boolean open) {
        this.s = open;
    }

    public void v(boolean value) {
        this.q = value;
        if (this.u) {
            this.t.run();
        }
    }

    public boolean u() {
        return this.q;
    }

    public d B() {
        this.r = true;
        return this;
    }
}
