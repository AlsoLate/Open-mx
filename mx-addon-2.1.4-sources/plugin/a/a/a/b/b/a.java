package a.a.a.b.b;

import a.a.a.c.a.G;
import dev.mx.addon.Addon;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a.class */
public abstract class a implements a.a.a.a.b.a {
    protected final String fy;
    protected final String Pl;

    public abstract void J(String[] strArr);

    public abstract String[] K(int i, List list);

    public void EF(String message) {
        G.bm(message);
    }

    public a(String name, String syntax) {
        this.fy = (String) Objects.requireNonNull(name);
        this.Pl = (String) Objects.requireNonNull(syntax);
    }

    public String gR() {
        return this.fy;
    }

    public String ED() {
        return this.Pl;
    }

    public void EE() {
        EF("§4Parameter error §r" + Addon.a() + gR() + " §7" + ED());
    }
}
