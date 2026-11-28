package okio.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okio.Base64;
import okio.Buffer;
import okio.SegmentedByteString;
import okio._JvmPlatformKt;
import org.bytedeco.ffmpeg.global.avcodec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-ByteString, reason: invalid class name */
/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/okio-jvm-3.6.0.jar:okio/internal/-ByteString.class */
@Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0080\b\u001a\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a\r\u0010\u0011\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0080\b\u001a-\u0010\u0016\u001a\u00020\u0017*\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\u000f\u0010\u001c\u001a\u0004\u0018\u00010\f*\u00020\u0012H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\f*\u00020\u0012H\u0080\b\u001a\r\u0010\u001e\u001a\u00020\f*\u00020\u0012H\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\f2\u0006\u0010!\u001a\u00020\tH\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0080\b\u001a\u0017\u0010\"\u001a\u00020 *\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010#H\u0080\b\u001a\u0015\u0010$\u001a\u00020%*\u00020\f2\u0006\u0010&\u001a\u00020\u0007H\u0080\b\u001a\r\u0010'\u001a\u00020\u0007*\u00020\fH\u0080\b\u001a\r\u0010(\u001a\u00020\u0007*\u00020\fH\u0080\b\u001a\r\u0010)\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\u001d\u0010*\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a\r\u0010,\u001a\u00020\t*\u00020\fH\u0080\b\u001a\u001d\u0010-\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010-\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a-\u0010.\u001a\u00020 *\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a-\u0010.\u001a\u00020 *\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00100\u001a\u00020 *\u00020\f2\u0006\u00101\u001a\u00020\tH\u0080\b\u001a\u0015\u00100\u001a\u00020 *\u00020\f2\u0006\u00101\u001a\u00020\fH\u0080\b\u001a\u001d\u00102\u001a\u00020\f*\u00020\f2\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007H\u0080\b\u001a\r\u00105\u001a\u00020\f*\u00020\fH\u0080\b\u001a\r\u00106\u001a\u00020\f*\u00020\fH\u0080\b\u001a\r\u00107\u001a\u00020\t*\u00020\fH\u0080\b\u001a\u001d\u00108\u001a\u00020\f*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\r\u0010:\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a$\u0010;\u001a\u00020\u0017*\u00020\f2\u0006\u0010<\u001a\u00020=2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006>"}, d2 = {"HEX_DIGIT_CHARS", HttpUrl.FRAGMENT_ENCODE_SET, "getHEX_DIGIT_CHARS$annotations", "()V", "getHEX_DIGIT_CHARS", "()[C", "codePointIndexToCharIndex", HttpUrl.FRAGMENT_ENCODE_SET, "s", HttpUrl.FRAGMENT_ENCODE_SET, "codePointCount", "commonOf", "Lokio/ByteString;", "data", "decodeHexDigit", "c", HttpUrl.FRAGMENT_ENCODE_SET, "commonBase64", HttpUrl.FRAGMENT_ENCODE_SET, "commonBase64Url", "commonCompareTo", "other", "commonCopyInto", HttpUrl.FRAGMENT_ENCODE_SET, "offset", "target", "targetOffset", "byteCount", "commonDecodeBase64", "commonDecodeHex", "commonEncodeUtf8", "commonEndsWith", HttpUrl.FRAGMENT_ENCODE_SET, "suffix", "commonEquals", HttpUrl.FRAGMENT_ENCODE_SET, "commonGetByte", HttpUrl.FRAGMENT_ENCODE_SET, "pos", "commonGetSize", "commonHashCode", "commonHex", "commonIndexOf", "fromIndex", "commonInternalArray", "commonLastIndexOf", "commonRangeEquals", "otherOffset", "commonStartsWith", "prefix", "commonSubstring", "beginIndex", "endIndex", "commonToAsciiLowercase", "commonToAsciiUppercase", "commonToByteArray", "commonToByteString", "commonToString", "commonUtf8", "commonWrite", "buffer", "Lokio/Buffer;", "okio"})
@JvmName(name = "-ByteString")
@SourceDebugExtension({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utf8.kt\nokio/Utf8\n*L\n1#1,363:1\n131#1,2:369\n133#1,9:372\n68#2:364\n74#2:365\n74#2:367\n74#2:368\n68#2:396\n74#2:408\n1#3:366\n1#3:371\n212#4,7:381\n122#4:388\n219#4,5:389\n122#4:394\n226#4:395\n228#4:397\n397#4,2:398\n122#4:400\n400#4,6:401\n127#4:407\n406#4:409\n122#4:410\n407#4,13:411\n122#4:424\n422#4:425\n122#4:426\n425#4:427\n230#4,3:428\n440#4,3:431\n122#4:434\n443#4:435\n127#4:436\n446#4,10:437\n127#4:447\n456#4:448\n122#4:449\n457#4,4:450\n127#4:454\n461#4:455\n122#4:456\n462#4,14:457\n122#4:471\n477#4,2:472\n122#4:474\n481#4:475\n122#4:476\n484#4:477\n234#4,3:478\n500#4,3:481\n122#4:484\n503#4:485\n127#4:486\n506#4,2:487\n127#4:489\n510#4,10:490\n127#4:500\n520#4:501\n122#4:502\n521#4,4:503\n127#4:507\n525#4:508\n122#4:509\n526#4,4:510\n127#4:514\n530#4:515\n122#4:516\n531#4,15:517\n122#4:532\n547#4,2:533\n122#4:535\n550#4,2:536\n122#4:538\n554#4:539\n122#4:540\n557#4:541\n241#4:542\n122#4:543\n242#4,5:544\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n*L\n329#1:369,2\n329#1:372,9\n67#1:364\n68#1:365\n258#1:367\n259#1:368\n348#1:396\n348#1:408\n329#1:371\n348#1:381,7\n353#1:388\n348#1:389,5\n353#1:394\n348#1:395\n348#1:397\n348#1:398,2\n353#1:400\n348#1:401,6\n348#1:407\n348#1:409\n353#1:410\n348#1:411,13\n353#1:424\n348#1:425\n353#1:426\n348#1:427\n348#1:428,3\n348#1:431,3\n353#1:434\n348#1:435\n348#1:436\n348#1:437,10\n348#1:447\n348#1:448\n353#1:449\n348#1:450,4\n348#1:454\n348#1:455\n353#1:456\n348#1:457,14\n353#1:471\n348#1:472,2\n353#1:474\n348#1:475\n353#1:476\n348#1:477\n348#1:478,3\n348#1:481,3\n353#1:484\n348#1:485\n348#1:486\n348#1:487,2\n348#1:489\n348#1:490,10\n348#1:500\n348#1:501\n353#1:502\n348#1:503,4\n348#1:507\n348#1:508\n353#1:509\n348#1:510,4\n348#1:514\n348#1:515\n353#1:516\n348#1:517,15\n353#1:532\n348#1:533,2\n353#1:535\n348#1:536,2\n353#1:538\n348#1:539\n353#1:540\n348#1:541\n348#1:542\n353#1:543\n348#1:544,5\n*E\n"})
public final class ByteString {

    @NotNull
    private static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static /* synthetic */ void getHEX_DIGIT_CHARS$annotations() {
    }

    @NotNull
    public static final String commonUtf8(@NotNull okio.ByteString $this$commonUtf8) {
        Intrinsics.checkNotNullParameter($this$commonUtf8, "<this>");
        String result = $this$commonUtf8.getUtf8$okio();
        if (result == null) {
            result = _JvmPlatformKt.toUtf8String($this$commonUtf8.internalArray$okio());
            $this$commonUtf8.setUtf8$okio(result);
        }
        return result;
    }

    @NotNull
    public static final String commonBase64(@NotNull okio.ByteString $this$commonBase64) {
        Intrinsics.checkNotNullParameter($this$commonBase64, "<this>");
        return Base64.encodeBase64$default($this$commonBase64.getData$okio(), null, 1, null);
    }

    @NotNull
    public static final String commonBase64Url(@NotNull okio.ByteString $this$commonBase64Url) {
        Intrinsics.checkNotNullParameter($this$commonBase64Url, "<this>");
        return Base64.encodeBase64($this$commonBase64Url.getData$okio(), Base64.getBASE64_URL_SAFE());
    }

    @NotNull
    public static final char[] getHEX_DIGIT_CHARS() {
        return HEX_DIGIT_CHARS;
    }

    @NotNull
    public static final String commonHex(@NotNull okio.ByteString $this$commonHex) {
        Intrinsics.checkNotNullParameter($this$commonHex, "<this>");
        char[] result = new char[$this$commonHex.getData$okio().length * 2];
        int c = 0;
        for (byte b : $this$commonHex.getData$okio()) {
            int i = c;
            int c2 = c + 1;
            result[i] = getHEX_DIGIT_CHARS()[(b >> 4) & 15];
            c = c2 + 1;
            result[c2] = getHEX_DIGIT_CHARS()[b & 15];
        }
        return StringsKt.concatToString(result);
    }

    @NotNull
    public static final okio.ByteString commonToAsciiLowercase(@NotNull okio.ByteString $this$commonToAsciiLowercase) {
        Intrinsics.checkNotNullParameter($this$commonToAsciiLowercase, "<this>");
        for (int i = 0; i < $this$commonToAsciiLowercase.getData$okio().length; i++) {
            byte c = $this$commonToAsciiLowercase.getData$okio()[i];
            if (c >= 65 && c <= 90) {
                byte[] data$okio = $this$commonToAsciiLowercase.getData$okio();
                byte[] lowercase = Arrays.copyOf(data$okio, data$okio.length);
                Intrinsics.checkNotNullExpressionValue(lowercase, "copyOf(this, size)");
                int i2 = i;
                int i3 = i + 1;
                lowercase[i2] = (byte) (c - (-32));
                while (i3 < lowercase.length) {
                    byte c2 = lowercase[i3];
                    if (c2 < 65 || c2 > 90) {
                        i3++;
                    } else {
                        lowercase[i3] = (byte) (c2 - (-32));
                        i3++;
                    }
                }
                return new okio.ByteString(lowercase);
            }
        }
        return $this$commonToAsciiLowercase;
    }

    @NotNull
    public static final okio.ByteString commonToAsciiUppercase(@NotNull okio.ByteString $this$commonToAsciiUppercase) {
        Intrinsics.checkNotNullParameter($this$commonToAsciiUppercase, "<this>");
        for (int i = 0; i < $this$commonToAsciiUppercase.getData$okio().length; i++) {
            byte c = $this$commonToAsciiUppercase.getData$okio()[i];
            if (c >= 97 && c <= 122) {
                byte[] data$okio = $this$commonToAsciiUppercase.getData$okio();
                byte[] lowercase = Arrays.copyOf(data$okio, data$okio.length);
                Intrinsics.checkNotNullExpressionValue(lowercase, "copyOf(this, size)");
                int i2 = i;
                int i3 = i + 1;
                lowercase[i2] = (byte) (c - 32);
                while (i3 < lowercase.length) {
                    byte c2 = lowercase[i3];
                    if (c2 < 97 || c2 > 122) {
                        i3++;
                    } else {
                        lowercase[i3] = (byte) (c2 - 32);
                        i3++;
                    }
                }
                return new okio.ByteString(lowercase);
            }
        }
        return $this$commonToAsciiUppercase;
    }

    @NotNull
    public static final okio.ByteString commonSubstring(@NotNull okio.ByteString $this$commonSubstring, int beginIndex, int endIndex) {
        Intrinsics.checkNotNullParameter($this$commonSubstring, "<this>");
        int endIndex2 = SegmentedByteString.resolveDefaultParameter($this$commonSubstring, endIndex);
        if (!(beginIndex >= 0)) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        if (!(endIndex2 <= $this$commonSubstring.getData$okio().length)) {
            throw new IllegalArgumentException(("endIndex > length(" + $this$commonSubstring.getData$okio().length + ')').toString());
        }
        int subLen = endIndex2 - beginIndex;
        if (!(subLen >= 0)) {
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        if (beginIndex == 0 && endIndex2 == $this$commonSubstring.getData$okio().length) {
            return $this$commonSubstring;
        }
        return new okio.ByteString(ArraysKt.copyOfRange($this$commonSubstring.getData$okio(), beginIndex, endIndex2));
    }

    public static final byte commonGetByte(@NotNull okio.ByteString $this$commonGetByte, int pos) {
        Intrinsics.checkNotNullParameter($this$commonGetByte, "<this>");
        return $this$commonGetByte.getData$okio()[pos];
    }

    public static final int commonGetSize(@NotNull okio.ByteString $this$commonGetSize) {
        Intrinsics.checkNotNullParameter($this$commonGetSize, "<this>");
        return $this$commonGetSize.getData$okio().length;
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull okio.ByteString $this$commonToByteArray) {
        Intrinsics.checkNotNullParameter($this$commonToByteArray, "<this>");
        byte[] data$okio = $this$commonToByteArray.getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    @NotNull
    public static final byte[] commonInternalArray(@NotNull okio.ByteString $this$commonInternalArray) {
        Intrinsics.checkNotNullParameter($this$commonInternalArray, "<this>");
        return $this$commonInternalArray.getData$okio();
    }

    public static final boolean commonRangeEquals(@NotNull okio.ByteString $this$commonRangeEquals, int offset, @NotNull okio.ByteString other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRangeEquals, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return other.rangeEquals(otherOffset, $this$commonRangeEquals.getData$okio(), offset, byteCount);
    }

    public static final boolean commonRangeEquals(@NotNull okio.ByteString $this$commonRangeEquals, int offset, @NotNull byte[] other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRangeEquals, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return offset >= 0 && offset <= $this$commonRangeEquals.getData$okio().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && SegmentedByteString.arrayRangeEquals($this$commonRangeEquals.getData$okio(), offset, other, otherOffset, byteCount);
    }

    public static final void commonCopyInto(@NotNull okio.ByteString $this$commonCopyInto, int offset, @NotNull byte[] target, int targetOffset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonCopyInto, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        ArraysKt.copyInto($this$commonCopyInto.getData$okio(), target, targetOffset, offset, offset + byteCount);
    }

    public static final boolean commonStartsWith(@NotNull okio.ByteString $this$commonStartsWith, @NotNull okio.ByteString prefix) {
        Intrinsics.checkNotNullParameter($this$commonStartsWith, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return $this$commonStartsWith.rangeEquals(0, prefix, 0, prefix.size());
    }

    public static final boolean commonStartsWith(@NotNull okio.ByteString $this$commonStartsWith, @NotNull byte[] prefix) {
        Intrinsics.checkNotNullParameter($this$commonStartsWith, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return $this$commonStartsWith.rangeEquals(0, prefix, 0, prefix.length);
    }

    public static final boolean commonEndsWith(@NotNull okio.ByteString $this$commonEndsWith, @NotNull okio.ByteString suffix) {
        Intrinsics.checkNotNullParameter($this$commonEndsWith, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return $this$commonEndsWith.rangeEquals($this$commonEndsWith.size() - suffix.size(), suffix, 0, suffix.size());
    }

    public static final boolean commonEndsWith(@NotNull okio.ByteString $this$commonEndsWith, @NotNull byte[] suffix) {
        Intrinsics.checkNotNullParameter($this$commonEndsWith, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return $this$commonEndsWith.rangeEquals($this$commonEndsWith.size() - suffix.length, suffix, 0, suffix.length);
    }

    public static final int commonIndexOf(@NotNull okio.ByteString $this$commonIndexOf, @NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter($this$commonIndexOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int limit = $this$commonIndexOf.getData$okio().length - other.length;
        int i = Math.max(fromIndex, 0);
        if (i <= limit) {
            while (!SegmentedByteString.arrayRangeEquals($this$commonIndexOf.getData$okio(), i, other, 0, other.length)) {
                if (i == limit) {
                    return -1;
                }
                i++;
            }
            return i;
        }
        return -1;
    }

    public static final int commonLastIndexOf(@NotNull okio.ByteString $this$commonLastIndexOf, @NotNull okio.ByteString other, int fromIndex) {
        Intrinsics.checkNotNullParameter($this$commonLastIndexOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return $this$commonLastIndexOf.lastIndexOf(other.internalArray$okio(), fromIndex);
    }

    public static final int commonLastIndexOf(@NotNull okio.ByteString $this$commonLastIndexOf, @NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter($this$commonLastIndexOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int fromIndex2 = SegmentedByteString.resolveDefaultParameter($this$commonLastIndexOf, fromIndex);
        int limit = $this$commonLastIndexOf.getData$okio().length - other.length;
        for (int i = Math.min(fromIndex2, limit); -1 < i; i--) {
            if (SegmentedByteString.arrayRangeEquals($this$commonLastIndexOf.getData$okio(), i, other, 0, other.length)) {
                return i;
            }
        }
        return -1;
    }

    public static final boolean commonEquals(@NotNull okio.ByteString $this$commonEquals, @Nullable Object other) {
        Intrinsics.checkNotNullParameter($this$commonEquals, "<this>");
        if (other == $this$commonEquals) {
            return true;
        }
        return (other instanceof okio.ByteString) && ((okio.ByteString) other).size() == $this$commonEquals.getData$okio().length && ((okio.ByteString) other).rangeEquals(0, $this$commonEquals.getData$okio(), 0, $this$commonEquals.getData$okio().length);
    }

    public static final int commonHashCode(@NotNull okio.ByteString $this$commonHashCode) {
        Intrinsics.checkNotNullParameter($this$commonHashCode, "<this>");
        int result = $this$commonHashCode.getHashCode$okio();
        if (result != 0) {
            return result;
        }
        int it = Arrays.hashCode($this$commonHashCode.getData$okio());
        $this$commonHashCode.setHashCode$okio(it);
        return it;
    }

    public static final int commonCompareTo(@NotNull okio.ByteString $this$commonCompareTo, @NotNull okio.ByteString other) {
        Intrinsics.checkNotNullParameter($this$commonCompareTo, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int sizeA = $this$commonCompareTo.size();
        int sizeB = other.size();
        int size = Math.min(sizeA, sizeB);
        for (int i = 0; i < size; i++) {
            int $this$and$iv = $this$commonCompareTo.getByte(i);
            int byteA = $this$and$iv & avcodec.AV_CODEC_ID_SGA_VIDEO;
            byte $this$and$iv2 = other.getByte(i);
            int byteB = $this$and$iv2 & 255;
            if (byteA != byteB) {
                return byteA < byteB ? -1 : 1;
            }
        }
        if (sizeA == sizeB) {
            return 0;
        }
        return sizeA < sizeB ? -1 : 1;
    }

    @NotNull
    public static final okio.ByteString commonOf(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return new okio.ByteString(bArrCopyOf);
    }

    @NotNull
    public static final okio.ByteString commonToByteString(@NotNull byte[] $this$commonToByteString, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonToByteString, "<this>");
        int byteCount2 = SegmentedByteString.resolveDefaultParameter($this$commonToByteString, byteCount);
        SegmentedByteString.checkOffsetAndCount($this$commonToByteString.length, offset, byteCount2);
        return new okio.ByteString(ArraysKt.copyOfRange($this$commonToByteString, offset, offset + byteCount2));
    }

    @NotNull
    public static final okio.ByteString commonEncodeUtf8(@NotNull String $this$commonEncodeUtf8) {
        Intrinsics.checkNotNullParameter($this$commonEncodeUtf8, "<this>");
        okio.ByteString byteString = new okio.ByteString(_JvmPlatformKt.asUtf8ToByteArray($this$commonEncodeUtf8));
        byteString.setUtf8$okio($this$commonEncodeUtf8);
        return byteString;
    }

    @Nullable
    public static final okio.ByteString commonDecodeBase64(@NotNull String $this$commonDecodeBase64) {
        Intrinsics.checkNotNullParameter($this$commonDecodeBase64, "<this>");
        byte[] decoded = Base64.decodeBase64ToArray($this$commonDecodeBase64);
        if (decoded != null) {
            return new okio.ByteString(decoded);
        }
        return null;
    }

    @NotNull
    public static final okio.ByteString commonDecodeHex(@NotNull String $this$commonDecodeHex) {
        Intrinsics.checkNotNullParameter($this$commonDecodeHex, "<this>");
        if (!($this$commonDecodeHex.length() % 2 == 0)) {
            throw new IllegalArgumentException(("Unexpected hex string: " + $this$commonDecodeHex).toString());
        }
        byte[] result = new byte[$this$commonDecodeHex.length() / 2];
        int length = result.length;
        for (int i = 0; i < length; i++) {
            int d1 = decodeHexDigit($this$commonDecodeHex.charAt(i * 2)) << 4;
            int d2 = decodeHexDigit($this$commonDecodeHex.charAt((i * 2) + 1));
            result[i] = (byte) (d1 + d2);
        }
        return new okio.ByteString(result);
    }

    public static final void commonWrite(@NotNull okio.ByteString $this$commonWrite, @NotNull Buffer buffer, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        buffer.write($this$commonWrite.getData$okio(), offset, byteCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int decodeHexDigit(char c) {
        boolean z = '0' <= c && c < ':';
        if (z) {
            return c - '0';
        }
        boolean z2 = 'a' <= c && c < 'g';
        if (z2) {
            return (c - 'a') + 10;
        }
        boolean z3 = 'A' <= c && c < 'G';
        if (z3) {
            return (c - 'A') + 10;
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    @NotNull
    public static final String commonToString(@NotNull okio.ByteString $this$commonToString) {
        okio.ByteString byteString;
        Intrinsics.checkNotNullParameter($this$commonToString, "<this>");
        if ($this$commonToString.getData$okio().length == 0) {
            return "[size=0]";
        }
        int i = codePointIndexToCharIndex($this$commonToString.getData$okio(), 64);
        if (i == -1) {
            if ($this$commonToString.getData$okio().length <= 64) {
                return "[hex=" + $this$commonToString.hex() + ']';
            }
            StringBuilder sbAppend = new StringBuilder().append("[size=").append($this$commonToString.getData$okio().length).append(" hex=");
            int endIndex$iv = SegmentedByteString.resolveDefaultParameter($this$commonToString, 64);
            if (!(endIndex$iv <= $this$commonToString.getData$okio().length)) {
                throw new IllegalArgumentException(("endIndex > length(" + $this$commonToString.getData$okio().length + ')').toString());
            }
            int subLen$iv = endIndex$iv - 0;
            if (!(subLen$iv >= 0)) {
                throw new IllegalArgumentException("endIndex < beginIndex".toString());
            }
            if (endIndex$iv == $this$commonToString.getData$okio().length) {
                byteString = $this$commonToString;
            } else {
                byteString = new okio.ByteString(ArraysKt.copyOfRange($this$commonToString.getData$okio(), 0, endIndex$iv));
            }
            return sbAppend.append(byteString.hex()).append("…]").toString();
        }
        String text = $this$commonToString.utf8();
        String strSubstring = text.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String safeText = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strSubstring, "\\", "\\\\", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null);
        return i < text.length() ? "[size=" + $this$commonToString.getData$okio().length + " text=" + safeText + "…]" : "[text=" + safeText + ']';
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:152:0x029a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0347  */
    /* JADX WARN: Code duplicated, block: B:226:0x03da  */
    /* JADX WARN: Code duplicated, block: B:268:0x0499  */
    /* JADX WARN: Code duplicated, block: B:286:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:317:0x0599  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:358:0x065a  */
    /* JADX WARN: Code duplicated, block: B:396:0x070d  */
    /* JADX WARN: Code duplicated, block: B:440:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:476:0x0850  */
    /* JADX WARN: Code duplicated, block: B:518:0x090f  */
    /* JADX WARN: Code duplicated, block: B:536:0x096f  */
    /* JADX WARN: Code duplicated, block: B:544:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:575:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:616:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:657:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:695:0x0c82  */
    /* JADX WARN: Code duplicated, block: B:71:0x0120  */
    /* JADX WARN: Code duplicated, block: B:739:0x0d32  */
    /* JADX WARN: Code duplicated, block: B:777:0x0dce  */
    /* JADX WARN: Code duplicated, block: B:813:0x0e61  */
    /* JADX WARN: Code duplicated, block: B:851:0x0ef1  */
    public static final int codePointIndexToCharIndex(byte[] s, int codePointCount) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3;
        boolean z7;
        boolean z8;
        int i4;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i5;
        boolean z13;
        boolean z14;
        boolean z15;
        int i6;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        int charCount = 0;
        int j = 0;
        int endIndex$iv = s.length;
        int index$iv = 0;
        while (index$iv < endIndex$iv) {
            byte b0$iv = s[index$iv];
            if (b0$iv >= 0) {
                int i7 = j;
                j = i7 + 1;
                if (i7 == codePointCount) {
                    return charCount;
                }
                if (b0$iv != 10 && b0$iv != 13) {
                    boolean z22 = 0 <= b0$iv && b0$iv < 32;
                    if (z22) {
                        z2 = true;
                    } else {
                        boolean z23 = 127 <= b0$iv && b0$iv < 160;
                        if (z23) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        return -1;
                    }
                }
                if (b0$iv == 65533) {
                    return -1;
                }
                charCount += b0$iv < 65536 ? 1 : 2;
                index$iv++;
                while (index$iv < endIndex$iv && s[index$iv] >= 0) {
                    int i8 = index$iv;
                    index$iv++;
                    byte b = s[i8];
                    int i9 = j;
                    j = i9 + 1;
                    if (i9 == codePointCount) {
                        return charCount;
                    }
                    if (b != 10 && b != 13) {
                        boolean z24 = 0 <= b && b < 32;
                        if (z24) {
                            z = true;
                        } else {
                            boolean z25 = 127 <= b && b < 160;
                            if (z25) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            return -1;
                        }
                    }
                    if (b == 65533) {
                        return -1;
                    }
                    charCount += b < 65536 ? 1 : 2;
                }
            } else if ((b0$iv >> 5) == -2) {
                int i10 = index$iv;
                if (endIndex$iv <= index$iv + 1) {
                    int i11 = j;
                    j = i11 + 1;
                    if (i11 == codePointCount) {
                        return charCount;
                    }
                    if (65533 != 10 && 65533 != 13) {
                        boolean z26 = 0 <= 65533 && 65533 < 32;
                        if (z26) {
                            z6 = true;
                        } else {
                            boolean z27 = 127 <= 65533 && 65533 < 160;
                            if (z27) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        }
                        if (z6) {
                            return -1;
                        }
                    }
                    if (65533 == 65533) {
                        return -1;
                    }
                    charCount += 65533 < 65536 ? 1 : 2;
                    Unit unit = Unit.INSTANCE;
                    i = i10;
                    i2 = 1;
                } else {
                    byte b0$iv$iv = s[index$iv];
                    byte b1$iv$iv = s[index$iv + 1];
                    if ((b1$iv$iv & 192) == 128) {
                        int codePoint$iv$iv = (3968 ^ b1$iv$iv) ^ (b0$iv$iv << 6);
                        if (codePoint$iv$iv < 128) {
                            int i12 = j;
                            j = i12 + 1;
                            if (i12 == codePointCount) {
                                return charCount;
                            }
                            if (65533 != 10 && 65533 != 13) {
                                boolean z28 = 0 <= 65533 && 65533 < 32;
                                if (z28) {
                                    z4 = true;
                                } else {
                                    boolean z29 = 127 <= 65533 && 65533 < 160;
                                    if (z29) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                if (z4) {
                                    return -1;
                                }
                            }
                            if (65533 == 65533) {
                                return -1;
                            }
                            charCount += 65533 < 65536 ? 1 : 2;
                            Unit unit2 = Unit.INSTANCE;
                            i = i10;
                        } else {
                            int i13 = j;
                            j = i13 + 1;
                            if (i13 == codePointCount) {
                                return charCount;
                            }
                            if (codePoint$iv$iv != 10 && codePoint$iv$iv != 13) {
                                boolean z30 = 0 <= codePoint$iv$iv && codePoint$iv$iv < 32;
                                if (z30) {
                                    z3 = true;
                                } else {
                                    boolean z31 = 127 <= codePoint$iv$iv && codePoint$iv$iv < 160;
                                    if (z31) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                }
                                if (z3) {
                                    return -1;
                                }
                            }
                            if (codePoint$iv$iv == 65533) {
                                return -1;
                            }
                            charCount += codePoint$iv$iv < 65536 ? 1 : 2;
                            Unit unit3 = Unit.INSTANCE;
                            i = i10;
                        }
                        i2 = 2;
                    } else {
                        int i14 = j;
                        j = i14 + 1;
                        if (i14 == codePointCount) {
                            return charCount;
                        }
                        if (65533 != 10 && 65533 != 13) {
                            boolean z32 = 0 <= 65533 && 65533 < 32;
                            if (z32) {
                                z5 = true;
                            } else {
                                boolean z33 = 127 <= 65533 && 65533 < 160;
                                if (z33) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                            }
                            if (z5) {
                                return -1;
                            }
                        }
                        if (65533 == 65533) {
                            return -1;
                        }
                        charCount += 65533 < 65536 ? 1 : 2;
                        Unit unit4 = Unit.INSTANCE;
                        i = i10;
                        i2 = 1;
                    }
                }
                index$iv = i + i2;
            } else if ((b0$iv >> 4) == -2) {
                int i15 = index$iv;
                if (endIndex$iv <= index$iv + 2) {
                    int i16 = j;
                    j = i16 + 1;
                    if (i16 == codePointCount) {
                        return charCount;
                    }
                    if (65533 != 10 && 65533 != 13) {
                        boolean z34 = 0 <= 65533 && 65533 < 32;
                        if (z34) {
                            z12 = true;
                        } else {
                            boolean z35 = 127 <= 65533 && 65533 < 160;
                            if (z35) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        }
                        if (z12) {
                            return -1;
                        }
                    }
                    if (65533 == 65533) {
                        return -1;
                    }
                    charCount += 65533 < 65536 ? 1 : 2;
                    Unit unit5 = Unit.INSTANCE;
                    i3 = i15;
                    if (endIndex$iv > index$iv + 1) {
                        byte byte$iv$iv$iv = s[index$iv + 1];
                        if ((byte$iv$iv$iv & 192) == 128) {
                            i4 = 2;
                        } else {
                            i4 = 1;
                        }
                    } else {
                        i4 = 1;
                    }
                } else {
                    byte b0$iv$iv2 = s[index$iv];
                    byte b1$iv$iv2 = s[index$iv + 1];
                    if ((b1$iv$iv2 & 192) == 128) {
                        byte b2$iv$iv = s[index$iv + 2];
                        if ((b2$iv$iv & 192) == 128) {
                            int codePoint$iv$iv2 = (((-123008) ^ b2$iv$iv) ^ (b1$iv$iv2 << 6)) ^ (b0$iv$iv2 << 12);
                            if (codePoint$iv$iv2 < 2048) {
                                int i17 = j;
                                j = i17 + 1;
                                if (i17 == codePointCount) {
                                    return charCount;
                                }
                                if (65533 != 10 && 65533 != 13) {
                                    boolean z36 = 0 <= 65533 && 65533 < 32;
                                    if (z36) {
                                        z9 = true;
                                    } else {
                                        boolean z37 = 127 <= 65533 && 65533 < 160;
                                        if (z37) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                    }
                                    if (z9) {
                                        return -1;
                                    }
                                }
                                if (65533 == 65533) {
                                    return -1;
                                }
                                charCount += 65533 < 65536 ? 1 : 2;
                                Unit unit6 = Unit.INSTANCE;
                                i3 = i15;
                            } else {
                                boolean z38 = 55296 <= codePoint$iv$iv2 && codePoint$iv$iv2 < 57344;
                                if (z38) {
                                    int i18 = j;
                                    j = i18 + 1;
                                    if (i18 == codePointCount) {
                                        return charCount;
                                    }
                                    if (65533 != 10 && 65533 != 13) {
                                        boolean z39 = 0 <= 65533 && 65533 < 32;
                                        if (z39) {
                                            z8 = true;
                                        } else {
                                            boolean z40 = 127 <= 65533 && 65533 < 160;
                                            if (z40) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                        }
                                        if (z8) {
                                            return -1;
                                        }
                                    }
                                    if (65533 == 65533) {
                                        return -1;
                                    }
                                    charCount += 65533 < 65536 ? 1 : 2;
                                    Unit unit7 = Unit.INSTANCE;
                                    i3 = i15;
                                } else {
                                    int i19 = j;
                                    j = i19 + 1;
                                    if (i19 == codePointCount) {
                                        return charCount;
                                    }
                                    if (codePoint$iv$iv2 != 10 && codePoint$iv$iv2 != 13) {
                                        boolean z41 = 0 <= codePoint$iv$iv2 && codePoint$iv$iv2 < 32;
                                        if (z41) {
                                            z7 = true;
                                        } else {
                                            boolean z42 = 127 <= codePoint$iv$iv2 && codePoint$iv$iv2 < 160;
                                            if (z42) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                        }
                                        if (z7) {
                                            return -1;
                                        }
                                    }
                                    if (codePoint$iv$iv2 == 65533) {
                                        return -1;
                                    }
                                    charCount += codePoint$iv$iv2 < 65536 ? 1 : 2;
                                    Unit unit8 = Unit.INSTANCE;
                                    i3 = i15;
                                }
                            }
                            i4 = 3;
                        } else {
                            int i20 = j;
                            j = i20 + 1;
                            if (i20 == codePointCount) {
                                return charCount;
                            }
                            if (65533 != 10 && 65533 != 13) {
                                boolean z43 = 0 <= 65533 && 65533 < 32;
                                if (z43) {
                                    z10 = true;
                                } else {
                                    boolean z44 = 127 <= 65533 && 65533 < 160;
                                    if (z44) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                }
                                if (z10) {
                                    return -1;
                                }
                            }
                            if (65533 == 65533) {
                                return -1;
                            }
                            charCount += 65533 < 65536 ? 1 : 2;
                            Unit unit9 = Unit.INSTANCE;
                            i3 = i15;
                            i4 = 2;
                        }
                    } else {
                        int i21 = j;
                        j = i21 + 1;
                        if (i21 == codePointCount) {
                            return charCount;
                        }
                        if (65533 != 10 && 65533 != 13) {
                            boolean z45 = 0 <= 65533 && 65533 < 32;
                            if (z45) {
                                z11 = true;
                            } else {
                                boolean z46 = 127 <= 65533 && 65533 < 160;
                                if (z46) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            }
                            if (z11) {
                                return -1;
                            }
                        }
                        if (65533 == 65533) {
                            return -1;
                        }
                        charCount += 65533 < 65536 ? 1 : 2;
                        Unit unit10 = Unit.INSTANCE;
                        i3 = i15;
                        i4 = 1;
                    }
                }
                index$iv = i3 + i4;
            } else if ((b0$iv >> 3) == -2) {
                int i22 = index$iv;
                if (endIndex$iv <= index$iv + 3) {
                    int i23 = j;
                    j = i23 + 1;
                    if (i23 == codePointCount) {
                        return charCount;
                    }
                    if (65533 != 10 && 65533 != 13) {
                        boolean z47 = 0 <= 65533 && 65533 < 32;
                        if (z47) {
                            z20 = true;
                        } else {
                            boolean z48 = 127 <= 65533 && 65533 < 160;
                            if (z48) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                        }
                        if (z20) {
                            return -1;
                        }
                    }
                    if (65533 == 65533) {
                        return -1;
                    }
                    charCount += 65533 < 65536 ? 1 : 2;
                    Unit unit11 = Unit.INSTANCE;
                    i5 = i22;
                    if (endIndex$iv > index$iv + 1) {
                        byte byte$iv$iv$iv2 = s[index$iv + 1];
                        if (!((byte$iv$iv$iv2 & 192) == 128)) {
                            i6 = 1;
                        } else if (endIndex$iv > index$iv + 2) {
                            byte byte$iv$iv$iv3 = s[index$iv + 2];
                            if ((byte$iv$iv$iv3 & 192) == 128) {
                                i6 = 3;
                            } else {
                                i6 = 2;
                            }
                        } else {
                            i6 = 2;
                        }
                    } else {
                        i6 = 1;
                    }
                } else {
                    byte b0$iv$iv3 = s[index$iv];
                    byte b1$iv$iv3 = s[index$iv + 1];
                    if ((b1$iv$iv3 & 192) == 128) {
                        byte b2$iv$iv2 = s[index$iv + 2];
                        if ((b2$iv$iv2 & 192) == 128) {
                            byte b3$iv$iv = s[index$iv + 3];
                            if ((b3$iv$iv & 192) == 128) {
                                int codePoint$iv$iv3 = (((3678080 ^ b3$iv$iv) ^ (b2$iv$iv2 << 6)) ^ (b1$iv$iv3 << 12)) ^ (b0$iv$iv3 << 18);
                                if (codePoint$iv$iv3 > 1114111) {
                                    int i24 = j;
                                    j = i24 + 1;
                                    if (i24 == codePointCount) {
                                        return charCount;
                                    }
                                    if (65533 != 10 && 65533 != 13) {
                                        boolean z49 = 0 <= 65533 && 65533 < 32;
                                        if (z49) {
                                            z16 = true;
                                        } else {
                                            boolean z50 = 127 <= 65533 && 65533 < 160;
                                            if (z50) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                        }
                                        if (z16) {
                                            return -1;
                                        }
                                    }
                                    if (65533 == 65533) {
                                        return -1;
                                    }
                                    charCount += 65533 < 65536 ? 1 : 2;
                                    Unit unit12 = Unit.INSTANCE;
                                    i5 = i22;
                                } else {
                                    boolean z51 = 55296 <= codePoint$iv$iv3 && codePoint$iv$iv3 < 57344;
                                    if (z51) {
                                        int i25 = j;
                                        j = i25 + 1;
                                        if (i25 == codePointCount) {
                                            return charCount;
                                        }
                                        if (65533 != 10 && 65533 != 13) {
                                            boolean z52 = 0 <= 65533 && 65533 < 32;
                                            if (z52) {
                                                z15 = true;
                                            } else {
                                                boolean z53 = 127 <= 65533 && 65533 < 160;
                                                if (z53) {
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                            }
                                            if (z15) {
                                                return -1;
                                            }
                                        }
                                        if (65533 == 65533) {
                                            return -1;
                                        }
                                        charCount += 65533 < 65536 ? 1 : 2;
                                        Unit unit13 = Unit.INSTANCE;
                                        i5 = i22;
                                    } else if (codePoint$iv$iv3 < 65536) {
                                        int i26 = j;
                                        j = i26 + 1;
                                        if (i26 == codePointCount) {
                                            return charCount;
                                        }
                                        if (65533 != 10 && 65533 != 13) {
                                            boolean z54 = 0 <= 65533 && 65533 < 32;
                                            if (z54) {
                                                z14 = true;
                                            } else {
                                                boolean z55 = 127 <= 65533 && 65533 < 160;
                                                if (z55) {
                                                    z14 = true;
                                                } else {
                                                    z14 = false;
                                                }
                                            }
                                            if (z14) {
                                                return -1;
                                            }
                                        }
                                        if (65533 == 65533) {
                                            return -1;
                                        }
                                        charCount += 65533 < 65536 ? 1 : 2;
                                        Unit unit14 = Unit.INSTANCE;
                                        i5 = i22;
                                    } else {
                                        int i27 = j;
                                        j = i27 + 1;
                                        if (i27 == codePointCount) {
                                            return charCount;
                                        }
                                        if (codePoint$iv$iv3 != 10 && codePoint$iv$iv3 != 13) {
                                            boolean z56 = 0 <= codePoint$iv$iv3 && codePoint$iv$iv3 < 32;
                                            if (z56) {
                                                z13 = true;
                                            } else {
                                                boolean z57 = 127 <= codePoint$iv$iv3 && codePoint$iv$iv3 < 160;
                                                if (z57) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                            }
                                            if (z13) {
                                                return -1;
                                            }
                                        }
                                        if (codePoint$iv$iv3 == 65533) {
                                            return -1;
                                        }
                                        charCount += codePoint$iv$iv3 < 65536 ? 1 : 2;
                                        Unit unit15 = Unit.INSTANCE;
                                        i5 = i22;
                                    }
                                }
                                i6 = 4;
                            } else {
                                int i28 = j;
                                j = i28 + 1;
                                if (i28 == codePointCount) {
                                    return charCount;
                                }
                                if (65533 != 10 && 65533 != 13) {
                                    boolean z58 = 0 <= 65533 && 65533 < 32;
                                    if (z58) {
                                        z17 = true;
                                    } else {
                                        boolean z59 = 127 <= 65533 && 65533 < 160;
                                        if (z59) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                    }
                                    if (z17) {
                                        return -1;
                                    }
                                }
                                if (65533 == 65533) {
                                    return -1;
                                }
                                charCount += 65533 < 65536 ? 1 : 2;
                                Unit unit16 = Unit.INSTANCE;
                                i5 = i22;
                                i6 = 3;
                            }
                        } else {
                            int i29 = j;
                            j = i29 + 1;
                            if (i29 == codePointCount) {
                                return charCount;
                            }
                            if (65533 != 10 && 65533 != 13) {
                                boolean z60 = 0 <= 65533 && 65533 < 32;
                                if (z60) {
                                    z18 = true;
                                } else {
                                    boolean z61 = 127 <= 65533 && 65533 < 160;
                                    if (z61) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                }
                                if (z18) {
                                    return -1;
                                }
                            }
                            if (65533 == 65533) {
                                return -1;
                            }
                            charCount += 65533 < 65536 ? 1 : 2;
                            Unit unit17 = Unit.INSTANCE;
                            i5 = i22;
                            i6 = 2;
                        }
                    } else {
                        int i30 = j;
                        j = i30 + 1;
                        if (i30 == codePointCount) {
                            return charCount;
                        }
                        if (65533 != 10 && 65533 != 13) {
                            boolean z62 = 0 <= 65533 && 65533 < 32;
                            if (z62) {
                                z19 = true;
                            } else {
                                boolean z63 = 127 <= 65533 && 65533 < 160;
                                if (z63) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                            }
                            if (z19) {
                                return -1;
                            }
                        }
                        if (65533 == 65533) {
                            return -1;
                        }
                        charCount += 65533 < 65536 ? 1 : 2;
                        Unit unit18 = Unit.INSTANCE;
                        i5 = i22;
                        i6 = 1;
                    }
                }
                index$iv = i5 + i6;
            } else {
                int i31 = j;
                j = i31 + 1;
                if (i31 == codePointCount) {
                    return charCount;
                }
                if (65533 != 10 && 65533 != 13) {
                    boolean z64 = 0 <= 65533 && 65533 < 32;
                    if (z64) {
                        z21 = true;
                    } else {
                        boolean z65 = 127 <= 65533 && 65533 < 160;
                        if (z65) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                    }
                    if (z21) {
                        return -1;
                    }
                }
                if (65533 == 65533) {
                    return -1;
                }
                charCount += 65533 < 65536 ? 1 : 2;
                index$iv++;
            }
        }
        return charCount;
    }
}
