package com.byazt.alo;

import android.util.Pair;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@com.byazt.od.st(st = {0, 1, 212, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class q {
    public static long ix(ByteBuffer byteBuffer) {
        k(byteBuffer);
        return ix(byteBuffer, byteBuffer.position() + 12);
    }

    private static void k(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    private static int l(ByteBuffer byteBuffer) {
        k(byteBuffer);
        int capacity = byteBuffer.capacity();
        if (capacity < 22) {
            return -1;
        }
        int i = capacity - 22;
        int min = Math.min(i, 65535);
        for (int i2 = 0; i2 <= min; i2++) {
            int i3 = i - i2;
            if (byteBuffer.getInt(i3) == 101010256 && st(byteBuffer, i3 + 20) == i2) {
                return i3;
            }
        }
        return -1;
    }

    public static Pair<ByteBuffer, Long> st(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair<ByteBuffer, Long> st = st(randomAccessFile, 0);
        return st != null ? st : st(randomAccessFile, 65535);
    }

    private static long ix(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getInt(i) & KeyboardMap.kValueMask;
    }

    private static Pair<ByteBuffer, Long> st(RandomAccessFile randomAccessFile, int i) throws IOException {
        if (i >= 0 && i <= 65535) {
            long length = randomAccessFile.length();
            if (length < 22) {
                return null;
            }
            ByteBuffer allocate = ByteBuffer.allocate(((int) Math.min(i, length - 22)) + 22);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            allocate.order(byteOrder);
            long capacity = length - allocate.capacity();
            randomAccessFile.seek(capacity);
            randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
            int l = l(allocate);
            if (l == -1) {
                return null;
            }
            allocate.position(l);
            ByteBuffer slice = allocate.slice();
            slice.order(byteOrder);
            return Pair.create(slice, Long.valueOf(capacity + l));
        }
        throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(i)));
    }

    public static final boolean st(RandomAccessFile randomAccessFile, long j) throws IOException {
        long j2 = j - 20;
        if (j2 < 0) {
            return false;
        }
        randomAccessFile.seek(j2);
        return randomAccessFile.readInt() == 1347094023;
    }

    public static long st(ByteBuffer byteBuffer) {
        k(byteBuffer);
        return ix(byteBuffer, byteBuffer.position() + 16);
    }

    public static void st(ByteBuffer byteBuffer, long j) {
        k(byteBuffer);
        st(byteBuffer, byteBuffer.position() + 16, j);
    }

    private static int st(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & 65535;
    }

    private static void st(ByteBuffer byteBuffer, int i, long j) {
        if (j >= 0 && j <= KeyboardMap.kValueMask) {
            byteBuffer.putInt(byteBuffer.position() + i, (int) j);
            return;
        }
        throw new IllegalArgumentException("uint32 value of out range: ".concat(String.valueOf(j)));
    }
}
