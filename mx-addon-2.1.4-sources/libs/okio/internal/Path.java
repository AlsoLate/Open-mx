package okio.internal;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-Path, reason: invalid class name */
/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/okio-jvm-3.6.0.jar:okio/internal/-Path.class */
@Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\u001a\u0015\u0010\u0014\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0080\b\u001a\u0017\u0010\u0016\u001a\u00020\u0017*\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0080\b\u001a\r\u0010\u0019\u001a\u00020\r*\u00020\u000eH\u0080\b\u001a\r\u0010\u001a\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001b\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001c\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u001e*\u00020\u000eH\u0080\b\u001a\r\u0010\u001f\u001a\u00020\u0001*\u00020\u000eH\u0080\b\u001a\r\u0010 \u001a\u00020\u000e*\u00020\u000eH\u0080\b\u001a\u000f\u0010!\u001a\u0004\u0018\u00010\u000e*\u00020\u000eH\u0080\b\u001a\u0015\u0010\"\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001c\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0017H\u0000\u001a\u000f\u0010'\u001a\u0004\u0018\u00010\u000e*\u00020\u000eH\u0080\b\u001a\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0)*\u00020\u000eH\u0080\b\u001a\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010)*\u00020\u000eH\u0080\b\u001a\u0014\u0010+\u001a\u00020\u000e*\u00020\u001e2\u0006\u0010%\u001a\u00020\u0017H\u0000\u001a\r\u0010,\u001a\u00020\u001e*\u00020\u000eH\u0080\b\u001a\u0014\u0010-\u001a\u0004\u0018\u00010.*\u00020\u000eH\u0080\b¢\u0006\u0002\u0010/\u001a\f\u00100\u001a\u00020\u0017*\u00020\u000eH\u0002\u001a\f\u00101\u001a\u00020\r*\u00020\u000eH\u0002\u001a\u0014\u00102\u001a\u00020\u0017*\u00020&2\u0006\u0010\u0011\u001a\u00020\u0001H\u0002\u001a\u0014\u00103\u001a\u00020\u000e*\u00020&2\u0006\u0010%\u001a\u00020\u0017H\u0000\u001a\f\u00104\u001a\u00020\u0001*\u000205H\u0002\u001a\f\u00104\u001a\u00020\u0001*\u00020\u001eH\u0002\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\"\u0016\u0010\n\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u0018\u0010\f\u001a\u00020\r*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u00066"}, d2 = {"ANY_SLASH", "Lokio/ByteString;", "getANY_SLASH$annotations", "()V", "BACKSLASH", "getBACKSLASH$annotations", "DOT", "getDOT$annotations", "DOT_DOT", "getDOT_DOT$annotations", "SLASH", "getSLASH$annotations", "indexOfLastSlash", HttpUrl.FRAGMENT_ENCODE_SET, "Lokio/Path;", "getIndexOfLastSlash", "(Lokio/Path;)I", "slash", "getSlash", "(Lokio/Path;)Lokio/ByteString;", "commonCompareTo", "other", "commonEquals", HttpUrl.FRAGMENT_ENCODE_SET, HttpUrl.FRAGMENT_ENCODE_SET, "commonHashCode", "commonIsAbsolute", "commonIsRelative", "commonIsRoot", "commonName", HttpUrl.FRAGMENT_ENCODE_SET, "commonNameBytes", "commonNormalized", "commonParent", "commonRelativeTo", "commonResolve", "child", "normalize", "Lokio/Buffer;", "commonRoot", "commonSegments", HttpUrl.FRAGMENT_ENCODE_SET, "commonSegmentsBytes", "commonToPath", "commonToString", "commonVolumeLetter", HttpUrl.FRAGMENT_ENCODE_SET, "(Lokio/Path;)Ljava/lang/Character;", "lastSegmentIsDotDot", "rootLength", "startsWithVolumeLetterAndColon", "toPath", "toSlash", HttpUrl.FRAGMENT_ENCODE_SET, "okio"})
@JvmName(name = "-Path")
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/internal/-Path\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,406:1\n59#1,22:407\n209#1:433\n209#1:434\n1549#2:429\n1620#2,3:430\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/internal/-Path\n*L\n53#1:407,22\n199#1:433\n204#1:434\n53#1:429\n53#1:430,3\n*E\n"})
public final class Path {

