package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.HttpUrl;
import org.apache.maven.artifact.Artifact;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.descriptor.PluginDescriptor;
import org.apache.maven.plugin.logging.Log;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.plugins.annotations.ResolutionScope;
import org.apache.maven.project.MavenProject;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/CacheMojo.class */
@Mojo(name = "cache", defaultPhase = LifecyclePhase.NONE, threadSafe = true, requiresDependencyResolution = ResolutionScope.COMPILE_PLUS_RUNTIME)
public class CacheMojo extends AbstractMojo {

    @Parameter(property = "javacpp.classOrPackageName")
    String classOrPackageName = null;

    @Parameter(property = "javacpp.classOrPackageNames")
    String[] classOrPackageNames = null;

    @Parameter(defaultValue = "${project}", required = true, readonly = true)
    MavenProject project;

    @Parameter(defaultValue = "${plugin}", required = true, readonly = true)
    PluginDescriptor plugin;

    String join(String separator, Iterable<String> strings) {
        String string = HttpUrl.FRAGMENT_ENCODE_SET;
        for (String s : strings) {
            string = string + (string.length() > 0 ? separator : HttpUrl.FRAGMENT_ENCODE_SET) + s;
        }
        return string;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.apache.maven.plugin.MojoExecutionException */
    public void execute() throws MojoExecutionException {
        final Log log = getLog();
        Logger logger = new Logger() { // from class: org.bytedeco.javacpp.tools.CacheMojo.1
            @Override // org.bytedeco.javacpp.tools.Logger
            public void debug(String s) {
                log.debug(s);
            }

            @Override // org.bytedeco.javacpp.tools.Logger
            public void info(String s) {
                log.info(s);
            }

            @Override // org.bytedeco.javacpp.tools.Logger
            public void warn(String s) {
                log.warn(s);
            }

            @Override // org.bytedeco.javacpp.tools.Logger
            public void error(String s) {
                log.error(s);
            }
        };
        ClassFilter classFilter = new ClassFilter() { // from class: org.bytedeco.javacpp.tools.CacheMojo.2
            byte[] s = Generator.signature(Properties.class).getBytes(StandardCharsets.UTF_8);

            @Override // org.bytedeco.javacpp.tools.ClassFilter
            public boolean keep(String filename, byte[] data) {
                boolean found = false;
                loop0: for (int i = 0; i < data.length; i++) {
                    int j = 0;
                    while (true) {
                        if (i + j < data.length && j < this.s.length) {
                            if (data[i + j] != this.s[j]) {
                                break;
                            }
                            j++;
                        } else {
                            found = true;
                            break loop0;
                        }
                    }
                }
                return found;
            }
        };
        try {
            Set<Artifact> artifacts = this.project.getArtifacts();
            ArrayList<Class> classes = new ArrayList<>();
            UserClassLoader classLoader = new UserClassLoader();
            ClassScanner classScanner = new ClassScanner(logger, classes, classLoader, classFilter);
            classLoader.addPaths(this.plugin.getPluginArtifact().getFile().getAbsolutePath());
            for (Artifact a2 : artifacts) {
                classLoader.addPaths(a2.getFile().getAbsolutePath());
            }
            this.classOrPackageNames = BuildMojo.merge(this.classOrPackageNames, this.classOrPackageName);
            if (this.classOrPackageNames == null || this.classOrPackageNames.length == 0) {
                classScanner.addPackage(null, true);
            } else {
                for (String s : this.classOrPackageNames) {
                    classScanner.addClassOrPackage(s);
                }
            }
            LinkedHashSet<String> packages = new LinkedHashSet<>();
            for (Class c : classes) {
                try {
                    Method cachePackage = c.getMethod("cachePackage", new Class[0]);
                    logger.info("Caching " + c);
                    File f = (File) cachePackage.invoke(c, new Object[0]);
                    if (f != null) {
                        packages.add(Loader.getCanonicalPath(f));
                    }
                } catch (NoSuchMethodException e) {
                }
            }
            Class<?> loader = Class.forName("org.bytedeco.javacpp.Loader", true, classLoader);
            Method load = loader.getMethod("load", Class[].class);
            String[] filenames = (String[]) load.invoke(loader, classes.toArray(new Class[classes.size()]));
            LinkedHashSet<String> paths = new LinkedHashSet<>();
            for (String filename : filenames) {
                if (filename != null) {
                    paths.add(new File(filename).getParent());
                }
            }
            System.out.println("PATH=" + join(File.pathSeparator, paths));
            System.out.println("PACKAGEPATH=" + join(File.pathSeparator, packages));
        } catch (IOException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoClassDefFoundError | NoSuchMethodException | InvocationTargetException e2) {
            log.error("Failed to execute JavaCPP Loader: " + e2.getMessage());
            throw new MojoExecutionException("Failed to execute JavaCPP Loader", e2);
        }
    }
}
