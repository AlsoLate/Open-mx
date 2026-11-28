package okio.internal;

import kotlin.Metadata;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: ZipFiles.kt */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/okio-jvm-3.6.0.jar:okio/internal/EocdRecord.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lokio/internal/EocdRecord;", HttpUrl.FRAGMENT_ENCODE_SET, "entryCount", HttpUrl.FRAGMENT_ENCODE_SET, "centralDirectoryOffset", "commentByteCount", HttpUrl.FRAGMENT_ENCODE_SET, "(JJI)V", "getCentralDirectoryOffset", "()J", "getCommentByteCount", "()I", "getEntryCount", "okio"})
final class EocdRecord {
    private final long entryCount;
    private final long centralDirectoryOffset;
    private final int commentByteCount;

    public EocdRecord(long entryCount, long centralDirectoryOffset, int commentByteCount) {
        this.entryCount = entryCount;
        this.centralDirectoryOffset = centralDirectoryOffset;
        this.commentByteCount = commentByteCount;
    }

    public final long getEntryCount() {
        return this.entryCount;
    }

    public final long getCentralDirectoryOffset() {
        return this.centralDirectoryOffset;
    }

    public final int getCommentByteCount() {
        return this.commentByteCount;
    }
}
