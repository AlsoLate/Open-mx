package org.ladysnake.satin.impl;

import com.google.common.base.Preconditions;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.class_1044;
import net.minecraft.class_276;
import net.minecraft.class_279;
import net.minecraft.class_280;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5912;
import org.apiguardian.api.API;
import org.joml.Matrix4f;
import org.ladysnake.satin.Satin;
import org.ladysnake.satin.api.managed.ManagedFramebuffer;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.ladysnake.satin.api.managed.uniform.SamplerUniformV2;
import org.ladysnake.satin.api.util.ShaderPrograms;
import org.ladysnake.satin.mixin.client.AccessiblePassesShaderEffect;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/impl/ResettableManagedShaderEffect.class */
public final class ResettableManagedShaderEffect extends ResettableManagedShaderBase<class_279> implements ManagedShaderEffect {
    private final Consumer<ManagedShaderEffect> initCallback;
    private final Map<String, FramebufferWrapper> managedTargets;
    private final Map<String, ManagedSamplerUniformV2> managedSamplers;

    @API(status = API.Status.INTERNAL)
    public ResettableManagedShaderEffect(class_2960 location, Consumer<ManagedShaderEffect> initCallback) {
        super(location);
        this.managedSamplers = new HashMap();
        this.initCallback = initCallback;
        this.managedTargets = new HashMap();
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    @Nullable
    public class_279 getShaderEffect() {
        return getShaderOrLog();
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void initialize() throws IOException {
        super.initialize(class_310.method_1551().method_1478());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.ladysnake.satin.impl.ResettableManagedShaderBase
    /* JADX INFO: renamed from: parseShader, reason: merged with bridge method [inline-methods] */
    public class_279 mo1579parseShader(class_5912 resourceFactory, class_310 mc, class_2960 location) throws IOException {
        return new class_279(mc.method_1531(), mc.method_1478(), mc.method_1522(), location);
    }

    @Override // org.ladysnake.satin.impl.ResettableManagedShaderBase
    public void setup(int windowWidth, int windowHeight) {
        Preconditions.checkNotNull(this.shader);
        this.shader.method_1259(windowWidth, windowHeight);
        for (ManagedUniformBase uniform : getManagedUniforms()) {
            setupUniform(uniform, this.shader);
        }
        for (FramebufferWrapper buf : this.managedTargets.values()) {
            buf.findTarget(this.shader);
        }
        this.initCallback.accept(this);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void render(float tickDelta) {
        class_279 sg = getShaderEffect();
        if (sg != null) {
            RenderSystem.disableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.resetTextureMatrix();
            sg.method_1258(tickDelta);
            class_310.method_1551().method_1522().method_1235(true);
            RenderSystem.disableBlend();
            RenderSystem.blendFunc(770, 771);
            RenderSystem.enableDepthTest();
        }
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public ManagedFramebuffer getTarget(String name) {
        return this.managedTargets.computeIfAbsent(name, n -> {
            FramebufferWrapper ret = new FramebufferWrapper(n);
            if (this.shader != 0) {
                ret.findTarget(this.shader);
            }
            return ret;
        });
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, int value) {
        findUniform1i(uniformName).set(value);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, int value0, int value1) {
        findUniform2i(uniformName).set(value0, value1);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, int value0, int value1, int value2) {
        findUniform3i(uniformName).set(value0, value1, value2);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, int value0, int value1, int value2, int value3) {
        findUniform4i(uniformName).set(value0, value1, value2, value3);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, float value) {
        findUniform1f(uniformName).set(value);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, float value0, float value1) {
        findUniform2f(uniformName).set(value0, value1);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, float value0, float value1, float value2) {
        findUniform3f(uniformName).set(value0, value1, value2);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, float value0, float value1, float value2, float value3) {
        findUniform4f(uniformName).set(value0, value1, value2, value3);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setUniformValue(String uniformName, Matrix4f value) {
        findUniformMat4(uniformName).set(value);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setSamplerUniform(String samplerName, class_1044 texture) {
        findSampler(samplerName).set(texture);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setSamplerUniform(String samplerName, class_276 textureFbo) {
        findSampler(samplerName).set(textureFbo);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setSamplerUniform(String samplerName, int textureName) {
        findSampler(samplerName).set(textureName);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.UniformFinder
    public SamplerUniformV2 findSampler(String samplerName) {
        return (SamplerUniformV2) manageUniform(this.managedSamplers, ManagedSamplerUniformV2::new, samplerName, "sampler");
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setupDynamicUniforms(Runnable dynamicSetBlock) {
        setupDynamicUniforms(0, dynamicSetBlock);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedShaderEffect
    public void setupDynamicUniforms(int index, Runnable dynamicSetBlock) {
        AccessiblePassesShaderEffect sg = getShaderEffect();
        if (sg != null) {
            class_280 sm = sg.getPasses().get(index).method_1295();
            ShaderPrograms.useShader(sm.method_1270());
            dynamicSetBlock.run();
            ShaderPrograms.useShader(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.ladysnake.satin.impl.ResettableManagedShaderBase
    public boolean setupUniform(ManagedUniformBase uniform, class_279 shader) {
        return uniform.findUniformTargets(((AccessiblePassesShaderEffect) shader).getPasses());
    }

    @Override // org.ladysnake.satin.impl.ResettableManagedShaderBase
    protected void logInitError(IOException e) {
        Satin.LOGGER.error("Could not create screen shader {}", getLocation(), e);
    }

    @Nullable
    private class_279 getShaderOrLog() {
        if (!isInitialized() && !isErrored()) {
            initializeOrLog(class_310.method_1551().method_1478());
        }
        return this.shader;
    }
}
