package skidonion.ZZovm;

import dev.mx.addon.compat.NativeLocalBridge;
import dev.mx.addon.compat.NativeTempFiles;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: synthetic */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/___.class */
public class ___ {
    public static native void ___(int i, Class<?> cls);

    static {
        System.out.println("[skidonion] loading native library...");
        String osName = System.getProperty("os.name").toLowerCase();
        String platform = System.getProperty("os.arch").toLowerCase();
        StringBuilder libName = new StringBuilder("PhantomShieldX");
        if (platform.contains("x86_64") || platform.contains("amd64")) {
            libName.append("64");
        } else if (platform.contains("aarch64")) {
            libName.append("ARM64");
        } else if (platform.contains("x86")) {
            libName.append("32");
        }
        if (osName.contains("nix") || osName.contains("nux") || osName.contains("aix")) {
            libName.insert(0, "lib");
            libName.append(".so");
        } else if (osName.contains("win")) {
            libName.append(".diy");
        } else if (osName.contains("mac")) {
            libName.insert(0, "lib");
            libName.append(".dylib");
        } else {
            libName.insert(0, "lib");
            libName.append(".so");
        }
        int pkgIndex = ___.class.getName().lastIndexOf(".");
        String pkgName = ___.class.getName().substring(0, pkgIndex).replace(".", "/");
        String libFileName = String.format("/%s/%s", pkgName, libName);
        try {
            File libFile = NativeTempFiles.createTempFile("lib", ".zip");
            libFile.deleteOnExit();
            if (!libFile.exists()) {
                throw new IOException();
            }
            byte[] bArr = new byte[2048];
            try {
                InputStream inputStream = ___.class.getResourceAsStream(libFileName);
                if (inputStream == null) {
                    throw new UnsatisfiedLinkError(String.format("Failed to open lib file: %s", libFileName));
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(libFile);
                    try {
                        boolean dirty = libName.toString().endsWith(".diy");
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        byte[] buffer = new byte[1024];
                        while (true) {
                            int size = inputStream.read(buffer);
                            if (size == -1) {
                                break;
                            } else {
                                baos.write(buffer, 0, size);
                            }
                        }
                        byte[] barr = baos.toByteArray();
                        if (dirty) {
                            int l = Math.min(1024, barr.length);
                            for (int i = 0; i < l; i++) {
                                int i2 = i;
                                barr[i2] = (byte) (barr[i2] ^ 1);
                            }
                        }
                        fileOutputStream.write(barr);
                        if (dirty) {
                            Random random = new Random();
                            for (int i3 = 0; i3 < 100; i3++) {
                                fileOutputStream.write(("TXT" + random.nextInt(100) + "\n").getBytes(StandardCharsets.UTF_8));
                            }
                            ZipOutputStream zos = new ZipOutputStream(fileOutputStream);
                            zos.putNextEntry(new ZipEntry("data.txt"));
                            for (int i4 = 0; i4 < 100; i4++) {
                                zos.write(("DIY" + random.nextInt(100) + "\n").getBytes(StandardCharsets.UTF_8));
                            }
                            zos.closeEntry();
                            zos.close();
                        }
                        fileOutputStream.close();
                        inputStream.close();
                        String absolutePath = libFile.getAbsolutePath();
                        System.load(absolutePath);
                        NativeLocalBridge.install(absolutePath);
                    } catch (Throwable throwable) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable throwable1) {
                            throwable.addSuppressed(throwable1);
                        }
                        throw throwable;
                    }
                } catch (Throwable throwable2) {
                    try {
                        inputStream.close();
                    } catch (Throwable throwable3) {
                        throwable2.addSuppressed(throwable3);
                    }
                    throw throwable2;
                }
            } catch (IOException exception) {
                throw new UnsatisfiedLinkError(String.format("Failed to copy file: %s", exception.getMessage()));
            }
        } catch (IOException e) {
            throw new UnsatisfiedLinkError("Failed to create temp file");
        }
    }
}
