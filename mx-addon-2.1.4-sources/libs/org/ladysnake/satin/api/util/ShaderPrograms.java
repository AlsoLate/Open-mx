package org.ladysnake.satin.api.util;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.nio.FloatBuffer;
import java.util.function.IntConsumer;
import net.minecraft.class_284;
import net.minecraft.class_285;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.apiguardian.api.API;
import org.ladysnake.satin.Satin;
import org.lwjgl.opengl.GL20;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/api/util/ShaderPrograms.class */
public final class ShaderPrograms {
    private static final Int2ObjectMap<Object2IntMap<String>> uniformsCache = new Int2ObjectOpenHashMap();

    private ShaderPrograms() {
    }

    @API(status = API.Status.MAINTAINED)
    public static void useShader(int program) {
        if (Satin.areShadersDisabled()) {
            return;
        }
        class_285.method_22094(program);
    }

    @API(status = API.Status.EXPERIMENTAL)
    public static void setAttribValue(int program, String attribName, IntConsumer operation) {
        int attrib;
        if (!Satin.areShadersDisabled() && program != 0 && (attrib = class_284.method_22097(program, attribName)) != -1) {
            operation.accept(attrib);
        }
    }

    @API(status = API.Status.EXPERIMENTAL)
    public static void setUniformValue(int program, String uniformName, IntConsumer operation) {
        int uniform;
        if (!Satin.areShadersDisabled() && program != 0 && (uniform = getUniformLocation(program, uniformName)) != -1) {
            operation.accept(uniform);
        }
    }

    @API(status = API.Status.STABLE)
    public static void setUniform(int program, String uniformName, int value) {
        int uniform;
        if (!Satin.areShadersDisabled() && program != 0 && (uniform = getUniformLocation(program, uniformName)) != -1) {
            GL20.glUniform1i(uniform, value);
        }
    }

    @API(status = API.Status.EXPERIMENTAL)
    public static void setUniform(int program, String uniformName, float value) {
        int uniform;
        if (!Satin.areShadersDisabled() && program != 0 && (uniform = getUniformLocation(program, uniformName)) != -1) {
            GL20.glUniform1f(uniform, value);
        }
    }

    @API(status = API.Status.EXPERIMENTAL)
    public static void setUniform(int program, String uniformName, FloatBuffer mat4) {
        int uniform;
        if (!Satin.areShadersDisabled() && program != 0 && (uniform = getUniformLocation(program, uniformName)) != -1) {
            GL20.glUniformMatrix4fv(uniform, false, mat4);
        }
    }

    @API(status = API.Status.MAINTAINED)
    public static int getUniformLocation(int program, String uniformName) {
        int uniform;
        Object2IntOpenHashMap object2IntOpenHashMap = (Object2IntMap) uniformsCache.get(program);
        if (object2IntOpenHashMap == null) {
            object2IntOpenHashMap = new Object2IntOpenHashMap();
            uniformsCache.put(program, object2IntOpenHashMap);
        }
        if (object2IntOpenHashMap.containsKey(uniformName)) {
            uniform = object2IntOpenHashMap.getInt(uniformName);
        } else {
            uniform = class_284.method_22096(program, uniformName);
            object2IntOpenHashMap.put(uniformName, uniform);
        }
        return uniform;
    }

    @API(status = API.Status.EXPERIMENTAL)
    public static void bindAdditionalTextures(int program, class_2960... textures) {
        for (int i = 0; i < textures.length; i++) {
            class_2960 texture = textures[i];
            RenderSystem.activeTexture(i + 33986);
            class_310.method_1551().method_1531().method_22813(texture);
            setUniform(program, "texture" + (i + 1), i + 2);
        }
        RenderSystem.activeTexture(33984);
    }
}
