package a.a.a.a.b.e;

import a.a.a.b.a.a.i.D;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/e/b.class */
public class b {
    private final String b;
    private boolean c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f57a = new HashSet();

    public boolean equals(Object o) {
        if (!(o instanceof b)) {
            return false;
        }
        return Objects.equals(this.b, ((b) o).b);
    }

    public void f(String name) {
        this.f57a.add(new a(name));
        D.Ki.rY();
    }

    public void i() {
        this.f57a.clear();
        D.Ki.rY();
    }

    public String d() {
        return this.b;
    }

    public b(String name) {
        this.b = name;
    }

    public int hashCode() {
        return Objects.hashCode(this.b);
    }

    public Set c() {
        return this.f57a;
    }

    public void a(boolean value) {
        this.c = value;
    }

    public void e(String name) {
        this.f57a.remove(new a(name));
        D.Ki.rY();
    }

    public void h(String name) {
        a aVar = new a(name);
        if (this.f57a.contains(aVar)) {
            this.f57a.remove(aVar);
        } else {
            this.f57a.add(aVar);
        }
        D.Ki.rY();
    }

    public boolean b() {
        return this.c;
    }

    public void g(class_1657 entity) {
        h(entity.method_7334().getName());
    }
}
