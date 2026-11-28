package a.a.a.b.a.b.b;

import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b/h.class */
public class h extends a.a.a.b.a.b.a {
    private c I;
    private Runnable t;
    private String H;
    private final String G;
    private boolean u;

    public String ae() {
        return this.G;
    }

    @Override // a.a.a.b.a.b.a
    /* JADX INFO: renamed from: ah, reason: merged with bridge method [inline-methods] */
    public h l(String chinese) {
        super.l(chinese);
        return this;
    }

    public h ag(Runnable task) {
        this.t = task;
        this.u = true;
        return this;
    }

    public h af(c task) {
        this.I = task;
        return this;
    }

    public void ac(String text) {
        this.H = text;
    }

    public h(String name, String value) {
        super(name);
        this.t = null;
        this.u = false;
        this.H = value;
        this.G = value;
    }

    public h(String name, String value, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.t = null;
        this.u = false;
        this.H = value;
        this.G = value;
    }

    public void ad(String text) {
        if (this.I != null) {
            this.I.a(this.H, text);
        }
        this.H = text;
        if (this.u) {
            this.t.run();
        }
    }

    public String ab() {
        return this.H;
    }
}
