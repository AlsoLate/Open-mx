package dev.mx.addon.asm.mixins;

import a.a.a.a.b.a.I;
import a.a.a.a.b.a.t;
import a.a.a.a.b.b.l;
import a.a.a.a.c.d;
import a.a.a.a.c.g;
import a.a.a.b.a.a.i.K;
import a.a.a.b.a.a.i.R;
import com.llamalad7.mixinextras.sugar.Local;
import dev.mx.addon.asm.accessors.oa;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_2561;
import net.minecraft.class_303;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_5481;
import net.minecraft.class_7469;
import net.minecraft.class_7591;
import org.bytedeco.ffmpeg.global.avcodec;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/en.class */
@Mixin({class_338.class})
public abstract class en implements d {

    @Unique
    private int nextMessageId = 0;

    @Unique
    private boolean nextSync;

    @Unique
    private int chatLineIndex;

    @Shadow
    @Final
    private List field_2064;

    @Shadow
    @Final
    private List field_2061;

    /* JADX WARN: Multi-variable type inference failed */
    @Inject(method = {"<init>"}, at = {@At("TAIL")})
    public void onInit(class_310 client, CallbackInfo ci) {
        ((oa) this).setMessages(new CopyOnWriteArrayList());
        ((oa) this).setVisibleMessages(new CopyOnWriteArrayList());
    }

    @Override // a.a.a.a.c.d
    public void mxClient$addMessage(class_2561 message, int id) {
        this.nextMessageId = id;
        this.nextSync = true;
        method_1812(message);
        this.nextSync = false;
        this.nextMessageId = 0;
    }

    @Override // a.a.a.a.c.d
    public void mxClient$addMessage(class_2561 message) {
        this.nextSync = true;
        method_1812(message);
        this.nextSync = false;
    }

    @Override // a.a.a.a.c.d
    public void mxClient$addMessageOutSync(class_2561 message, int id) {
        this.nextMessageId = id;
        method_1812(message);
        this.nextMessageId = 0;
    }

    @Inject(method = {"addVisibleMessage"}, at = {@At(value = "INVOKE", target = "Ljava/util/List;add(ILjava/lang/Object;)V", ordinal = 0, shift = At.Shift.AFTER)})
    private void onAddMessageAfterNewChatHudLineVisible(class_303 message, CallbackInfo ci) {
        g gVar = (g) this.field_2064.getFirst();
        if (gVar != null) {
            gVar.mxClient$setMessageId(this.nextMessageId);
            gVar.mxClient$setSync(this.nextSync);
            gVar.mxClient$setFade(new I(R.Xp.wN.Q()));
        }
    }

    @Inject(method = {"addMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V"}, at = {@At(value = "INVOKE", target = "Ljava/util/List;add(ILjava/lang/Object;)V", ordinal = 0, shift = At.Shift.AFTER)})
    private void onAddMessageAfterNewChatHudLine(class_303 message, CallbackInfo ci) {
        g gVar = (g) this.field_2061.getFirst();
        if (gVar != null) {
            gVar.mxClient$setMessageId(this.nextMessageId);
            gVar.mxClient$setSync(this.nextSync);
            gVar.mxClient$setFade(new I(R.Xp.wN.Q()));
        }
    }

    @ModifyVariable(method = {"addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V"}, at = @At("HEAD"), argsOnly = true, index = 1, require = 0)
    private class_2561 mxUserChatTag(class_2561 message) {
        return K.Gq(message);
    }

    @Inject(at = {@At("HEAD")}, method = {"addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V"})
    private void onAddMessage(class_2561 message, class_7469 signatureData, class_7591 indicator, CallbackInfo ci) {
        if (this.nextMessageId != 0) {
            this.field_2064.removeIf(msg -> {
                return ((g) msg).mxClient$getMessageId() == this.nextMessageId;
            });
            this.field_2061.removeIf(msg2 -> {
                return ((g) msg2).mxClient$getMessageId() == this.nextMessageId;
            });
        }
    }

    @Redirect(method = {"addVisibleMessage"}, at = @At(value = "INVOKE", target = "Ljava/util/List;size()I", ordinal = 2, remap = false), require = 0)
    public int chatLinesSize(List list) {
        if (R.Xp.bb() && R.Xp.XT.u()) {
            return -2147483647;
        }
        return list.size();
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;III)I"), require = 0)
    private int drawStringWithShadow(class_332 drawContext, class_327 textRenderer, class_5481 text, int x, int y, int color) {
        g gVar = (g) this.field_2064.get(this.chatLineIndex);
        if (gVar == null) {
            return drawContext.method_35720(textRenderer, text, x, y, color);
        }
        I iMxClient$getFade = gVar.mxClient$getFade();
        double dG = iMxClient$getFade == null ? 0.0d : iMxClient$getFade.g((t) R.Xp.wO.al());
        int iO = x + ((int) ((1.0d - dG) * R.Xp.XV.O()));
        double dMax = Math.max(10.0d, ((double) ((color >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO)) * dG);
        if (gVar.mxClient$getSync()) {
            return drawContext.method_35720(textRenderer, text, iO, y, l.d(R.Xp.H.a(), R.Xp.iu.u() ? (int) dMax : (color >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO).getRGB());
        }
        return drawContext.method_35720(textRenderer, text, iO, y, l.e(color, R.Xp.iu.u() ? (int) dMax : (color >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO));
    }

    @Inject(method = {"render"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;addedTime()I")})
    public void getChatLineIndex(CallbackInfo ci, @Local(ordinal = 13) int chatLineIndex) {
        this.chatLineIndex = chatLineIndex;
    }

    @ModifyVariable(method = {"render"}, at = @At("STORE"))
    private class_7591 removeMessageIndicator(class_7591 messageIndicator) {
        if (R.Xp.XU.u()) {
            return null;
        }
        return messageIndicator;
    }

    @Shadow
    public abstract void method_1812(class_2561 class_2561Var);

    @Shadow
    public int method_1811() {
        return 0;
    }
}
