package org.ladysnake.satin.api.experimental;

import org.apiguardian.api.API;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/api/experimental/ReadableDepthFramebuffer.class */
@API(status = API.Status.EXPERIMENTAL)
public interface ReadableDepthFramebuffer {
    @API(status = API.Status.EXPERIMENTAL)
    int getStillDepthMap();

    @API(status = API.Status.EXPERIMENTAL)
    void freezeDepthMap();
}
