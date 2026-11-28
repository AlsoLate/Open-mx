package a.a.a.c.a;

import a.a.a.a.a.a.C0013j;
import a.a.a.a.a.a.C0019p;
import a.a.a.a.a.a.C0020q;
import a.a.a.a.a.a.C0022s;
import a.a.a.a.a.a.P;
import a.a.a.a.a.a.W;
import a.a.a.a.a.a.aa;
import a.a.a.a.a.a.ab;
import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.c.C0061b;
import a.a.a.b.a.a.g.C0107v;
import a.a.a.b.a.a.i.Q;
import a.a.a.b.a.a.i.R;
import dev.mx.addon.Addon;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/x.class */
public class x implements a.a.a.a.b.a {
    private float cQ;
    public static float MZ;
    public static final C0031b MK = null;
    public float MT;
    public float MV;
    private static float MN;
    private static float MM;
    private float cR;
    public float MU;
    private int MY;
    public static boolean ML;
    private static float MO;
    public static float Na;
    public class_243 MX;
    public float MS;
    private static float MP;
    private static float MR;
    private static float MQ;
    public static class_243 cO;
    public float MW;
    public float Eb;

    public static float[] CE(class_243 eyesPos, class_243 vec) {
        double d = vec.field_1352 - eyesPos.field_1352;
        double d2 = vec.field_1351 - eyesPos.field_1351;
        double d3 = vec.field_1350 - eyesPos.field_1350;
        return new float[]{class_3532.method_15393(((float) Math.toDegrees(Math.atan2(d3, d))) - 90.0f), class_3532.method_15393((float) (-Math.toDegrees(Math.atan2(d2, Math.sqrt((d * d) + (d3 * d3))))))};
    }

    @a.a.a.a.a.b.b(c = 999)
    public void Cu(a.a.a.a.a.a.B event) {
        if (Bh.field_1724 == null || !Q.Vv.IN() || a.a.a.a.b.h.f.mF()) {
            return;
        }
        W wA = W.a(Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
        Addon.e.b(wA);
        this.MS = wA.b();
        this.MT = wA.d();
        MZ = this.MS;
        Na = this.MT;
    }

    public void Co(class_243 directionVec) {
        float[] fArrCF = CF(directionVec);
        Cn(fArrCF[0], fArrCF[1]);
    }

    public float[] Cz(float[] angle, float steps) {
        float fCM = Q.Vv.VN.u() ? CM() : this.MU;
        float fCO = Q.Vv.VN.u() ? CO() : this.Eb;
        float fMethod_15393 = class_3532.method_15393(angle[0] - fCM);
        float fE = angle[1] - fCO;
        if (Q.Vv.VM.u()) {
            fMethod_15393 = ((float) (((double) fMethod_15393) + (Math.sin((float) Math.toRadians(27 * (Bh.field_1724.field_6012 % 30))) * 3.0d))) + C0030a.e(-1.0f, 1.0f);
            fE += C0030a.e(-0.6f, 0.6f);
        }
        if (fMethod_15393 > 180.0f) {
            fMethod_15393 -= 180.0f;
        }
        float f = 180.0f * steps;
        float f2 = 90.0f * steps;
        float fMethod_15363 = class_3532.method_15363(class_3532.method_15379(fMethod_15393), -f, f);
        return new float[]{fCM + (fMethod_15393 > 0.0f ? fMethod_15363 : -fMethod_15363), class_3532.method_15363(fCO + class_3532.method_15363(fE, -f2, f2), -90.0f, 90.0f)};
    }

    public void Ck() {
        if (Q.Vv.VK.aq(a.a.a.b.a.b.a.d.ot)) {
            Bh.method_1562().method_52787(new class_2828.class_2830(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), this.MU, this.Eb, Bh.field_1724.method_24828()));
        } else if (Q.Vv.VK.aq(a.a.a.b.a.b.a.d.os)) {
            ML = true;
        }
    }

