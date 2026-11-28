package org.ladysnake.satin.api.managed;

import javax.annotation.Nullable;
import net.minecraft.class_1921;
import net.minecraft.class_276;
import org.apiguardian.api.API;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/api/managed/ManagedFramebuffer.class */
@API(status = API.Status.EXPERIMENTAL, since = "1.4.0")
public interface ManagedFramebuffer {
    @Nullable
    class_276 getFramebuffer();

    void beginWrite(boolean z);

    void copyDepthFrom(class_276 class_276Var);

    void draw();

    void draw(int i, int i2, boolean z);

    void clear();

    void clear(boolean z);

    class_1921 getRenderLayer(class_1921 class_1921Var);
}
