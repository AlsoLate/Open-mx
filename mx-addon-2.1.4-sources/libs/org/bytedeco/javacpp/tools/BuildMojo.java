package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Properties;
import okhttp3.HttpUrl;
import org.apache.maven.artifact.Artifact;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.descriptor.PluginDescriptor;
import org.apache.maven.plugin.logging.Log;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;
import org.bytedeco.javacpp.Loader;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/BuildMojo.class */
@Mojo(name = "build", defaultPhase = LifecyclePhase.PROCESS_CLASSES, threadSafe = true)
public class BuildMojo extends AbstractMojo {

    @Parameter(property = "javacpp.classPath", defaultValue = "${project.build.outputDirectory}")
    String classPath = null;

    @Parameter(property = "javacpp.classPaths")
    String[] classPaths = null;

    @Parameter(property = "javacpp.includePath")
    String includePath = null;

    @Parameter(property = "javacpp.includePaths")
    String[] includePaths = null;

    @Parameter(property = "javacpp.includeResource")
    String includeResource = null;

    @Parameter(property = "javacpp.includeResources")
    String[] includeResources = null;

    @Parameter(property = "javacpp.buildPath")
    String buildPath = null;

    @Parameter(property = "javacpp.buildPaths")
    String[] buildPaths = null;

    @Parameter(property = "javacpp.buildResource")
    String buildResource = null;

    @Parameter(property = "javacpp.buildResources")
    String[] buildResources = null;

    @Parameter(property = "javacpp.linkPath")
    String linkPath = null;

    @Parameter(property = "javacpp.linkPaths")
    String[] linkPaths = null;

    @Parameter(property = "javacpp.linkResource")
    String linkResource = null;

    @Parameter(property = "javacpp.linkResources")
    String[] linkResources = null;

    @Parameter(property = "javacpp.preloadPath")
    String preloadPath = null;

    @Parameter(property = "javacpp.preloadPaths")
    String[] preloadPaths = null;

    @Parameter(property = "javacpp.preloadResource")
    String preloadResource = null;

    @Parameter(property = "javacpp.preloadResources")
    String[] preloadResources = null;

    @Parameter(property = "javacpp.resourcePath")
    String resourcePath = null;

    @Parameter(property = "javacpp.resourcePaths")
    String[] resourcePaths = null;

    @Parameter(property = "javacpp.executablePath")
    String executablePath = null;

    @Parameter(property = "javacpp.executablePaths")
    String[] executablePaths = null;

    @Parameter(property = "javacpp.encoding")
    String encoding = null;

    @Parameter(property = "javacpp.outputDirectory")
    File outputDirectory = null;

    @Parameter(property = "javacpp.outputName")
    String outputName = null;

    @Parameter(property = "javacpp.clean", defaultValue = "false")
    boolean clean = false;

    @Parameter(property = "javacpp.generate", defaultValue = "true")
    boolean generate = true;

    @Parameter(property = "javacpp.compile", defaultValue = "true")
    boolean compile = true;

    @Parameter(property = "javacpp.deleteJniFiles", defaultValue = "true")
    boolean deleteJniFiles = true;

    @Parameter(property = "javacpp.header", defaultValue = "false")
    boolean header = false;

    @Parameter(property = "javacpp.copyLibs", defaultValue = "false")
    boolean copyLibs = false;

    @Parameter(property = "javacpp.copyResources", defaultValue = "false")
    boolean copyResources = false;

    @Parameter(property = "javacpp.configDirectory")
    String configDirectory = null;

    @Parameter(property = "javacpp.jarPrefix")
    String jarPrefix = null;

    @Parameter(property = "javacpp.properties")
    String properties = null;

    @Parameter(property = "javacpp.propertyFile")
    File propertyFile = null;

    @Parameter(property = "javacpp.propertyKeysAndValues")
    Properties propertyKeysAndValues = null;

    @Parameter(property = "javacpp.classOrPackageName")
    String classOrPackageName = null;

    @Parameter(property = "javacpp.classOrPackageNames")
    String[] classOrPackageNames = null;

    @Parameter(property = "javacpp.buildCommand")
    String[] buildCommand = null;

    @Parameter(property = "javacpp.targetDirectory")
    String targetDirectory = null;

    @Parameter(property = "javacpp.targetDirectories")
    String[] targetDirectories = null;

    @Parameter(property = "javacpp.workingDirectory")
    File workingDirectory = null;

    @Parameter(property = "javacpp.environmentVariables")
    Map<String, String> environmentVariables = null;

    @Parameter(property = "javacpp.compilerOptions")
    String[] compilerOptions = null;

    @Parameter(property = "javacpp.skip", defaultValue = "false")
    boolean skip = false;

