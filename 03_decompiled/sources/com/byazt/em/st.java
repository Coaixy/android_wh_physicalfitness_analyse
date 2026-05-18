package com.byazt.em;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

@com.byazt.od.st(st = {0, 1, 1321, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class st implements ix, l, Cloneable, ByteChannel {
    public static final byte[] l = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public long ix;
    public re st;

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public final k eb() {
        long j = this.ix;
        if (j <= 2147483647L) {
            return k((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.ix);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st)) {
            return false;
        }
        st stVar = (st) obj;
        long j = this.ix;
        if (j != stVar.ix) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        re reVar = this.st;
        re reVar2 = stVar.st;
        int i = reVar.ix;
        int i2 = reVar2.ix;
        while (j2 < this.ix) {
            long min = Math.min(reVar.l - i, reVar2.l - i2);
            int i3 = 0;
            while (i3 < min) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (reVar.st[i] != reVar2.st[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == reVar.l) {
                reVar = reVar.re;
                i = reVar.ix;
            }
            if (i2 == reVar2.l) {
                reVar2 = reVar2.re;
                i2 = reVar2.ix;
            }
            j2 += min;
        }
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        re reVar = this.st;
        if (reVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = reVar.l;
            for (int i3 = reVar.ix; i3 < i2; i3++) {
                i = (i * 31) + reVar.st[i3];
            }
            reVar = reVar.re;
        } while (reVar != this.st);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public byte ix() {
        long j = this.ix;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        re reVar = this.st;
        int i = reVar.ix;
        int i2 = reVar.l;
        int i3 = i + 1;
        byte b = reVar.st[i];
        this.ix = j - 1;
        if (i3 == i2) {
            this.st = reVar.ix();
            mi.st(reVar);
        } else {
            reVar.ix = i3;
        }
        return b;
    }

    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public st clone() {
        st stVar = new st();
        if (this.ix == 0) {
            return stVar;
        }
        re st = this.st.st();
        stVar.st = st;
        st.mi = st;
        st.re = st;
        re reVar = this.st;
        while (true) {
            reVar = reVar.re;
            if (reVar == this.st) {
                stVar.ix = this.ix;
                return stVar;
            }
            stVar.st.mi.st(reVar.st());
        }
    }

    public String l() {
        try {
            return st(this.ix, m.st);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        re reVar = this.st;
        if (reVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), reVar.l - reVar.ix);
        byteBuffer.put(reVar.st, reVar.ix, min);
        int i = reVar.ix + min;
        reVar.ix = i;
        this.ix -= min;
        if (i == reVar.l) {
            this.st = reVar.ix();
            mi.st(reVar);
        }
        return min;
    }

    public boolean st() {
        return this.ix == 0;
    }

    public String toString() {
        return eb().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            re l2 = l(1);
            int min = Math.min(i, 8192 - l2.l);
            byteBuffer.get(l2.st, l2.l, min);
            i -= min;
            l2.l += min;
        }
        this.ix += remaining;
        return remaining;
    }

    public String st(long j, Charset charset) throws EOFException {
        m.st(this.ix, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        re reVar = this.st;
        int i = reVar.ix;
        if (i + j > reVar.l) {
            return new String(st(j), charset);
        }
        String str = new String(reVar.st, i, (int) j, charset);
        int i2 = (int) (reVar.ix + j);
        reVar.ix = i2;
        this.ix -= j;
        if (i2 == reVar.l) {
            this.st = reVar.ix();
            mi.st(reVar);
        }
        return str;
    }

    public re l(int i) {
        if (i > 0 && i <= 8192) {
            re reVar = this.st;
            if (reVar == null) {
                re st = mi.st();
                this.st = st;
                st.mi = st;
                st.re = st;
                return st;
            }
            re reVar2 = reVar.mi;
            return (reVar2.l + i > 8192 || !reVar2.eb) ? reVar2.st(mi.st()) : reVar2;
        }
        throw new IllegalArgumentException();
    }

    public final k k(int i) {
        if (i == 0) {
            return k.l;
        }
        return new dm(this, i);
    }

    public st ix(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            m.st(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                re l2 = l(1);
                int min = Math.min(i3 - i, 8192 - l2.l);
                System.arraycopy(bArr, i, l2.st, l2.l, min);
                i += min;
                l2.l += min;
            }
            this.ix += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] st(long j) throws EOFException {
        m.st(this.ix, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            st(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public st ix(int i) {
        re l2 = l(1);
        byte[] bArr = l2.st;
        int i2 = l2.l;
        l2.l = i2 + 1;
        bArr[i2] = (byte) i;
        this.ix++;
        return this;
    }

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

    public st ix(long j) {
        if (j == 0) {
            return ix(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        re l2 = l(numberOfTrailingZeros);
        byte[] bArr = l2.st;
        int i = l2.l;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = l[(int) (15 & j)];
            j >>>= 4;
        }
        l2.l += numberOfTrailingZeros;
        this.ix += numberOfTrailingZeros;
        return this;
    }

    public int st(byte[] bArr, int i, int i2) {
        m.st(bArr.length, i, i2);
        re reVar = this.st;
        if (reVar == null) {
            return -1;
        }
        int min = Math.min(i2, reVar.l - reVar.ix);
        System.arraycopy(reVar.st, reVar.ix, bArr, i, min);
        int i3 = reVar.ix + min;
        reVar.ix = i3;
        this.ix -= min;
        if (i3 == reVar.l) {
            this.st = reVar.ix();
            mi.st(reVar);
        }
        return min;
    }

    public st st(String str) {
        return st(str, 0, str.length());
    }

    public st st(String str, int i, int i2) {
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
                    re l2 = l(1);
                    byte[] bArr = l2.st;
                    int i3 = l2.l - i;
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
                    int i5 = l2.l;
                    int i6 = (i3 + i) - i5;
                    l2.l = i5 + i6;
                    this.ix += i6;
                } else {
                    if (charAt2 < 2048) {
                        ix((charAt2 >> 6) | 192);
                        ix((charAt2 & '?') | 128);
                    } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                        int i7 = i + 1;
                        char charAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (charAt2 <= 56319 && charAt3 >= 56320 && charAt3 <= 57343) {
                            int i8 = (((charAt2 & 10239) << 10) | (9215 & charAt3)) + 65536;
                            ix((i8 >> 18) | 240);
                            ix(((i8 >> 12) & 63) | 128);
                            ix(((i8 >> 6) & 63) | 128);
                            ix((i8 & 63) | 128);
                            i += 2;
                        } else {
                            ix(63);
                            i = i7;
                        }
                    } else {
                        ix((charAt2 >> '\f') | 224);
                        ix(((charAt2 >> 6) & 63) | 128);
                        ix((charAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public st st(int i) {
        if (i < 128) {
            ix(i);
        } else if (i < 2048) {
            ix((i >> 6) | 192);
            ix((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                ix(63);
            } else {
                ix((i >> 12) | 224);
                ix(((i >> 6) & 63) | 128);
                ix((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            ix((i >> 18) | 240);
            ix(((i >> 12) & 63) | 128);
            ix(((i >> 6) & 63) | 128);
            ix((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public st st(String str, int i, int i2, Charset charset) {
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
                if (charset.equals(m.st)) {
                    return st(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return ix(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }
}
