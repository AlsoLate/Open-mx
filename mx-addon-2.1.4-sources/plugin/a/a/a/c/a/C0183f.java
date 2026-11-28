package a.a.a.c.a;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0018o;
import a.a.a.a.a.a.C0023t;
import a.a.a.a.a.a.N;
import a.a.a.a.a.a.O;
import a.a.a.a.a.a.ae;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import net.minecraft.class_1263;
import net.minecraft.class_1657;
import net.minecraft.class_1686;
import net.minecraft.class_1707;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2336;
import net.minecraft.class_2338;
import net.minecraft.class_2371;
import net.minecraft.class_238;
import net.minecraft.class_2708;
import net.minecraft.class_437;
import net.minecraft.class_476;
import net.minecraft.class_5134;

/* JADX INFO: renamed from: a.a.a.c.a.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/f.class */
public class C0183f implements a.a.a.a.b.a {
    public boolean hy;
    private int hx;
    public static class_437 hr;
    public static final int hq = 400;
    public final class_2371 hs = class_2371.method_10213(27, class_1799.field_8037);
    public final Map ht = new ConcurrentHashMap();
    public final Map hu = new ConcurrentHashMap();
    public final CopyOnWriteArrayList hv = new CopyOnWriteArrayList();
    public boolean hw = false;
    private final C0031b hz = new C0031b();
    private int hA = 0;
    private int hB = 0;

    @a.a.a.a.a.b.b
    private void iw(C0023t event) {
        iC(event.b(), x -> {
            x.f187a = 0L;
        });
    }

    @a.a.a.a.a.b.b
    private void iv(C0018o event) {
        if (a.a.a.b.a.b.bG()) {
            return;
        }
        class_1686 class_1686VarB = event.b();
        if (class_1686VarB instanceof class_1686) {
            class_1686 class_1686Var = class_1686VarB;
            List<class_1657> listMethod_18467 = Bh.field_1687.method_18467(class_1657.class, class_1686Var.method_5829().method_1009(4.0d, 2.0d, 4.0d));
            if (listMethod_18467.isEmpty()) {
                return;
            }
            for (class_1657 class_1657Var : listMethod_18467) {
                double dMethod_5858 = class_1686Var.method_5858(class_1657Var);
                if (dMethod_5858 < 16.0d) {
                    int iSqrt = (int) (((1.0d - (Math.sqrt(dMethod_5858) / 4.0d)) * 400.0d) + 0.5d);
                    iC(class_1657Var, x -> {
                        x.f187a = Bh.field_1687.method_8510() + ((long) iSqrt);
                    });
                }
            }
        }
    }

    public long iy(class_1657 player) {
        I i = (I) this.hu.get(player);
        if (i == null) {
            return 0L;
        }
        return Math.max(0L, i.f187a - Bh.field_1687.method_8510());
    }

    @a.a.a.a.a.b.b
    private void it(N event) {
        if ((event.b.method_26204() instanceof class_2336) && this.hx == 0) {
            this.hx = 1;
        }
    }

    public C0183f() {
        Addon.e.d(this);
    }

    private void iB(class_1657 player) {
        for (float f : new float[]{0.0f, 0.3f, -0.3f}) {
            for (float f2 : new float[]{0.0f, 0.3f, -0.3f}) {
                for (int i : new int[]{-1, 0, 1, 2}) {
                    class_2338 class_2338VarMethod_10086 = new a.a.a.a.b.i.b(player.method_23317() + ((double) f), player.method_23318(), player.method_23321() + ((double) f2)).method_10086(i);
                    if (new class_238(class_2338VarMethod_10086).method_994(player.method_5829()) && Bh.field_1687.method_8320(class_2338VarMethod_10086).method_26204() == class_2246.field_10343) {
                        this.hv.add(player);
                        return;
                    }
                }
            }
        }
    }

    private void iC(class_1657 key, Consumer consumer) {
        consumer.accept((I) this.hu.computeIfAbsent(key, k -> {
            return new I();
        }));
    }

    @a.a.a.a.a.b.b
    private void ix(O event) {
        class_1707 class_1707VarMethod_17577;
        if (this.hx == 1 && (event.X instanceof class_476)) {
            this.hx = 2;
            return;
        }
        if (this.hx == 0 || !(Bh.field_1755 instanceof class_476) || (class_1707VarMethod_17577 = Bh.field_1755.method_17577()) == null) {
            return;
        }
        class_1263 class_1263VarMethod_7629 = class_1707VarMethod_17577.method_7629();
        for (int i = 0; i < 27; i++) {
            this.hs.set(i, class_1263VarMethod_7629.method_5438(i));
        }
        this.hw = true;
        this.hx = 0;
    }

    public void am() {
        if (hr != null && Bh.field_1755 == null) {
            Bh.method_1507(hr);
            hr = null;
        }
        this.hv.clear();
        for (class_1657 class_1657Var : Addon.x.tm()) {
            this.ht.put(class_1657Var, new A(class_1657Var.method_6096(), class_1657Var.method_45325(class_5134.field_23725)));
            iB(class_1657Var);
        }
        if (this.hz.d(1.0d)) {
            this.hz.a();
            this.hA = Math.max(this.hB - a.a.a.a.b.d.c.yV(class_1802.field_8301), 0);
            this.hB = a.a.a.a.b.d.c.yV(class_1802.field_8301);
        }
    }

    public int iz() {
        return this.hA;
    }

    @a.a.a.a.a.b.b
    public void is(ae event) {
        this.hv.clear();
        this.ht.clear();
        this.hu.clear();
        this.hs.clear();
        this.hw = false;
    }

    @a.a.a.a.a.b.b
    private void iu(C0006c event) {
        if (event.o() instanceof class_2708) {
            this.hy = false;
        }
    }

    public boolean iA(class_1657 player) {
        return this.hv.contains(player);
    }
}
