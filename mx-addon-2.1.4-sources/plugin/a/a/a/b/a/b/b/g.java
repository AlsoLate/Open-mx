package a.a.a.b.a.b.b;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b/g.class */
public class g extends a.a.a.b.a.b.a {
    private final Runnable F;

    public g(String name, String chinese, Runnable action) {
        super(name);
        l(chinese);
        this.F = action;
    }

    public g(String name, Runnable action) {
        super(name);
        this.F = action;
    }

    public void aa() {
        if (this.F != null) {
            this.F.run();
        }
    }
}
