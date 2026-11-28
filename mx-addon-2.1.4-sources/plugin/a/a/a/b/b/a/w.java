package a.a.a.b.b.a;

import a.a.a.b.a.a.i.C0169j;
import dev.mx.addon.Addon;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/w.class */
public class w extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f159a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
        }
        String str = parameters[0];
        byte b = -1;
        switch (str.hashCode()) {
            case -1352294148:
                if (str.equals((String) a((char) (-1103429631)))) {
                    b = 1;
                }
                break;
            case -1335458389:
                if (str.equals((String) a((char) (-88408062)))) {
                    b = 2;
                }
                break;
            case 3322014:
                if (str.equals((String) a((char) (-1493172224)))) {
                    b = 0;
                }
                break;
            case 3327206:
                if (str.equals((String) a((char) 1507328003))) {
                    b = 3;
                }
                break;
        }
        switch (b) {
            case 0:
                if (parameters.length != 1) {
                    EE();
                } else {
                    try {
                        File[] fileArrListFiles = Addon.i.v.listFiles();
                        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                            EF((String) a((char) (-152109052)));
                        } else {
                            for (File file : fileArrListFiles) {
                                if (file.getName().endsWith((String) a((char) (-1450901499)))) {
                                    String name = file.getName();
                                    EF("Kit: [" + name.substring(0, name.length() - 4) + "]");
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 1:
                if (parameters.length != 2) {
                    EE();
                    break;
                } else if (Bh.field_1724 != null) {
                    try {
                        C0169j.kY.eP.ad(parameters[1]);
                        C0169j.kY.kZ.v(true);
                        EF("§fKit [" + parameters[1] + "] created");
                    } catch (Exception e2) {
                        EF("§fKit [" + parameters[1] + "] create failed");
                        e2.printStackTrace();
                        return;
                    }
                    break;
                }
                break;
            case 2:
                if (parameters.length != 2) {
                    EE();
                } else {
                    try {
                        if (Addon.i.ad(parameters[1])) {
                            EF("§fKit [" + parameters[1] + "] removed");
                        } else {
                            EF("§fKit [" + parameters[1] + "] not found");
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                break;
            case 3:
                if (parameters.length != 2) {
                    EE();
                } else {
                    try {
                        String strAb = C0169j.kY.eP.ab();
                        C0169j.kY.eP.ad(parameters[1]);
                        EF("§fKit [" + parameters[1] + "] loaded");
                        C0169j.kY.eP.ad(strAb);
                    } catch (Exception e4) {
                        EF("§fKit [" + parameters[1] + "] load failed");
                        e4.printStackTrace();
                        return;
                    }
                }
                break;
            default:
                EE();
                break;
        }
    }

    public w() {
        super((String) a((char) 639107078), (String) a((char) (-415760377)));
    }

    static {
        int i;
        byte[] bytes = "÷Õ²\u008aa\u0018$</O\u0082\u001f¹\u0085»âú\u0081\u009c²\u0000J\u008c»ôÔ\u0094ÌKµ\u001e\u0096®\"¤º.\u008eÙW\u008dLÿ\u0000\u0091\u000f\u00002£Ð<\b\b`FZ:H5\u008b\u0012£\u0015¶ëì\u001b~|\u0011\u0017\u0086\u0087s¿¢G\u001bR{\u008e\u0090.ãE\u0003\u001cp;»æ#\u008c¯r¼\u0086»\u0003r\u0015Å&É\u0011ôSµ\u0093u6,ßºZ»\bB\u0003Ù".getBytes("ISO_8859_1");
        byte[] bytes2 = "*oW\u0099\u008eÅ\u00017".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 786097108;
                    break;
                case 1:
                    i = -64376828;
                    break;
                case 2:
                    i = -111590023;
                    break;
                case 3:
                    i = 550186246;
                    break;
                case 4:
                    i = 556395074;
                    break;
                case 5:
                    i = 1741122610;
                    break;
                case 6:
                    i = -55677754;
                    break;
                case 7:
                    i = -1411240843;
                    break;
                case 8:
                    i = 1333000410;
                    break;
                case 9:
                    i = 1663031294;
                    break;
                case 10:
                    i = 704452540;
                    break;
                case 11:
                    i = -51573623;
                    break;
                case 12:
                    i = 1697567067;
                    break;
                case 13:
                    i = 33221498;
                    break;
                case 14:
                    i = -1411581598;
                    break;
                case 15:
                    i = -1110732408;
                    break;
                case 16:
                    i = 874416377;
                    break;
                case 17:
                    i = -719709723;
                    break;
                case 18:
                    i = -1099989625;
                    break;
                case 19:
                    i = 716395313;
                    break;
                case 20:
                    i = -521796202;
                    break;
                case 21:
                    i = 654476198;
                    break;
                case 22:
                    i = 157222108;
                    break;
                case 23:
                    i = -2028482857;
                    break;
                case 24:
                    i = -1368931865;
                    break;
                case 25:
                    i = 1798035118;
                    break;
                case 26:
                    i = -1755129645;
                    break;
                case 27:
                    i = -1546532751;
                    break;
                case 28:
                    i = -1407460906;
                    break;
                case 29:
                    i = 1908150750;
                    break;
                case 30:
                    i = 1374399060;
                    break;
                case 31:
                    i = 2086176669;
                    break;
                case 32:
                    i = -970004790;
                    break;
                case 33:
                    i = 2074724902;
                    break;
                case 34:
                    i = -946561960;
                    break;
                case 35:
                    i = 1460834578;
                    break;
                case 36:
                    i = 1167012498;
                    break;
                case 37:
                    i = 916704162;
                    break;
                case 38:
                    i = 53545671;
                    break;
                case 39:
                    i = -1561666887;
                    break;
                case 40:
                    i = -666617697;
                    break;
                case 41:
                    i = -1095363468;
                    break;
                case 42:
                    i = -2012236984;
                    break;
                case 43:
                    i = 229810544;
                    break;
                case 44:
                    i = 164005144;
                    break;
                case 45:
                    i = 579969436;
                    break;
                case 46:
                    i = 445639169;
                    break;
                case 47:
                    i = -2102956785;
                    break;
                case 48:
                    i = 1439461643;
                    break;
                case 49:
                    i = 1071480138;
                    break;
                case 50:
                    i = -894572577;
                    break;
                case 51:
                    i = 435674676;
                    break;
                case 52:
                    i = 140659404;
                    break;
                case 53:
                    i = -1538459554;
                    break;
                case 54:
                    i = -50893053;
                    break;
                case 55:
                    i = -1466350294;
                    break;
                case 56:
                    i = 577424321;
                    break;
                case 57:
                    i = 262151228;
                    break;
                case 58:
                    i = -1381343318;
                    break;
                case 59:
                    i = -294965239;
                    break;
                case 60:
                    i = -737207897;
                    break;
                case 61:
                    i = 661695813;
                    break;
                case 62:
                    i = 1708317932;
                    break;
                case 63:
                    i = 650474619;
                    break;
                case 64:
                    i = -1921804379;
                    break;
                case 65:
                    i = 1761559732;
                    break;
                case 66:
                    i = -615044682;
                    break;
                case 67:
                    i = -2141172889;
                    break;
                case 68:
                    i = -1954987755;
                    break;
                case 69:
                    i = -1134990109;
                    break;
                case 70:
                    i = -952407250;
                    break;
                case 71:
                    i = 877499274;
                    break;
                case 72:
                    i = 1755932734;
                    break;
                case 73:
                    i = -1469399513;
                    break;
                case 74:
                    i = 1900534540;
                    break;
                case 75:
                    i = 1135957186;
                    break;
                case 76:
                    i = 65273295;
                    break;
                case 77:
                    i = -971482492;
                    break;
                case 78:
                    i = -639619273;
                    break;
                case 79:
                    i = 1886849240;
                    break;
                case 80:
                    i = -850998868;
                    break;
                case 81:
                    i = 44522526;
                    break;
                case 82:
                    i = 1652767396;
                    break;
                case 83:
                    i = -1594600395;
                    break;
                case 84:
                    i = -1337576356;
                    break;
                case 85:
                    i = -1398536271;
                    break;
                case 86:
                    i = -1219098242;
                    break;
                case 87:
                    i = 1382099191;
                    break;
                case 88:
                    i = -1235843024;
                    break;
                case 89:
                    i = 1669912145;
                    break;
                case 90:
                    i = 1754136029;
                    break;
                case 91:
                    i = 37780714;
                    break;
                case 92:
                    i = -1710306817;
                    break;
                case 93:
                    i = 1589753189;
                    break;
                case 94:
                    i = -1111380475;
                    break;
                case 95:
                    i = -25945161;
                    break;
                case 96:
                    i = -1248031157;
                    break;
                case 97:
                    i = 1033435550;
                    break;
                case 98:
                    i = 2137035554;
                    break;
                case 99:
                    i = -155634748;
                    break;
                case 100:
                    i = -2098037772;
                    break;
                case 101:
                    i = -1537150165;
                    break;
                case 102:
                    i = -1475495501;
                    break;
                case 103:
                    i = 299014416;
                    break;
                case 104:
                    i = -1366211136;
                    break;
                case 105:
                    i = 1560684018;
                    break;
                case 106:
                    i = -1734736403;
                    break;
                case 107:
                    i = 2000485412;
                    break;
                case 108:
                    i = 291854470;
                    break;
                case 109:
                    i = -547127775;
                    break;
                case 110:
                    i = -1172385428;
                    break;
                case 111:
                    i = -212306666;
                    break;
                case 112:
                    i = -1322150646;
                    break;
                case 113:
                    i = 24320949;
                    break;
                case 114:
                    i = -1434329400;
                    break;
                case 115:
                    i = 179710338;
                    break;
                case 116:
                    i = -1147028759;
                    break;
                case 117:
                    i = -569673068;
                    break;
                case 118:
                    i = -1665671442;
                    break;
                case 119:
                    i = -521144641;
                    break;
                case 120:
                    i = -995792899;
                    break;
                case 121:
                    i = -1685971911;
                    break;
                case 122:
                    i = 2141923984;
                    break;
                case 123:
                    i = 1666931584;
                    break;
                case 124:
                    i = -10561245;
                    break;
                case 125:
                    i = -813041001;
                    break;
                case 126:
                    i = -1996469178;
                    break;
                case 127:
                    i = 1061684984;
                    break;
                case 128:
                    i = -1342258686;
                    break;
                case 129:
                    i = -1942660613;
                    break;
                case 130:
                    i = -1270185327;
                    break;
                case 131:
                    i = 294507854;
                    break;
                case 132:
                    i = 1452862464;
                    break;
                case 133:
                    i = 1080546177;
                    break;
                case 134:
                    i = -1344380605;
                    break;
                case 135:
                    i = -1456135124;
                    break;
                case 136:
                    i = -1785498776;
                    break;
                case 137:
                    i = 763276987;
                    break;
                case 138:
                    i = 512830315;
                    break;
                case 139:
                    i = 339714605;
                    break;
                case 140:
                    i = 1141693083;
                    break;
                case 141:
                    i = 1103283596;
                    break;
                case 142:
                    i = 1570217889;
                    break;
                case 143:
                    i = -616089971;
                    break;
                case 144:
                    i = -2085403910;
                    break;
                case 145:
                    i = 1016640263;
                    break;
                case 146:
                    i = 2006924245;
                    break;
                case 147:
                    i = 1644921647;
                    break;
                case 148:
                    i = -1001818016;
                    break;
                case 149:
                    i = -2087128562;
                    break;
                case 150:
                    i = 912866618;
                    break;
                case 151:
                    i = -547479182;
                    break;
                case 152:
                    i = -205734597;
                    break;
                case 153:
                    i = 2013470155;
                    break;
                case 154:
                    i = 2061426857;
                    break;
                case 155:
                    i = 23638403;
                    break;
                case 156:
                    i = 1786273362;
                    break;
                case 157:
                    i = 933011583;
                    break;
                case 158:
                    i = 218801689;
                    break;
                case 159:
                    i = -884526026;
                    break;
                case 160:
                    i = -1898802223;
                    break;
                case 161:
                    i = -465803802;
                    break;
                case 162:
                    i = -639982607;
                    break;
                case 163:
                    i = -375098081;
                    break;
                case 164:
                    i = 1916813692;
                    break;
                case 165:
                    i = 122312674;
                    break;
                case 166:
                    i = 1078727452;
                    break;
                case 167:
                    i = -55746471;
                    break;
                case 168:
                    i = 1974696114;
                    break;
                case 169:
                    i = -1282224273;
                    break;
                case 170:
                    i = 1390463640;
                    break;
                case 171:
                    i = -1316256093;
                    break;
                case 172:
                    i = 442689946;
                    break;
                case 173:
                    i = 1161511009;
                    break;
                case 174:
                    i = 1094921144;
                    break;
                case 175:
                    i = -68794904;
                    break;
                case 176:
                    i = -1216962573;
                    break;
                case 177:
                    i = 1051112021;
                    break;
                case 178:
                    i = -251280547;
                    break;
                case 179:
                    i = 65879416;
                    break;
                case 180:
                    i = -1376210835;
                    break;
                case 181:
                    i = -957488794;
                    break;
                case 182:
                    i = -541607651;
                    break;
                case 183:
                    i = 375787233;
                    break;
                case 184:
                    i = -1724988455;
                    break;
                case 185:
                    i = -730326451;
                    break;
                case 186:
                    i = -61366209;
                    break;
                case 187:
                    i = -312306168;
                    break;
                case 188:
                    i = -1133801160;
                    break;
                case 189:
                    i = -2122375068;
                    break;
                case 190:
                    i = 1052930477;
                    break;
                case 191:
                    i = 1357125697;
                    break;
                case 192:
                    i = -826949131;
                    break;
                case 193:
                    i = 1780069974;
                    break;
                case 194:
                    i = 1767155349;
                    break;
                case 195:
                    i = 1510147790;
                    break;
                case 196:
                    i = 580111168;
                    break;
                case 197:
                    i = 420322216;
                    break;
                case 198:
                    i = -540031401;
                    break;
                case 199:
                    i = -2005242628;
                    break;
                case 200:
                    i = -886915465;
                    break;
                case 201:
                    i = 1533220243;
                    break;
                case 202:
                    i = -1493769045;
                    break;
                case 203:
                    i = -2064574132;
                    break;
                case 204:
                    i = -1315434301;
                    break;
                case 205:
                    i = 264327286;
                    break;
                case 206:
                    i = 108579770;
                    break;
                case 207:
                    i = 2034896711;
                    break;
                case 208:
                    i = -575873170;
                    break;
                case 209:
                    i = 2134652709;
                    break;
                case 210:
                    i = -2098796941;
                    break;
                case 211:
                    i = -1360467984;
                    break;
                case 212:
                    i = 1920156861;
                    break;
                case 213:
                    i = 649170715;
                    break;
                case 214:
                    i = -740021841;
                    break;
                case 215:
                    i = -395438316;
                    break;
                case 216:
                    i = -436431517;
                    break;
                case 217:
                    i = -883136010;
                    break;
                case 218:
                    i = 2074570437;
                    break;
                case 219:
                    i = 742021152;
                    break;
                case 220:
                    i = -1086205926;
                    break;
                case 221:
                    i = -802994483;
                    break;
                case 222:
                    i = -593418968;
                    break;
                case 223:
                    i = 1581750473;
                    break;
                case 224:
                    i = 153973599;
                    break;
                case 225:
                    i = -1533643459;
                    break;
                case 226:
                    i = 1087127787;
                    break;
                case 227:
                    i = -1109839217;
                    break;
                case 228:
                    i = -1380416544;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1205441104;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1473334422;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1251189463;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -150825905;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1039392755;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1368260741;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 879559002;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1872298357;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 57846738;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 2107677081;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1103262788;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -49308738;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 987953391;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1572004589;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1886731122;
                    break;
                case 244:
                    i = -1498956749;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1307895785;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 487893408;
                    break;
                case 247:
                    i = 2056423805;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1540895849;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -279677613;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -237645295;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 646084068;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1834982217;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -274648357;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1981153584;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -509931600;
                    break;
                default:
                    i = 271069378;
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
            Object[] objArr = new Object[8];
            f159a = objArr;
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
        for (String str : List.of((String) a((char) 1261305856), (String) a((char) 1472331777), (String) a((char) 1715339266), (String) a((char) (-410320893)))) {
            if (lowerCase.equalsIgnoreCase(Addon.a() + "kit") || str.toLowerCase().startsWith(lowerCase)) {
                arrayList.add(str);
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
        return ((Object[]) f159a)[c];
    }
}
