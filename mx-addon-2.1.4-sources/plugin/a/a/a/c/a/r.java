package a.a.a.c.a;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.U;
import a.a.a.b.a.a.f.S;
import a.a.a.b.a.a.i.R;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/r.class */
public class r implements a.a.a.a.b.a {
    public static final ScheduledExecutorService zH = Executors.newScheduledThreadPool(4);
    public static final ExecutorService zI = Executors.newWorkStealingPool();
    public static final ExecutorService zJ = Executors.newCachedThreadPool();
    public volatile List zK = new ArrayList();
    public volatile List zL = Collections.emptyList();
    private final Hashtable zM = new Hashtable();

    @a.a.a.a.a.b.b(c = 10200)
    public void to(C0025v event) {
        Addon.o.am();
        Addon.w.am();
        Addon.A.am();
        if (Bh.field_1687 != null) {
            ArrayList arrayList = new ArrayList();
            Iterable iterableMethod_18112 = Bh.field_1687.method_18112();
            Objects.requireNonNull(arrayList);
            iterableMethod_18112.forEach((v1) -> {
                r1.add(v1);
            });
            this.zK = List.copyOf(arrayList);
            this.zL = List.copyOf(Bh.field_1687.method_18456());
        }
        if (event.t()) {
            a.a.a.a.b.l.b.DR();
            a.a.a.a.b.b.g.oo();
            a.a.a.a.b.i.f.VY.forEach(pos -> {
                S.Xa.Ks(pos);
            });
            a.a.a.a.b.i.f.VY.clear();
            if (a.a.a.b.a.b.bG()) {
                return;
            }
            Addon.g.am();
            Addon.e.b(U.f13a);
            for (a.a.a.b.a.b bVar : Addon.j.AT()) {
                if (bVar.bb()) {
                    try {
                        try {
                            bVar.am();
                        } catch (Exception e) {
                            e.printStackTrace();
                            bVar.bl();
                            if (R.Xp.sZ.u()) {
                                G.bm("§4An error has occurred [Update] Message: [" + e.getMessage() + "]");
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        if (R.Xp.sZ.u()) {
                            G.bm("§4An error has occurred [Update] Message: [" + e2.getMessage() + "]");
                        }
                    }
                }
            }
        }
    }

    public void ti(Object object, Runnable runnable, Runnable onException) {
        tj(object);
        this.zM.put(object, zH.scheduleWithFixedDelay(() -> {
            tk(runnable, onException);
        }, 0L, 1L, TimeUnit.MILLISECONDS));
    }

    public r() {
        Addon.e.d(this);
    }

    public List tl() {
        return this.zK;
    }

    private void tk(Runnable runnable, Runnable onException) {
        try {
            runnable.run();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                onException.run();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (R.Xp.sZ.u()) {
                G.bm("§4An error has occurred [Thread] Message: [" + e.getMessage() + "]");
            }
        }
    }

    public void tj(Object object) {
        Future future = (Future) this.zM.remove(object);
        if (future != null) {
            future.cancel(false);
        }
    }

    @a.a.a.a.a.b.b(c = -10200)
    public void tp(C0025v event) {
        if (event.s()) {
            a.a.a.a.b.l.b.DR();
        }
    }

    public List tm() {
        return this.zL;
    }

    public void th(Object object, Runnable runnable) {
        ti(object, runnable, () -> {
        });
    }

    public void tn(Runnable runnable) {
        zI.execute(runnable);
    }
}