    @Parameter(defaultValue = "${project}", required = true, readonly = true)
    MavenProject project;

    @Parameter(defaultValue = "${plugin}", required = true, readonly = true)
    PluginDescriptor plugin;

    static String[] merge(String[] ss, String s) {
        if (ss != null && s != null) {
            ss = (String[]) Arrays.copyOf(ss, ss.length + 1);
            ss[ss.length - 1] = s;
        } else if (s != null) {
            ss = new String[]{s};
        }
        return ss != null ? ss : new String[0];
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.apache.maven.plugin.MojoExecutionException */
    public void execute() throws MojoExecutionException {
        final Log log = getLog();
        try {
            if (log.isDebugEnabled()) {
                log.debug("classPath: " + this.classPath);
                log.debug("classPaths: " + Arrays.deepToString(this.classPaths));
                log.debug("buildPath: " + this.buildPath);
                log.debug("buildPaths: " + Arrays.deepToString(this.buildPaths));
                log.debug("buildResource: " + this.buildResource);
                log.debug("buildResources: " + Arrays.deepToString(this.buildResources));
                log.debug("includePath: " + this.includePath);
                log.debug("includePaths: " + Arrays.deepToString(this.includePaths));
                log.debug("includeResource: " + this.includeResource);
                log.debug("includeResources: " + Arrays.deepToString(this.includeResources));
                log.debug("linkPath: " + this.linkPath);
                log.debug("linkPaths: " + Arrays.deepToString(this.linkPaths));
                log.debug("linkResource: " + this.linkResource);
                log.debug("linkResources: " + Arrays.deepToString(this.linkResources));
                log.debug("preloadPath: " + this.preloadPath);
                log.debug("preloadPaths: " + Arrays.deepToString(this.preloadPaths));
                log.debug("preloadResource: " + this.preloadResource);
                log.debug("preloadResources: " + Arrays.deepToString(this.preloadResources));
                log.debug("resourcePath: " + this.resourcePath);
                log.debug("resourcePaths: " + Arrays.deepToString(this.resourcePaths));
                log.debug("executablePath: " + this.executablePath);
                log.debug("executablePaths: " + Arrays.deepToString(this.executablePaths));
                log.debug("encoding: " + this.encoding);
                log.debug("outputDirectory: " + this.outputDirectory);
                log.debug("outputName: " + this.outputName);
                log.debug("clean: " + this.clean);
                log.debug("generate: " + this.generate);
                log.debug("compile: " + this.compile);
                log.debug("deleteJniFiles: " + this.deleteJniFiles);
                log.debug("header: " + this.header);
                log.debug("copyLibs: " + this.copyLibs);
                log.debug("copyResources: " + this.copyResources);
                log.debug("configDirectory: " + this.configDirectory);
                log.debug("jarPrefix: " + this.jarPrefix);
                log.debug("properties: " + this.properties);
                log.debug("propertyFile: " + this.propertyFile);
                log.debug("propertyKeysAndValues: " + this.propertyKeysAndValues);
                log.debug("classOrPackageName: " + this.classOrPackageName);
                log.debug("classOrPackageNames: " + Arrays.deepToString(this.classOrPackageNames));
                log.debug("buildCommand: " + Arrays.deepToString(this.buildCommand));
                log.debug("targetDirectory: " + Arrays.deepToString(this.buildCommand));
                log.debug("workingDirectory: " + this.workingDirectory);
                log.debug("environmentVariables: " + this.environmentVariables);
                log.debug("compilerOptions: " + Arrays.deepToString(this.compilerOptions));
                log.debug("skip: " + this.skip);
            }
            if (this.targetDirectory != null) {
                this.project.addCompileSourceRoot(this.targetDirectory);
            }
            if (this.targetDirectories != null) {
                for (String targetDirectory : this.targetDirectories) {
                    this.project.addCompileSourceRoot(targetDirectory);
                }
            }
            if (this.skip) {
                log.info("Skipping execution of JavaCPP Builder");
                return;
            }
            this.classPaths = merge(this.classPaths, this.classPath);
            this.classOrPackageNames = merge(this.classOrPackageNames, this.classOrPackageName);
            Logger logger = new Logger() { // from class: org.bytedeco.javacpp.tools.BuildMojo.1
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
            Builder builder = new Builder(logger).classPaths(this.classPaths).encoding(this.encoding).outputDirectory(this.outputDirectory).outputName(this.outputName).clean(this.clean).generate(this.generate).compile(this.compile).deleteJniFiles(this.deleteJniFiles).header(this.header).copyLibs(this.copyLibs).copyResources(this.copyResources).configDirectory(this.configDirectory).jarPrefix(this.jarPrefix).properties(this.properties).propertyFile(this.propertyFile).properties(this.propertyKeysAndValues).classesOrPackages(this.classOrPackageNames).buildCommand(this.buildCommand).workingDirectory(this.workingDirectory).environmentVariables(this.environmentVariables).compilerOptions(this.compilerOptions);
            Properties properties = builder.properties;
            String extension = properties.getProperty("platform.extension");
            log.info("Detected platform \"" + Loader.getPlatform() + "\"");
            log.info("Building platform \"" + properties.get("platform") + "\"" + ((extension == null || extension.length() <= 0) ? HttpUrl.FRAGMENT_ENCODE_SET : " with extension \"" + extension + "\""));
            properties.setProperty("platform.host", Loader.getPlatform());
            String module = properties.get("platform") + (extension != null ? extension : HttpUrl.FRAGMENT_ENCODE_SET);
            properties.setProperty("platform.module", module.replace('-', '.'));
            String separator = properties.getProperty("platform.path.separator");
            for (String s : merge(this.buildPaths, this.buildPath)) {
                String v = properties.getProperty("platform.buildpath", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.buildpath", (v.length() == 0 || v.endsWith(separator)) ? v + s : v + separator + s);
            }
            for (String s2 : merge(this.buildResources, this.buildResource)) {
                String v2 = properties.getProperty("platform.buildresource", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.buildresource", (v2.length() == 0 || v2.endsWith(separator)) ? v2 + s2 : v2 + separator + s2);
            }
            for (String s3 : merge(this.includePaths, this.includePath)) {
                String v3 = properties.getProperty("platform.includepath", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.includepath", (v3.length() == 0 || v3.endsWith(separator)) ? v3 + s3 : v3 + separator + s3);
            }
            for (String s4 : merge(this.includeResources, this.includeResource)) {
                String v4 = properties.getProperty("platform.includeresource", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.includeresource", (v4.length() == 0 || v4.endsWith(separator)) ? v4 + s4 : v4 + separator + s4);
            }
            for (String s5 : merge(this.linkPaths, this.linkPath)) {
                String v5 = properties.getProperty("platform.linkpath", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.linkpath", (v5.length() == 0 || v5.endsWith(separator)) ? v5 + s5 : v5 + separator + s5);
            }
            for (String s6 : merge(this.linkResources, this.linkResource)) {
                String v6 = properties.getProperty("platform.linkresource", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.linkresource", (v6.length() == 0 || v6.endsWith(separator)) ? v6 + s6 : v6 + separator + s6);
            }
            for (String s7 : merge(this.preloadPaths, this.preloadPath)) {
                String v7 = properties.getProperty("platform.preloadpath", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.preloadpath", (v7.length() == 0 || v7.endsWith(separator)) ? v7 + s7 : v7 + separator + s7);
            }
            for (String s8 : merge(this.preloadResources, this.preloadResource)) {
                String v8 = properties.getProperty("platform.preloadresource", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.preloadresource", (v8.length() == 0 || v8.endsWith(separator)) ? v8 + s8 : v8 + separator + s8);
            }
            for (String s9 : merge(this.resourcePaths, this.resourcePath)) {
                String v9 = properties.getProperty("platform.resourcepath", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.resourcepath", (v9.length() == 0 || v9.endsWith(separator)) ? v9 + s9 : v9 + separator + s9);
            }
            for (String s10 : merge(this.executablePaths, this.executablePath)) {
                String v10 = properties.getProperty("platform.executablepath", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.executablepath", (v10.length() == 0 || v10.endsWith(separator)) ? v10 + s10 : v10 + separator + s10);
            }
            properties.setProperty("platform.artifacts", this.project.getBuild().getOutputDirectory());
            for (Artifact a2 : this.plugin.getArtifacts()) {
                String s11 = Loader.getCanonicalPath(a2.getFile());
                String v11 = properties.getProperty("platform.artifacts", HttpUrl.FRAGMENT_ENCODE_SET);
                properties.setProperty("platform.artifacts", (v11.length() == 0 || v11.endsWith(separator)) ? v11 + s11 : v11 + separator + s11);
            }
            Properties projectProperties = this.project.getProperties();
            for (String key : properties.stringPropertyNames()) {
                projectProperties.setProperty("javacpp." + key, properties.getProperty(key));
            }
            File[] outputFiles = builder.build();
            if (log.isDebugEnabled()) {
                log.debug("outputFiles: " + Arrays.deepToString(outputFiles));
            }
        } catch (IOException | ClassNotFoundException | InterruptedException | NoClassDefFoundError | ParserException e) {
            log.error("Failed to execute JavaCPP Builder: " + e.getMessage());
            throw new MojoExecutionException("Failed to execute JavaCPP Builder", e);
        }
    }
}
