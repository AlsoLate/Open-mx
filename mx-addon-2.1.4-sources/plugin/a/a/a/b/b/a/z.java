package a.a.a.b.b.a;

import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/z.class */
public class z extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f162a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
            return;
        }
        a.a.a.b.a.b bVarBh = Addon.j.Bh(parameters[0]);
        if (bVarBh == null) {
            EF((String) a((char) (-216465408)));
        } else {
            bVarBh.bd();
        }
    }

    public z() {
        super((String) a((char) (-1599930367)), (String) a((char) (-1818886142)));
    }

    static {
        int i;
        byte[] bytes = "\u0094_]{\u0085*µî\u001aÚV]þuÇ\u0093÷ÀG\u0003ômã\u0089D\u001fNf[õÖw´ \u007fh\u0099Ä4¿|¹>Ll8FKoa.ë\u0017 O:ÇÏ\u0085åp\u0010A/)À^\u0099fæ(\u0093".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0088ñLÅ8Ýµs".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1786344258;
                    break;
                case 1:
                    i = 1060194687;
                    break;
                case 2:
                    i = 1995270656;
                    break;
                case 3:
                    i = 1234825159;
                    break;
                case 4:
                    i = 1989343766;
                    break;
                case 5:
                    i = -1949390225;
                    break;
                case 6:
                    i = 1303575699;
                    break;
                case 7:
                    i = 179865988;
                    break;
                case 8:
                    i = 1452871138;
                    break;
                case 9:
                    i = 12255903;
                    break;
                case 10:
                    i = 1412925975;
                    break;
                case 11:
                    i = -2018727744;
                    break;
                case 12:
                    i = 1975446582;
                    break;
                case 13:
                    i = 544337532;
                    break;
                case 14:
                    i = -83183912;
                    break;
                case 15:
                    i = -1461733566;
                    break;
                case 16:
                    i = -613126005;
                    break;
                case 17:
                    i = -998263823;
                    break;
                case 18:
                    i = -2104947103;
                    break;
                case 19:
                    i = 778868806;
                    break;
                case 20:
                    i = 1609972563;
                    break;
                case 21:
                    i = 869145888;
                    break;
                case 22:
                    i = 1680331963;
                    break;
                case 23:
                    i = 870904893;
                    break;
                case 24:
                    i = -1582578978;
                    break;
                case 25:
                    i = 1729936457;
                    break;
                case 26:
                    i = -1109038836;
                    break;
                case 27:
                    i = -1381581166;
                    break;
                case 28:
                    i = -1042810190;
                    break;
                case 29:
                    i = 1767123102;
                    break;
                case 30:
                    i = -251712928;
                    break;
                case 31:
                    i = -1193272299;
                    break;
                case 32:
                    i = -681862058;
                    break;
                case 33:
                    i = -96852755;
                    break;
                case 34:
                    i = 1439094100;
                    break;
                case 35:
                    i = 1184908762;
                    break;
                case 36:
                    i = -1094503385;
                    break;
                case 37:
                    i = -502868799;
                    break;
                case 38:
                    i = 1635700401;
                    break;
                case 39:
                    i = -178254296;
                    break;
                case 40:
                    i = -339054305;
                    break;
                case 41:
                    i = 163141049;
                    break;
                case 42:
                    i = -1312434660;
                    break;
                case 43:
                    i = 1869952123;
                    break;
                case 44:
                    i = 1965122256;
                    break;
                case 45:
                    i = 1628207278;
                    break;
                case 46:
                    i = -930085338;
                    break;
                case 47:
                    i = 954179511;
                    break;
                case 48:
                    i = 114796196;
                    break;
                case 49:
                    i = -1244503774;
                    break;
                case 50:
                    i = -1791745740;
                    break;
                case 51:
                    i = -571463821;
                    break;
                case 52:
                    i = 899459581;
                    break;
                case 53:
                    i = -611823334;
                    break;
                case 54:
                    i = 1072797671;
                    break;
                case 55:
                    i = 301506110;
                    break;
                case 56:
                    i = -1002209742;
                    break;
                case 57:
                    i = 996269978;
                    break;
                case 58:
                    i = -1362835707;
                    break;
                case 59:
                    i = -1444078279;
                    break;
                case 60:
                    i = 1894510581;
                    break;
                case 61:
                    i = 522018701;
                    break;
                case 62:
                    i = 1503942152;
                    break;
                case 63:
                    i = -421861055;
                    break;
                case 64:
                    i = 1729745800;
                    break;
                case 65:
                    i = -1444328104;
                    break;
                case 66:
                    i = -895765458;
                    break;
                case 67:
                    i = 664360451;
                    break;
                case 68:
                    i = 1260306403;
                    break;
                case 69:
                    i = -2067998042;
                    break;
                case 70:
                    i = 1893995237;
                    break;
                case 71:
                    i = -1940024533;
                    break;
                case 72:
                    i = 952738590;
                    break;
                case 73:
                    i = 889459142;
                    break;
                case 74:
                    i = -1369539147;
                    break;
                case 75:
                    i = 304233815;
                    break;
                case 76:
                    i = -158140582;
                    break;
                case 77:
                    i = -140366731;
                    break;
                case 78:
                    i = -2115581966;
                    break;
                case 79:
                    i = 727717903;
                    break;
                case 80:
                    i = -290232227;
                    break;
                case 81:
                    i = -984417739;
                    break;
                case 82:
                    i = 1075871968;
                    break;
                case 83:
                    i = 1604674818;
                    break;
                case 84:
                    i = 1409175302;
                    break;
                case 85:
                    i = -224491897;
                    break;
                case 86:
                    i = 484190313;
                    break;
                case 87:
                    i = 1215143544;
                    break;
                case 88:
                    i = -1070054311;
                    break;
                case 89:
                    i = 723540796;
                    break;
                case 90:
                    i = 440684997;
                    break;
                case 91:
                    i = -1619814728;
                    break;
                case 92:
                    i = -667571850;
                    break;
                case 93:
                    i = 2014708731;
                    break;
                case 94:
                    i = 1575449130;
                    break;
                case 95:
                    i = -1915466045;
                    break;
                case 96:
                    i = 1318320770;
                    break;
                case 97:
                    i = -1690388759;
                    break;
                case 98:
                    i = 397179751;
                    break;
                case 99:
                    i = 335080698;
                    break;
                case 100:
                    i = 1671181341;
                    break;
                case 101:
                    i = 1934643281;
                    break;
                case 102:
                    i = -1861380657;
                    break;
                case 103:
                    i = 211990482;
                    break;
                case 104:
                    i = -1626621601;
                    break;
                case 105:
                    i = -320605763;
                    break;
                case 106:
                    i = -1261074381;
                    break;
                case 107:
                    i = -774111987;
                    break;
                case 108:
                    i = -1973132979;
                    break;
                case 109:
                    i = 1677653700;
                    break;
                case 110:
                    i = 1313974825;
                    break;
                case 111:
                    i = 87900441;
                    break;
                case 112:
                    i = 792443563;
                    break;
                case 113:
                    i = 1703092487;
                    break;
                case 114:
                    i = 1538484551;
                    break;
                case 115:
                    i = 237378910;
                    break;
                case 116:
                    i = -938696798;
                    break;
                case 117:
                    i = -1357176028;
                    break;
                case 118:
                    i = 1736031058;
                    break;
                case 119:
                    i = -327305756;
                    break;
                case 120:
                    i = -1701993627;
                    break;
                case 121:
                    i = -1108942860;
                    break;
                case 122:
                    i = -781443847;
                    break;
                case 123:
                    i = 1837541058;
                    break;
                case 124:
                    i = 1002567319;
                    break;
                case 125:
                    i = 1920798805;
                    break;
                case 126:
                    i = -164244215;
                    break;
                case 127:
                    i = 1317981327;
                    break;
                case 128:
                    i = 1596050186;
                    break;
                case 129:
                    i = 1913533768;
                    break;
                case 130:
                    i = 105493003;
                    break;
                case 131:
                    i = -1761389711;
                    break;
                case 132:
                    i = -695049392;
                    break;
                case 133:
                    i = 1120857489;
                    break;
                case 134:
                    i = 916681564;
                    break;
                case 135:
                    i = 1693834160;
                    break;
                case 136:
                    i = 263535439;
                    break;
                case 137:
                    i = 1536038300;
                    break;
                case 138:
                    i = 2038273132;
                    break;
                case 139:
                    i = -2069383972;
                    break;
                case 140:
                    i = 1469648032;
                    break;
                case 141:
                    i = -843225479;
                    break;
                case 142:
                    i = -1620626764;
                    break;
                case 143:
                    i = -1317241240;
                    break;
                case 144:
                    i = -1488023696;
                    break;
                case 145:
                    i = 209280816;
                    break;
                case 146:
                    i = 999238970;
                    break;
                case 147:
                    i = 218472695;
                    break;
                case 148:
                    i = 227427580;
                    break;
                case 149:
                    i = -192434408;
                    break;
                case 150:
                    i = -707339965;
                    break;
                case 151:
                    i = -1276352520;
                    break;
                case 152:
                    i = -1027891243;
                    break;
                case 153:
                    i = 1594981551;
                    break;
                case 154:
                    i = 1536151067;
                    break;
                case 155:
                    i = -392639277;
                    break;
                case 156:
                    i = 409296494;
                    break;
                case 157:
                    i = -1789843323;
                    break;
                case 158:
                    i = -1309823126;
                    break;
                case 159:
                    i = -590403056;
                    break;
                case 160:
                    i = 992606101;
                    break;
                case 161:
                    i = 885098188;
                    break;
                case 162:
                    i = 879621541;
                    break;
                case 163:
                    i = 106913775;
                    break;
                case 164:
                    i = -790475662;
                    break;
                case 165:
                    i = -472478580;
                    break;
                case 166:
                    i = -2096815923;
                    break;
                case 167:
                    i = 866395565;
                    break;
                case 168:
                    i = -60545571;
                    break;
                case 169:
                    i = 1831207205;
                    break;
                case 170:
                    i = -1593715768;
                    break;
                case 171:
                    i = 1530504103;
                    break;
                case 172:
                    i = 256972426;
                    break;
                case 173:
                    i = -462900824;
                    break;
                case 174:
                    i = 730576598;
                    break;
                case 175:
                    i = -1019316717;
                    break;
                case 176:
                    i = -125971843;
                    break;
                case 177:
                    i = -1272766056;
                    break;
                case 178:
                    i = -1767033990;
                    break;
                case 179:
                    i = 2011349744;
                    break;
                case 180:
                    i = 1170806848;
                    break;
                case 181:
                    i = 1448008080;
                    break;
                case 182:
                    i = 1999920809;
                    break;
                case 183:
                    i = -1019413091;
                    break;
                case 184:
                    i = -906449844;
                    break;
                case 185:
                    i = -464803884;
                    break;
                case 186:
                    i = 128492202;
                    break;
                case 187:
                    i = 429166094;
                    break;
                case 188:
                    i = -978970474;
                    break;
                case 189:
                    i = 485659598;
                    break;
                case 190:
                    i = 1146617753;
                    break;
                case 191:
                    i = -1580306397;
                    break;
                case 192:
                    i = -324263589;
                    break;
                case 193:
                    i = 1629112025;
                    break;
                case 194:
                    i = 928510822;
                    break;
                case 195:
                    i = -1717017365;
                    break;
                case 196:
                    i = 320939948;
                    break;
                case 197:
                    i = 24587327;
                    break;
                case 198:
                    i = -1232903903;
                    break;
                case 199:
                    i = -2060222188;
                    break;
                case 200:
                    i = 1962535224;
                    break;
                case 201:
                    i = -88106061;
                    break;
                case 202:
                    i = -599783186;
                    break;
                case 203:
                    i = -1731783989;
                    break;
                case 204:
                    i = -583838665;
                    break;
                case 205:
                    i = 2023665199;
                    break;
                case 206:
                    i = -1385471618;
                    break;
                case 207:
                    i = -1733225148;
                    break;
                case 208:
                    i = -736534223;
                    break;
                case 209:
                    i = -1551452031;
                    break;
                case 210:
                    i = -2072513458;
                    break;
                case 211:
                    i = -2105943739;
                    break;
                case 212:
                    i = 187444628;
                    break;
                case 213:
                    i = -216108826;
                    break;
                case 214:
                    i = 683768785;
                    break;
                case 215:
                    i = 2095350656;
                    break;
                case 216:
                    i = -2021410935;
                    break;
                case 217:
                    i = 2098346852;
                    break;
                case 218:
                    i = -1297127636;
                    break;
                case 219:
                    i = -1909557917;
                    break;
                case 220:
                    i = 1420170103;
                    break;
                case 221:
                    i = 549796328;
                    break;
                case 222:
                    i = 379756010;
                    break;
                case 223:
                    i = 2141973436;
                    break;
                case 224:
                    i = -1999969950;
                    break;
                case 225:
                    i = -1980499852;
                    break;
                case 226:
                    i = 321155839;
                    break;
                case 227:
                    i = -1291829855;
                    break;
                case 228:
                    i = 63069770;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 2031415403;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1201296087;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -736846461;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -228234277;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1637798140;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -115176029;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1680323330;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -724087666;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1311889846;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -395037818;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -553547365;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1791422753;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 17127185;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 249888331;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 162972161;
                    break;
                case 244:
                    i = 1643759094;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1454806327;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -279596229;
                    break;
                case 247:
                    i = -780416788;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 703471347;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1959430803;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1024032566;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 976686354;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 739045311;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 835889709;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1591357882;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 903818721;
                    break;
                default:
                    i = 1616233344;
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
            Object[] objArr = new Object[3];
            f162a = objArr;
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

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        if (count != 1) {
            return null;
        }
        String lowerCase = ((String) seperated.getLast()).toLowerCase();
        ArrayList arrayList = new ArrayList();
        for (a.a.a.b.a.b bVar : Addon.j.AU()) {
            if (lowerCase.equalsIgnoreCase(Addon.a() + "toggle") || bVar.gR().toLowerCase().startsWith(lowerCase)) {
                arrayList.add(bVar.gR());
            }
        }
        String[] strArr = new String[arrayList.size()];
        int i = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i2 = i;
            i++;
            strArr[i2] = (String) it.next();
        }
        return strArr;
    }

    private static Object a(char c) {
        return ((Object[]) f162a)[c];
    }
}
