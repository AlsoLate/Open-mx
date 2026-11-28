package org.ladysnake.satin.api.managed.uniform;

import java.util.function.IntSupplier;
import org.apiguardian.api.API;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/api/managed/uniform/SamplerUniformV2.class */
public interface SamplerUniformV2 extends SamplerUniform {
    @API(status = API.Status.EXPERIMENTAL, since = "1.4.0")
    void set(IntSupplier intSupplier);
}
