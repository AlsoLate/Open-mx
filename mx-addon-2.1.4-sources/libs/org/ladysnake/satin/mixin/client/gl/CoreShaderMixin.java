package org.ladysnake.satin.mixin.client.gl;

import java.util.List;
import java.util.Map;
import net.minecraft.class_5944;
import org.ladysnake.satin.impl.SamplerAccess;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/mixin/client/gl/CoreShaderMixin.class */
@Mixin({class_5944.class})
public abstract class CoreShaderMixin implements SamplerAccess {

    @Shadow
    @Final
    private Map<String, Object> field_29487;

    @Override // org.ladysnake.satin.impl.SamplerAccess
    @Accessor("samplerNames")
    public abstract List<String> satin$getSamplerNames();

    @Override // org.ladysnake.satin.impl.SamplerAccess
    @Accessor("loadedSamplerIds")
    public abstract List<Integer> satin$getSamplerShaderLocs();

    @Override // org.ladysnake.satin.impl.SamplerAccess
    public void satin$removeSampler(String name) {
        this.field_29487.remove(name);
    }

    @Override // org.ladysnake.satin.impl.SamplerAccess
    public boolean satin$hasSampler(String name) {
        return this.field_29487.containsKey(name);
    }
}
