package a.a.a.b.a.a.i;

import a.a.a.a.a.a.U;
import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.pathing.calc.IPathingControlManager;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
import dev.mx.addon.Addon;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.i.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/m.class */
public class C0172m extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d no;
    private final a.a.a.b.a.b.b.d nq;
    private final a.a.a.b.a.b.b.d nw;
    private final a.a.a.b.a.b.b.d nt;
    private final a.a.a.b.a.b.b.d nl;
    private final a.a.a.b.a.b.b.d nf;
    private final a.a.a.b.a.b.b.d ng;
    private final a.a.a.b.a.b.b.d nj;
    private final a.a.a.b.a.b.b.f nd;
    private final a.a.a.b.a.b.b.d np;
    private final a.a.a.b.a.b.b.d nk;
    private final a.a.a.b.a.b.b.d ne;
    private final a.a.a.b.a.b.b.d nr;
    private final a.a.a.b.a.b.b.d nu;
    private final a.a.a.b.a.b.b.d nn;
    private final a.a.a.b.a.b.b.d ni;
    private final a.a.a.b.a.b.b.d ny;
    private final a.a.a.b.a.b.b.d nz;
    private final a.a.a.b.a.b.b.d nm;
    private final a.a.a.b.a.b.b.d nx;
    private final a.a.a.b.a.b.b.d ns;
    private final a.a.a.b.a.b.b.d nv;
    private final a.a.a.b.a.b.b.d nh;
    public static C0172m nc;
    public static boolean $skidonion$1066547767;

    public static void mC(class_2338 pos) {
        ICustomGoalProcess customGoalProcess;
        IBaritone primaryBaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (primaryBaritone == null || (customGoalProcess = primaryBaritone.getCustomGoalProcess()) == null) {
            return;
        }
        customGoalProcess.setGoalAndPath(new GoalBlock(pos.method_10263(), pos.method_10264(), pos.method_10260()));
    }

    @Override // a.a.a.b.a.b
    public void bk() {
        this.bu = bb();
    }

    @Override // a.a.a.b.a.b
    public boolean bb() {
        return a.a.a.a.b.h.f.yH();
    }

    public static void mD(class_2248 block) {
        IBaritone primaryBaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (primaryBaritone != null) {
            primaryBaritone.getMineProcess().mine(new class_2248[]{block});
        }
    }

    public static boolean mF() {
        IBaritone primaryBaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (primaryBaritone == null) {
            return false;
        }
        ICustomGoalProcess customGoalProcess = primaryBaritone.getCustomGoalProcess();
        if (customGoalProcess != null && customGoalProcess.isActive()) {
            return true;
        }
        IPathingControlManager pathingControlManager = primaryBaritone.getPathingControlManager();
        if (pathingControlManager == null || !pathingControlManager.mostRecentInControl().isPresent()) {
            return false;
        }
        return ((IBaritoneProcess) pathingControlManager.mostRecentInControl().get()).isActive();
    }

    static {
        ___.___(110, C0172m.class);
        ____.___110_50(C0172m.class);
    }

    @Override // a.a.a.b.a.b
    public void bl() {
        this.bu = bb();
    }

    public static void mE() {
        IBaritone primaryBaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (primaryBaritone == null || primaryBaritone.getPathingBehavior() == null) {
            return;
        }
        primaryBaritone.getPathingBehavior().cancelEverything();
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (bc()) {
            return;
        }
        BaritoneAPI.getSettings().blockReachDistance.value = Float.valueOf(this.nd.P());
        BaritoneAPI.getSettings().allowPlace.value = Boolean.valueOf(this.ne.u());
        BaritoneAPI.getSettings().allowBreak.value = Boolean.valueOf(this.nf.u());
        BaritoneAPI.getSettings().allowSprint.value = Boolean.valueOf(this.ng.u());
        BaritoneAPI.getSettings().allowInventory.value = Boolean.valueOf(this.nh.u());
        BaritoneAPI.getSettings().allowVines.value = Boolean.valueOf(this.ni.u());
        BaritoneAPI.getSettings().allowJumpAt256.value = Boolean.valueOf(this.nj.u());
        BaritoneAPI.getSettings().allowWaterBucketFall.value = Boolean.valueOf(this.nk.u());
        BaritoneAPI.getSettings().allowParkour.value = Boolean.valueOf(this.nl.u());
        BaritoneAPI.getSettings().allowParkourAscend.value = Boolean.valueOf(this.nn.u());
        BaritoneAPI.getSettings().allowParkourPlace.value = Boolean.valueOf(this.nm.u());
        BaritoneAPI.getSettings().allowDiagonalAscend.value = Boolean.valueOf(this.no.u());
        BaritoneAPI.getSettings().allowDiagonalDescend.value = Boolean.valueOf(this.np.u());
        BaritoneAPI.getSettings().allowDownward.value = Boolean.valueOf(this.nq.u());
        BaritoneAPI.getSettings().legitMine.value = Boolean.valueOf(this.nr.u());
        BaritoneAPI.getSettings().disconnectOnArrival.value = Boolean.valueOf(this.ns.u());
        BaritoneAPI.getSettings().freeLook.value = Boolean.valueOf(this.nt.u());
        BaritoneAPI.getSettings().antiCheatCompatibility.value = Boolean.valueOf(this.nu.u());
        BaritoneAPI.getSettings().strictLiquidCheck.value = Boolean.valueOf(this.nv.u());
        BaritoneAPI.getSettings().censorCoordinates.value = Boolean.valueOf(this.nw.u());
        BaritoneAPI.getSettings().censorRanCommands.value = Boolean.valueOf(this.nx.u());
        BaritoneAPI.getSettings().chatControl.value = Boolean.valueOf(this.ny.u());
        BaritoneAPI.getSettings().chatDebug.value = Boolean.valueOf(this.nz.u());
    }

    public static void mA() {
        ICustomGoalProcess customGoalProcess;
        class_2350 class_2350VarMethod_5735 = Bh.field_1724.method_5735();
        int iMethod_31477 = Bh.field_1724.method_31477() + (class_2350VarMethod_5735.method_10163().method_10263() * 30000000);
        int iMethod_31479 = Bh.field_1724.method_31479() + (class_2350VarMethod_5735.method_10163().method_10260() * 30000000);
        mE();
        IBaritone primaryBaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (primaryBaritone == null || (customGoalProcess = primaryBaritone.getCustomGoalProcess()) == null) {
            return;
        }
        customGoalProcess.setGoalAndPath(new GoalXZ(iMethod_31477, iMethod_31479));
    }

    public static boolean mB() {
        IBaritone primaryBaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        return (primaryBaritone == null || primaryBaritone.getPathingBehavior() == null || !primaryBaritone.getPathingBehavior().isPathing()) ? false : true;
    }

    public C0172m() {
        super((String) mG((char) (-998309888)), a.a.a.b.a.h.eM);
        this.nd = bz(new a.a.a.b.a.b.b.f((String) mG((char) (-1840054271)), 4.0d, 1.0d, 5.0d));
        this.ne = bA(new a.a.a.b.a.b.b.d((String) mG((char) 1324810242), true));
        this.nf = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-325189629)), true));
        this.ng = bA(new a.a.a.b.a.b.b.d((String) mG((char) 206831620), true));
        this.nh = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-1812725755)), false));
        this.ni = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-1304821754)), true));
        this.nj = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-2004090873)), false));
        this.nk = bA(new a.a.a.b.a.b.b.d((String) mG((char) 1171259400), false));
        this.nl = bA(new a.a.a.b.a.b.b.d((String) mG((char) 1055916041), true));
        this.nm = bA(new a.a.a.b.a.b.b.d((String) mG((char) 1746468874), false));
        this.nn = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-92864501)), true));
        this.no = bA(new a.a.a.b.a.b.b.d((String) mG((char) 1282670604), false));
        this.np = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-82575347)), false));
        this.nq = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-1002962930)), true));
        this.nr = bA(new a.a.a.b.a.b.b.d((String) mG((char) 663945231), false));
        this.ns = bA(new a.a.a.b.a.b.b.d((String) mG((char) 1469710352), false));
        this.nt = bA(new a.a.a.b.a.b.b.d((String) mG((char) 517865489), true));
        this.nu = bA(new a.a.a.b.a.b.b.d((String) mG((char) 948699154), true));
        this.nv = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-1873543149)), false));
        this.nw = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-357367788)), false));
        this.nx = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-1125711851)), false));
        this.ny = bA(new a.a.a.b.a.b.b.d((String) mG((char) (-436600810)), false));
        this.nz = bA(new a.a.a.b.a.b.b.d((String) mG((char) 68419607), false));
        Addon.e.d(this);
        nc = this;
        aU((String) mG((char) (-1184563176)));
    }

    private static native Object mG(char c);
}
