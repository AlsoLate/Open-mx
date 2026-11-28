package dev.mx.addon.asm.mixins;

import a.a.a.a.c.c;
import dev.mx.addon.asm.accessors.ke;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_276;
import net.minecraft.class_279;
import net.minecraft.class_283;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/qf.class */
@Mixin({class_279.class})
public class qf implements c {

    @Unique
    private List fakedBufferNames;

    @Shadow
    @Final
    private Map field_1495;

    @Shadow
    @Final
    private List field_1497;

    @Override // a.a.a.a.c.c
    public void mxClient$addHook(String name, class_276 buffer) {
        if (this.fakedBufferNames == null) {
            this.fakedBufferNames = new ArrayList();
        }
        class_276 class_276Var = (class_276) this.field_1495.get(name);
        if (class_276Var == buffer) {
            return;
        }
        if (class_276Var != null) {
            for (ke keVar : this.field_1497) {
                if (((class_283) keVar).field_1536 == class_276Var) {
                    keVar.setInput(buffer);
                }
                if (((class_283) keVar).field_1538 == class_276Var) {
                    keVar.setOutput(buffer);
                }
            }
            this.field_1495.remove(name);
            this.fakedBufferNames.remove(name);
            class_276Var.method_1238();
        }
        this.field_1495.put(name, buffer);
        this.fakedBufferNames.add(name);
    }

    @Inject(method = {"close"}, at = {@At("HEAD")})
    void deleteFakeBuffersHook(CallbackInfo ci) {
        if (this.fakedBufferNames == null) {
            return;
        }
        Iterator it = this.fakedBufferNames.iterator();
        while (it.hasNext()) {
            this.field_1495.remove((String) it.next());
        }
    }
}
