package a.a.a.a.b.g;

import java.util.Objects;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/g/d.class */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f61a;
    private boolean b = true;

    public boolean c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (!(object instanceof d)) {
            return false;
        }
        return Objects.equals(this.f61a, ((d) object).f61a);
    }

    public d(String name) {
        this.f61a = name;
    }

    public String a() {
        return this.f61a;
    }

    public void b(boolean enabled) {
        this.b = enabled;
    }

    public int hashCode() {
        return Objects.hashCode(this.f61a);
    }
}
