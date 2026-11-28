package org.bytedeco.javacpp;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.HttpUrl;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Pointer.class */
@Properties(inherit = {javacpp.class})
public class Pointer implements AutoCloseable {
    private static final Logger logger = Logger.create(Pointer.class);
    private static final ReferenceQueue<Pointer> referenceQueue;
    static final Thread deallocatorThread;
    static final long maxBytes;
    static final long maxPhysicalBytes;
    static final int maxRetries;
    protected long address;
    protected long position;
    protected long limit;
    protected long capacity;
    private Deallocator deallocator;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Pointer$Deallocator.class */
    protected interface Deallocator {
        void deallocate();
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Pointer$ReferenceCounter.class */
    protected interface ReferenceCounter {
        void retain();

        boolean release();

        int count();
    }

    private native void allocate(Buffer buffer);

    @Name({"JavaCPP_trimMemory"})
    private static native boolean trimMemory();

    @Name({"JavaCPP_physicalBytes"})
    public static native long physicalBytes();

    @Name({"JavaCPP_physicalBytes"})
    public static native long physicalBytesInaccurate(long j);

    @Name({"JavaCPP_totalPhysicalBytes"})
    public static native long totalPhysicalBytes();

    @Name({"JavaCPP_availablePhysicalBytes"})
    public static native long availablePhysicalBytes();

    @Name({"JavaCPP_getDirectBufferAddress"})
    protected static native long getDirectBufferAddress(@Raw(withEnv = true) Buffer buffer);

    private native ByteBuffer asDirectBuffer();

    public static native Pointer malloc(long j);

    public static native Pointer calloc(long j, long j2);

    public static native Pointer realloc(Pointer pointer, long j);

    public static native void free(Pointer pointer);

    public static native Pointer memchr(Pointer pointer, int i, long j);

    public static native int memcmp(Pointer pointer, Pointer pointer2, long j);

    public static native Pointer memcpy(Pointer pointer, Pointer pointer2, long j);

    public static native Pointer memmove(Pointer pointer, Pointer pointer2, long j);

    public static native Pointer memset(Pointer pointer, int i, long j);

    public Pointer() {
        this.address = 0L;
        this.position = 0L;
        this.limit = 0L;
        this.capacity = 0L;
        this.deallocator = null;
    }

    public Pointer(Pointer p) {
        this.address = 0L;
        this.position = 0L;
        this.limit = 0L;
        this.capacity = 0L;
        this.deallocator = null;
        if (p != null) {
            this.address = p.address;
            this.position = p.position;
            this.limit = p.limit;
            this.capacity = p.capacity;
            if (p.deallocator != null) {
                this.deallocator = new ProxyDeallocator(this, p);
            }
        }
    }

    public Pointer(Buffer b) {
        this.address = 0L;
        this.position = 0L;
        this.limit = 0L;
        this.capacity = 0L;
        this.deallocator = null;
        if (b != null) {
            allocate(b);
        }
        if (!isNull()) {
            this.address -= (long) (b.position() * sizeof());
            this.position = b.position();
            this.limit = b.limit();
            this.capacity = b.capacity();
            this.deallocator = new ProxyDeallocator(this, b);
        }
    }

