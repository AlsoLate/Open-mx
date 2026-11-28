package a.a.a.b.c;

import a.a.a.b.c.b.a.k;
import dev.mx.addon.Addon;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/f.class */
class f extends a.a.a.b.c.b.a {
    final /* synthetic */ a.a.a.b.a.h MI;

    @Override // a.a.a.b.c.b.a
    public void sn() {
        for (a.a.a.b.a.b bVar : Addon.j.AU()) {
            if (bVar.aZ().equals(this.MI)) {
                sr(new k(bVar));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(final i this$0, String name, a.a.a.b.a.h category, int x, int y, boolean open, a.a.a.b.a.h hVar) {
        super(name, category, x, y, open);
        this.MI = hVar;
    }
}
