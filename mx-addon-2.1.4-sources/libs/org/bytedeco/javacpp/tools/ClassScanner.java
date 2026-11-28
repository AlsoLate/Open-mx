package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/ClassScanner.class */
class ClassScanner {
    final Logger logger;
    final Collection<Class> classes;
    final UserClassLoader loader;
    final ClassFilter classFilter;

    ClassScanner(Logger logger, Collection<Class> classes, UserClassLoader loader) {
        this(logger, classes, loader, null);
    }

    ClassScanner(Logger logger, Collection<Class> classes, UserClassLoader loader, ClassFilter classFilter) {
        this.logger = logger;
        this.classes = classes;
        this.loader = loader;
        this.classFilter = classFilter;
    }

    public Collection<Class> getClasses() {
        return this.classes;
    }

    public UserClassLoader getClassLoader() {
        return this.loader;
    }

    public void addClass(String className) throws ClassNotFoundException, NoClassDefFoundError {
        if (className == null) {
            return;
        }
        if (className.endsWith(".class")) {
            className = className.substring(0, className.length() - 6);
        }
        addClass(Class.forName(className, false, this.loader));
    }

    public void addClass(Class c) {
        if (!this.classes.contains(c)) {
            this.classes.add(c);
        }
    }

    public void addMatchingFile(String filename, String packagePath, boolean recursive, byte... data) throws ClassNotFoundException, NoClassDefFoundError {
        if (filename != null && filename.endsWith(".class") && !filename.contains("-")) {
            if (this.classFilter == null || this.classFilter.keep(filename, data)) {
                if (packagePath == null || ((recursive && filename.startsWith(packagePath)) || filename.regionMatches(0, packagePath, 0, Math.max(filename.lastIndexOf(47), packagePath.lastIndexOf(47))))) {
                    addClass(filename.replace('/', '.'));
                }
            }
        }
    }

    public void addMatchingDir(String parentName, File dir, String packagePath, boolean recursive) throws ClassNotFoundException, IOException, NoClassDefFoundError {
        File[] files = dir.listFiles();
        Arrays.sort(files);
        for (File f : files) {
            String pathName = parentName == null ? f.getName() : parentName + f.getName();
            if (f.isDirectory()) {
                addMatchingDir(pathName + "/", f, packagePath, recursive);
            } else {
                byte[] data = Files.readAllBytes(f.toPath());
                addMatchingFile(pathName, packagePath, recursive, data);
            }
        }
    }

    public void addPackage(String packageName, boolean recursive) throws ClassNotFoundException, IOException, NoClassDefFoundError {
        int n;
        String[] paths = this.loader.getPaths();
        String packagePath = (packageName == null || packageName.length() <= 0) ? packageName : packageName.replace('.', '/') + "/";
        int prevSize = this.classes.size();
        for (String p : paths) {
            File file = new File(p);
            if (file.isDirectory()) {
                addMatchingDir(null, file, packagePath, recursive);
            } else {
                JarFile jarFile = new JarFile(file);
                try {
                    Enumeration<JarEntry> entries = jarFile.entries();
                    while (entries.hasMoreElements()) {
                        JarEntry entry = entries.nextElement();
                        String entryName = entry.getName();
                        long entrySize = entry.getSize();
                        entry.getTime();
                        if (entrySize > 0) {
                            InputStream is = jarFile.getInputStream(entry);
                            try {
                                byte[] data = new byte[(int) entrySize];
                                int i = 0;
                                while (i < data.length && (n = is.read(data, i, data.length - i)) >= 0) {
                                    i += n;
                                }
                                addMatchingFile(entryName, packagePath, recursive, data);
                                if (is != null) {
                                    is.close();
                                }
                            } catch (Throwable th) {
                                if (is != null) {
                                    try {
                                        is.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                    jarFile.close();
                } catch (Throwable th3) {
                    try {
                        jarFile.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }
        if (this.classes.size() == 0 && (packageName == null || packageName.length() == 0)) {
            this.logger.warn("No classes found in the unnamed package");
        } else if (prevSize == this.classes.size() && packageName != null) {
            this.logger.warn("No classes found in package " + packageName);
        }
    }

    public void addClassOrPackage(String name) throws ClassNotFoundException, IOException, NoClassDefFoundError {
        if (name == null) {
            return;
        }
        String name2 = name.replace('/', '.');
        if (name2.endsWith(".**")) {
            addPackage(name2.substring(0, name2.length() - 3), true);
        } else if (name2.endsWith(".*")) {
            addPackage(name2.substring(0, name2.length() - 2), false);
        } else {
            addClass(name2);
        }
    }
}
