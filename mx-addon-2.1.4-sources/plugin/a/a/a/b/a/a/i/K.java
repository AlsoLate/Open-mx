package a.a.a.b.a.a.i;

import a.a.a.a.a.a.C0018o;
import a.a.a.a.a.a.ae;
import a.a.a.a.b.a.C0031b;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.microsoft.signalr.HubConnection;
import com.microsoft.signalr.HubConnectionBuilder;
import com.microsoft.signalr.HubConnectionState;
import dev.mx.addon.Addon;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_5250;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/K.class */
public class K extends a.a.a.b.a.b {
    public ConcurrentHashMap RM;
    private HubConnection RJ;
    private static final int Rw = 0;
    private final C0031b RH;
    private final C0031b RG;
    private final a.a.a.b.a.b.b.d RC;
    public final a.a.a.b.a.b.b.h Rz;
    public static final String Rx = null;
    private final a.a.a.b.a.b.b.d RE;
    private boolean RL;
    private final Map RI;
    private String RK;
    public final a.a.a.b.a.b.b.h RA;
    public static final String Ry = null;
    private final C0031b RF;
    private final a.a.a.b.a.b.b.d RB;
    private final a.a.a.b.a.b.b.h RD;
    public static K Rv;
    public static boolean $skidonion$100321207;

    public void Gw(String newServer, String newToken) {
        if (newServer != null) {
            this.Rz.ad(newServer.trim());
        }
        if (newToken != null) {
            this.RA.ad(newToken.trim());
        }
        Addon.l.K();
        FZ();
    }

    public String Gn() {
        String strAb = this.RD.ab();
        if (strAb == null || strAb.isEmpty()) {
            strAb = (String) GC((char) 886964224);
        }
        return strAb;
    }

    public String Gk(String name) {
        if (name == null || name.isEmpty()) {
            return (String) GC((char) 1942618113);
        }
        if (this.RE != null && this.RE.u() && Addon.r != null) {
            String strG = Addon.r.g(name);
            if (!strG.isEmpty()) {
                return strG;
            }
        }
        return (Gy() && Gl(name) && Gn() != null) ? Gn() : (String) GC((char) (-903872511));
    }

    public boolean FY(String name) {
        s sVar = (s) this.RM.get(name);
        return (sVar == null || !sVar.h || sVar.i.d(30.0d)) ? false : true;
    }

    public void FV(String player) {
        if (this.RJ == null || this.RJ.getConnectionState() != HubConnectionState.CONNECTED) {
            return;
        }
        this.RJ.send((String) GC((char) 1961492482), player);
    }

    @Override // a.a.a.b.a.b
    public void am() {
        FR();
        if (bG()) {
            return;
        }
        if (this.RJ == null || this.RJ.getConnectionState() == HubConnectionState.DISCONNECTED) {
            if (this.RG.d(5.0d)) {
                FZ();
                this.RG.a();
                return;
            }
            return;
        }
        if (this.RJ.getConnectionState() != HubConnectionState.CONNECTED) {
            return;
        }
        if (this.RH.d(1.0d)) {
            this.RH.a();
            Gh();
        }
        this.RM.values().removeIf(x -> {
            if (!x.j.d(30.0d)) {
                return false;
            }
            if (Addon.r == null) {
                return true;
            }
            Addon.r.j(x.f126a);
            return true;
        });
        if (this.RF.e(500.0d)) {
            this.RF.a();
            JsonArray jsonArray = new JsonArray();
            jsonArray.add(new x(Bh.field_1724).d());
            this.RJ.send((String) GC((char) (-1500053501)), jsonArray);
        }
    }

    public static class_2561 Gp(class_2561 name) {
        return (Rv != null && Rv.bb() && Rv.RC.u()) ? class_2561.method_43470(Rv.Gn()).method_10852(name) : name;
    }

    private HubConnection Gx(String hubUrl) {
        return HubConnectionBuilder.create(Gr() + "/" + hubUrl + "?access_token=" + Gs() + "&hwid=" + a.a.a.a.b.k.a.a()).build();
    }

    public boolean Gm(class_1657 player) {
        return player != null && Gl(player.method_5477().getString());
    }

    public boolean Gz(String name) {
        s sVar = (s) this.RM.get(name);
        return sVar != null && sVar.c == GA();
    }

