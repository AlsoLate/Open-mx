package org.ladysnake.satin.impl;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_280;
import net.minecraft.class_283;
import net.minecraft.class_284;
import net.minecraft.class_5944;
import org.ladysnake.satin.api.managed.uniform.SamplerUniform;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/impl/ManagedSamplerUniformBase.class */
public abstract class ManagedSamplerUniformBase extends ManagedUniformBase implements SamplerUniform {
    protected SamplerAccess[] targets;
    protected int[] locations;
    protected Object cachedValue;

    protected abstract void set(Object obj);

    public ManagedSamplerUniformBase(String name) {
        super(name);
        this.targets = new SamplerAccess[0];
        this.locations = new int[0];
    }

    @Override // org.ladysnake.satin.impl.ManagedUniformBase
    public boolean findUniformTargets(List<class_283> shaders) {
        List<SamplerAccess> targets = new ArrayList<>(shaders.size());
        IntArrayList intArrayList = new IntArrayList(shaders.size());
        for (class_283 shader : shaders) {
            class_280 program = shader.method_1295();
            SamplerAccess access = (SamplerAccess) program;
            if (access.satin$hasSampler(this.name)) {
                targets.add(access);
                intArrayList.add(getSamplerLoc(access));
            }
        }
        this.targets = (SamplerAccess[]) targets.toArray(new SamplerAccess[0]);
        this.locations = intArrayList.toArray(new int[0]);
        syncCurrentValues();
        return this.targets.length > 0;
    }

    private int getSamplerLoc(SamplerAccess access) {
        return access.satin$getSamplerShaderLocs().get(access.satin$getSamplerNames().indexOf(this.name)).intValue();
    }

    @Override // org.ladysnake.satin.impl.ManagedUniformBase
    public boolean findUniformTarget(class_5944 shader) {
        return findUniformTarget((SamplerAccess) shader);
    }

    private boolean findUniformTarget(SamplerAccess access) {
        if (access.satin$hasSampler(this.name)) {
            this.targets = new SamplerAccess[]{access};
            this.locations = new int[]{getSamplerLoc(access)};
            syncCurrentValues();
            return true;
        }
        return false;
    }

    private void syncCurrentValues() {
        Object value = this.cachedValue;
        if (value != null) {
            this.cachedValue = null;
            set(value);
        }
    }

    @Override // org.ladysnake.satin.api.managed.uniform.SamplerUniform
    public void setDirect(int activeTexture) {
        int length = this.locations.length;
        for (int i = 0; i < length; i++) {
            this.targets[i].satin$removeSampler(this.name);
            class_284.method_22095(this.locations[i], activeTexture);
        }
    }
}
