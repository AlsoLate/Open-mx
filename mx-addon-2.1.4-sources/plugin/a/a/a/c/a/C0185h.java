package a.a.a.c.a;

import a.a.a.b.a.a.i.L;
import java.awt.Font;
import net.minecraft.class_4587;

/* JADX INFO: renamed from: a.a.a.c.a.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/h.class */
class C0185h extends a.a.a.b.c.c.b {
    @Override // a.a.a.b.c.c.b
    public void i(class_4587 stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec, boolean shadow) {
        float fQ = 0.0f;
        float fQ2 = 0.0f;
        if (l.a()) {
            fQ = L.RN.RR.Q();
            fQ2 = L.RN.RQ.Q();
        }
        super.i(stack, s, x + fQ, y + fQ2, r, g, elementCodec, keyCodec, shadow);
    }

    C0185h(Font font, Font secondFont, float sizePx) {
        super(font, secondFont, sizePx);
    }
}
