package a.a.a.a.b.e;

import java.util.Objects;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/e/a.class */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56a;
    private boolean b = true;

    public boolean c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (!(object instanceof a)) {
            return false;
        }
        return Objects.equals(this.f56a, ((a) object).f56a);
    }

    public a(String name) {
        this.f56a = name;
    }

    public String a() {
        return this.f56a;
    }

    public void b(boolean enabled) {
        this.b = enabled;
    }

    public int hashCode() {
        return Objects.hashCode(this.f56a);
    }
}