    public void CN(float lastYaw) {
        this.MV = lastYaw;
        if (Q.Vv.VQ.u() && Addon.w.UM.d(0.15d)) {
            Bh.field_1724.setLastYaw(lastYaw);
        }
    }

    @a.a.a.a.a.b.b(c = -999)
    public void oJ(C0020q e) {
        if (!Q.Vv.IN() || a.a.a.a.b.h.f.mF() || C0107v.rm.bb() || Bh.field_1724.method_3144() || C0061b.ac.bb()) {
            return;
        }
        float f = Bh.field_1724.field_3913.field_3905;
        float f2 = Bh.field_1724.field_3913.field_3907;
        float fMethod_36454 = (Bh.field_1724.method_36454() - MZ) * 0.017453292f;
        float fMethod_15362 = class_3532.method_15362(fMethod_36454);
        float fMethod_15374 = class_3532.method_15374(fMethod_36454);
        Bh.field_1724.field_3913.field_3907 = Math.round((f2 * fMethod_15362) - (f * fMethod_15374));
        Bh.field_1724.field_3913.field_3905 = Math.round((f * fMethod_15362) + (f2 * fMethod_15374));
    }

    public static float[] CF(class_243 vec) {
        return CE(Bh.field_1724.method_33571(), vec);
    }

    @a.a.a.a.a.b.b
    public void Cw(a.a.a.a.a.a.J e) {
        if (!Q.Vv.IN() || a.a.a.a.b.h.f.mF() || Bh.field_1724.method_3144()) {
            return;
        }
        if (!e.t()) {
            Bh.field_1724.method_36456(this.cR);
            Bh.field_1724.method_36457(this.cQ);
        } else {
            this.cR = Bh.field_1724.method_36454();
            this.cQ = Bh.field_1724.method_36455();
            Bh.field_1724.method_36456(MZ);
            Bh.field_1724.method_36457(Na);
        }
    }

    @a.a.a.a.a.b.b(c = -200)
    public void Cv(W event) {
        aa aaVarA = aa.a();
        Addon.e.b(aaVarA);
        if (aaVarA.d()) {
            float[] fArrCz = Cz(new float[]{aaVarA.e(), aaVarA.f()}, aaVarA.c());
            event.c(fArrCz[0]);
            event.e(fArrCz[1]);
        } else if (aaVarA.b() != null) {
            float[] fArrCy = Cy(aaVarA.b(), aaVarA.c());
            event.c(fArrCy[0]);
            event.e(fArrCy[1]);
        } else {
            if (event.f() || !Q.Vv.VL.u() || cO == null || MK.h((long) (Q.Vv.nG.O() * 1000.0d))) {
                return;
            }
            float[] fArrCy2 = Cy(cO, Q.Vv.er.P());
            event.c(fArrCy2[0]);
            event.e(fArrCy2[1]);
        }
    }

    public float CO() {
        return this.MW;
    }

    @a.a.a.a.a.b.b
    public void wK(C0019p e) {
        if (!Q.Vv.IN() || a.a.a.a.b.h.f.mF() || Bh.field_1724.method_3144()) {
            return;
        }
        if (!e.t()) {
            Bh.field_1724.method_36456(this.cR);
            Bh.field_1724.method_36457(this.cQ);
        } else {
            this.cR = Bh.field_1724.method_36454();
            this.cQ = Bh.field_1724.method_36455();
            Bh.field_1724.method_36456(MZ);
            Bh.field_1724.method_36457(Na);
        }
    }

    public static float CI() {
        return MN;
    }

    @a.a.a.a.a.b.b
    public void Ct(a.a.a.a.a.a.D event) {
        if (Q.Vv.IN() && !a.a.a.a.b.h.f.mF()) {
            event.c(this.MS);
            event.e(this.MT);
        } else {
            W wA = W.a(event.b(), event.d());
            Addon.e.b(wA);
            event.c(wA.b());
            event.e(wA.d());
        }
    }

