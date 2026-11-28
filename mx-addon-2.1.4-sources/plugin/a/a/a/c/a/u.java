package a.a.a.c.a;

import com.google.common.base.Splitter;
import dev.mx.addon.Addon;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Hashtable;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.apache.commons.io.IOUtils;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/u.class */
public class u extends a.a.a.c.a {
    public static final File t;
    private final Hashtable u = new Hashtable();
    static Object v;

    static {
        int i;
        byte[] bytes = "ªíF:ü\u0003ó[\u0005yz\u009at2g÷ªáÎ\u0093V_v¦\u0017Í0i\fµfÆ¾T\u008aPöê8\u00adñµ\u0011F\u007fUQ¥\u00192$*ßw\n>\u000fü¢\u0004\u009c#~Dhcd\u001e\u0014\u001a^¯\u00892òº\u0002\u009c\u0011Ü\"âW}\u009eð\u009eÖ(5' þØÀù\u0017Ï\u0000¤\u000fÓ¶\u00140õ\u001aY@Ú+ß'\t\u0096Ã\u00824\u0088ÕrtO@b>¸\u001e".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u001dÔåÜ/ÖuÌ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 613703255;
                    break;
                case 1:
                    i = -976783023;
                    break;
                case 2:
                    i = 714901619;
                    break;
                case 3:
                    i = 196438218;
                    break;
                case 4:
                    i = -1429707814;
                    break;
                case 5:
                    i = 1710293575;
                    break;
                case 6:
                    i = 728156655;
                    break;
                case 7:
                    i = -1737668709;
                    break;
                case 8:
                    i = 664469449;
                    break;
                case 9:
                    i = -1445489340;
                    break;
                case 10:
                    i = -1674424811;
                    break;
                case 11:
                    i = 1039467746;
                    break;
                case 12:
                    i = -594028831;
                    break;
                case 13:
                    i = 2061635947;
                    break;
                case 14:
                    i = -1437801476;
                    break;
                case 15:
                    i = 939620954;
                    break;
                case 16:
                    i = -1076528836;
                    break;
                case 17:
                    i = -856062445;
                    break;
                case 18:
                    i = 1441652598;
                    break;
                case 19:
                    i = 1883240139;
                    break;
                case 20:
                    i = -1358168128;
                    break;
                case 21:
                    i = -1494522964;
                    break;
                case 22:
                    i = 968269200;
                    break;
                case 23:
                    i = -1744617990;
                    break;
                case 24:
                    i = 1431518396;
                    break;
                case 25:
                    i = 737247622;
                    break;
                case 26:
                    i = -1112338390;
                    break;
                case 27:
                    i = -320973716;
                    break;
                case 28:
                    i = -2115028748;
                    break;
                case 29:
                    i = -2103561274;
                    break;
                case 30:
                    i = 1326363084;
                    break;
                case 31:
                    i = -340236521;
                    break;
                case 32:
                    i = 1341492865;
                    break;
                case 33:
                    i = 1050269916;
                    break;
                case 34:
                    i = 1380977436;
                    break;
                case 35:
                    i = -1832491055;
                    break;
                case 36:
                    i = 1778305474;
                    break;
                case 37:
                    i = -679303389;
                    break;
                case 38:
                    i = 640656129;
                    break;
                case 39:
                    i = -1802754520;
                    break;
                case 40:
                    i = 113442621;
                    break;
                case 41:
                    i = 1058444315;
                    break;
                case 42:
                    i = -951773210;
                    break;
                case 43:
                    i = -36696448;
                    break;
                case 44:
                    i = -1817107063;
                    break;
                case 45:
                    i = -1898275719;
                    break;
                case 46:
                    i = -1290826233;
                    break;
                case 47:
                    i = -1685469108;
                    break;
                case 48:
                    i = -981143919;
                    break;
                case 49:
                    i = 955375162;
                    break;
                case 50:
                    i = 697103056;
                    break;
                case 51:
                    i = -981113732;
                    break;
                case 52:
                    i = 1557607421;
                    break;
                case 53:
                    i = 201994718;
                    break;
                case 54:
                    i = 568689775;
                    break;
                case 55:
                    i = -872820259;
                    break;
                case 56:
                    i = 31530626;
                    break;
                case 57:
                    i = -2039792513;
                    break;
                case 58:
                    i = 1458027237;
                    break;
                case 59:
                    i = -353712802;
                    break;
                case 60:
                    i = 1600827827;
                    break;
                case 61:
                    i = 1938828600;
                    break;
                case 62:
                    i = 90866622;
                    break;
                case 63:
                    i = 1931174034;
                    break;
                case 64:
                    i = 224483621;
                    break;
                case 65:
                    i = 562272901;
                    break;
                case 66:
                    i = -9805076;
                    break;
                case 67:
                    i = 2128092469;
                    break;
                case 68:
                    i = -535061455;
                    break;
                case 69:
                    i = -759680994;
                    break;
                case 70:
                    i = -451415986;
                    break;
                case 71:
                    i = -1909200287;
                    break;
                case 72:
                    i = 236659851;
                    break;
                case 73:
                    i = -1785715157;
                    break;
                case 74:
                    i = -548094022;
                    break;
                case 75:
                    i = 1673363387;
                    break;
                case 76:
                    i = 326020295;
                    break;
                case 77:
                    i = -1217349966;
                    break;
                case 78:
                    i = 2005249485;
                    break;
                case 79:
                    i = 1567570208;
                    break;
                case 80:
                    i = -873887582;
                    break;
                case 81:
                    i = 1834875313;
                    break;
                case 82:
                    i = -579854789;
                    break;
                case 83:
                    i = -823321132;
                    break;
                case 84:
                    i = 1954473027;
                    break;
                case 85:
                    i = -1964053473;
                    break;
                case 86:
                    i = 2001318731;
                    break;
                case 87:
                    i = -414594249;
                    break;
                case 88:
                    i = -328539865;
                    break;
                case 89:
                    i = -1322217450;
                    break;
                case 90:
                    i = 1081634016;
                    break;
                case 91:
                    i = -691765082;
                    break;
                case 92:
                    i = -122409859;
                    break;
                case 93:
                    i = -318091885;
                    break;
                case 94:
                    i = -1426371938;
                    break;
                case 95:
                    i = -176197207;
                    break;
                case 96:
                    i = -1942698951;
                    break;
                case 97:
                    i = 1730485033;
                    break;
                case 98:
                    i = 1012003047;
                    break;
                case 99:
                    i = -330360376;
                    break;
                case 100:
                    i = 1140915694;
                    break;
                case 101:
                    i = 1635392300;
                    break;
                case 102:
                    i = 1799078829;
                    break;
                case 103:
                    i = 2042120969;
                    break;
                case 104:
                    i = -1074792470;
                    break;
                case 105:
                    i = 264541539;
                    break;
                case 106:
                    i = -1374842035;
                    break;
                case 107:
                    i = -1740890201;
                    break;
                case 108:
                    i = 561585935;
                    break;
                case 109:
                    i = -614557092;
                    break;
                case 110:
                    i = -1410937846;
                    break;
                case 111:
                    i = 359533362;
                    break;
                case 112:
                    i = 1817079720;
                    break;
                case 113:
                    i = -942756723;
                    break;
                case 114:
                    i = -67258145;
                    break;
                case 115:
                    i = 876723579;
                    break;
                case 116:
                    i = 1817409206;
                    break;
                case 117:
                    i = 381693054;
                    break;
                case 118:
                    i = 1338789934;
                    break;
                case 119:
                    i = -1245475413;
                    break;
                case 120:
                    i = 269315576;
                    break;
                case 121:
                    i = 260538776;
                    break;
                case 122:
                    i = -1252154033;
                    break;
                case 123:
                    i = -1555590396;
                    break;
                case 124:
                    i = 1168694768;
                    break;
                case 125:
                    i = 988686998;
                    break;
                case 126:
                    i = 1486218855;
                    break;
                case 127:
                    i = -783761640;
                    break;
                case 128:
                    i = -1888118097;
                    break;
                case 129:
                    i = 923938143;
                    break;
                case 130:
                    i = -1152549843;
                    break;
                case 131:
                    i = 1005748580;
                    break;
                case 132:
                    i = -343796873;
                    break;
                case 133:
                    i = -202925286;
                    break;
                case 134:
                    i = 1455019016;
                    break;
                case 135:
                    i = -622537639;
                    break;
                case 136:
                    i = -854900261;
                    break;
                case 137:
                    i = 379723491;
                    break;
                case 138:
                    i = 1931789267;
                    break;
                case 139:
                    i = 845924256;
                    break;
                case 140:
                    i = -972638651;
                    break;
                case 141:
                    i = 204978563;
                    break;
                case 142:
                    i = 1469947546;
                    break;
                case 143:
                    i = -362754956;
                    break;
                case 144:
                    i = -547319571;
                    break;
                case 145:
                    i = 143475824;
                    break;
                case 146:
                    i = -1067615588;
                    break;
                case 147:
                    i = -813862024;
                    break;
                case 148:
                    i = 1205818125;
                    break;
                case 149:
                    i = -1812971521;
                    break;
                case 150:
                    i = 1917461873;
                    break;
                case 151:
                    i = 1884048776;
                    break;
                case 152:
                    i = 3928485;
                    break;
                case 153:
                    i = 310970254;
                    break;
                case 154:
                    i = 1251592557;
                    break;
                case 155:
                    i = -1403116695;
                    break;
                case 156:
                    i = 253526404;
                    break;
                case 157:
                    i = -861172718;
                    break;
                case 158:
                    i = -44869109;
                    break;
                case 159:
                    i = 137807210;
                    break;
                case 160:
                    i = -444306871;
                    break;
                case 161:
                    i = -895741402;
                    break;
                case 162:
                    i = -494521549;
                    break;
                case 163:
                    i = -70906335;
                    break;
                case 164:
                    i = 1278544522;
                    break;
                case 165:
                    i = 1707120970;
                    break;
                case 166:
                    i = 1792376975;
                    break;
                case 167:
                    i = 561440246;
                    break;
                case 168:
                    i = 279319481;
                    break;
                case 169:
                    i = -879824114;
                    break;
                case 170:
                    i = -1365613777;
                    break;
                case 171:
                    i = -1574476709;
                    break;
                case 172:
                    i = -722653736;
                    break;
                case 173:
                    i = 252884821;
                    break;
                case 174:
                    i = -1045825872;
                    break;
                case 175:
                    i = 1140482852;
                    break;
                case 176:
                    i = -983524560;
                    break;
                case 177:
                    i = 2078637757;
                    break;
                case 178:
                    i = 653951393;
                    break;
                case 179:
                    i = -2145123786;
                    break;
                case 180:
                    i = 1899554792;
                    break;
                case 181:
                    i = 203892398;
                    break;
                case 182:
                    i = -1388994714;
                    break;
                case 183:
                    i = 735581364;
                    break;
                case 184:
                    i = -986587420;
                    break;
                case 185:
                    i = -2119496461;
                    break;
                case 186:
                    i = -839181211;
                    break;
                case 187:
                    i = -610637966;
                    break;
                case 188:
                    i = -529837063;
                    break;
                case 189:
                    i = 1013609364;
                    break;
                case 190:
                    i = 661835159;
                    break;
                case 191:
                    i = -744598975;
                    break;
                case 192:
                    i = -1597078267;
                    break;
                case 193:
                    i = 2090567331;
                    break;
                case 194:
                    i = 17408793;
                    break;
                case 195:
                    i = 1155796064;
                    break;
                case 196:
                    i = -851112094;
                    break;
                case 197:
                    i = 13610997;
                    break;
                case 198:
                    i = -753351231;
                    break;
                case 199:
                    i = -896028294;
                    break;
                case 200:
                    i = 1834663750;
                    break;
                case 201:
                    i = -2022491648;
                    break;
                case 202:
                    i = 872115626;
                    break;
                case 203:
                    i = -1356924201;
                    break;
                case 204:
                    i = 1739834322;
                    break;
                case 205:
                    i = -2110559220;
                    break;
                case 206:
                    i = 906153536;
                    break;
                case 207:
                    i = -511703468;
                    break;
                case 208:
                    i = -279640907;
                    break;
                case 209:
                    i = -1871737148;
                    break;
                case 210:
                    i = 1728401309;
                    break;
                case 211:
                    i = -1281572610;
                    break;
                case 212:
                    i = -1554734320;
                    break;
                case 213:
                    i = 523015922;
                    break;
                case 214:
                    i = 641257607;
                    break;
                case 215:
                    i = 1298382827;
                    break;
                case 216:
                    i = -647698219;
                    break;
                case 217:
                    i = -800427486;
                    break;
                case 218:
                    i = -1377973452;
                    break;
                case 219:
                    i = 567323865;
                    break;
                case 220:
                    i = 705435127;
                    break;
                case 221:
                    i = 859115839;
                    break;
                case 222:
                    i = -432305803;
                    break;
                case 223:
                    i = -576485479;
                    break;
                case 224:
                    i = -1853881928;
                    break;
                case 225:
                    i = -2042973257;
                    break;
                case 226:
                    i = 751550860;
                    break;
                case 227:
                    i = 240606414;
                    break;
                case 228:
                    i = -364619835;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -61592417;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1619638206;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -950649059;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 186047995;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1497166828;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 111393809;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1930322283;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -928695214;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 531948627;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 603472488;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -712817827;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1455684776;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1515854244;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1425394417;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 579639382;
                    break;
                case 244:
                    i = 1700199619;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 819067327;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 584544336;
                    break;
                case 247:
                    i = -2098266366;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -940111544;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 3476694;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1777197886;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -978235133;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 354553606;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1440625687;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1155464814;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1619797041;
                    break;
                default:
                    i = -2143962491;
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
            v = objArr;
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
        t = a((String) Y((char) 1142226944));
    }

