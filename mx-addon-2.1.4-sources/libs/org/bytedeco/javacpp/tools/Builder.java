package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.jar.JarOutputStream;
import java.util.zip.ZipEntry;
import okhttp3.HttpUrl;
import org.bytedeco.javacpp.ClassProperties;
import org.bytedeco.javacpp.Loader;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Builder.class */
public class Builder {
    final Logger logger;
    String encoding;
    File outputDirectory;
    String outputName;
    File configDirectory;
    String jarPrefix;
    boolean clean;
    boolean generate;
    boolean compile;
    boolean deleteJniFiles;
    boolean header;
    boolean copyLibs;
    boolean copyResources;
    Properties properties;
    ClassScanner classScanner;
    String[] buildCommand;
    File workingDirectory;
    Map<String, String> environmentVariables;
    Collection<String> compilerOptions;
    CommandExecutor commandExecutor;

    void cleanOutputDirectory() throws IOException {
        if (this.outputDirectory != null && this.outputDirectory.isDirectory() && this.clean) {
            Loader.deleteDirectory(this.outputDirectory);
        }
    }

    File[] parse(String[] classPath, Class cls) throws ParserException, IOException {
        cleanOutputDirectory();
        return new Parser(this.logger, this.properties, this.encoding, null).parse(this.outputDirectory, classPath, cls);
    }

