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

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/a/b.class */
public class b {
    private static final String i;
    private static final String j;
    private long h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f165a;
    static Object k;
    private int b = -1;
    private int c = -1;
    private int d = -1;
    private int e = -1;
    private int f = -1;
    private boolean g = false;

    static {
        int i2;
        byte[] bytes = "Ë¹,b\u001ah½EVAO\u008fh68}´5×{O\u0012à\u009e\u0081V©\u0014×rzÝC\u0084qo]d\u0000_,0s[\u0097¥\u001aÏ.\u0013¹|ß\u000bôék65@8(uO]zL\r\"Ã\u0099A\t%ûÖKI\u0097¸Ãuæ\u0007¢ù\u0093V\u0010@cï©nRft¼\u0010\bþ\"\u0011\bÙ\u0082[¾M\u0087®wì\u001blÜªh\u0090\u008c´XªÚNÜ';\u001e\u0093Ä´Ð6\u0011ÄÜB>#:!C\u0003¹dÂ\u001e\u0005%zÍëÀ\u0086\u0006Ê\u0001N<GáT\u0094¥\u0086bïè¾óVD\u0010Þ&=d\u00063 Ø\u001b\u000bó\u009f£\u009e/¨\f\"/;\u009aú©| }\u009a\u008f´ì\"ÖëÊ\u0088Þy!ÑÂ§\u00065°\u0096ã/IJ°\u0002å Pï\u00ad\u009am4\u0080nsª=^_\u008d'þÈ|X\u001e\u001e%ÙfÅ\u008b\u008d9d*È\b\u0002\r}u«íÇ¿øet/©\u001dµ$®ÆH\u0097\u0082\u0019ã¸KULü\u009a!\u0019ò\u009cÁëuM¼&\u001bæj#º¼Hé5\u001f\u00939\u0093\u001aÎ\u0092\u0012U^uûP?ä(¦ô\u009cçÇ\u001cÙ,\u001f)¸iE\u0005Ó\u0017\bbþ\u009eÿ\u001bX\u009cÞ\u0019Üû0tZdâ¾\u0001àA<!º2+çÐ/{í\u001blcü\u0082ºáú\u00adh*ª>ë\u0001V\u009d\u00ad\u0010\u0011CU\u0084&\u000e7|!cðfÜ\bÄ½\u0013ø2\u0087\u0018V¿Më'ò\u0018y£ÜÇD\u000bêØ\u0014\u001eÀ1nm´ËÔX3öÐø\u0004Ïù7¥·%´\u009d\u0095wfºÕØ\u0084\u001aÁ/¾\u008c1ßîÄ*û\u0013Fv\u0006ùÿTôÜÓÅ×)iu(\u0003Âà:¦üÕtÞ&,\u008bj\u001a\u0086µÑËkájLyK(-9´\u001döªº\njpAçè¡\u0011\u0000Gbñ$1\u0015qi;J°\u0011i\u0013\u0086h\u0081¸\u009fµ½½4\u0094\r!ÉôìI\u0012\u0083pîH\u007f\u0091|' É¬¹\u009e~\u0015¥ñoF\u0092\u009câ*n%3\u007fÈ?\u0094Ñ¦o\u009cÓáyÈ¡Ö±\u0097\b+<$p\n\u0091+y¸ûd1¶ãØfà¹\u0016J\u0006Á\u0091\u009e\u0090\u0019\u0018$8B½\u0015ÑC¨\u008c\u00036?}EM@\fSë\u0081\u0001«¾\u00916:Í*ç\u0018À\u007fññA¶x2\u0000ßQ\"\u0005dÁ4§<\u001d\u001c¡\u0011\u009eÖEq\u008dÉÝ,Ze)e\u009aB§*_èg^©\u0090ÊâÊµ\u001fD\u0092aÆn\u001caX>|\u00adÿÛO\u008e8\n\"}M*\u0090ºÚR8 µº`Q\u0095P÷@ÝPÑÿ\u000e5\bçsz\u0016ö\u0007z.Kµ@\u0006\u0085<úþoÃì\u009cÝ\u0005 \u001cyp´ä\u008eÛo:\u0000_e¢\r\u0090Ú\u009aÎ\u000e¸o;Åw÷}@\u0080¾\u0093aâ'ÎÏ\u000e\u0014B\u0005ù\u0080\b%R\u0080o*0¼T\u001b¥T\u000e\u0011U±±\u001bÈtß\u009bÑNH¹á± 7Ád»ÑRûÀq~<bJý±»Ã\u0017\u009f\u0098ô\u009c\u0018I®T\u0085ºLí÷\u008bN ë\u000f\u0000OU\u0091\u0088¨\u0092ùaNrÓ\u0082³\u0004{¥hfà*ËúX^uUá¶ñ\u00927Ï?Ò·J¹|\u008bq0=\u0012ñ²¬/ùõòåç [\u0011ÉR#¸\u009f&\u008cwNiµ\u0083jV×Þ\u009cQ·x!\u0098â+\u0080\u0001û^\u00adúÿºh\u008a\u0094°Î'\u001aíB¼?ì\u001b.¦*{Û\u0080@\u0083O\u001eDHÇïâ\u0005ÔÑËv\u0082\u0091ù¹õu\u001eK\u0080\u0098dpÅÖ8\u001a*Bî@^\u007fRl\u009dºøI:ÉPO\u001e\u0089BÔ\f\u0088UþÄËL'IiË\u001cØ\r¯%Ûz\u00ad#÷,Ê_¼g?¥=\u0013ºÁ»b\u00827½\u00advgÑ3õ\u000eÑù\u001d·\u008c`\u0006ÒHdN´É\u0013Õ\u0017fd:ÆO¾ðP\u0080ß#\u0006bTÉ\u008eª2g\u0096å\u008f\u009dý\u0091Ìùà{\u008béÇ\u009f´=_R\u0098¶\u0081\u001br¨^\u0093ñ\u008dtY°\u009b\u0019Ê\u001aÅÜ¢\b·s\u0097Þf¦3¸LÍ\u0004ì°fK\u0006ÿ\u0084\u0000¢\u001b_\u000eve::³\u008a\u0087\u008cáã@ãÛ]\u0086}ê\u0017û\nnr+>( Q¡u\u0095%\u0010v\bÆ$5\u0097\u0006D\"#\u0098×PZh\u001e\u0096½\u0087µæ\u0012Óµ\u0090pÖ6\u009a\u00072à*\u0093ï©\tNxÔ]E×\u009b\"4HÅÅ¶\u0017sâ0ÐóAÀì\u001e\u0097\u008f\u008c\u0092æð¡ån4µ@æ\u00072È`ua\u009cµº»\\c\u001cG$\u0007\u0083e^m3\u009e\u001f¸(\u009d.(§öB\u000fK_%=\u0017O\u0080 66Oh\u009f³øfÅGü\n<EnVV\u0089ÜÙÂÛ¾Oò ù-ÐÃÇî(l³\u0097|L;ÚÁà\u001e¬¶\u0000Ïå+(\u009f\u001e\u0011\u001c¡~ñçCN]Ò?\u0092\u0097mW¡P\u0010DZöI\u001f!íÉyk.Mà0ä¹£c)\u0018de\u0092Úª.,æ\u0000\u0099\n\u009dpê¦dù+ñª$\u0084\u0017ð¤µa\u0012k\u008dHÅ\u001565\u009bûJ±R9)\u0012<ÿ\u001bQbQ\u008f\u009dM8\u0015Ë\u0010®Ç3D-\u009f:Ò\u0004\u0016\u001aìé\u007f\u001fÿM\u0002/\u008fït_\rª]¦\rO5åp\u009b\u000b\bØ8Ü'ÈA·ÜN¬\u0007\u0088\u0097\u001d÷ÿ\u0094Âu¸ò\u0016\u008eg[v\u001cÚ¸=Aã%&<+\u0017C\u0093N\t3\u008c;\u009f^\u0007ÞçÊ:-Hð¥\u008b±\u0088é÷Lµ\u008e!¹ö.·¡\u0004È[\u0003I\fE-¸?%¬¯\u0097fl\u0096\n\t]ß\u0099ð4ÞI¢å)\u0013 \u0099\u0018\u009bØ\u0098\u0081örQ3\rnX:x\u001b\u001b¬òºxF\u009f\u0097Tgy«Jrv\r¶\u0084±¥ýDº=Ý<®àdì2~»Ø¹\n¸\u0098\u0081\u0081%b\u0007\u0011®\u001b\u009dOc|\u0083\u00149-ç²\u0091\u0087ýD½ý¤\u0016\u008e~M$3¶D\nehXi\u009dj¼\u009déc¹\u000be\u008aVOÐú\u0013º\u001dI/¼\u0082\u009dÐ%ý±\u008d\u0013½¹\u001fò¿\u0088v&¾ß\u001b,£»Ùê¬§v`Á\u0004\u0014\u0019\u001f\u008b)#i\u0094e\u0004r_Q]\"\u009a½\u008e¤ÙNi×-Jwí'8M±\u0083æ\u0080êÏ\u0098\"ú\u0015\u0092¢®<Ö|Òdv0\u009f\\ú\u00adëO=^¼@)ºe\u001b±ÔÞ7\u001a®sÀÑöP¿u°¢.¬Æ\u0087ÈIøëf¤Á\u0016U]G\u0096\u0084 ^Ý/\u000e£zr%\u009cª·âJ¬òìD\u001dü".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0011`\u0001yÁ\u008b\u0002g".getBytes("ISO_8859_1");
        int i3 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i3] & 255) {
                case 0:
                    i2 = -7594904;
                    break;
                case 1:
                    i2 = 544370334;
                    break;
                case 2:
                    i2 = -1207309455;
                    break;
                case 3:
                    i2 = 317020353;
                    break;
                case 4:
                    i2 = -1956125605;
                    break;
                case 5:
                    i2 = 2039265983;
                    break;
                case 6:
                    i2 = -946672932;
                    break;
                case 7:
                    i2 = 913438668;
                    break;
                case 8:
                    i2 = -236168446;
                    break;
                case 9:
                    i2 = 1939267104;
                    break;
                case 10:
                    i2 = 1793567959;
                    break;
                case 11:
                    i2 = -729261289;
                    break;
                case 12:
                    i2 = -227752207;
                    break;
                case 13:
                    i2 = -903965652;
                    break;
                case 14:
                    i2 = -1119836591;
                    break;
                case 15:
                    i2 = 1081009055;
                    break;
                case 16:
                    i2 = -1870086372;
                    break;
                case 17:
                    i2 = -870448525;
                    break;
                case 18:
                    i2 = 1217965087;
                    break;
                case 19:
                    i2 = -38979022;
                    break;
                case 20:
                    i2 = 1916716968;
                    break;
                case 21:
                    i2 = 718385457;
                    break;
                case 22:
                    i2 = 1546754475;
                    break;
                case 23:
                    i2 = 587835876;
                    break;
                case 24:
                    i2 = -1643880472;
                    break;
                case 25:
                    i2 = -972647159;
                    break;
                case 26:
                    i2 = -180904126;
                    break;
                case 27:
                    i2 = -63052838;
                    break;
                case 28:
                    i2 = 312465005;
                    break;
                case 29:
                    i2 = -1259561156;
                    break;
                case 30:
                    i2 = 7310416;
                    break;
                case 31:
                    i2 = -1012039035;
                    break;
                case 32:
                    i2 = -1985147017;
                    break;
                case 33:
                    i2 = 272542618;
                    break;
                case 34:
                    i2 = -1041537353;
                    break;
                case 35:
                    i2 = -1788440746;
                    break;
                case 36:
                    i2 = -898115758;
                    break;
                case 37:
                    i2 = 2019082397;
                    break;
                case 38:
                    i2 = 1065624739;
                    break;
                case 39:
                    i2 = -564739587;
                    break;
                case 40:
                    i2 = 174825366;
                    break;
                case 41:
                    i2 = 1944185712;
                    break;
                case 42:
                    i2 = 193881294;
                    break;
                case 43:
                    i2 = -64599102;
                    break;
                case 44:
                    i2 = -872302208;
                    break;
                case 45:
                    i2 = -1841346839;
                    break;
                case 46:
                    i2 = 1512793796;
                    break;
                case 47:
                    i2 = 500394591;
                    break;
                case 48:
                    i2 = -1441507573;
                    break;
                case 49:
                    i2 = 2086260779;
                    break;
                case 50:
                    i2 = -201937416;
                    break;
                case 51:
                    i2 = -1187508037;
                    break;
                case 52:
                    i2 = 1158541230;
                    break;
                case 53:
                    i2 = -1768340780;
                    break;
                case 54:
                    i2 = 535039214;
                    break;
                case 55:
                    i2 = -1202368977;
                    break;
                case 56:
                    i2 = -1361979788;
                    break;
                case 57:
                    i2 = -1802371415;
                    break;
                case 58:
                    i2 = -1154940880;
                    break;
                case 59:
                    i2 = 1624664981;
                    break;
                case 60:
                    i2 = -491510464;
                    break;
                case 61:
                    i2 = -234570502;
                    break;
                case 62:
                    i2 = 1413980733;
                    break;
                case 63:
                    i2 = -1829257515;
                    break;
                case 64:
                    i2 = 228865285;
                    break;
                case 65:
                    i2 = 28485318;
                    break;
                case 66:
                    i2 = -1660907915;
                    break;
                case 67:
                    i2 = 1629207058;
                    break;
                case 68:
                    i2 = 957240582;
                    break;
                case 69:
                    i2 = -2123307549;
                    break;
                case 70:
                    i2 = -111902766;
                    break;
                case 71:
                    i2 = -518337699;
                    break;
                case 72:
                    i2 = -1238467239;
                    break;
                case 73:
                    i2 = 1244193;
                    break;
                case 74:
                    i2 = 1595250913;
                    break;
                case 75:
                    i2 = 167832842;
                    break;
                case 76:
                    i2 = -388554021;
                    break;
                case 77:
                    i2 = -42774607;
                    break;
                case 78:
                    i2 = 1561559587;
                    break;
                case 79:
                    i2 = 783685156;
                    break;
                case 80:
                    i2 = -1790153081;
                    break;
                case 81:
                    i2 = 1800780918;
                    break;
                case 82:
                    i2 = -1444095265;
                    break;
                case 83:
                    i2 = 1312613389;
                    break;
                case 84:
                    i2 = -33192127;
                    break;
                case 85:
                    i2 = -10995318;
                    break;
                case 86:
                    i2 = 1816373228;
                    break;
                case 87:
                    i2 = -955961830;
                    break;
                case 88:
                    i2 = 556439582;
                    break;
                case 89:
                    i2 = -958284968;
                    break;
                case 90:
                    i2 = -541474475;
                    break;
                case 91:
                    i2 = -1568254423;
                    break;
                case 92:
                    i2 = -1950361653;
                    break;
                case 93:
                    i2 = 1447030930;
                    break;
                case 94:
                    i2 = -1762301195;
                    break;
                case 95:
                    i2 = 1932494638;
                    break;
                case 96:
                    i2 = 517651535;
                    break;
                case 97:
                    i2 = 807964473;
                    break;
                case 98:
                    i2 = 1648196705;
                    break;
                case 99:
                    i2 = -822458290;
                    break;
                case 100:
                    i2 = -79688610;
                    break;
                case 101:
                    i2 = 450575000;
                    break;
                case 102:
                    i2 = -2025850695;
                    break;
                case 103:
                    i2 = -1630669293;
                    break;
                case 104:
                    i2 = -1767995083;
                    break;
                case 105:
                    i2 = -1066581095;
                    break;
                case 106:
                    i2 = 546099003;
                    break;
                case 107:
                    i2 = 2091457132;
                    break;
                case 108:
                    i2 = -595369730;
                    break;
                case 109:
                    i2 = 1889062592;
                    break;
                case 110:
                    i2 = 91894359;
                    break;
                case 111:
                    i2 = 175095696;
                    break;
                case 112:
                    i2 = -1721590112;
                    break;
                case 113:
                    i2 = 670898537;
                    break;
                case 114:
                    i2 = -725170888;
                    break;
                case 115:
                    i2 = -947119838;
                    break;
                case 116:
                    i2 = 1222591949;
                    break;
                case 117:
                    i2 = 727050421;
                    break;
                case 118:
                    i2 = -1465810723;
                    break;
                case 119:
                    i2 = 1451310279;
                    break;
                case 120:
                    i2 = -1893474073;
                    break;
                case 121:
                    i2 = -653499798;
                    break;
                case 122:
                    i2 = -1861868543;
                    break;
                case 123:
                    i2 = 593866001;
                    break;
                case 124:
                    i2 = 282433807;
                    break;
                case 125:
                    i2 = -1595679312;
                    break;
                case 126:
                    i2 = 1557689672;
                    break;
                case 127:
                    i2 = -617215893;
                    break;
                case 128:
                    i2 = 1127819248;
                    break;
                case 129:
                    i2 = -324444430;
                    break;
                case 130:
                    i2 = 437763542;
                    break;
                case 131:
                    i2 = 1884163591;
                    break;
                case 132:
                    i2 = -4047650;
                    break;
                case 133:
                    i2 = -973811645;
                    break;
                case 134:
                    i2 = 1562852596;
                    break;
                case 135:
                    i2 = 1951974408;
                    break;
                case 136:
                    i2 = -927258090;
                    break;
                case 137:
                    i2 = 142031072;
                    break;
                case 138:
                    i2 = 364872400;
                    break;
                case 139:
                    i2 = 837717812;
                    break;
                case 140:
                    i2 = 2033970415;
                    break;
                case 141:
                    i2 = 1447127410;
                    break;
                case 142:
                    i2 = -119021250;
                    break;
                case 143:
                    i2 = 572678710;
                    break;
                case 144:
                    i2 = -1635462669;
                    break;
                case 145:
                    i2 = -266141365;
                    break;
                case 146:
                    i2 = 1100379302;
                    break;
                case 147:
                    i2 = 2058187938;
                    break;
                case 148:
                    i2 = -1790806862;
                    break;
                case 149:
                    i2 = 804889427;
                    break;
                case 150:
                    i2 = 1619550601;
                    break;
                case 151:
                    i2 = -1568994161;
                    break;
                case 152:
                    i2 = 797294917;
                    break;
                case 153:
                    i2 = 432327658;
                    break;
                case 154:
                    i2 = -1093969053;
                    break;
                case 155:
                    i2 = 1112301336;
                    break;
                case 156:
                    i2 = -1449907821;
                    break;
                case 157:
                    i2 = 986884186;
                    break;
                case 158:
                    i2 = -1064531571;
                    break;
                case 159:
                    i2 = 1883672546;
                    break;
                case 160:
                    i2 = -379499640;
                    break;
                case 161:
                    i2 = -1868640894;
                    break;
                case 162:
                    i2 = -28290758;
                    break;
                case 163:
                    i2 = -1917107820;
                    break;
                case 164:
                    i2 = -540755254;
                    break;
                case 165:
                    i2 = 725860220;
                    break;
                case 166:
                    i2 = 620343251;
                    break;
                case 167:
                    i2 = -392274336;
                    break;
                case 168:
                    i2 = -1466721138;
                    break;
                case 169:
                    i2 = -1377003990;
                    break;
                case 170:
                    i2 = 4136699;
                    break;
                case 171:
                    i2 = 69331835;
                    break;
                case 172:
                    i2 = 284118553;
                    break;
                case 173:
                    i2 = 851724087;
                    break;
                case 174:
                    i2 = -90820115;
                    break;
                case 175:
                    i2 = -1340399041;
                    break;
                case 176:
                    i2 = 647448953;
                    break;
                case 177:
                    i2 = -1280028925;
                    break;
                case 178:
                    i2 = 1753113278;
                    break;
                case 179:
                    i2 = 1264721664;
                    break;
                case 180:
                    i2 = -1591872617;
                    break;
                case 181:
                    i2 = 907854970;
                    break;
                case 182:
                    i2 = -2035890907;
                    break;
                case 183:
                    i2 = -728769715;
                    break;
                case 184:
                    i2 = 1808080925;
                    break;
                case 185:
                    i2 = 567022980;
                    break;
                case 186:
                    i2 = 1643220424;
                    break;
                case 187:
                    i2 = -862699645;
                    break;
                case 188:
                    i2 = 2109758504;
                    break;
                case 189:
                    i2 = 1931279172;
                    break;
                case 190:
                    i2 = 1494458794;
                    break;
                case 191:
                    i2 = -1848078320;
                    break;
                case 192:
                    i2 = 65557688;
                    break;
                case 193:
                    i2 = -1316660541;
                    break;
                case 194:
                    i2 = 1757261156;
                    break;
                case 195:
                    i2 = 1329627069;
                    break;
                case 196:
                    i2 = -1278480439;
                    break;
                case 197:
                    i2 = -1756814949;
                    break;
                case 198:
                    i2 = -1876989651;
                    break;
                case 199:
                    i2 = 312381510;
                    break;
                case 200:
                    i2 = -641667411;
                    break;
                case 201:
                    i2 = 1085299839;
                    break;
                case 202:
                    i2 = -613611853;
                    break;
                case 203:
                    i2 = 810988556;
                    break;
                case 204:
                    i2 = 1264526516;
                    break;
                case 205:
                    i2 = 693113674;
                    break;
                case 206:
                    i2 = -1072040458;
                    break;
                case 207:
                    i2 = 3424943;
                    break;
                case 208:
                    i2 = 720280319;
                    break;
                case 209:
                    i2 = -1729518684;
                    break;
                case 210:
                    i2 = -1577353493;
                    break;
                case 211:
                    i2 = -668555225;
                    break;
                case 212:
                    i2 = 939668839;
                    break;
                case 213:
                    i2 = -816011604;
                    break;
                case 214:
                    i2 = 1958272975;
                    break;
                case 215:
                    i2 = 921339365;
                    break;
                case 216:
                    i2 = -84035887;
                    break;
                case 217:
                    i2 = -329015269;
                    break;
                case 218:
                    i2 = 1360386188;
                    break;
                case 219:
                    i2 = 2027619228;
                    break;
                case 220:
                    i2 = 903813733;
                    break;
                case 221:
                    i2 = 1821639790;
                    break;
                case 222:
                    i2 = -1929385165;
                    break;
                case 223:
                    i2 = 2122424710;
                    break;
                case 224:
                    i2 = -913260675;
                    break;
                case 225:
                    i2 = 362694873;
                    break;
                case 226:
                    i2 = -283788716;
                    break;
                case 227:
                    i2 = 221824866;
                    break;
                case 228:
                    i2 = 1569380491;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i2 = 1213404325;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i2 = 635647420;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i2 = -1198011743;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i2 = 350225534;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i2 = 599706972;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i2 = -410743020;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i2 = 94720694;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i2 = 289022284;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i2 = 1912405495;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i2 = 1661809991;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i2 = -1858655467;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i2 = 1594469390;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i2 = -2122751112;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i2 = -919655483;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i2 = 263520129;
                    break;
                case 244:
                    i2 = -1485094470;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i2 = 1550625681;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i2 = 678597848;
                    break;
                case 247:
                    i2 = 1608879353;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i2 = 32248231;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i2 = 280957444;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i2 = 571755004;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i2 = -356235738;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i2 = -523280410;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i2 = 1012626543;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i2 = -1029846682;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i2 = -1848148151;
                    break;
                default:
                    i2 = 444882946;
                    break;
            }
            int i4 = i3;
            i3++;
            bytes[i4] = (byte) i2;
        } while (i3 != length);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes2)), new IvParameterSpec(new byte[8]));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        int length2 = bArrDoFinal.length;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.reset();
        int i5 = length2 - 32;
        messageDigest.update(bArrDoFinal, 0, i5);
        byte[] bArrDigest = messageDigest.digest();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        do {
            i7 |= bArrDoFinal[i5 + i6] ^ bArrDigest[i6];
            i6++;
        } while (i6 != 32);
        if (i7 == 0) {
            Object[] objArr = new Object[7];
            k = objArr;
            int i9 = 0;
            do {
                int i10 = i9;
                int i11 = i9 + 1;
                int i12 = i11 + 1;
                int i13 = (bArrDoFinal[i10] & 255) | ((bArrDoFinal[i11] & 255) << 8);
                byte[] bArr = new byte[i13];
                System.arraycopy(bArrDoFinal, i12, bArr, 0, i13);
                i9 = i12 + i13;
                int i14 = i8;
                i8++;
                objArr[i14] = new String(bArr, "UTF-8").intern();
            } while (i9 != i5);
        }
        j = (String) f((char) (-1031340032));
        i = (String) f((char) 1024851969);
    }

    public void c() {
        if (this.g) {
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            int iMethod_4489 = class_310VarMethod_1551.method_22683().method_4489();
            int iMethod_4506 = class_310VarMethod_1551.method_22683().method_4506();
            float fCurrentTimeMillis = (System.currentTimeMillis() - this.h) / 1000.0f;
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

    public static b a() {
        if (f165a == null) {
            f165a = new b();
        }
        return f165a;
    }

    private b() {
    }

    public void b() {
        if (this.g) {
            return;
        }
        try {
            int iD = d(35633, (String) f((char) (-502923263)));
            int iD2 = d(35632, (String) f((char) (-1938292736)));
            this.b = GL20.glCreateProgram();
            GL20.glAttachShader(this.b, iD);
            GL20.glAttachShader(this.b, iD2);
            GL20.glBindAttribLocation(this.b, 0, (String) f((char) 325255170));
            GL20.glLinkProgram(this.b);
            if (GL20.glGetProgrami(this.b, 35714) == 0) {
                throw new RuntimeException("Shader link error: " + GL20.glGetProgramInfoLog(this.b));
            }
            GL20.glDeleteShader(iD);
            GL20.glDeleteShader(iD2);
            this.e = GL20.glGetUniformLocation(this.b, (String) f((char) 432603139));
            this.f = GL20.glGetUniformLocation(this.b, (String) f((char) 1246035972));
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
            this.h = System.currentTimeMillis();
            this.g = true;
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
        int iGlGetUniformLocation = GL20.glGetUniformLocation(this.b, (String) f((char) (-1263861755)));
        int iGlGetUniformLocation2 = GL20.glGetUniformLocation(this.b, (String) f((char) 1886912518));
        if (iGlGetUniformLocation >= 0) {
            GL20.glUniformMatrix4fv(iGlGetUniformLocation, false, fArr);
        }
        if (iGlGetUniformLocation2 >= 0) {
            GL20.glUniformMatrix4fv(iGlGetUniformLocation2, false, fArr2);
        }
    }

    private static Object f(char c) {
        return ((Object[]) k)[c];
    }
}