    void Ga(JsonArray batch) {
        Iterator it = batch.iterator();
        while (it.hasNext()) {
            x xVarE = x.e(((JsonElement) it.next()).getAsJsonObject());
            Gb(xVarE.g, xVarE.h, xVarE.i, xVarE.j.c(), xVarE.k.c(), xVarE.l, xVarE.m, xVarE.q, xVarE.p, xVarE.n, xVarE.o);
            if (Addon.r != null && xVarE.m && xVarE.n && xVarE.o && xVarE.r != null) {
                for (Map.Entry entry : xVarE.r.entrySet()) {
                    if (xVarE.s != null && Boolean.TRUE.equals(xVarE.s.get(entry.getKey()))) {
                        Addon.r.t((String) entry.getKey(), (String) entry.getValue(), true);
                    } else {
                        Addon.r.s((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
        }
    }

    public String Gt() {
        String strGs = Gs();
        if (strGs.isEmpty()) {
            return (String) GC((char) 1877934084);
        }
        return strGs.length() <= 4 ? (String) GC((char) 450756613) : strGs.substring(0, 4) + "****";
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.RM.clear();
        FZ();
    }

    @Override // a.a.a.b.a.b
    public void bl() {
    }

    private void FR() {
        if (this.RL) {
            return;
        }
        this.RL = true;
        boolean z = false;
        if (this.Rz.ab() == null || this.Rz.ab().trim().isEmpty()) {
            this.Rz.ac((String) GC((char) 1024851974));
            z = true;
        }
        if (this.RA.ab() == null || this.RA.ab().trim().isEmpty()) {
            this.RA.ac((String) GC((char) (-1850802169)));
            z = true;
        }
        if (z) {
            Addon.d.info("[MXTOP] IRC 地址/令牌为空，已恢复内置默认: " + Gr());
            if (Addon.l != null) {
                Addon.l.K();
            }
        }
    }

    @Override // a.a.a.b.a.b
    public boolean aT() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static int GA() {
        if (Bh.field_1687 == null) {
            return 0;
        }
        if (Bh.field_1687.method_27983() == class_1937.field_25180) {
            return -1;
        }
        return Bh.field_1687.method_27983() == class_1937.field_25181 ? 1 : 0;
    }

    private void Gh() {
        if (this.RJ == null || this.RJ.getConnectionState() != HubConnectionState.CONNECTED || Addon.r == null || bG() || !Addon.r.d()) {
            return;
        }
        String string = Bh.field_1724.method_5477().getString();
        String str = (String) this.RI.getOrDefault(string, (String) GC((char) 1487667201));
        if (str.equals(this.RK) || str.isEmpty()) {
            return;
        }
        this.RJ.send((String) GC((char) (-1038483448)), string, str);
        Gj();
        this.RK = str;
    }

    void Gf(String name, String title) {
        if (Addon.r == null) {
            return;
        }
        if (name != null && !name.isEmpty()) {
            if (title == null || title.isEmpty()) {
                this.RI.remove(name);
            } else {
                this.RI.put(name, title);
            }
        }
        Addon.r.p(name, title);
    }

    void Ge(String name) {
        s sVar = (s) this.RM.get(name);
        if (sVar == null) {
            return;
        }
        sVar.h = true;
        sVar.i.a();
    }

    private void Gj() {
        if (this.RJ == null || this.RJ.getConnectionState() != HubConnectionState.CONNECTED || bG() || Bh.field_1724 == null) {
            return;
        }
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new x(Bh.field_1724).d());
        this.RJ.send((String) GC((char) 367722499), jsonArray);
    }

    public String Gr() {
        String strAb = this.Rz.ab();
        if (strAb == null || strAb.trim().isEmpty()) {
            strAb = (String) GC((char) 1451753478);
        }
        String strTrim = strAb.trim();
        while (true) {
            String str = strTrim;
            if (!str.endsWith((String) GC((char) 1822883849))) {
                return str;
            }
            strTrim = str.substring(0, str.length() - 1);
        }
    }

    public String Go(String name) {
        return Gn() + name;
    }

    public boolean FX(class_1657 player) {
        return FY(player.method_5477().getString());
    }

    public String Gu() {
        return this.RJ == null ? (String) GC((char) 1143930890) : this.RJ.getConnectionState().name();
    }

    static {
        ___.___(391, K.class);
        ____.___391_260(K.class);
    }

    void Gc(String name, String uuid, int worldId, JsonObject posJson, JsonObject prevPosJson, float health) {
        Gb(name, uuid, worldId, posJson, prevPosJson, health, false, false, null, false, false);
    }

    public String Gs() {
        String strAb = this.RA.ab();
        if (strAb == null || strAb.trim().isEmpty()) {
            strAb = (String) GC((char) (-809959417));
        }
        return strAb.trim();
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (this.RJ != null) {
            this.RJ.stop();
            this.RJ = null;
        }
        this.RK = null;
        this.RM.clear();
    }

    public K() {
        super((String) GC((char) (-357498869)), a.a.a.b.a.h.eM);
        this.Rz = bx(new a.a.a.b.a.b.b.h((String) GC((char) (-1140391924)), (String) GC((char) 1258881030))).l((String) GC((char) (-1677590515)));
        this.RA = bx(new a.a.a.b.a.b.b.h((String) GC((char) 1089798158), (String) GC((char) (-1657733113)))).l((String) GC((char) 460193807));
        this.RB = bA(new a.a.a.b.a.b.b.d((String) GC((char) 1809317904), false)).l((String) GC((char) (-234684399)));
        this.RC = bA(new a.a.a.b.a.b.b.d((String) GC((char) (-124911598)), true)).l((String) GC((char) 986185747));
        this.RD = bx(new a.a.a.b.a.b.b.h((String) GC((char) (-144769004)), (String) GC((char) (-1214054400)))).l((String) GC((char) (-679215083)));
        this.RE = bA(new a.a.a.b.a.b.b.d((String) GC((char) 938475542), true)).l((String) GC((char) (-1972436969)));
        this.RF = new C0031b();
        this.RG = new C0031b();
        this.RH = new C0031b();
        this.RI = new ConcurrentHashMap();
        this.RJ = null;
        this.RK = null;
        this.RL = false;
        this.RM = new ConcurrentHashMap();
        Rv = this;
    }

    void Gg(JsonObject titles) {
        if (Addon.r == null || titles == null) {
            return;
        }
        for (Map.Entry entry : titles.entrySet()) {
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                String asString = jsonElement.getAsString();
                if (asString == null || asString.isEmpty()) {
                    this.RI.remove(entry.getKey());
                } else {
                    this.RI.put((String) entry.getKey(), asString);
                }
                Addon.r.p((String) entry.getKey(), jsonElement.getAsString());
            }
        }
    }

    public static class_2561 Gq(class_2561 message) {
        if (message != null) {
            try {
                if (Rv != null && Rv.bb() && Rv.RC.u()) {
                    class_2588 class_2588VarMethod_10851 = message.method_10851();
                    if (!(class_2588VarMethod_10851 instanceof class_2588)) {
                        return message;
                    }
                    class_2588 class_2588Var = class_2588VarMethod_10851;
                    if (!((String) GC((char) 946667544)).equals(class_2588Var.method_11022())) {
                        return message;
                    }
                    Object[] objArrMethod_11023 = class_2588Var.method_11023();
                    if (objArrMethod_11023 != null && objArrMethod_11023.length >= 1) {
                        Object obj = objArrMethod_11023[0];
                        if (obj instanceof class_2561) {
                            class_2561 class_2561Var = (class_2561) obj;
                            if (!Rv.Gl(class_2561Var.getString())) {
                                return message;
                            }
                            Object[] objArr = (Object[]) objArrMethod_11023.clone();
                            objArr[0] = class_2561.method_43470(Rv.Gk(class_2561Var.getString())).method_10852(class_2561Var);
                            class_5250 class_5250VarMethod_43469 = class_2561.method_43469(class_2588Var.method_11022(), objArr);
                            Iterator it = message.method_10855().iterator();
                            while (it.hasNext()) {
                                class_5250VarMethod_43469.method_10852((class_2561) it.next());
                            }
                            return class_5250VarMethod_43469;
                        }
                    }
                    return message;
                }
            } catch (Throwable th) {
                return message;
            }
        }
        return message;
    }

    @a.a.a.a.a.b.b
    private void FS(C0018o event) {
        if (Bh.field_1724 == null || event.b() != Bh.field_1724) {
            return;
        }
        FV(Bh.field_1724.method_5477().getString());
    }

    public void Gi(String name, String title) {
        if (Addon.r == null || name == null || name.isEmpty() || !Addon.r.d()) {
            return;
        }
        String strTrim = title == null ? (String) GC((char) 490209281) : title.trim();
        if (strTrim.length() > 16) {
            strTrim = strTrim.substring(0, 16);
        }
        this.RI.put(name, strTrim);
        Addon.r.n(name, strTrim, Addon.r.k(name) || (Bh.field_1724 != null && name.equals(Bh.field_1724.method_5477().getString())));
        boolean z = Bh.field_1724 != null && name.equals(Bh.field_1724.method_5477().getString());
        if (z) {
            this.RK = null;
        }
        if (this.RJ == null || this.RJ.getConnectionState() != HubConnectionState.CONNECTED) {
            return;
        }
        if (strTrim.isEmpty()) {
            this.RJ.send((String) GC((char) 746258457), name);
        } else {
            this.RJ.send((String) GC((char) 508231688), name, strTrim);
        }
        Gj();
        if (z) {
            this.RK = strTrim;
        }
    }

    void Gb(String name, String uuid, int worldId, JsonObject posJson, JsonObject prevPosJson, float health, boolean mxUser, boolean hasTitleField, String title, boolean hasAdminField, boolean adminPlayer) {
        if (Addon.r != null && name != null && !name.isEmpty()) {
            if (hasAdminField) {
                Addon.r.i(name, adminPlayer);
            }
            if (hasTitleField) {
                Addon.r.u(name, title, false, false);
            }
        }
        C0175p c0175pB = C0175p.b(posJson);
        C0175p c0175pB2 = C0175p.b(prevPosJson);
        s sVar = (s) this.RM.get(name);
        if (sVar == null) {
            s sVar2 = new s(name, uuid, worldId, c0175pB.a(), c0175pB2.a(), health);
            sVar2.g = mxUser;
            this.RM.put(name, sVar2);
            return;
        }
        sVar.b = uuid;
        sVar.e = c0175pB.a();
        sVar.c = worldId;
        sVar.d = c0175pB2.a();
        sVar.f = health;
        if (mxUser) {
            sVar.g = true;
        }
        sVar.j.a();
    }

    void Gd(String name) {
        this.RM.remove(name);
        if (Addon.r != null) {
            Addon.r.j(name);
        }
    }

    public void FU(class_1657 player) {
        if (this.RJ == null || this.RJ.getConnectionState() != HubConnectionState.CONNECTED || player == null || player != Bh.field_1724) {
            return;
        }
        this.RJ.send((String) GC((char) 702283802), player.method_5477().getString(), player.method_5667().toString(), Integer.valueOf(GA()), new C0175p(player.method_23317(), player.method_23318(), player.method_23321()).c(), new C0175p(player.field_6014, player.field_6036, player.field_5969).c(), Float.valueOf(player.method_6032() + player.method_6067()));
    }

    public void FW(class_1657 player) {
        s sVar;
        if (player == null || this.RJ == null || this.RJ.getConnectionState() != HubConnectionState.CONNECTED || (sVar = (s) this.RM.get(player.method_5477().getString())) == null) {
            return;
        }
        if (!sVar.h || sVar.i.d(29.95d)) {
            this.RJ.send((String) GC((char) (-216727525)), player.method_5477().getString());
            sVar.i.a();
        }
        sVar.h = true;
    }

    public boolean Gy() {
        return bb() && this.RC.u();
    }

    public boolean Gl(String name) {
        if (name == null || name.isEmpty() || !bb() || !this.RC.u()) {
            return false;
        }
        if (Bh.field_1724 != null && name.equals(Bh.field_1724.method_5477().getString())) {
            return true;
        }
        s sVar = (s) this.RM.get(name);
        return sVar != null && sVar.g;
    }

    public int Gv() {
        return this.RM.size();
    }

    void FZ() {
        if (this.RJ != null) {
            this.RJ.stop();
            this.RJ = null;
        }
        this.RK = null;
        this.RH.a();
        HubConnection hubConnectionGx = Gx((String) GC((char) 2034958364));
        if (hubConnectionGx == null) {
            return;
        }
        hubConnectionGx.on((String) GC((char) 877985821), (v1, v2, v3, v4, v5, v6) -> {
            Gc(v1, v2, v3, v4, v5, v6);
        }, String.class, String.class, Integer.TYPE, JsonObject.class, JsonObject.class, Float.TYPE);
        hubConnectionGx.on((String) GC((char) 1491599390), this::Ga, JsonArray.class);
        hubConnectionGx.on((String) GC((char) (-1659568097)), this::Gd, String.class);
        hubConnectionGx.on((String) GC((char) (-827326432)), this::Ge, String.class);
        hubConnectionGx.on((String) GC((char) 629473313), this::Gf, String.class, String.class);
        hubConnectionGx.on((String) GC((char) 1204486178), this::Gg, JsonObject.class);
        this.RJ = hubConnectionGx;
        try {
            this.RJ.start();
        } catch (Throwable th) {
            Addon.d.warning("[MXTOP] IRC 连接异常: " + Gr() + " -> " + String.valueOf(th));
        }
        Addon.d.info("[MXTOP] IRC 连接到 " + Gr() + " (token=" + Gt() + ")");
    }

    @Override // a.a.a.b.a.b
    public void bo(boolean state) {
        super.bo(true);
    }

    @a.a.a.a.a.b.b
    private void FT(ae event) {
        if (Bh.field_1724 != null) {
            FV(Bh.field_1724.method_5477().getString());
        }
    }

    private static native Object GC(char c);
}
