package a.a.a.a.a.b;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.MessageDigest;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/b/f.class */
public class f implements c {
    private final boolean c;
    private final int d;
    private final Class b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f27a;
    private Consumer e;
    static Object f;

    static {
        int i;
        byte[] bytes = "áí\u0001ÜÅÅÈÖ½\u0007²Ù]íõ\u00118Ú\u0091ºz\u008b\u0093J\u001a¦x~\u0088§Ì\u001eZ#xüÝÃÃ5\u0010N=\u0091\u0099µÿuHw\f^Raù%³\u0095³\u0013D©ÒÛ".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u000eSKN\ni\u0089¸".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 483381391;
                    break;
                case 1:
                    i = 218415216;
                    break;
                case 2:
                    i = -2024285;
                    break;
                case 3:
                    i = 948100746;
                    break;
                case 4:
                    i = -1362550637;
                    break;
                case 5:
                    i = -1060908185;
                    break;
                case 6:
                    i = -1208954849;
                    break;
                case 7:
                    i = -1687729577;
                    break;
                case 8:
                    i = -108651050;
                    break;
                case 9:
                    i = 1695398438;
                    break;
                case 10:
                    i = 999871556;
                    break;
                case 11:
                    i = 1335633241;
                    break;
                case 12:
                    i = 564459633;
                    break;
                case 13:
                    i = 1297958013;
                    break;
                case 14:
                    i = -1280708165;
                    break;
                case 15:
                    i = -589920768;
                    break;
                case 16:
                    i = 1083808317;
                    break;
                case 17:
                    i = -417729816;
                    break;
                case 18:
                    i = 919303491;
                    break;
                case 19:
                    i = -313669593;
                    break;
                case 20:
                    i = -605056370;
                    break;
                case 21:
                    i = -1254920465;
                    break;
                case 22:
                    i = -566372620;
                    break;
                case 23:
                    i = 350144111;
                    break;
                case 24:
                    i = 649472978;
                    break;
                case 25:
                    i = 2069483604;
                    break;
                case 26:
                    i = 1672371341;
                    break;
                case 27:
                    i = -685369351;
                    break;
                case 28:
                    i = -578532459;
                    break;
                case 29:
                    i = 980591977;
                    break;
                case 30:
                    i = -1932161069;
                    break;
                case 31:
                    i = -145038186;
                    break;
                case 32:
                    i = -1371087610;
                    break;
                case 33:
                    i = -882441327;
                    break;
                case 34:
                    i = -821994814;
                    break;
                case 35:
                    i = -852866245;
                    break;
                case 36:
                    i = 2095444216;
                    break;
                case 37:
                    i = -462998752;
                    break;
                case 38:
                    i = 1632052568;
                    break;
                case 39:
                    i = -210933286;
                    break;
                case 40:
                    i = -772158685;
                    break;
                case 41:
                    i = 1535419397;
                    break;
                case 42:
                    i = 657013020;
                    break;
                case 43:
                    i = 378696892;
                    break;
                case 44:
                    i = 1250595626;
                    break;
                case 45:
                    i = -1068808671;
                    break;
                case 46:
                    i = -365014839;
                    break;
                case 47:
                    i = -2093774841;
                    break;
                case 48:
                    i = -1133880723;
                    break;
                case 49:
                    i = 1762619313;
                    break;
                case 50:
                    i = -1491003352;
                    break;
                case 51:
                    i = -807663781;
                    break;
                case 52:
                    i = -882727989;
                    break;
                case 53:
                    i = -801771541;
                    break;
                case 54:
                    i = -606537202;
                    break;
                case 55:
                    i = 833074689;
                    break;
                case 56:
                    i = 225163756;
                    break;
                case 57:
                    i = 1578107446;
                    break;
                case 58:
                    i = -615738122;
                    break;
                case 59:
                    i = -1200293971;
                    break;
                case 60:
                    i = 1488281841;
                    break;
                case 61:
                    i = 1161636270;
                    break;
                case 62:
                    i = -312374070;
                    break;
                case 63:
                    i = 1997915763;
                    break;
                case 64:
                    i = 44941241;
                    break;
                case 65:
                    i = -165595740;
                    break;
                case 66:
                    i = 762627752;
                    break;
                case 67:
                    i = 75586301;
                    break;
                case 68:
                    i = 1554814451;
                    break;
                case 69:
                    i = 1914502096;
                    break;
                case 70:
                    i = -1810818913;
                    break;
                case 71:
                    i = 1992464356;
                    break;
                case 72:
                    i = -1766454907;
                    break;
                case 73:
                    i = -987987870;
                    break;
                case 74:
                    i = -998634623;
                    break;
                case 75:
                    i = 92120414;
                    break;
                case 76:
                    i = -198595736;
                    break;
                case 77:
                    i = 2079695014;
                    break;
                case 78:
                    i = 637748489;
                    break;
                case 79:
                    i = -1700176673;
                    break;
                case 80:
                    i = 1315404083;
                    break;
                case 81:
                    i = -1405195390;
                    break;
                case 82:
                    i = -1954242995;
                    break;
                case 83:
                    i = 1388277846;
                    break;
                case 84:
                    i = -1212284174;
                    break;
                case 85:
                    i = 787662688;
                    break;
                case 86:
                    i = 1808143605;
                    break;
                case 87:
                    i = 74475002;
                    break;
                case 88:
                    i = 2056385769;
                    break;
                case 89:
                    i = -290122471;
                    break;
                case 90:
                    i = 599655984;
                    break;
                case 91:
                    i = 2031539553;
                    break;
                case 92:
                    i = 249603621;
                    break;
                case 93:
                    i = -2064786160;
                    break;
                case 94:
                    i = 1244624622;
                    break;
                case 95:
                    i = -856193682;
                    break;
                case 96:
                    i = 675578027;
                    break;
                case 97:
                    i = 46843956;
                    break;
                case 98:
                    i = 450709935;
                    break;
                case 99:
                    i = 521294542;
                    break;
                case 100:
                    i = -105166915;
                    break;
                case 101:
                    i = 1549626204;
                    break;
                case 102:
                    i = -110974902;
                    break;
                case 103:
                    i = 371326254;
                    break;
                case 104:
                    i = -673470904;
                    break;
                case 105:
                    i = -249651143;
                    break;
                case 106:
                    i = 1049143;
                    break;
                case 107:
                    i = -106477797;
                    break;
                case 108:
                    i = -1356297187;
                    break;
                case 109:
                    i = -1776058056;
                    break;
                case 110:
                    i = 825190885;
                    break;
                case 111:
                    i = 79561679;
                    break;
                case 112:
                    i = 1476799244;
                    break;
                case 113:
                    i = 261962461;
                    break;
                case 114:
                    i = -670421167;
                    break;
                case 115:
                    i = -482281004;
                    break;
                case 116:
                    i = -977424026;
                    break;
                case 117:
                    i = 1359820480;
                    break;
                case 118:
                    i = -835387737;
                    break;
                case 119:
                    i = -760493053;
                    break;
                case 120:
                    i = -818277569;
                    break;
                case 121:
                    i = 707493573;
                    break;
                case 122:
                    i = 4646222;
                    break;
                case 123:
                    i = -445107824;
                    break;
                case 124:
                    i = -537300117;
                    break;
                case 125:
                    i = 1108684928;
                    break;
                case 126:
                    i = -1233976995;
                    break;
                case 127:
                    i = 1269183355;
                    break;
                case 128:
                    i = 324271378;
                    break;
                case 129:
                    i = -1221234357;
                    break;
                case 130:
                    i = -926694078;
                    break;
                case 131:
                    i = 200629545;
                    break;
                case 132:
                    i = -51228571;
                    break;
                case 133:
                    i = 951796598;
                    break;
                case 134:
                    i = 791807672;
                    break;
                case 135:
                    i = 827253912;
                    break;
                case 136:
                    i = -329596080;
                    break;
                case 137:
                    i = -1970071081;
                    break;
                case 138:
                    i = -356430926;
                    break;
                case 139:
                    i = 1698647637;
                    break;
                case 140:
                    i = -1608640412;
                    break;
                case 141:
                    i = -1224532962;
                    break;
                case 142:
                    i = 1768820140;
                    break;
                case 143:
                    i = 895491948;
                    break;
                case 144:
                    i = -996051010;
                    break;
                case 145:
                    i = -1787464934;
                    break;
                case 146:
                    i = -1974345195;
                    break;
                case 147:
                    i = -1401388796;
                    break;
                case 148:
                    i = -66271679;
                    break;
                case 149:
                    i = 619446765;
                    break;
                case 150:
                    i = -986922223;
                    break;
                case 151:
                    i = 1931872387;
                    break;
                case 152:
                    i = -1782471661;
                    break;
                case 153:
                    i = -1504872805;
                    break;
                case 154:
                    i = -1614686338;
                    break;
                case 155:
                    i = -1253248373;
                    break;
                case 156:
                    i = 758166061;
                    break;
                case 157:
                    i = -1888249630;
                    break;
                case 158:
                    i = 795448968;
                    break;
                case 159:
                    i = -1818130271;
                    break;
                case 160:
                    i = -1758992311;
                    break;
                case 161:
                    i = -941676198;
                    break;
                case 162:
                    i = 2099383316;
                    break;
                case 163:
                    i = -644708088;
                    break;
                case 164:
                    i = 1527648964;
                    break;
                case 165:
                    i = 326486530;
                    break;
                case 166:
                    i = 159488372;
                    break;
                case 167:
                    i = 301382790;
                    break;
                case 168:
                    i = 1345116358;
                    break;
                case 169:
                    i = -755841457;
                    break;
                case 170:
                    i = -1551923547;
                    break;
                case 171:
                    i = 1449005893;
                    break;
                case 172:
                    i = 1198244619;
                    break;
                case 173:
                    i = 217819159;
                    break;
                case 174:
                    i = 1011430339;
                    break;
                case 175:
                    i = 1745418965;
                    break;
                case 176:
                    i = 888421080;
                    break;
                case 177:
                    i = 39186737;
                    break;
                case 178:
                    i = 1116850142;
                    break;
                case 179:
                    i = -1131493774;
                    break;
                case 180:
                    i = 1818192521;
                    break;
                case 181:
                    i = -473207097;
                    break;
                case 182:
                    i = 1949672256;
                    break;
                case 183:
                    i = 1164335418;
                    break;
                case 184:
                    i = -494106797;
                    break;
                case 185:
                    i = -585172868;
                    break;
                case 186:
                    i = -1930823292;
                    break;
                case 187:
                    i = 1460822199;
                    break;
                case 188:
                    i = 1263461351;
                    break;
                case 189:
                    i = -699691273;
                    break;
                case 190:
                    i = 121918258;
                    break;
                case 191:
                    i = 1424284732;
                    break;
                case 192:
                    i = 1678296793;
                    break;
                case 193:
                    i = -1755042443;
                    break;
                case 194:
                    i = -2115180778;
                    break;
                case 195:
                    i = -1352414856;
                    break;
                case 196:
                    i = -129957446;
                    break;
                case 197:
                    i = 1946864026;
                    break;
                case 198:
                    i = -1333134423;
                    break;
                case 199:
                    i = 2140346538;
                    break;
                case 200:
                    i = -1483821317;
                    break;
                case 201:
                    i = 500778361;
                    break;
                case 202:
                    i = -299775563;
                    break;
                case 203:
                    i = 654725021;
                    break;
                case 204:
                    i = 1041733339;
                    break;
                case 205:
                    i = -1853923514;
                    break;
                case 206:
                    i = 546542095;
                    break;
                case 207:
                    i = 232685492;
                    break;
                case 208:
                    i = 1871913311;
                    break;
                case 209:
                    i = 1560597448;
                    break;
                case 210:
                    i = 698342936;
                    break;
                case 211:
                    i = -218140857;
                    break;
                case 212:
                    i = -242426867;
                    break;
                case 213:
                    i = 1590643649;
                    break;
                case 214:
                    i = 1560482528;
                    break;
                case 215:
                    i = -2112805223;
                    break;
                case 216:
                    i = -1715539915;
                    break;
                case 217:
                    i = -117455476;
                    break;
                case 218:
                    i = -1952131123;
                    break;
                case 219:
                    i = -1533989965;
                    break;
                case 220:
                    i = 705567075;
                    break;
                case 221:
                    i = -206336364;
                    break;
                case 222:
                    i = 219285664;
                    break;
                case 223:
                    i = -1987498374;
                    break;
                case 224:
                    i = -1976176464;
                    break;
                case 225:
                    i = -1762590998;
                    break;
                case 226:
                    i = -1583476496;
                    break;
                case 227:
                    i = -793316276;
                    break;
                case 228:
                    i = 550347582;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 315133631;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 467925731;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -330584158;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -415603702;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 230095442;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -147940225;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1445405815;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1738944299;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 517832886;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1932355636;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -187351332;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1771654500;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1332837676;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1543758185;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 937100066;
                    break;
                case 244:
                    i = 44657956;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1024779567;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -115492353;
                    break;
                case 247:
                    i = 1682568956;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 435644562;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1579326841;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -481528095;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 6251166;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1334576642;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1726486890;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -240567343;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1452859418;
                    break;
                default:
                    i = 31429808;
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
            Object[] objArr = new Object[2];
            f = objArr;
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
        try {
            f27a = MethodHandles.class.getDeclaredMethod((String) a((char) (-1699282944)), Class.class, MethodHandles.Lookup.class);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    @Override // a.a.a.a.a.b.c
    public Class b() {
        return this.b;
    }

    @Override // a.a.a.a.a.b.c
    public int c() {
        return this.d;
    }

    @Override // a.a.a.a.a.b.c
    public void a(Object event) {
        this.e.accept(event);
    }

    @Override // a.a.a.a.a.b.c
    public boolean d() {
        return this.c;
    }

    public f(d factory, Class klass, Object object, Method method) {
        MethodHandle methodHandleFindVirtual;
        MethodType methodType;
        this.b = method.getParameters()[0].getType();
        this.c = Modifier.isStatic(method.getModifiers());
        this.d = ((b) method.getAnnotation(b.class)).c();
        try {
            String name = method.getName();
            MethodHandles.Lookup lookupA = factory.a(f27a, klass);
            MethodType methodType2 = MethodType.methodType((Class<?>) Void.TYPE, method.getParameters()[0].getType());
            if (this.c) {
                methodHandleFindVirtual = lookupA.findStatic(klass, name, methodType2);
                methodType = MethodType.methodType(Consumer.class);
            } else {
                methodHandleFindVirtual = lookupA.findVirtual(klass, name, methodType2);
                methodType = MethodType.methodType((Class<?>) Consumer.class, (Class<?>) klass);
            }
            MethodHandle target = LambdaMetafactory.metafactory(lookupA, (String) a((char) 740950017), methodType, MethodType.methodType((Class<?>) Void.TYPE, (Class<?>) Object.class), methodHandleFindVirtual, methodType2).getTarget();
            this.e = (Consumer) (this.c ? (Object) target.invoke() : (Object) target.invoke(object));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static Object a(char c) {
        return ((Object[]) f)[c];
    }
}
