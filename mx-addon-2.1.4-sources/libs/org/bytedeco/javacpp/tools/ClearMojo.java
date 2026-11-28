package org.bytedeco.javacpp.tools;

import java.io.IOException;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.bytedeco.javacpp.Loader;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/ClearMojo.class */
@Mojo(name = "clear", defaultPhase = LifecyclePhase.NONE, requiresProject = false)
public class ClearMojo extends AbstractMojo {
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.apache.maven.plugin.MojoExecutionException */
    public void execute() throws MojoExecutionException {
        try {
            Loader.clearCacheDir();
        } catch (IOException e) {
            throw new MojoExecutionException(e.toString());
        }
    }
}
