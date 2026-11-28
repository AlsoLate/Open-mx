package dev.mx.addon.asm.mixins;

import a.a.a.a.b.a.I;
import a.a.a.a.c.g;
import net.minecraft.class_303;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ig.class */
@Mixin({class_303.class_7590.class})
public class ig implements g {

    @Unique
    private int id = 0;

    @Unique
    private boolean sync = false;

    @Unique
    private I fade;

    @Override // a.a.a.a.c.g
    public int mxClient$getMessageId() {
        return this.id;
    }

    @Override // a.a.a.a.c.g
    public void mxClient$setMessageId(int id) {
        this.id = id;
    }

    @Override // a.a.a.a.c.g
    public boolean mxClient$getSync() {
        return this.sync;
    }

    @Override // a.a.a.a.c.g
    public void mxClient$setSync(boolean sync) {
        this.sync = sync;
    }

    @Override // a.a.a.a.c.g
    public I mxClient$getFade() {
        return this.fade;
    }

    @Override // a.a.a.a.c.g
    public void mxClient$setFade(I fade) {
        this.fade = fade;
    }
}
