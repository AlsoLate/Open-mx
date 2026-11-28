package org.ladysnake.satin.impl;

import net.minecraft.class_1044;
import net.minecraft.class_276;
import net.minecraft.class_5944;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/impl/ManagedSamplerUniformV1.class */
public final class ManagedSamplerUniformV1 extends ManagedSamplerUniformBase {
    public ManagedSamplerUniformV1(String name) {
        super(name);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.SamplerUniform
    public void set(class_1044 texture) {
        set((Object) texture);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.SamplerUniform
    public void set(class_276 textureFbo) {
        set((Object) textureFbo);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.SamplerUniform
    public void set(int textureName) {
        set(Integer.valueOf(textureName));
    }

    @Override // org.ladysnake.satin.impl.ManagedSamplerUniformBase
    protected void set(Object value) {
        class_5944[] class_5944VarArr = this.targets;
        if (class_5944VarArr.length > 0 && this.cachedValue != value) {
            for (class_5944 class_5944Var : class_5944VarArr) {
                class_5944Var.method_34583(this.name, value);
            }
            this.cachedValue = value;
        }
    }
}
