package org.ladysnake.satin.api.managed.uniform;

import org.apiguardian.api.API;
import org.joml.Vector2f;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/api/managed/uniform/Uniform2f.class */
public interface Uniform2f {
    @API(status = API.Status.MAINTAINED, since = "1.4.0")
    void set(float f, float f2);

    @API(status = API.Status.MAINTAINED, since = "1.11.0")
    void set(Vector2f vector2f);
}
