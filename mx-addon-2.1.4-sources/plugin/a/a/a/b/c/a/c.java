package a.a.a.b.c.a;

import com.mojang.blaze3d.systems.RenderSystem;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_310;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/a/c.class */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f166a;
    private static final String n;
    private static final float[][] k;
    private static final float[][] l;
    private long j;
    private static final String m;
    static Object o;
    private int b = -1;
    private int c = -1;
    private int d = -1;
    private int e = -1;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private boolean i = false;

    static {
        int i;
        byte[] bytes = "óDñ$\u0017y6\u007f³ã\u0016u\u00976\u009b4æ.$\u009fU¤I6\u001a\b\u0012\u009eî\u0016QÜì&\u009a\f\u0005ÜÁ½TQ_\u001cº_W\u0097ó[c±á×,8ø}\u0087Hq\u001b¢DZD\u000f=\b,ì\u001bË\u001bE\u0080\u0007nOx\u0080_JrÇ+\u0082\u0091(µ¯\u008axm;\u009dä\u0007öI/ÓÚ\u0092Ëë\u0006\u0098\u008e\u0005\u009dMøøÕÄRa\u0087\u0013ð\f\u0004ç>a!éb²\by\"ø±/\u0018ÜË\u008f¸\u008aCÌç&¶\u0017\n\u0082Y\u0091ý\u0085\u008cQ\u00ad½d\u0003rc\u0082r\u0095)»\u00170Ú×³àØÞÞ|¯\b0µ\fÓÌï\u0090\u0092oïszP\u0093g\u008c¡\u00ad\u0085nzå`Ø\u001dÞ/ó\u00106º*/\u001d×ù\u00857\u0088¡dë[èå\tÍÍ\u009cu²õw¢'É@\u001cÜ0\u0096\u008ff1<¦DjØ#\u0086Ôp\u0019ê¸ÚEÞI\u0098 'Êë\u0098ò\fJA\u0096ß\u0015\u0015Þr\bþ\u0006-Ýäè¡\u0080\u0014\u0092Ç)\u0011þ1\u008cC;\u001f\u008a\u007fé×Ñ\u0090#!(\u0092B& Ñïp\u001f\u0017Cpm\u000ex|@ÕH\u008aî\u0098ý]ÕÈ³\u0080iô\u0087IÇPxËÈÜ3<\u0089è¬\u008d.»·±\\,\u001dôàL\u008c\u0088ù\u000eaµ\nëäwv°ç|Ã^\u0095¸Ä«\u0002ó¦\u0096\u0096\"(fìl³¸\u001cwæøÕ\u001biQÚè\n#\u0019O\u001c\u008aâ¾²¿qÉJ%Wº\u001a\u000b%\u0012C\u009f\u0010\u001b=I\u0088¼\u001aù\t^\u008fÖ®p\u0083%[4}õû#e\u009b/L_ÆÇÚk;\u0004j\tÐi²eçÐ0èjlc(®ç_\u009aDYØ\u0091ÌqvÄ¨\u0015ßwõÕÚYZQ\u008c\u0086\u0006#\u0082\u0019ä\u0007¦§\u0085FðÐ\u009fú\u0019¿0KPÙÏ,\u008eQÅ\tÑ\u0002\u0000\u0004\u0096\u0011ákd\u0015ß\u000bÂõ\u0003zô\u0080[þ)L\u0080\u0087r1/#Ë·?X\u001bí«ãévùS%<ù\u009b13*L\u0003yÝ\u0090\u000f¹\u009ctG\u0010\u0010CRÇ\u00ad\u0002`¡\u008b{<²©\u008f\u0085\u001f\u001d\u001b¨9Òv\u0006\u0010\u0007Ám\u0016È²ZÞ\u009fÑÖdÒpT±Îõ\u009fK\u00947}Ô\tÅØAD8ÏRÓCØ½¼\u008d\u0089\tc¸Tuf§ÄíYv\u0089â5kÔ±¶P\u001ez\u0087\u008eýL\u001bö ×\u0006¶\u0010K5\u0002\u008b»J\u008f)W\u0007³\u009dG73\u007f(¡)\u0002\u0093ÉÙUZ\u0093V÷ íyäZaDº]KOTÜÐ($PY\u0096%DW\u0002\r\u0010ì.\u0005gu®!_\u0086[c\u009c*\u0093ùÓ®Ô\u0013D\u009e\u0088\u009a\u001eiò<\u0088*ªN\u0089¢ ¹ÞÎÛ^¬¾zÔ\"PKÈÎ%%¯\u0012iÝ£\u0097#öq.Ô«\u0086RáOó9\u0099ºÁäÃÁÔ°\\\u0000\u0086_Lð±¸Â·=K*\u0017R¤Ó\u001e¦p[\u0088µ\u0089ëòÛ\u008cZ°\u0016ûÃ[<Èéê\u0098bA\u009faÅ8áÖ)KGÎ2~\u001c\u008fJC|\u0004#Á\u0005LÝ\u0094Nz×\u0018#ç\u008båªt\u00ad\u0018 µè\u0001\u0095dK\u008d#@ÏÜ ×aOG\u0081Ô\nÎÑ\u001fÏ³¢m\u008e8³@Â\u0088S\u0095".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0080Õ\u009a¤\f¹-Ê".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 638366977;
                    break;
                case 1:
                    i = 661708239;
                    break;
                case 2:
                    i = -390768653;
                    break;
                case 3:
                    i = -1416191896;
                    break;
                case 4:
                    i = 1079744327;
                    break;
                case 5:
                    i = -1812261383;
                    break;
                case 6:
                    i = 287743205;
                    break;
                case 7:
                    i = 1876266925;
                    break;
                case 8:
                    i = -1705516268;
                    break;
                case 9:
                    i = 1987048013;
                    break;
                case 10:
                    i = -200204496;
                    break;
                case 11:
                    i = 279142901;
                    break;
                case 12:
                    i = -67629933;
                    break;
                case 13:
                    i = 540254472;
                    break;
                case 14:
                    i = 1342973439;
                    break;
                case 15:
                    i = 2028605922;
                    break;
                case 16:
                    i = -2032068197;
                    break;
                case 17:
                    i = -1112473194;
                    break;
                case 18:
                    i = -1522674136;
                    break;
                case 19:
                    i = -512619284;
                    break;
                case 20:
                    i = 1308570244;
                    break;
                case 21:
                    i = 537860623;
                    break;
                case 22:
                    i = -1313986193;
                    break;
                case 23:
                    i = -1097889129;
                    break;
                case 24:
                    i = 1180255576;
                    break;
                case 25:
                    i = 1178614565;
                    break;
                case 26:
                    i = -294660193;
                    break;
                case 27:
                    i = -504078235;
                    break;
                case 28:
                    i = -1010685028;
                    break;
                case 29:
                    i = -1382436930;
                    break;
                case 30:
                    i = -1462423211;
                    break;
                case 31:
                    i = -2123345184;
                    break;
                case 32:
                    i = -982929562;
                    break;
                case 33:
                    i = 1369324342;
                    break;
                case 34:
                    i = 903938545;
                    break;
                case 35:
                    i = 1299663930;
                    break;
                case 36:
                    i = 896814311;
                    break;
                case 37:
                    i = -694887351;
                    break;
                case 38:
                    i = -1367222188;
                    break;
                case 39:
                    i = -941226821;
                    break;
                case 40:
                    i = -2081904039;
                    break;
                case 41:
                    i = -165119284;
                    break;
                case 42:
                    i = -1826065309;
                    break;
                case 43:
                    i = 1106437846;
                    break;
                case 44:
                    i = -1934750178;
                    break;
                case 45:
                    i = 803503814;
                    break;
                case 46:
                    i = 2066748352;
                    break;
                case 47:
                    i = 146954384;
                    break;
                case 48:
                    i = -498642638;
                    break;
                case 49:
                    i = 1949141795;
                    break;
                case 50:
                    i = -1969625231;
                    break;
                case 51:
                    i = 1609739118;
                    break;
                case 52:
                    i = -2018896077;
                    break;
                case 53:
                    i = -292241781;
                    break;
                case 54:
                    i = 755697911;
                    break;
                case 55:
                    i = -1713024742;
                    break;
                case 56:
                    i = 55202320;
                    break;
                case 57:
                    i = -547932922;
                    break;
                case 58:
                    i = -1978760003;
                    break;
                case 59:
                    i = 1540365858;
                    break;
                case 60:
                    i = -261207286;
                    break;
                case 61:
                    i = 851627541;
                    break;
                case 62:
                    i = 848525654;
                    break;
                case 63:
                    i = 1895481519;
                    break;
                case 64:
                    i = -1168128249;
                    break;
                case 65:
                    i = 55857449;
                    break;
                case 66:
                    i = -1262921178;
                    break;
                case 67:
                    i = 1513727844;
                    break;
                case 68:
                    i = -1286409561;
                    break;
                case 69:
                    i = -1343065016;
                    break;
                case 70:
                    i = 2138750157;
                    break;
                case 71:
                    i = 1979256144;
                    break;
                case 72:
                    i = -148624462;
                    break;
                case 73:
                    i = -1645445767;
                    break;
                case 74:
                    i = -571908443;
                    break;
                case 75:
                    i = 2000670737;
                    break;
                case 76:
                    i = 2090462161;
                    break;
                case 77:
                    i = 94003673;
                    break;
                case 78:
                    i = -944487860;
                    break;
                case 79:
                    i = 1077631234;
                    break;
                case 80:
                    i = -555201210;
                    break;
                case 81:
                    i = 1676124834;
                    break;
                case 82:
                    i = -321192662;
                    break;
                case 83:
                    i = -1000159823;
                    break;
                case 84:
                    i = 151516440;
                    break;
                case 85:
                    i = -370057612;
                    break;
                case 86:
                    i = 989835031;
                    break;
                case 87:
                    i = -1739526865;
                    break;
                case 88:
                    i = 1296721301;
                    break;
                case 89:
                    i = -915193796;
                    break;
                case 90:
                    i = 1174091617;
                    break;
                case 91:
                    i = 1599745879;
                    break;
                case 92:
                    i = 565312515;
                    break;
                case 93:
                    i = -1069136163;
                    break;
                case 94:
                    i = -2123527972;
                    break;
                case 95:
                    i = -2116291316;
                    break;
                case 96:
                    i = -986437249;
                    break;
                case 97:
                    i = 837785289;
                    break;
                case 98:
                    i = 1077827283;
                    break;
                case 99:
                    i = 9526514;
                    break;
                case 100:
                    i = 1332774739;
                    break;
                case 101:
                    i = 1399640375;
                    break;
                case 102:
                    i = -2019531798;
                    break;
                case 103:
                    i = -501640832;
                    break;
                case 104:
                    i = -204472374;
                    break;
                case 105:
                    i = -28404524;
                    break;
                case 106:
                    i = 527182505;
                    break;
                case 107:
                    i = -2054049918;
                    break;
                case 108:
                    i = -1364516512;
                    break;
                case 109:
                    i = 873016364;
                    break;
                case 110:
                    i = -3361154;
                    break;
                case 111:
                    i = 283980828;
                    break;
                case 112:
                    i = -951633829;
                    break;
                case 113:
                    i = -328295813;
                    break;
                case 114:
                    i = -2038178701;
                    break;
                case 115:
                    i = -1999279011;
                    break;
                case 116:
                    i = -261231890;
                    break;
                case 117:
                    i = -1446745758;
                    break;
                case 118:
                    i = 1522085181;
                    break;
                case 119:
                    i = -1014410798;
                    break;
                case 120:
                    i = -1017423048;
                    break;
                case 121:
                    i = 1562054072;
                    break;
                case 122:
                    i = -677818629;
                    break;
                case 123:
                    i = 230477056;
                    break;
                case 124:
                    i = -2114248595;
                    break;
                case 125:
                    i = 1035187007;
                    break;
                case 126:
                    i = 1648464905;
                    break;
                case 127:
                    i = -921740743;
                    break;
                case 128:
                    i = -1372814944;
                    break;
                case 129:
                    i = 1637661559;
                    break;
                case 130:
                    i = -2133980244;
                    break;
                case 131:
                    i = -1533056962;
                    break;
                case 132:
                    i = 139120054;
                    break;
                case 133:
                    i = -1552131220;
                    break;
                case 134:
                    i = -1927394140;
                    break;
                case 135:
                    i = 46206801;
                    break;
                case 136:
                    i = -406927433;
                    break;
                case 137:
                    i = -452720069;
                    break;
                case 138:
                    i = -934820348;
                    break;
                case 139:
                    i = 808707722;
                    break;
                case 140:
                    i = -651529177;
                    break;
                case 141:
                    i = 771667481;
                    break;
                case 142:
                    i = -1712170534;
                    break;
                case 143:
                    i = -627237986;
                    break;
                case 144:
                    i = -1089420415;
                    break;
                case 145:
                    i = -526975863;
                    break;
                case 146:
                    i = 1128689231;
                    break;
                case 147:
                    i = -1563948408;
                    break;
                case 148:
                    i = -537994464;
                    break;
                case 149:
                    i = 194101941;
                    break;
                case 150:
                    i = -35523746;
                    break;
                case 151:
                    i = 1015088253;
                    break;
                case 152:
                    i = -539683596;
                    break;
                case 153:
                    i = 1309475543;
                    break;
                case 154:
                    i = -960770563;
                    break;
                case 155:
                    i = -1627192307;
                    break;
                case 156:
                    i = 1743379538;
                    break;
                case 157:
                    i = 1025090814;
                    break;
                case 158:
                    i = 959690984;
                    break;
                case 159:
                    i = -1087739125;
                    break;
                case 160:
                    i = -2078211555;
                    break;
                case 161:
                    i = 1971495405;
                    break;
                case 162:
                    i = 1241953582;
                    break;
                case 163:
                    i = -450093298;
                    break;
                case 164:
                    i = -1693037788;
                    break;
                case 165:
                    i = -1702694844;
                    break;
                case 166:
                    i = 851336372;
                    break;
                case 167:
                    i = 1001494111;
                    break;
                case 168:
                    i = 1839342637;
                    break;
                case 169:
                    i = 1213128107;
                    break;
                case 170:
                    i = -424425277;
                    break;
                case 171:
                    i = -617632006;
                    break;
                case 172:
                    i = 531360404;
                    break;
                case 173:
                    i = 1047316229;
                    break;
                case 174:
                    i = 1361376931;
                    break;
                case 175:
                    i = -1957211460;
                    break;
                case 176:
                    i = -903012125;
                    break;
                case 177:
                    i = -1255898152;
                    break;
                case 178:
                    i = -630865734;
                    break;
                case 179:
                    i = 1255955085;
                    break;
                case 180:
                    i = 596471900;
                    break;
                case 181:
                    i = 1644937026;
                    break;
                case 182:
                    i = 656660427;
                    break;
                case 183:
                    i = -2067783289;
                    break;
                case 184:
                    i = 263681925;
                    break;
                case 185:
                    i = 1160329247;
                    break;
                case 186:
                    i = 843536356;
                    break;
                case 187:
                    i = -1491945695;
                    break;
                case 188:
                    i = 1354930333;
                    break;
                case 189:
                    i = 160406750;
                    break;
                case 190:
                    i = 779088833;
                    break;
                case 191:
                    i = -1695106982;
                    break;
                case 192:
                    i = -1945214231;
                    break;
                case 193:
                    i = -588489366;
                    break;
                case 194:
                    i = -1851214905;
                    break;
                case 195:
                    i = -975100555;
                    break;
                case 196:
                    i = -1703916877;
                    break;
                case 197:
                    i = -527048599;
                    break;
                case 198:
                    i = 988469680;
                    break;
                case 199:
                    i = -1311781813;
                    break;
                case 200:
                    i = -589513189;
                    break;
                case 201:
                    i = 795328581;
                    break;
                case 202:
                    i = 1470785270;
                    break;
                case 203:
                    i = 46534721;
                    break;
                case 204:
                    i = -1912549234;
                    break;
                case 205:
                    i = 1299390160;
                    break;
                case 206:
                    i = 103628440;
                    break;
                case 207:
                    i = -729205373;
                    break;
                case 208:
                    i = -992868300;
                    break;
                case 209:
                    i = 1282678763;
                    break;
                case 210:
                    i = 1108869952;
                    break;
                case 211:
                    i = 697462524;
                    break;
                case 212:
                    i = -663873936;
                    break;
                case 213:
                    i = 291318698;
                    break;
                case 214:
                    i = 1906971071;
                    break;
                case 215:
                    i = 2092848945;
                    break;
                case 216:
                    i = -620991519;
                    break;
                case 217:
                    i = -1218741074;
                    break;
                case 218:
                    i = -1915471471;
                    break;
                case 219:
                    i = 1604753717;
                    break;
                case 220:
                    i = -69205308;
                    break;
                case 221:
                    i = -1027598986;
                    break;
                case 222:
                    i = -471062792;
                    break;
                case 223:
                    i = 17556633;
                    break;
                case 224:
                    i = 1638390294;
                    break;
                case 225:
                    i = -1653392597;
                    break;
                case 226:
                    i = 2138605690;
                    break;
                case 227:
                    i = 2122545096;
                    break;
                case 228:
                    i = -971973998;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 239595432;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1940943087;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1812141355;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 710164243;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 401087654;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 822771361;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -135663985;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -198593296;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -227972232;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1776207378;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -182767509;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -862668859;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -551160242;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 2078837658;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1761782119;
                    break;
                case 244:
                    i = -1794573127;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 410207462;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 27475846;
                    break;
                case 247:
                    i = -1757616004;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1645617726;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 2038779615;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -665821366;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 2001221260;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 656739651;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 91388274;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 875174363;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -2006341682;
                    break;
                default:
                    i = -924243997;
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
            Object[] objArr = new Object[9];
            o = objArr;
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
        n = (String) f((char) (-1773142016));
        m = (String) f((char) 462880769);
        k = new float[][]{new float[]{0.02f, 0.05f, 0.18f}, new float[]{0.3f, 0.08f, 0.55f}};
        l = new float[][]{new float[]{0.16f, 0.03f, 0.22f}, new float[]{0.6f, 0.25f, 0.15f}};
    }

    public void c(int schemeIndex) {
        if (this.i) {
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            int iMethod_4489 = class_310VarMethod_1551.method_22683().method_4489();
            int iMethod_4506 = class_310VarMethod_1551.method_22683().method_4506();
            float fCurrentTimeMillis = (System.currentTimeMillis() - this.j) / 1000.0f;
            float[][] fArr = schemeIndex == 1 ? l : k;
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.enableBlend();
            GL20.glUseProgram(this.b);
            if (this.e >= 0) {
                GL20.glUniform1f(this.e, fCurrentTimeMillis);
            }
            if (this.f >= 0) {
                GL20.glUniform2f(this.f, iMethod_4489, iMethod_4506);
            }
            if (this.g >= 0) {
                GL20.glUniform4f(this.g, fArr[0][0], fArr[0][1], fArr[0][2], 1.0f);
            }
            if (this.h >= 0) {
                GL20.glUniform4f(this.h, fArr[1][0], fArr[1][1], fArr[1][2], 1.0f);
            }
            GL30.glBindVertexArray(this.c);
            GL11.glDrawArrays(4, 0, 6);
            GL30.glBindVertexArray(0);
            GL20.glUseProgram(0);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
        }
    }

    private int d(int type, String source) {
        int iGlCreateShader = GL20.glCreateShader(type);
        GL20.glShaderSource(iGlCreateShader, source);
        GL20.glCompileShader(iGlCreateShader);
        if (GL20.glGetShaderi(iGlCreateShader, 35713) == 0) {
            throw new RuntimeException("Shader compile error: " + GL20.glGetShaderInfoLog(iGlCreateShader));
        }
        return iGlCreateShader;
    }

    public static c a() {
        if (f166a == null) {
            f166a = new c();
        }
        return f166a;
    }

    private c() {
    }

    public void b() {
        if (this.i) {
            return;
        }
        try {
            int iD = d(35633, (String) f((char) (-1968963583)));
            int iD2 = d(35632, (String) f((char) (-324730880)));
            this.b = GL20.glCreateProgram();
            GL20.glAttachShader(this.b, iD);
            GL20.glAttachShader(this.b, iD2);
            GL20.glBindAttribLocation(this.b, 0, (String) f((char) 1916469250));
            GL20.glLinkProgram(this.b);
            if (GL20.glGetProgrami(this.b, 35714) == 0) {
                throw new RuntimeException("Shader link error: " + GL20.glGetProgramInfoLog(this.b));
            }
            GL20.glDeleteShader(iD);
            GL20.glDeleteShader(iD2);
            this.e = GL20.glGetUniformLocation(this.b, (String) f((char) (-1435369469)));
            this.f = GL20.glGetUniformLocation(this.b, (String) f((char) 2025193476));
            this.g = GL20.glGetUniformLocation(this.b, (String) f((char) (-1940783099)));
            this.h = GL20.glGetUniformLocation(this.b, (String) f((char) (-1220607994)));
            this.c = GL30.glGenVertexArrays();
            this.d = GL30.glGenBuffers();
            GL30.glBindVertexArray(this.c);
            GL30.glBindBuffer(34962, this.d);
            GL30.glBufferData(34962, new float[]{0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f}, 35044);
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
            GL30.glBindVertexArray(0);
            GL20.glUseProgram(this.b);
            e();
            GL20.glUseProgram(0);
            this.j = System.currentTimeMillis();
            this.i = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void e() {
        Matrix4f matrix4fOrtho = new Matrix4f().ortho(0.0f, 1.0f, 0.0f, 1.0f, -1.0f, 1.0f);
        Matrix4f matrix4fIdentity = new Matrix4f().identity();
        float[] fArr = new float[16];
        float[] fArr2 = new float[16];
        matrix4fOrtho.get(fArr);
        matrix4fIdentity.get(fArr2);
        int iGlGetUniformLocation = GL20.glGetUniformLocation(this.b, (String) f((char) (-1027670009)));
        int iGlGetUniformLocation2 = GL20.glGetUniformLocation(this.b, (String) f((char) 1273888776));
        if (iGlGetUniformLocation >= 0) {
            GL20.glUniformMatrix4fv(iGlGetUniformLocation, false, fArr);
        }
        if (iGlGetUniformLocation2 >= 0) {
            GL20.glUniformMatrix4fv(iGlGetUniformLocation2, false, fArr2);
        }
    }

    private static Object f(char c) {
        return ((Object[]) o)[c];
    }
}
