package a.a.a.b.a.b;

import a.a.a.b.a.a.i.R;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/a.class */
public abstract class a {
    private final String w;
    private String x;
    private final BooleanSupplier v;

    public boolean F() {
        return this.v == null || this.v.getAsBoolean();
    }

    public a l(String chinese) {
        this.x = chinese;
        return this;
    }

    public String I() {
        return this.x;
    }

    public String H() {
        return this.w;
    }

    public boolean G() {
        return false;
    }

    public String J() {
        return (!R.Xp.Xx.u() || this.x == null) ? H() : this.x;
    }

    public a(String name, BooleanSupplier visibilityIn) {
        this.w = name;
        this.v = visibilityIn;
    }

    public a(String name) {
        this.w = name;
        this.v = null;
    }
}
