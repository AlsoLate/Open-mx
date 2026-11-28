package a.a.a.a.b.b;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.image.BufferedImage;
import org.apache.commons.lang3.RandomStringUtils;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/a.class */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a.a.a.a.b.c.g f38a = new a.a.a.a.b.c.g("texture/remote/" + RandomStringUtils.randomAlphanumeric(16));

    public void a() {
        RenderSystem.setShaderTexture(0, this.f38a.b());
    }

    static {
        ___.___(8, a.class);
        ____.___8_10(a.class);
    }

    public a(BufferedImage bufferedImage) {
        c.fo(this.f38a, bufferedImage);
    }
}