    void includeJavaPaths(ClassProperties properties, boolean header) {
        if (properties.getProperty("platform", HttpUrl.FRAGMENT_ENCODE_SET).startsWith("android")) {
            return;
        }
        String platform = Loader.getPlatform();
        final String jvmlink = properties.getProperty("platform.link.prefix", HttpUrl.FRAGMENT_ENCODE_SET) + "jvm" + properties.getProperty("platform.link.suffix", HttpUrl.FRAGMENT_ENCODE_SET);
        final String jvmlib = properties.getProperty("platform.library.prefix", HttpUrl.FRAGMENT_ENCODE_SET) + "jvm" + properties.getProperty("platform.library.suffix", HttpUrl.FRAGMENT_ENCODE_SET);
        final HashSet<String> jnipath = new HashSet<>();
        final HashSet<String> jvmpath = new HashSet<>();
        FilenameFilter filter = new FilenameFilter() { // from class: org.bytedeco.javacpp.tools.Builder.1
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String name) {
                if (new File(dir, "jni.h").exists()) {
                    jnipath.add(dir.getAbsolutePath());
                }
                if (new File(dir, "jni_md.h").exists()) {
                    jnipath.add(dir.getAbsolutePath());
                }
                if (new File(dir, jvmlink).exists()) {
                    jvmpath.add(dir.getAbsolutePath());
                }
                if (new File(dir, jvmlib).exists()) {
                    jvmpath.add(dir.getAbsolutePath());
                }
                return new File(dir, name).isDirectory();
            }
        };
        File[] javaHomes = new File[2];
        try {
            javaHomes[0] = Loader.getCanonicalFile(new File(System.getProperty("java.home")));
            javaHomes[1] = Loader.getCanonicalFile(javaHomes[0].getParentFile());
            for (File javaHome : javaHomes) {
                jnipath.clear();
                jvmpath.clear();
                ArrayList<File> dirs = new ArrayList<>(Arrays.asList(javaHome.listFiles(filter)));
                while (!dirs.isEmpty()) {
                    File d = dirs.remove(dirs.size() - 1);
                    String dpath = d.getPath();
                    File[] files = d.listFiles(filter);
                    if (dpath != null && files != null) {
                        int length = files.length;
                        for (int i = 0; i < length; i++) {
                            File f = files[i];
                            try {
                                f = Loader.getCanonicalFile(f);
                            } catch (IOException e) {
                                f = f.getAbsoluteFile();
                            }
                            if (!dpath.startsWith(f.getPath())) {
                                dirs.add(f);
                            }
                        }
                    }
                }
                if (!jnipath.isEmpty() && !jvmpath.isEmpty()) {
                    break;
                }
            }
            if (jnipath.isEmpty() && new File("/System/Library/Frameworks/JavaVM.framework/Headers/").isDirectory()) {
                jnipath.add("/System/Library/Frameworks/JavaVM.framework/Headers/");
            }
            properties.addAll("platform.includepath", jnipath);
            if (platform.equals(properties.getProperty("platform", platform)) && header) {
                properties.get("platform.link").add(0, "jvm");
                properties.addAll("platform.linkpath", jvmpath);
                if (platform.startsWith("macosx") && jvmpath.isEmpty()) {
                    properties.addAll("platform.framework", "JavaVM");
                }
            }
        } catch (IOException | NullPointerException e2) {
            this.logger.warn("Could not include header files from java.home:" + e2);
        }
    }

    int compile(String[] sourceFilenames, String outputFilename, ClassProperties properties, File workingDirectory) throws InterruptedException, IOException {
        String s;
        ArrayList<String> command = new ArrayList<>();
        includeJavaPaths(properties, this.header);
        String platform = Loader.getPlatform();
        String compilerPath = properties.getProperty("platform.compiler");
        command.add(compilerPath);
        String p = properties.getProperty("platform.sysroot.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        Iterator<String> it = properties.get("platform.sysroot").iterator();
        while (it.hasNext()) {
            File file = new File(it.next());
            if (file.isDirectory()) {
                String s2 = Loader.getCanonicalPath(file);
                if (p.endsWith(" ")) {
                    command.add(p.trim());
                    command.add(s2);
                } else {
                    command.add(p + s2);
                }
            }
        }
        String p2 = properties.getProperty("platform.toolchain.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        Iterator<String> it2 = properties.get("platform.toolchain").iterator();
        while (it2.hasNext()) {
            File file2 = new File(it2.next());
            if (file2.isDirectory()) {
                String s3 = Loader.getCanonicalPath(file2);
                if (p2.endsWith(" ")) {
                    command.add(p2.trim());
                    command.add(s3);
                } else {
                    command.add(p2 + s3);
                }
            }
        }
        String p3 = properties.getProperty("platform.includepath.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        Iterator<String> it3 = properties.get("platform.includepath").iterator();
        while (it3.hasNext()) {
            File file3 = new File(it3.next());
            if (file3.isDirectory()) {
                String s4 = Loader.getCanonicalPath(file3);
                if (p3.endsWith(" ")) {
                    command.add(p3.trim());
                    command.add(s4);
                } else {
                    command.add(p3 + s4);
                }
            }
        }
        Iterator<String> it4 = properties.get("platform.includeresource").iterator();
        while (it4.hasNext()) {
            for (File f : Loader.cacheResources(it4.next())) {
                if (f.isDirectory()) {
                    if (p3.endsWith(" ")) {
                        command.add(p3.trim());
                        command.add(Loader.getCanonicalPath(f));
                    } else {
                        command.add(p3 + Loader.getCanonicalPath(f));
                    }
                }
            }
        }
        for (int i = sourceFilenames.length - 1; i >= 0; i--) {
            command.add(sourceFilenames[i]);
        }
        List<String> allOptions = properties.get("platform.compiler.*");
        if (!allOptions.contains("!default") && !allOptions.contains("default")) {
            allOptions.add(0, "default");
        }
        for (String s5 : allOptions) {
            if (s5 != null && s5.length() != 0) {
                String p4 = "platform.compiler." + s5;
                String options = properties.getProperty(p4);
                if (options != null && options.length() > 0) {
                    command.addAll(Arrays.asList(options.split(" ")));
                } else if (!"!default".equals(s5) && !"default".equals(s5)) {
                    this.logger.warn("Could not get the property named \"" + p4 + "\"");
                }
            }
        }
        command.addAll(this.compilerOptions);
        String output = properties.getProperty("platform.compiler.output");
        int i2 = 1;
        while (true) {
            if (i2 >= 2 && output == null) {
                break;
            }
            if (output != null && output.length() > 0) {
                command.addAll(Arrays.asList(output.split(" ")));
            }
            if (output == null || output.length() == 0 || output.endsWith(" ")) {
                command.add(outputFilename);
            } else {
                command.add(command.remove(command.size() - 1) + outputFilename);
            }
            i2++;
            output = properties.getProperty("platform.compiler.output" + i2);
        }
        String p5 = properties.getProperty("platform.linkpath.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        String p6 = properties.getProperty("platform.linkpath.prefix2");
        Iterator<String> it5 = properties.get("platform.linkpath").iterator();
        while (it5.hasNext()) {
            File file4 = new File(it5.next());
            if (file4.isDirectory()) {
                String s6 = Loader.getCanonicalPath(file4);
                if (p5.endsWith(" ")) {
                    command.add(p5.trim());
                    command.add(s6);
                } else {
                    command.add(p5 + s6);
                }
                if (p6 != null) {
                    if (p6.endsWith(" ")) {
                        command.add(p6.trim());
                        command.add(s6);
                    } else {
                        command.add(p6 + s6);
                    }
                }
            }
        }
        Iterator<String> it6 = properties.get("platform.linkresource").iterator();
        while (it6.hasNext()) {
            for (File f2 : Loader.cacheResources(it6.next())) {
                if (f2.isDirectory()) {
                    if (p5.endsWith(" ")) {
                        command.add(p5.trim());
                        command.add(Loader.getCanonicalPath(f2));
                    } else {
                        command.add(p5 + Loader.getCanonicalPath(f2));
                    }
                    if (p6 != null) {
                        if (p6.endsWith(" ")) {
                            command.add(p6.trim());
                            command.add(Loader.getCanonicalPath(f2));
                        } else {
                            command.add(p6 + Loader.getCanonicalPath(f2));
                        }
                    }
                }
            }
        }
        String p7 = properties.getProperty("platform.link.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        String x = properties.getProperty("platform.link.suffix", HttpUrl.FRAGMENT_ENCODE_SET);
        String linkPrefix = HttpUrl.FRAGMENT_ENCODE_SET;
        String linkSuffix = HttpUrl.FRAGMENT_ENCODE_SET;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (p7.endsWith(" ")) {
            arrayList.addAll(Arrays.asList(p7.trim().split(" ")));
        } else {
            int lastSpaceIndex = p7.lastIndexOf(" ");
            if (lastSpaceIndex != -1) {
                arrayList.addAll(Arrays.asList(p7.substring(0, lastSpaceIndex).split(" ")));
                linkPrefix = p7.substring(lastSpaceIndex + 1);
            } else {
                linkPrefix = p7;
            }
        }
        if (x.startsWith(" ")) {
            arrayList2.addAll(Arrays.asList(x.trim().split(" ")));
        } else {
            int firstSpaceIndex = x.indexOf(" ");
            if (firstSpaceIndex != -1) {
                linkSuffix = x.substring(0, firstSpaceIndex);
                arrayList2.addAll(Arrays.asList(x.substring(firstSpaceIndex + 1).split(" ")));
            } else {
                linkSuffix = x;
            }
        }
        int i3 = command.size();
        Iterator<String> it7 = properties.get("platform.link").iterator();
        while (it7.hasNext()) {
            String[] libnameversion = it7.next().split("#")[0].split("@");
            if (libnameversion.length == 3 && libnameversion[1].length() == 0) {
                s = libnameversion[0] + libnameversion[2];
            } else {
                s = libnameversion[0];
            }
            List<String> l = new ArrayList<>();
            l.addAll(arrayList);
            l.add(linkPrefix + (s.endsWith("!") ? s.substring(0, s.length() - 1) : s) + linkSuffix);
            l.addAll(arrayList2);
            command.addAll(i3, l);
        }
        String p8 = properties.getProperty("platform.frameworkpath.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        Iterator<String> it8 = properties.get("platform.frameworkpath").iterator();
        while (it8.hasNext()) {
            File file5 = new File(it8.next());
            if (file5.isDirectory()) {
                String s7 = Loader.getCanonicalPath(file5);
                if (p8.endsWith(" ")) {
                    command.add(p8.trim());
                    command.add(s7);
                } else {
                    command.add(p8 + s7);
                }
            }
        }
        String p9 = properties.getProperty("platform.framework.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        String x2 = properties.getProperty("platform.framework.suffix", HttpUrl.FRAGMENT_ENCODE_SET);
        for (String s8 : properties.get("platform.framework")) {
            if (p9.endsWith(" ") && x2.startsWith(" ")) {
                command.add(p9.trim());
                command.add(s8);
                command.add(x2.trim());
            } else if (p9.endsWith(" ")) {
                command.add(p9.trim());
                command.add(s8 + x2);
            } else if (x2.startsWith(" ")) {
                command.add(p9 + s8);
                command.add(x2.trim());
            } else {
                command.add(p9 + s8 + x2);
            }
        }
        boolean windows = platform.startsWith("windows");
        for (int i4 = 0; i4 < command.size(); i4++) {
            String arg = command.get(i4);
            if (arg == null) {
                arg = HttpUrl.FRAGMENT_ENCODE_SET;
            }
            if (arg.trim().isEmpty() && windows) {
                arg = "\"\"";
            }
            command.set(i4, arg);
        }
        return this.commandExecutor.executeCommand(command, workingDirectory, this.environmentVariables);
    }

    File getOutputPath(Class[] classes, String[] sourcePrefixes) throws IOException {
        File file;
        cleanOutputDirectory();
        File outputPath = this.outputDirectory != null ? Loader.getCanonicalFile(this.outputDirectory) : null;
        ClassProperties p = Loader.loadProperties(classes, this.properties, true);
        String platform = this.properties.getProperty("platform");
        String extension = this.properties.getProperty("platform.extension");
        String sourcePrefix = outputPath != null ? outputPath.getPath() + File.separator : HttpUrl.FRAGMENT_ENCODE_SET;
        String libraryPath = p.getProperty("platform.library.path", HttpUrl.FRAGMENT_ENCODE_SET);
        if (sourcePrefixes != null) {
            sourcePrefixes[1] = sourcePrefix;
            sourcePrefixes[0] = sourcePrefix;
        }
        if (outputPath == null) {
            URI uri = null;
            try {
                String resourceName = '/' + classes[0].getName().replace('.', '/') + ".class";
                String resourceURL = Loader.findResource(classes[0], resourceName).toString();
                String packageURI = resourceURL.substring(0, resourceURL.lastIndexOf(47) + 1);
                for (int i = 1; i < classes.length; i++) {
                    String resourceName2 = '/' + classes[i].getName().replace('.', '/') + ".class";
                    String resourceURL2 = Loader.findResource(classes[i], resourceName2).toString();
                    String packageURI2 = resourceURL2.substring(0, resourceURL2.lastIndexOf(47) + 1);
                    String longest = packageURI2.length() >= packageURI.length() ? packageURI2 : packageURI;
                    String shortest = packageURI2.length() < packageURI.length() ? packageURI2 : packageURI;
                    while (!longest.startsWith(shortest) && shortest.lastIndexOf(47) > 0) {
                        shortest = shortest.substring(0, shortest.lastIndexOf(47));
                    }
                    packageURI = shortest;
                }
                URI uri2 = new URI(packageURI);
                boolean isFile = "file".equals(uri2.getScheme());
                File classPath = Loader.getCanonicalFile(new File(this.classScanner.getClassLoader().getPaths()[0]));
                File packageDir = isFile ? new File(uri2) : new File(classPath, resourceName.substring(0, resourceName.lastIndexOf(47) + 1));
                uri = new URI(resourceURL.substring(0, (resourceURL.length() - resourceName.length()) + 1));
                if (libraryPath.length() > 0) {
                    file = isFile ? new File(uri) : classPath;
                } else {
                    file = new File(packageDir, platform + (extension != null ? extension : HttpUrl.FRAGMENT_ENCODE_SET));
                }
                File targetDir = file;
                outputPath = new File(targetDir, libraryPath);
                String sourcePrefix2 = packageDir.getPath() + File.separator;
                if (sourcePrefixes != null) {
                    sourcePrefixes[0] = classPath.getPath() + File.separator;
                    sourcePrefixes[1] = sourcePrefix2;
                }
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("URI: " + uri, e);
            } catch (URISyntaxException e2) {
                throw new RuntimeException(e2);
            }
        }
        if (!outputPath.exists()) {
            outputPath.mkdirs();
        }
        return outputPath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    File[] generateAndCompile(Class[] classes, String outputName, boolean first, boolean last) throws InterruptedException, IOException {
        String[] sourcePrefixes = new String[2];
        File outputPath = getOutputPath(classes, sourcePrefixes);
        ClassProperties p = Loader.loadProperties(classes, this.properties, true);
        String sourceSuffix = p.getProperty("platform.source.suffix", ".cpp");
        String libraryPrefix = p.getProperty("platform.library.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        String librarySuffix = p.getProperty("platform.library.suffix", HttpUrl.FRAGMENT_ENCODE_SET);
        Generator generator = new Generator(this.logger, this.properties, this.encoding);
        String[] sourceFilenames = {sourcePrefixes[0] + "jnijavacpp" + sourceSuffix, sourcePrefixes[1] + outputName + sourceSuffix};
        String[] strArr = new String[2];
        strArr[0] = this.configDirectory != null ? new File(this.configDirectory, "jnijavacpp").getPath() : null;
        strArr[1] = this.configDirectory != null ? new File(this.configDirectory, outputName).getPath() : null;
        String[] configDirectories = strArr;
        String[] strArr2 = new String[2];
        strArr2[0] = null;
        strArr2[1] = this.header ? sourcePrefixes[1] + outputName + ".h" : null;
        String[] headerFilenames = strArr2;
        String[] loadSuffixes = {"_jnijavacpp", null};
        String[] baseLoadSuffixes = {null, "_jnijavacpp"};
        String classPath = System.getProperty("java.class.path");
        for (String str : this.classScanner.getClassLoader().getPaths()) {
            classPath = classPath + File.pathSeparator + str;
        }
        String[] classPaths = {null, classPath};
        Class[][] classesArray = {null, classes};
        String[] libraryNames = {libraryPrefix + "jnijavacpp" + librarySuffix, libraryPrefix + outputName + librarySuffix};
        File[] outputFiles = null;
        if (outputName.equals("jnijavacpp")) {
            sourceFilenames = new String[]{sourcePrefixes[0] + outputName + sourceSuffix};
            String[] strArr3 = new String[1];
            strArr3[0] = this.configDirectory != null ? new File(this.configDirectory, outputName).getPath() : null;
            configDirectories = strArr3;
            String[] strArr4 = new String[1];
            strArr4[0] = this.header ? sourcePrefixes[0] + outputName + ".h" : null;
            headerFilenames = strArr4;
            loadSuffixes = new String[]{null};
            baseLoadSuffixes = new String[]{null};
            classPaths = new String[]{classPath};
            classesArray = new Class[][]{classes};
            libraryNames = new String[]{libraryPrefix + outputName + librarySuffix};
        }
        boolean generated = true;
        String[] jniConfigFilenames = new String[sourceFilenames.length];
        String[] reflectConfigFilenames = new String[sourceFilenames.length];
        for (int i = 0; i < sourceFilenames.length; i++) {
            if (i != 0 || first) {
                this.logger.info("Generating " + sourceFilenames[i]);
                jniConfigFilenames[i] = configDirectories[i] != null ? configDirectories[i] + File.separator + "jni-config.json" : null;
                reflectConfigFilenames[i] = configDirectories[i] != null ? configDirectories[i] + File.separator + "reflect-config.json" : null;
                if (!generator.generate(sourceFilenames[i], jniConfigFilenames[i], reflectConfigFilenames[i], headerFilenames[i], loadSuffixes[i], baseLoadSuffixes[i], classPaths[i], classesArray[i])) {
                    this.logger.info("Nothing generated for " + sourceFilenames[i]);
                    generated = false;
                    break;
                }
            }
        }
        if (generated) {
            if (this.compile) {
                int exitValue = 0;
                String s = this.properties.getProperty("platform.library.static", "false").toLowerCase();
                if (s.equals("true") || s.equals("t") || s.equals(HttpUrl.FRAGMENT_ENCODE_SET)) {
                    outputFiles = new File[sourceFilenames.length];
                    for (int i2 = 0; exitValue == 0 && i2 < sourceFilenames.length; i2++) {
                        if (i2 != 0 || first) {
                            this.logger.info("Compiling " + outputPath.getPath() + File.separator + libraryNames[i2]);
                            exitValue = compile(new String[]{sourceFilenames[i2]}, libraryNames[i2], p, outputPath);
                            outputFiles[i2] = new File(outputPath, libraryNames[i2]);
                        }
                    }
                } else {
                    String libraryName = libraryNames[libraryNames.length - 1];
                    this.logger.info("Compiling " + outputPath.getPath() + File.separator + libraryName);
                    exitValue = compile(sourceFilenames, libraryName, p, outputPath);
                    outputFiles = new File[]{new File(outputPath, libraryName)};
                }
                if (exitValue == 0) {
                    for (int i3 = sourceFilenames.length - 1; i3 >= 0; i3--) {
                        if (i3 != 0 || last) {
                            if (this.deleteJniFiles) {
                                this.logger.info("Deleting " + sourceFilenames[i3]);
                                new File(sourceFilenames[i3]).delete();
                            } else {
                                this.logger.info("Keeping " + sourceFilenames[i3]);
                            }
                        }
                    }
                } else {
                    throw new RuntimeException("Process exited with an error: " + exitValue);
                }
            } else {
                outputFiles = new File[sourceFilenames.length];
                for (int i4 = 0; i4 < sourceFilenames.length; i4++) {
                    outputFiles[i4] = new File(sourceFilenames[i4]);
                }
            }
            if (this.header) {
                for (String headerFilename : headerFilenames) {
                    if (headerFilename != null) {
                        outputFiles = (File[]) Arrays.copyOf(outputFiles, outputFiles.length + 1);
                        outputFiles[outputFiles.length - 1] = new File(headerFilename);
                    }
                }
            }
            if (this.configDirectory != null) {
                for (String jniConfigFilename : jniConfigFilenames) {
                    if (jniConfigFilename != null) {
                        outputFiles = (File[]) Arrays.copyOf(outputFiles, outputFiles.length + 1);
                        outputFiles[outputFiles.length - 1] = new File(jniConfigFilename);
                    }
                }
                for (String reflectConfigFilename : reflectConfigFilenames) {
                    if (reflectConfigFilename != null) {
                        outputFiles = (File[]) Arrays.copyOf(outputFiles, outputFiles.length + 1);
                        outputFiles[outputFiles.length - 1] = new File(reflectConfigFilename);
                    }
                }
            }
        }
        return outputFiles;
    }

    void createJar(File jarFile, String[] classPath, File... files) throws IOException {
        this.logger.info("Creating " + jarFile);
        JarOutputStream jos = new JarOutputStream(new FileOutputStream(jarFile));
        for (File f : files) {
            String name = f.getPath();
            if (classPath != null) {
                String[] names = new String[classPath.length];
                for (int i = 0; i < classPath.length; i++) {
                    String path = Loader.getCanonicalPath(new File(classPath[i]));
                    if (name.startsWith(path)) {
                        names[i] = name.substring(path.length() + 1);
                    }
                }
                for (int i2 = 0; i2 < names.length; i2++) {
                    if (names[i2] != null && names[i2].length() < name.length()) {
                        name = names[i2];
                    }
                }
            }
            ZipEntry e = new ZipEntry(name.replace(File.separatorChar, '/'));
            e.setTime(f.lastModified());
            jos.putNextEntry(e);
            FileInputStream fis = new FileInputStream(f);
            byte[] buffer = new byte[65536];
            while (true) {
                int length = fis.read(buffer);
                if (length != -1) {
                    jos.write(buffer, 0, length);
                }
            }
            fis.close();
            jos.closeEntry();
        }
        jos.close();
    }

    public Builder() {
        this(Logger.create(Builder.class));
    }

    public Builder(Logger logger) {
        this.encoding = null;
        this.outputDirectory = null;
        this.outputName = null;
        this.configDirectory = null;
        this.jarPrefix = null;
        this.clean = false;
        this.generate = true;
        this.compile = true;
        this.deleteJniFiles = true;
        this.header = false;
        this.copyLibs = false;
        this.copyResources = false;
        this.properties = null;
        this.classScanner = null;
        this.buildCommand = null;
        this.workingDirectory = null;
        this.environmentVariables = null;
        this.compilerOptions = null;
        this.commandExecutor = null;
        this.logger = logger;
        System.setProperty("org.bytedeco.javacpp.loadlibraries", "false");
        this.properties = Loader.loadProperties();
        this.classScanner = new ClassScanner(logger, new ArrayList(), new UserClassLoader(Thread.currentThread().getContextClassLoader()));
        this.compilerOptions = new ArrayList();
        this.commandExecutor = new CommandExecutor(logger);
    }

    public Builder classPaths(String classPaths) {
        classPaths(classPaths == null ? null : classPaths.split(File.pathSeparator));
        return this;
    }

    public Builder classPaths(String... classPaths) {
        this.classScanner.getClassLoader().addPaths(classPaths);
        return this;
    }

    public Builder encoding(String encoding) {
        this.encoding = encoding;
        return this;
    }

    public Builder outputDirectory(String outputDirectory) {
        outputDirectory(outputDirectory == null ? null : new File(outputDirectory));
        return this;
    }

    public Builder outputDirectory(File outputDirectory) {
        this.outputDirectory = outputDirectory;
        return this;
    }

    public Builder clean(boolean clean) {
        this.clean = clean;
        return this;
    }

    public Builder generate(boolean generate) {
        this.generate = generate;
        return this;
    }

    public Builder compile(boolean compile) {
        this.compile = compile;
        return this;
    }

    public Builder deleteJniFiles(boolean deleteJniFiles) {
        this.deleteJniFiles = deleteJniFiles;
        return this;
    }

    public Builder header(boolean header) {
        this.header = header;
        return this;
    }

    public Builder copyLibs(boolean copyLibs) {
        this.copyLibs = copyLibs;
        return this;
    }

    public Builder copyResources(boolean copyResources) {
        this.copyResources = copyResources;
        return this;
    }

    public Builder outputName(String outputName) {
        this.outputName = outputName;
        return this;
    }

    public Builder configDirectory(String configDirectory) {
        configDirectory(configDirectory == null ? null : new File(configDirectory));
        return this;
    }

    public Builder configDirectory(File configDirectory) {
        this.configDirectory = configDirectory;
        return this;
    }

    public Builder jarPrefix(String jarPrefix) {
        this.jarPrefix = jarPrefix;
        return this;
    }

    public Builder properties(String platform) {
        if (platform != null) {
            this.properties = Loader.loadProperties(platform, null);
        }
        return this;
    }

    public Builder properties(Properties properties) {
        if (properties != null) {
            for (Map.Entry e : properties.entrySet()) {
                property((String) e.getKey(), (String) e.getValue());
            }
        }
        return this;
    }

    public Builder propertyFile(String filename) throws IOException {
        propertyFile(filename == null ? null : new File(filename));
        return this;
    }

    public Builder propertyFile(File propertyFile) throws IOException {
        if (propertyFile == null) {
            return this;
        }
        FileInputStream fis = new FileInputStream(propertyFile);
        this.properties = new Properties();
        try {
            this.properties.load(new InputStreamReader(fis));
        } catch (NoSuchMethodError e) {
            this.properties.load(fis);
        }
        fis.close();
        return this;
    }

    public Builder property(String keyValue) {
        int equalIndex = keyValue.indexOf(61);
        if (equalIndex < 0) {
            equalIndex = keyValue.indexOf(58);
        }
        property(keyValue.substring(0, equalIndex), keyValue.substring(equalIndex + 1));
        return this;
    }

    public Builder property(String key, String value) {
        if (key.length() > 0 && value.length() > 0) {
            this.properties.put(key, value);
        }
        return this;
    }

    public Properties getProperties() {
        return this.properties;
    }

    public String getProperty(String key) {
        return this.properties.getProperty(key);
    }

    public Builder addProperty(String key, String... values) {
        if (values != null && values.length > 0) {
            String separator = this.properties.getProperty("platform.path.separator");
            String v = this.properties.getProperty(key, HttpUrl.FRAGMENT_ENCODE_SET);
            for (String s : values) {
                v = v + ((v.length() == 0 || v.endsWith(separator)) ? s : separator + s);
            }
            this.properties.setProperty(key, v);
        }
        return this;
    }

    public Builder classesOrPackages(String... classesOrPackages) throws ClassNotFoundException, IOException, NoClassDefFoundError {
        if (classesOrPackages == null) {
            this.classScanner.addPackage(null, true);
        } else {
            for (String s : classesOrPackages) {
                this.classScanner.addClassOrPackage(s);
            }
        }
        return this;
    }

    public Builder buildCommand(String[] buildCommand) {
        this.buildCommand = buildCommand;
        return this;
    }

    public Builder workingDirectory(String workingDirectory) {
        workingDirectory(workingDirectory == null ? null : new File(workingDirectory));
        return this;
    }

    public Builder workingDirectory(File workingDirectory) {
        this.workingDirectory = workingDirectory;
        return this;
    }

    public Builder environmentVariables(Map<String, String> environmentVariables) {
        this.environmentVariables = environmentVariables;
        return this;
    }

    public Builder compilerOptions(String... options) {
        if (options != null) {
            this.compilerOptions.addAll(Arrays.asList(options));
        }
        return this;
    }

    public Builder commandExecutor(CommandExecutor commandExecutor) {
        this.commandExecutor = commandExecutor;
        return this;
    }

    public File[] build() throws ParserException, InterruptedException, IOException {
        Class[] classArray;
        File fi;
        if (this.buildCommand != null && this.buildCommand.length > 0) {
            List<String> command = Arrays.asList(this.buildCommand);
            String paths = this.properties.getProperty("platform.buildpath", HttpUrl.FRAGMENT_ENCODE_SET);
            String links = this.properties.getProperty("platform.linkresource", HttpUrl.FRAGMENT_ENCODE_SET);
            String resources = this.properties.getProperty("platform.buildresource", HttpUrl.FRAGMENT_ENCODE_SET);
            String separator = this.properties.getProperty("platform.path.separator");
            List<String> libs = new ArrayList<>();
            ClassProperties libProperties = null;
            for (Class c : this.classScanner.getClasses()) {
                if (Loader.getEnclosingClass(c) == c) {
                    libProperties = Loader.loadProperties(c, this.properties, true);
                    if (!libProperties.isLoaded()) {
                        this.logger.warn("Could not load platform properties for " + c);
                    } else {
                        libs.addAll(libProperties.get("platform.preload"));
                        libs.addAll(libProperties.get("platform.link"));
                    }
                }
            }
            if (libProperties == null) {
                libProperties = new ClassProperties(this.properties);
            }
            includeJavaPaths(libProperties, this.header);
            if (this.environmentVariables == null) {
                this.environmentVariables = new HashMap();
            }
            for (Map.Entry<String, List<String>> entry : libProperties.entrySet()) {
                String key = entry.getKey();
                String key2 = key.toUpperCase().replace('.', '_');
                List<String> values = entry.getValue();
                String value = HttpUrl.FRAGMENT_ENCODE_SET;
                for (String s : values) {
                    value = value + ((value.length() <= 0 || value.endsWith(separator)) ? s : separator + s);
                }
                this.environmentVariables.put(key2, value);
            }
            String paths2 = paths.replace(separator, File.pathSeparator);
            if (paths2.length() > 0 || resources.length() > 0) {
                for (String str : resources.split(separator)) {
                    for (File f : Loader.cacheResources(str)) {
                        String path = Loader.getCanonicalPath(f);
                        if (paths2.length() > 0 && !paths2.endsWith(File.pathSeparator)) {
                            paths2 = paths2 + File.pathSeparator;
                        }
                        paths2 = paths2 + path;
                        List<String> linkPaths = new ArrayList<>();
                        for (String s2 : links.split(separator)) {
                            for (File f2 : Loader.cacheResources(s2)) {
                                String path2 = Loader.getCanonicalPath(f2);
                                if (path2.startsWith(path) && !path2.equals(path)) {
                                    linkPaths.add(path2);
                                }
                            }
                        }
                        File[] files = f.listFiles();
                        if (files != null) {
                            for (File file : files) {
                                Loader.createLibraryLink(file.getAbsolutePath(), libProperties, null, (String[]) linkPaths.toArray(new String[linkPaths.size()]));
                            }
                        }
                    }
                }
                if (paths2.length() > 0) {
                    if (this.environmentVariables == null) {
                        this.environmentVariables = new LinkedHashMap();
                    }
                    this.environmentVariables.put("BUILD_PATH", paths2);
                    this.environmentVariables.put("BUILD_PATH_SEPARATOR", File.pathSeparator);
                }
            }
            int exitValue = this.commandExecutor.executeCommand(command, this.workingDirectory, this.environmentVariables);
            if (exitValue != 0) {
                throw new RuntimeException("Process exited with an error: " + exitValue);
            }
            return null;
        }
        List<File> outputFiles = new ArrayList<>();
        List<String> allNames = new ArrayList<>();
        if (this.classScanner.getClasses().isEmpty()) {
            if (this.outputName != null && this.outputName.equals("jnijavacpp")) {
                File[] files2 = generateAndCompile(null, this.outputName, true, true);
                if (files2 != null && files2.length > 0) {
                    outputFiles.addAll(Arrays.asList(files2));
                }
            } else {
                return null;
            }
        }
        Map<String, LinkedHashSet<Class>> executableMap = new HashMap<>();
        Map<String, LinkedHashSet<Class>> libraryMap = new HashMap<>();
        for (Class c2 : this.classScanner.getClasses()) {
            if (Loader.getEnclosingClass(c2) == c2) {
                ClassProperties p = Loader.loadProperties(c2, this.properties, false);
                if (p.isLoaded()) {
                    if (Arrays.asList(c2.getInterfaces()).contains(BuildEnabled.class)) {
                        try {
                            ((BuildEnabled) c2.newInstance()).init(this.logger, this.properties, this.encoding);
                        } catch (ClassCastException | IllegalAccessException | InstantiationException e) {
                            this.logger.warn("Could not create an instance of " + c2 + ": " + e);
                        }
                    }
                    String target = p.getProperty("global");
                    if (target != null && !c2.getName().equals(target)) {
                        boolean found = false;
                        for (Class c3 : this.classScanner.getClasses()) {
                            found |= c3.getName().equals(target);
                        }
                        if (!this.generate || !found) {
                            File[] files3 = parse(this.classScanner.getClassLoader().getPaths(), c2);
                            if (files3 != null) {
                                outputFiles.addAll(Arrays.asList(files3));
                            }
                        }
                    }
                }
                if (!p.isLoaded()) {
                    p = Loader.loadProperties(c2, this.properties, true);
                }
                if (!p.isLoaded()) {
                    this.logger.warn("Could not load platform properties for " + c2);
                } else {
                    List<String> executableNames = p.get("platform.executable");
                    Iterator<String> it = executableNames.iterator();
                    while (it.hasNext()) {
                        String executableName = it.next().split("#")[0];
                        LinkedHashSet<Class> classList = executableMap.get(executableName);
                        if (classList == null) {
                            allNames.add(executableName);
                            LinkedHashSet<Class> linkedHashSet = new LinkedHashSet<>();
                            classList = linkedHashSet;
                            executableMap.put(executableName, linkedHashSet);
                        }
                        classList.addAll(p.getEffectiveClasses());
                    }
                    if (executableNames.size() <= 0) {
                        String libraryName = this.outputName != null ? this.outputName : p.getProperty("platform.library", HttpUrl.FRAGMENT_ENCODE_SET);
                        if (this.generate && libraryName.length() != 0) {
                            LinkedHashSet<Class> classList2 = libraryMap.get(libraryName);
                            if (classList2 == null) {
                                allNames.add(libraryName);
                                LinkedHashSet<Class> linkedHashSet2 = new LinkedHashSet<>();
                                classList2 = linkedHashSet2;
                                libraryMap.put(libraryName, linkedHashSet2);
                            }
                            classList2.addAll(p.getEffectiveClasses());
                        }
                    }
                }
            }
        }
        int count = 0;
        for (String name : allNames) {
            LinkedHashSet<Class> executableClassSet = executableMap.get(name);
            LinkedHashSet<Class> libraryClassSet = libraryMap.get(name);
            File[] files4 = null;
            if (executableClassSet != null) {
                classArray = (Class[]) executableClassSet.toArray(new Class[executableClassSet.size()]);
                ClassProperties p2 = Loader.loadProperties(classArray, this.properties, true);
                String prefix = p2.getProperty("platform.executable.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
                String suffix = p2.getProperty("platform.executable.suffix", HttpUrl.FRAGMENT_ENCODE_SET);
                String filename = prefix + name + suffix;
                for (String path3 : p2.get("platform.executablepath")) {
                    Path in = Paths.get(path3, filename);
                    if (!Files.exists(in, new LinkOption[0])) {
                        in = Paths.get(path3, name);
                    }
                    if (Files.exists(in, new LinkOption[0])) {
                        this.logger.info("Copying " + in);
                        File outputPath = getOutputPath(classArray, null);
                        Path out = new File(outputPath, filename).toPath();
                        Files.copy(in, out, StandardCopyOption.REPLACE_EXISTING);
                        files4 = new File[]{out.toFile()};
                        break;
                    }
                }
            } else if (libraryClassSet != null) {
                classArray = (Class[]) libraryClassSet.toArray(new Class[libraryClassSet.size()]);
                files4 = generateAndCompile(classArray, name, count == 0, count == libraryMap.size() - 1);
                count++;
            } else {
                continue;
            }
            if (files4 != null && files4.length > 0) {
                File directory = null;
                for (File f3 : files4) {
                    if (f3 != null) {
                        directory = f3.getParentFile();
                        break;
                    }
                }
                outputFiles.addAll(Arrays.asList(files4));
                if (this.copyLibs) {
                    ClassProperties p3 = Loader.loadProperties(classArray, this.properties, false);
                    List<String> preloads = new ArrayList<>();
                    preloads.addAll(p3.get("platform.preload"));
                    preloads.addAll(p3.get("platform.link"));
                    ClassProperties p4 = Loader.loadProperties(classArray, this.properties, true);
                    for (String s3 : preloads) {
                        if (!s3.trim().endsWith("#") && s3.trim().length() != 0) {
                            URL[] urls = Loader.findLibrary(null, p3, s3);
                            try {
                                fi = new File(new URI(urls[0].toURI().toString().split("#")[0]));
                            } catch (Exception e2) {
                                URL[] urls2 = Loader.findLibrary(null, p4, s3);
                                try {
                                    fi = new File(new URI(urls2[0].toURI().toString().split("#")[0]));
                                } catch (Exception e3) {
                                    this.logger.warn("Could not find library " + s3);
                                }
                            }
                            File fo = new File(directory, fi.getName());
                            if (fi.exists() && !outputFiles.contains(fo)) {
                                this.logger.info("Copying " + fi);
                                Files.copy(fi.toPath(), fo.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                outputFiles.add(fo);
                                files4 = (File[]) Arrays.copyOf(files4, files4.length + 1);
                                files4[files4.length - 1] = fo;
                            }
                        }
                    }
                }
                if (this.copyResources) {
                    List<String> resources2 = Loader.loadProperties(classArray, this.properties, false).get("platform.resource");
                    List<String> paths3 = Loader.loadProperties(classArray, this.properties, true).get("platform.resourcepath");
                    Path directoryPath = directory.toPath();
                    for (String resource : resources2) {
                        final Path target2 = directoryPath.resolve(resource);
                        if (!Files.exists(target2, new LinkOption[0])) {
                            Files.createDirectories(target2, new FileAttribute[0]);
                        }
                        Iterator<String> it2 = paths3.iterator();
                        while (it2.hasNext()) {
                            final Path source = Paths.get(it2.next(), resource);
                            if (Files.exists(source, new LinkOption[0])) {
                                this.logger.info("Copying " + source);
                                Files.walkFileTree(source, EnumSet.of(FileVisitOption.FOLLOW_LINKS), Integer.MAX_VALUE, new SimpleFileVisitor<Path>() { // from class: org.bytedeco.javacpp.tools.Builder.2
                                    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                                    public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                                        Path targetdir = target2.resolve(source.relativize(dir));
                                        try {
                                            Files.copy(dir, targetdir, StandardCopyOption.REPLACE_EXISTING);
                                        } catch (DirectoryNotEmptyException | FileAlreadyExistsException e4) {
                                            if (!Files.isDirectory(targetdir, new LinkOption[0])) {
                                                throw e4;
                                            }
                                        }
                                        return FileVisitResult.CONTINUE;
                                    }

                                    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                                    public FileVisitResult visitFile(Path file2, BasicFileAttributes attrs) throws IOException {
                                        Files.copy(file2, target2.resolve(source.relativize(file2)), StandardCopyOption.REPLACE_EXISTING);
                                        return FileVisitResult.CONTINUE;
                                    }
                                });
                                files4 = (File[]) Arrays.copyOf(files4, files4.length + 1);
                                files4[files4.length - 1] = source.toFile();
                                break;
                            }
                        }
                    }
                }
            }
            if (this.configDirectory == null) {
                continue;
            } else {
                File file2 = new File(this.configDirectory, name + "/resource-config.json");
                File dir = file2.getParentFile();
                if (dir != null) {
                    dir.mkdirs();
                }
                this.logger.info("Generating " + file2);
                PrintWriter out2 = this.encoding != null ? new PrintWriter(file2, this.encoding) : new PrintWriter(file2);
                try {
                    out2.println("{");
                    out2.println("  \"resources\": [");
                    out2.println("    {\"pattern\": \"META-INF/.*\"},");
                    out2.print("    {\"pattern\": \"org/bytedeco/javacpp/properties/.*\"}");
                    String separator2 = "," + System.lineSeparator();
                    for (File f4 : files4 != null ? files4 : new File[0]) {
                        if (f4 != null && !f4.toPath().startsWith(this.configDirectory.toPath())) {
                            out2.print(separator2 + "    {\"pattern\": \".*/" + f4.getName() + (f4.isDirectory() ? "/.*" : HttpUrl.FRAGMENT_ENCODE_SET) + "\"}");
                        }
                    }
                    out2.println();
                    out2.println("  ]");
                    out2.println("}");
                    if (out2 != null) {
                        out2.close();
                    }
                    outputFiles.add(file2);
                } catch (Throwable th) {
                    if (out2 != null) {
                        try {
                            out2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }
        File[] files5 = (File[]) outputFiles.toArray(new File[outputFiles.size()]);
        if (this.jarPrefix != null && files5.length > 0) {
            File jarFile = new File(this.jarPrefix + "-" + this.properties.getProperty("platform") + this.properties.getProperty("platform.extension", HttpUrl.FRAGMENT_ENCODE_SET) + ".jar");
            File d = jarFile.getParentFile();
            if (d != null && !d.exists()) {
                d.mkdir();
            }
            createJar(jarFile, this.outputDirectory == null ? this.classScanner.getClassLoader().getPaths() : null, files5);
        }
        System.setProperty("org.bytedeco.javacpp.loadlibraries", "true");
        return files5;
    }

    public static void printHelp() {
        String version = Builder.class.getPackage().getImplementationVersion();
        if (version == null) {
            version = "unknown";
        }
        System.out.println("JavaCPP version " + version + "\nCopyright (C) 2011-2022 Samuel Audet <samuel.audet@gmail.com>\nProject site: https://github.com/bytedeco/javacpp");
        System.out.println();
        System.out.println("Usage: java -jar javacpp.jar [options] [class or package (suffixed with .* or .**)] [commands]");
        System.out.println();
        System.out.println("where options include:");
        System.out.println();
        System.out.println("    -classpath <path>      Load user classes from path");
        System.out.println("    -encoding <name>       Character encoding used for input and output files");
        System.out.println("    -d <directory>         Output all generated files to directory");
        System.out.println("    -o <name>              Output everything in a file named after given name");
        System.out.println("    -clean                 Delete the output directory before generating anything in it");
        System.out.println("    -nogenerate            Do not try to generate C++ source files, only try to parse header files");
        System.out.println("    -nocompile             Do not compile or delete the generated C++ source files");
        System.out.println("    -nodelete              Do not delete generated C++ JNI files after compilation");
        System.out.println("    -header                Generate header file with declarations of callbacks functions");
        System.out.println("    -copylibs              Copy to output directory dependent libraries (link and preload)");
        System.out.println("    -copyresources         Copy to output directory resources listed in properties");
        System.out.println("    -configdir <directory> Also create config files for GraalVM native-image in directory");
        System.out.println("    -jarprefix <prefix>    Also create a JAR file named \"<prefix>-<platform>.jar\"");
        System.out.println("    -properties <resource> Load all platform properties from resource");
        System.out.println("    -propertyfile <file>   Load all platform properties from file");
        System.out.println("    -D<property>=<value>   Set platform property to value");
        System.out.println("    -Xcompiler <option>    Pass option directly to compiler");
        System.out.println();
        System.out.println("and where optional commands include:");
        System.out.println();
        System.out.println("    -clear                 Before doing anything else, delete all files from the cache");
        System.out.println("    -mod <file>            Output a module-info.java file for native JAR where module name is the package of the first class");
        System.out.println("    -exec [args...]        After build, call java command on the first class");
        System.out.println("    -print <property>      Print the given platform property, for example, \"platform.includepath\", and exit");
        System.out.println("                           \"platform.includepath\" has jni.h, jni_md.h, etc, and \"platform.linkpath\", the jvm library");
        System.out.println();
    }

    public static void main(String[] args) throws Exception {
        String strSubstring;
        boolean clearCacheDir = false;
        boolean addedClasses = false;
        Builder builder = new Builder();
        String[] execArgs = null;
        String moduleFile = null;
        String printPath = null;
        int i = 0;
        while (i < args.length) {
            if ("-help".equals(args[i]) || "--help".equals(args[i])) {
                printHelp();
                System.exit(0);
            } else if ("-classpath".equals(args[i]) || "-cp".equals(args[i]) || "-lib".equals(args[i])) {
                i++;
                builder.classPaths(args[i]);
            } else if ("-encoding".equals(args[i])) {
                i++;
                builder.encoding(args[i]);
            } else if ("-d".equals(args[i])) {
                i++;
                builder.outputDirectory(args[i]);
            } else if ("-o".equals(args[i])) {
                i++;
                builder.outputName(args[i]);
            } else if ("-clean".equals(args[i])) {
                builder.clean(true);
            } else if ("-nocpp".equals(args[i]) || "-nogenerate".equals(args[i])) {
                builder.generate(false);
            } else if ("-cpp".equals(args[i]) || "-nocompile".equals(args[i])) {
                builder.compile(false);
            } else if ("-nodelete".equals(args[i])) {
                builder.deleteJniFiles(false);
            } else if ("-header".equals(args[i])) {
                builder.header(true);
            } else if ("-copylibs".equals(args[i])) {
                builder.copyLibs(true);
            } else if ("-copyresources".equals(args[i])) {
                builder.copyResources(true);
            } else if ("-configdir".equals(args[i])) {
                i++;
                builder.configDirectory(args[i]);
            } else if ("-jarprefix".equals(args[i])) {
                i++;
                builder.jarPrefix(args[i]);
            } else if ("-properties".equals(args[i])) {
                i++;
                builder.properties(args[i]);
            } else if ("-propertyfile".equals(args[i])) {
                i++;
                builder.propertyFile(args[i]);
            } else if (args[i].startsWith("-D")) {
                if (args[i].length() > 2) {
                    strSubstring = args[i].substring(2);
                } else {
                    i++;
                    strSubstring = args[i];
                }
                builder.property(strSubstring);
            } else if ("-Xcompiler".equals(args[i])) {
                i++;
                builder.compilerOptions(args[i]);
            } else if ("-clear".equals(args[i])) {
                clearCacheDir = true;
            } else if ("-mod".equals(args[i])) {
                i++;
                moduleFile = args[i];
            } else if ("-exec".equals(args[i])) {
                execArgs = (String[]) Arrays.copyOfRange(args, i + 1, args.length);
                i = args.length;
            } else if ("-print".equals(args[i])) {
                i++;
                printPath = args[i];
            } else if (args[i].startsWith("-")) {
                builder.logger.error("Invalid option \"" + args[i] + "\"");
                printHelp();
                System.exit(1);
            } else {
                String arg = args[i];
                if (arg.endsWith(".java")) {
                    ArrayList<String> command = new ArrayList<>(Arrays.asList("javac", "-cp"));
                    String paths = System.getProperty("java.class.path");
                    for (String path : builder.classScanner.getClassLoader().getPaths()) {
                        paths = paths + File.pathSeparator + path;
                    }
                    command.add(paths);
                    command.add(arg);
                    int exitValue = builder.commandExecutor.executeCommand(command, builder.workingDirectory, builder.environmentVariables);
                    if (exitValue != 0) {
                        throw new RuntimeException("Could not compile " + arg + ": " + exitValue);
                    }
                    arg = arg.replace(File.separatorChar, '.').replace('/', '.').substring(0, arg.length() - 5);
                }
                builder.classesOrPackages(arg);
                addedClasses = true;
            }
            i++;
        }
        if (clearCacheDir) {
            Loader.clearCacheDir();
        }
        if (printPath != null) {
            Collection<Class> classes = builder.classScanner.getClasses();
            ClassProperties p = Loader.loadProperties((Class[]) classes.toArray(new Class[classes.size()]), builder.properties, true);
            builder.includeJavaPaths(p, builder.header);
            for (String s : p.get(printPath)) {
                System.out.println(s);
            }
            System.exit(0);
        } else if (!clearCacheDir && !addedClasses) {
            printHelp();
            System.exit(2);
        }
        File[] outputFiles = builder.build();
        Collection<Class> classes2 = builder.classScanner.getClasses();
        if (moduleFile != null) {
            Class c = classes2.iterator().next();
            String pkg = c.getPackage().getName();
            String s2 = "open module " + pkg + "." + builder.properties.getProperty("platform").replace('-', '.') + " {\n  requires transitive " + pkg + ";\n}\n";
            Path f = Paths.get(moduleFile, new String[0]);
            Path d = f.getParent();
            if (d != null) {
                Files.createDirectories(d, new FileAttribute[0]);
            }
            Files.write(f, s2.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }
        if (outputFiles != null && outputFiles.length > 0 && !classes2.isEmpty() && execArgs != null) {
            Class c2 = classes2.iterator().next();
            ArrayList<String> command2 = new ArrayList<>(Arrays.asList("java", "-cp"));
            String paths2 = System.getProperty("java.class.path");
            for (String path2 : builder.classScanner.getClassLoader().getPaths()) {
                paths2 = paths2 + File.pathSeparator + path2;
            }
            command2.add(paths2);
            command2.add(c2.getCanonicalName());
            command2.addAll(Arrays.asList(execArgs));
            System.exit(builder.commandExecutor.executeCommand(command2, builder.workingDirectory, builder.environmentVariables));
        }
    }
}
