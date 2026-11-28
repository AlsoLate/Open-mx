package org.ladysnake.satin.api.managed;

import net.minecraft.class_1921;
import net.minecraft.class_5944;
import org.apiguardian.api.API;
import org.ladysnake.satin.api.managed.uniform.UniformFinder;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/api/managed/ManagedCoreShader.class */
@API(status = API.Status.EXPERIMENTAL, since = "1.6.0")
public interface ManagedCoreShader extends UniformFinder {
    class_5944 getProgram();

    void release();

    class_1921 getRenderLayer(class_1921 class_1921Var);
}
