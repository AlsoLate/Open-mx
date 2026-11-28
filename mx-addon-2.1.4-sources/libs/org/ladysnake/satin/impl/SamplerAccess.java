package org.ladysnake.satin.impl;

import java.util.List;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/satin-2.0.0.jar:org/ladysnake/satin/impl/SamplerAccess.class */
public interface SamplerAccess {
    void satin$removeSampler(String str);

    boolean satin$hasSampler(String str);

    List<String> satin$getSamplerNames();

    List<Integer> satin$getSamplerShaderLocs();
}
