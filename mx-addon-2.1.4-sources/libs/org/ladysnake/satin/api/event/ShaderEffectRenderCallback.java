package org.ladysnake.satin.api.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/api/event/ShaderEffectRenderCallback.class */
public interface ShaderEffectRenderCallback {
    public static final Event<ShaderEffectRenderCallback> EVENT = EventFactory.createArrayBacked(ShaderEffectRenderCallback.class, listeners -> {
        return tickDelta -> {
            for (ShaderEffectRenderCallback handler : listeners) {
                handler.renderShaderEffects(tickDelta);
            }
        };
    });

    void renderShaderEffects(float f);
}
