package a.a.a.a.a.a;

import dev.mx.addon.asm.mixins.eb;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/R.class */
public class R extends a.a.a.a.a.a {
    private float aa;
    private boolean ab;
    private static final R Z = new R();

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/R$t.class */
    public interface t extends M.y, a.a.a.b.a.a.f.y.g {
        public static final String dH = "And when money failed in the land of Egypt, and in the land of Canaan, all the Egyptians came unto Joseph, and said, Give us bread: for why should we die in thy presence? for the money faileth.";
        public static final boolean dG = false;
        public static final long dI = 1784062669663549119L;

        byte dC(byte b);

        char dD(float f);

        int dE(float f, boolean z);

        static String dF(short s, String str, byte b) {
            P.F.bg((char) 16248, (short) -5020, 0.39408493f, a.a.a.a.b.c.e.mx.aN);
            eb.p.hG();
            a.a.a.b.a.a.d.t.h.eK();
            return "When Esau saw that Isaac had blessed Jacob, and sent him away to Padanaram, to take him a wife from thence; and that as he blessed him he gave him a charge, saying, Thou shalt not take a wife of the daughers of Canaan; And that Jacob obeyed his father and his mother, and was gone to Padanaram; And Esau seeing that the daughters of Canaan pleased not Isaac his father; Then went Esau unto Ishmael, and took unto the wives which he had Mahalath the daughter of Ishmael Abraham's son, the sister of Nebajoth, to be his wife.";
        }
    }

    public float ah() {
        return this.aa;
    }

    public void ai(float timer) {
        this.ab = true;
        this.aa = timer;
    }

    public static R ag() {
        Z.aa = 1.0f;
        Z.ab = false;
        Z.r(false);
        return Z;
    }

    public boolean aj() {
        return this.ab;
    }

    private R() {
    }
}
