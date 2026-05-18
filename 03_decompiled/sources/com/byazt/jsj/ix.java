package com.byazt.jsj;

import android.util.Pair;
import com.byazt.qi.re;
import com.kuaishou.weapon.p0.t;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@com.byazt.od.st(st = {0, 1, 1708, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static String st = "";

    private static ByteBuffer ix(File file) throws Exception {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, t.k);
        } catch (Throwable th) {
            th = th;
        }
        try {
            Pair<ByteBuffer, Long> st2 = st(randomAccessFile);
            ByteBuffer byteBuffer = (ByteBuffer) st2.first;
            long longValue = ((Long) st2.second).longValue();
            if (l.st(randomAccessFile, longValue)) {
                throw new Exception("ZIP64 APK not supported");
            }
            ByteBuffer byteBuffer2 = (ByteBuffer) st(randomAccessFile, st(byteBuffer, longValue)).first;
            randomAccessFile.close();
            return byteBuffer2;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    public static String[] st(File file) {
        String str;
        String str2 = "";
        try {
            ByteBuffer ix = ix(file);
            if (st(ix)) {
                str2 = re.st(ix.array());
                str = "";
            } else {
                str = "without v2 & v3 signature.";
            }
        } catch (Exception unused) {
            str = str2;
        }
        return new String[]{str2, st, str};
    }

    private static Pair<ByteBuffer, Long> st(RandomAccessFile randomAccessFile) throws Exception {
        Pair<ByteBuffer, Long> st2 = l.st(randomAccessFile);
        if (st2 != null) {
            return st2;
        }
        throw new Exception("Not an APK file: ZIP End of Central Directory record not found");
    }

    private static long st(ByteBuffer byteBuffer, long j) throws Exception {
        long st2 = l.st(byteBuffer);
        if (st2 <= j) {
            if (l.ix(byteBuffer) + st2 == j) {
                return st2;
            }
            throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new Exception("ZIP Central Directory offset out of range: " + st2 + ". ZIP End of Central Directory offset: " + j);
    }

    private static void ix(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static Pair<ByteBuffer, Long> st(RandomAccessFile randomAccessFile, long j) throws Exception {
        if (j >= 32) {
            ByteBuffer allocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            allocate.order(byteOrder);
            randomAccessFile.seek(j - allocate.capacity());
            randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
            if (allocate.getLong(8) == 2334950737559900225L && allocate.getLong(16) == 3617552046287187010L) {
                long j2 = allocate.getLong(0);
                if (j2 < allocate.capacity() || j2 > 2147483639) {
                    throw new Exception("APK Signing Block size out of range: ".concat(String.valueOf(j2)));
                }
                int i = (int) (8 + j2);
                long j3 = j - i;
                if (j3 >= 0) {
                    ByteBuffer allocate2 = ByteBuffer.allocate(i);
                    allocate2.order(byteOrder);
                    randomAccessFile.seek(j3);
                    randomAccessFile.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
                    long j4 = allocate2.getLong(0);
                    if (j4 == j2) {
                        return Pair.create(allocate2, Long.valueOf(j3));
                    }
                    throw new Exception("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j2);
                }
                throw new Exception("APK Signing Block offset out of range: ".concat(String.valueOf(j3)));
            }
            throw new Exception("No APK Signing Block before ZIP Central Directory");
        }
        throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(j)));
    }

    private static boolean st(ByteBuffer byteBuffer) throws Exception {
        ix(byteBuffer);
        ByteBuffer st2 = st(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i = 0;
        while (st2.hasRemaining()) {
            i++;
            if (st2.remaining() >= 8) {
                long j = st2.getLong();
                if (j < 4 || j > 2147483647L) {
                    throw new Exception("APK Signing Block entry #" + i + " size out of range: " + j);
                }
                int i2 = (int) j;
                int position = st2.position() + i2;
                if (i2 > st2.remaining()) {
                    throw new Exception("APK Signing Block entry #" + i + " size out of range: " + i2 + ", available: " + st2.remaining());
                }
                int i3 = st2.getInt();
                if (i3 == -262969152) {
                    st = "V3";
                    return true;
                }
                if (i3 == 1896449818) {
                    st = "V2";
                    return true;
                }
                st2.position(position);
            } else {
                throw new Exception("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i)));
            }
        }
        return false;
    }

    private static ByteBuffer st(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("start: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            int capacity = byteBuffer.capacity();
            if (i2 <= byteBuffer.capacity()) {
                int limit = byteBuffer.limit();
                int position = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i2);
                    byteBuffer.position(i);
                    ByteBuffer slice = byteBuffer.slice();
                    slice.order(byteBuffer.order());
                    return slice;
                } finally {
                    byteBuffer.position(0);
                    byteBuffer.limit(limit);
                    byteBuffer.position(position);
                }
            }
            throw new IllegalArgumentException("end > capacity: " + i2 + " > " + capacity);
        }
        throw new IllegalArgumentException("end < start: " + i2 + " < " + i);
    }
}
