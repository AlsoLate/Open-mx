package a.a.a.b.a.a.h;

import java.util.ArrayList;
import java.util.List;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/M.class */
public class M extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.h AJ;
    private final List AK;
    private final a.a.a.b.a.b.b.d AI;
    public static boolean $skidonion$9886979;

    public native void uk();

    static {
        ___.___(218, M.class);
        ____.___218_10(M.class);
    }

    public native void uj();

    public M() {
        super((String) ul((char) (-67174400)), (String) ul((char) (-998899711)), a.a.a.b.a.h.eF);
        this.AK = new ArrayList();
        aU((String) ul((char) 1456340993));
        this.AI = bA(new a.a.a.b.a.b.b.d((String) ul((char) (-2022375422)), true));
        this.AJ = bx(new a.a.a.b.a.b.b.h((String) ul((char) (-184221693)), (String) ul((char) (-591527932))));
    }

    private native boolean ui(a.a.a.b.a.b module, List whitelistModules);

    @Override // a.a.a.b.a.b
    public void v() {
        this.AK.clear();
        List<a.a.a.b.a.b> listUg = ug();
        String[] strArrSplit = this.AJ.ab().split((String) ul((char) (-331284475)));
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            arrayList.add(str.trim().toLowerCase());
        }
        for (a.a.a.b.a.b bVar : listUg) {
            if (bVar != this && !ui(bVar, arrayList) && bVar.bb()) {
                this.AK.add(bVar);
                bVar.bl();
            }
        }
        bm("§c已紧急停止 " + this.AK.size() + " 个功能");
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (this.AI.u() && !this.AK.isEmpty()) {
            int i = 0;
            for (a.a.a.b.a.b bVar : this.AK) {
                if (bVar.bc()) {
                    bVar.bk();
                    i++;
                }
            }
            bm("§a已恢复 " + i + " 个功能");
        }
        this.AK.clear();
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return this.AK.isEmpty() ? (String) ul((char) (-1451753466)) : this.AK.size();
    }

    private native a.a.a.b.a.b uh(String moduleName);

    private native List ug();

    private static native Object ul(char c);
}
