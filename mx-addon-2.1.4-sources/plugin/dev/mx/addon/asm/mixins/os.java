package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.N;
import com.mojang.serialization.MapCodec;
import dev.mx.addon.Addon;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/os.class */
@Mixin({class_2680.class})
public abstract class os extends class_4970.class_4971 {
    public os(class_2248 block, Reference2ObjectArrayMap propertyMap, MapCodec mapCodec) {
        super(block, propertyMap, mapCodec);
    }

    public class_1269 method_55781(class_1937 world, class_1657 player, class_3965 hit) {
        Addon.e.b(N.a((class_2680) this));
        return super.method_55781(world, player, hit);
    }
}
