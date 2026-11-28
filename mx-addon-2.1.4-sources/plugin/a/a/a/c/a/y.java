package a.a.a.c.a;

import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.C0173n;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_332;
import net.minecraft.class_4587;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/y.class */
public class y implements a.a.a.a.b.a {
    private int Ph;
    private int Pg;
    public static a.a.a.b.c.e.a Pd = null;
    private int Pe = 0;
    private int Pf = 0;
    public final a.a.a.b.c.d.i OS = new a.a.a.b.c.d.i();
    public final a.a.a.b.c.d.f OT = new a.a.a.b.c.d.f();
    public final a.a.a.b.c.d.j OU = new a.a.a.b.c.d.j();
    public final a.a.a.b.c.d.d OV = new a.a.a.b.c.d.d();
    public final a.a.a.b.c.d.c OW = new a.a.a.b.c.d.c();
    public final a.a.a.b.c.d.e OX = new a.a.a.b.c.d.e();
    public final a.a.a.b.c.d.k OY = new a.a.a.b.c.d.k();
    public final a.a.a.b.c.d.h OZ = new a.a.a.b.c.d.h();
    public final a.a.a.b.c.d.a Pa = new a.a.a.b.c.d.a();
    public final a.a.a.b.c.d.g Pb = new a.a.a.b.c.d.g();
    public final a.a.a.b.c.d.b Pc = new a.a.a.b.c.d.b();

    public Color lU() {
        return C0170k.lH().lU();
    }

    public void am() {
        if (C0173n.rD.bb()) {
            this.OS.a(this.Pg, this.Ph);
            this.OT.a(this.Pg, this.Ph);
            this.OU.a(this.Pg, this.Ph);
            this.OV.a(this.Pg, this.Ph);
            this.OW.a(this.Pg, this.Ph);
            this.OX.a(this.Pg, this.Ph);
            this.OY.a(this.Pg, this.Ph);
            this.OZ.a(this.Pg, this.Ph);
            this.Pa.a(this.Pg, this.Ph);
            this.Pb.a(this.Pg, this.Ph);
            this.Pc.a(this.Pg, this.Ph);
        }
    }

    public boolean EC() {
        return Bh.field_1755 instanceof a.a.a.b.c.i;
    }

    public int Ez() {
        return this.Pg;
    }

    public int EA() {
        return this.Ph;
    }

    public void EB(int x, int y, class_332 drawContext, float tickDelta) {
        class_4587 class_4587VarMethod_51448 = drawContext.method_51448();
        boolean z = a.a.a.b.c.i.z;
        this.Pg = x;
        this.Ph = y;
        if (!z) {
            Pd = null;
        }
        if (Pd != null) {
            Pd.g(this.Pe - this.Pg, this.Pf - this.Ph);
        }
        this.Pe = this.Pg;
        this.Pf = this.Ph;
        RenderSystem.enableCull();
        class_4587VarMethod_51448.method_22903();
        this.OS.b(drawContext, tickDelta, lU());
        this.OT.b(drawContext, tickDelta, lU());
        this.OU.b(drawContext, tickDelta, lU());
        this.OV.b(drawContext, tickDelta, lU());
        this.OW.b(drawContext, tickDelta, lU());
        this.OX.b(drawContext, tickDelta, lU());
        this.OY.b(drawContext, tickDelta, lU());
        this.OZ.b(drawContext, tickDelta, lU());
        this.Pa.b(drawContext, tickDelta, lU());
        this.Pb.b(drawContext, tickDelta, lU());
        this.Pc.b(drawContext, tickDelta, lU());
        class_4587VarMethod_51448.method_22909();
    }
}
