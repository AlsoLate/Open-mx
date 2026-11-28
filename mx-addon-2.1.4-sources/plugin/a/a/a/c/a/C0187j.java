package a.a.a.c.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1802;
import org.apache.commons.io.IOUtils;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: renamed from: a.a.a.c.a.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/j.class */
public class C0187j extends a.a.a.c.a {
    private final ArrayList o = new ArrayList();
    static Object p;

    public boolean G(String name) {
        return this.o.contains(name) || this.o.contains(name.replace((String) L((char) (-209453056)), (String) L((char) 1052639233)).replace((String) L((char) 282722306), (String) L((char) (-1809383423))));
    }

    public void F() {
        this.o.clear();
    }

    public void J() {
        try {
            File fileA = a((String) L((char) 647757827));
            if (!fileA.exists()) {
                I(class_1802.field_8598.method_7876());
                I(class_1802.field_8603.method_7876());
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(fileA);
            try {
                Iterator it = IOUtils.readLines(fileInputStream, StandardCharsets.UTF_8).iterator();
                while (it.hasNext()) {
                    I((String) it.next());
                }
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void I(String name) {
        ArrayList arrayList = this.o;
        String strReplace = name.replace((String) L((char) 484769792), (String) L((char) 270794753)).replace((String) L((char) (-1255079934)), (String) L((char) (-1423245311)));
        if (arrayList.contains(strReplace)) {
            return;
        }
        this.o.add(strReplace);
    }

    public void H(String name) {
        this.o.remove(name.replace((String) L((char) 973996032), (String) L((char) (-599195647))).replace((String) L((char) 1949302786), (String) L((char) (-1061552127))));
    }

    public void K() {
        try {
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(a((String) L((char) 1133510659))), StandardCharsets.UTF_8));
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                printWriter.println((String) it.next());
            }
            printWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static {
        int i;
        byte[] bytes = ")À¶\u0083Z)v N\u0007:à\u008aiùÌ¯g98èo_\u0096\u0085«tè¹\u000e\u0086 ¾S\u0012t\u000b\u0082û ¹¥m<\u0080¥é\u009d|ñÄ(bD\u008c\u00adSF\u0015\u0000H\u001au«%F\u0084¶Ãi9ðÀ\u000e=\u008d\u0015èªo\u0001\u00001qüº@Y".getBytes("ISO_8859_1");
        byte[] bytes2 = "s×\u0087øUmî;".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -614762167;
                    break;
                case 1:
                    i = 279043992;
                    break;
                case 2:
                    i = -1828143077;
                    break;
                case 3:
                    i = 1774459331;
                    break;
                case 4:
                    i = -35549036;
                    break;
                case 5:
                    i = -627171949;
                    break;
                case 6:
                    i = 274848501;
                    break;
                case 7:
                    i = 653379362;
                    break;
                case 8:
                    i = -596780694;
                    break;
                case 9:
                    i = -658099944;
                    break;
                case 10:
                    i = 923051027;
                    break;
                case 11:
                    i = -1762013281;
                    break;
                case 12:
                    i = -234887831;
                    break;
                case 13:
                    i = 1992570049;
                    break;
                case 14:
                    i = -333731835;
                    break;
                case 15:
                    i = 610527335;
                    break;
                case 16:
                    i = 2114482800;
                    break;
                case 17:
                    i = -169203175;
                    break;
                case 18:
                    i = 1179359960;
                    break;
                case 19:
                    i = -1141431675;
                    break;
                case 20:
                    i = -1248093054;
                    break;
                case 21:
                    i = -52595789;
                    break;
                case 22:
                    i = -899827542;
                    break;
                case 23:
                    i = 1208927143;
                    break;
                case 24:
                    i = -1030337690;
                    break;
                case 25:
                    i = -2050914831;
                    break;
                case 26:
                    i = -1182444823;
                    break;
                case 27:
                    i = 516047965;
                    break;
                case 28:
                    i = -491049106;
                    break;
                case 29:
                    i = -1681204898;
                    break;
                case 30:
                    i = -1079489760;
                    break;
                case 31:
                    i = 1274310900;
                    break;
                case 32:
                    i = 1582026349;
                    break;
                case 33:
                    i = -901889766;
                    break;
                case 34:
                    i = -198388853;
                    break;
                case 35:
                    i = 353042774;
                    break;
                case 36:
                    i = 1659267273;
                    break;
                case 37:
                    i = -1099946087;
                    break;
                case 38:
                    i = -1018387131;
                    break;
                case 39:
                    i = 508646334;
                    break;
                case 40:
                    i = -860246273;
                    break;
                case 41:
                    i = 1603949349;
                    break;
                case 42:
                    i = 185629481;
                    break;
                case 43:
                    i = 2132669191;
                    break;
                case 44:
                    i = -1985242144;
                    break;
                case 45:
                    i = 1771454071;
                    break;
                case 46:
                    i = 1948030925;
                    break;
                case 47:
                    i = 721171767;
                    break;
                case 48:
                    i = 136374216;
                    break;
                case 49:
                    i = -2047531300;
                    break;
                case 50:
                    i = -308180027;
                    break;
                case 51:
                    i = 278399229;
                    break;
                case 52:
                    i = 1374087349;
                    break;
                case 53:
                    i = -2133965659;
                    break;
                case 54:
                    i = -1286433263;
                    break;
                case 55:
                    i = 1815853122;
                    break;
                case 56:
                    i = 1402588359;
                    break;
                case 57:
                    i = -819006691;
                    break;
                case 58:
                    i = -2039132590;
                    break;
                case 59:
                    i = 546593749;
                    break;
                case 60:
                    i = -302149279;
                    break;
                case 61:
                    i = 1671406221;
                    break;
                case 62:
                    i = -835427159;
                    break;
                case 63:
                    i = -1637150042;
                    break;
                case 64:
                    i = -648011736;
                    break;
                case 65:
                    i = 753655124;
                    break;
                case 66:
                    i = 1369031606;
                    break;
                case 67:
                    i = 2018400820;
                    break;
                case 68:
                    i = -276865182;
                    break;
                case 69:
                    i = 1938475912;
                    break;
                case 70:
                    i = -1120777774;
                    break;
                case 71:
                    i = 1124605321;
                    break;
                case 72:
                    i = -153730554;
                    break;
                case 73:
                    i = 770238653;
                    break;
                case 74:
                    i = 1503650602;
                    break;
                case 75:
                    i = -1133364423;
                    break;
                case 76:
                    i = -1495264723;
                    break;
                case 77:
                    i = -626336454;
                    break;
                case 78:
                    i = 1434769741;
                    break;
                case 79:
                    i = 1493480758;
                    break;
                case 80:
                    i = -267292619;
                    break;
                case 81:
                    i = 890027016;
                    break;
                case 82:
                    i = 108883732;
                    break;
                case 83:
                    i = -1701461178;
                    break;
                case 84:
                    i = 3861324;
                    break;
                case 85:
                    i = 1509950811;
                    break;
                case 86:
                    i = 680218633;
                    break;
                case 87:
                    i = -780835069;
                    break;
                case 88:
                    i = 1828785370;
                    break;
                case 89:
                    i = -1747045503;
                    break;
                case 90:
                    i = -1415032689;
                    break;
                case 91:
                    i = -644653762;
                    break;
                case 92:
                    i = 240270955;
                    break;
                case 93:
                    i = -39011196;
                    break;
                case 94:
                    i = 845969710;
                    break;
                case 95:
                    i = -789090658;
                    break;
                case 96:
                    i = -1836909422;
                    break;
                case 97:
                    i = -582303815;
                    break;
                case 98:
                    i = 1292732017;
                    break;
                case 99:
                    i = -926842426;
                    break;
                case 100:
                    i = -1455613974;
                    break;
                case 101:
                    i = 1420808860;
                    break;
                case 102:
                    i = 1740383697;
                    break;
                case 103:
                    i = -1083702357;
                    break;
                case 104:
                    i = -1040771760;
                    break;
                case 105:
                    i = -924410504;
                    break;
                case 106:
                    i = -1530548277;
                    break;
                case 107:
                    i = 1329621542;
                    break;
                case 108:
                    i = 41217301;
                    break;
                case 109:
                    i = 820332300;
                    break;
                case 110:
                    i = -1473825001;
                    break;
                case 111:
                    i = 13040641;
                    break;
                case 112:
                    i = 170106098;
                    break;
                case 113:
                    i = 2047923429;
                    break;
                case 114:
                    i = 229183552;
                    break;
                case 115:
                    i = 165157671;
                    break;
                case 116:
                    i = -734697206;
                    break;
                case 117:
                    i = 56096979;
                    break;
                case 118:
                    i = -1704445903;
                    break;
                case 119:
                    i = -211896302;
                    break;
                case 120:
                    i = 477940552;
                    break;
                case 121:
                    i = -1448801185;
                    break;
                case 122:
                    i = -1725613394;
                    break;
                case 123:
                    i = 2065741611;
                    break;
                case 124:
                    i = -564118917;
                    break;
                case 125:
                    i = -1607591688;
                    break;
                case 126:
                    i = 2080801651;
                    break;
                case 127:
                    i = 2022400063;
                    break;
                case 128:
                    i = 706835456;
                    break;
                case 129:
                    i = -64672626;
                    break;
                case 130:
                    i = 1089878084;
                    break;
                case 131:
                    i = 1324296569;
                    break;
                case 132:
                    i = -1219037680;
                    break;
                case 133:
                    i = -1799719107;
                    break;
                case 134:
                    i = -39715513;
                    break;
                case 135:
                    i = -558139759;
                    break;
                case 136:
                    i = 1679731419;
                    break;
                case 137:
                    i = 1904529535;
                    break;
                case 138:
                    i = -677031345;
                    break;
                case 139:
                    i = 390076656;
                    break;
                case 140:
                    i = -1820519241;
                    break;
                case 141:
                    i = 1098687882;
                    break;
                case 142:
                    i = -624075324;
                    break;
                case 143:
                    i = 2089004791;
                    break;
                case 144:
                    i = -87261373;
                    break;
                case 145:
                    i = 922782637;
                    break;
                case 146:
                    i = 351230628;
                    break;
                case 147:
                    i = -1239733023;
                    break;
                case 148:
                    i = -1974211354;
                    break;
                case 149:
                    i = -1726360495;
                    break;
                case 150:
                    i = -88538440;
                    break;
                case 151:
                    i = -1377819390;
                    break;
                case 152:
                    i = 1616236338;
                    break;
                case 153:
                    i = -2102724994;
                    break;
                case 154:
                    i = -579562772;
                    break;
                case 155:
                    i = -584537252;
                    break;
                case 156:
                    i = 207802355;
                    break;
                case 157:
                    i = -1130850239;
                    break;
                case 158:
                    i = -1926209197;
                    break;
                case 159:
                    i = 771545358;
                    break;
                case 160:
                    i = 1119690671;
                    break;
                case 161:
                    i = -1415997249;
                    break;
                case 162:
                    i = -1353443370;
                    break;
                case 163:
                    i = -1460446851;
                    break;
                case 164:
                    i = -1319295133;
                    break;
                case 165:
                    i = -1402376924;
                    break;
                case 166:
                    i = -978585142;
                    break;
                case 167:
                    i = -115377563;
                    break;
                case 168:
                    i = 703629067;
                    break;
                case 169:
                    i = 1692112244;
                    break;
                case 170:
                    i = -275455104;
                    break;
                case 171:
                    i = 1662037795;
                    break;
                case 172:
                    i = 1111011974;
                    break;
                case 173:
                    i = -318368223;
                    break;
                case 174:
                    i = -1938170736;
                    break;
                case 175:
                    i = -74676331;
                    break;
                case 176:
                    i = -423710598;
                    break;
                case 177:
                    i = -593219506;
                    break;
                case 178:
                    i = -1367449641;
                    break;
                case 179:
                    i = -475436899;
                    break;
                case 180:
                    i = -416956521;
                    break;
                case 181:
                    i = 1295107289;
                    break;
                case 182:
                    i = -1136735792;
                    break;
                case 183:
                    i = -746471822;
                    break;
                case 184:
                    i = 129949900;
                    break;
                case 185:
                    i = -2074927188;
                    break;
                case 186:
                    i = 1531085818;
                    break;
                case 187:
                    i = -535015473;
                    break;
                case 188:
                    i = -1382315589;
                    break;
                case 189:
                    i = -215739362;
                    break;
                case 190:
                    i = 1213322842;
                    break;
                case 191:
                    i = -710943684;
                    break;
                case 192:
                    i = 1501435362;
                    break;
                case 193:
                    i = 1900326744;
                    break;
                case 194:
                    i = -912553989;
                    break;
                case 195:
                    i = -1313510804;
                    break;
                case 196:
                    i = 787126460;
                    break;
                case 197:
                    i = 1965610808;
                    break;
                case 198:
                    i = -155933828;
                    break;
                case 199:
                    i = 1415424254;
                    break;
                case 200:
                    i = 260257716;
                    break;
                case 201:
                    i = -1718373757;
                    break;
                case 202:
                    i = -566288609;
                    break;
                case 203:
                    i = -994872933;
                    break;
                case 204:
                    i = -66636120;
                    break;
                case 205:
                    i = 159296028;
                    break;
                case 206:
                    i = 782903502;
                    break;
                case 207:
                    i = -463580253;
                    break;
                case 208:
                    i = -1812182096;
                    break;
                case 209:
                    i = -1422440466;
                    break;
                case 210:
                    i = 826889060;
                    break;
                case 211:
                    i = -317353251;
                    break;
                case 212:
                    i = -1753353459;
                    break;
                case 213:
                    i = -931240397;
                    break;
                case 214:
                    i = -1154610343;
                    break;
                case 215:
                    i = -121297156;
                    break;
                case 216:
                    i = 606522018;
                    break;
                case 217:
                    i = -551130944;
                    break;
                case 218:
                    i = -134161620;
                    break;
                case 219:
                    i = 1407945366;
                    break;
                case 220:
                    i = 851721183;
                    break;
                case 221:
                    i = -1823123083;
                    break;
                case 222:
                    i = 1187940456;
                    break;
                case 223:
                    i = -1142914321;
                    break;
                case 224:
                    i = 1338308331;
                    break;
                case 225:
                    i = -177517134;
                    break;
                case 226:
                    i = -1852371296;
                    break;
                case 227:
                    i = -1927148689;
                    break;
                case 228:
                    i = 408353583;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1893486001;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -995431420;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 2043031088;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 707938422;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 2052105095;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 616916620;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1425707052;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1470541041;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 425027514;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -258434485;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1270543447;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 2078863844;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1877833226;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -697659370;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -772488199;
                    break;
                case 244:
                    i = 296049569;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -115683859;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1901025048;
                    break;
                case 247:
                    i = -192965922;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1953865790;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1145215513;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1133054947;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -469820262;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 2105604667;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 696788554;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 415760992;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 115144021;
                    break;
                default:
                    i = 633135615;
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
            Object[] objArr = new Object[4];
            p = objArr;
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
    }

    public ArrayList E() {
        return this.o;
    }

    public C0187j() {
        J();
    }

    private static Object L(char c) {
        return ((Object[]) p)[c];
    }
}
