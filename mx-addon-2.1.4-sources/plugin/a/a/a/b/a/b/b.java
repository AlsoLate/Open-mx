package a.a.a.b.a.b;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b.class */
public class b {
    public static Enum b(Enum clazz) {
        int iA = a(clazz);
        for (int i = 0; i < ((Enum[]) clazz.getDeclaringClass().getEnumConstants()).length; i++) {
            if (i == iA + 1) {
                return ((Enum[]) clazz.getDeclaringClass().getEnumConstants())[i];
            }
        }
        return ((Enum[]) clazz.getDeclaringClass().getEnumConstants())[0];
    }

    public Enum c(Enum clazz, String string) {
        for (int i = 0; i < ((Enum[]) clazz.getDeclaringClass().getEnumConstants()).length; i++) {
            try {
                Enum r0 = ((Enum[]) clazz.getDeclaringClass().getEnumConstants())[i];
                if (r0.name().equalsIgnoreCase(string)) {
                    return r0;
                }
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
        return null;
    }

    public static int a(Enum clazz) {
        for (int i = 0; i < ((Enum[]) clazz.getDeclaringClass().getEnumConstants()).length; i++) {
            if (((Enum[]) clazz.getDeclaringClass().getEnumConstants())[i].name().equalsIgnoreCase(clazz.name())) {
                return i;
            }
        }
        return -1;
    }
}
