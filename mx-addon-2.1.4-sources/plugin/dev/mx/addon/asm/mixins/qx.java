package dev.mx.addon.asm.mixins;

import a.a.a.a.b.b.c;
import a.a.a.b.a.a.i.R;
import a.a.a.b.b.a;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.mx.addon.Addon;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4717;
import org.apache.commons.lang3.StringUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/qx.class */
@Mixin({class_4717.class})
public abstract class qx {

    @Shadow
    @Final
    class_342 field_21599;

    @Shadow
    private CompletableFuture field_21611;

    @Shadow
    @Final
    private List field_21607;

    @Unique
    private boolean showOutline = false;

    @Shadow
    public abstract void method_23920(boolean z);

    @Inject(at = {@At("HEAD")}, method = {"render"})
    private void onRender(class_332 context, int mouseX, int mouseY, CallbackInfo ci) {
        if (this.showOutline) {
            int iMethod_46426 = this.field_21599.method_46426() - 3;
            int iMethod_46427 = this.field_21599.method_46427() - 3;
            c.dH(context.method_51448(), iMethod_46426, iMethod_46427, this.field_21599.method_25368() + 1, 1.0f, R.Xp.H.a().getRGB());
            c.dH(context.method_51448(), iMethod_46426, iMethod_46427 + this.field_21599.method_25364() + 1, this.field_21599.method_25368() + 1, 1.0f, R.Xp.H.a().getRGB());
            c.dH(context.method_51448(), iMethod_46426, iMethod_46427, 1.0f, this.field_21599.method_25364() + 1, R.Xp.H.a().getRGB());
            c.dH(context.method_51448(), iMethod_46426 + this.field_21599.method_25368() + 1, iMethod_46427, 1.0f, this.field_21599.method_25364() + 2, R.Xp.H.a().getRGB());
        }
    }

    @Inject(at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/TextFieldWidget;getCursor()I", ordinal = 0)}, method = {"refresh()V"})
    private void onRefresh(CallbackInfo ci) {
        String strA = Addon.a();
        String strMethod_1882 = this.field_21599.method_1882();
        this.showOutline = strMethod_1882.startsWith(strA);
        if (strMethod_1882.isEmpty()) {
            return;
        }
        String strSubstring = strMethod_1882.substring(0, this.field_21599.method_1881());
        if (strA.startsWith(strSubstring) || strSubstring.startsWith(strA)) {
            int iEnd = 0;
            Matcher matcher = Pattern.compile("(\\s+)").matcher(strSubstring);
            while (matcher.find()) {
                iEnd = matcher.end();
            }
            SuggestionsBuilder suggestionsBuilder = new SuggestionsBuilder(strSubstring, iEnd);
            if (strSubstring.length() >= strA.length()) {
                if (!strSubstring.startsWith(strA)) {
                    return;
                }
                int iCountMatches = StringUtils.countMatches(strSubstring, " ");
                List listAsList = Arrays.asList(strSubstring.split(" "));
                if (iCountMatches == 0) {
                    for (Object obj : Addon.k.HU().keySet().toArray()) {
                        suggestionsBuilder.suggest(Addon.a() + ((String) obj) + " ");
                    }
                } else {
                    if (listAsList.isEmpty()) {
                        return;
                    }
                    a aVarHT = Addon.k.HT(((String) listAsList.getFirst()).substring(strA.length()));
                    if (aVarHT == null) {
                        this.field_21607.add(class_2561.method_30163(" §4no commands found: §f" + ((String) listAsList.getFirst()).substring(strA.length())).method_30937());
                        return;
                    }
                    String[] strArrK = aVarHT.K(iCountMatches, listAsList);
                    if (strArrK == null || strArrK.length == 0) {
                        return;
                    }
                    for (String str : strArrK) {
                        suggestionsBuilder.suggest(str + " ");
                    }
                }
            } else if (!strA.startsWith(strSubstring)) {
                return;
            } else {
                suggestionsBuilder.suggest(strA);
            }
            this.field_21611 = suggestionsBuilder.buildFuture();
            method_23920(false);
        }
    }
}
