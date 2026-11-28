package a.a.a.b.a.a.b;

import com.mojang.authlib.GameProfile;
import dev.mx.addon.asm.accessors.oj;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_745;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/P.class */
public class P extends class_745 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f74a;
    public static boolean $skidonion$1169871045;

    public native boolean method_7325();

    public native boolean method_7337();

    public native boolean method_24828();

    static {
        ___.___(439, P.class);
        ____.___439_40(P.class);
    }

    private static native Object a(char c);

    /* JADX WARN: Multi-variable type inference failed */
    public P(class_1657 player, String name) {
        super(a.a.a.a.b.a.Bh.field_1687, new GameProfile(UUID.fromString((String) a((char) 1851392000)), name));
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
        this.f74a = player.method_24828();
        method_24830(this.f74a);
        method_31548().method_7377(player.method_31548());
        method_52544(player.method_6067());
        method_6033(player.method_6032());
        method_5857(player.method_5829());
    }
}
