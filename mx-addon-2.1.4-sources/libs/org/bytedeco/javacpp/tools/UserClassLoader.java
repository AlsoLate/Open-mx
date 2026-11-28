package org.bytedeco.javacpp.tools;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/UserClassLoader.class */
class UserClassLoader extends URLClassLoader {
    private List<String> paths;

    public UserClassLoader() {
        super(new URL[0]);
        this.paths = new ArrayList();
    }

    public UserClassLoader(ClassLoader parent) {
        super(new URL[0], parent);
        this.paths = new ArrayList();
    }

    public void addPaths(String... paths) {
        if (paths == null) {
            return;
        }
        for (String path : paths) {
            File f = new File(path);
            if (f.getName().equals("*")) {
                File[] files = f.getParentFile().listFiles();
                String[] jars = new String[files.length];
                int n = 0;
                for (File file : files) {
                    String p = file.getPath();
                    if (p.endsWith(".jar") || p.endsWith(".JAR")) {
                        int i = n;
                        n++;
                        jars[i] = p;
                    }
                }
                addPaths((String[]) Arrays.copyOf(jars, n));
            } else if (!this.paths.contains(path) && f.exists()) {
                this.paths.add(path);
                try {
                    addURL(f.toURI().toURL());
                } catch (MalformedURLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public String[] getPaths() {
        if (this.paths.isEmpty()) {
            addPaths(System.getProperty("user.dir"));
        }
        return (String[]) this.paths.toArray(new String[this.paths.size()]);
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        if (this.paths.isEmpty()) {
            addPaths(System.getProperty("user.dir"));
        }
        return super.findClass(name);
    }
}
