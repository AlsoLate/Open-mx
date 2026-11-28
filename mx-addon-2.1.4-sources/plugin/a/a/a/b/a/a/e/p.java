package a.a.a.b.a.a.e;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/p.class */
public class p {
    public String d;
    public String c;
    public int g;
    public int f;
    public final String e;
    public int h;
    public boolean i;
    public String b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f85a;

    static {
        ___.___(379, p.class);
        ____.___379_00(p.class);
    }

    public p(String icon, String text, boolean isIcon, String id) {
        this(e.bl, null, text, icon, 0, null, id);
    }

    public p(String text) {
        this(e.bm, null, text, null, 0, null, null);
    }

    public p(String title, String text) {
        this(e.bk, title, text, null, 0, null, null);
    }

    public p(String icon, String text, int totalTime, Boolean reversed, String id) {
        this(e.bn, null, text, icon, totalTime, reversed, id);
    }

    public p(e type, String title, String text, String icon, int totalTime, Boolean reversed, String id) {
        this.f = 55;
        this.i = false;
        this.f85a = type;
        this.e = id;
        this.b = title;
        this.c = text;
        this.d = icon;
        this.g = totalTime;
        this.h = type == e.bn ? totalTime : Integer.MAX_VALUE;
        this.i = reversed != null ? reversed.booleanValue() : false;
    }
}
