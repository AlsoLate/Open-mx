package a.a.a.c;

import java.io.File;
import net.minecraft.class_310;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a.class */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final class_310 f184a = class_310.method_1551();

    public static File b() {
        File file = new File(f184a.field_1697.getPath() + File.separator + "mx-top");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File c(String name) {
        File file = new File(b(), name);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File a(String s) {
        return new File(b(), s);
    }
}
