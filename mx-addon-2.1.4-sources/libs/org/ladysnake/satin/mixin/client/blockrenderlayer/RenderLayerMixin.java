package org.ladysnake.satin.mixin.client.blockrenderlayer;

import com.google.common.collect.ImmutableList;
import net.minecraft.class_1921;
import net.minecraft.class_4668;
import org.ladysnake.satin.impl.BlockRenderLayerRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/mixin/client/blockrenderlayer/RenderLayerMixin.class */
@Mixin({class_1921.class})
public abstract class RenderLayerMixin extends class_4668 {
    private RenderLayerMixin() {
        super((String) null, (Runnable) null, (Runnable) null);
    }

    @Inject(method = {"getBlockLayers"}, at = {@At("RETURN")}, cancellable = true)
    private static void getBlockLayers(CallbackInfoReturnable<ImmutableList<Object>> info) {
        info.setReturnValue(ImmutableList.builder().addAll((Iterable) info.getReturnValue()).addAll(BlockRenderLayerRegistry.INSTANCE.getLayers()).build());
    }
}
