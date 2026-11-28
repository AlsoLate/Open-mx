package okio.internal;

import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import okhttp3.internal.connection.RealConnection;
import okio.ByteString;
import okio.C0191SegmentedByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio._JvmPlatformKt;
import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.ffmpeg.global.avutil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-Buffer, reason: invalid class name */
/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/okio-jvm-3.6.0.jar:okio/internal/-Buffer.class */
@Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0000\u001a\r\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0080\b\u001a\r\u0010\u0016\u001a\u00020\u0014*\u00020\u0017H\u0080\b\u001a\r\u0010\u0018\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010\u0019\u001a\u00020\u0015*\u00020\u0015H\u0080\b\u001a%\u0010\u001a\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0017\u0010\u001e\u001a\u00020\f*\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0080\b\u001a\u0015\u0010!\u001a\u00020\u0007*\u00020\u00172\u0006\u0010\"\u001a\u00020\nH\u0080\b\u001a\u0015\u0010#\u001a\u00020$*\u00020\u00152\u0006\u0010%\u001a\u00020\u0007H\u0080\b\u001a\r\u0010&\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a%\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010,\u001a\u00020\u0007*\u00020\u00152\u0006\u0010-\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\r\u0010.\u001a\u00020\n*\u00020\u0017H\u0080\b\u001a-\u0010/\u001a\u00020\f*\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a%\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u00100\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00102\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u000203H\u0080\b\u001a\u0014\u00104\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\r\u00106\u001a\u00020$*\u00020\u0015H\u0080\b\u001a\r\u00107\u001a\u00020\u0001*\u00020\u0015H\u0080\b\u001a\u0015\u00107\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00108\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u00108\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\u0015\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010;\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010<\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\r\u0010=\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010>\u001a\u00020?*\u00020\u0015H\u0080\b\u001a\u0014\u0010@\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\u0015\u0010A\u001a\u00020B*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010C\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\u000f\u0010D\u001a\u0004\u0018\u00010B*\u00020\u0015H\u0080\b\u001a\u0015\u0010E\u001a\u00020B*\u00020\u00152\u0006\u0010F\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010G\u001a\u00020\u0007*\u00020\u00172\u0006\u0010H\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010I\u001a\u00020\n*\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010J\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020LH\u0080\b\u001a\u0015\u0010M\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010N\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u0010N\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u0010O\u001a\u00020\u000e*\u00020\u00152\u0006\u0010P\u001a\u00020\nH\u0080\b\u001a\u0015\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u0001H\u0080\b\u001a%\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0014*\u00020\u00152\u0006\u0010R\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a)\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010S\u001a\u00020+2\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020T2\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010U\u001a\u00020\u0007*\u00020\u00152\u0006\u0010R\u001a\u00020TH\u0080\b\u001a\u0015\u0010V\u001a\u00020\u0015*\u00020\u00152\u0006\u0010(\u001a\u00020\nH\u0080\b\u001a\u0015\u0010W\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Y\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Z\u001a\u00020\u0015*\u00020\u00152\u0006\u0010[\u001a\u00020\nH\u0080\b\u001a\u0015\u0010\\\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010]\u001a\u00020\u0015*\u00020\u00152\u0006\u0010^\u001a\u00020\nH\u0080\b\u001a%\u0010_\u001a\u00020\u0015*\u00020\u00152\u0006\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\n2\u0006\u0010b\u001a\u00020\nH\u0080\b\u001a\u0015\u0010c\u001a\u00020\u0015*\u00020\u00152\u0006\u0010d\u001a\u00020\nH\u0080\b\u001a\u0014\u0010e\u001a\u00020B*\u00020\u00152\u0006\u0010f\u001a\u00020\u0007H\u0000\u001a?\u0010g\u001a\u0002Hh\"\u0004\b\u0000\u0010h*\u00020\u00152\u0006\u0010)\u001a\u00020\u00072\u001a\u0010i\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002Hh0jH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010k\u001a\u001e\u0010l\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020L2\b\b\u0002\u0010m\u001a\u00020\fH\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006n"}, d2 = {"HEX_DIGIT_BYTES", HttpUrl.FRAGMENT_ENCODE_SET, "getHEX_DIGIT_BYTES$annotations", "()V", "getHEX_DIGIT_BYTES", "()[B", "OVERFLOW_DIGIT_START", HttpUrl.FRAGMENT_ENCODE_SET, "OVERFLOW_ZONE", "SEGMENTING_THRESHOLD", HttpUrl.FRAGMENT_ENCODE_SET, "rangeEquals", HttpUrl.FRAGMENT_ENCODE_SET, "segment", "Lokio/Segment;", "segmentPos", "bytes", "bytesOffset", "bytesLimit", "commonClear", HttpUrl.FRAGMENT_ENCODE_SET, "Lokio/Buffer;", "commonClose", "Lokio/Buffer$UnsafeCursor;", "commonCompleteSegmentByteCount", "commonCopy", "commonCopyTo", "out", "offset", "byteCount", "commonEquals", "other", HttpUrl.FRAGMENT_ENCODE_SET, "commonExpandBuffer", "minByteCount", "commonGet", HttpUrl.FRAGMENT_ENCODE_SET, "pos", "commonHashCode", "commonIndexOf", "b", "fromIndex", "toIndex", "Lokio/ByteString;", "commonIndexOfElement", "targetBytes", "commonNext", "commonRangeEquals", "commonRead", "sink", "commonReadAll", "Lokio/Sink;", "commonReadAndWriteUnsafe", "unsafeCursor", "commonReadByte", "commonReadByteArray", "commonReadByteString", "commonReadDecimalLong", "commonReadFully", "commonReadHexadecimalUnsignedLong", "commonReadInt", "commonReadLong", "commonReadShort", HttpUrl.FRAGMENT_ENCODE_SET, "commonReadUnsafe", "commonReadUtf8", HttpUrl.FRAGMENT_ENCODE_SET, "commonReadUtf8CodePoint", "commonReadUtf8Line", "commonReadUtf8LineStrict", "limit", "commonResizeBuffer", "newSize", "commonSeek", "commonSelect", "options", "Lokio/Options;", "commonSkip", "commonSnapshot", "commonWritableSegment", "minimumCapacity", "commonWrite", "source", "byteString", "Lokio/Source;", "commonWriteAll", "commonWriteByte", "commonWriteDecimalLong", "v", "commonWriteHexadecimalUnsignedLong", "commonWriteInt", "i", "commonWriteLong", "commonWriteShort", "s", "commonWriteUtf8", "string", "beginIndex", "endIndex", "commonWriteUtf8CodePoint", "codePoint", "readUtf8Line", "newline", "seek", "T", "lambda", "Lkotlin/Function2;", "(Lokio/Buffer;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "selectPrefix", "selectTruncated", "okio"})
@JvmName(name = "-Buffer")
@SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1730:1\n112#1,20:1753\n112#1,20:1786\n112#1:1806\n114#1,18:1808\n112#1,20:1826\n74#2:1731\n74#2:1732\n74#2:1733\n74#2:1734\n74#2:1735\n74#2:1736\n74#2:1737\n74#2:1738\n74#2:1739\n74#2:1740\n74#2:1741\n74#2:1742\n83#2:1743\n83#2:1744\n77#2:1745\n77#2:1746\n77#2:1747\n77#2:1748\n77#2:1749\n77#2:1750\n77#2:1751\n77#2:1752\n86#2:1773\n89#2:1775\n74#2:1776\n74#2:1777\n74#2:1778\n74#2:1779\n74#2:1780\n74#2:1781\n74#2:1782\n74#2:1783\n74#2:1784\n74#2:1785\n89#2:1807\n86#2:1846\n1#3:1774\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n*L\n415#1:1753,20\n1292#1:1786,20\n1323#1:1806\n1323#1:1808,18\n1357#1:1826,20\n178#1:1731\n202#1:1732\n321#1:1733\n326#1:1734\n349#1:1735\n350#1:1736\n351#1:1737\n352#1:1738\n358#1:1739\n359#1:1740\n360#1:1741\n361#1:1742\n385#1:1743\n386#1:1744\n392#1:1745\n393#1:1746\n394#1:1747\n395#1:1748\n396#1:1749\n397#1:1750\n398#1:1751\n399#1:1752\n427#1:1773\n888#1:1775\n906#1:1776\n908#1:1777\n912#1:1778\n914#1:1779\n918#1:1780\n920#1:1781\n924#1:1782\n926#1:1783\n946#1:1784\n949#1:1785\n1336#1:1807\n1676#1:1846\n*E\n"})
public final class Buffer {

    @NotNull
    private static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    public static final int SEGMENTING_THRESHOLD = 4096;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final long OVERFLOW_DIGIT_START = -7;

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    @NotNull
    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static final boolean rangeEquals(@NotNull Segment segment, int segmentPos, @NotNull byte[] bytes, int bytesOffset, int bytesLimit) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Segment segment2 = segment;
        int segmentPos2 = segmentPos;
        int segmentLimit = segment2.limit;
        byte[] data = segment2.data;
        for (int i = bytesOffset; i < bytesLimit; i++) {
            if (segmentPos2 == segmentLimit) {
                Segment segment3 = segment2.next;
                Intrinsics.checkNotNull(segment3);
                segment2 = segment3;
                data = segment2.data;
                segmentPos2 = segment2.pos;
                segmentLimit = segment2.limit;
            }
            if (data[segmentPos2] != bytes[i]) {
                return false;
            }
            segmentPos2++;
        }
        return true;
    }

    @NotNull
    public static final String readUtf8Line(@NotNull okio.Buffer $this$readUtf8Line, long newline) throws EOFException {
        Intrinsics.checkNotNullParameter($this$readUtf8Line, "<this>");
        if (newline > 0 && $this$readUtf8Line.getByte(newline - 1) == 13) {
            String result = $this$readUtf8Line.readUtf8(newline - 1);
            $this$readUtf8Line.skip(2L);
            return result;
        }
        String result2 = $this$readUtf8Line.readUtf8(newline);
        $this$readUtf8Line.skip(1L);
        return result2;
    }

    public static final <T> T seek(@NotNull okio.Buffer buffer, long j, @NotNull Function2<? super Segment, ? super Long, ? extends T> function2) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(function2, "lambda");
        Segment segment = buffer.head;
        if (segment == null) {
            return (T) function2.invoke((Object) null, -1L);
        }
        Segment segment2 = segment;
        if (buffer.size() - j < j) {
            long size = buffer.size();
            while (true) {
                long j2 = size;
                if (j2 > j) {
                    Segment segment3 = segment2.prev;
                    Intrinsics.checkNotNull(segment3);
                    segment2 = segment3;
                    size = j2 - ((long) (segment2.limit - segment2.pos));
                } else {
                    return (T) function2.invoke(segment2, Long.valueOf(j2));
                }
            }
        } else {
            long j3 = 0;
            while (true) {
                long j4 = j3;
                long j5 = j4 + ((long) (segment2.limit - segment2.pos));
                if (j5 <= j) {
                    Segment segment4 = segment2.next;
                    Intrinsics.checkNotNull(segment4);
                    segment2 = segment4;
                    j3 = j5;
                } else {
                    return (T) function2.invoke(segment2, Long.valueOf(j4));
                }
            }
        }
    }

    public static /* synthetic */ int selectPrefix$default(okio.Buffer buffer, Options options, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return selectPrefix(buffer, options, z);
    }

    public static final int selectPrefix(@NotNull okio.Buffer $this$selectPrefix, @NotNull Options options, boolean selectTruncated) {
        int nextStep;
        boolean scanComplete;
        Intrinsics.checkNotNullParameter($this$selectPrefix, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        Segment head = $this$selectPrefix.head;
        if (head == null) {
            return selectTruncated ? -2 : -1;
        }
        Segment s = head;
        byte[] data = head.data;
        int pos = head.pos;
        int limit = head.limit;
        int[] trie = options.getTrie$okio();
        int triePos = 0;
        int prefixIndex = -1;
        loop0: while (true) {
            int i = triePos;
            int triePos2 = triePos + 1;
            int scanOrSelect = trie[i];
            int triePos3 = triePos2 + 1;
            int possiblePrefixIndex = trie[triePos2];
            if (possiblePrefixIndex != -1) {
                prefixIndex = possiblePrefixIndex;
            }
            if (s == null) {
                break;
            }
            if (scanOrSelect < 0) {
                int scanByteCount = (-1) * scanOrSelect;
                int trieLimit = triePos3 + scanByteCount;
                do {
                    int i2 = pos;
                    pos++;
                    byte $this$and$iv = data[i2];
                    int i3 = triePos3;
                    triePos3++;
                    if (($this$and$iv & 255) == trie[i3]) {
                        scanComplete = triePos3 == trieLimit;
                        if (pos == limit) {
                            Segment segment = s;
                            Intrinsics.checkNotNull(segment);
                            Segment segment2 = segment.next;
                            Intrinsics.checkNotNull(segment2);
                            s = segment2;
                            pos = s.pos;
                            data = s.data;
                            limit = s.limit;
                            if (s == head) {
                                if (!scanComplete) {
                                    break loop0;
                                }
                                s = null;
                            }
                        }
                    } else {
                        return prefixIndex;
                    }
                } while (!scanComplete);
                nextStep = trie[triePos3];
            } else {
                int i4 = pos;
                pos++;
                byte $this$and$iv2 = data[i4];
                int i5 = $this$and$iv2 & 255;
                int selectLimit = triePos3 + scanOrSelect;
                while (triePos3 != selectLimit) {
                    if (i5 == trie[triePos3]) {
                        nextStep = trie[triePos3 + scanOrSelect];
                        if (pos == limit) {
                            Segment segment3 = s.next;
                            Intrinsics.checkNotNull(segment3);
                            s = segment3;
                            pos = s.pos;
                            data = s.data;
                            limit = s.limit;
                            if (s == head) {
                                s = null;
                            }
                        }
                    } else {
                        triePos3++;
                    }
                }
                return prefixIndex;
            }
            if (nextStep >= 0) {
                return nextStep;
            }
            triePos = -nextStep;
        }
        if (selectTruncated) {
            return -2;
        }
        return prefixIndex;
    }

    @NotNull
    public static final okio.Buffer commonCopyTo(@NotNull okio.Buffer $this$commonCopyTo, @NotNull okio.Buffer out, long offset, long byteCount) {
        Segment s;
        Intrinsics.checkNotNullParameter($this$commonCopyTo, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        long offset2 = offset;
        long byteCount2 = byteCount;
        SegmentedByteString.checkOffsetAndCount($this$commonCopyTo.size(), offset2, byteCount2);
        if (byteCount2 == 0) {
            return $this$commonCopyTo;
        }
        out.setSize$okio(out.size() + byteCount2);
        Segment segment = $this$commonCopyTo.head;
        while (true) {
            s = segment;
            long j = offset2;
            Intrinsics.checkNotNull(s);
            if (j < s.limit - s.pos) {
                break;
            }
            offset2 -= (long) (s.limit - s.pos);
            segment = s.next;
        }
        while (byteCount2 > 0) {
            Segment segment2 = s;
            Intrinsics.checkNotNull(segment2);
            Segment copy = segment2.sharedCopy();
            copy.pos += (int) offset2;
            copy.limit = Math.min(copy.pos + ((int) byteCount2), copy.limit);
            if (out.head == null) {
                copy.prev = copy;
                copy.next = copy.prev;
                out.head = copy.next;
            } else {
                Segment segment3 = out.head;
                Intrinsics.checkNotNull(segment3);
                Segment segment4 = segment3.prev;
                Intrinsics.checkNotNull(segment4);
                segment4.push(copy);
            }
            byteCount2 -= (long) (copy.limit - copy.pos);
            offset2 = 0;
            s = s.next;
        }
        return $this$commonCopyTo;
    }

    public static final long commonCompleteSegmentByteCount(@NotNull okio.Buffer $this$commonCompleteSegmentByteCount) {
        Intrinsics.checkNotNullParameter($this$commonCompleteSegmentByteCount, "<this>");
        long result = $this$commonCompleteSegmentByteCount.size();
        if (result == 0) {
            return 0L;
        }
        Segment segment = $this$commonCompleteSegmentByteCount.head;
        Intrinsics.checkNotNull(segment);
        Segment tail = segment.prev;
        Intrinsics.checkNotNull(tail);
        if (tail.limit < 8192 && tail.owner) {
            result -= (long) (tail.limit - tail.pos);
        }
        return result;
    }

    public static final byte commonReadByte(@NotNull okio.Buffer $this$commonReadByte) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadByte, "<this>");
        if ($this$commonReadByte.size() == 0) {
            throw new EOFException();
        }
        Segment segment = $this$commonReadByte.head;
        Intrinsics.checkNotNull(segment);
        int pos = segment.pos;
        int limit = segment.limit;
        byte[] data = segment.data;
        int pos2 = pos + 1;
        byte b = data[pos];
        $this$commonReadByte.setSize$okio($this$commonReadByte.size() - 1);
        if (pos2 == limit) {
            $this$commonReadByte.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = pos2;
        }
        return b;
    }

    public static final short commonReadShort(@NotNull okio.Buffer $this$commonReadShort) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadShort, "<this>");
        if ($this$commonReadShort.size() < 2) {
            throw new EOFException();
        }
        Segment segment = $this$commonReadShort.head;
        Intrinsics.checkNotNull(segment);
        int pos = segment.pos;
        int limit = segment.limit;
        if (limit - pos < 2) {
            byte $this$and$iv = $this$commonReadShort.readByte();
            byte $this$and$iv2 = $this$commonReadShort.readByte();
            int s = (($this$and$iv & 255) << 8) | ($this$and$iv2 & 255);
            return (short) s;
        }
        byte[] data = segment.data;
        int pos2 = pos + 1;
        byte $this$and$iv3 = data[pos];
        int pos3 = pos2 + 1;
        byte $this$and$iv4 = data[pos2];
        int s2 = (($this$and$iv3 & 255) << 8) | ($this$and$iv4 & 255);
        $this$commonReadShort.setSize$okio($this$commonReadShort.size() - 2);
        if (pos3 == limit) {
            $this$commonReadShort.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = pos3;
        }
        return (short) s2;
    }

    public static final int commonReadInt(@NotNull okio.Buffer $this$commonReadInt) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadInt, "<this>");
        if ($this$commonReadInt.size() < 4) {
            throw new EOFException();
        }
        Segment segment = $this$commonReadInt.head;
        Intrinsics.checkNotNull(segment);
        int pos = segment.pos;
        int limit = segment.limit;
        if (limit - pos < 4) {
            byte $this$and$iv = $this$commonReadInt.readByte();
            byte $this$and$iv2 = $this$commonReadInt.readByte();
            int i = (($this$and$iv & 255) << 24) | (($this$and$iv2 & 255) << 16);
            byte $this$and$iv3 = $this$commonReadInt.readByte();
            int i2 = i | (($this$and$iv3 & 255) << 8);
            byte $this$and$iv4 = $this$commonReadInt.readByte();
            return i2 | ($this$and$iv4 & 255);
        }
        byte[] data = segment.data;
        int pos2 = pos + 1;
        byte $this$and$iv5 = data[pos];
        int pos3 = pos2 + 1;
        byte $this$and$iv6 = data[pos2];
        int i3 = (($this$and$iv5 & 255) << 24) | (($this$and$iv6 & 255) << 16);
        int pos4 = pos3 + 1;
        byte $this$and$iv7 = data[pos3];
        int i4 = i3 | (($this$and$iv7 & 255) << 8);
        int pos5 = pos4 + 1;
        byte $this$and$iv8 = data[pos4];
        int i5 = i4 | ($this$and$iv8 & 255);
        $this$commonReadInt.setSize$okio($this$commonReadInt.size() - 4);
        if (pos5 == limit) {
            $this$commonReadInt.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = pos5;
        }
        return i5;
    }

    public static final long commonReadLong(@NotNull okio.Buffer $this$commonReadLong) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadLong, "<this>");
        if ($this$commonReadLong.size() < 8) {
            throw new EOFException();
        }
        Segment segment = $this$commonReadLong.head;
        Intrinsics.checkNotNull(segment);
        int pos = segment.pos;
        int limit = segment.limit;
        if (limit - pos < 8) {
            int $this$and$iv = $this$commonReadLong.readInt();
            int $this$and$iv2 = $this$commonReadLong.readInt();
            return ((((long) $this$and$iv) & 4294967295L) << 32) | (((long) $this$and$iv2) & 4294967295L);
        }
        byte[] data = segment.data;
        int pos2 = pos + 1;
        byte $this$and$iv3 = data[pos];
        int pos3 = pos2 + 1;
        byte $this$and$iv4 = data[pos2];
        long j = ((((long) $this$and$iv3) & 255) << 56) | ((((long) $this$and$iv4) & 255) << 48);
        int pos4 = pos3 + 1;
        byte $this$and$iv5 = data[pos3];
        long j2 = j | ((((long) $this$and$iv5) & 255) << 40);
        int pos5 = pos4 + 1;
        byte $this$and$iv6 = data[pos4];
        long j3 = j2 | ((((long) $this$and$iv6) & 255) << 32);
        int pos6 = pos5 + 1;
        byte $this$and$iv7 = data[pos5];
        long j4 = j3 | ((((long) $this$and$iv7) & 255) << 24);
        int pos7 = pos6 + 1;
        byte $this$and$iv8 = data[pos6];
        long j5 = j4 | ((((long) $this$and$iv8) & 255) << 16);
        int pos8 = pos7 + 1;
        byte $this$and$iv9 = data[pos7];
        long j6 = j5 | ((((long) $this$and$iv9) & 255) << 8);
        int pos9 = pos8 + 1;
        byte $this$and$iv10 = data[pos8];
        long v = j6 | (((long) $this$and$iv10) & 255);
        $this$commonReadLong.setSize$okio($this$commonReadLong.size() - 8);
        if (pos9 == limit) {
            $this$commonReadLong.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = pos9;
        }
        return v;
    }

    public static final byte commonGet(@NotNull okio.Buffer $this$commonGet, long pos) {
        Intrinsics.checkNotNullParameter($this$commonGet, "<this>");
        SegmentedByteString.checkOffsetAndCount($this$commonGet.size(), pos, 1L);
        Segment segment = $this$commonGet.head;
        if (segment == null) {
            Segment s = null;
            Intrinsics.checkNotNull((Object) null);
            return s.data[(int) ((((long) s.pos) + pos) - (-1))];
        }
        Segment s$iv = segment;
        if ($this$commonGet.size() - pos < pos) {
            long size = $this$commonGet.size();
            while (true) {
                long offset$iv = size;
                if (offset$iv > pos) {
                    Segment segment2 = s$iv.prev;
                    Intrinsics.checkNotNull(segment2);
                    s$iv = segment2;
                    size = offset$iv - ((long) (s$iv.limit - s$iv.pos));
                } else {
                    Segment s2 = s$iv;
                    Intrinsics.checkNotNull(s2);
                    return s2.data[(int) ((((long) s2.pos) + pos) - offset$iv)];
                }
            }
        } else {
            long j = 0;
            while (true) {
                long offset$iv2 = j;
                long nextOffset$iv = offset$iv2 + ((long) (s$iv.limit - s$iv.pos));
                if (nextOffset$iv <= pos) {
                    Segment segment3 = s$iv.next;
                    Intrinsics.checkNotNull(segment3);
                    s$iv = segment3;
                    j = nextOffset$iv;
                } else {
                    Segment s3 = s$iv;
                    Intrinsics.checkNotNull(s3);
                    return s3.data[(int) ((((long) s3.pos) + pos) - offset$iv2)];
                }
            }
        }
    }

    public static final void commonClear(@NotNull okio.Buffer $this$commonClear) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonClear, "<this>");
        $this$commonClear.skip($this$commonClear.size());
    }

    public static final void commonSkip(@NotNull okio.Buffer $this$commonSkip, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonSkip, "<this>");
        long byteCount2 = byteCount;
        while (byteCount2 > 0) {
            Segment head = $this$commonSkip.head;
            if (head == null) {
                throw new EOFException();
            }
            int b$iv = head.limit - head.pos;
            int toSkip = (int) Math.min(byteCount2, b$iv);
            $this$commonSkip.setSize$okio($this$commonSkip.size() - ((long) toSkip));
            byteCount2 -= (long) toSkip;
            head.pos += toSkip;
            if (head.pos == head.limit) {
                $this$commonSkip.head = head.pop();
                SegmentPool.recycle(head);
            }
        }
    }

    public static /* synthetic */ okio.Buffer commonWrite$default(okio.Buffer $this$commonWrite_u24default, ByteString byteString, int offset, int byteCount, int i, Object obj) {
        if ((i & 2) != 0) {
            offset = 0;
        }
        if ((i & 4) != 0) {
            byteCount = byteString.size();
        }
        Intrinsics.checkNotNullParameter($this$commonWrite_u24default, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio($this$commonWrite_u24default, offset, byteCount);
        return $this$commonWrite_u24default;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer $this$commonWrite, @NotNull ByteString byteString, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio($this$commonWrite, offset, byteCount);
        return $this$commonWrite;
    }

    @NotNull
    public static final okio.Buffer commonWriteDecimalLong(@NotNull okio.Buffer $this$commonWriteDecimalLong, long v) {
        int i;
        Intrinsics.checkNotNullParameter($this$commonWriteDecimalLong, "<this>");
        long v2 = v;
        if (v2 == 0) {
            return $this$commonWriteDecimalLong.writeByte(48);
        }
        boolean negative = false;
        if (v2 < 0) {
            v2 = -v2;
            if (v2 < 0) {
                return $this$commonWriteDecimalLong.writeUtf8("-9223372036854775808");
            }
            negative = true;
        }
        if (v2 < 100000000) {
            if (v2 < 10000) {
                if (v2 < 100) {
                    if (v2 < 10) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                } else if (v2 < 1000) {
                    i = 3;
                } else {
                    i = 4;
                }
            } else if (v2 < 1000000) {
                if (v2 < 100000) {
                    i = 5;
                } else {
                    i = 6;
                }
            } else if (v2 < 10000000) {
                i = 7;
            } else {
                i = 8;
            }
        } else if (v2 < 1000000000000L) {
            if (v2 < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                if (v2 < 1000000000) {
                    i = 9;
                } else {
                    i = 10;
                }
            } else if (v2 < 100000000000L) {
                i = 11;
            } else {
                i = 12;
            }
        } else if (v2 < 1000000000000000L) {
            if (v2 < 10000000000000L) {
                i = 13;
            } else if (v2 < 100000000000000L) {
                i = 14;
            } else {
                i = 15;
            }
        } else if (v2 < 100000000000000000L) {
            if (v2 < 10000000000000000L) {
                i = 16;
            } else {
                i = 17;
            }
        } else if (v2 < 1000000000000000000L) {
            i = 18;
        } else {
            i = 19;
        }
        int width = i;
        if (negative) {
            width++;
        }
        Segment tail = $this$commonWriteDecimalLong.writableSegment$okio(width);
        byte[] data = tail.data;
        int pos = tail.limit + width;
        while (v2 != 0) {
            int digit = (int) (v2 % ((long) 10));
            pos--;
            data[pos] = getHEX_DIGIT_BYTES()[digit];
            v2 /= (long) 10;
        }
        if (negative) {
            data[pos - 1] = 45;
        }
        tail.limit += width;
        $this$commonWriteDecimalLong.setSize$okio($this$commonWriteDecimalLong.size() + ((long) width));
        return $this$commonWriteDecimalLong;
    }

    @NotNull
    public static final okio.Buffer commonWriteHexadecimalUnsignedLong(@NotNull okio.Buffer $this$commonWriteHexadecimalUnsignedLong, long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteHexadecimalUnsignedLong, "<this>");
        long v2 = v;
        if (v2 == 0) {
            return $this$commonWriteHexadecimalUnsignedLong.writeByte(48);
        }
        long x = v2 | (v2 >>> 1);
        long x2 = x | (x >>> 2);
        long x3 = x2 | (x2 >>> 4);
        long x4 = x3 | (x3 >>> 8);
        long x5 = x4 | (x4 >>> 16);
        long x6 = x5 | (x5 >>> 32);
        long x7 = x6 - ((x6 >>> 1) & 6148914691236517205L);
        long x8 = ((x7 >>> 2) & 3689348814741910323L) + (x7 & 3689348814741910323L);
        long x9 = ((x8 >>> 4) + x8) & 1085102592571150095L;
        long x10 = x9 + (x9 >>> 8);
        long x11 = x10 + (x10 >>> 16);
        int width = (int) ((((x11 & 63) + ((x11 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment tail = $this$commonWriteHexadecimalUnsignedLong.writableSegment$okio(width);
        byte[] data = tail.data;
        int start = tail.limit;
        for (int pos = (tail.limit + width) - 1; pos >= start; pos--) {
            data[pos] = getHEX_DIGIT_BYTES()[(int) (v2 & 15)];
            v2 >>>= 4;
        }
        tail.limit += width;
        $this$commonWriteHexadecimalUnsignedLong.setSize$okio($this$commonWriteHexadecimalUnsignedLong.size() + ((long) width));
        return $this$commonWriteHexadecimalUnsignedLong;
    }

    @NotNull
    public static final Segment commonWritableSegment(@NotNull okio.Buffer $this$commonWritableSegment, int minimumCapacity) {
        Intrinsics.checkNotNullParameter($this$commonWritableSegment, "<this>");
        if (!(minimumCapacity >= 1 && minimumCapacity <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        if ($this$commonWritableSegment.head == null) {
            Segment result = SegmentPool.take();
            $this$commonWritableSegment.head = result;
            result.prev = result;
            result.next = result;
            return result;
        }
        Segment segment = $this$commonWritableSegment.head;
        Intrinsics.checkNotNull(segment);
        Segment tail = segment.prev;
        Intrinsics.checkNotNull(tail);
        if (tail.limit + minimumCapacity > 8192 || !tail.owner) {
            tail = tail.push(SegmentPool.take());
        }
        return tail;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer $this$commonWrite, @NotNull byte[] source) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return $this$commonWrite.write(source, 0, source.length);
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer $this$commonWrite, @NotNull byte[] source, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        int offset2 = offset;
        SegmentedByteString.checkOffsetAndCount(source.length, offset2, byteCount);
        int limit = offset2 + byteCount;
        while (offset2 < limit) {
            Segment tail = $this$commonWrite.writableSegment$okio(1);
            int toCopy = Math.min(limit - offset2, 8192 - tail.limit);
            ArraysKt.copyInto(source, tail.data, tail.limit, offset2, offset2 + toCopy);
            offset2 += toCopy;
            tail.limit += toCopy;
        }
        $this$commonWrite.setSize$okio($this$commonWrite.size() + ((long) byteCount));
        return $this$commonWrite;
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull okio.Buffer $this$commonReadByteArray) {
        Intrinsics.checkNotNullParameter($this$commonReadByteArray, "<this>");
        return $this$commonReadByteArray.readByteArray($this$commonReadByteArray.size());
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull okio.Buffer $this$commonReadByteArray, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadByteArray, "<this>");
        if (!(byteCount >= 0 && byteCount <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if ($this$commonReadByteArray.size() < byteCount) {
            throw new EOFException();
        }
        byte[] result = new byte[(int) byteCount];
        $this$commonReadByteArray.readFully(result);
        return result;
    }

    public static final int commonRead(@NotNull okio.Buffer $this$commonRead, @NotNull byte[] sink) {
        Intrinsics.checkNotNullParameter($this$commonRead, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        return $this$commonRead.read(sink, 0, sink.length);
    }

    public static final void commonReadFully(@NotNull okio.Buffer $this$commonReadFully, @NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadFully, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i = 0;
        while (true) {
            int offset = i;
            if (offset < sink.length) {
                int read = $this$commonReadFully.read(sink, offset, sink.length - offset);
                if (read == -1) {
                    throw new EOFException();
                }
                i = offset + read;
            } else {
                return;
            }
        }
    }

    public static final int commonRead(@NotNull okio.Buffer $this$commonRead, @NotNull byte[] sink, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRead, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        SegmentedByteString.checkOffsetAndCount(sink.length, offset, byteCount);
        Segment s = $this$commonRead.head;
        if (s == null) {
            return -1;
        }
        int toCopy = Math.min(byteCount, s.limit - s.pos);
        ArraysKt.copyInto(s.data, sink, offset, s.pos, s.pos + toCopy);
        s.pos += toCopy;
        $this$commonRead.setSize$okio($this$commonRead.size() - ((long) toCopy));
        if (s.pos == s.limit) {
            $this$commonRead.head = s.pop();
            SegmentPool.recycle(s);
        }
        return toCopy;
    }

    public static final long commonReadDecimalLong(@NotNull okio.Buffer $this$commonReadDecimalLong) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadDecimalLong, "<this>");
        if ($this$commonReadDecimalLong.size() == 0) {
            throw new EOFException();
        }
        long value = 0;
        int seen = 0;
        boolean negative = false;
        boolean done = false;
        long overflowDigit = -7;
        do {
            Segment segment = $this$commonReadDecimalLong.head;
            Intrinsics.checkNotNull(segment);
            byte[] data = segment.data;
            int pos = segment.pos;
            int limit = segment.limit;
            while (pos < limit) {
                byte b = data[pos];
                if (b >= 48 && b <= 57) {
                    int digit = 48 - b;
                    if (value < OVERFLOW_ZONE || (value == OVERFLOW_ZONE && digit < overflowDigit)) {
                        okio.Buffer buffer = new okio.Buffer().writeDecimalLong(value).writeByte((int) b);
                        if (!negative) {
                            buffer.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + buffer.readUtf8());
                    }
                    value = (value * 10) + ((long) digit);
                } else if (b == 45 && seen == 0) {
                    negative = true;
                    overflowDigit--;
                } else {
                    done = true;
                    break;
                }
                pos++;
                seen++;
            }
            if (pos == limit) {
                $this$commonReadDecimalLong.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = pos;
            }
            if (done) {
                break;
            }
        } while ($this$commonReadDecimalLong.head != null);
        $this$commonReadDecimalLong.setSize$okio($this$commonReadDecimalLong.size() - ((long) seen));
        int minimumSeen = negative ? 2 : 1;
        if (seen >= minimumSeen) {
            return negative ? value : -value;
        }
        if ($this$commonReadDecimalLong.size() == 0) {
            throw new EOFException();
        }
        String expected = negative ? "Expected a digit" : "Expected a digit or '-'";
        throw new NumberFormatException(expected + " but was 0x" + SegmentedByteString.toHexString($this$commonReadDecimalLong.getByte(0L)));
    }

    public static final long commonReadHexadecimalUnsignedLong(@NotNull okio.Buffer $this$commonReadHexadecimalUnsignedLong) throws EOFException {
        int digit;
        Intrinsics.checkNotNullParameter($this$commonReadHexadecimalUnsignedLong, "<this>");
        if ($this$commonReadHexadecimalUnsignedLong.size() == 0) {
            throw new EOFException();
        }
        long value = 0;
        int seen = 0;
        boolean done = false;
        do {
            Segment segment = $this$commonReadHexadecimalUnsignedLong.head;
            Intrinsics.checkNotNull(segment);
            byte[] data = segment.data;
            int pos = segment.pos;
            int limit = segment.limit;
            while (pos < limit) {
                byte b = data[pos];
                if (b >= 48 && b <= 57) {
                    digit = b - 48;
                } else if (b >= 97 && b <= 102) {
                    digit = (b - 97) + 10;
                } else if (b >= 65 && b <= 70) {
                    digit = (b - 65) + 10;
                } else {
                    if (seen == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + SegmentedByteString.toHexString(b));
                    }
                    done = true;
                    break;
                }
                if ((value & (-1152921504606846976L)) != 0) {
                    okio.Buffer buffer = new okio.Buffer().writeHexadecimalUnsignedLong(value).writeByte((int) b);
                    throw new NumberFormatException("Number too large: " + buffer.readUtf8());
                }
                value = (value << 4) | ((long) digit);
                pos++;
                seen++;
            }
            if (pos == limit) {
                $this$commonReadHexadecimalUnsignedLong.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = pos;
            }
            if (done) {
                break;
            }
        } while ($this$commonReadHexadecimalUnsignedLong.head != null);
        $this$commonReadHexadecimalUnsignedLong.setSize$okio($this$commonReadHexadecimalUnsignedLong.size() - ((long) seen));
        return value;
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull okio.Buffer $this$commonReadByteString) {
        Intrinsics.checkNotNullParameter($this$commonReadByteString, "<this>");
        return $this$commonReadByteString.readByteString($this$commonReadByteString.size());
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull okio.Buffer $this$commonReadByteString, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadByteString, "<this>");
        if (!(byteCount >= 0 && byteCount <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if ($this$commonReadByteString.size() < byteCount) {
            throw new EOFException();
        }
        if (byteCount < avutil.AV_CH_TOP_FRONT_LEFT) {
            return new ByteString($this$commonReadByteString.readByteArray(byteCount));
        }
        ByteString byteStringSnapshot = $this$commonReadByteString.snapshot((int) byteCount);
        $this$commonReadByteString.skip(byteCount);
        return byteStringSnapshot;
    }

    public static final int commonSelect(@NotNull okio.Buffer $this$commonSelect, @NotNull Options options) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonSelect, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        int index = selectPrefix$default($this$commonSelect, options, false, 2, null);
        if (index == -1) {
            return -1;
        }
        int selectedSize = options.getByteStrings$okio()[index].size();
        $this$commonSelect.skip(selectedSize);
        return index;
    }

    public static final void commonReadFully(@NotNull okio.Buffer $this$commonReadFully, @NotNull okio.Buffer sink, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadFully, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if ($this$commonReadFully.size() < byteCount) {
            sink.write($this$commonReadFully, $this$commonReadFully.size());
            throw new EOFException();
        }
        sink.write($this$commonReadFully, byteCount);
    }

    public static final long commonReadAll(@NotNull okio.Buffer $this$commonReadAll, @NotNull Sink sink) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonReadAll, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        long byteCount = $this$commonReadAll.size();
        if (byteCount > 0) {
            sink.write($this$commonReadAll, byteCount);
        }
        return byteCount;
    }

    @NotNull
    public static final String commonReadUtf8(@NotNull okio.Buffer $this$commonReadUtf8, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8, "<this>");
        if (!(byteCount >= 0 && byteCount <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if ($this$commonReadUtf8.size() < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        Segment s = $this$commonReadUtf8.head;
        Intrinsics.checkNotNull(s);
        if (((long) s.pos) + byteCount > s.limit) {
            return _Utf8Kt.commonToUtf8String$default($this$commonReadUtf8.readByteArray(byteCount), 0, 0, 3, null);
        }
        String result = _Utf8Kt.commonToUtf8String(s.data, s.pos, s.pos + ((int) byteCount));
        s.pos += (int) byteCount;
        $this$commonReadUtf8.setSize$okio($this$commonReadUtf8.size() - byteCount);
        if (s.pos == s.limit) {
            $this$commonReadUtf8.head = s.pop();
            SegmentPool.recycle(s);
        }
        return result;
    }

    @Nullable
    public static final String commonReadUtf8Line(@NotNull okio.Buffer $this$commonReadUtf8Line) {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8Line, "<this>");
        long newline = $this$commonReadUtf8Line.indexOf((byte) 10);
        if (newline != -1) {
            return readUtf8Line($this$commonReadUtf8Line, newline);
        }
        if ($this$commonReadUtf8Line.size() != 0) {
            return $this$commonReadUtf8Line.readUtf8($this$commonReadUtf8Line.size());
        }
        return null;
    }

    @NotNull
    public static final String commonReadUtf8LineStrict(@NotNull okio.Buffer $this$commonReadUtf8LineStrict, long limit) throws EOFException {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8LineStrict, "<this>");
        if (!(limit >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long scanLength = limit == Long.MAX_VALUE ? Long.MAX_VALUE : limit + 1;
        long newline = $this$commonReadUtf8LineStrict.indexOf((byte) 10, 0L, scanLength);
        if (newline != -1) {
            return readUtf8Line($this$commonReadUtf8LineStrict, newline);
        }
        if (scanLength < $this$commonReadUtf8LineStrict.size() && $this$commonReadUtf8LineStrict.getByte(scanLength - 1) == 13 && $this$commonReadUtf8LineStrict.getByte(scanLength) == 10) {
            return readUtf8Line($this$commonReadUtf8LineStrict, scanLength);
        }
        okio.Buffer data = new okio.Buffer();
        long b$iv = $this$commonReadUtf8LineStrict.size();
        $this$commonReadUtf8LineStrict.copyTo(data, 0L, Math.min(32, b$iv));
        throw new EOFException("\\n not found: limit=" + Math.min($this$commonReadUtf8LineStrict.size(), limit) + " content=" + data.readByteString().hex() + (char) 8230);
    }

    public static final int commonReadUtf8CodePoint(@NotNull okio.Buffer $this$commonReadUtf8CodePoint) throws EOFException {
        int codePoint;
        int byteCount;
        int min;
        Intrinsics.checkNotNullParameter($this$commonReadUtf8CodePoint, "<this>");
        if ($this$commonReadUtf8CodePoint.size() == 0) {
            throw new EOFException();
        }
        byte b0 = $this$commonReadUtf8CodePoint.getByte(0L);
        if ((b0 & 128) != 0) {
            if ((b0 & 224) != 192) {
                if ((b0 & 240) != 224) {
                    if ((b0 & 248) != 240) {
                        $this$commonReadUtf8CodePoint.skip(1L);
                        return 65533;
                    }
                    codePoint = b0 & 7;
                    byteCount = 4;
                    min = 65536;
                } else {
                    codePoint = b0 & 15;
                    byteCount = 3;
                    min = 2048;
                }
            } else {
                codePoint = b0 & 31;
                byteCount = 2;
                min = 128;
            }
        } else {
            codePoint = b0 & 127;
            byteCount = 1;
            min = 0;
        }
        if ($this$commonReadUtf8CodePoint.size() < byteCount) {
            throw new EOFException("size < " + byteCount + ": " + $this$commonReadUtf8CodePoint.size() + " (to read code point prefixed 0x" + SegmentedByteString.toHexString(b0) + ')');
        }
        for (int i = 1; i < byteCount; i++) {
            byte b = $this$commonReadUtf8CodePoint.getByte(i);
            if ((b & 192) == 128) {
                codePoint = (codePoint << 6) | (b & 63);
            } else {
                $this$commonReadUtf8CodePoint.skip(i);
                return 65533;
            }
        }
        $this$commonReadUtf8CodePoint.skip(byteCount);
        if (codePoint > 1114111) {
            return 65533;
        }
        boolean z = 55296 <= codePoint && codePoint < 57344;
        if (z || codePoint < min) {
            return 65533;
        }
        return codePoint;
    }

    @NotNull
    public static final okio.Buffer commonWriteUtf8(@NotNull okio.Buffer $this$commonWriteUtf8, @NotNull String string, int beginIndex, int endIndex) {
        int c;
        Intrinsics.checkNotNullParameter($this$commonWriteUtf8, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        if (!(beginIndex >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (!(endIndex >= beginIndex)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (!(endIndex <= string.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        int i = beginIndex;
        while (i < endIndex) {
            int c2 = string.charAt(i);
            if (c2 < 128) {
                Segment tail = $this$commonWriteUtf8.writableSegment$okio(1);
                byte[] data = tail.data;
                int segmentOffset = tail.limit - i;
                int runLimit = Math.min(endIndex, 8192 - segmentOffset);
                int i2 = i;
                i++;
                data[segmentOffset + i2] = (byte) c2;
                while (i < runLimit && (c = string.charAt(i)) < 128) {
                    int i3 = i;
                    i++;
                    data[segmentOffset + i3] = (byte) c;
                }
                int runSize = (i + segmentOffset) - tail.limit;
                tail.limit += runSize;
                $this$commonWriteUtf8.setSize$okio($this$commonWriteUtf8.size() + ((long) runSize));
            } else if (c2 < 2048) {
                Segment tail2 = $this$commonWriteUtf8.writableSegment$okio(2);
                tail2.data[tail2.limit] = (byte) ((c2 >> 6) | 192);
                tail2.data[tail2.limit + 1] = (byte) ((c2 & 63) | 128);
                tail2.limit += 2;
                $this$commonWriteUtf8.setSize$okio($this$commonWriteUtf8.size() + 2);
                i++;
            } else if (c2 < 55296 || c2 > 57343) {
                Segment tail3 = $this$commonWriteUtf8.writableSegment$okio(3);
                tail3.data[tail3.limit] = (byte) ((c2 >> 12) | 224);
                tail3.data[tail3.limit + 1] = (byte) (((c2 >> 6) & 63) | 128);
                tail3.data[tail3.limit + 2] = (byte) ((c2 & 63) | 128);
                tail3.limit += 3;
                $this$commonWriteUtf8.setSize$okio($this$commonWriteUtf8.size() + 3);
                i++;
            } else {
                int low = i + 1 < endIndex ? string.charAt(i + 1) : 0;
                if (c2 <= 56319) {
                    boolean z = 56320 <= low && low < 57344;
                    if (z) {
                        int codePoint = 65536 + (((c2 & 1023) << 10) | (low & 1023));
                        Segment tail4 = $this$commonWriteUtf8.writableSegment$okio(4);
                        tail4.data[tail4.limit] = (byte) ((codePoint >> 18) | avcodec.AV_CODEC_ID_LSCR);
                        tail4.data[tail4.limit + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                        tail4.data[tail4.limit + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                        tail4.data[tail4.limit + 3] = (byte) ((codePoint & 63) | 128);
                        tail4.limit += 4;
                        $this$commonWriteUtf8.setSize$okio($this$commonWriteUtf8.size() + 4);
                        i += 2;
                    }
                }
                $this$commonWriteUtf8.writeByte(63);
                i++;
            }
        }
        return $this$commonWriteUtf8;
    }

    @NotNull
    public static final okio.Buffer commonWriteUtf8CodePoint(@NotNull okio.Buffer $this$commonWriteUtf8CodePoint, int codePoint) {
        Intrinsics.checkNotNullParameter($this$commonWriteUtf8CodePoint, "<this>");
        if (codePoint < 128) {
            $this$commonWriteUtf8CodePoint.writeByte(codePoint);
        } else if (codePoint < 2048) {
            Segment tail = $this$commonWriteUtf8CodePoint.writableSegment$okio(2);
            tail.data[tail.limit] = (byte) ((codePoint >> 6) | 192);
            tail.data[tail.limit + 1] = (byte) ((codePoint & 63) | 128);
            tail.limit += 2;
            $this$commonWriteUtf8CodePoint.setSize$okio($this$commonWriteUtf8CodePoint.size() + 2);
        } else {
            boolean z = 55296 <= codePoint && codePoint < 57344;
            if (z) {
                $this$commonWriteUtf8CodePoint.writeByte(63);
            } else if (codePoint < 65536) {
                Segment tail2 = $this$commonWriteUtf8CodePoint.writableSegment$okio(3);
                tail2.data[tail2.limit] = (byte) ((codePoint >> 12) | 224);
                tail2.data[tail2.limit + 1] = (byte) (((codePoint >> 6) & 63) | 128);
                tail2.data[tail2.limit + 2] = (byte) ((codePoint & 63) | 128);
                tail2.limit += 3;
                $this$commonWriteUtf8CodePoint.setSize$okio($this$commonWriteUtf8CodePoint.size() + 3);
            } else if (codePoint <= 1114111) {
                Segment tail3 = $this$commonWriteUtf8CodePoint.writableSegment$okio(4);
                tail3.data[tail3.limit] = (byte) ((codePoint >> 18) | avcodec.AV_CODEC_ID_LSCR);
                tail3.data[tail3.limit + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                tail3.data[tail3.limit + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                tail3.data[tail3.limit + 3] = (byte) ((codePoint & 63) | 128);
                tail3.limit += 4;
                $this$commonWriteUtf8CodePoint.setSize$okio($this$commonWriteUtf8CodePoint.size() + 4);
            } else {
                throw new IllegalArgumentException("Unexpected code point: 0x" + SegmentedByteString.toHexString(codePoint));
            }
        }
        return $this$commonWriteUtf8CodePoint;
    }

    public static final long commonWriteAll(@NotNull okio.Buffer $this$commonWriteAll, @NotNull Source source) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonWriteAll, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j = 0;
        while (true) {
            long totalBytesRead = j;
            long readCount = source.read($this$commonWriteAll, avutil.AV_CH_TOP_FRONT_CENTER);
            if (readCount != -1) {
                j = totalBytesRead + readCount;
            } else {
                return totalBytesRead;
            }
        }
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer $this$commonWrite, @NotNull Source source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j = byteCount;
        while (true) {
            long byteCount2 = j;
            if (byteCount2 > 0) {
                long read = source.read($this$commonWrite, byteCount2);
                if (read == -1) {
                    throw new EOFException();
                }
                j = byteCount2 - read;
            } else {
                return $this$commonWrite;
            }
        }
    }

    @NotNull
    public static final okio.Buffer commonWriteByte(@NotNull okio.Buffer $this$commonWriteByte, int b) {
        Intrinsics.checkNotNullParameter($this$commonWriteByte, "<this>");
        Segment tail = $this$commonWriteByte.writableSegment$okio(1);
        byte[] bArr = tail.data;
        int i = tail.limit;
        tail.limit = i + 1;
        bArr[i] = (byte) b;
        $this$commonWriteByte.setSize$okio($this$commonWriteByte.size() + 1);
        return $this$commonWriteByte;
    }

    @NotNull
    public static final okio.Buffer commonWriteShort(@NotNull okio.Buffer $this$commonWriteShort, int s) {
        Intrinsics.checkNotNullParameter($this$commonWriteShort, "<this>");
        Segment tail = $this$commonWriteShort.writableSegment$okio(2);
        byte[] data = tail.data;
        int limit = tail.limit;
        int limit2 = limit + 1;
        data[limit] = (byte) ((s >>> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO);
        data[limit2] = (byte) (s & avcodec.AV_CODEC_ID_SGA_VIDEO);
        tail.limit = limit2 + 1;
        $this$commonWriteShort.setSize$okio($this$commonWriteShort.size() + 2);
        return $this$commonWriteShort;
    }

    @NotNull
    public static final okio.Buffer commonWriteInt(@NotNull okio.Buffer $this$commonWriteInt, int i) {
        Intrinsics.checkNotNullParameter($this$commonWriteInt, "<this>");
        Segment tail = $this$commonWriteInt.writableSegment$okio(4);
        byte[] data = tail.data;
        int limit = tail.limit;
        int limit2 = limit + 1;
        data[limit] = (byte) ((i >>> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO);
        int limit3 = limit2 + 1;
        data[limit2] = (byte) ((i >>> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO);
        int limit4 = limit3 + 1;
        data[limit3] = (byte) ((i >>> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO);
        data[limit4] = (byte) (i & avcodec.AV_CODEC_ID_SGA_VIDEO);
        tail.limit = limit4 + 1;
        $this$commonWriteInt.setSize$okio($this$commonWriteInt.size() + 4);
        return $this$commonWriteInt;
    }

    @NotNull
    public static final okio.Buffer commonWriteLong(@NotNull okio.Buffer $this$commonWriteLong, long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteLong, "<this>");
        Segment tail = $this$commonWriteLong.writableSegment$okio(8);
        byte[] data = tail.data;
        int limit = tail.limit;
        int limit2 = limit + 1;
        data[limit] = (byte) ((v >>> 56) & 255);
        int limit3 = limit2 + 1;
        data[limit2] = (byte) ((v >>> 48) & 255);
        int limit4 = limit3 + 1;
        data[limit3] = (byte) ((v >>> 40) & 255);
        int limit5 = limit4 + 1;
        data[limit4] = (byte) ((v >>> 32) & 255);
        int limit6 = limit5 + 1;
        data[limit5] = (byte) ((v >>> 24) & 255);
        int limit7 = limit6 + 1;
        data[limit6] = (byte) ((v >>> 16) & 255);
        int limit8 = limit7 + 1;
        data[limit7] = (byte) ((v >>> 8) & 255);
        data[limit8] = (byte) (v & 255);
        tail.limit = limit8 + 1;
        $this$commonWriteLong.setSize$okio($this$commonWriteLong.size() + 8);
        return $this$commonWriteLong;
    }

    public static final void commonWrite(@NotNull okio.Buffer $this$commonWrite, @NotNull okio.Buffer source, long byteCount) {
        Segment segment;
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long byteCount2 = byteCount;
        if (!(source != $this$commonWrite)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        SegmentedByteString.checkOffsetAndCount(source.size(), 0L, byteCount2);
        while (byteCount2 > 0) {
            long j = byteCount2;
            Segment segment2 = source.head;
            Intrinsics.checkNotNull(segment2);
            int i = segment2.limit;
            Segment segment3 = source.head;
            Intrinsics.checkNotNull(segment3);
            if (j < i - segment3.pos) {
                if ($this$commonWrite.head != null) {
                    Segment segment4 = $this$commonWrite.head;
                    Intrinsics.checkNotNull(segment4);
                    segment = segment4.prev;
                } else {
                    segment = null;
                }
                Segment tail = segment;
                if (tail != null && tail.owner) {
                    if ((byteCount2 + ((long) tail.limit)) - ((long) (tail.shared ? 0 : tail.pos)) <= avutil.AV_CH_TOP_FRONT_CENTER) {
                        Segment segment5 = source.head;
                        Intrinsics.checkNotNull(segment5);
                        segment5.writeTo(tail, (int) byteCount2);
                        source.setSize$okio(source.size() - byteCount2);
                        $this$commonWrite.setSize$okio($this$commonWrite.size() + byteCount2);
                        return;
                    }
                }
                Segment segment6 = source.head;
                Intrinsics.checkNotNull(segment6);
                source.head = segment6.split((int) byteCount2);
            }
            Segment segmentToMove = source.head;
            Intrinsics.checkNotNull(segmentToMove);
            long movedByteCount = segmentToMove.limit - segmentToMove.pos;
            source.head = segmentToMove.pop();
            if ($this$commonWrite.head == null) {
                $this$commonWrite.head = segmentToMove;
                segmentToMove.prev = segmentToMove;
                segmentToMove.next = segmentToMove.prev;
            } else {
                Segment segment7 = $this$commonWrite.head;
                Intrinsics.checkNotNull(segment7);
                Segment tail2 = segment7.prev;
                Intrinsics.checkNotNull(tail2);
                tail2.push(segmentToMove).compact();
            }
            source.setSize$okio(source.size() - movedByteCount);
            $this$commonWrite.setSize$okio($this$commonWrite.size() + movedByteCount);
            byteCount2 -= movedByteCount;
        }
    }

    public static final long commonRead(@NotNull okio.Buffer $this$commonRead, @NotNull okio.Buffer sink, long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRead, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        long byteCount2 = byteCount;
        if (!(byteCount2 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount2).toString());
        }
        if ($this$commonRead.size() == 0) {
            return -1L;
        }
        if (byteCount2 > $this$commonRead.size()) {
            byteCount2 = $this$commonRead.size();
        }
        sink.write($this$commonRead, byteCount2);
        return byteCount2;
    }

    public static final long commonIndexOf(@NotNull okio.Buffer $this$commonIndexOf, byte b, long fromIndex, long toIndex) {
        long offset$iv;
        long offset$iv2;
        Intrinsics.checkNotNullParameter($this$commonIndexOf, "<this>");
        long fromIndex2 = fromIndex;
        long toIndex2 = toIndex;
        boolean z = 0 <= fromIndex2 && fromIndex2 <= toIndex2;
        if (!z) {
            throw new IllegalArgumentException(("size=" + $this$commonIndexOf.size() + " fromIndex=" + fromIndex2 + " toIndex=" + toIndex2).toString());
        }
        if (toIndex2 > $this$commonIndexOf.size()) {
            toIndex2 = $this$commonIndexOf.size();
        }
        if (fromIndex2 == toIndex2) {
            return -1L;
        }
        Segment segment = $this$commonIndexOf.head;
        if (segment == null) {
            return -1L;
        }
        Segment s$iv = segment;
        if ($this$commonIndexOf.size() - fromIndex2 < fromIndex2) {
            long size = $this$commonIndexOf.size();
            while (true) {
                offset$iv2 = size;
                if (offset$iv2 <= fromIndex2) {
                    break;
                }
                Segment segment2 = s$iv.prev;
                Intrinsics.checkNotNull(segment2);
                s$iv = segment2;
                size = offset$iv2 - ((long) (s$iv.limit - s$iv.pos));
            }
            Segment s = s$iv;
            if (s == null) {
                return -1L;
            }
            Segment s2 = s;
            long offset = offset$iv2;
            while (offset < toIndex2) {
                byte[] data = s2.data;
                int limit = (int) Math.min(s2.limit, (((long) s2.pos) + toIndex2) - offset);
                for (int pos = (int) ((((long) s2.pos) + fromIndex2) - offset); pos < limit; pos++) {
                    if (data[pos] == b) {
                        return ((long) (pos - s2.pos)) + offset;
                    }
                }
                offset += (long) (s2.limit - s2.pos);
                fromIndex2 = offset;
                Segment segment3 = s2.next;
                Intrinsics.checkNotNull(segment3);
                s2 = segment3;
            }
            return -1L;
        }
        long j = 0;
        while (true) {
            offset$iv = j;
            long nextOffset$iv = offset$iv + ((long) (s$iv.limit - s$iv.pos));
            if (nextOffset$iv > fromIndex2) {
                break;
            }
            Segment segment4 = s$iv.next;
            Intrinsics.checkNotNull(segment4);
            s$iv = segment4;
            j = nextOffset$iv;
        }
        Segment s3 = s$iv;
        if (s3 == null) {
            return -1L;
        }
        Segment s4 = s3;
        long offset2 = offset$iv;
        while (offset2 < toIndex2) {
            byte[] data2 = s4.data;
            int limit2 = (int) Math.min(s4.limit, (((long) s4.pos) + toIndex2) - offset2);
            for (int pos2 = (int) ((((long) s4.pos) + fromIndex2) - offset2); pos2 < limit2; pos2++) {
                if (data2[pos2] == b) {
                    return ((long) (pos2 - s4.pos)) + offset2;
                }
            }
            offset2 += (long) (s4.limit - s4.pos);
            fromIndex2 = offset2;
            Segment segment5 = s4.next;
            Intrinsics.checkNotNull(segment5);
            s4 = segment5;
        }
        return -1L;
    }

    public static final long commonIndexOf(@NotNull okio.Buffer $this$commonIndexOf, @NotNull ByteString bytes, long fromIndex) {
        long offset$iv;
        long offset$iv2;
        Intrinsics.checkNotNullParameter($this$commonIndexOf, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        long fromIndex2 = fromIndex;
        if (!(bytes.size() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        if (!(fromIndex2 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex2).toString());
        }
        Segment segment = $this$commonIndexOf.head;
        if (segment == null) {
            return -1L;
        }
        Segment s$iv = segment;
        if ($this$commonIndexOf.size() - fromIndex2 < fromIndex2) {
            long size = $this$commonIndexOf.size();
            while (true) {
                offset$iv2 = size;
                if (offset$iv2 <= fromIndex2) {
                    break;
                }
                Segment segment2 = s$iv.prev;
                Intrinsics.checkNotNull(segment2);
                s$iv = segment2;
                size = offset$iv2 - ((long) (s$iv.limit - s$iv.pos));
            }
            Segment s = s$iv;
            if (s == null) {
                return -1L;
            }
            Segment s2 = s;
            long offset = offset$iv2;
            byte[] targetByteArray = bytes.internalArray$okio();
            byte b0 = targetByteArray[0];
            int bytesSize = bytes.size();
            long resultLimit = ($this$commonIndexOf.size() - ((long) bytesSize)) + 1;
            while (offset < resultLimit) {
                byte[] data = s2.data;
                int a$iv = s2.limit;
                long b$iv = (((long) s2.pos) + resultLimit) - offset;
                int segmentLimit = (int) Math.min(a$iv, b$iv);
                for (int pos = (int) ((((long) s2.pos) + fromIndex2) - offset); pos < segmentLimit; pos++) {
                    if (data[pos] == b0 && rangeEquals(s2, pos + 1, targetByteArray, 1, bytesSize)) {
                        return ((long) (pos - s2.pos)) + offset;
                    }
                }
                offset += (long) (s2.limit - s2.pos);
                fromIndex2 = offset;
                Segment segment3 = s2.next;
                Intrinsics.checkNotNull(segment3);
                s2 = segment3;
            }
            return -1L;
        }
        long j = 0;
        while (true) {
            offset$iv = j;
            long nextOffset$iv = offset$iv + ((long) (s$iv.limit - s$iv.pos));
            if (nextOffset$iv > fromIndex2) {
                break;
            }
            Segment segment4 = s$iv.next;
            Intrinsics.checkNotNull(segment4);
            s$iv = segment4;
            j = nextOffset$iv;
        }
        Segment s3 = s$iv;
        if (s3 == null) {
            return -1L;
        }
        Segment s4 = s3;
        long offset2 = offset$iv;
        byte[] targetByteArray2 = bytes.internalArray$okio();
        byte b1 = targetByteArray2[0];
        int bytesSize2 = bytes.size();
        long resultLimit2 = ($this$commonIndexOf.size() - ((long) bytesSize2)) + 1;
        while (offset2 < resultLimit2) {
            byte[] data2 = s4.data;
            int a$iv2 = s4.limit;
            long b$iv2 = (((long) s4.pos) + resultLimit2) - offset2;
            int segmentLimit2 = (int) Math.min(a$iv2, b$iv2);
            for (int pos2 = (int) ((((long) s4.pos) + fromIndex2) - offset2); pos2 < segmentLimit2; pos2++) {
                if (data2[pos2] == b1 && rangeEquals(s4, pos2 + 1, targetByteArray2, 1, bytesSize2)) {
                    return ((long) (pos2 - s4.pos)) + offset2;
                }
            }
            offset2 += (long) (s4.limit - s4.pos);
            fromIndex2 = offset2;
            Segment segment5 = s4.next;
            Intrinsics.checkNotNull(segment5);
            s4 = segment5;
        }
        return -1L;
    }

    public static final long commonIndexOfElement(@NotNull okio.Buffer $this$commonIndexOfElement, @NotNull ByteString targetBytes, long fromIndex) {
        long offset$iv;
        long offset$iv2;
        Intrinsics.checkNotNullParameter($this$commonIndexOfElement, "<this>");
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long fromIndex2 = fromIndex;
        if (!(fromIndex2 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex2).toString());
        }
        Segment segment = $this$commonIndexOfElement.head;
        if (segment == null) {
            return -1L;
        }
        Segment s$iv = segment;
        if ($this$commonIndexOfElement.size() - fromIndex2 < fromIndex2) {
            long size = $this$commonIndexOfElement.size();
            while (true) {
                offset$iv2 = size;
                if (offset$iv2 <= fromIndex2) {
                    break;
                }
                Segment segment2 = s$iv.prev;
                Intrinsics.checkNotNull(segment2);
                s$iv = segment2;
                size = offset$iv2 - ((long) (s$iv.limit - s$iv.pos));
            }
            Segment s = s$iv;
            if (s == null) {
                return -1L;
            }
            Segment s2 = s;
            long offset = offset$iv2;
            if (targetBytes.size() == 2) {
                byte b0 = targetBytes.getByte(0);
                byte b1 = targetBytes.getByte(1);
                while (offset < $this$commonIndexOfElement.size()) {
                    byte[] data = s2.data;
                    int limit = s2.limit;
                    for (int pos = (int) ((((long) s2.pos) + fromIndex2) - offset); pos < limit; pos++) {
                        byte b = data[pos];
                        if (b == b0 || b == b1) {
                            return ((long) (pos - s2.pos)) + offset;
                        }
                    }
                    offset += (long) (s2.limit - s2.pos);
                    fromIndex2 = offset;
                    Segment segment3 = s2.next;
                    Intrinsics.checkNotNull(segment3);
                    s2 = segment3;
                }
                return -1L;
            }
            byte[] targetByteArray = targetBytes.internalArray$okio();
            while (offset < $this$commonIndexOfElement.size()) {
                byte[] data2 = s2.data;
                int limit2 = s2.limit;
                for (int pos2 = (int) ((((long) s2.pos) + fromIndex2) - offset); pos2 < limit2; pos2++) {
                    byte b2 = data2[pos2];
                    for (byte t : targetByteArray) {
                        if (b2 == t) {
                            return ((long) (pos2 - s2.pos)) + offset;
                        }
                    }
                }
                offset += (long) (s2.limit - s2.pos);
                fromIndex2 = offset;
                Segment segment4 = s2.next;
                Intrinsics.checkNotNull(segment4);
                s2 = segment4;
            }
            return -1L;
        }
        long j = 0;
        while (true) {
            offset$iv = j;
            long nextOffset$iv = offset$iv + ((long) (s$iv.limit - s$iv.pos));
            if (nextOffset$iv > fromIndex2) {
                break;
            }
            Segment segment5 = s$iv.next;
            Intrinsics.checkNotNull(segment5);
            s$iv = segment5;
            j = nextOffset$iv;
        }
        Segment s3 = s$iv;
        if (s3 == null) {
            return -1L;
        }
        Segment s4 = s3;
        long offset2 = offset$iv;
        if (targetBytes.size() == 2) {
            byte b3 = targetBytes.getByte(0);
            byte b4 = targetBytes.getByte(1);
            while (offset2 < $this$commonIndexOfElement.size()) {
                byte[] data3 = s4.data;
                int limit3 = s4.limit;
                for (int pos3 = (int) ((((long) s4.pos) + fromIndex2) - offset2); pos3 < limit3; pos3++) {
                    byte b5 = data3[pos3];
                    if (b5 == b3 || b5 == b4) {
                        return ((long) (pos3 - s4.pos)) + offset2;
                    }
                }
                offset2 += (long) (s4.limit - s4.pos);
                fromIndex2 = offset2;
                Segment segment6 = s4.next;
                Intrinsics.checkNotNull(segment6);
                s4 = segment6;
            }
            return -1L;
        }
        byte[] targetByteArray2 = targetBytes.internalArray$okio();
        while (offset2 < $this$commonIndexOfElement.size()) {
            byte[] data4 = s4.data;
            int limit4 = s4.limit;
            for (int pos4 = (int) ((((long) s4.pos) + fromIndex2) - offset2); pos4 < limit4; pos4++) {
                byte b6 = data4[pos4];
                for (byte t2 : targetByteArray2) {
                    if (b6 == t2) {
                        return ((long) (pos4 - s4.pos)) + offset2;
                    }
                }
            }
            offset2 += (long) (s4.limit - s4.pos);
            fromIndex2 = offset2;
            Segment segment7 = s4.next;
            Intrinsics.checkNotNull(segment7);
            s4 = segment7;
        }
        return -1L;
    }

    public static final boolean commonRangeEquals(@NotNull okio.Buffer $this$commonRangeEquals, long offset, @NotNull ByteString bytes, int bytesOffset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRangeEquals, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (offset < 0 || bytesOffset < 0 || byteCount < 0 || $this$commonRangeEquals.size() - offset < byteCount || bytes.size() - bytesOffset < byteCount) {
            return false;
        }
        for (int i = 0; i < byteCount; i++) {
            if ($this$commonRangeEquals.getByte(offset + ((long) i)) != bytes.getByte(bytesOffset + i)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean commonEquals(@NotNull okio.Buffer $this$commonEquals, @Nullable Object other) {
        Intrinsics.checkNotNullParameter($this$commonEquals, "<this>");
        if ($this$commonEquals == other) {
            return true;
        }
        if (!(other instanceof okio.Buffer) || $this$commonEquals.size() != ((okio.Buffer) other).size()) {
            return false;
        }
        if ($this$commonEquals.size() == 0) {
            return true;
        }
        Segment segment = $this$commonEquals.head;
        Intrinsics.checkNotNull(segment);
        Segment sa = segment;
        Segment segment2 = ((okio.Buffer) other).head;
        Intrinsics.checkNotNull(segment2);
        Segment sb = segment2;
        int posA = sa.pos;
        int posB = sb.pos;
        long pos = 0;
        while (pos < $this$commonEquals.size()) {
            long count = Math.min(sa.limit - posA, sb.limit - posB);
            for (long i = 0; i < count; i++) {
                int i2 = posA;
                posA++;
                int i3 = posB;
                posB++;
                if (sa.data[i2] != sb.data[i3]) {
                    return false;
                }
            }
            if (posA == sa.limit) {
                Segment segment3 = sa.next;
                Intrinsics.checkNotNull(segment3);
                sa = segment3;
                posA = sa.pos;
            }
            if (posB == sb.limit) {
                Segment segment4 = sb.next;
                Intrinsics.checkNotNull(segment4);
                sb = segment4;
                posB = sb.pos;
            }
            pos += count;
        }
        return true;
    }

    public static final int commonHashCode(@NotNull okio.Buffer $this$commonHashCode) {
        Intrinsics.checkNotNullParameter($this$commonHashCode, "<this>");
        Segment segment = $this$commonHashCode.head;
        if (segment == null) {
            return 0;
        }
        Segment s = segment;
        int result = 1;
        do {
            int limit = s.limit;
            for (int pos = s.pos; pos < limit; pos++) {
                result = (31 * result) + s.data[pos];
            }
            Segment segment2 = s.next;
            Intrinsics.checkNotNull(segment2);
            s = segment2;
        } while (s != $this$commonHashCode.head);
        return result;
    }

    @NotNull
    public static final okio.Buffer commonCopy(@NotNull okio.Buffer $this$commonCopy) {
        Intrinsics.checkNotNullParameter($this$commonCopy, "<this>");
        okio.Buffer result = new okio.Buffer();
        if ($this$commonCopy.size() == 0) {
            return result;
        }
        Segment head = $this$commonCopy.head;
        Intrinsics.checkNotNull(head);
        Segment headCopy = head.sharedCopy();
        result.head = headCopy;
        headCopy.prev = result.head;
        headCopy.next = headCopy.prev;
        Segment segment = head.next;
        while (true) {
            Segment s = segment;
            if (s != head) {
                Segment segment2 = headCopy.prev;
                Intrinsics.checkNotNull(segment2);
                Intrinsics.checkNotNull(s);
                segment2.push(s.sharedCopy());
                segment = s.next;
            } else {
                result.setSize$okio($this$commonCopy.size());
                return result;
            }
        }
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull okio.Buffer $this$commonSnapshot) {
        Intrinsics.checkNotNullParameter($this$commonSnapshot, "<this>");
        if (!($this$commonSnapshot.size() <= 2147483647L)) {
            throw new IllegalStateException(("size > Int.MAX_VALUE: " + $this$commonSnapshot.size()).toString());
        }
        return $this$commonSnapshot.snapshot((int) $this$commonSnapshot.size());
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull okio.Buffer $this$commonSnapshot, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonSnapshot, "<this>");
        if (byteCount == 0) {
            return ByteString.EMPTY;
        }
        SegmentedByteString.checkOffsetAndCount($this$commonSnapshot.size(), 0L, byteCount);
        int offset = 0;
        int segmentCount = 0;
        Segment segment = $this$commonSnapshot.head;
        while (true) {
            Segment s = segment;
            if (offset < byteCount) {
                Intrinsics.checkNotNull(s);
                if (s.limit == s.pos) {
                    throw new AssertionError("s.limit == s.pos");
                }
                offset += s.limit - s.pos;
                segmentCount++;
                segment = s.next;
            } else {
                byte[][] segments = new byte[segmentCount][];
                int[] directory = new int[segmentCount * 2];
                int offset2 = 0;
                int segmentCount2 = 0;
                Segment segment2 = $this$commonSnapshot.head;
                while (true) {
                    Segment s2 = segment2;
                    if (offset2 < byteCount) {
                        Intrinsics.checkNotNull(s2);
                        segments[segmentCount2] = s2.data;
                        offset2 += s2.limit - s2.pos;
                        directory[segmentCount2] = Math.min(offset2, byteCount);
                        directory[segmentCount2 + segments.length] = s2.pos;
                        s2.shared = true;
                        segmentCount2++;
                        segment2 = s2.next;
                    } else {
                        return new C0191SegmentedByteString(segments, directory);
                    }
                }
            }
        }
    }

    @NotNull
    public static final okio.Buffer.UnsafeCursor commonReadUnsafe(@NotNull okio.Buffer $this$commonReadUnsafe, @NotNull okio.Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter($this$commonReadUnsafe, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        okio.Buffer.UnsafeCursor unsafeCursor2 = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (!(unsafeCursor2.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor2.buffer = $this$commonReadUnsafe;
        unsafeCursor2.readWrite = false;
        return unsafeCursor2;
    }

    @NotNull
    public static final okio.Buffer.UnsafeCursor commonReadAndWriteUnsafe(@NotNull okio.Buffer $this$commonReadAndWriteUnsafe, @NotNull okio.Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter($this$commonReadAndWriteUnsafe, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        okio.Buffer.UnsafeCursor unsafeCursor2 = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (!(unsafeCursor2.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor2.buffer = $this$commonReadAndWriteUnsafe;
        unsafeCursor2.readWrite = true;
        return unsafeCursor2;
    }

    public static final int commonNext(@NotNull okio.Buffer.UnsafeCursor $this$commonNext) {
        Intrinsics.checkNotNullParameter($this$commonNext, "<this>");
        long j = $this$commonNext.offset;
        okio.Buffer buffer = $this$commonNext.buffer;
        Intrinsics.checkNotNull(buffer);
        if (j != buffer.size()) {
            return $this$commonNext.offset == -1 ? $this$commonNext.seek(0L) : $this$commonNext.seek($this$commonNext.offset + ((long) ($this$commonNext.end - $this$commonNext.start)));
        }
        throw new IllegalStateException("no more bytes".toString());
    }

    public static final int commonSeek(@NotNull okio.Buffer.UnsafeCursor $this$commonSeek, long offset) {
        Segment next;
        long nextOffset;
        Intrinsics.checkNotNullParameter($this$commonSeek, "<this>");
        okio.Buffer buffer = $this$commonSeek.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (offset < -1 || offset > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + offset + " > size=" + buffer.size());
        }
        if (offset == -1 || offset == buffer.size()) {
            $this$commonSeek.setSegment$okio(null);
            $this$commonSeek.offset = offset;
            $this$commonSeek.data = null;
            $this$commonSeek.start = -1;
            $this$commonSeek.end = -1;
            return -1;
        }
        long min = 0;
        long max = buffer.size();
        Segment head = buffer.head;
        Segment tail = buffer.head;
        if ($this$commonSeek.getSegment$okio() != null) {
            long j = $this$commonSeek.offset;
            int i = $this$commonSeek.start;
            Segment segment$okio = $this$commonSeek.getSegment$okio();
            Intrinsics.checkNotNull(segment$okio);
            long segmentOffset = j - ((long) (i - segment$okio.pos));
            if (segmentOffset > offset) {
                max = segmentOffset;
                tail = $this$commonSeek.getSegment$okio();
            } else {
                min = segmentOffset;
                head = $this$commonSeek.getSegment$okio();
            }
        }
        if (max - offset <= offset - min) {
            next = tail;
            long j2 = max;
            while (true) {
                nextOffset = j2;
                if (nextOffset <= offset) {
                    break;
                }
                Segment segment = next;
                Intrinsics.checkNotNull(segment);
                next = segment.prev;
                Intrinsics.checkNotNull(next);
                j2 = nextOffset - ((long) (next.limit - next.pos));
            }
        } else {
            next = head;
            nextOffset = min;
            while (true) {
                Segment segment2 = next;
                Intrinsics.checkNotNull(segment2);
                if (offset < nextOffset + ((long) (segment2.limit - next.pos))) {
                    break;
                }
                nextOffset += (long) (next.limit - next.pos);
                next = next.next;
            }
        }
        if ($this$commonSeek.readWrite) {
            Segment segment3 = next;
            Intrinsics.checkNotNull(segment3);
            if (segment3.shared) {
                Segment unsharedNext = next.unsharedCopy();
                if (buffer.head == next) {
                    buffer.head = unsharedNext;
                }
                next = next.push(unsharedNext);
                Segment segment4 = next.prev;
                Intrinsics.checkNotNull(segment4);
                segment4.pop();
            }
        }
        $this$commonSeek.setSegment$okio(next);
        $this$commonSeek.offset = offset;
        Segment segment5 = next;
        Intrinsics.checkNotNull(segment5);
        $this$commonSeek.data = segment5.data;
        $this$commonSeek.start = next.pos + ((int) (offset - nextOffset));
        $this$commonSeek.end = next.limit;
        return $this$commonSeek.end - $this$commonSeek.start;
    }

    public static final long commonResizeBuffer(@NotNull okio.Buffer.UnsafeCursor $this$commonResizeBuffer, long newSize) {
        Intrinsics.checkNotNullParameter($this$commonResizeBuffer, "<this>");
        okio.Buffer buffer = $this$commonResizeBuffer.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!$this$commonResizeBuffer.readWrite) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
        long oldSize = buffer.size();
        if (newSize <= oldSize) {
            if (!(newSize >= 0)) {
                throw new IllegalArgumentException(("newSize < 0: " + newSize).toString());
            }
            long j = oldSize;
            long j2 = newSize;
            while (true) {
                long bytesToSubtract = j - j2;
                if (bytesToSubtract <= 0) {
                    break;
                }
                Segment segment = buffer.head;
                Intrinsics.checkNotNull(segment);
                Segment tail = segment.prev;
                Intrinsics.checkNotNull(tail);
                int tailSize = tail.limit - tail.pos;
                if (tailSize > bytesToSubtract) {
                    tail.limit -= (int) bytesToSubtract;
                    break;
                }
                buffer.head = tail.pop();
                SegmentPool.recycle(tail);
                j = bytesToSubtract;
                j2 = tailSize;
            }
            $this$commonResizeBuffer.setSegment$okio(null);
            $this$commonResizeBuffer.offset = newSize;
            $this$commonResizeBuffer.data = null;
            $this$commonResizeBuffer.start = -1;
            $this$commonResizeBuffer.end = -1;
        } else if (newSize > oldSize) {
            boolean needsToSeek = true;
            long bytesToAdd = newSize - oldSize;
            while (bytesToAdd > 0) {
                Segment tail2 = buffer.writableSegment$okio(1);
                int b$iv = 8192 - tail2.limit;
                int segmentBytesToAdd = (int) Math.min(bytesToAdd, b$iv);
                tail2.limit += segmentBytesToAdd;
                bytesToAdd -= (long) segmentBytesToAdd;
                if (needsToSeek) {
                    $this$commonResizeBuffer.setSegment$okio(tail2);
                    $this$commonResizeBuffer.offset = oldSize;
                    $this$commonResizeBuffer.data = tail2.data;
                    $this$commonResizeBuffer.start = tail2.limit - segmentBytesToAdd;
                    $this$commonResizeBuffer.end = tail2.limit;
                    needsToSeek = false;
                }
            }
        }
        buffer.setSize$okio(newSize);
        return oldSize;
    }

    public static final long commonExpandBuffer(@NotNull okio.Buffer.UnsafeCursor $this$commonExpandBuffer, int minByteCount) {
        Intrinsics.checkNotNullParameter($this$commonExpandBuffer, "<this>");
        if (!(minByteCount > 0)) {
            throw new IllegalArgumentException(("minByteCount <= 0: " + minByteCount).toString());
        }
        if (!(minByteCount <= 8192)) {
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + minByteCount).toString());
        }
        okio.Buffer buffer = $this$commonExpandBuffer.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!$this$commonExpandBuffer.readWrite) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString());
        }
        long oldSize = buffer.size();
        Segment tail = buffer.writableSegment$okio(minByteCount);
        int result = 8192 - tail.limit;
        tail.limit = 8192;
        buffer.setSize$okio(oldSize + ((long) result));
        $this$commonExpandBuffer.setSegment$okio(tail);
        $this$commonExpandBuffer.offset = oldSize;
        $this$commonExpandBuffer.data = tail.data;
        $this$commonExpandBuffer.start = 8192 - result;
        $this$commonExpandBuffer.end = 8192;
        return result;
    }

    public static final void commonClose(@NotNull okio.Buffer.UnsafeCursor $this$commonClose) {
        Intrinsics.checkNotNullParameter($this$commonClose, "<this>");
        if (!($this$commonClose.buffer != null)) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        $this$commonClose.buffer = null;
        $this$commonClose.setSegment$okio(null);
        $this$commonClose.offset = -1L;
        $this$commonClose.data = null;
        $this$commonClose.start = -1;
        $this$commonClose.end = -1;
    }
}
