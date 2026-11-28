package okio.internal;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import okhttp3.HttpUrl;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.Okio;
import okio.Path;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/okio-jvm-3.6.0.jar:okio/internal/-FileSystem.class */
@Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0000\u001a\u001c\u0010\u0010\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\nH\u0000\u001a\u001c\u0010\u0013\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\nH\u0000\u001a\u0014\u0010\u0016\u001a\u00020\n*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000\u001a\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000\u001a\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u0003*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"collectRecursively", HttpUrl.FRAGMENT_ENCODE_SET, "Lkotlin/sequences/SequenceScope;", "Lokio/Path;", "fileSystem", "Lokio/FileSystem;", "stack", "Lkotlin/collections/ArrayDeque;", "path", "followSymlinks", HttpUrl.FRAGMENT_ENCODE_SET, "postorder", "(Lkotlin/sequences/SequenceScope;Lokio/FileSystem;Lkotlin/collections/ArrayDeque;Lokio/Path;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commonCopy", "source", "target", "commonCreateDirectories", "dir", "mustCreate", "commonDeleteRecursively", "fileOrDirectory", "mustExist", "commonExists", "commonListRecursively", "Lkotlin/sequences/Sequence;", "commonMetadata", "Lokio/FileMetadata;", "symlinkTarget", "okio"})
@JvmName(name = "-FileSystem")
@SourceDebugExtension({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,155:1\n52#2,5:156\n52#2,21:161\n60#2,10:182\n57#2,2:192\n71#2,2:194\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n*L\n65#1:156,5\n66#1:161,21\n65#1:182,10\n65#1:192,2\n65#1:194,2\n*E\n"})
public final class FileSystem {

    /* JADX INFO: renamed from: okio.internal.-FileSystem$collectRecursively$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileSystem.kt */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/okio-jvm-3.6.0.jar:okio/internal/-FileSystem$collectRecursively$1.class */
    @Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    @DebugMetadata(f = "FileSystem.kt", l = {116, 135, 145}, i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1"}, n = {"$this$collectRecursively", "fileSystem", "stack", "path", "followSymlinks", "postorder", "$this$collectRecursively", "fileSystem", "stack", "path", "followSymlinks", "postorder"}, m = "collectRecursively", c = "okio.internal.-FileSystem")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return FileSystem.collectRecursively(null, null, null, null, false, false, (Continuation) this);
        }
    }

    @NotNull
    public static final FileMetadata commonMetadata(@NotNull okio.FileSystem $this$commonMetadata, @NotNull Path path) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonMetadata, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        FileMetadata fileMetadataMetadataOrNull = $this$commonMetadata.metadataOrNull(path);
        if (fileMetadataMetadataOrNull == null) {
            throw new FileNotFoundException("no such file: " + path);
        }
        return fileMetadataMetadataOrNull;
    }

    public static final boolean commonExists(@NotNull okio.FileSystem $this$commonExists, @NotNull Path path) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonExists, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        return $this$commonExists.metadataOrNull(path) != null;
    }

    public static final void commonCreateDirectories(@NotNull okio.FileSystem $this$commonCreateDirectories, @NotNull Path dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonCreateDirectories, "<this>");
        Intrinsics.checkNotNullParameter(dir, "dir");
        ArrayDeque<Path> directories = new ArrayDeque();
        Path pathParent = dir;
        while (true) {
            Path path = pathParent;
            if (path == null || $this$commonCreateDirectories.exists(path)) {
                break;
            }
            directories.addFirst(path);
            pathParent = path.parent();
        }
        if (mustCreate && directories.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        for (Path toCreate : directories) {
            $this$commonCreateDirectories.createDirectory(toCreate);
        }
    }

    public static final void commonDeleteRecursively(@NotNull okio.FileSystem $this$commonDeleteRecursively, @NotNull Path fileOrDirectory, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonDeleteRecursively, "<this>");
        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
        Sequence sequence = SequencesKt.sequence(new FileSystem$commonDeleteRecursively$sequence$1($this$commonDeleteRecursively, fileOrDirectory, null));
        Iterator iterator = sequence.iterator();
        while (iterator.hasNext()) {
            Path toDelete = (Path) iterator.next();
            $this$commonDeleteRecursively.delete(toDelete, mustExist && !iterator.hasNext());
        }
    }

    /* JADX INFO: renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileSystem.kt */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/okio-jvm-3.6.0.jar:okio/internal/-FileSystem$commonListRecursively$1.class */
    @Metadata(mv = {1, 9, 0}, k = 3, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", HttpUrl.FRAGMENT_ENCODE_SET, "Lkotlin/sequences/SequenceScope;", "Lokio/Path;"})
    @DebugMetadata(f = "FileSystem.kt", l = {96}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$sequence", "stack"}, m = "invokeSuspend", c = "okio.internal.-FileSystem$commonListRecursively$1")
    static final class C01931 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object> {
        Object L$1;
        Object L$2;
        int label;
        private /* synthetic */ Object L$0;
        final /* synthetic */ Path $dir;
        final /* synthetic */ okio.FileSystem $this_commonListRecursively;
        final /* synthetic */ boolean $followSymlinks;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01931(Path $dir, okio.FileSystem $receiver, boolean $followSymlinks, Continuation<? super C01931> continuation) {
            super(2, continuation);
            this.$dir = $dir;
            this.$this_commonListRecursively = $receiver;
            this.$followSymlinks = $followSymlinks;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> continuation) {
            Continuation<Unit> c01931 = new C01931(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, continuation);
            c01931.L$0 = value;
            return c01931;
        }

        @Nullable
        public final Object invoke(@NotNull SequenceScope<? super Path> sequenceScope, @Nullable Continuation<? super Unit> continuation) {
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object $result) {
            Iterator<Path> it;
            ArrayDeque stack;
            SequenceScope $this$sequence;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$sequence = (SequenceScope) this.L$0;
                    stack = new ArrayDeque();
                    stack.addLast(this.$dir);
                    it = this.$this_commonListRecursively.list(this.$dir).iterator();
                    break;
                case 1:
                    it = (Iterator) this.L$2;
                    stack = (ArrayDeque) this.L$1;
                    $this$sequence = (SequenceScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (it.hasNext()) {
                Path child = it.next();
                this.L$0 = $this$sequence;
                this.L$1 = stack;
                this.L$2 = it;
                this.label = 1;
                if (FileSystem.collectRecursively($this$sequence, this.$this_commonListRecursively, stack, child, this.$followSymlinks, false, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final Sequence<Path> commonListRecursively(@NotNull okio.FileSystem $this$commonListRecursively, @NotNull Path dir, boolean followSymlinks) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonListRecursively, "<this>");
        Intrinsics.checkNotNullParameter(dir, "dir");
        return SequencesKt.sequence(new C01931(dir, $this$commonListRecursively, followSymlinks, null));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:23:0x0100  */
    /* JADX WARN: Code duplicated, block: B:24:0x0104  */
    /* JADX WARN: Code duplicated, block: B:26:0x0108  */
    /* JADX WARN: Code duplicated, block: B:36:0x0147 A[LOOP:0: B:27:0x010e->B:36:0x0147, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0173 A[Catch: all -> 0x0229, TryCatch #0 {all -> 0x0229, blocks: (B:42:0x015f, B:43:0x0169, B:45:0x0173, B:53:0x0198, B:59:0x0215), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0189  */
    /* JADX WARN: Code duplicated, block: B:48:0x018d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0193  */
    /* JADX WARN: Code duplicated, block: B:52:0x0197  */
    /* JADX WARN: Code duplicated, block: B:60:0x021d A[LOOP:1: B:43:0x0169->B:60:0x021d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0238  */
    /* JADX WARN: Code duplicated, block: B:71:0x0269  */
    /* JADX WARN: Code duplicated, block: B:76:0x0278  */
    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    /* JADX WARN: Code duplicated, block: B:83:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d6 A[SYNTHETIC] */
    @Nullable
    public static final Object collectRecursively(@NotNull SequenceScope<? super Path> sequenceScope, @NotNull okio.FileSystem fileSystem, @NotNull ArrayDeque<Path> arrayDeque, @NotNull Path path, boolean followSymlinks, boolean postorder, @NotNull Continuation<? super Unit> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        Iterator<Path> it;
        Path child;
        SequenceScope<? super Path> sequenceScope2;
        okio.FileSystem fileSystem2;
        ArrayDeque<Path> arrayDeque2;
        boolean z;
        boolean z2;
        List<Path> listListOrNull;
        List<Path> list;
        boolean z3;
        Path symlinkPath;
        int symlinkCount;
        Path pathSymlinkTarget;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!postorder) {
                        anonymousClass1.L$0 = sequenceScope;
                        anonymousClass1.L$1 = fileSystem;
                        anonymousClass1.L$2 = arrayDeque;
                        anonymousClass1.L$3 = path;
                        anonymousClass1.Z$0 = followSymlinks;
                        anonymousClass1.Z$1 = postorder;
                        anonymousClass1.label = 1;
                        if (sequenceScope.yield(path, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    listListOrNull = fileSystem.listOrNull(path);
                    if (listListOrNull == null) {
                        listListOrNull = CollectionsKt.emptyList();
                    }
                    list = listListOrNull;
                    if (list.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        symlinkPath = path;
                        symlinkCount = 0;
                        while (true) {
                            if (!followSymlinks && arrayDeque.contains(symlinkPath)) {
                                throw new IOException("symlink cycle at " + path);
                            }
                            pathSymlinkTarget = symlinkTarget(fileSystem, symlinkPath);
                            if (pathSymlinkTarget != null) {
                                symlinkPath = pathSymlinkTarget;
                                symlinkCount++;
                            } else if (!followSymlinks || symlinkCount == 0) {
                                arrayDeque.addLast(symlinkPath);
                                it = list.iterator();
                                while (it.hasNext()) {
                                    child = it.next();
                                    sequenceScope2 = sequenceScope;
                                    fileSystem2 = fileSystem;
                                    arrayDeque2 = arrayDeque;
                                    if (followSymlinks) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (postorder) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    anonymousClass1.L$0 = sequenceScope;
                                    anonymousClass1.L$1 = fileSystem;
                                    anonymousClass1.L$2 = arrayDeque;
                                    anonymousClass1.L$3 = path;
                                    anonymousClass1.L$4 = it;
                                    anonymousClass1.Z$0 = followSymlinks;
                                    anonymousClass1.Z$1 = postorder;
                                    anonymousClass1.label = 2;
                                    if (collectRecursively(sequenceScope2, fileSystem2, arrayDeque2, child, z, z2, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    break;
                                }
                                arrayDeque.removeLast();
                            }
                        }
                    }
                    if (!postorder) {
                        return Unit.INSTANCE;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 3;
                    if (sequenceScope.yield(path, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    postorder = anonymousClass1.Z$1;
                    followSymlinks = anonymousClass1.Z$0;
                    path = (Path) anonymousClass1.L$3;
                    arrayDeque = (ArrayDeque) anonymousClass1.L$2;
                    fileSystem = (okio.FileSystem) anonymousClass1.L$1;
                    sequenceScope = (SequenceScope) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    listListOrNull = fileSystem.listOrNull(path);
                    if (listListOrNull == null) {
                        listListOrNull = CollectionsKt.emptyList();
                    }
                    list = listListOrNull;
                    if (list.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        symlinkPath = path;
                        symlinkCount = 0;
                        while (true) {
                            if (!followSymlinks) {
                            }
                            pathSymlinkTarget = symlinkTarget(fileSystem, symlinkPath);
                            if (pathSymlinkTarget != null) {
                                if (!followSymlinks) {
                                }
                                arrayDeque.addLast(symlinkPath);
                                it = list.iterator();
                                while (it.hasNext()) {
                                    child = it.next();
                                    sequenceScope2 = sequenceScope;
                                    fileSystem2 = fileSystem;
                                    arrayDeque2 = arrayDeque;
                                    if (followSymlinks) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (postorder) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    anonymousClass1.L$0 = sequenceScope;
                                    anonymousClass1.L$1 = fileSystem;
                                    anonymousClass1.L$2 = arrayDeque;
                                    anonymousClass1.L$3 = path;
                                    anonymousClass1.L$4 = it;
                                    anonymousClass1.Z$0 = followSymlinks;
                                    anonymousClass1.Z$1 = postorder;
                                    anonymousClass1.label = 2;
                                    if (collectRecursively(sequenceScope2, fileSystem2, arrayDeque2, child, z, z2, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    break;
                                }
                                arrayDeque.removeLast();
                            } else {
                                symlinkPath = pathSymlinkTarget;
                                symlinkCount++;
                            }
                            break;
                        }
                    }
                    if (!postorder) {
                        return Unit.INSTANCE;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 3;
                    if (sequenceScope.yield(path, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    postorder = anonymousClass1.Z$1;
                    followSymlinks = anonymousClass1.Z$0;
                    it = (Iterator) anonymousClass1.L$4;
                    path = (Path) anonymousClass1.L$3;
                    arrayDeque = (ArrayDeque) anonymousClass1.L$2;
                    fileSystem = (okio.FileSystem) anonymousClass1.L$1;
                    sequenceScope = (SequenceScope) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    while (it.hasNext()) {
                        child = it.next();
                        sequenceScope2 = sequenceScope;
                        fileSystem2 = fileSystem;
                        arrayDeque2 = arrayDeque;
                        if (followSymlinks) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (postorder) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        anonymousClass1.L$0 = sequenceScope;
                        anonymousClass1.L$1 = fileSystem;
                        anonymousClass1.L$2 = arrayDeque;
                        anonymousClass1.L$3 = path;
                        anonymousClass1.L$4 = it;
                        anonymousClass1.Z$0 = followSymlinks;
                        anonymousClass1.Z$1 = postorder;
                        anonymousClass1.label = 2;
                        if (collectRecursively(sequenceScope2, fileSystem2, arrayDeque2, child, z, z2, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    }
                    arrayDeque.removeLast();
                    if (!postorder) {
                        return Unit.INSTANCE;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 3;
                    if (sequenceScope.yield(path, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            arrayDeque.removeLast();
            throw th;
        }
    }

    @Nullable
    public static final Path symlinkTarget(@NotNull okio.FileSystem $this$symlinkTarget, @NotNull Path path) throws IOException {
        Intrinsics.checkNotNullParameter($this$symlinkTarget, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        Path target = $this$symlinkTarget.metadata(path).getSymlinkTarget();
        if (target == null) {
            return null;
        }
        Path pathParent = path.parent();
        Intrinsics.checkNotNull(pathParent);
        return pathParent.resolve(target);
    }

    public static final void commonCopy(@NotNull okio.FileSystem $this$commonCopy, @NotNull Path source, @NotNull Path target) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonCopy, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Closeable $this$use$iv = $this$commonCopy.source(source);
        Object result$iv = null;
        Throwable thrown$iv = null;
        try {
            Source bytesIn = (Source) $this$use$iv;
            Closeable $this$use$iv2 = Okio.buffer($this$commonCopy.sink(target));
            Object result$iv2 = null;
            Throwable thrown$iv2 = null;
            try {
                BufferedSink bytesOut = (BufferedSink) $this$use$iv2;
                result$iv2 = Long.valueOf(bytesOut.writeAll(bytesIn));
                if ($this$use$iv2 != null) {
                    try {
                        $this$use$iv2.close();
                    } catch (Throwable t$iv) {
                        thrown$iv2 = t$iv;
                    }
                }
            } catch (Throwable th) {
                if ($this$use$iv2 != null) {
                    try {
                        $this$use$iv2.close();
                    } catch (Throwable th2) {
                    }
                }
                throw th;
            }
            Throwable th3 = thrown$iv2;
            if (th3 != null) {
                throw th3;
            }
            Object obj = result$iv2;
            Intrinsics.checkNotNull(obj);
            result$iv = Long.valueOf(((Number) obj).longValue());
            if ($this$use$iv != null) {
                try {
                    $this$use$iv.close();
                } catch (Throwable t$iv2) {
                    thrown$iv = t$iv2;
                }
            }
            Throwable th4 = thrown$iv;
            if (th4 != null) {
                throw th4;
            }
            Intrinsics.checkNotNull(result$iv);
        } catch (Throwable t$iv3) {
            thrown$iv = t$iv3;
            if ($this$use$iv != null) {
                try {
                    $this$use$iv.close();
                } catch (Throwable t$iv4) {
                    if (thrown$iv == null) {
                        thrown$iv = t$iv4;
                    } else {
                        ExceptionsKt.addSuppressed(thrown$iv, t$iv4);
                    }
                }
            }
        }
    }
}
