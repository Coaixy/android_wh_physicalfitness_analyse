package com.byazt.kv;

import android.util.Pair;
import com.byazt.fj.ix;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@com.byazt.od.st(st = {0, 1, 1486, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    private static int eb(ByteBuffer byteBuffer) {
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

    public static long ix(ByteBuffer byteBuffer) {
        k(byteBuffer);
        return ix(byteBuffer, byteBuffer.position() + 12);
    }

    public static void k(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static int l(ByteBuffer byteBuffer) {
        k(byteBuffer);
        return st(byteBuffer, byteBuffer.position() + 10);
    }

    public static long st(ByteBuffer byteBuffer) {
        k(byteBuffer);
        return ix(byteBuffer, byteBuffer.position() + 16);
    }

    public static long ix(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getInt(i) & KeyboardMap.kValueMask;
    }

    public static Pair<ByteBuffer, Long> st(ix ixVar) throws IOException {
        if (ixVar.st() < 22) {
            return null;
        }
        Pair<ByteBuffer, Long> st = st(ixVar, 0);
        return st != null ? st : st(ixVar, 65535);
    }

    private static Pair<ByteBuffer, Long> st(ix ixVar, int i) throws IOException {
        if (i >= 0 && i <= 65535) {
            long st = ixVar.st();
            if (st < 22) {
                return null;
            }
            int min = ((int) Math.min(i, st - 22)) + 22;
            long j = st - min;
            ByteBuffer st2 = ixVar.st(j, min);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            st2.order(byteOrder);
            int eb = eb(st2);
            if (eb == -1) {
                return null;
            }
            st2.position(eb);
            ByteBuffer slice = st2.slice();
            slice.order(byteOrder);
            return new Pair<>(slice, Long.valueOf(j + eb));
        }
        throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(i)));
    }

    public static int st(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & 65535;
    }
}