    void init(long allocatedAddress, long allocatedCapacity, long ownerAddress, long deallocatorAddress) {
        this.address = allocatedAddress;
        this.position = 0L;
        this.limit = allocatedCapacity;
        this.capacity = allocatedCapacity;
        if (ownerAddress != 0 && deallocatorAddress != 0) {
            deallocator(new NativeDeallocator(this, ownerAddress, deallocatorAddress));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <P extends Pointer> P offsetAddress(long i) {
        this.address += i * ((long) sizeof());
        this.limit = Math.max(0L, this.limit - i);
        this.capacity = Math.max(0L, this.capacity - i);
        return this;
    }

    protected static <P extends Pointer> P withDeallocator(P p) {
        return (P) p.deallocator(new CustomDeallocator(p));
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Pointer$CustomDeallocator.class */
    protected static class CustomDeallocator extends DeallocatorReference {
        Pointer pointer;
        Method method;

        public CustomDeallocator(Pointer p) {
            super(p, null);
            this.pointer = null;
            this.method = null;
            this.deallocator = this;
            Class<?> cls = p.getClass();
            for (Method m : cls.getDeclaredMethods()) {
                Class<?>[] parameterTypes = m.getParameterTypes();
                if (Modifier.isStatic(m.getModifiers()) && m.getReturnType().equals(Void.TYPE) && m.getName().equals("deallocate") && parameterTypes.length == 1 && Pointer.class.isAssignableFrom(parameterTypes[0])) {
                    m.setAccessible(true);
                    this.method = m;
                    break;
                }
            }
            if (this.method == null) {
                throw new RuntimeException(new NoSuchMethodException("static void " + cls.getCanonicalName() + ".deallocate(" + Pointer.class.getCanonicalName() + ")"));
            }
            try {
                Constructor<?> constructor = cls.getConstructor(Pointer.class);
                constructor.setAccessible(true);
                this.pointer = (Pointer) constructor.newInstance(p);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
            try {
                this.method.invoke(null, this.pointer);
                this.pointer.setNull();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public String toString() {
            return getClass().getName() + "[pointer=" + this.pointer + ",method=" + this.method + "]";
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Pointer$NativeDeallocator.class */
    protected static class NativeDeallocator extends DeallocatorReference {
        private long ownerAddress;
        private long deallocatorAddress;

        private native void deallocate(long j, long j2);

        NativeDeallocator(Pointer p, long ownerAddress, long deallocatorAddress) {
            super(p, null);
            this.deallocator = this;
            this.ownerAddress = ownerAddress;
            this.deallocatorAddress = deallocatorAddress;
        }

        public long ownerAddress() {
            return this.ownerAddress;
        }

        public long deallocatorAddress() {
            return this.deallocatorAddress;
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
            if (this.ownerAddress != 0 && this.deallocatorAddress != 0) {
                deallocate(this.ownerAddress, this.deallocatorAddress);
                this.deallocatorAddress = 0L;
                this.ownerAddress = 0L;
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public String toString() {
            return getClass().getName() + "[ownerAddress=0x" + Long.toHexString(this.ownerAddress) + ",deallocatorAddress=0x" + Long.toHexString(this.deallocatorAddress) + "]";
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Pointer$ProxyDeallocator.class */
    static class ProxyDeallocator extends DeallocatorReference {
        Buffer buffer;
        Pointer pointer;

        public ProxyDeallocator(Pointer p, Buffer b) {
            super(p, null);
            this.deallocator = this;
            this.buffer = b;
        }

        public ProxyDeallocator(Pointer p, Pointer p2) {
            super(p, null);
            this.deallocator = this;
            this.pointer = p2;
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
            this.buffer = null;
            if (this.pointer != null) {
                this.pointer.deallocate();
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public void retain() {
            if (this.pointer != null) {
                this.pointer.retainReference();
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public boolean release() {
            if (this.pointer != null) {
                return this.pointer.releaseReference();
            }
            return false;
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public int count() {
            if (this.pointer != null) {
                return this.pointer.referenceCount();
            }
            return -1;
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public String toString() {
            return getClass().getName() + "[buffer=" + this.buffer + ",pointer=" + this.pointer + "]";
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Pointer$DeallocatorReference.class */
    static class DeallocatorReference extends PhantomReference<Pointer> implements Deallocator, ReferenceCounter {
        volatile DeallocatorReference prev;
        volatile DeallocatorReference next;
        Deallocator deallocator;
        long bytes;
        AtomicInteger count;
        static volatile DeallocatorReference head = null;
        static volatile long totalBytes = 0;
        static volatile long totalCount = 0;

        DeallocatorReference(Pointer p, Deallocator deallocator) {
            super(p, Pointer.referenceQueue);
            this.prev = this;
            this.next = this;
            this.deallocator = deallocator;
            this.bytes = (p.capacity == 0 || Pointer.referenceQueue == null) ? 0L : p.capacity * ((long) p.sizeof());
            this.count = new AtomicInteger(0);
        }

        final void add() {
            synchronized (DeallocatorReference.class) {
                if (head == null) {
                    head = this;
                    this.next = null;
                    this.prev = null;
                } else {
                    this.prev = null;
                    this.next = head;
                    DeallocatorReference deallocatorReference = this.next;
                    head = this;
                    deallocatorReference.prev = this;
                }
                totalBytes += this.bytes;
                totalCount++;
            }
        }

        final void remove() {
            if (this.prev == this && this.next == this) {
                return;
            }
            synchronized (DeallocatorReference.class) {
                if (this.prev == null) {
                    head = this.next;
                } else {
                    this.prev.next = this.next;
                }
                if (this.next != null) {
                    this.next.prev = this.prev;
                }
                this.next = this;
                this.prev = this;
                totalBytes -= this.bytes;
                totalCount--;
            }
        }

        @Override // java.lang.ref.Reference
        public void clear() {
            super.clear();
            if (this.deallocator != null) {
                if (Pointer.logger.isDebugEnabled()) {
                    Pointer.logger.debug("Collecting " + this);
                }
                deallocate();
            }
        }

        public void deallocate() {
            if (this.deallocator != null) {
                this.deallocator.deallocate();
                this.deallocator = null;
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public void retain() {
            if (this.deallocator != null) {
                this.count.incrementAndGet();
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public boolean release() {
            if (this.deallocator != null && this.count.decrementAndGet() <= 0) {
                if (Pointer.logger.isDebugEnabled()) {
                    Pointer.logger.debug("Releasing " + this);
                }
                deallocate();
                return true;
            }
            return false;
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public int count() {
            if (this.deallocator != null) {
                return this.count.get();
            }
            return -1;
        }

        public String toString() {
            return getClass().getName() + "[deallocator=" + this.deallocator + ",count=" + this.count + "]";
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/Pointer$DeallocatorThread.class */
    static class DeallocatorThread extends Thread {
        DeallocatorThread() {
            super("JavaCPP Deallocator");
            setPriority(10);
            setDaemon(true);
            setContextClassLoader(null);
            start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    DeallocatorReference r = (DeallocatorReference) Pointer.referenceQueue.remove();
                    r.clear();
                    r.remove();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    static {
        String s = System.getProperty("org.bytedeco.javacpp.noPointerGC", System.getProperty("org.bytedeco.javacpp.nopointergc", "false").toLowerCase()).toLowerCase();
        if (s.equals("true") || s.equals("t") || s.equals(HttpUrl.FRAGMENT_ENCODE_SET)) {
            referenceQueue = null;
            deallocatorThread = null;
        } else {
            referenceQueue = new ReferenceQueue<>();
            deallocatorThread = new DeallocatorThread();
        }
        long maxMemory = Runtime.getRuntime().maxMemory();
        long m = maxMemory;
        String s2 = System.getProperty("org.bytedeco.javacpp.maxBytes", System.getProperty("org.bytedeco.javacpp.maxbytes"));
        if (s2 != null && s2.length() > 0) {
            try {
                m = parseBytes(s2, maxMemory);
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            }
        }
        maxBytes = m;
        long m2 = maxBytes > 0 ? maxBytes + (3 * maxMemory) : 0L;
        String s3 = System.getProperty("org.bytedeco.javacpp.maxPhysicalBytes", System.getProperty("org.bytedeco.javacpp.maxphysicalbytes"));
        if (s3 != null && s3.length() > 0) {
            try {
                m2 = parseBytes(s3, maxMemory);
            } catch (NumberFormatException e2) {
                throw new RuntimeException(e2);
            }
        }
        maxPhysicalBytes = m2;
        int n = 10;
        String s4 = System.getProperty("org.bytedeco.javacpp.maxRetries", System.getProperty("org.bytedeco.javacpp.maxretries"));
        if (s4 != null && s4.length() > 0) {
            try {
                n = Integer.parseInt(s4);
            } catch (NumberFormatException e3) {
                throw new RuntimeException(e3);
            }
        }
        maxRetries = n;
        try {
            Loader.load();
        } catch (Throwable t) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load Pointer: " + t);
            }
        }
        String mx = System.getProperty("org.bytedeco.javacpp.mxbean", "false").toLowerCase();
        if (mx.equals("true") || mx.equals("t") || mx.equals(HttpUrl.FRAGMENT_ENCODE_SET)) {
            try {
                Method method = Class.forName("org.bytedeco.javacpp.tools.PointerBufferPoolMXBean").getDeclaredMethod("register", new Class[0]);
                method.invoke(null, new Object[0]);
            } catch (ReflectiveOperationException e4) {
                logger.warn("Could not register PointerBufferPoolMXBean: " + e4);
            }
        }
    }

    public static String formatBytes(long bytes) {
        if (bytes < 102400) {
            return bytes + HttpUrl.FRAGMENT_ENCODE_SET;
        }
        long bytes2 = bytes / 1024;
        if (bytes2 < 102400) {
            return bytes2 + "K";
        }
        long bytes3 = bytes2 / 1024;
        if (bytes3 < 102400) {
            return bytes3 + "M";
        }
        long bytes4 = bytes3 / 1024;
        if (bytes4 < 102400) {
            return bytes4 + "G";
        }
        return (bytes4 / 1024) + "T";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long parseBytes(String string, long relativeMultiple) throws NumberFormatException {
        int i = 0;
        while (i < string.length() && Character.isDigit(string.charAt(i))) {
            i++;
        }
        long size = Long.parseLong(string.substring(0, i));
        switch (string.substring(i).trim().toLowerCase()) {
            case "%":
                size = (size * relativeMultiple) / 100;
                return size;
            case "t":
            case "tb":
                size *= 1024;
                size *= 1024;
                size *= 1024;
                size *= 1024;
                return size;
            case "g":
            case "gb":
                size *= 1024;
                size *= 1024;
                size *= 1024;
                return size;
            case "m":
            case "mb":
                size *= 1024;
                size *= 1024;
                return size;
            case "k":
            case "kb":
                size *= 1024;
                return size;
            case "":
                return size;
            default:
                throw new NumberFormatException("Cannot parse into bytes: " + string);
        }
    }

    public static void interruptDeallocatorThread() {
        if (deallocatorThread != null) {
            deallocatorThread.interrupt();
        }
    }

    public static void deallocateReferences() {
        DeallocatorReference r;
        while (referenceQueue != null && (r = (DeallocatorReference) referenceQueue.poll()) != null) {
            r.clear();
            r.remove();
        }
    }

    public static long maxBytes() {
        return maxBytes;
    }

    public static long totalBytes() {
        return DeallocatorReference.totalBytes;
    }

    public static long totalCount() {
        return DeallocatorReference.totalCount;
    }

    public static long maxPhysicalBytes() {
        return maxPhysicalBytes;
    }

    public static boolean isNull(Pointer p) {
        return p == null || p.address == 0;
    }

    public boolean isNull() {
        return this.address == 0;
    }

    public void setNull() {
        this.address = 0L;
    }

    public long address() {
        return this.address;
    }

    public long position() {
        return this.position;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P position(long position) {
        this.position = position;
        return this;
    }

    public long limit() {
        return this.limit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P limit(long limit) {
        this.limit = limit;
        return this;
    }

    public long capacity() {
        return this.capacity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P capacity(long capacity) {
        this.limit = capacity;
        this.capacity = capacity;
        return this;
    }

    protected Deallocator deallocator() {
        return this.deallocator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <P extends Pointer> P deallocator(Deallocator deallocator) {
        if (this.deallocator != null) {
            if (logger.isDebugEnabled()) {
                logger.debug("Predeallocating " + this);
            }
            this.deallocator.deallocate();
            this.deallocator = null;
        }
        if (deallocator != null && !deallocator.equals(null)) {
            DeallocatorReference r = deallocator instanceof DeallocatorReference ? (DeallocatorReference) deallocator : new DeallocatorReference(this, deallocator);
            this.deallocator = r;
            if (referenceQueue != null) {
                synchronized (DeallocatorThread.class) {
                    int count = 0;
                    long lastPhysicalBytes = 0;
                    try {
                        if (maxPhysicalBytes > 0) {
                            try {
                                lastPhysicalBytes = physicalBytesInaccurate(maxPhysicalBytes);
                            } catch (UnsatisfiedLinkError e) {
                                if (logger.isDebugEnabled()) {
                                    logger.debug(e.getMessage());
                                }
                                lastPhysicalBytes = physicalBytes();
                            }
                        }
                        while (true) {
                            int i = count;
                            count++;
                            if (i >= maxRetries || ((maxBytes <= 0 || DeallocatorReference.totalBytes + r.bytes <= maxBytes) && (maxPhysicalBytes <= 0 || lastPhysicalBytes <= maxPhysicalBytes))) {
                                break;
                            }
                            if (logger.isDebugEnabled()) {
                                logger.debug("Calling System.gc() and Pointer.trimMemory() in " + this);
                            }
                            System.gc();
                            Thread.sleep(100L);
                            trimMemory();
                            lastPhysicalBytes = maxPhysicalBytes > 0 ? physicalBytes() : 0L;
                        }
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                    } catch (UnsatisfiedLinkError e3) {
                        if (logger.isDebugEnabled()) {
                            logger.debug(e3.getMessage());
                        }
                    }
                    if (maxBytes > 0 && DeallocatorReference.totalBytes + r.bytes > maxBytes) {
                        deallocate();
                        throw new OutOfMemoryError("Failed to allocate memory within limits: totalBytes (" + formatBytes(DeallocatorReference.totalBytes) + " + " + formatBytes(r.bytes) + ") > maxBytes (" + formatBytes(maxBytes) + ")");
                    }
                    if (maxPhysicalBytes > 0 && lastPhysicalBytes > maxPhysicalBytes) {
                        deallocate();
                        throw new OutOfMemoryError("Physical memory usage is too high: physicalBytes (" + formatBytes(lastPhysicalBytes) + ") > maxPhysicalBytes (" + formatBytes(maxPhysicalBytes) + ")");
                    }
                    if (logger.isDebugEnabled()) {
                        logger.debug("Registering " + this);
                    }
                    r.add();
                }
            }
            Iterator<PointerScope> it = PointerScope.getScopeIterator();
            if (it != null) {
                while (it.hasNext()) {
                    try {
                        it.next().attach(this);
                        break;
                    } catch (IllegalArgumentException e4) {
                    }
                }
            }
        }
        return this;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        releaseReference();
    }

    public void deallocate() {
        deallocate(true);
    }

    public void deallocate(boolean deallocate) {
        DeallocatorReference r = (DeallocatorReference) this.deallocator;
        if (deallocate && this.deallocator != null) {
            if (logger.isDebugEnabled()) {
                logger.debug("Deallocating " + this);
            }
            this.deallocator.deallocate();
            this.deallocator = null;
            this.address = 0L;
        }
        if (r != null) {
            r.deallocator = null;
            r.clear();
            r.remove();
            r.deallocator = this.deallocator;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P retainReference() {
        ReferenceCounter r = (ReferenceCounter) this.deallocator;
        if (r != null) {
            r.retain();
        }
        return this;
    }

    public boolean releaseReference() {
        DeallocatorReference r = (DeallocatorReference) this.deallocator;
        if (r != null && r.release()) {
            this.deallocator = null;
            this.address = 0L;
            r.clear();
            r.remove();
            return true;
        }
        return false;
    }

    public int referenceCount() {
        ReferenceCounter r = (ReferenceCounter) this.deallocator;
        if (r != null) {
            return r.count();
        }
        return -1;
    }

    public static int offsetof(Class<? extends Pointer> type, String member) {
        return Loader.offsetof(type, member);
    }

    public int offsetof(String member) {
        int offset = -1;
        try {
            Class<?> cls = getClass();
            if (cls != Pointer.class) {
                offset = Loader.offsetof(cls, member);
            }
            return offset;
        } catch (ClassCastException | NullPointerException e) {
            return offset;
        }
    }

    public static int sizeof(Class<? extends Pointer> type) {
        return Loader.sizeof(type);
    }

    public int sizeof() {
        Class<?> cls = getClass();
        if (cls == Pointer.class || cls == BytePointer.class) {
            return 1;
        }
        return offsetof("sizeof");
    }

    public ByteBuffer asByteBuffer() {
        if (isNull()) {
            return null;
        }
        if (this.limit > 0 && this.limit < this.position) {
            throw new IllegalArgumentException("limit < position: (" + this.limit + " < " + this.position + ")");
        }
        int size = sizeof();
        Pointer p = new Pointer();
        p.address = this.address;
        return p.position(((long) size) * this.position).capacity(((long) size) * (this.limit <= 0 ? this.position + 1 : this.limit)).asDirectBuffer().order(ByteOrder.nativeOrder());
    }

    public Buffer asBuffer() {
        return asByteBuffer();
    }

    public <P extends Pointer> P getPointer() {
        return (P) getPointer(0L);
    }

    public <P extends Pointer> P getPointer(long j) {
        return (P) getPointer(getClass(), j);
    }

    public <P extends Pointer> P getPointer(Class<P> cls) {
        return (P) getPointer(cls, 0L);
    }

    public <P extends Pointer> P getPointer(Class<P> cls, long j) {
        try {
            P pNewInstance = cls.getDeclaredConstructor(Pointer.class).newInstance(this);
            pNewInstance.position = this.position != 0 ? Math.max(0L, (this.position * ((long) sizeof())) / ((long) pNewInstance.sizeof())) : 0L;
            pNewInstance.limit = this.limit != 0 ? Math.max(0L, (this.limit * ((long) sizeof())) / ((long) pNewInstance.sizeof())) : 0L;
            pNewInstance.capacity = this.capacity != 0 ? Math.max(0L, (this.capacity * ((long) sizeof())) / ((long) pNewInstance.sizeof())) : 0L;
            return (P) pNewInstance.offsetAddress(j);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P put(Pointer p) {
        if (p.limit > 0 && p.limit < p.position) {
            throw new IllegalArgumentException("limit < position: (" + p.limit + " < " + p.position + ")");
        }
        int size = sizeof();
        int psize = p.sizeof();
        long length = ((long) psize) * (p.limit <= 0 ? 1L : p.limit - p.position);
        this.position *= (long) size;
        p.position *= (long) psize;
        memcpy(this, p, length);
        this.position /= (long) size;
        p.position /= (long) psize;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P fill(int b) {
        if (this.limit > 0 && this.limit < this.position) {
            throw new IllegalArgumentException("limit < position: (" + this.limit + " < " + this.position + ")");
        }
        int size = sizeof();
        long length = ((long) size) * (this.limit <= 0 ? 1L : this.limit - this.position);
        this.position *= (long) size;
        memset(this, b, length);
        this.position /= (long) size;
        return this;
    }

    public <P extends Pointer> P zero() {
        return (P) fill(0);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return isNull();
        }
        if (obj.getClass() != getClass() && obj.getClass() != Pointer.class && getClass() != Pointer.class) {
            return false;
        }
        Pointer other = (Pointer) obj;
        return this.address == other.address && this.position == other.position;
    }

    public int hashCode() {
        return (int) this.address;
    }

    public String toString() {
        return getClass().getName() + "[address=0x" + Long.toHexString(this.address) + ",position=" + this.position + ",limit=" + this.limit + ",capacity=" + this.capacity + ",deallocator=" + this.deallocator + "]";
    }
}