    public void CP(float lastPitch) {
        this.MW = lastPitch;
        if (Q.Vv.VQ.u() && Addon.w.UM.d(0.15d)) {
            Bh.field_1724.setLastPitch(lastPitch);
        }
    }

    @a.a.a.a.a.b.b(c = -999)
    public void CA(ab event) {
        if (Bh.field_1724 == null) {
            return;
        }
        class_2828 class_2828VarO = event.o();
        if (class_2828VarO instanceof class_2828) {
            class_2828 class_2828Var = class_2828VarO;
            if (class_2828Var.method_36172()) {
                CN(class_2828Var.method_12271(CM()));
                CP(class_2828Var.method_12270(CO()));
                CC(CM(), CO(), R.Xp.wH.u());
            }
        }
    }

    private float CD(float yaw, float offsetIn) {
        float f = offsetIn;
        double dMethod_23317 = Bh.field_1724.method_23317() - Bh.field_1724.field_6014;
        double d = dMethod_23317 * dMethod_23317;
        if (d + ((Bh.field_1724.method_23321() - Bh.field_1724.field_5969) * d) > 0.002500000176951289d) {
            float fMethod_15349 = (((float) class_3532.method_15349(d, dMethod_23317)) * 57.295776f) - 90.0f;
            float fMethod_15379 = class_3532.method_15379(class_3532.method_15393(yaw) - fMethod_15349);
            f = (95.0f >= fMethod_15379 || fMethod_15379 >= 265.0f) ? fMethod_15349 : fMethod_15349 - 180.0f;
        }
        if (Bh.field_1724.field_6251 > 0.0f) {
            f = yaw;
        }
        float fMethod_15393 = class_3532.method_15393(yaw - (offsetIn + (class_3532.method_15393(f - offsetIn) * 0.3f)));
        float f2 = fMethod_15393;
        if (fMethod_15393 < -75.0f) {
            f2 = -75.0f;
        } else if (f2 >= 75.0f) {
            f2 = 75.0f;
        }
        float f3 = yaw - f2;
        if (f2 * f2 > 2500.0f) {
            f3 += f2 * 0.2f;
        }
        return f3;
    }

    @a.a.a.a.a.b.b
    public void Cs(a.a.a.a.a.a.B event) {
        if (Bh.field_1724 == null) {
            return;
        }
        this.MX = new class_243(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + ((double) Bh.field_1724.method_18381(Bh.field_1724.method_18376())), Bh.field_1724.method_23321());
    }

    static {
        ___.___(335, x.class);
        ____.___335_180(x.class);
    }

    public static float CJ() {
        return MO;
    }

    public void Cm(class_2338 pos, class_2350 side) {
        Cl(pos.method_46558().method_1019(new class_243(((double) side.method_10163().method_10263()) * 0.5d, ((double) side.method_10163().method_10264()) * 0.5d, ((double) side.method_10163().method_10260()) * 0.5d)));
    }

    @a.a.a.a.a.b.b
    public void CB(C0022s event) {
        if (event.s()) {
            CC(CM(), CO(), false);
        }
    }

    public float[] Cy(class_243 vec, float steps) {
        float fCM = Q.Vv.VN.u() ? CM() : this.MU;
        float fCO = Q.Vv.VN.u() ? CO() : this.Eb;
        float fMethod_15393 = class_3532.method_15393(((float) class_3532.method_15338(Math.toDegrees(Math.atan2(vec.field_1350 - Bh.field_1724.method_23321(), vec.field_1352 - Bh.field_1724.method_23317())) - 90.0d)) - fCM);
        float fE = ((float) (-Math.toDegrees(Math.atan2(vec.field_1351 - (Bh.field_1724.method_19538().field_1351 + ((double) Bh.field_1724.method_18381(Bh.field_1724.method_18376()))), Math.sqrt(Math.pow(vec.field_1352 - Bh.field_1724.method_23317(), 2.0d) + Math.pow(vec.field_1350 - Bh.field_1724.method_23321(), 2.0d)))))) - fCO;
        if (Q.Vv.VM.u()) {
            fMethod_15393 = ((float) (((double) fMethod_15393) + (Math.sin((float) Math.toRadians(27 * (Bh.field_1724.field_6012 % 30))) * 3.0d))) + C0030a.e(-1.0f, 1.0f);
            fE += C0030a.e(-0.6f, 0.6f);
        }
        if (fMethod_15393 > 180.0f) {
            fMethod_15393 -= 180.0f;
        }
        float f = 180.0f * steps;
        float fMethod_15363 = class_3532.method_15363(class_3532.method_15379(fMethod_15393), -f, f);
        return new float[]{fCM + (fMethod_15393 > 0.0f ? fMethod_15363 : -fMethod_15363), class_3532.method_15363(fCO + class_3532.method_15363(fE, -45.0f, 45.0f), -90.0f, 90.0f)};
    }

