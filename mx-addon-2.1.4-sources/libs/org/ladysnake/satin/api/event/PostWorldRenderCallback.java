package org.ladysnake.satin.api.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.class_4184;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/api/event/PostWorldRenderCallback.class */
@FunctionalInterface
public interface PostWorldRenderCallback {
    public static final Event<PostWorldRenderCallback> EVENT = EventFactory.createArrayBacked(PostWorldRenderCallback.class, listeners -> {
        return (camera, tickDelta) -> {
            for (PostWorldRenderCallback handler : listeners) {
                handler.onWorldRendered(camera, tickDelta);
            }
        };
    });

    void onWorldRendered(class_4184 class_4184Var, float f);
}
