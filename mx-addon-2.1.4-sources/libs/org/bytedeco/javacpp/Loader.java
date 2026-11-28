package org.bytedeco.javacpp;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import okhttp3.HttpUrl;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Loader.class */
@Properties(inherit = {javacpp.class})
public class Loader {
    private static final Logger logger = Logger.create(Loader.class);
    private static final String PLATFORM = Detector.getPlatform();
    private static final boolean WINDOWS = PLATFORM.startsWith("windows");
    private static java.util.Properties platformProperties = null;
    private static final ThreadLocal<Deque<Class<?>>> classStack = new ThreadLocal<Deque<Class<?>>>() { // from class: org.bytedeco.javacpp.Loader.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Deque<Class<?>> initialValue() {
            return new ArrayDeque();
        }
    };
    static File cacheDir = null;
    static File tempDir = null;
    static Map<String, URL[]> foundLibraries = new HashMap();
    static Map<String, String> loadedLibraries = new HashMap();
    static boolean canCreateSymbolicLink;
    static boolean pathsFirst;
    static boolean cacheLibraries;
    static boolean findLibraries;
    static WeakHashMap<Class<? extends Pointer>, HashMap<String, Integer>> memberOffsets;

    static {
        canCreateSymbolicLink = !WINDOWS;
        pathsFirst = false;
        cacheLibraries = true;
        findLibraries = true;
        String s = System.getProperty("org.bytedeco.javacpp.pathsFirst", System.getProperty("org.bytedeco.javacpp.pathsfirst", "false").toLowerCase()).toLowerCase();
        pathsFirst = s.equals("true") || s.equals("t") || s.equals(HttpUrl.FRAGMENT_ENCODE_SET);
        String s2 = System.getProperty("org.bytedeco.javacpp.canCreateSymbolicLink", System.getProperty("org.bytedeco.javacpp.cancreatesymboliclink", WINDOWS ? "false" : "true").toLowerCase()).toLowerCase();
        canCreateSymbolicLink = s2.equals("true") || s2.equals("t") || s2.equals(HttpUrl.FRAGMENT_ENCODE_SET);
        String s3 = System.getProperty("org.bytedeco.javacpp.cacheLibraries", System.getProperty("org.bytedeco.javacpp.cachelibraries", "true").toLowerCase()).toLowerCase();
        cacheLibraries = s3.equals("true") || s3.equals("t") || s3.equals(HttpUrl.FRAGMENT_ENCODE_SET);
        String s4 = System.getProperty("org.bytedeco.javacpp.findLibraries", System.getProperty("org.bytedeco.javacpp.findlibraries", "true").toLowerCase()).toLowerCase();
        findLibraries = s4.equals("true") || s4.equals("t") || s4.equals(HttpUrl.FRAGMENT_ENCODE_SET);
        memberOffsets = new WeakHashMap<>();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Loader$Detector.class */
    public static class Detector {
        public static String getPlatform() {
            String jvmName = System.getProperty("java.vm.name", HttpUrl.FRAGMENT_ENCODE_SET).toLowerCase();
            String osName = System.getProperty("os.name", HttpUrl.FRAGMENT_ENCODE_SET).toLowerCase();
            String osArch = System.getProperty("os.arch", HttpUrl.FRAGMENT_ENCODE_SET).toLowerCase();
            String abiType = System.getProperty("sun.arch.abi", HttpUrl.FRAGMENT_ENCODE_SET).toLowerCase();
            String libPath = System.getProperty("sun.boot.library.path", HttpUrl.FRAGMENT_ENCODE_SET).toLowerCase();
            if (jvmName.startsWith("dalvik") && osName.startsWith("linux")) {
                osName = "android";
            } else if (jvmName.startsWith("robovm") && osName.startsWith("darwin")) {
                osName = "ios";
                osArch = "arm";
            } else if (osName.startsWith("mac os x") || osName.startsWith("darwin")) {
                osName = "macosx";
            } else {
                int spaceIndex = osName.indexOf(32);
                if (spaceIndex > 0) {
                    osName = osName.substring(0, spaceIndex);
                }
            }
            if (osArch.equals("i386") || osArch.equals("i486") || osArch.equals("i586") || osArch.equals("i686")) {
                osArch = "x86";
            } else if (osArch.equals("amd64") || osArch.equals("x86-64") || osArch.equals("x64")) {
                osArch = "x86_64";
            } else if (osArch.startsWith("aarch64") || osArch.startsWith("armv8") || osArch.startsWith("arm64")) {
                osArch = "arm64";
            } else if (osArch.startsWith("arm") && (abiType.equals("gnueabihf") || libPath.contains("jdk-armhf"))) {
                osArch = "armhf";
            } else if (osArch.startsWith("arm")) {
                osArch = "arm";
            }
            return System.getProperty("org.bytedeco.javacpp.platform", osName + "-" + osArch);
        }
    }

    public static String getPlatform() {
        return PLATFORM;
    }

    public static String getCanonicalPath(File file) throws IOException {
        return (WINDOWS && file.exists()) ? file.toPath().toRealPath(new LinkOption[0]).toString() : file.getCanonicalPath();
    }

    public static File getCanonicalFile(File file) throws IOException {
        return (WINDOWS && file.exists()) ? file.toPath().toRealPath(new LinkOption[0]).toFile() : file.getCanonicalFile();
    }

    public static java.util.Properties loadProperties() {
        return loadProperties(false);
    }

    public static java.util.Properties loadProperties(boolean forceReload) {
        String name = getPlatform();
        if (!forceReload && platformProperties != null && name.equals(platformProperties.getProperty("platform"))) {
            return platformProperties;
        }
        java.util.Properties propertiesLoadProperties = loadProperties(name, null);
        platformProperties = propertiesLoadProperties;
        return propertiesLoadProperties;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01ed A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static java.util.Properties loadProperties(String name, String defaults) {
        if (defaults == null) {
            defaults = "generic";
        }
        java.util.Properties p = new java.util.Properties();
        p.put("platform", name);
        p.put("platform.path.separator", File.pathSeparator);
        String s = System.mapLibraryName("/");
        int i = s.indexOf(47);
        p.put("platform.library.prefix", s.substring(0, i));
        p.put("platform.library.suffix", s.substring(i + 1));
        InputStream is = Loader.class.getResourceAsStream("properties/" + name + ".properties");
        try {
            try {
                try {
                    p.load(new InputStreamReader(is));
                } catch (Exception e) {
                    InputStream is2 = Loader.class.getResourceAsStream("properties/" + defaults + ".properties");
                    try {
                        try {
                            p.load(new InputStreamReader(is2));
                        } catch (NoSuchMethodError e2) {
                            p.load(is2);
                        }
                        if (is2 != null) {
                            try {
                                is2.close();
                            } catch (IOException ex) {
                                logger.error("Unable to close resource : " + ex.getMessage());
                                if (is != null) {
                                    try {
                                        is.close();
                                    } catch (IOException ex2) {
                                        logger.error("Unable to close resource : " + ex2.getMessage());
                                    }
                                }
                                for (Map.Entry e3 : System.getProperties().entrySet()) {
                                    if (!(e3.getKey() instanceof String)) {
                                    }
                                }
                                return p;
                            }
                        }
                    } catch (Exception e4) {
                        if (is2 != null) {
                            try {
                                is2.close();
                            } catch (IOException ex3) {
                                logger.error("Unable to close resource : " + ex3.getMessage());
                                if (is != null) {
                                    is.close();
                                }
                                while (r0.hasNext()) {
                                    if (!(e3.getKey() instanceof String)) {
                                    }
                                }
                                return p;
                            }
                        }
                        if (is != null) {
                            is.close();
                        }
                        while (r0.hasNext()) {
                            if (!(e3.getKey() instanceof String)) {
                            }
                        }
                        return p;
                    } catch (Throwable th) {
                        if (is2 != null) {
                            try {
                                is2.close();
                            } catch (IOException ex4) {
                                logger.error("Unable to close resource : " + ex4.getMessage());
                                throw th;
                            }
                        }
                        throw th;
                    }
                    if (is != null) {
                        is.close();
                    }
                }
            } catch (NoSuchMethodError e5) {
                p.load(is);
            }
            if (is != null) {
                try {
                    is.close();
                } catch (IOException ex5) {
                    logger.error("Unable to close resource : " + ex5.getMessage());
                }
            }
            while (r0.hasNext()) {
                if (!(e3.getKey() instanceof String) && (e3.getValue() instanceof String)) {
                    String key = (String) e3.getKey();
                    String value = (String) e3.getValue();
                    if (key != null && value != null && key.startsWith("org.bytedeco.javacpp.platform.")) {
                        p.put(key.substring(key.indexOf("platform.")), value);
                    }
                }
            }
            return p;
        } catch (Throwable th2) {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException ex6) {
                    logger.error("Unable to close resource : " + ex6.getMessage());
                    throw th2;
                }
            }
            throw th2;
        }
    }

    public static boolean checkVersion(String groupId, String artifactId) {
        return checkVersion(groupId, artifactId, "-", true, getCallerClass(2));
    }

    public static boolean checkVersion(String groupId, String artifactId, String separator, boolean logWarnings, Class cls) {
        try {
            String javacppVersion = getVersion();
            String version = getVersion(groupId, artifactId, cls);
            if (version == null) {
                if (logWarnings && isLoadLibraries()) {
                    logger.warn("Version of " + groupId + ":" + artifactId + " could not be found.");
                    return false;
                }
                return false;
            }
            String[] javacppVersions = javacppVersion.split(separator);
            String[] versions = version.split(separator);
            int n = versions.length - (versions[versions.length - 1].equals("SNAPSHOT") ? 2 : 1);
            boolean matches = versions[n].equals(javacppVersions[0]);
            if (!matches && logWarnings && isLoadLibraries()) {
                logger.warn("Versions of org.bytedeco:javacpp:" + javacppVersion + " and " + groupId + ":" + artifactId + ":" + version + " do not match.");
            }
            return matches;
        } catch (Exception ex) {
            if (logWarnings && isLoadLibraries()) {
                logger.warn("Unable to load properties : " + ex.getMessage());
                return false;
            }
            return false;
        }
    }

    public static String getVersion() throws IOException {
        return getVersion("org.bytedeco", "javacpp");
    }

    public static String getVersion(String groupId, String artifactId) throws IOException {
        return getVersion(groupId, artifactId, getCallerClass(2));
    }

    public static String getVersion(String groupId, String artifactId, Class cls) throws IOException {
        java.util.Properties p = new java.util.Properties();
        InputStream is = cls.getClassLoader().getResourceAsStream("META-INF/maven/" + groupId + "/" + artifactId + "/pom.properties");
        try {
            if (is == null) {
                return null;
            }
            try {
                p.load(new InputStreamReader(is));
            } catch (NoSuchMethodError e) {
                p.load(is);
            }
            return p.getProperty("version");
        } finally {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException ex) {
                    logger.error("Unable to close resource : " + ex.getMessage());
                }
            }
        }
    }

    public static Class getEnclosingClass(Class cls) {
        Class cls2;
        Class enclosingClass = cls;
        while (true) {
            cls2 = enclosingClass;
            if (cls2.getEnclosingClass() == null || cls2.isAnnotationPresent(Properties.class)) {
                break;
            }
            if (cls2.isAnnotationPresent(Platform.class)) {
                Platform p = (Platform) cls2.getAnnotation(Platform.class);
                if (p.pragma().length > 0 || p.define().length > 0 || p.exclude().length > 0 || p.include().length > 0 || p.cinclude().length > 0 || p.includepath().length > 0 || p.includeresource().length > 0 || p.compiler().length > 0 || p.linkpath().length > 0 || p.linkresource().length > 0 || p.link().length > 0 || p.frameworkpath().length > 0 || p.framework().length > 0 || p.preloadresource().length > 0 || p.preloadpath().length > 0 || p.preload().length > 0 || p.resourcepath().length > 0 || p.resource().length > 0 || p.library().length() > 0) {
                    break;
                }
            }
            enclosingClass = cls2.getEnclosingClass();
        }
        return cls2;
    }

    public static ClassProperties loadProperties(Class[] cls, java.util.Properties properties, boolean inherit) {
        ClassProperties cp = new ClassProperties(properties);
        if (cls != null) {
            for (Class c : cls) {
                cp.load(c, inherit);
            }
        }
        return cp;
    }

    public static ClassProperties loadProperties(Class cls, java.util.Properties properties, boolean inherit) {
        ClassProperties cp = new ClassProperties(properties);
        if (cls != null) {
            cp.load(cls, inherit);
        }
        return cp;
    }

    public static Class getCallerClass(int i) {
        Class[] classContext = null;
        try {
            classContext = new SecurityManager() { // from class: org.bytedeco.javacpp.Loader.2
                @Override // java.lang.SecurityManager
                public Class[] getClassContext() {
                    return super.getClassContext();
                }
            }.getClassContext();
        } catch (NoSuchMethodError | SecurityException e) {
            logger.warn("Could not create an instance of SecurityManager: " + e.getMessage());
        }
        if (classContext != null) {
            for (int j = 0; j < classContext.length; j++) {
                if (classContext[j] == Loader.class) {
                    return classContext[i + j];
                }
            }
            return null;
        }
        try {
            StackTraceElement[] classNames = Thread.currentThread().getStackTrace();
            for (int j2 = 0; j2 < classNames.length; j2++) {
                if (Class.forName(classNames[j2].getClassName()) == Loader.class) {
                    return Class.forName(classNames[i + j2].getClassName());
                }
            }
            return null;
        } catch (ClassNotFoundException e2) {
            logger.error("No definition for the class found : " + e2.getMessage());
            return null;
        }
    }

    public static File cacheResource(String name) throws IOException {
        Class cls = getCallerClass(2);
        return cacheResource(cls, name);
    }

    public static File cacheResource(Class cls, String name) throws IOException {
        URL u = findResource(cls, name);
        if (u != null) {
            return cacheResource(u);
        }
        return null;
    }

    public static File[] cacheResources(String name) throws IOException {
        Class cls = getCallerClass(2);
        return cacheResources(cls, name);
    }

    public static File[] cacheResources(Class cls, String name) throws IOException {
        URL[] urls = findResources(cls, name);
        File[] files = new File[urls.length];
        for (int i = 0; i < urls.length; i++) {
            files[i] = cacheResource(urls[i]);
        }
        return files;
    }

    public static File cacheResource(URL resourceURL) throws IOException {
        return cacheResource(resourceURL, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:225:0x0678  */
    /* JADX WARN: Code duplicated, block: B:229:0x0688 A[Catch: all -> 0x0741, all -> 0x0760, TryCatch #1 {all -> 0x0741, blocks: (B:227:0x067f, B:229:0x0688, B:230:0x06a7, B:232:0x06c4, B:234:0x06cf, B:236:0x06da, B:238:0x06e0, B:240:0x06f0, B:242:0x06f9, B:243:0x0712), top: B:269:0x067f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x06c4 A[Catch: all -> 0x0741, all -> 0x0760, TryCatch #1 {all -> 0x0741, blocks: (B:227:0x067f, B:229:0x0688, B:230:0x06a7, B:232:0x06c4, B:234:0x06cf, B:236:0x06da, B:238:0x06e0, B:240:0x06f0, B:242:0x06f9, B:243:0x0712), top: B:269:0x067f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x06f0 A[Catch: all -> 0x0741, all -> 0x0760, TryCatch #1 {all -> 0x0741, blocks: (B:227:0x067f, B:229:0x0688, B:230:0x06a7, B:232:0x06c4, B:234:0x06cf, B:236:0x06da, B:238:0x06e0, B:240:0x06f0, B:242:0x06f9, B:243:0x0712), top: B:269:0x067f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x06f9 A[Catch: all -> 0x0741, all -> 0x0760, TryCatch #1 {all -> 0x0741, blocks: (B:227:0x067f, B:229:0x0688, B:230:0x06a7, B:232:0x06c4, B:234:0x06cf, B:236:0x06da, B:238:0x06e0, B:240:0x06f0, B:242:0x06f9, B:243:0x0712), top: B:269:0x067f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x072f A[Catch: all -> 0x0760, TryCatch #0 {, blocks: (B:227:0x067f, B:229:0x0688, B:230:0x06a7, B:232:0x06c4, B:234:0x06cf, B:236:0x06da, B:238:0x06e0, B:246:0x072f, B:249:0x0739, B:260:0x075c, B:240:0x06f0, B:242:0x06f9, B:243:0x0712, B:253:0x0748, B:256:0x0752, B:258:0x0759), top: B:269:0x067f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0739 A[Catch: all -> 0x0760, TryCatch #0 {, blocks: (B:227:0x067f, B:229:0x0688, B:230:0x06a7, B:232:0x06c4, B:234:0x06cf, B:236:0x06da, B:238:0x06e0, B:246:0x072f, B:249:0x0739, B:260:0x075c, B:240:0x06f0, B:242:0x06f9, B:243:0x0712, B:253:0x0748, B:256:0x0752, B:258:0x0759), top: B:269:0x067f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x067f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static File cacheResource(URL resourceURL, String target) throws IOException {
        File urlFile;
        String[] splitURL = resourceURL.toString().split("#");
        try {
            resourceURL = new URL(splitURL[0]);
            urlFile = new File(new URI(splitURL[0]));
        } catch (IllegalArgumentException | URISyntaxException e) {
            urlFile = new File(resourceURL.getPath());
        }
        String name = urlFile.getName();
        boolean reference = false;
        long size = 0;
        long timestamp = 0;
        File cacheDir2 = getCacheDir();
        File cacheSubdir = cacheDir2;
        String s = System.getProperty("org.bytedeco.javacpp.cachedir.nosubdir", "false").toLowerCase();
        boolean noSubdir = s.equals("true") || s.equals("t") || s.equals(HttpUrl.FRAGMENT_ENCODE_SET);
        URLConnection urlConnection = resourceURL.openConnection();
        if (urlConnection instanceof JarURLConnection) {
            JarFile jarFile = ((JarURLConnection) urlConnection).getJarFile();
            JarEntry jarEntry = ((JarURLConnection) urlConnection).getJarEntry();
            File jarFileFile = new File(jarFile.getName());
            File jarEntryFile = new File(jarEntry.getName());
            size = jarEntry.getSize();
            timestamp = jarEntry.getTime();
            if (!noSubdir) {
                String subdirName = jarFileFile.getName();
                String parentName = jarEntryFile.getParent();
                if (parentName != null) {
                    subdirName = subdirName + File.separator + parentName;
                }
                cacheSubdir = new File(cacheSubdir, subdirName);
            }
        } else if (urlConnection instanceof HttpURLConnection) {
            size = urlConnection.getContentLength();
            timestamp = urlConnection.getLastModified();
            if (!noSubdir) {
                String path = resourceURL.getHost() + resourceURL.getPath();
                cacheSubdir = new File(cacheSubdir, path.substring(0, path.lastIndexOf(47) + 1));
            }
        } else if (resourceURL.getProtocol().equals("jrt")) {
            String p = resourceURL.getPath();
            try {
                Path path2 = Paths.get(new URI("jrt", p, null));
                try {
                    size = Files.size(path2);
                } catch (NoSuchFileException e2) {
                    path2 = Paths.get(new URI("jrt", "/modules" + p, null));
                    size = Files.size(path2);
                }
                timestamp = Files.getLastModifiedTime(path2, new LinkOption[0]).toMillis();
            } catch (URISyntaxException e3) {
                size = 0;
                timestamp = 0;
            }
            if (!noSubdir) {
                cacheSubdir = new File(cacheSubdir, urlFile.getParentFile().getName());
            }
        } else {
            if (urlFile.exists()) {
                size = urlFile.length();
                timestamp = urlFile.lastModified();
            } else if (urlConnection != null) {
                size = urlConnection.getContentLengthLong();
                timestamp = urlConnection.getLastModified();
            }
            if (!noSubdir) {
                cacheSubdir = new File(cacheSubdir, urlFile.getParentFile().getName());
            }
        }
        if (splitURL.length > 1 && splitURL[1] != null && splitURL[1].length() > 0) {
            String newName = splitURL[1];
            reference = newName.equals(name);
            name = newName;
        }
        File file = new File(cacheSubdir, name);
        File lockFile = new File(cacheDir2, ".lock");
        FileChannel lockChannel = null;
        FileLock lock = null;
        if (canCreateSymbolicLink && target != null && target.length() > 0) {
            synchronized (Runtime.getRuntime()) {
                try {
                    try {
                        Path path3 = file.toPath();
                        Path targetPath = Paths.get(target, new String[0]).normalize();
                        if ((!file.exists() || !Files.isSymbolicLink(path3) || !Files.readSymbolicLink(path3).equals(targetPath)) && targetPath.isAbsolute() && !targetPath.equals(path3) && !targetPath.toRealPath(new LinkOption[0]).equals(path3)) {
                            if (logger.isDebugEnabled()) {
                                logger.debug("Locking " + cacheDir2 + " to create symbolic link");
                            }
                            lockChannel = new FileOutputStream(lockFile).getChannel();
                            lock = lockChannel.lock();
                            if ((!file.exists() || !Files.isSymbolicLink(path3) || !Files.readSymbolicLink(path3).equals(targetPath)) && targetPath.isAbsolute() && !targetPath.equals(path3) && !targetPath.toRealPath(new LinkOption[0]).equals(path3)) {
                                if (logger.isDebugEnabled()) {
                                    logger.debug("Creating symbolic link " + path3 + " to " + targetPath);
                                }
                                try {
                                    file.getParentFile().mkdirs();
                                    Files.createSymbolicLink(path3, targetPath, new FileAttribute[0]);
                                } catch (FileAlreadyExistsException e4) {
                                    file.delete();
                                    Files.createSymbolicLink(path3, targetPath, new FileAttribute[0]);
                                }
                            }
                        }
                        if (lock != null) {
                            lock.release();
                        }
                        if (lockChannel != null) {
                            lockChannel.close();
                        }
                    } catch (IOException | RuntimeException e5) {
                        canCreateSymbolicLink = false;
                        if (logger.isDebugEnabled()) {
                            logger.debug("Failed to create symbolic link " + file + ": " + e5);
                        }
                        if (lock != null) {
                            lock.release();
                        }
                        if (lockChannel != null) {
                            lockChannel.close();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        lock.release();
                    }
                    if (0 != 0) {
                        lockChannel.close();
                    }
                    throw th;
                }
            }
        } else {
            if (canCreateSymbolicLink && urlFile.exists() && reference) {
                synchronized (Runtime.getRuntime()) {
                    try {
                        try {
                            Path path4 = file.toPath();
                            Path urlPath = urlFile.toPath().normalize();
                            if ((!file.exists() || !Files.isSymbolicLink(path4) || !Files.readSymbolicLink(path4).equals(urlPath)) && urlPath.isAbsolute() && !urlPath.equals(path4) && !urlPath.toRealPath(new LinkOption[0]).equals(path4)) {
                                if (logger.isDebugEnabled()) {
                                    logger.debug("Locking " + cacheDir2 + " to create symbolic link");
                                }
                                lockChannel = new FileOutputStream(lockFile).getChannel();
                                lock = lockChannel.lock();
                                if ((!file.exists() || !Files.isSymbolicLink(path4) || !Files.readSymbolicLink(path4).equals(urlPath)) && urlPath.isAbsolute() && !urlPath.equals(path4) && !urlPath.toRealPath(new LinkOption[0]).equals(path4)) {
                                    if (logger.isDebugEnabled()) {
                                        logger.debug("Creating symbolic link " + path4 + " to " + urlPath);
                                    }
                                    try {
                                        file.getParentFile().mkdirs();
                                        Files.createSymbolicLink(path4, urlPath, new FileAttribute[0]);
                                    } catch (FileAlreadyExistsException e6) {
                                        file.delete();
                                        Files.createSymbolicLink(path4, urlPath, new FileAttribute[0]);
                                    }
                                }
                            }
                            if (lock != null) {
                                lock.release();
                            }
                            if (lockChannel != null) {
                                lockChannel.close();
                            }
                        } catch (IOException | RuntimeException e7) {
                            canCreateSymbolicLink = false;
                            if (logger.isDebugEnabled()) {
                                logger.debug("Could not create symbolic link " + file + ": " + e7);
                            }
                            if (lock != null) {
                                lock.release();
                            }
                            if (lockChannel != null) {
                                lockChannel.close();
                            }
                            if (file.exists()) {
                                synchronized (Runtime.getRuntime()) {
                                    try {
                                        if (logger.isDebugEnabled()) {
                                            logger.debug("Locking " + cacheDir2 + " before extracting");
                                        }
                                        lockChannel = new FileOutputStream(lockFile).getChannel();
                                        lock = lockChannel.lock();
                                        if (file.exists()) {
                                            if (logger.isDebugEnabled()) {
                                                logger.debug("Extracting " + resourceURL);
                                            }
                                            file.delete();
                                            extractResource(resourceURL, file, (String) null, (String) null, true);
                                            file.setLastModified(timestamp);
                                        } else {
                                            if (logger.isDebugEnabled()) {
                                                logger.debug("Extracting " + resourceURL);
                                            }
                                            file.delete();
                                            extractResource(resourceURL, file, (String) null, (String) null, true);
                                            file.setLastModified(timestamp);
                                        }
                                        if (lock != null) {
                                            lock.release();
                                        }
                                        if (lockChannel != null) {
                                            lockChannel.close();
                                        }
                                    } catch (Throwable th2) {
                                        if (lock != null) {
                                            lock.release();
                                        }
                                        if (lockChannel != null) {
                                            lockChannel.close();
                                        }
                                        throw th2;
                                    }
                                }
                            } else {
                                synchronized (Runtime.getRuntime()) {
                                    if (logger.isDebugEnabled()) {
                                        logger.debug("Locking " + cacheDir2 + " before extracting");
                                    }
                                    lockChannel = new FileOutputStream(lockFile).getChannel();
                                    lock = lockChannel.lock();
                                    if (file.exists()) {
                                        if (logger.isDebugEnabled()) {
                                            logger.debug("Extracting " + resourceURL);
                                        }
                                        file.delete();
                                        extractResource(resourceURL, file, (String) null, (String) null, true);
                                        file.setLastModified(timestamp);
                                    } else {
                                        if (logger.isDebugEnabled()) {
                                            logger.debug("Extracting " + resourceURL);
                                        }
                                        file.delete();
                                        extractResource(resourceURL, file, (String) null, (String) null, true);
                                        file.setLastModified(timestamp);
                                    }
                                    if (lock != null) {
                                        lock.release();
                                    }
                                    if (lockChannel != null) {
                                        lockChannel.close();
                                    }
                                }
                            }
                            return file;
                        }
                    } catch (Throwable th3) {
                        if (lock != null) {
                            lock.release();
                        }
                        if (lockChannel != null) {
                            lockChannel.close();
                        }
                        throw th3;
                    }
                }
                return file;
            }
            if (file.exists() || file.length() != size || file.lastModified() != timestamp || (canCreateSymbolicLink && !cacheSubdir.equals(getCanonicalFile(file).getParentFile()))) {
                synchronized (Runtime.getRuntime()) {
                    if (logger.isDebugEnabled()) {
                        logger.debug("Locking " + cacheDir2 + " before extracting");
                    }
                    lockChannel = new FileOutputStream(lockFile).getChannel();
                    lock = lockChannel.lock();
                    if (file.exists() || file.length() != size || file.lastModified() != timestamp || (canCreateSymbolicLink && !cacheSubdir.equals(getCanonicalFile(file).getParentFile()))) {
                        if (logger.isDebugEnabled()) {
                            logger.debug("Extracting " + resourceURL);
                        }
                        file.delete();
                        extractResource(resourceURL, file, (String) null, (String) null, true);
                        file.setLastModified(timestamp);
                    }
                    if (lock != null) {
                        lock.release();
                    }
                    if (lockChannel != null) {
                        lockChannel.close();
                    }
                }
            }
        }
        return file;
    }

    public static File extractResource(String name, File directory, String prefix, String suffix) throws IOException {
        Class cls = getCallerClass(2);
        return extractResource(cls, name, directory, prefix, suffix);
    }

    public static File extractResource(Class cls, String name, File directory, String prefix, String suffix) throws IOException {
        URL u = findResource(cls, name);
        if (u != null) {
            return extractResource(u, directory, prefix, suffix);
        }
        return null;
    }

    public static File[] extractResources(String name, File directory, String prefix, String suffix) throws IOException {
        Class cls = getCallerClass(2);
        return extractResources(cls, name, directory, prefix, suffix);
    }

    public static File[] extractResources(Class cls, String name, File directory, String prefix, String suffix) throws IOException {
        URL[] urls = findResources(cls, name);
        File[] files = new File[urls.length];
        for (int i = 0; i < urls.length; i++) {
            files[i] = extractResource(urls[i], directory, prefix, suffix);
        }
        return files;
    }

    public static File extractResource(URL resourceURL, File directoryOrFile, String prefix, String suffix) throws IOException {
        return extractResource(resourceURL, directoryOrFile, prefix, suffix, false);
    }

    public static File extractResource(URL resourceURL, File directoryOrFile, String prefix, String suffix, boolean cacheDirectory) throws IOException {
        File directory;
        URLConnection urlConnection = resourceURL != null ? resourceURL.openConnection() : null;
        if (urlConnection instanceof JarURLConnection) {
            JarFile jarFile = ((JarURLConnection) urlConnection).getJarFile();
            JarEntry jarEntry = ((JarURLConnection) urlConnection).getJarEntry();
            jarFile.getName();
            String jarEntryName = jarEntry.getName();
            if (!jarEntryName.endsWith("/")) {
                jarEntryName = jarEntryName + "/";
            }
            if (jarEntry.isDirectory() || jarFile.getJarEntry(jarEntryName) != null) {
                Enumeration<JarEntry> entries = jarFile.entries();
                while (entries.hasMoreElements()) {
                    JarEntry entry = entries.nextElement();
                    String entryName = entry.getName();
                    long entrySize = entry.getSize();
                    long entryTimestamp = entry.getTime();
                    if (entryName.startsWith(jarEntryName)) {
                        File file = new File(directoryOrFile, entryName.substring(jarEntryName.length()));
                        if (entry.isDirectory()) {
                            file.mkdirs();
                        } else if (!cacheDirectory || !file.exists() || file.length() != entrySize || file.lastModified() != entryTimestamp || (canCreateSymbolicLink && !file.equals(getCanonicalFile(file)))) {
                            file.delete();
                            String s = resourceURL.toString();
                            URL u = new URL(s.substring(0, s.lastIndexOf("!/") + 2) + entryName);
                            file = extractResource(u, file, prefix, suffix);
                        }
                        file.setLastModified(entryTimestamp);
                    }
                }
                return directoryOrFile;
            }
        }
        InputStream is = urlConnection != null ? urlConnection.getInputStream() : null;
        OutputStream os = null;
        if (is == null) {
            return null;
        }
        File file2 = null;
        boolean fileExisted = false;
        try {
            try {
                if (prefix == null && suffix == null) {
                    if (directoryOrFile == null) {
                        directoryOrFile = new File(System.getProperty("java.io.tmpdir"));
                    }
                    if (directoryOrFile.isDirectory()) {
                        directory = directoryOrFile;
                        try {
                            file2 = new File(directoryOrFile, new File(new URI(resourceURL.toString().split("#")[0])).getName());
                        } catch (IllegalArgumentException | URISyntaxException e) {
                            file2 = new File(directoryOrFile, new File(resourceURL.getPath()).getName());
                        }
                    } else {
                        directory = directoryOrFile.getParentFile();
                        file2 = directoryOrFile;
                    }
                    if (directory != null) {
                        directory.mkdirs();
                    }
                    fileExisted = file2.exists();
                } else {
                    file2 = File.createTempFile(prefix, suffix, directoryOrFile);
                }
                file2.delete();
                os = new FileOutputStream(file2);
                byte[] buffer = new byte[65536];
                while (true) {
                    int length = is.read(buffer);
                    if (length == -1) {
                        break;
                    }
                    os.write(buffer, 0, length);
                }
                is.close();
                if (os != null) {
                    os.close();
                }
                return file2;
            } catch (IOException e2) {
                if (file2 != null && !fileExisted) {
                    file2.delete();
                }
                throw e2;
            }
        } catch (Throwable th) {
            is.close();
            if (os != null) {
                os.close();
            }
            throw th;
        }
    }

    public static URL findResource(Class cls, String name) throws IOException {
        URL[] url = findResources(cls, name, 1);
        if (url.length > 0) {
            return url[0];
        }
        return null;
    }

    public static URL[] findResources(Class cls, String name) throws IOException {
        return findResources(cls, name, -1);
    }

    public static URL[] findResources(Class cls, String name, int maxLength) throws IOException {
        String strSubstring;
        if (maxLength == 0) {
            return new URL[0];
        }
        while (name.contains("//")) {
            name = name.replace("//", "/");
        }
        URL url = cls.getResource(name);
        if (url != null && maxLength == 1) {
            return new URL[]{url};
        }
        String path = HttpUrl.FRAGMENT_ENCODE_SET;
        if (!name.startsWith("/")) {
            String s = cls.getName().replace('.', '/');
            int n = s.lastIndexOf(47);
            if (n >= 0) {
                path = s.substring(0, n + 1);
            }
        } else {
            name = name.substring(1);
        }
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        Enumeration<URL> urls = classLoader.getResources(path + name);
        ArrayList<URL> array = new ArrayList<>();
        if (url != null) {
            array.add(url);
        }
        while (url == null && !urls.hasMoreElements() && path.length() > 0) {
            int n2 = path.lastIndexOf(47, path.length() - 2);
            if (n2 >= 0) {
                strSubstring = path.substring(0, n2 + 1);
            } else {
                strSubstring = HttpUrl.FRAGMENT_ENCODE_SET;
            }
            path = strSubstring;
            urls = classLoader.getResources(path + name);
        }
        while (urls.hasMoreElements() && (maxLength < 0 || array.size() < maxLength)) {
            URL url2 = urls.nextElement();
            if (!array.contains(url2)) {
                array.add(url2);
            }
        }
        return (URL[]) array.toArray(new URL[array.size()]);
    }

    public static void deleteDirectory(File directory) throws IOException {
        Files.walkFileTree(directory.toPath(), new SimpleFileVisitor<Path>() { // from class: org.bytedeco.javacpp.Loader.3
            @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
            public FileVisitResult postVisitDirectory(Path dir, IOException e) throws IOException {
                if (e != null) {
                    throw e;
                }
                Files.delete(dir);
                return FileVisitResult.CONTINUE;
            }

            @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Files.delete(file);
                return FileVisitResult.CONTINUE;
            }
        });
    }

    public static void clearCacheDir() throws IOException {
        logger.info("Deleting " + getCacheDir());
        deleteDirectory(getCacheDir());
    }

    public static File getCacheDir() throws IOException {
        if (cacheDir == null) {
            String[] dirNames = {System.getProperty("org.bytedeco.javacpp.cachedir"), System.getProperty("org.bytedeco.javacpp.cacheDir"), System.getProperty("user.home") + "/.javacpp/cache/", System.getProperty("java.io.tmpdir") + "/.javacpp-" + System.getProperty("user.name") + "/cache/"};
            for (String dirName : dirNames) {
                if (dirName != null) {
                    File f = new File(dirName);
                    try {
                        if ((f.exists() || f.mkdirs()) && f.canRead() && f.canWrite() && f.canExecute()) {
                            cacheDir = getCanonicalFile(f);
                            break;
                        }
                    } catch (SecurityException e) {
                        logger.warn("Could not access " + f + ": " + e.getMessage());
                    }
                }
            }
        }
        if (cacheDir == null) {
            throw new IOException("Could not create the cache: Set the \"org.bytedeco.javacpp.cachedir\" system property.");
        }
        return cacheDir;
    }

    public static File getTempDir() {
        if (tempDir == null) {
            File tmpdir = new File(System.getProperty("java.io.tmpdir"));
            for (int i = 0; i < 1000; i++) {
                File f = new File(tmpdir, "javacpp" + System.nanoTime());
                if (f.mkdir()) {
                    tempDir = f;
                    tempDir.deleteOnExit();
                    break;
                }
            }
        }
        return tempDir;
    }

    public static synchronized Map<String, String> getLoadedLibraries() {
        return new HashMap(loadedLibraries);
    }

    public static boolean isLoadLibraries() {
        String s = System.getProperty("org.bytedeco.javacpp.loadLibraries", System.getProperty("org.bytedeco.javacpp.loadlibraries", "true").toLowerCase()).toLowerCase();
        return s.equals("true") || s.equals("t") || s.equals(HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public static boolean checkPlatform(Class<?> cls, java.util.Properties properties) {
        return checkPlatform(cls, properties, false);
    }

    public static boolean checkPlatform(Class<?> cls, java.util.Properties properties, boolean acceptAllExtensions) {
        Class<?> enclosingClass = getEnclosingClass(cls);
        while (!cls.isAnnotationPresent(Properties.class) && !cls.isAnnotationPresent(Platform.class) && cls.getSuperclass() != null) {
            if (enclosingClass != null && cls.getSuperclass() == Object.class) {
                cls = enclosingClass;
                enclosingClass = null;
            } else {
                cls = cls.getSuperclass();
            }
        }
        Properties classProperties = (Properties) cls.getAnnotation(Properties.class);
        Platform classPlatform = (Platform) cls.getAnnotation(Platform.class);
        boolean supported = classProperties == null && classPlatform == null;
        if (classProperties != null) {
            Class[] classes = classProperties.inherit();
            String[] defaultNames = classProperties.names();
            Deque<Class> queue = new ArrayDeque<>(Arrays.asList(classes));
            while (queue.size() > 0 && (defaultNames == null || defaultNames.length == 0)) {
                Class<?> c = queue.removeFirst();
                Properties p = (Properties) c.getAnnotation(Properties.class);
                if (p != null) {
                    defaultNames = p.names();
                    queue.addAll(Arrays.asList(p.inherit()));
                }
            }
            Platform[] platforms = classProperties.value();
            if (platforms == null || platforms.length <= 0) {
                if (classes != null && classes.length > 0) {
                    for (Class c2 : classes) {
                        if (checkPlatform(c2, properties, acceptAllExtensions)) {
                            supported = true;
                            break;
                        }
                    }
                }
            } else {
                for (Platform platform : platforms) {
                    if (checkPlatform(platform, properties, acceptAllExtensions, defaultNames)) {
                        supported = true;
                        break;
                    }
                }
            }
        }
        if (classPlatform != null) {
            supported = checkPlatform((Platform) cls.getAnnotation(Platform.class), properties, acceptAllExtensions, new String[0]);
        }
        return supported;
    }

    public static boolean checkPlatform(Platform platform, java.util.Properties properties) {
        return checkPlatform(platform, properties, false, new String[0]);
    }

    public static boolean checkPlatform(Platform platform, java.util.Properties properties, boolean acceptAllExtensions, String... defaultNames) {
        if (platform == null) {
            return true;
        }
        if (defaultNames == null) {
            defaultNames = new String[0];
        }
        String platform2 = properties.getProperty("platform");
        String platformExtension = properties.getProperty("platform.extension");
        String[][] names = new String[3][];
        names[0] = platform.value().length > 0 ? platform.value() : defaultNames;
        names[1] = platform.not();
        names[2] = platform.pattern();
        boolean[] matches = new boolean[3];
        matches[0] = false;
        matches[1] = false;
        matches[2] = false;
        for (int i = 0; i < names.length; i++) {
            for (String s : names[i]) {
                if ((i < 2 && platform2.startsWith(s)) || (s.length() > 0 && platform2.matches(s))) {
                    matches[i] = true;
                    break;
                }
            }
        }
        if (names[0].length != 0 && !matches[0]) {
            return false;
        }
        if (names[1].length != 0 && matches[1]) {
            return false;
        }
        if (names[2].length == 0 || matches[2]) {
            boolean match = platform.extension().length == 0 || acceptAllExtensions;
            for (String s2 : platform.extension()) {
                if (platformExtension != null && platformExtension.length() > 0 && platformExtension.endsWith(s2)) {
                    match = true;
                    break;
                }
            }
            return match;
        }
        return false;
    }

    public static String[] load(Class... classes) {
        return load(classes, true);
    }

    public static String[] load(Class[] classes, boolean logMessages) {
        String[] filenames = new String[classes.length];
        java.util.Properties properties = loadProperties();
        for (int i = 0; i < classes.length; i++) {
            Class c = classes[i];
            if (getEnclosingClass(c) == c) {
                ClassProperties libProperties = loadProperties(c, properties, false);
                if (libProperties.isLoaded()) {
                    ClassProperties libProperties2 = loadProperties(c, properties, true);
                    if (!libProperties2.isLoaded()) {
                        if (logMessages) {
                            logger.warn("Could not load platform properties for " + c);
                        }
                    } else {
                        if (logMessages) {
                            try {
                                logger.info("Loading " + c);
                            } catch (NoClassDefFoundError | UnsatisfiedLinkError e) {
                                if (logMessages) {
                                    logger.warn("Could not load " + c + ": " + e);
                                }
                            }
                        }
                        filenames[i] = load(c);
                    }
                }
            }
        }
        return filenames;
    }

    public static String load() {
        return load(getCallerClass(2), loadProperties(), pathsFirst);
    }

    public static String load(boolean pathsFirst2) {
        Class cls = getCallerClass(2);
        return load(cls, loadProperties(), pathsFirst2);
    }

    public static String load(Class cls) {
        return load(cls, loadProperties(), pathsFirst);
    }

    public static String load(Class cls, String executable) {
        return load(cls, loadProperties(), pathsFirst, executable);
    }

    public static String load(Class cls, java.util.Properties properties, boolean pathsFirst2) {
        return load(cls, properties, pathsFirst2, null);
    }

    public static String load(Class cls, java.util.Properties properties, boolean pathsFirst2, String executable) {
        if (!isLoadLibraries() || cls == null) {
            return null;
        }
        if (!checkPlatform(cls, properties, properties.getProperty("platform.extension") == null)) {
            throw new UnsatisfiedLinkError("Platform \"" + properties.getProperty("platform") + "\" not supported by " + cls);
        }
        Class cls2 = getEnclosingClass(cls);
        ClassProperties p = loadProperties(cls2, properties, true);
        List<String> targets = p.get("global");
        if (targets.isEmpty()) {
            if (p.getInheritedClasses() != null) {
                for (Class c : p.getInheritedClasses()) {
                    targets.add(c.getName());
                }
            }
            targets.add(cls2.getName());
        }
        if (!targets.contains(cls.getName())) {
            targets.add(cls.getName());
        }
        for (String s : targets) {
            try {
                if (logger.isDebugEnabled()) {
                    logger.debug("Loading class " + s);
                }
                Class.forName(s, true, cls2.getClassLoader());
            } catch (ClassNotFoundException ex) {
                if (logger.isDebugEnabled()) {
                    logger.debug("Failed to load class " + s + ": " + ex);
                }
                Error e = new NoClassDefFoundError(ex.toString());
                e.initCause(ex);
                throw e;
            }
        }
        String cacheDir2 = null;
        try {
            cacheDir2 = (cacheLibraries && findLibraries) ? getCacheDir().toString() : null;
        } catch (IOException e2) {
        }
        List<String> preloads = new ArrayList<>();
        List<String> preloaded = new ArrayList<>();
        List<String> preloadGlobals = new ArrayList<>();
        preloads.addAll(p.get("platform.preload"));
        preloads.addAll(p.get("platform.link"));
        UnsatisfiedLinkError preloadError = null;
        for (String preload : preloads) {
            try {
                boolean loadGlobally = false;
                if (preload.endsWith("!")) {
                    loadGlobally = true;
                    preload = preload.substring(0, preload.length() - 1);
                }
                URL[] urls = foundLibraries.get(preload);
                if (urls == null && findLibraries) {
                    URL[] urlArrFindLibrary = findLibrary(cls2, p, preload, pathsFirst2);
                    urls = urlArrFindLibrary;
                    foundLibraries.put(preload, urlArrFindLibrary);
                }
                String filename = null;
                if (urls == null || urls.length > 0) {
                    filename = loadLibrary(cls2, urls, preload, (String[]) preloaded.toArray(new String[preloaded.size()]));
                }
                if (filename != null && new File(filename).exists()) {
                    preloaded.add(filename);
                    if (loadGlobally) {
                        preloadGlobals.add(filename);
                    }
                }
                if (cacheDir2 != null && filename != null && filename.startsWith(cacheDir2)) {
                    createLibraryLink(filename, p, preload, new String[0]);
                }
            } catch (UnsatisfiedLinkError e3) {
                preloadError = e3;
            }
        }
        List<String> executables = p.get("platform.executable");
        LinkedHashMap<String, String> executablePaths = new LinkedHashMap<>();
        if (executables.size() == 0 && executable != null) {
            throw new IllegalArgumentException("executable specified for class which does not have any executables");
        }
        if (executables.size() > 0) {
            String platform = p.getProperty("platform");
            String[] extensions = (String[]) p.get("platform.extension").toArray(new String[0]);
            String prefix = p.getProperty("platform.executable.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
            String suffix = p.getProperty("platform.executable.suffix", HttpUrl.FRAGMENT_ENCODE_SET);
            String filename2 = prefix + executables.get(0) + suffix;
            String libraryPath = p.getProperty("platform.library.path", HttpUrl.FRAGMENT_ENCODE_SET);
            try {
                if (libraryPath.length() > 0) {
                    Iterator<String> it = preloads.iterator();
                    while (it.hasNext()) {
                        for (URL url : findLibrary(cls2, p, it.next(), true)) {
                            File f = cacheResource(url);
                            if (f != null) {
                                f.setExecutable(true);
                                break;
                            }
                        }
                    }
                }
                for (String e4 : executables) {
                    String[] split = e4.split("#");
                    filename2 = prefix + split[0] + suffix;
                    String filename3 = split.length > 1 ? prefix + split[1] + suffix : null;
                    int i = extensions.length - 1;
                    while (i >= -1) {
                        String extension = i >= 0 ? extensions[i] : HttpUrl.FRAGMENT_ENCODE_SET;
                        String subdir = libraryPath.length() > 0 ? "/" + libraryPath : platform + (extension == null ? HttpUrl.FRAGMENT_ENCODE_SET : extension);
                        URL u = findResource(cls2, subdir + "/" + filename2);
                        if (u != null) {
                            if (filename3 != null) {
                                u = new URL(u + "#" + filename3);
                                if (!u.toString().contains("#")) {
                                    Field f2 = URL.class.getDeclaredField("ref");
                                    f2.setAccessible(true);
                                    f2.set(u, filename3);
                                }
                            }
                            File f3 = cacheResource(u);
                            if (f3 != null) {
                                f3.setExecutable(true);
                                executablePaths.put(e4, f3.getAbsolutePath());
                                break;
                            }
                        }
                        i--;
                    }
                }
            } catch (IOException | IllegalAccessException | NoSuchFieldException e5) {
                logger.error("Could not extract executable " + filename2 + ": " + e5);
            }
            if (executable != null) {
                return executablePaths.get(executable);
            }
            if (executablePaths.size() > 0) {
                return executablePaths.values().iterator().next();
            }
            return null;
        }
        int librarySuffix = -1;
        while (true) {
            try {
                String library = p.getProperty("platform.library");
                if (librarySuffix >= 0) {
                    library = library + "#" + library + librarySuffix;
                }
                URL[] urls2 = foundLibraries.get(library);
                if (urls2 == null && findLibraries) {
                    URL[] urlArrFindLibrary2 = findLibrary(cls2, p, library, pathsFirst2);
                    urls2 = urlArrFindLibrary2;
                    foundLibraries.put(library, urlArrFindLibrary2);
                }
                String filename4 = null;
                if (urls2 == null || urls2.length > 0) {
                    filename4 = loadLibrary(cls2, urls2, library, (String[]) preloaded.toArray(new String[preloaded.size()]));
                }
                if (cacheDir2 != null && filename4 != null && filename4.startsWith(cacheDir2)) {
                    createLibraryLink(filename4, p, library, new String[0]);
                }
                for (String preloadGlobal : preloadGlobals) {
                    loadGlobal(preloadGlobal);
                }
                return filename4;
            } catch (UnsatisfiedLinkError e6) {
                Throwable cause = e6;
                while (true) {
                    Throwable t = cause;
                    if (t != null) {
                        if (!(t instanceof UnsatisfiedLinkError) || !t.getMessage().contains("already loaded in another classloader")) {
                            cause = t.getCause() != t ? t.getCause() : null;
                        }
                    } else {
                        if (preloadError != null && e6.getCause() == null) {
                            e6.initCause(preloadError);
                        }
                        if (!checkPlatform(cls2, properties, false)) {
                            return null;
                        }
                        throw e6;
                    }
                }
                librarySuffix++;
            }
        }
    }

    public static URL[] findLibrary(Class cls, ClassProperties properties, String libnameversion) {
        return findLibrary(cls, properties, libnameversion, pathsFirst);
    }

    public static URL[] findLibrary(Class cls, ClassProperties properties, String libnameversion, boolean pathsFirst2) {
        String[] styles;
        String[] styles2;
        boolean nostyle = false;
        if (libnameversion.startsWith(":")) {
            nostyle = true;
            libnameversion = libnameversion.substring(1);
        } else if (libnameversion.contains(":")) {
            nostyle = true;
            libnameversion = libnameversion.substring(libnameversion.indexOf(":") + 1);
        }
        if (libnameversion.endsWith("!")) {
            libnameversion = libnameversion.substring(0, libnameversion.length() - 1);
        }
        if (libnameversion.trim().endsWith("#") && !libnameversion.trim().endsWith("##")) {
            return new URL[0];
        }
        String[] split = libnameversion.split("#");
        boolean reference = split.length > 1 && split[1].length() > 0;
        String[] s = split[0].split("@");
        String[] s2 = (reference ? split[1] : split[0]).split("@");
        String libname = s[0];
        String libname2 = s2[0];
        String version = s.length > 1 ? s[s.length - 1] : HttpUrl.FRAGMENT_ENCODE_SET;
        String version2 = s2.length > 1 ? s2[s2.length - 1] : HttpUrl.FRAGMENT_ENCODE_SET;
        String platform = properties.getProperty("platform");
        String[] extensions = (String[]) properties.get("platform.extension").toArray(new String[0]);
        String prefix = properties.getProperty("platform.library.prefix", HttpUrl.FRAGMENT_ENCODE_SET);
        String suffix = properties.getProperty("platform.library.suffix", HttpUrl.FRAGMENT_ENCODE_SET);
        if (version.length() == 0 && version2.length() == 0) {
            styles = new String[]{prefix + libname + suffix};
            styles2 = new String[]{prefix + libname2 + suffix};
        } else {
            styles = new String[]{prefix + libname + suffix + version, prefix + libname + version + suffix, prefix + libname + suffix};
            styles2 = new String[]{prefix + libname2 + suffix + version2, prefix + libname2 + version2 + suffix, prefix + libname2 + suffix};
        }
        String[] suffixes = (String[]) properties.get("platform.library.suffix").toArray(new String[0]);
        if (suffixes.length > 1) {
            styles = new String[3 * suffixes.length];
            styles2 = new String[3 * suffixes.length];
            for (int i = 0; i < suffixes.length; i++) {
                styles[3 * i] = prefix + libname + suffixes[i] + version;
                styles[(3 * i) + 1] = prefix + libname + version + suffixes[i];
                styles[(3 * i) + 2] = prefix + libname + suffixes[i];
                styles2[3 * i] = prefix + libname2 + suffixes[i] + version2;
                styles2[(3 * i) + 1] = prefix + libname2 + version2 + suffixes[i];
                styles2[(3 * i) + 2] = prefix + libname2 + suffixes[i];
            }
        }
        if (nostyle) {
            styles = new String[]{libname};
            styles2 = new String[]{libname2};
        }
        List<String> paths = new ArrayList<>();
        paths.addAll(properties.get("platform.linkpath"));
        paths.addAll(properties.get("platform.preloadpath"));
        List<String> resources = properties.get("platform.preloadresource");
        String libraryPath = properties.getProperty("platform.library.path", HttpUrl.FRAGMENT_ENCODE_SET);
        if (libraryPath.length() > 0 && pathsFirst2) {
            resources.add(0, libraryPath);
        }
        resources.add(null);
        String libpath = System.getProperty("sun.boot.library.path", HttpUrl.FRAGMENT_ENCODE_SET);
        String libpath2 = System.getProperty("java.library.path", HttpUrl.FRAGMENT_ENCODE_SET);
        if (libpath.length() > 0 && libpath2.length() > 0) {
            libpath = libpath + File.pathSeparator + libpath2;
        } else if (libpath2.length() > 0) {
            libpath = libpath2;
        }
        if (libpath.length() > 0 && (pathsFirst2 || !isLoadLibraries() || reference)) {
            paths.addAll(Arrays.asList(libpath.split(File.pathSeparator)));
        }
        ArrayList<URL> urls = new ArrayList<>(styles.length * (1 + paths.size()));
        for (int i2 = 0; cls != null && i2 < styles.length; i2++) {
            int j = extensions.length - 1;
            while (j >= -1) {
                String extension = j >= 0 ? extensions[j] : HttpUrl.FRAGMENT_ENCODE_SET;
                Iterator<String> it = resources.iterator();
                while (it.hasNext()) {
                    String resource = it.next();
                    if (resource != null && !resource.endsWith("/")) {
                        resource = resource + "/";
                    }
                    String subdir = (libraryPath.length() <= 0 || !libraryPath.equals(resource)) ? (resource == null ? HttpUrl.FRAGMENT_ENCODE_SET : "/" + resource) + platform + (extension == null ? HttpUrl.FRAGMENT_ENCODE_SET : extension) : "/" + libraryPath;
                    try {
                        URL u = findResource(cls, subdir + "/" + styles[i2]);
                        if (u != null) {
                            if (reference) {
                                u = new URL(u + "#" + styles2[i2]);
                                if (!u.toString().contains("#")) {
                                    Field f = URL.class.getDeclaredField("ref");
                                    f.setAccessible(true);
                                    f.set(u, styles2[i2]);
                                }
                            }
                            if (!urls.contains(u)) {
                                urls.add(u);
                            }
                        }
                    } catch (IOException | IllegalAccessException | NoSuchFieldException e) {
                        throw new RuntimeException(e);
                    }
                }
                j--;
            }
        }
        int k = pathsFirst2 ? 0 : urls.size();
        for (int i3 = 0; paths.size() > 0 && i3 < styles.length; i3++) {
            for (String path : paths) {
                File file = new File(path, styles[i3]);
                if (file.exists()) {
                    try {
                        URL u2 = file.toURI().toURL();
                        if (reference) {
                            u2 = new URL(u2 + "#" + styles2[i3]);
                            if (!u2.toString().contains("#")) {
                                Field f2 = URL.class.getDeclaredField("ref");
                                f2.setAccessible(true);
                                f2.set(u2, styles2[i3]);
                            }
                        }
                        if (!urls.contains(u2)) {
                            int i4 = k;
                            k++;
                            urls.add(i4, u2);
                        }
                    } catch (IOException | IllegalAccessException | NoSuchFieldException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
        }
        return (URL[]) urls.toArray(new URL[urls.size()]);
    }

    public static String loadLibrary(String libnameversion, String... preloaded) {
        return loadLibrary((Class<?>) getCallerClass(2), libnameversion, preloaded);
    }

    public static String loadLibrary(Class<?> cls, String libnameversion, String... preloaded) {
        try {
            return loadLibrary(findResources(cls, libnameversion), libnameversion, preloaded);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String loadLibrary(URL[] urls, String libnameversion, String... preloaded) {
        return loadLibrary(null, urls, libnameversion, preloaded);
    }

    /* JADX WARN: Code duplicated, block: B:203:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x017a A[Catch: UnsatisfiedLinkError -> 0x05e1, IOException | URISyntaxException -> 0x0633, IOException | URISyntaxException -> 0x0633, all -> 0x069b, TryCatch #1 {UnsatisfiedLinkError -> 0x05e1, blocks: (B:25:0x009d, B:28:0x00ae, B:29:0x00bf, B:87:0x02a4, B:92:0x02bf, B:94:0x02c7, B:95:0x02ce, B:97:0x02d7, B:98:0x02f2, B:100:0x0306, B:102:0x0312, B:104:0x0350, B:106:0x037d, B:108:0x038c, B:109:0x0391, B:110:0x0392, B:113:0x03cd, B:116:0x03d7, B:117:0x03dc, B:121:0x03f4, B:123:0x040c, B:124:0x0431, B:31:0x00cf, B:33:0x00d5, B:53:0x0161, B:56:0x017a, B:60:0x019e, B:62:0x01a8, B:63:0x01b8, B:65:0x01d8, B:67:0x01e0, B:69:0x01ef, B:71:0x01f9, B:73:0x0205, B:75:0x021a, B:77:0x0223, B:78:0x0247, B:81:0x025e, B:83:0x026b, B:84:0x0299, B:39:0x00ee, B:41:0x010f, B:43:0x0117, B:46:0x012a, B:48:0x0133, B:127:0x043c, B:130:0x0452, B:134:0x0463, B:135:0x0486, B:137:0x04a3, B:138:0x04b2, B:140:0x04bb, B:141:0x04d6, B:143:0x04ea, B:145:0x04f6, B:147:0x0534, B:149:0x0561, B:151:0x0570, B:152:0x0575, B:153:0x0576, B:156:0x05b1, B:157:0x05b6, B:160:0x05cc, B:24:0x0099), top: B:190:0x0099, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x02ba  */
    public static synchronized String loadLibrary(Class<?> cls, URL[] urls, String libnameversion, String... preloaded) {
        URL[] urlArr;
        int i;
        if (!isLoadLibraries()) {
            return null;
        }
        if (libnameversion.startsWith(":")) {
            libnameversion = libnameversion.substring(1);
        } else if (libnameversion.contains(":")) {
            libnameversion = libnameversion.substring(0, libnameversion.indexOf(":"));
        }
        boolean loadGlobally = false;
        if (libnameversion.endsWith("!")) {
            loadGlobally = true;
            libnameversion = libnameversion.substring(0, libnameversion.length() - 1);
        }
        String[] split = libnameversion.split("#");
        String libnameversion2 = split[0];
        if (split.length > 1 && split[1].length() > 0) {
            libnameversion2 = split[1];
        }
        String filename = loadedLibraries.get(libnameversion2);
        UnsatisfiedLinkError loadError = null;
        classStack.get().push(cls);
        try {
            if (urls != null) {
                urlArr = urls;
            } else {
                try {
                    try {
                        urlArr = new URL[0];
                    } catch (UnsatisfiedLinkError e) {
                        loadedLibraries.remove(libnameversion2);
                        if (0 != 0 && e.getCause() == null) {
                            e.initCause(null);
                        }
                        if (logger.isDebugEnabled()) {
                            logger.debug("Failed to load for " + libnameversion + ": " + e);
                        }
                        throw e;
                    }
                } catch (IOException | URISyntaxException ex) {
                    loadedLibraries.remove(libnameversion2);
                    if (0 != 0 && ex.getCause() == null) {
                        ex.initCause(null);
                    }
                    Error e2 = new UnsatisfiedLinkError(ex.toString());
                    e2.initCause(ex);
                    if (logger.isDebugEnabled()) {
                        logger.debug("Failed to extract for " + libnameversion + ": " + e2);
                    }
                    throw e2;
                }
            }
            for (URL url : urlArr) {
                URI uri = url.toURI();
                File file = null;
                try {
                    file = new File(uri);
                } catch (Exception e3) {
                    File f = cacheLibraries ? cacheResource(url, filename) : null;
                    if (f != null) {
                        file = f;
                    } else {
                        try {
                            try {
                                file = new File(new URI(uri.toString().split("#")[0]));
                            } catch (Exception exc2) {
                                if (logger.isDebugEnabled()) {
                                    logger.debug("Failed to access " + uri + ": " + exc2);
                                }
                                if (file != null) {
                                    File dir = file.getParentFile();
                                    for (String s : preloaded) {
                                        File file2 = new File(s);
                                        File dir2 = file2.getParentFile();
                                        if (!canCreateSymbolicLink) {
                                        }
                                    }
                                }
                                if (filename != null) {
                                    classStack.get().pop();
                                    return filename;
                                }
                                if (file == null) {
                                }
                            }
                        } catch (IllegalArgumentException | URISyntaxException e4) {
                            if (uri.getPath() != null) {
                                file = new File(uri.getPath());
                            }
                        }
                    }
                    if (file != null && preloaded != null) {
                        File dir3 = file.getParentFile();
                        while (i < r0) {
                            File file3 = new File(s);
                            File dir4 = file3.getParentFile();
                            if (!canCreateSymbolicLink && dir4 != null && !dir4.equals(dir3)) {
                                File linkFile = new File(dir3, file3.getName());
                                try {
                                    Path linkPath = linkFile.toPath().normalize();
                                    Path targetPath = file3.toPath().normalize();
                                    if ((!linkFile.exists() || !Files.isSymbolicLink(linkPath) || !Files.readSymbolicLink(linkPath).equals(targetPath)) && targetPath.isAbsolute() && !targetPath.equals(linkPath) && !targetPath.toRealPath(new LinkOption[0]).equals(linkPath)) {
                                        if (logger.isDebugEnabled()) {
                                            logger.debug("Creating symbolic link " + linkPath + " to " + targetPath);
                                        }
                                        linkFile.delete();
                                        Files.createSymbolicLink(linkPath, targetPath, new FileAttribute[0]);
                                    }
                                } catch (IOException | RuntimeException e5) {
                                    canCreateSymbolicLink = false;
                                    if (logger.isDebugEnabled()) {
                                        logger.debug("Failed to create symbolic link " + linkFile + " to " + file3 + ": " + e5);
                                    }
                                }
                            }
                        }
                    }
                }
                if (filename != null) {
                    classStack.get().pop();
                    return filename;
                }
                if (file == null && file.exists()) {
                    String filename2 = file.getAbsolutePath();
                    try {
                        if (logger.isDebugEnabled()) {
                            logger.debug("Loading " + filename2);
                        }
                        loadedLibraries.put(libnameversion2, filename2);
                        boolean loadedByLoad0 = false;
                        if (cls != null && Loader.class.getClassLoader() != cls.getClassLoader()) {
                            try {
                                Method load0 = Runtime.class.getDeclaredMethod("load0", Class.class, String.class);
                                load0.setAccessible(true);
                                load0.invoke(Runtime.getRuntime(), cls, filename2);
                                loadedByLoad0 = true;
                            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException e6) {
                                logger.warn("Unable to load the library " + libnameversion2 + " within the ClassLoader scope of " + cls.getName());
                            } catch (InvocationTargetException ite) {
                                Throwable target = ite.getTargetException();
                                if (target instanceof UnsatisfiedLinkError) {
                                    throw ((UnsatisfiedLinkError) target);
                                }
                                logger.warn("Unable to load the library " + libnameversion2 + " within the ClassLoader scope of " + cls.getName() + " because: " + target.getMessage());
                            }
                        }
                        if (!loadedByLoad0) {
                            System.load(filename2);
                        }
                        if (loadGlobally) {
                            loadGlobal(filename2);
                        }
                        classStack.get().pop();
                        return filename2;
                    } catch (UnsatisfiedLinkError e7) {
                        loadError = e7;
                        loadedLibraries.remove(libnameversion2);
                        if (logger.isDebugEnabled()) {
                            logger.debug("Failed to load " + filename2 + ": " + e7);
                        }
                    }
                }
            }
            if (filename != null) {
                classStack.get().pop();
                return filename;
            }
            if (libnameversion.trim().endsWith("#")) {
                classStack.get().pop();
                return null;
            }
            if (loadError == null) {
                new UnsatisfiedLinkError("Could not find " + libnameversion + " in class, module, and library paths.");
            }
            String libname = libnameversion.split("#")[0].split("@")[0];
            if (libname.endsWith("!")) {
                libname = libname.substring(0, libname.length() - 1);
            }
            if (logger.isDebugEnabled()) {
                logger.debug("Loading library " + libname);
            }
            loadedLibraries.put(libnameversion2, libname);
            boolean loadedByLoadLibrary0 = false;
            if (cls != null && Loader.class.getClassLoader() != cls.getClassLoader()) {
                try {
                    Method load1 = Runtime.class.getDeclaredMethod("loadLibrary0", Class.class, String.class);
                    load1.setAccessible(true);
                    load1.invoke(Runtime.getRuntime(), cls, libname);
                    loadedByLoadLibrary0 = true;
                } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException e8) {
                    logger.warn("Unable to load the library " + libname + " within the ClassLoader scope of " + cls.getName());
                } catch (InvocationTargetException ite2) {
                    Throwable target2 = ite2.getTargetException();
                    if (target2 instanceof UnsatisfiedLinkError) {
                        throw ((UnsatisfiedLinkError) target2);
                    }
                    logger.warn("Unable to load the library " + libname + " within the ClassLoader scope of " + cls.getName() + " because: " + target2.getMessage());
                }
            }
            if (!loadedByLoadLibrary0) {
                System.loadLibrary(libname);
            }
            String str = libname;
            classStack.get().pop();
            return str;
        } catch (Throwable th) {
            classStack.get().pop();
            throw th;
        }
    }

    public static String createLibraryLink(String filename, ClassProperties properties, String libnameversion, String... paths) {
        if (libnameversion != null && libnameversion.startsWith(":")) {
            libnameversion = libnameversion.substring(1);
        } else if (libnameversion != null && libnameversion.contains(":")) {
            libnameversion = libnameversion.substring(0, libnameversion.indexOf(":"));
        }
        if (libnameversion != null && libnameversion.endsWith("!")) {
            libnameversion = libnameversion.substring(0, libnameversion.length() - 1);
        }
        File file = new File(filename);
        String parent = file.getParent();
        String name = file.getName();
        String link = null;
        String[] split = libnameversion != null ? libnameversion.split("#") : new String[]{HttpUrl.FRAGMENT_ENCODE_SET};
        String[] s = ((split.length <= 1 || split[1].length() <= 0) ? split[0] : split[1]).split("@");
        String libname = s[0];
        String version = s.length > 1 ? s[s.length - 1] : HttpUrl.FRAGMENT_ENCODE_SET;
        if (!name.contains(libname)) {
            return filename;
        }
        for (String suffix : properties.get("platform.library.suffix")) {
            int n = name.lastIndexOf(suffix);
            int n2 = version.length() != 0 ? name.lastIndexOf(version) : name.indexOf(".");
            int n3 = name.lastIndexOf(".");
            if (n2 < n && n < n3) {
                link = name.substring(0, n) + suffix;
                break;
            }
            if (n > 0 && n2 > 0) {
                link = name.substring(0, n < n2 ? n : n2) + suffix;
                break;
            }
        }
        if (link == null) {
            Iterator<String> it = properties.get("platform.library.suffix").iterator();
            while (it.hasNext()) {
                if (name.endsWith(it.next())) {
                    link = name;
                    break;
                }
            }
        }
        if (canCreateSymbolicLink && link != null && link.length() > 0) {
            File linkFile = new File(parent, link);
            try {
                Path linkPath = linkFile.toPath();
                Path targetPath = Paths.get(name, new String[0]);
                if ((!linkFile.exists() || !Files.isSymbolicLink(linkPath) || !Files.readSymbolicLink(linkPath).equals(targetPath)) && !targetPath.isAbsolute() && !targetPath.equals(linkPath.getFileName())) {
                    if (logger.isDebugEnabled()) {
                        logger.debug("Creating symbolic link " + linkPath);
                    }
                    linkFile.delete();
                    Files.createSymbolicLink(linkPath, targetPath, new FileAttribute[0]);
                }
                filename = linkFile.toString();
                for (String parent2 : paths) {
                    if (parent2 != null) {
                        for (String link2 : new String[]{link, name}) {
                            File linkFile2 = new File(parent2, link2);
                            Path linkPath2 = linkFile2.toPath();
                            Path relativeTarget = Paths.get(parent2, new String[0]).relativize(Paths.get(parent, new String[0])).resolve(name);
                            if ((!linkFile2.exists() || !Files.isSymbolicLink(linkPath2) || !Files.readSymbolicLink(linkPath2).equals(relativeTarget)) && !relativeTarget.isAbsolute() && !relativeTarget.equals(linkPath2.getFileName())) {
                                if (logger.isDebugEnabled()) {
                                    logger.debug("Creating symbolic link " + linkPath2);
                                }
                                linkFile2.delete();
                                Files.createSymbolicLink(linkPath2, relativeTarget, new FileAttribute[0]);
                            }
                        }
                    }
                }
            } catch (IOException | RuntimeException e) {
                canCreateSymbolicLink = false;
                if (logger.isDebugEnabled()) {
                    logger.debug("Failed to create symbolic link " + linkFile + ": " + e);
                    return null;
                }
                return null;
            }
        }
        return filename;
    }

    static Class putMemberOffset(String typeName, String member, int offset) throws ClassNotFoundException {
        try {
            Class<?> context = classStack.get().peek();
            Class<?> c = Class.forName(typeName.replace('/', '.'), false, context != null ? context.getClassLoader() : Loader.class.getClassLoader());
            if (member != null) {
                putMemberOffset((Class<? extends Pointer>) c.asSubclass(Pointer.class), member, offset);
            }
            return c;
        } catch (ClassNotFoundException e) {
            logger.warn("Loader.putMemberOffset(): " + e);
            return null;
        }
    }

    static synchronized void putMemberOffset(Class<? extends Pointer> type, String member, int offset) {
        HashMap<String, Integer> offsets = memberOffsets.get(type);
        if (offsets == null) {
            WeakHashMap<Class<? extends Pointer>, HashMap<String, Integer>> weakHashMap = memberOffsets;
            HashMap<String, Integer> map = new HashMap<>();
            offsets = map;
            weakHashMap.put(type, map);
        }
        offsets.put(member, Integer.valueOf(offset));
    }

    public static int offsetof(Class<? extends Pointer> type, String member) {
        HashMap<String, Integer> offsets;
        HashMap<String, Integer> map = memberOffsets.get(type);
        while (true) {
            offsets = map;
            if (offsets != null || type.getSuperclass() == null) {
                break;
            }
            type = type.getSuperclass().asSubclass(Pointer.class);
            map = memberOffsets.get(type);
        }
        return offsets.get(member).intValue();
    }

    public static int sizeof(Class<? extends Pointer> type) {
        return offsetof(type, "sizeof");
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Loader$Helper.class */
    public static class Helper {
        @Name({"JavaCPP_totalProcessors"})
        public static native int totalProcessors();

        @Name({"JavaCPP_totalCores"})
        public static native int totalCores();

        @Name({"JavaCPP_totalChips"})
        public static native int totalChips();

        @Name({"JavaCPP_addressof"})
        public static native Pointer addressof(String str);

        @Name({"JavaCPP_loadGlobal"})
        @Raw(withEnv = true)
        public static native void loadGlobal(String str);

        @Cast({"JavaVM*"})
        @Name({"JavaCPP_getJavaVM"})
        public static native Pointer getJavaVM();

        @Cast({"jobject"})
        @Name({"JavaCPP_newGlobalRef"})
        public static native Pointer newGlobalRef(@Raw(withEnv = true) Object obj);

        @Name({"JavaCPP_accessGlobalRef"})
        @Raw(withEnv = true)
        public static native Object accessGlobalRef(@Cast({"jobject"}) Pointer pointer);

        @Name({"JavaCPP_deleteGlobalRef"})
        @Raw(withEnv = true)
        public static native void deleteGlobalRef(@Cast({"jobject"}) Pointer pointer);

        static {
            try {
                Loader.load();
            } catch (Throwable t) {
                if (Loader.logger.isDebugEnabled()) {
                    Loader.logger.debug("Could not load Loader.Helper: " + t);
                }
            }
        }
    }

    public static int totalProcessors() {
        return Helper.totalProcessors();
    }

    public static int totalCores() {
        return Helper.totalCores();
    }

    public static int totalChips() {
        return Helper.totalChips();
    }

    public static Pointer addressof(String symbol) {
        return Helper.addressof(symbol);
    }

    public static void loadGlobal(String filename) {
        Helper.loadGlobal(filename);
    }

    public static Pointer getJavaVM() {
        return Helper.getJavaVM();
    }

    public static Pointer newGlobalRef(Object object) {
        return Helper.newGlobalRef(object);
    }

    public static Object accessGlobalRef(Pointer globalRef) {
        return Helper.accessGlobalRef(globalRef);
    }

    public static void deleteGlobalRef(Pointer globalRef) {
        Helper.deleteGlobalRef(globalRef);
    }
}
