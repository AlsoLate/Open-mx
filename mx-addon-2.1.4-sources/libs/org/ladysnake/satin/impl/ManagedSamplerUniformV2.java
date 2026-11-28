package org.ladysnake.satin.impl;

import java.util.Objects;
import java.util.function.IntSupplier;
import net.minecraft.class_1044;
import net.minecraft.class_276;
import net.minecraft.class_280;
import org.ladysnake.satin.api.managed.uniform.SamplerUniformV2;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/impl/ManagedSamplerUniformV2.class */
public final class ManagedSamplerUniformV2 extends ManagedSamplerUniformBase implements SamplerUniformV2 {
    public ManagedSamplerUniformV2(String name) {
        super(name);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.SamplerUniform
    public void set(class_1044 texture) {
        Objects.requireNonNull(texture);
        set(texture::method_4624);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.SamplerUniform
    public void set(class_276 textureFbo) {
        Objects.requireNonNull(textureFbo);
        set(textureFbo::method_30277);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.SamplerUniform
    public void set(int textureName) {
        set(() -> {
            return textureName;
        });
    }

    @Override // org.ladysnake.satin.impl.ManagedSamplerUniformBase
    protected void set(Object value) {
        set((IntSupplier) value);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.SamplerUniformV2
    public void set(IntSupplier value) {
        class_280[] class_280VarArr = this.targets;
        if (class_280VarArr.length > 0 && this.cachedValue != value) {
            for (class_280 class_280Var : class_280VarArr) {
                class_280Var.method_1269(this.name, value);
            }
            this.cachedValue = value;
        }
    }
}