    @NotNull
    private static final ByteString SLASH = ByteString.INSTANCE.encodeUtf8("/");

    @NotNull
    private static final ByteString BACKSLASH = ByteString.INSTANCE.encodeUtf8("\\");

    @NotNull
    private static final ByteString ANY_SLASH = ByteString.INSTANCE.encodeUtf8("/\\");

    @NotNull
    private static final ByteString DOT = ByteString.INSTANCE.encodeUtf8(".");

    @NotNull
    private static final ByteString DOT_DOT = ByteString.INSTANCE.encodeUtf8("..");

    private static /* synthetic */ void getSLASH$annotations() {
    }

    private static /* synthetic */ void getBACKSLASH$annotations() {
    }

    private static /* synthetic */ void getANY_SLASH$annotations() {
    }

    private static /* synthetic */ void getDOT$annotations() {
    }

    private static /* synthetic */ void getDOT_DOT$annotations() {
    }

    @Nullable
    public static final okio.Path commonRoot(@NotNull okio.Path $this$commonRoot) {
        Intrinsics.checkNotNullParameter($this$commonRoot, "<this>");
        int rootLength = rootLength($this$commonRoot);
        if (rootLength == -1) {
            return null;
        }
        return new okio.Path($this$commonRoot.getBytes$okio().substring(0, rootLength));
    }

