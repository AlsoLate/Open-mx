package a.a.a.c.a;

import a.a.a.a.b.a.C0031b;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_276;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.bytedeco.ffmpeg.global.avcodec;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.ladysnake.satin.api.managed.ShaderEffectManager;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/o.class */
public class o implements a.a.a.a.b.a {
    public static ManagedShaderEffect uS;
    private static final List uF;
    public static ManagedShaderEffect uQ;
    public static ManagedShaderEffect uP;
    public static ManagedShaderEffect uL;
    public static ManagedShaderEffect uI;
    public static ManagedShaderEffect uG;
    public static ManagedShaderEffect uN;
    private B uU;
    public static ManagedShaderEffect uR;
    public static ManagedShaderEffect uJ;
    public static ManagedShaderEffect uH;
    public static ManagedShaderEffect uO;
    public static ManagedShaderEffect uK;
    public static ManagedShaderEffect uM;
    static final C0031b O;
    static Object uW;
    public float uT = 0.0f;
    private boolean uV = false;

    static {
        int i;
        byte[] bytes = "%ÕJxë½Ýs¢D\"èX`q\u00883\\Qr\u0015j\u0004^s\u001fS;òó2Ä\u001aQ<Á:\u0016¶ÏN\u009c\u0003Èa\u001d´<î¬i8B÷Q\bx\"Dóa.êGÌ#c8%H\u0098ðß£jÝ\u0006\u000fúP\u0086\u0086±Ð»M@\u001b5U$úÄ_Hn®Cwá{Ëd÷èeº31ó6i½îW\u0007ùV%vU·\u0018\u0090s\n\b÷àw¡ÉæÑ\u0083¹\u0012Ù\u0085Ô\" À½\u008dòºø£^\u008be^ù|²Ô\u0098í\u0090Jc\u0000\u0092¤\u0085Âò\u0010rÜ\u008a|ò{º½\u007f\u0003Åìj\u000e¦sG¦Ø¸Ð£Ub\u009d\u007fÀië\u001dÂ³í\u0085ú\u0001eöÁ}\u0019ÚM§ÿ5\u008aý·`ÉÚ:-Ý:\u0092ÿíít7]ü\u009cÄ\u009b'k\r[Ppgý\u0012i²[\f\u0087\u0007é12\u0083²¯é\u0017\u0093-V\u0084c\u000f«) °=É\u0098Å|Ë\u0007å×`bvT\u0097|ü\u0091\u008fÓs\u008aÓôu\u0006 \u001f\u0013Kß1Ç:Vxz\u0007iF\b\u00947rå\u0097ýRd\u009bU\u00adÍ \u0083î\u0019\u0082\u001f¯w \u001eWÆnh¬¬¡ú·JgÖ¾^\u0083¸ÏÚ\b¾\u0083\u008fuøt]½\bÜ\u007fÎim8Ð#\r\u009c-\u001d\u008aÐÒ\u0087\u0018j\u0084S6÷ÇÓÝ%ìEÏ\u008cåð\u0003\u0018^\u0084\u0004ãdÖì\u001b\u0012\bzÚÄÖñý\u0092\bN\u000eJ\f²½)ã{ìÐf§\u0004FÛvAk]ÿ§Z\\éÒ¨¡Z\u009dÖ\u0094ïúªµ¹K\u0099iDï.y\\¬![\rz7\nÈ\u0086\u009c\rÎYb\u001aS³;am\u0018\u0093³\u007fîMg6\u008a\u0085«\u0097K\u008e\u0087\u0012ß\u001f\\(ø4m[\u0014\n\u0092Æ#ZhÂ\u0017\u0010lf?û¢ËÎ\u007fè£".getBytes("ISO_8859_1");
        byte[] bytes2 = "E\u0015r\u0088']óR".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -663211818;
                    break;
                case 1:
                    i = 868759765;
                    break;
                case 2:
                    i = 1143955738;
                    break;
                case 3:
                    i = -1912716861;
                    break;
                case 4:
                    i = -893400916;
                    break;
                case 5:
                    i = 1762637072;
                    break;
                case 6:
                    i = -1732450906;
                    break;
                case 7:
                    i = -1114394559;
                    break;
                case 8:
                    i = 2048666886;
                    break;
                case 9:
                    i = 1352407580;
                    break;
                case 10:
                    i = -2030594568;
                    break;
                case 11:
                    i = 737150556;
                    break;
                case 12:
                    i = 980166992;
                    break;
                case 13:
                    i = -84765225;
                    break;
                case 14:
                    i = 870909295;
                    break;
                case 15:
                    i = 1943250734;
                    break;
                case 16:
                    i = 399597316;
                    break;
                case 17:
                    i = -312888602;
                    break;
                case 18:
                    i = -96609781;
                    break;
                case 19:
                    i = 768794776;
                    break;
                case 20:
                    i = 1385891367;
                    break;
                case 21:
                    i = -1852372748;
                    break;
                case 22:
                    i = -294087087;
                    break;
                case 23:
                    i = 93892372;
                    break;
                case 24:
                    i = 1434722131;
                    break;
                case 25:
                    i = -301106269;
                    break;
                case 26:
                    i = -1440217293;
                    break;
                case 27:
                    i = 1011354631;
                    break;
                case 28:
                    i = -1998941594;
                    break;
                case 29:
                    i = 128948746;
                    break;
                case 30:
                    i = 592403121;
                    break;
                case 31:
                    i = -1809103000;
                    break;
                case 32:
                    i = 781631254;
                    break;
                case 33:
                    i = -1168180751;
                    break;
                case 34:
                    i = 1804215883;
                    break;
                case 35:
                    i = 145263129;
                    break;
                case 36:
                    i = 968983315;
                    break;
                case 37:
                    i = -997552854;
                    break;
                case 38:
                    i = -363407123;
                    break;
                case 39:
                    i = 2037227199;
                    break;
                case 40:
                    i = 1090567351;
                    break;
                case 41:
                    i = -177509632;
                    break;
                case 42:
                    i = 328621344;
                    break;
                case 43:
                    i = -1338741077;
                    break;
                case 44:
                    i = 251708720;
                    break;
                case 45:
                    i = 861958342;
                    break;
                case 46:
                    i = -688388167;
                    break;
                case 47:
                    i = -1197144247;
                    break;
                case 48:
                    i = 1576238759;
                    break;
                case 49:
                    i = -1898005841;
                    break;
                case 50:
                    i = 1794433161;
                    break;
                case 51:
                    i = 686879543;
                    break;
                case 52:
                    i = 1405340302;
                    break;
                case 53:
                    i = 125170635;
                    break;
                case 54:
                    i = -2039607478;
                    break;
                case 55:
                    i = -1290847443;
                    break;
                case 56:
                    i = -718886113;
                    break;
                case 57:
                    i = -1731934749;
                    break;
                case 58:
                    i = 993392091;
                    break;
                case 59:
                    i = -1858114078;
                    break;
                case 60:
                    i = -1667147106;
                    break;
                case 61:
                    i = -1238688263;
                    break;
                case 62:
                    i = 436474969;
                    break;
                case 63:
                    i = 1072524888;
                    break;
                case 64:
                    i = -1305607192;
                    break;
                case 65:
                    i = -2100497559;
                    break;
                case 66:
                    i = 30410837;
                    break;
                case 67:
                    i = -1837695479;
                    break;
                case 68:
                    i = -828439490;
                    break;
                case 69:
                    i = -648951558;
                    break;
                case 70:
                    i = 1771048197;
                    break;
                case 71:
                    i = -756077550;
                    break;
                case 72:
                    i = -310716441;
                    break;
                case 73:
                    i = -117826721;
                    break;
                case 74:
                    i = 1209783530;
                    break;
                case 75:
                    i = 101393211;
                    break;
                case 76:
                    i = -1089925056;
                    break;
                case 77:
                    i = 1566928809;
                    break;
                case 78:
                    i = 851229374;
                    break;
                case 79:
                    i = 254218523;
                    break;
                case 80:
                    i = 1693123189;
                    break;
                case 81:
                    i = -1460093937;
                    break;
                case 82:
                    i = 1543541369;
                    break;
                case 83:
                    i = -1274474987;
                    break;
                case 84:
                    i = 1545668866;
                    break;
                case 85:
                    i = 2021543824;
                    break;
                case 86:
                    i = -906717137;
                    break;
                case 87:
                    i = -833581;
                    break;
                case 88:
                    i = 1242005403;
                    break;
                case 89:
                    i = -1634368902;
                    break;
                case 90:
                    i = 692207702;
                    break;
                case 91:
                    i = 1358286947;
                    break;
                case 92:
                    i = -1931158961;
                    break;
                case 93:
                    i = 1746521962;
                    break;
                case 94:
                    i = -637537308;
                    break;
                case 95:
                    i = 881057516;
                    break;
                case 96:
                    i = -1772845268;
                    break;
                case 97:
                    i = -1123148640;
                    break;
                case 98:
                    i = 1067709825;
                    break;
                case 99:
                    i = -665365032;
                    break;
                case 100:
                    i = -1133482107;
                    break;
                case 101:
                    i = -586004093;
                    break;
                case 102:
                    i = -1884815230;
                    break;
                case 103:
                    i = 636020595;
                    break;
                case 104:
                    i = 5587650;
                    break;
                case 105:
                    i = 406217992;
                    break;
                case 106:
                    i = -1504687922;
                    break;
                case 107:
                    i = 7482322;
                    break;
                case 108:
                    i = 1404826471;
                    break;
                case 109:
                    i = -832565973;
                    break;
                case 110:
                    i = 653330729;
                    break;
                case 111:
                    i = -1563267493;
                    break;
                case 112:
                    i = -567998346;
                    break;
                case 113:
                    i = -1783900329;
                    break;
                case 114:
                    i = -113655813;
                    break;
                case 115:
                    i = -888790039;
                    break;
                case 116:
                    i = 985176512;
                    break;
                case 117:
                    i = 612223705;
                    break;
                case 118:
                    i = 800959672;
                    break;
                case 119:
                    i = 2003581146;
                    break;
                case 120:
                    i = 1556624071;
                    break;
                case 121:
                    i = 1267815547;
                    break;
                case 122:
                    i = 1902467437;
                    break;
                case 123:
                    i = 638825287;
                    break;
                case 124:
                    i = -670175628;
                    break;
                case 125:
                    i = 1351234628;
                    break;
                case 126:
                    i = 132982113;
                    break;
                case 127:
                    i = 721377231;
                    break;
                case 128:
                    i = 1972795229;
                    break;
                case 129:
                    i = -2020786706;
                    break;
                case 130:
                    i = -447668326;
                    break;
                case 131:
                    i = 653539830;
                    break;
                case 132:
                    i = -319174178;
                    break;
                case 133:
                    i = 1803618189;
                    break;
                case 134:
                    i = -112808792;
                    break;
                case 135:
                    i = 2017692540;
                    break;
                case 136:
                    i = 358671144;
                    break;
                case 137:
                    i = 1174656578;
                    break;
                case 138:
                    i = -2098672860;
                    break;
                case 139:
                    i = -1454440833;
                    break;
                case 140:
                    i = 420790675;
                    break;
                case 141:
                    i = -349874618;
                    break;
                case 142:
                    i = 566485630;
                    break;
                case 143:
                    i = 411727956;
                    break;
                case 144:
                    i = -80392189;
                    break;
                case 145:
                    i = 650641049;
                    break;
                case 146:
                    i = 12221136;
                    break;
                case 147:
                    i = 45422323;
                    break;
                case 148:
                    i = -939708103;
                    break;
                case 149:
                    i = 1400317697;
                    break;
                case 150:
                    i = -854832610;
                    break;
                case 151:
                    i = -1792105158;
                    break;
                case 152:
                    i = -287212398;
                    break;
                case 153:
                    i = -1715718852;
                    break;
                case 154:
                    i = 1214083952;
                    break;
                case 155:
                    i = 183372122;
                    break;
                case 156:
                    i = -919938636;
                    break;
                case 157:
                    i = -1932631773;
                    break;
                case 158:
                    i = 775150092;
                    break;
                case 159:
                    i = 368070379;
                    break;
                case 160:
                    i = 295151539;
                    break;
                case 161:
                    i = 320730168;
                    break;
                case 162:
                    i = 675084725;
                    break;
                case 163:
                    i = -264287504;
                    break;
                case 164:
                    i = -663945405;
                    break;
                case 165:
                    i = -1342893966;
                    break;
                case 166:
                    i = 2030998798;
                    break;
                case 167:
                    i = -1909847007;
                    break;
                case 168:
                    i = 894879000;
                    break;
                case 169:
                    i = -1804250548;
                    break;
                case 170:
                    i = 1866019466;
                    break;
                case 171:
                    i = 775456917;
                    break;
                case 172:
                    i = -338351228;
                    break;
                case 173:
                    i = 718990304;
                    break;
                case 174:
                    i = 850082187;
                    break;
                case 175:
                    i = 1040662285;
                    break;
                case 176:
                    i = 1509440997;
                    break;
                case 177:
                    i = -1134364399;
                    break;
                case 178:
                    i = -254797073;
                    break;
                case 179:
                    i = -2066824366;
                    break;
                case 180:
                    i = 839937911;
                    break;
                case 181:
                    i = 431766341;
                    break;
                case 182:
                    i = 818345871;
                    break;
                case 183:
                    i = 942037542;
                    break;
                case 184:
                    i = -1459275166;
                    break;
                case 185:
                    i = -590974467;
                    break;
                case 186:
                    i = 1421903744;
                    break;
                case 187:
                    i = -53462864;
                    break;
                case 188:
                    i = 1248936129;
                    break;
                case 189:
                    i = -1848245316;
                    break;
                case 190:
                    i = 676087861;
                    break;
                case 191:
                    i = 2136010452;
                    break;
                case 192:
                    i = -1951036338;
                    break;
                case 193:
                    i = 1274459039;
                    break;
                case 194:
                    i = 1096367665;
                    break;
                case 195:
                    i = -570745398;
                    break;
                case 196:
                    i = 1714150790;
                    break;
                case 197:
                    i = 1677820526;
                    break;
                case 198:
                    i = -617692750;
                    break;
                case 199:
                    i = 1530105367;
                    break;
                case 200:
                    i = -1061545884;
                    break;
                case 201:
                    i = 1124536008;
                    break;
                case 202:
                    i = 1676024455;
                    break;
                case 203:
                    i = -96392206;
                    break;
                case 204:
                    i = -1333311081;
                    break;
                case 205:
                    i = -1898905224;
                    break;
                case 206:
                    i = -298450063;
                    break;
                case 207:
                    i = -1237350511;
                    break;
                case 208:
                    i = -1447765820;
                    break;
                case 209:
                    i = 542270685;
                    break;
                case 210:
                    i = 384646038;
                    break;
                case 211:
                    i = -654182747;
                    break;
                case 212:
                    i = -1845177631;
                    break;
                case 213:
                    i = 822603963;
                    break;
                case 214:
                    i = 797555564;
                    break;
                case 215:
                    i = -1306502742;
                    break;
                case 216:
                    i = 1652584008;
                    break;
                case 217:
                    i = -758732437;
                    break;
                case 218:
                    i = -366063174;
                    break;
                case 219:
                    i = 474356605;
                    break;
                case 220:
                    i = 549465249;
                    break;
                case 221:
                    i = 1317558217;
                    break;
                case 222:
                    i = -1626298683;
                    break;
                case 223:
                    i = 594481873;
                    break;
                case 224:
                    i = -1767292899;
                    break;
                case 225:
                    i = -2018853580;
                    break;
                case 226:
                    i = 479587234;
                    break;
                case 227:
                    i = -247121508;
                    break;
                case 228:
                    i = 1451890316;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 588223010;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -638273475;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1351446012;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1941581303;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1910019647;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 748085042;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 2093005469;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1937741788;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 257712224;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1562493642;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 584238590;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1992372818;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1499091457;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -6570819;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -84053515;
                    break;
                case 244:
                    i = 1243594925;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1721255332;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 548938189;
                    break;
                case 247:
                    i = -193670050;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -509789147;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1712074604;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -981314995;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1167720312;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 270666678;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -2095173172;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 370094949;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1222004191;
                    break;
                default:
                    i = 556368316;
                    break;
            }
            int i3 = i2;
            i2++;
            bytes[i3] = (byte) i;
        } while (i2 != length);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes2)), new IvParameterSpec(new byte[8]));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        int length2 = bArrDoFinal.length;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.reset();
        int i4 = length2 - 32;
        messageDigest.update(bArrDoFinal, 0, i4);
        byte[] bArrDigest = messageDigest.digest();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        do {
            i6 |= bArrDoFinal[i4 + i5] ^ bArrDigest[i5];
            i5++;
        } while (i5 != 32);
        if (i6 == 0) {
            Object[] objArr = new Object[40];
            uW = objArr;
            int i8 = 0;
            do {
                int i9 = i8;
                int i10 = i8 + 1;
                int i11 = i10 + 1;
                int i12 = (bArrDoFinal[i9] & 255) | ((bArrDoFinal[i10] & 255) << 8);
                byte[] bArr = new byte[i12];
                System.arraycopy(bArrDoFinal, i11, bArr, 0, i12);
                i8 = i11 + i12;
                int i13 = i7;
                i7++;
                objArr[i13] = new String(bArr, "UTF-8").intern();
            } while (i8 != i4);
        }
        O = new C0031b();
        uF = new ArrayList();
    }

    public void pJ(Runnable runnable, EnumC0181d mode) {
        uF.add(new F(runnable, mode));
    }

    public void pP(Color color, Color backgroundColor, float scale, float speed, float opacity, boolean worldSpace) {
        if (uS == null || uS.getShaderEffect() == null) {
            pQ();
            if (uS == null || uS.getShaderEffect() == null) {
                return;
            }
        }
        RenderSystem.assertOnRenderThreadOrInit();
        class_276 class_276VarMethod_1522 = class_310.method_1551().method_1522();
        a.a.a.a.c.c shaderEffect = uS.getShaderEffect();
        try {
            shaderEffect.mxClient$addHook((String) pZ((char) (-1101332480)), class_276VarMethod_1522);
        } catch (Exception e) {
        }
        class_276 class_276VarMethod_1264 = shaderEffect.method_1264((String) pZ((char) 1968308225));
        if (class_276VarMethod_1264 == null) {
            return;
        }
        float fB = (O.b() / 5.0f) * speed * 0.004f;
        uS.setUniformValue((String) pZ((char) (-280363006)), opacity);
        uS.setUniformValue((String) pZ((char) 1610678275), color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
        uS.setUniformValue((String) pZ((char) 153878532), backgroundColor.getRed() / 255.0f, backgroundColor.getGreen() / 255.0f, backgroundColor.getBlue() / 255.0f, backgroundColor.getAlpha() / 255.0f);
        uS.setUniformValue((String) pZ((char) (-1774125051)), Bh.method_22683().method_4486(), Bh.method_22683().method_4502());
        uS.setUniformValue((String) pZ((char) 2023620614), 0.0f, 0.0f);
        uS.setUniformValue((String) pZ((char) (-1199046649)), worldSpace ? 1.0f : 0.0f);
        class_4184 class_4184VarMethod_19418 = Bh.field_1773.method_19418();
        if (class_4184VarMethod_19418 != null) {
            Vector3f vector3f = new Vector3f(class_4184VarMethod_19418.method_19335());
            Vector3f vector3f2 = new Vector3f(class_4184VarMethod_19418.method_19336());
            Vector3f vector3fNormalize = new Vector3f(vector3f).cross(vector3f2).normalize();
            uS.setUniformValue((String) pZ((char) (-1428094968)), vector3f.x, vector3f.y, vector3f.z);
            uS.setUniformValue((String) pZ((char) 1045692425), vector3fNormalize.x, vector3fNormalize.y, vector3fNormalize.z);
            uS.setUniformValue((String) pZ((char) (-961609718)), vector3f2.x, vector3f2.y, vector3f2.z);
        }
        uS.setUniformValue((String) pZ((char) 1065418763), (float) Math.toRadians(((Integer) Bh.field_1690.method_41808().method_41753()).intValue()));
        uS.setUniformValue((String) pZ((char) 1373437964), scale);
        uS.setUniformValue((String) pZ((char) (-130482163)), fB);
        uS.render(Bh.method_60646().method_60637(true));
        class_276VarMethod_1522.method_1235(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA, GlStateManager.class_4535.ZERO, GlStateManager.class_4534.ONE);
        RenderSystem.backupProjectionMatrix();
        class_276VarMethod_1264.method_22594(class_276VarMethod_1264.field_1482, class_276VarMethod_1264.field_1481, false);
        RenderSystem.restoreProjectionMatrix();
        RenderSystem.disableBlend();
    }

    public ManagedShaderEffect pM(@NotNull EnumC0181d mode) {
        switch (mode.ordinal()) {
            case 1:
                return uN;
            case 2:
                return uO;
            case 3:
                return uP;
            case 4:
                return uQ;
            case 5:
                return uR;
            default:
                return uM;
        }
    }

    public void pK() {
        try {
            uF.forEach(t -> {
                pL(t.ai(), t.aj());
            });
            List list = uF;
        } finally {
            uF.clear();
        }
    }

    public boolean pR() {
        if (uO != null && uN != null && uM != null && uQ != null && uR != null && uI != null && uH != null && uG != null && uK != null && uL != null && this.uU != null) {
            return false;
        }
        if (Bh.method_1522() == null) {
            return true;
        }
        this.uV = false;
        this.uU = new B(Bh.method_1522().field_1482, Bh.method_1522().field_1481);
        pQ();
        return true;
    }

    public ManagedShaderEffect pN(@NotNull EnumC0181d mode) {
        switch (mode.ordinal()) {
            case 1:
                return uH;
            case 2:
                return uI;
            case 3:
                return uJ;
            case 4:
                return uK;
            case 5:
                return uL;
            default:
                return uG;
        }
    }

    public void pL(Runnable runnable, EnumC0181d mode) {
        if (pR()) {
            return;
        }
        RenderSystem.assertOnRenderThreadOrInit();
        class_276 class_276VarMethod_1522 = class_310.method_1551().method_1522();
        if (this.uU.field_1482 != class_276VarMethod_1522.field_1482 || this.uU.field_1481 != class_276VarMethod_1522.field_1481) {
            this.uU.method_1234(class_276VarMethod_1522.field_1482, class_276VarMethod_1522.field_1481, false);
        }
        GlStateManager._glBindFramebuffer(36009, this.uU.field_1476);
        this.uU.method_1235(true);
        runnable.run();
        this.uU.method_1240();
        GlStateManager._glBindFramebuffer(36009, class_276VarMethod_1522.field_1476);
        class_276VarMethod_1522.method_1235(false);
        ManagedShaderEffect managedShaderEffectPM = pM(mode);
        a.a.a.a.c.c shaderEffect = managedShaderEffectPM.getShaderEffect();
        if (shaderEffect != null) {
            shaderEffect.mxClient$addHook((String) pZ((char) (-1856503808)), this.uU);
            class_276 class_276VarMethod_1264 = shaderEffect.method_1264((String) pZ((char) 1425866753));
            if (class_276VarMethod_1264 == null) {
                return;
            }
            pO(mode, managedShaderEffectPM);
            this.uU.method_1230(false);
            class_276VarMethod_1522.method_1235(false);
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA, GlStateManager.class_4535.ZERO, GlStateManager.class_4534.ONE);
            RenderSystem.backupProjectionMatrix();
            class_276VarMethod_1264.method_22594(class_276VarMethod_1264.field_1482, class_276VarMethod_1264.field_1481, false);
            RenderSystem.restoreProjectionMatrix();
            RenderSystem.disableBlend();
        }
    }

    public void pO(EnumC0181d shader, ManagedShaderEffect effect) {
        a.a.a.b.a.a.f.w wVar = a.a.a.b.a.a.f.w.HT;
        Color colorA = wVar.iq.a();
        this.uT = (O.b() / 5.0f) * wVar.ad.P() * 0.004f;
        switch (shader.ordinal()) {
            case 0:
                effect.setUniformValue((String) pZ((char) (-1714225150)), colorA.getAlpha() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-426573793)), wVar.lF.P() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-1599602673)), wVar.lY.P());
                effect.setUniformValue((String) pZ((char) 522780688), wVar.HW.P());
                effect.setUniformValue((String) pZ((char) (-61341679)), wVar.HV.P());
                effect.setUniformValue((String) pZ((char) 455409682), wVar.HU.P());
                effect.setUniformValue((String) pZ((char) 1763377184), colorA.getRed() / 255.0f, colorA.getGreen() / 255.0f, colorA.getBlue() / 255.0f);
                effect.setUniformValue((String) pZ((char) 1692336147), Bh.method_22683().method_4486(), Bh.method_22683().method_4502());
                effect.render(Bh.method_60646().method_60637(true));
                break;
            case 1:
                effect.setUniformValue((String) pZ((char) 253952021), colorA.getAlpha() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-973996017)), wVar.lY.P());
                effect.setUniformValue((String) pZ((char) (-359923696)), wVar.HW.P());
                effect.setUniformValue((String) pZ((char) (-342687727)), wVar.HV.P());
                effect.setUniformValue((String) pZ((char) 2078277650), wVar.HU.P());
                effect.setUniformValue((String) pZ((char) (-1402077162)), wVar.Ia.a().getRed() / 255.0f, wVar.Ia.a().getGreen() / 255.0f, wVar.Ia.a().getBlue() / 255.0f, wVar.Ia.a().getAlpha() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-276496361)), wVar.Ib.a().getRed() / 255.0f, wVar.Ib.a().getGreen() / 255.0f, wVar.Ib.a().getBlue() / 255.0f);
                effect.setUniformValue((String) pZ((char) 2145255448), wVar.Ic.a().getRed() / 255.0f, wVar.Ic.a().getGreen() / 255.0f, wVar.Ic.a().getBlue() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-1927413735)), (int) wVar.HZ.O());
                effect.setUniformValue((String) pZ((char) 2011299859), Bh.method_22683().method_4486(), Bh.method_22683().method_4502());
                effect.setUniformValue((String) pZ((char) 1794179092), this.uT);
                effect.render(Bh.method_60646().method_60637(true));
                break;
            case 2:
                effect.setUniformValue((String) pZ((char) 1790181390), colorA.getAlpha() / 255.0f);
                effect.setUniformValue((String) pZ((char) 1311637530), wVar.Ia.a().getRed() / 255.0f, wVar.Ia.a().getGreen() / 255.0f, wVar.Ia.a().getBlue() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-763822053)), wVar.Ib.a().getRed() / 255.0f, wVar.Ib.a().getGreen() / 255.0f, wVar.Ib.a().getBlue() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-1225064420)), wVar.Ic.a().getRed() / 255.0f, wVar.Ic.a().getGreen() / 255.0f, wVar.Ic.a().getBlue() / 255.0f);
                effect.setUniformValue((String) pZ((char) 1169293341), wVar.Id.a().getRed() / 255.0f, wVar.Id.a().getGreen() / 255.0f, wVar.Id.a().getBlue() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-1147273186)), wVar.HY.P() * 300.0f);
                effect.setUniformValue((String) pZ((char) 460849167), wVar.lY.P());
                effect.setUniformValue((String) pZ((char) (-133693424)), wVar.HW.P());
                effect.setUniformValue((String) pZ((char) 574095377), wVar.HV.P());
                effect.setUniformValue((String) pZ((char) (-237043694)), wVar.HU.P());
                effect.setUniformValue((String) pZ((char) (-817823725)), Bh.method_22683().method_4486(), Bh.method_22683().method_4502());
                effect.setUniformValue((String) pZ((char) (-1463156716)), this.uT * 300.0f);
                effect.render(Bh.method_60646().method_60637(true));
                break;
            case 3:
                effect.setUniformValue((String) pZ((char) 1758920736), colorA.getRed() / 255.0f, colorA.getGreen() / 255.0f, colorA.getBlue() / 255.0f, colorA.getAlpha() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-2042560497)), wVar.lY.P());
                effect.setUniformValue((String) pZ((char) (-473038832)), wVar.HW.P());
                effect.setUniformValue((String) pZ((char) 639696913), wVar.HV.P());
                effect.setUniformValue((String) pZ((char) 198574098), wVar.HU.P());
                effect.setUniformValue((String) pZ((char) (-1601765357)), Bh.method_22683().method_4486(), Bh.method_22683().method_4502());
                effect.setUniformValue((String) pZ((char) 1510408212), this.uT);
                effect.render(Bh.method_60646().method_60637(true));
                break;
            case 4:
                effect.setUniformValue((String) pZ((char) 360185858), colorA.getAlpha() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-1004011505)), wVar.lY.P());
                effect.setUniformValue((String) pZ((char) 785317904), wVar.HW.P());
                effect.setUniformValue((String) pZ((char) 899285009), wVar.HV.P());
                effect.setUniformValue((String) pZ((char) 1232207890), wVar.HU.P());
                effect.setUniformValue((String) pZ((char) (-249233389)), Bh.method_22683().method_4486(), Bh.method_22683().method_4502());
                effect.setUniformValue((String) pZ((char) 2003697684), this.uT);
                effect.render(Bh.method_60646().method_60637(true));
                break;
            case 5:
                effect.setUniformValue((String) pZ((char) 1617821710), colorA.getAlpha() / 255.0f);
                effect.setUniformValue((String) pZ((char) (-372178929)), wVar.lY.P());
                effect.setUniformValue((String) pZ((char) 1085145104), wVar.HW.P());
                effect.setUniformValue((String) pZ((char) (-1856765935)), wVar.HV.P());
                effect.setUniformValue((String) pZ((char) (-383909870)), wVar.HU.P());
                effect.setUniformValue((String) pZ((char) (-1694629869)), Bh.method_22683().method_4486(), Bh.method_22683().method_4502());
                effect.setUniformValue((String) pZ((char) (-1823211500)), this.uT);
                effect.render(Bh.method_60646().method_60637(true));
                break;
        }
    }

    public void pQ() {
        if (this.uV) {
            return;
        }
        this.uV = true;
        uM = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) (-1412890591))));
        uN = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) (-568524766))));
        uO = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) (-1210843101))));
        uP = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) (-1397227484))));
        uQ = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) 2137063461)));
        uR = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) (-2070872026))));
        uS = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) 439091239)));
        uG = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) (-179109855))), managedShaderEffect -> {
            a.a.a.a.c.c shaderEffect = managedShaderEffect.getShaderEffect();
            if (shaderEffect == null) {
                return;
            }
            shaderEffect.mxClient$addHook((String) pZ((char) 1097203712), Bh.field_1769.method_22990());
            shaderEffect.mxClient$addHook((String) pZ((char) (-1496055807)), Bh.field_1769.method_22990());
        });
        uH = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) 599654434)), managedShaderEffect2 -> {
            a.a.a.a.c.c shaderEffect = managedShaderEffect2.getShaderEffect();
            if (shaderEffect == null) {
                return;
            }
            shaderEffect.mxClient$addHook((String) pZ((char) 1595408384), Bh.field_1769.method_22990());
            shaderEffect.mxClient$addHook((String) pZ((char) (-842989567)), Bh.field_1769.method_22990());
        });
        uI = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) 1974206499)), managedShaderEffect3 -> {
            a.a.a.a.c.c shaderEffect = managedShaderEffect3.getShaderEffect();
            if (shaderEffect == null) {
                return;
            }
            shaderEffect.mxClient$addHook((String) pZ((char) (-1296302080)), Bh.field_1769.method_22990());
            shaderEffect.mxClient$addHook((String) pZ((char) (-1658650623)), Bh.field_1769.method_22990());
        });
        uJ = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) 1544486948)), managedShaderEffect4 -> {
            a.a.a.a.c.c shaderEffect = managedShaderEffect4.getShaderEffect();
            if (shaderEffect == null) {
                return;
            }
            shaderEffect.mxClient$addHook((String) pZ((char) (-70975488)), Bh.field_1769.method_22990());
            shaderEffect.mxClient$addHook((String) pZ((char) 436666369), Bh.field_1769.method_22990());
        });
        uK = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) (-1622867931))), managedShaderEffect5 -> {
            a.a.a.a.c.c shaderEffect = managedShaderEffect5.getShaderEffect();
            if (shaderEffect == null) {
                return;
            }
            shaderEffect.mxClient$addHook((String) pZ((char) (-577110016)), Bh.field_1769.method_22990());
            shaderEffect.mxClient$addHook((String) pZ((char) (-1751646207)), Bh.field_1769.method_22990());
        });
        uL = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) pZ((char) (-1348403162))), managedShaderEffect6 -> {
            a.a.a.a.c.c shaderEffect = managedShaderEffect6.getShaderEffect();
            if (shaderEffect == null) {
                return;
            }
            shaderEffect.mxClient$addHook((String) pZ((char) 410648576), Bh.field_1769.method_22990());
            shaderEffect.mxClient$addHook((String) pZ((char) 189267969), Bh.field_1769.method_22990());
        });
    }

    private static Object pZ(char c) {
        return ((Object[]) uW)[c];
    }
}