    public boolean Cq(class_243 directionVec, float fov) {
        float[] fArrCE = CE(this.MX != null ? this.MX : new class_243(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + ((double) Bh.field_1724.method_18381(Bh.field_1724.method_18376())), Bh.field_1724.method_23321()), directionVec);
        return Cr(fArrCE[0], fArrCE[1], fov);
    }

    @a.a.a.a.a.b.b
    public void Cj(a.a.a.a.a.a.E event) {
        if (!Q.Vv.VR.u() || Bh.field_1724 == null) {
            return;
        }
        if (event.t()) {
            Cn(Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
        } else {
            Ck();
        }
    }

    public float CM() {
        return this.MV;
    }

    public void Cl(class_243 directionVec) {
        Cp(directionVec);
        Co(directionVec);
    }

    public static float CK() {
        return MQ;
    }

    @a.a.a.a.a.b.b
    public void Ci(P event) {
        if (!Q.Vv.VR.u() || Bh.field_1724 == null) {
            return;
        }
        if (event.t()) {
            Cn(Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
        } else {
            Ck();
        }
    }

    public boolean Cr(float yaw, float pitch, float fov) {
        float fMethod_15356 = class_3532.method_15356(yaw, this.MU);
        float fAbs = Math.abs(pitch - this.Eb);
        return (fMethod_15356 * fMethod_15356) + (fAbs * fAbs) <= fov * fov;
    }

    public x() {
        Addon.e.d(this);
    }

    @a.a.a.a.a.b.b
    public void Ch(C0013j event) {
        if (!Q.Vv.VR.u() || Bh.field_1724 == null) {
            return;
        }
        if (event.t()) {
            Cn(Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
        } else {
            Ck();
        }
    }

    @a.a.a.a.a.b.b
    public void Cx(a.a.a.a.a.a.I event) {
        if (Q.Vv.IN() && !a.a.a.a.b.h.f.mF() && event.Q == Bh.field_1724) {
            event.S = MZ;
            event.R = Na;
            event.p();
        }
    }

    public void Cp(class_243 vec3d) {
        MK.a();
        cO = vec3d;
    }

    public void CC(float yaw, float pitch, boolean force) {
        if (Bh.field_1724 == null) {
            return;
        }
        if (Bh.field_1724.field_6012 != this.MY || force) {
            this.MY = Bh.field_1724.field_6012;
            MO = MM;
            MP = MN;
            MN = CD(yaw, MP);
            MQ = MR;
            MR = yaw;
            MM = pitch;
        }
    }

    public void Cn(float yaw, float pitch) {
        CC(yaw, pitch, true);
        if (Q.Vv.VJ.u()) {
            Bh.method_1562().method_52787(new class_2828.class_2830(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), yaw, pitch, Bh.field_1724.method_24828()));
        } else {
            Bh.method_1562().method_52787(new class_2828.class_2831(yaw, pitch, Bh.field_1724.method_24828()));
        }
    }

    public static float CH() {
        return MR;
    }

    public static float CG() {
        return MM;
    }

    public static float CL() {
        return MP;
    }
}
