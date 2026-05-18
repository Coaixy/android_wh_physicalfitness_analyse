package ms.bz.bd.c.Pgl;

import android.text.TextUtils;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblc {

    public static class pblb extends Exception {
        public pblb(String str) {
            super(str);
        }
    }

    public static final class pgla<A, B> {
        private final B ix;
        private final A st;

        /* JADX WARN: Multi-variable type inference failed */
        private pgla(ByteBuffer byteBuffer, Long l) {
            this.st = byteBuffer;
            this.ix = l;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || pgla.class != obj.getClass()) {
                return false;
            }
            pgla pglaVar = (pgla) obj;
            A a2 = this.st;
            if (a2 == null) {
                if (pglaVar.st != null) {
                    return false;
                }
            } else if (!a2.equals(pglaVar.st)) {
                return false;
            }
            B b = this.ix;
            B b2 = pglaVar.ix;
            return b == null ? b2 == null : b.equals(b2);
        }

        public final int hashCode() {
            A a2 = this.st;
            int hashCode = ((a2 == null ? 0 : a2.hashCode()) + 31) * 31;
            B b = this.ix;
            return hashCode + (b != null ? b.hashCode() : 0);
        }

        public final A st() {
            return this.st;
        }

        public static pgla st(ByteBuffer byteBuffer, Long l) {
            return new pgla(byteBuffer, l);
        }
    }

    public static HashMap st(String str) {
        RandomAccessFile randomAccessFile = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "be632e", new byte[]{97}));
                try {
                    for (Map.Entry entry : st(st(randomAccessFile2.getChannel()).st()).entrySet()) {
                        if (entry != null && entry.getKey() != null && ((Integer) entry.getKey()).intValue() != 1896449818) {
                            try {
                                ByteBuffer byteBuffer = (ByteBuffer) entry.getValue();
                                byte[] array = byteBuffer.array();
                                int arrayOffset = byteBuffer.arrayOffset();
                                hashMap.put((Integer) entry.getKey(), new String(Arrays.copyOfRange(array, byteBuffer.position() + arrayOffset, byteBuffer.limit() + arrayOffset)));
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    randomAccessFile2.close();
                } catch (Throwable unused2) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    return hashMap;
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
        }
        return hashMap;
    }

    public static pgla<ByteBuffer, Long> st(FileChannel fileChannel) throws IOException, pblb {
        long size = fileChannel.size();
        if (size < 22) {
            throw new IOException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "289a5d", new byte[]{114, 107}));
        }
        long j = size - 22;
        long min = Math.min(j, WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i = 0;
        while (true) {
            long j2 = i;
            if (j2 > min) {
                throw new IOException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "1d5867", new byte[]{113, 54}));
            }
            long j3 = j - j2;
            ByteBuffer allocate = ByteBuffer.allocate(4);
            fileChannel.position(j3);
            fileChannel.read(allocate);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            allocate.order(byteOrder);
            if (allocate.getInt(0) == 101010256) {
                ByteBuffer allocate2 = ByteBuffer.allocate(2);
                fileChannel.position(j3 + 20);
                fileChannel.read(allocate2);
                allocate2.order(byteOrder);
                short s = allocate2.getShort(0);
                if (s == i) {
                    ByteBuffer allocate3 = ByteBuffer.allocate(4);
                    allocate3.order(byteOrder);
                    fileChannel.position((fileChannel.size() - s) - 6);
                    fileChannel.read(allocate3);
                    long j4 = allocate3.getInt(0);
                    if (j4 < 32) {
                        throw new pblb((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "9656cd", new byte[]{113}));
                    }
                    fileChannel.position(j4 - 24);
                    ByteBuffer allocate4 = ByteBuffer.allocate(24);
                    fileChannel.read(allocate4);
                    allocate4.order(byteOrder);
                    if (allocate4.getLong(8) != 2334950737559900225L || allocate4.getLong(16) != 3617552046287187010L) {
                        return null;
                    }
                    long j5 = allocate4.getLong(0);
                    if (j5 < allocate4.capacity() || j5 > 2147483639) {
                        return null;
                    }
                    int i2 = (int) (8 + j5);
                    long j6 = j4 - i2;
                    if (j6 < 0) {
                        return null;
                    }
                    fileChannel.position(j6);
                    ByteBuffer allocate5 = ByteBuffer.allocate(i2);
                    fileChannel.read(allocate5);
                    allocate5.order(byteOrder);
                    if (allocate5.getLong(0) == j5) {
                        return pgla.st(allocate5, Long.valueOf(j6));
                    }
                    return null;
                }
            }
            i++;
        }
    }

    public static LinkedHashMap st(ByteBuffer byteBuffer) throws pblb {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            int capacity = byteBuffer.capacity() - 24;
            if (capacity < 8) {
                throw new IllegalArgumentException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b5c3c9", new byte[]{39}));
            }
            byteBuffer.capacity();
            if (capacity > byteBuffer.capacity()) {
                throw new IllegalArgumentException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fd4665", new byte[]{34}));
            }
            int limit = byteBuffer.limit();
            int position = byteBuffer.position();
            try {
                byteBuffer.position(0);
                byteBuffer.limit(capacity);
                byteBuffer.position(8);
                ByteBuffer slice = byteBuffer.slice();
                slice.order(byteBuffer.order());
                byteBuffer.position(0);
                byteBuffer.limit(limit);
                byteBuffer.position(position);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (slice.hasRemaining()) {
                    if (slice.remaining() < 8) {
                        throw new pblb((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "7ac71d", new byte[]{112}));
                    }
                    long j = slice.getLong();
                    if (j < 4 || j > 2147483647L) {
                        throw new pblb((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "16f9e6", new byte[]{119}));
                    }
                    int i = (int) j;
                    int position2 = slice.position() + i;
                    if (i > slice.remaining()) {
                        throw new pblb((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "530a3b", new byte[]{124}));
                    }
                    Integer valueOf = Integer.valueOf(slice.getInt());
                    int i2 = i - 4;
                    if (i2 < 0) {
                        throw new IllegalArgumentException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d9803e", new byte[]{39}));
                    }
                    int limit2 = slice.limit();
                    int position3 = slice.position();
                    int i3 = i2 + position3;
                    if (i3 < position3 || i3 > limit2) {
                        throw new BufferUnderflowException();
                    }
                    slice.limit(i3);
                    try {
                        ByteBuffer slice2 = slice.slice();
                        slice2.order(slice.order());
                        slice.position(i3);
                        slice.limit(limit2);
                        linkedHashMap.put(valueOf, slice2);
                        slice.position(position2);
                    } catch (Throwable th) {
                        slice.limit(limit2);
                        throw th;
                    }
                }
                return linkedHashMap;
            } catch (Throwable th2) {
                byteBuffer.position(0);
                byteBuffer.limit(limit);
                byteBuffer.position(position);
                throw th2;
            }
        }
        throw new IllegalArgumentException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "461cd7", new byte[]{116}));
    }
}