    @NotNull
    public static final List<String> commonSegments(@NotNull okio.Path $this$commonSegments) {
        Intrinsics.checkNotNullParameter($this$commonSegments, "<this>");
        Iterable result$iv = (List) new ArrayList();
        int segmentStart$iv = rootLength($this$commonSegments);
        if (segmentStart$iv == -1) {
            segmentStart$iv = 0;
        } else if (segmentStart$iv < $this$commonSegments.getBytes$okio().size() && $this$commonSegments.getBytes$okio().getByte(segmentStart$iv) == 92) {
            segmentStart$iv++;
        }
        int size = $this$commonSegments.getBytes$okio().size();
        for (int i$iv = segmentStart$iv; i$iv < size; i$iv++) {
            if ($this$commonSegments.getBytes$okio().getByte(i$iv) == 47 || $this$commonSegments.getBytes$okio().getByte(i$iv) == 92) {
                ((Collection) result$iv).add($this$commonSegments.getBytes$okio().substring(segmentStart$iv, i$iv));
                segmentStart$iv = i$iv + 1;
            }
        }
        if (segmentStart$iv < $this$commonSegments.getBytes$okio().size()) {
            ((Collection) result$iv).add($this$commonSegments.getBytes$okio().substring(segmentStart$iv, $this$commonSegments.getBytes$okio().size()));
        }
        Iterable $this$map$iv = result$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ByteString it = (ByteString) item$iv$iv;
            destination$iv$iv.add(it.utf8());
        }
        return (List) destination$iv$iv;
    }

    @NotNull
    public static final List<ByteString> commonSegmentsBytes(@NotNull okio.Path $this$commonSegmentsBytes) {
        Intrinsics.checkNotNullParameter($this$commonSegmentsBytes, "<this>");
        List result = new ArrayList();
        int segmentStart = rootLength($this$commonSegmentsBytes);
        if (segmentStart == -1) {
            segmentStart = 0;
        } else if (segmentStart < $this$commonSegmentsBytes.getBytes$okio().size() && $this$commonSegmentsBytes.getBytes$okio().getByte(segmentStart) == 92) {
            segmentStart++;
        }
        int size = $this$commonSegmentsBytes.getBytes$okio().size();
        for (int i = segmentStart; i < size; i++) {
            if ($this$commonSegmentsBytes.getBytes$okio().getByte(i) == 47 || $this$commonSegmentsBytes.getBytes$okio().getByte(i) == 92) {
                result.add($this$commonSegmentsBytes.getBytes$okio().substring(segmentStart, i));
                segmentStart = i + 1;
            }
        }
        if (segmentStart < $this$commonSegmentsBytes.getBytes$okio().size()) {
            result.add($this$commonSegmentsBytes.getBytes$okio().substring(segmentStart, $this$commonSegmentsBytes.getBytes$okio().size()));
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int rootLength(okio.Path $this$rootLength) {
        if ($this$rootLength.getBytes$okio().size() == 0) {
            return -1;
        }
        if ($this$rootLength.getBytes$okio().getByte(0) == 47) {
            return 1;
        }
        if ($this$rootLength.getBytes$okio().getByte(0) == 92) {
            if ($this$rootLength.getBytes$okio().size() > 2 && $this$rootLength.getBytes$okio().getByte(1) == 92) {
                int uncRootEnd = $this$rootLength.getBytes$okio().indexOf(BACKSLASH, 2);
                if (uncRootEnd == -1) {
                    uncRootEnd = $this$rootLength.getBytes$okio().size();
                }
                return uncRootEnd;
            }
            return 1;
        }
        if ($this$rootLength.getBytes$okio().size() > 2 && $this$rootLength.getBytes$okio().getByte(1) == 58 && $this$rootLength.getBytes$okio().getByte(2) == 92) {
            char c = (char) $this$rootLength.getBytes$okio().getByte(0);
            boolean z = 'a' <= c && c < '{';
            if (z) {
                return 3;
            }
            boolean z2 = 'A' <= c && c < '[';
            return !z2 ? -1 : 3;
        }
        return -1;
    }

    public static final boolean commonIsAbsolute(@NotNull okio.Path $this$commonIsAbsolute) {
        Intrinsics.checkNotNullParameter($this$commonIsAbsolute, "<this>");
        return rootLength($this$commonIsAbsolute) != -1;
    }

    public static final boolean commonIsRelative(@NotNull okio.Path $this$commonIsRelative) {
        Intrinsics.checkNotNullParameter($this$commonIsRelative, "<this>");
        return rootLength($this$commonIsRelative) == -1;
    }

    @Nullable
    public static final Character commonVolumeLetter(@NotNull okio.Path $this$commonVolumeLetter) {
        Intrinsics.checkNotNullParameter($this$commonVolumeLetter, "<this>");
        if (ByteString.indexOf$default($this$commonVolumeLetter.getBytes$okio(), SLASH, 0, 2, (Object) null) != -1 || $this$commonVolumeLetter.getBytes$okio().size() < 2 || $this$commonVolumeLetter.getBytes$okio().getByte(1) != 58) {
            return null;
        }
        char c = (char) $this$commonVolumeLetter.getBytes$okio().getByte(0);
        boolean z = 'a' <= c && c < '{';
        if (!z) {
            boolean z2 = 'A' <= c && c < '[';
            if (!z2) {
                return null;
            }
        }
        return Character.valueOf(c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getIndexOfLastSlash(okio.Path $this$indexOfLastSlash) {
        int lastSlash = ByteString.lastIndexOf$default($this$indexOfLastSlash.getBytes$okio(), SLASH, 0, 2, (Object) null);
        return lastSlash != -1 ? lastSlash : ByteString.lastIndexOf$default($this$indexOfLastSlash.getBytes$okio(), BACKSLASH, 0, 2, (Object) null);
    }

    @NotNull
    public static final ByteString commonNameBytes(@NotNull okio.Path $this$commonNameBytes) {
        Intrinsics.checkNotNullParameter($this$commonNameBytes, "<this>");
        int lastSlash = getIndexOfLastSlash($this$commonNameBytes);
        if (lastSlash != -1) {
            return ByteString.substring$default($this$commonNameBytes.getBytes$okio(), lastSlash + 1, 0, 2, null);
        }
        return ($this$commonNameBytes.volumeLetter() == null || $this$commonNameBytes.getBytes$okio().size() != 2) ? $this$commonNameBytes.getBytes$okio() : ByteString.EMPTY;
    }

    @NotNull
    public static final String commonName(@NotNull okio.Path $this$commonName) {
        Intrinsics.checkNotNullParameter($this$commonName, "<this>");
        return $this$commonName.nameBytes().utf8();
    }

    @Nullable
    public static final okio.Path commonParent(@NotNull okio.Path $this$commonParent) {
        Intrinsics.checkNotNullParameter($this$commonParent, "<this>");
        if (!Intrinsics.areEqual($this$commonParent.getBytes$okio(), DOT) && !Intrinsics.areEqual($this$commonParent.getBytes$okio(), SLASH) && !Intrinsics.areEqual($this$commonParent.getBytes$okio(), BACKSLASH) && !lastSegmentIsDotDot($this$commonParent)) {
            int lastSlash = getIndexOfLastSlash($this$commonParent);
            if (lastSlash == 2 && $this$commonParent.volumeLetter() != null) {
                if ($this$commonParent.getBytes$okio().size() == 3) {
                    return null;
                }
                return new okio.Path(ByteString.substring$default($this$commonParent.getBytes$okio(), 0, 3, 1, null));
            }
            if (lastSlash == 1 && $this$commonParent.getBytes$okio().startsWith(BACKSLASH)) {
                return null;
            }
            if (lastSlash == -1 && $this$commonParent.volumeLetter() != null) {
                if ($this$commonParent.getBytes$okio().size() == 2) {
                    return null;
                }
                return new okio.Path(ByteString.substring$default($this$commonParent.getBytes$okio(), 0, 2, 1, null));
            }
            if (lastSlash == -1) {
                return new okio.Path(DOT);
            }
            if (lastSlash == 0) {
                return new okio.Path(ByteString.substring$default($this$commonParent.getBytes$okio(), 0, 1, 1, null));
            }
            return new okio.Path(ByteString.substring$default($this$commonParent.getBytes$okio(), 0, lastSlash, 1, null));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lastSegmentIsDotDot(okio.Path $this$lastSegmentIsDotDot) {
        if ($this$lastSegmentIsDotDot.getBytes$okio().endsWith(DOT_DOT)) {
            return $this$lastSegmentIsDotDot.getBytes$okio().size() == 2 || $this$lastSegmentIsDotDot.getBytes$okio().rangeEquals($this$lastSegmentIsDotDot.getBytes$okio().size() - 3, SLASH, 0, 1) || $this$lastSegmentIsDotDot.getBytes$okio().rangeEquals($this$lastSegmentIsDotDot.getBytes$okio().size() - 3, BACKSLASH, 0, 1);
        }
        return false;
    }

    public static final boolean commonIsRoot(@NotNull okio.Path $this$commonIsRoot) {
        Intrinsics.checkNotNullParameter($this$commonIsRoot, "<this>");
        return rootLength($this$commonIsRoot) == $this$commonIsRoot.getBytes$okio().size();
    }

    @NotNull
    public static final okio.Path commonResolve(@NotNull okio.Path $this$commonResolve, @NotNull String child, boolean normalize) {
        Intrinsics.checkNotNullParameter($this$commonResolve, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        Buffer child$iv = new Buffer().writeUtf8(child);
        return commonResolve($this$commonResolve, toPath(child$iv, false), normalize);
    }

    @NotNull
    public static final okio.Path commonResolve(@NotNull okio.Path $this$commonResolve, @NotNull ByteString child, boolean normalize) {
        Intrinsics.checkNotNullParameter($this$commonResolve, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        Buffer child$iv = new Buffer().write(child);
        return commonResolve($this$commonResolve, toPath(child$iv, false), normalize);
    }

    @NotNull
    public static final okio.Path commonResolve(@NotNull okio.Path $this$commonResolve, @NotNull Buffer child, boolean normalize) {
        Intrinsics.checkNotNullParameter($this$commonResolve, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        return commonResolve($this$commonResolve, toPath(child, false), normalize);
    }

    @NotNull
    public static final okio.Path commonResolve(@NotNull okio.Path $this$commonResolve, @NotNull okio.Path child, boolean normalize) {
        Intrinsics.checkNotNullParameter($this$commonResolve, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.isAbsolute() || child.volumeLetter() != null) {
            return child;
        }
        ByteString slash = getSlash($this$commonResolve);
        if (slash == null) {
            slash = getSlash(child);
            if (slash == null) {
                slash = toSlash(okio.Path.DIRECTORY_SEPARATOR);
            }
        }
        ByteString slash2 = slash;
        Buffer buffer = new Buffer();
        buffer.write($this$commonResolve.getBytes$okio());
        if (buffer.size() > 0) {
            buffer.write(slash2);
        }
        buffer.write(child.getBytes$okio());
        return toPath(buffer, normalize);
    }

    @NotNull
    public static final okio.Path commonRelativeTo(@NotNull okio.Path $this$commonRelativeTo, @NotNull okio.Path other) {
        Intrinsics.checkNotNullParameter($this$commonRelativeTo, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual($this$commonRelativeTo.getRoot(), other.getRoot())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + $this$commonRelativeTo + " and " + other).toString());
        }
        List<ByteString> segmentsBytes = $this$commonRelativeTo.getSegmentsBytes();
        List<ByteString> segmentsBytes2 = other.getSegmentsBytes();
        int firstNewSegmentIndex = 0;
        int minSegmentsSize = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        while (firstNewSegmentIndex < minSegmentsSize && Intrinsics.areEqual(segmentsBytes.get(firstNewSegmentIndex), segmentsBytes2.get(firstNewSegmentIndex))) {
            firstNewSegmentIndex++;
        }
        if (firstNewSegmentIndex != minSegmentsSize || $this$commonRelativeTo.getBytes$okio().size() != other.getBytes$okio().size()) {
            if (!(segmentsBytes2.subList(firstNewSegmentIndex, segmentsBytes2.size()).indexOf(DOT_DOT) == -1)) {
                throw new IllegalArgumentException(("Impossible relative path to resolve: " + $this$commonRelativeTo + " and " + other).toString());
            }
            Buffer buffer = new Buffer();
            ByteString slash = getSlash(other);
            if (slash == null) {
                slash = getSlash($this$commonRelativeTo);
                if (slash == null) {
                    slash = toSlash(okio.Path.DIRECTORY_SEPARATOR);
                }
            }
            ByteString slash2 = slash;
            int size = segmentsBytes2.size();
            for (int i = firstNewSegmentIndex; i < size; i++) {
                buffer.write(DOT_DOT);
                buffer.write(slash2);
            }
            int size2 = segmentsBytes.size();
            for (int i2 = firstNewSegmentIndex; i2 < size2; i2++) {
                buffer.write(segmentsBytes.get(i2));
                buffer.write(slash2);
            }
            return toPath(buffer, false);
        }
        return okio.Path.Companion.get$default(okio.Path.INSTANCE, ".", false, 1, (Object) null);
    }

    @NotNull
    public static final okio.Path commonNormalized(@NotNull okio.Path $this$commonNormalized) {
        Intrinsics.checkNotNullParameter($this$commonNormalized, "<this>");
        return okio.Path.INSTANCE.get($this$commonNormalized.toString(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteString getSlash(okio.Path $this$slash) {
        if (ByteString.indexOf$default($this$slash.getBytes$okio(), SLASH, 0, 2, (Object) null) != -1) {
            return SLASH;
        }
        if (ByteString.indexOf$default($this$slash.getBytes$okio(), BACKSLASH, 0, 2, (Object) null) != -1) {
            return BACKSLASH;
        }
        return null;
    }

    public static final int commonCompareTo(@NotNull okio.Path $this$commonCompareTo, @NotNull okio.Path other) {
        Intrinsics.checkNotNullParameter($this$commonCompareTo, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return $this$commonCompareTo.getBytes$okio().compareTo(other.getBytes$okio());
    }

    public static final boolean commonEquals(@NotNull okio.Path $this$commonEquals, @Nullable Object other) {
        Intrinsics.checkNotNullParameter($this$commonEquals, "<this>");
        return (other instanceof okio.Path) && Intrinsics.areEqual(((okio.Path) other).getBytes$okio(), $this$commonEquals.getBytes$okio());
    }

    public static final int commonHashCode(@NotNull okio.Path $this$commonHashCode) {
        Intrinsics.checkNotNullParameter($this$commonHashCode, "<this>");
        return $this$commonHashCode.getBytes$okio().hashCode();
    }

    @NotNull
    public static final String commonToString(@NotNull okio.Path $this$commonToString) {
        Intrinsics.checkNotNullParameter($this$commonToString, "<this>");
        return $this$commonToString.getBytes$okio().utf8();
    }

    @NotNull
    public static final okio.Path commonToPath(@NotNull String $this$commonToPath, boolean normalize) {
        Intrinsics.checkNotNullParameter($this$commonToPath, "<this>");
        return toPath(new Buffer().writeUtf8($this$commonToPath), normalize);
    }

    @NotNull
    public static final okio.Path toPath(@NotNull Buffer $this$toPath, boolean normalize) throws EOFException {
        ByteString part;
        Intrinsics.checkNotNullParameter($this$toPath, "<this>");
        ByteString slash = null;
        Buffer result = new Buffer();
        int leadingSlashCount = 0;
        while (true) {
            if (!$this$toPath.rangeEquals(0L, SLASH) && !$this$toPath.rangeEquals(0L, BACKSLASH)) {
                break;
            }
            byte b = $this$toPath.readByte();
            ByteString slash2 = slash;
            if (slash2 == null) {
                slash2 = toSlash(b);
            }
            slash = slash2;
            leadingSlashCount++;
        }
        boolean windowsUncPath = leadingSlashCount >= 2 && Intrinsics.areEqual(slash, BACKSLASH);
        if (windowsUncPath) {
            ByteString byteString = slash;
            Intrinsics.checkNotNull(byteString);
            result.write(byteString);
            result.write(slash);
        } else if (leadingSlashCount > 0) {
            ByteString byteString2 = slash;
            Intrinsics.checkNotNull(byteString2);
            result.write(byteString2);
        } else {
            long limit = $this$toPath.indexOfElement(ANY_SLASH);
            ByteString slash3 = slash;
            if (slash3 == null) {
                slash3 = limit == -1 ? toSlash(okio.Path.DIRECTORY_SEPARATOR) : toSlash($this$toPath.getByte(limit));
            }
            slash = slash3;
            if (startsWithVolumeLetterAndColon($this$toPath, slash)) {
                if (limit == 2) {
                    result.write($this$toPath, 3L);
                } else {
                    result.write($this$toPath, 2L);
                }
            }
        }
        boolean absolute = result.size() > 0;
        List canonicalParts = new ArrayList();
        while (!$this$toPath.exhausted()) {
            long limit2 = $this$toPath.indexOfElement(ANY_SLASH);
            if (limit2 == -1) {
                part = $this$toPath.readByteString();
            } else {
                part = $this$toPath.readByteString(limit2);
                $this$toPath.readByte();
            }
            if (Intrinsics.areEqual(part, DOT_DOT)) {
                if (!absolute || !canonicalParts.isEmpty()) {
                    if (!normalize || (!absolute && (canonicalParts.isEmpty() || Intrinsics.areEqual(CollectionsKt.last(canonicalParts), DOT_DOT)))) {
                        canonicalParts.add(part);
                    } else if (!windowsUncPath || canonicalParts.size() != 1) {
                        CollectionsKt.removeLastOrNull(canonicalParts);
                    }
                }
            } else if (!Intrinsics.areEqual(part, DOT) && !Intrinsics.areEqual(part, ByteString.EMPTY)) {
                canonicalParts.add(part);
            }
        }
        int size = canonicalParts.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                result.write(slash);
            }
            result.write((ByteString) canonicalParts.get(i));
        }
        if (result.size() == 0) {
            result.write(DOT);
        }
        return new okio.Path(result.readByteString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteString toSlash(String $this$toSlash) {
        if (Intrinsics.areEqual($this$toSlash, "/")) {
            return SLASH;
        }
        if (Intrinsics.areEqual($this$toSlash, "\\")) {
            return BACKSLASH;
        }
        throw new IllegalArgumentException("not a directory separator: " + $this$toSlash);
    }

    private static final ByteString toSlash(byte $this$toSlash) {
        switch ($this$toSlash) {
            case 47:
                return SLASH;
            case 92:
                return BACKSLASH;
            default:
                throw new IllegalArgumentException("not a directory separator: " + ((int) $this$toSlash));
        }
    }

    private static final boolean startsWithVolumeLetterAndColon(Buffer $this$startsWithVolumeLetterAndColon, ByteString slash) {
        if (!Intrinsics.areEqual(slash, BACKSLASH) || $this$startsWithVolumeLetterAndColon.size() < 2 || $this$startsWithVolumeLetterAndColon.getByte(1L) != 58) {
            return false;
        }
        char b = (char) $this$startsWithVolumeLetterAndColon.getByte(0L);
        boolean z = 'a' <= b && b < '{';
        if (!z) {
            boolean z2 = 'A' <= b && b < '[';
            if (!z2) {
                return false;
            }
        }
        return true;
    }
}
