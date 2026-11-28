package org.ladysnake.satin.mixin.client.gl;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import java.util.Map;
import java.util.function.IntSupplier;
import net.minecraft.class_280;
import net.minecraft.class_281;
import net.minecraft.class_2960;
import net.minecraft.class_5912;
import org.ladysnake.satin.impl.SamplerAccess;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/mixin/client/gl/JsonEffectGlShaderMixin.class */
@Mixin({class_280.class})
public abstract class JsonEffectGlShaderMixin implements SamplerAccess {

    @Shadow
    @Final
    private Map<String, IntSupplier> field_1516;

    @Override // org.ladysnake.satin.impl.SamplerAccess
    @Accessor("samplerNames")
    public abstract List<String> satin$getSamplerNames();

    @Override // org.ladysnake.satin.impl.SamplerAccess
    @Accessor("samplerLocations")
    public abstract List<Integer> satin$getSamplerShaderLocs();

    @Override // org.ladysnake.satin.impl.SamplerAccess
    public void satin$removeSampler(String name) {
        this.field_1516.remove(name);
    }

    @Override // org.ladysnake.satin.impl.SamplerAccess
    public boolean satin$hasSampler(String name) {
        return this.field_1516.containsKey(name);
    }

    @WrapOperation(at = {@At(value = "INVOKE", target = "net/minecraft/util/Identifier.ofVanilla (Ljava/lang/String;)Lnet/minecraft/util/Identifier;", ordinal = 0)}, method = {"<init>"})
    class_2960 constructProgramIdentifier(String arg, Operation<class_2960> original, class_5912 unused, String id) {
        if (!id.contains(":")) {
            return (class_2960) original.call(new Object[]{arg});
        }
        class_2960 split = class_2960.method_60654(id);
        return class_2960.method_60655(split.method_12836(), "shaders/program/" + split.method_12832() + ".json");
    }

    @WrapOperation(at = {@At(value = "INVOKE", target = "net/minecraft/util/Identifier.ofVanilla (Ljava/lang/String;)Lnet/minecraft/util/Identifier;", ordinal = 0)}, method = {"loadEffect"})
    private static class_2960 constructProgramIdentifier(String arg, Operation<class_2960> original, class_5912 unused, class_281.class_282 shaderType, String id) {
        if (!arg.contains(":")) {
            return (class_2960) original.call(new Object[]{arg});
        }
        class_2960 split = class_2960.method_60654(id);
        return class_2960.method_60655(split.method_12836(), "shaders/program/" + split.method_12832() + shaderType.method_1284());
    }
}
