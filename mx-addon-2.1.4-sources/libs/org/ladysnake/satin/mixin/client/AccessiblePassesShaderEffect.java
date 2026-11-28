package org.ladysnake.satin.mixin.client;

import java.util.List;
import net.minecraft.class_279;
import net.minecraft.class_283;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/mixin/client/AccessiblePassesShaderEffect.class */
@Mixin({class_279.class})
public interface AccessiblePassesShaderEffect {
    @Accessor
    List<class_283> getPasses();
}
