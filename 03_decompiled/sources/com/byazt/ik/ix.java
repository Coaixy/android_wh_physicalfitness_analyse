package com.byazt.ik;

import android.util.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@com.byazt.od.st(st = {0, 1, 1686, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {

    @com.byazt.od.st(st = {0, 1, 1686, 29})
    public static class st {
        public final com.byazt.fj.ix ix;
        public final long st;

        public st(long j, com.byazt.fj.ix ixVar) {
            this.st = j;
            this.ix = ixVar;
        }

        public com.byazt.fj.ix ix() {
            return this.ix;
        }

        public long st() {
            return this.st;
        }
    }

    public static com.byazt.sg.ix st(com.byazt.fj.ix ixVar) throws IOException, com.byazt.sg.st {
        Pair<ByteBuffer, Long> st2 = com.byazt.kv.st.st(ixVar);
        if (st2 == null) {
            throw new com.byazt.sg.st("ZIP End of Central Directory record not found");
        }
        ByteBuffer byteBuffer = (ByteBuffer) st2.first;
        long longValue = ((Long) st2.second).longValue();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        long st3 = com.byazt.kv.st.st(byteBuffer);
        if (st3 > longValue) {
            throw new com.byazt.sg.st("ZIP Central Directory start offset out of range: " + st3 + ". ZIP End of Central Directory offset: " + longValue);
        }
        long ix = com.byazt.kv.st.ix(byteBuffer);
        long j = st3 + ix;
        if (j <= longValue) {
            return new com.byazt.sg.ix(st3, ix, com.byazt.kv.st.l(byteBuffer), longValue, byteBuffer);
        }
        throw new com.byazt.sg.st("ZIP Central Directory overlaps with End of Central Directory. CD end: " + j + ", EoCD start: " + longValue);
    }

    public static st st(com.byazt.fj.ix ixVar, com.byazt.sg.ix ixVar2) throws IOException, Exception {
        long st2 = ixVar2.st();
        long ix = ixVar2.ix() + st2;
        long k = ixVar2.k();
        if (ix != k) {
            throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: " + ix + ", EoCD start: " + k);
        }
        if (st2 >= 32) {
            ByteBuffer st3 = ixVar.st(st2 - 24, 24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            st3.order(byteOrder);
            if (st3.getLong(8) == 2334950737559900225L && st3.getLong(16) == 3617552046287187010L) {
                long j = st3.getLong(0);
                if (j < st3.capacity() || j > 2147483639) {
                    throw new Exception("APK Signing Block size out of range: ".concat(String.valueOf(j)));
                }
                long j2 = (int) (8 + j);
                long j3 = st2 - j2;
                if (j3 >= 0) {
                    ByteBuffer st4 = ixVar.st(j3, 8);
                    st4.order(byteOrder);
                    long j4 = st4.getLong(0);
                    if (j4 == j) {
                        return new st(j3, ixVar.st(j3, j2));
                    }
                    throw new Exception("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j);
                }
                throw new Exception("APK Signing Block offset out of range: ".concat(String.valueOf(j3)));
            }
            throw new Exception("No APK Signing Block before ZIP Central Directory");
        }
        throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(st2)));
    }
}