    public void V() {
        PrintWriter printWriter = null;
        try {
            try {
                printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(t), StandardCharsets.UTF_8));
                for (a.a.a.b.a.b bVar : Addon.j.AT()) {
                    for (a.a.a.b.a.b.a aVar : bVar.bF()) {
                        if (aVar != bVar.bp && aVar != bVar.ba()) {
                            printWriter.println((bVar.gR() + "_" + aVar.H()) + ":" + aVar.I());
                        }
                    }
                }
                IOUtils.closeQuietly(printWriter);
            } catch (Exception e) {
                Addon.d.warning((String) Y((char) 1478557697));
                IOUtils.closeQuietly(printWriter);
            }
        } catch (Throwable th) {
            IOUtils.closeQuietly(printWriter);
            throw th;
        }
    }

    public void W() {
        Splitter splitterOn = Splitter.on(':');
        try {
            if (!t.exists()) {
                V();
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(t);
            try {
                for (String str : IOUtils.readLines(fileInputStream, StandardCharsets.UTF_8)) {
                    try {
                        Iterator it = splitterOn.limit(2).split(str).iterator();
                        String str2 = (String) it.next();
                        String str3 = (String) it.next();
                        if (!((String) Y((char) (-1158152190))).equals(str3)) {
                            this.u.put(str2, str3);
                        }
                    } catch (Exception e) {
                        Addon.d.warning("Skipping bad language: " + str);
                    }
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
        } catch (Exception e2) {
            Addon.d.warning((String) Y((char) (-1609433085)));
        }
    }

    public void U() {
        for (a.a.a.b.a.b bVar : Addon.j.AT()) {
            for (a.a.a.b.a.b.a aVar : bVar.bF()) {
                if (aVar != bVar.bp && aVar != bVar.ba()) {
                    String str = bVar.gR() + "_" + aVar.H();
                    if (this.u.containsKey(str)) {
                        aVar.l((String) this.u.get(str));
                    } else {
                        Addon.d.warning("[MXTOP] Failed to load language: " + str);
                    }
                }
            }
        }
    }

    public String X(String setting, String defaultValue) {
        return (this.u.get(setting) == null || ((String) this.u.get(setting)).isBlank()) ? defaultValue : (String) this.u.get(setting);
    }

    public u() {
        W();
    }

    private static Object Y(char c) {
        return ((Object[]) v)[c];
    }
}
