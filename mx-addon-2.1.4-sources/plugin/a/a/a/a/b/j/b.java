package a.a.a.a.b.j;

import net.minecraft.class_1657;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/j/b.class */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final class_1657 f66a;
    public final class_1657 b;

    public b(class_1657 player, double maxMotionY, int ticks, int simulation, boolean step, boolean doubleStep, boolean jump, boolean inBlockPause) {
        this.f66a = player;
        this.b = ticks > 0 ? new a(player, true, maxMotionY, ticks, simulation, step, doubleStep, jump, inBlockPause) : player;
    }
}
