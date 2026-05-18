package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.MediaPeriodQueue;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.text.Typography;
import okhttp3.internal.connection.RealConnection;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l implements eb, k, Cloneable, ByteChannel {
    public static final byte[] l = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public long ix;
    public ek st;

    @Override // com.byazt.iq.f
    public void a_(l lVar, long j) {
        ek ekVar;
        if (lVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (lVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        jf.st(lVar.ix, 0L, j);
        while (j > 0 && (ekVar = lVar.st) != null) {
            if (j < ekVar.l - ekVar.ix) {
                ek ekVar2 = this.st;
                ek ekVar3 = ekVar2 != null ? ekVar2.mi : null;
                if (ekVar3 != null && ekVar3.eb) {
                    if ((ekVar3.l + j) - (ekVar3.k ? 0 : ekVar3.ix) <= 8192) {
                        ekVar.st(ekVar3, (int) j);
                        lVar.ix -= j;
                        this.ix += j;
                        return;
                    }
                }
                lVar.st = ekVar.st((int) j);
            }
            ek ekVar4 = lVar.st;
            long j2 = ekVar4.l - ekVar4.ix;
            lVar.st = ekVar4.ix();
            ek ekVar5 = this.st;
            if (ekVar5 == null) {
                this.st = ekVar4;
                ekVar4.mi = ekVar4;
                ekVar4.re = ekVar4;
            } else {
                ekVar5.mi.st(ekVar4).l();
            }
            lVar.ix -= j2;
            this.ix += j2;
            j -= j2;
        }
    }

    public re ax() throws EOFException {
        return new re(iy());
    }

    @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.byazt.iq.eb
    public String e() throws EOFException {
        return eb(Long.MAX_VALUE);
    }

    @Override // com.byazt.iq.eb
    public boolean eb() {
        return this.ix == 0;
    }

    public String ek() {
        try {
            return st(this.ix, jf.st);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        long j = this.ix;
        if (j != lVar.ix) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        ek ekVar = this.st;
        ek ekVar2 = lVar.st;
        int i = ekVar.ix;
        int i2 = ekVar2.ix;
        while (j2 < this.ix) {
            long min = Math.min(ekVar.l - i, ekVar2.l - i2);
            int i3 = 0;
            while (i3 < min) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (ekVar.st[i] != ekVar2.st[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == ekVar.l) {
                ekVar = ekVar.re;
                i = ekVar.ix;
            }
            if (i2 == ekVar2.l) {
                ekVar2 = ekVar2.re;
                i2 = ekVar2.ix;
            }
            j2 += min;
        }
        return true;
    }

    public final void f() {
        try {
            dm(this.ix);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.byazt.iq.k, com.byazt.iq.f, java.io.Flushable
    public void flush() {
    }

    public final re g() {
        long j = this.ix;
        if (j <= 2147483647L) {
            return re((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.ix);
    }

    public int hashCode() {
        ek ekVar = this.st;
        if (ekVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = ekVar.l;
            for (int i3 = ekVar.ix; i3 < i2; i3++) {
                i = (i * 31) + ekVar.st[i3];
            }
            ekVar = ekVar.re;
        } while (ekVar != this.st);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.byazt.iq.eb
    public byte[] iy() throws EOFException {
        return mi(this.ix);
    }

    @Override // com.byazt.iq.k
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public l jf() {
        return this;
    }

    @Override // com.byazt.iq.eb
    public l l() {
        return this;
    }

    @Override // com.byazt.iq.eb
    public int m() {
        long j = this.ix;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.ix);
        }
        ek ekVar = this.st;
        int i = ekVar.ix;
        int i2 = ekVar.l;
        if (i2 - i < 4) {
            return ((dm() & 255) << 24) | ((dm() & 255) << 16) | ((dm() & 255) << 8) | (dm() & 255);
        }
        byte[] bArr = ekVar.st;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.ix = j - 4;
        if (i5 == i2) {
            this.st = ekVar.ix();
            e.st(ekVar);
        } else {
            ekVar.ix = i5;
        }
        return i6;
    }

    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public l clone() {
        l lVar = new l();
        if (this.ix == 0) {
            return lVar;
        }
        ek st = this.st.st();
        lVar.st = st;
        st.mi = st;
        st.re = st;
        ek ekVar = this.st;
        while (true) {
            ekVar = ekVar.re;
            if (ekVar == this.st) {
                lVar.ix = this.ix;
                return lVar;
            }
            lVar.st.mi.st(ekVar.st());
        }
    }

    @Override // com.byazt.iq.eb
    public InputStream re() {
        return new InputStream() { // from class: com.byazt.iq.l.1
            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(l.this.ix, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                l lVar = l.this;
                if (lVar.ix > 0) {
                    return lVar.dm() & 255;
                }
                return -1;
            }

            public String toString() {
                return l.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return l.this.st(bArr, i, i2);
            }
        };
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        ek ekVar = this.st;
        if (ekVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), ekVar.l - ekVar.ix);
        byteBuffer.put(ekVar.st, ekVar.ix, min);
        int i = ekVar.ix + min;
        ekVar.ix = i;
        this.ix -= min;
        if (i == ekVar.l) {
            this.st = ekVar.ix();
            e.st(ekVar);
        }
        return min;
    }

    @Override // com.byazt.iq.eb
    public void st(long j) throws EOFException {
        if (this.ix < j) {
            throw new EOFException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c A[EDGE_INSN: B:40:0x009c->B:37:0x009c BREAK  A[LOOP:0: B:4:0x000b->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    @Override // com.byazt.iq.eb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long t() {
        /*
            r14 = this;
            long r0 = r14.ix
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La3
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            com.byazt.iq.ek r6 = r14.st
            byte[] r7 = r6.st
            int r8 = r6.ix
            int r9 = r6.l
        L13:
            if (r8 >= r9) goto L88
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L37
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-87)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6c
            r11 = 70
            if (r10 > r11) goto L6c
            int r11 = r10 + (-55)
        L37:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L47
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L47:
            com.byazt.iq.l r0 = new com.byazt.iq.l
            r0.<init>()
            com.byazt.iq.l r0 = r0.v(r4)
            com.byazt.iq.l r0 = r0.lg(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.ek()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6c:
            if (r0 == 0) goto L70
            r1 = 1
            goto L88
        L70:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L88:
            if (r8 != r9) goto L94
            com.byazt.iq.ek r7 = r6.ix()
            r14.st = r7
            com.byazt.iq.e.st(r6)
            goto L96
        L94:
            r6.ix = r8
        L96:
            if (r1 != 0) goto L9c
            com.byazt.iq.ek r6 = r14.st
            if (r6 != 0) goto Lb
        L9c:
            long r1 = r14.ix
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.ix = r1
            return r4
        La3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iq.l.t():long");
    }

    public String toString() {
        return g().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            ek eb = eb(1);
            int min = Math.min(i, 8192 - eb.l);
            byteBuffer.get(eb.st, eb.l, min);
            i -= min;
            eb.l += min;
        }
        this.ix += remaining;
        return remaining;
    }

    @Override // com.byazt.iq.eb
    public byte dm() {
        long j = this.ix;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        ek ekVar = this.st;
        int i = ekVar.ix;
        int i2 = ekVar.l;
        int i3 = i + 1;
        byte b = ekVar.st[i];
        this.ix = j - 1;
        if (i3 == i2) {
            this.st = ekVar.ix();
            e.st(ekVar);
        } else {
            ekVar.ix = i3;
        }
        return b;
    }

    @Override // com.byazt.iq.eb
    public String eb(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long st = st((byte) 10, 0L, j2);
        if (st != -1) {
            return re(st);
        }
        if (j2 < ix() && ix(j2 - 1) == 13 && ix(j2) == 10) {
            return re(j2);
        }
        l lVar = new l();
        st(lVar, 0L, Math.min(32L, ix()));
        throw new EOFException("\\n not found: limit=" + Math.min(ix(), j) + " content=" + lVar.ax().eb() + Typography.ellipsis);
    }

    public String k(long j) throws EOFException {
        return st(j, jf.st);
    }

    @Override // com.byazt.iq.eb
    public short lg() {
        long j = this.ix;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.ix);
        }
        ek ekVar = this.st;
        int i = ekVar.ix;
        int i2 = ekVar.l;
        if (i2 - i < 2) {
            return (short) (((dm() & 255) << 8) | (dm() & 255));
        }
        byte[] bArr = ekVar.st;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.ix = j - 2;
        if (i5 == i2) {
            this.st = ekVar.ix();
            e.st(ekVar);
        } else {
            ekVar.ix = i5;
        }
        return (short) i6;
    }

    public final long mi() {
        long j = this.ix;
        if (j == 0) {
            return 0L;
        }
        ek ekVar = this.st.mi;
        return (ekVar.l >= 8192 || !ekVar.eb) ? j : j - (r3 - ekVar.ix);
    }

    public String re(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (ix(j2) == 13) {
                String k = k(j2);
                dm(2L);
                return k;
            }
        }
        String k2 = k(j);
        dm(1L);
        return k2;
    }

    @Override // com.byazt.iq.eb
    public int sl() {
        return jf.st(m());
    }

    public final l st(l lVar, long j, long j2) {
        if (lVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        jf.st(this.ix, j, j2);
        if (j2 == 0) {
            return this;
        }
        lVar.ix += j2;
        ek ekVar = this.st;
        while (true) {
            int i = ekVar.l;
            int i2 = ekVar.ix;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            ekVar = ekVar.re;
        }
        while (j2 > 0) {
            ek st = ekVar.st();
            int i3 = (int) (st.ix + j);
            st.ix = i3;
            st.l = Math.min(i3 + ((int) j2), st.l);
            ek ekVar2 = lVar.st;
            if (ekVar2 == null) {
                st.mi = st;
                st.re = st;
                lVar.st = st;
            } else {
                ekVar2.mi.st(st);
            }
            j2 -= st.l - st.ix;
            ekVar = ekVar.re;
            j = 0;
        }
        return this;
    }

    @Override // com.byazt.iq.eb
    public short v() {
        return jf.st(lg());
    }

    public final long ix() {
        return this.ix;
    }

    @Override // com.byazt.iq.k
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public l mi(int i) {
        ek eb = eb(4);
        byte[] bArr = eb.st;
        int i2 = eb.l;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        eb.l = i2 + 4;
        this.ix += 4;
        return this;
    }

    public final byte ix(long j) {
        int i;
        jf.st(this.ix, j, 1L);
        long j2 = this.ix;
        if (j2 - j > j) {
            ek ekVar = this.st;
            while (true) {
                int i2 = ekVar.l;
                int i3 = ekVar.ix;
                long j3 = i2 - i3;
                if (j < j3) {
                    return ekVar.st[i3 + ((int) j)];
                }
                j -= j3;
                ekVar = ekVar.re;
            }
        } else {
            long j4 = j - j2;
            try {
                ek ekVar2 = this.st;
                do {
                    ekVar2 = ekVar2.mi;
                    int i4 = ekVar2.l;
                    i = ekVar2.ix;
                    j4 += i4 - i;
                } while (j4 < 0);
                return ekVar2.st[i + ((int) j4)];
            } catch (NullPointerException unused) {
                return (byte) 0;
            }
        }
    }

    @Override // com.byazt.iq.eb
    public re l(long j) throws EOFException {
        return new re(mi(j));
    }

    @Override // com.byazt.iq.k
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public l dm(int i) {
        ek eb = eb(2);
        byte[] bArr = eb.st;
        int i2 = eb.l;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        eb.l = i2 + 2;
        this.ix += 2;
        return this;
    }

    @Override // com.byazt.iq.eb
    public byte[] mi(long j) throws EOFException {
        jf.st(this.ix, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            st(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public final re re(int i) {
        if (i == 0) {
            return re.ix;
        }
        return new iy(this, i);
    }

    public ek eb(int i) {
        if (i > 0 && i <= 8192) {
            ek ekVar = this.st;
            if (ekVar == null) {
                ek st = e.st();
                this.st = st;
                st.mi = st;
                st.re = st;
                return st;
            }
            ek ekVar2 = ekVar.mi;
            return (ekVar2.l + i > 8192 || !ekVar2.eb) ? ekVar2.st(e.st()) : ekVar2;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.byazt.iq.eb
    public void dm(long j) throws EOFException {
        ek ekVar;
        while (j > 0 && (ekVar = this.st) != null) {
            int min = (int) Math.min(j, ekVar.l - ekVar.ix);
            long j2 = min;
            this.ix -= j2;
            j -= j2;
            ek ekVar2 = this.st;
            int i = ekVar2.ix + min;
            ekVar2.ix = i;
            if (i == ekVar2.l) {
                this.st = ekVar2.ix();
                e.st(ekVar2);
            }
        }
    }

    @Override // com.byazt.iq.k
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public l l(byte[] bArr) {
        if (bArr != null) {
            return l(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.byazt.iq.k
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public l l(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            jf.st(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                ek eb = eb(1);
                int min = Math.min(i3 - i, 8192 - eb.l);
                System.arraycopy(bArr, i, eb.st, eb.l, min);
                i += min;
                eb.l += min;
            }
            this.ix += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.byazt.iq.k
    /* renamed from: lg, reason: merged with bridge method [inline-methods] */
    public l sl(long j) {
        boolean z;
        if (j == 0) {
            return lg(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return ix("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i = j < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? j < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        ek eb = eb(i);
        byte[] bArr = eb.st;
        int i2 = eb.l + i;
        while (j != 0) {
            i2--;
            bArr[i2] = l[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        eb.l += i;
        this.ix += i;
        return this;
    }

    @Override // com.byazt.iq.eb
    public String st(Charset charset) {
        try {
            return st(this.ix, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.byazt.iq.k
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public l v(long j) {
        if (j == 0) {
            return lg(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        ek eb = eb(numberOfTrailingZeros);
        byte[] bArr = eb.st;
        int i = eb.l;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = l[(int) (15 & j)];
            j >>>= 4;
        }
        eb.l += numberOfTrailingZeros;
        this.ix += numberOfTrailingZeros;
        return this;
    }

    public String st(long j, Charset charset) throws EOFException {
        jf.st(this.ix, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        ek ekVar = this.st;
        int i = ekVar.ix;
        if (i + j > ekVar.l) {
            return new String(mi(j), charset);
        }
        String str = new String(ekVar.st, i, (int) j, charset);
        int i2 = (int) (ekVar.ix + j);
        ekVar.ix = i2;
        this.ix -= j;
        if (i2 == ekVar.l) {
            this.st = ekVar.ix();
            e.st(ekVar);
        }
        return str;
    }

    @Override // com.byazt.iq.k
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public l lg(int i) {
        ek eb = eb(1);
        byte[] bArr = eb.st;
        int i2 = eb.l;
        eb.l = i2 + 1;
        bArr[i2] = (byte) i;
        this.ix++;
        return this;
    }

    @Override // com.byazt.iq.eb
    public void st(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int st = st(bArr, i, bArr.length - i);
            if (st == -1) {
                throw new EOFException();
            }
            i += st;
        }
    }

    public int st(byte[] bArr, int i, int i2) {
        jf.st(bArr.length, i, i2);
        ek ekVar = this.st;
        if (ekVar == null) {
            return -1;
        }
        int min = Math.min(i2, ekVar.l - ekVar.ix);
        System.arraycopy(ekVar.st, ekVar.ix, bArr, i, min);
        int i3 = ekVar.ix + min;
        ekVar.ix = i3;
        this.ix -= min;
        if (i3 == ekVar.l) {
            this.st = ekVar.ix();
            e.st(ekVar);
        }
        return min;
    }

    @Override // com.byazt.iq.k
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public l ix(re reVar) {
        if (reVar != null) {
            reVar.st(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // com.byazt.iq.k
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public l ix(String str) {
        return st(str, 0, str.length());
    }

    public l st(String str, int i, int i2) {
        char charAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char charAt2 = str.charAt(i);
                if (charAt2 < 128) {
                    ek eb = eb(1);
                    byte[] bArr = eb.st;
                    int i3 = eb.l - i;
                    int min = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) charAt2;
                    while (true) {
                        i = i4;
                        if (i >= min || (charAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) charAt;
                    }
                    int i5 = eb.l;
                    int i6 = (i3 + i) - i5;
                    eb.l = i5 + i6;
                    this.ix += i6;
                } else {
                    if (charAt2 < 2048) {
                        lg((charAt2 >> 6) | 192);
                        lg((charAt2 & '?') | 128);
                    } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                        int i7 = i + 1;
                        char charAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (charAt2 <= 56319 && charAt3 >= 56320 && charAt3 <= 57343) {
                            int i8 = (((charAt2 & 10239) << 10) | (9215 & charAt3)) + 65536;
                            lg((i8 >> 18) | 240);
                            lg(((i8 >> 12) & 63) | 128);
                            lg(((i8 >> 6) & 63) | 128);
                            lg((i8 & 63) | 128);
                            i += 2;
                        } else {
                            lg(63);
                            i = i7;
                        }
                    } else {
                        lg((charAt2 >> '\f') | 224);
                        lg(((charAt2 >> 6) & 63) | 128);
                        lg((charAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public l st(int i) {
        if (i < 128) {
            lg(i);
        } else if (i < 2048) {
            lg((i >> 6) | 192);
            lg((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                lg(63);
            } else {
                lg((i >> 12) | 224);
                lg(((i >> 6) & 63) | 128);
                lg((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            lg((i >> 18) | 240);
            lg(((i >> 12) & 63) | 128);
            lg(((i >> 6) & 63) | 128);
            lg((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public l st(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(jf.st)) {
                    return st(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return l(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public long st(q qVar) throws IOException {
        if (qVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long st = qVar.st(this, 8192L);
            if (st == -1) {
                return j;
            }
            j += st;
        }
    }

    @Override // com.byazt.iq.q
    public long st(l lVar, long j) {
        if (lVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j >= 0) {
            long j2 = this.ix;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            lVar.a_(this, j);
            return j;
        }
        throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
    }

    @Override // com.byazt.iq.eb
    public long st(byte b) {
        return st(b, 0L, Long.MAX_VALUE);
    }

    public long st(byte b, long j, long j2) {
        ek ekVar;
        long j3 = 0;
        if (j >= 0 && j2 >= j) {
            long j4 = this.ix;
            long j5 = j2 > j4 ? j4 : j2;
            if (j == j5 || (ekVar = this.st) == null) {
                return -1L;
            }
            if (j4 - j < j) {
                while (j4 > j) {
                    ekVar = ekVar.mi;
                    j4 -= ekVar.l - ekVar.ix;
                }
            } else {
                while (true) {
                    long j6 = (ekVar.l - ekVar.ix) + j3;
                    if (j6 >= j) {
                        break;
                    }
                    ekVar = ekVar.re;
                    j3 = j6;
                }
                j4 = j3;
            }
            long j7 = j;
            while (j4 < j5) {
                byte[] bArr = ekVar.st;
                int min = (int) Math.min(ekVar.l, (ekVar.ix + j5) - j4);
                for (int i = (int) ((ekVar.ix + j7) - j4); i < min; i++) {
                    if (bArr[i] == b) {
                        return (i - ekVar.ix) + j4;
                    }
                }
                j4 += ekVar.l - ekVar.ix;
                ekVar = ekVar.re;
                j7 = j4;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.ix), Long.valueOf(j), Long.valueOf(j2)));
    }

    @Override // com.byazt.iq.eb
    public boolean st(long j, re reVar) {
        return st(j, reVar, 0, reVar.mi());
    }

    public boolean st(long j, re reVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.ix - j < i2 || reVar.mi() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (ix(i3 + j) != reVar.st(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.byazt.iq.q
    public g st() {
        return g.l;
    }
}
