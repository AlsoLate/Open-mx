package dev.mx.addon.compat;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/compat/NativeTempFiles.class */
public final class NativeTempFiles {
    private NativeTempFiles() {
    }

    public static File createTempFile(String str, String str2) throws IOException {
        ArrayList arrayList = new ArrayList();
        add(arrayList, System.getProperty("mx.addon.nativeTmpDir"), null);
        add(arrayList, System.getProperty("java.io.tmpdir"), null);
        add(arrayList, System.getProperty("user.dir"), "mx-native-tmp");
        add(arrayList, System.getenv("PUBLIC"), "mx-native-tmp");
        IOException iOException = null;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                File canonicalFile = ((File) it.next()).getCanonicalFile();
                if (canonicalFile.getPath().chars().allMatch(i -> {
                    return i < 128;
                })) {
                    Files.createDirectories(canonicalFile.toPath(), new FileAttribute[0]);
                    File fileCreateTempFile = File.createTempFile(str, str2, canonicalFile);
                    if (!fileCreateTempFile.getCanonicalPath().chars().allMatch(i2 -> {
                        return i2 < 128;
                    })) {
                        Files.deleteIfExists(fileCreateTempFile.toPath());
                    } else {
                        return fileCreateTempFile;
                    }
                }
            } catch (IOException e) {
                iOException = e;
            }
        }
        throw new IOException("MX native loader requires a writable ASCII directory; set -Dmx.addon.nativeTmpDir=<directory>", iOException);
    }

    private static void add(List<File> list, String str, String str2) {
        if (str == null || str.isBlank()) {
            return;
        }
        list.add(str2 == null ? new File(str) : new File(str, str2));
    }
}
