package a.a.a.a.b.j;

import a.a.a.a.b.a.C0040k;
import com.mojang.authlib.GameProfile;
import dev.mx.addon.asm.accessors.oj;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.class_1293;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/j/a.class */
public class a extends class_1657 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f65a;

    public boolean method_24828() {
        return this.f65a;
    }

    public boolean method_7325() {
        return false;
    }

    public a(class_1657 player) {
        this(player, false, 0.0d, 0, 0, false, false, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(class_1657 player, boolean effect) {
        super(a.a.a.a.b.a.Bh.field_1687, player.method_24515(), player.method_36454(), new GameProfile(player.method_7334().getId(), player.method_7334().getName()));
        method_5719(player);
        this.field_6014 = player.field_6014;
        this.field_5969 = player.field_5969;
        this.field_6036 = player.field_6036;
        this.field_6283 = player.field_6283;
        this.field_6241 = player.field_6241;
        this.field_6251 = player.field_6251;
        this.field_6279 = player.field_6279;
        this.field_42108.method_48567(player.field_42108.method_48566());
        this.field_42108.field_42111 = player.field_42108.method_48569();
        ((oj) this).setLeaningPitch(((oj) player).getLeaningPitch());
        ((oj) this).setLastLeaningPitch(((oj) player).getLeaningPitch());
        this.field_5957 = player.method_5799();
        method_5660(player.method_5715());
        method_18380(player.method_18376());
        method_5729(7, player.method_6128());
        this.f65a = player.method_24828();
        method_24830(this.f65a);
        method_18799(player.method_18798());
        method_31548().method_7377(player.method_31548());
        if (effect) {
            Iterator it = new ArrayList(player.method_6026()).iterator();
            while (it.hasNext()) {
                method_6092((class_1293) it.next());
            }
        }
        method_52544(player.method_6067());
        method_6033(player.method_6032());
        method_5857(player.method_5829());
    }

    public a(class_1657 player, boolean effect, double maxMotionY, int ticks, int simulation, boolean step, boolean doubleStep, boolean jump, boolean inBlockPause) {
        this(player, effect);
        if (ticks > 0) {
            method_33574(C0040k.ln(player, maxMotionY, ticks, simulation, step, doubleStep, jump, inBlockPause));
        }
    }

    public boolean method_7337() {
        return false;
    }
}
