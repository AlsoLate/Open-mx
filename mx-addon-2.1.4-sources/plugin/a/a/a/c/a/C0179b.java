package a.a.a.c.a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: a.a.a.c.a.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/b.class */
public class C0179b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f188a = new ArrayList();

    public int b() {
        this.f188a.removeIf(aLong -> {
            return aLong.longValue() + 1000 < System.currentTimeMillis();
        });
        return this.f188a.size();
    }

    public void a() {
        this.f188a.add(Long.valueOf(System.currentTimeMillis()));
    }
}
