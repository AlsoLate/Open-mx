package org.ladysnake.satin.impl;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.fabric.impl.client.rendering.FabricShaderProgram;
import net.minecraft.class_1921;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5912;
import net.minecraft.class_5944;
import org.ladysnake.satin.Satin;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.uniform.SamplerUniform;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/impl/ResettableManagedCoreShader.class */
public final class ResettableManagedCoreShader extends ResettableManagedShaderBase<class_5944> implements ManagedCoreShader {
    private final Consumer<ManagedCoreShader> initCallback;
    private final RenderLayerSupplier renderLayerSupplier;
    private final class_293 vertexFormat;
    private final Map<String, ManagedSamplerUniformV1> managedSamplers;

    public ResettableManagedCoreShader(class_2960 location, class_293 vertexFormat, Consumer<ManagedCoreShader> initCallback) {
        super(location);
        this.managedSamplers = new HashMap();
        this.vertexFormat = vertexFormat;
        this.initCallback = initCallback;
        this.renderLayerSupplier = RenderLayerSupplier.shader(String.format("%s_%d", location, Integer.valueOf(System.identityHashCode(this))), vertexFormat, this::getProgram);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.ladysnake.satin.impl.ResettableManagedShaderBase
    /* JADX INFO: renamed from: parseShader, reason: merged with bridge method [inline-methods] */
    public class_5944 mo1579parseShader(class_5912 resourceManager, class_310 mc, class_2960 location) throws IOException {
        return new FabricShaderProgram(resourceManager, getLocation(), this.vertexFormat);
    }

    @Override // org.ladysnake.satin.impl.ResettableManagedShaderBase
    public void setup(int newWidth, int newHeight) {
        Preconditions.checkNotNull(this.shader);
        for (ManagedUniformBase uniform : getManagedUniforms()) {
            setupUniform(uniform, this.shader);
        }
        this.initCallback.accept(this);
    }

    @Override // org.ladysnake.satin.api.managed.ManagedCoreShader
    public class_5944 getProgram() {
        return this.shader;
    }

    @Override // org.ladysnake.satin.api.managed.ManagedCoreShader
    public class_1921 getRenderLayer(class_1921 baseLayer) {
        return this.renderLayerSupplier.getRenderLayer(baseLayer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.ladysnake.satin.impl.ResettableManagedShaderBase
    public boolean setupUniform(ManagedUniformBase uniform, class_5944 shader) {
        return uniform.findUniformTarget(shader);
    }

    @Override // org.ladysnake.satin.api.managed.uniform.UniformFinder
    public SamplerUniform findSampler(String samplerName) {
        return (SamplerUniform) manageUniform(this.managedSamplers, ManagedSamplerUniformV1::new, samplerName, "sampler");
    }

    @Override // org.ladysnake.satin.impl.ResettableManagedShaderBase
    protected void logInitError(IOException e) {
        Satin.LOGGER.error("Could not create shader program {}", getLocation(), e);
    }
}
