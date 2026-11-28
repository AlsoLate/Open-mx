package okhttp3.internal;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okio.Buffer;
import org.bytedeco.ffmpeg.global.avcodec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: hostnames.kt */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/okhttp-4.12.0.jar:okhttp3/internal/HostnamesKt.class */
@Metadata(mv = {1, 8, 0}, k = 2, xi = 48, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002\u001a\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u0003¨\u0006\u000f"}, d2 = {"decodeIpv4Suffix", HttpUrl.FRAGMENT_ENCODE_SET, "input", HttpUrl.FRAGMENT_ENCODE_SET, "pos", HttpUrl.FRAGMENT_ENCODE_SET, "limit", "address", HttpUrl.FRAGMENT_ENCODE_SET, "addressOffset", "decodeIpv6", "Ljava/net/InetAddress;", "inet6AddressToAscii", "containsInvalidHostnameAsciiCodes", "toCanonicalHost", "okhttp"})
public final class HostnamesKt {
    @Nullable
    public static final String toCanonicalHost(@NotNull String $this$toCanonicalHost) {
        InetAddress inetAddressDecodeIpv6;
        Intrinsics.checkNotNullParameter($this$toCanonicalHost, "<this>");
        if (StringsKt.contains$default($this$toCanonicalHost, ":", false, 2, (Object) null)) {
            if (StringsKt.startsWith$default($this$toCanonicalHost, "[", false, 2, (Object) null) && StringsKt.endsWith$default($this$toCanonicalHost, "]", false, 2, (Object) null)) {
                inetAddressDecodeIpv6 = decodeIpv6($this$toCanonicalHost, 1, $this$toCanonicalHost.length() - 1);
            } else {
                inetAddressDecodeIpv6 = decodeIpv6($this$toCanonicalHost, 0, $this$toCanonicalHost.length());
            }
            if (inetAddressDecodeIpv6 != null) {
                InetAddress inetAddress = inetAddressDecodeIpv6;
                byte[] address = inetAddress.getAddress();
                if (address.length == 16) {
                    Intrinsics.checkNotNullExpressionValue(address, "address");
                    return inet6AddressToAscii(address);
                }
                if (address.length == 4) {
                    return inetAddress.getHostAddress();
                }
                throw new AssertionError("Invalid IPv6 address: '" + $this$toCanonicalHost + '\'');
            }
            return null;
        }
        try {
            String ascii = IDN.toASCII($this$toCanonicalHost);
            Intrinsics.checkNotNullExpressionValue(ascii, "toASCII(host)");
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String result = ascii.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(result, "this as java.lang.String).toLowerCase(locale)");
            if (!(result.length() == 0) && !containsInvalidHostnameAsciiCodes(result)) {
                return result;
            }
            return null;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static final boolean containsInvalidHostnameAsciiCodes(String $this$containsInvalidHostnameAsciiCodes) {
        int length = $this$containsInvalidHostnameAsciiCodes.length();
        for (int i = 0; i < length; i++) {
            char c = $this$containsInvalidHostnameAsciiCodes.charAt(i);
            if (Intrinsics.compare(c, 31) <= 0 || Intrinsics.compare(c, 127) >= 0 || StringsKt.indexOf$default(" #%/:?@[\\]", c, 0, false, 6, (Object) null) != -1) {
                return true;
            }
        }
        return false;
    }

    private static final InetAddress decodeIpv6(String input, int pos, int limit) {
        int value;
        int groupLength;
        int hexDigit;
        byte[] address = new byte[16];
        int b = 0;
        int compress = -1;
        int groupOffset = -1;
        int i = pos;
        while (i < limit) {
            if (b == address.length) {
                return null;
            }
            if (i + 2 <= limit && StringsKt.startsWith$default(input, "::", i, false, 4, (Object) null)) {
                if (compress != -1) {
                    return null;
                }
                i += 2;
                b += 2;
                compress = b;
                if (i == limit) {
                    break;
                }
                value = 0;
                groupOffset = i;
                while (i < limit) {
                    value = (value << 4) + hexDigit;
                    i++;
                }
                groupLength = i - groupOffset;
                return groupLength == 0 ? null : null;
            }
            if (b != 0) {
                if (StringsKt.startsWith$default(input, ":", i, false, 4, (Object) null)) {
                    i++;
                } else {
                    if (!StringsKt.startsWith$default(input, ".", i, false, 4, (Object) null) || !decodeIpv4Suffix(input, groupOffset, limit, address, b - 2)) {
                        return null;
                    }
                    b += 2;
                    break;
                }
            }
            value = 0;
            groupOffset = i;
            while (i < limit && (hexDigit = Util.parseHexDigit(input.charAt(i))) != -1) {
                value = (value << 4) + hexDigit;
                i++;
            }
            groupLength = i - groupOffset;
            if (groupLength == 0 && groupLength <= 4) {
                int i2 = b;
                int b2 = b + 1;
                address[i2] = (byte) ((value >>> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO);
                b = b2 + 1;
                address[b2] = (byte) (value & avcodec.AV_CODEC_ID_SGA_VIDEO);
            }
        }
        if (b != address.length) {
            if (compress == -1) {
                return null;
            }
            System.arraycopy(address, compress, address, address.length - (b - compress), b - compress);
            Arrays.fill(address, compress, compress + (address.length - b), (byte) 0);
        }
        return InetAddress.getByAddress(address);
    }

    private static final boolean decodeIpv4Suffix(String input, int pos, int limit, byte[] address, int addressOffset) {
        int b = addressOffset;
        int i = pos;
        while (i < limit) {
            if (b == address.length) {
                return false;
            }
            if (b != addressOffset) {
                if (input.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int value = 0;
            int groupOffset = i;
            while (i < limit) {
                char c = input.charAt(i);
                if (Intrinsics.compare(c, 48) < 0 || Intrinsics.compare(c, 57) > 0) {
                    break;
                }
                if (value == 0 && groupOffset != i) {
                    return false;
                }
                value = ((value * 10) + c) - 48;
                if (value > 255) {
                    return false;
                }
                i++;
            }
            int groupLength = i - groupOffset;
            if (groupLength == 0) {
                return false;
            }
            int i2 = b;
            b++;
            address[i2] = (byte) value;
        }
        return b == addressOffset + 4;
    }

    private static final String inet6AddressToAscii(byte[] address) {
        int longestRunOffset = -1;
        int longestRunLength = 0;
        int i = 0;
        while (i < address.length) {
            int currentRunOffset = i;
            while (i < 16 && address[i] == 0 && address[i + 1] == 0) {
                i += 2;
            }
            int currentRunLength = i - currentRunOffset;
            if (currentRunLength > longestRunLength && currentRunLength >= 4) {
                longestRunOffset = currentRunOffset;
                longestRunLength = currentRunLength;
            }
            i += 2;
        }
        Buffer result = new Buffer();
        int i2 = 0;
        while (i2 < address.length) {
            if (i2 == longestRunOffset) {
                result.writeByte(58);
                i2 += longestRunLength;
                if (i2 == 16) {
                    result.writeByte(58);
                }
            } else {
                if (i2 > 0) {
                    result.writeByte(58);
                }
                int group = (Util.and(address[i2], avcodec.AV_CODEC_ID_SGA_VIDEO) << 8) | Util.and(address[i2 + 1], avcodec.AV_CODEC_ID_SGA_VIDEO);
                result.writeHexadecimalUnsignedLong(group);
                i2 += 2;
            }
        }
        return result.readUtf8();
    }
}
