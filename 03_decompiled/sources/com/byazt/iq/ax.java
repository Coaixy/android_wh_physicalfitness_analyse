package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.Typography;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ax implements eb {
    public final q ix;
    public boolean l;
    public final l st = new l();

    public ax(q qVar) {
        if (qVar == null) {
            throw new NullPointerException("source == null");
        }
        this.ix = qVar;
    }

    @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.l) {
            return;
        }
        this.l = true;
        this.ix.close();
        this.st.f();
    }

    @Override // com.byazt.iq.eb
    public byte dm() throws IOException {
        st(1L);
        return this.st.dm();
    }

    @Override // com.byazt.iq.eb
    public String e() throws IOException {
        return eb(Long.MAX_VALUE);
    }

    @Override // com.byazt.iq.eb
    public boolean eb() throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        return this.st.eb() && this.ix.st(this.st, 8192L) == -1;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.l;
    }

    public boolean ix(long j) throws IOException {
        l lVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        do {
            lVar = this.st;
            if (lVar.ix >= j) {
                return true;
            }
        } while (this.ix.st(lVar, 8192L) != -1);
        return false;
    }

    @Override // com.byazt.iq.eb
    public byte[] iy() throws IOException {
        this.st.st(this.ix);
        return this.st.iy();
    }

    @Override // com.byazt.iq.eb
    public l l() {
        return this.st;
    }

    @Override // com.byazt.iq.eb
    public short lg() throws IOException {
        st(2L);
        return this.st.lg();
    }

    @Override // com.byazt.iq.eb
    public int m() throws IOException {
        st(4L);
        return this.st.m();
    }

    @Override // com.byazt.iq.eb
    public byte[] mi(long j) throws IOException {
        st(j);
        return this.st.mi(j);
    }

    @Override // com.byazt.iq.eb
    public InputStream re() {
        return new InputStream() { // from class: com.byazt.iq.ax.1
            @Override // java.io.InputStream
            public int available() throws IOException {
                ax axVar = ax.this;
                if (axVar.l) {
                    throw new IOException("closed");
                }
                return (int) Math.min(axVar.st.ix, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                ax.this.close();
            }

            @Override // java.io.InputStream
            public int read() throws IOException {
                ax axVar = ax.this;
                if (axVar.l) {
                    throw new IOException("closed");
                }
                l lVar = axVar.st;
                if (lVar.ix == 0 && axVar.ix.st(lVar, 8192L) == -1) {
                    return -1;
                }
                return ax.this.st.dm() & 255;
            }

            public String toString() {
                return ax.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (!ax.this.l) {
                    jf.st(bArr.length, i, i2);
                    ax axVar = ax.this;
                    l lVar = axVar.st;
                    if (lVar.ix == 0 && axVar.ix.st(lVar, 8192L) == -1) {
                        return -1;
                    }
                    return ax.this.st.st(bArr, i, i2);
                }
                throw new IOException("closed");
            }
        };
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        l lVar = this.st;
        if (lVar.ix == 0 && this.ix.st(lVar, 8192L) == -1) {
            return -1;
        }
        return this.st.read(byteBuffer);
    }

    @Override // com.byazt.iq.eb
    public int sl() throws IOException {
        st(4L);
        return this.st.sl();
    }

    @Override // com.byazt.iq.q
    public long st(l lVar, long j) throws IOException {
        if (lVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        l lVar2 = this.st;
        if (lVar2.ix == 0 && this.ix.st(lVar2, 8192L) == -1) {
            return -1L;
        }
        return this.st.st(lVar, Math.min(j, this.st.ix));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r2)));
     */
    @Override // com.byazt.iq.eb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long t() throws java.io.IOException {
        /*
            r5 = this;
            r0 = 1
            r5.st(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r5.ix(r2)
            if (r2 == 0) goto L48
            com.byazt.iq.l r2 = r5.st
            long r3 = (long) r0
            byte r2 = r2.ix(r3)
            r3 = 48
            if (r2 < r3) goto L1e
            r3 = 57
            if (r2 <= r3) goto L2f
        L1e:
            r3 = 97
            if (r2 < r3) goto L26
            r3 = 102(0x66, float:1.43E-43)
            if (r2 <= r3) goto L2f
        L26:
            r3 = 65
            if (r2 < r3) goto L31
            r3 = 70
            if (r2 <= r3) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L6
        L31:
            if (r0 == 0) goto L34
            goto L48
        L34:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.Byte r1 = java.lang.Byte.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was %#x"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1)
            throw r0
        L48:
            com.byazt.iq.l r0 = r5.st
            long r0 = r0.t()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iq.ax.t():long");
    }

    public String toString() {
        return "buffer(" + this.ix + ")";
    }

    @Override // com.byazt.iq.eb
    public short v() throws IOException {
        st(2L);
        return this.st.v();
    }

    @Override // com.byazt.iq.eb
    public re l(long j) throws IOException {
        st(j);
        return this.st.l(j);
    }

    @Override // com.byazt.iq.eb
    public void dm(long j) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            l lVar = this.st;
            if (lVar.ix == 0 && this.ix.st(lVar, 8192L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j, this.st.ix());
            this.st.dm(min);
            j -= min;
        }
    }

    @Override // com.byazt.iq.eb
    public String eb(long j) throws IOException {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            long st = st((byte) 10, 0L, j2);
            if (st != -1) {
                return this.st.re(st);
            }
            if (j2 < Long.MAX_VALUE && ix(j2) && this.st.ix(j2 - 1) == 13 && ix(1 + j2) && this.st.ix(j2) == 10) {
                return this.st.re(j2);
            }
            l lVar = new l();
            l lVar2 = this.st;
            lVar2.st(lVar, 0L, Math.min(32L, lVar2.ix()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.st.ix(), j) + " content=" + lVar.ax().eb() + Typography.ellipsis);
        }
        throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
    }

    @Override // com.byazt.iq.eb
    public void st(long j) throws IOException {
        if (!ix(j)) {
            throw new EOFException();
        }
    }

    @Override // com.byazt.iq.eb
    public void st(byte[] bArr) throws IOException {
        try {
            st(bArr.length);
            this.st.st(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                l lVar = this.st;
                long j = lVar.ix;
                if (j > 0) {
                    int st = lVar.st(bArr, i, (int) j);
                    if (st == -1) {
                        throw new AssertionError();
                    }
                    i += st;
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // com.byazt.iq.eb
    public String st(Charset charset) throws IOException {
        if (charset != null) {
            this.st.st(this.ix);
            return this.st.st(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.byazt.iq.eb
    public long st(byte b) throws IOException {
        return st(b, 0L, Long.MAX_VALUE);
    }

    public long st(byte b, long j, long j2) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long st = this.st.st(b, j, j2);
            if (st == -1) {
                l lVar = this.st;
                long j3 = lVar.ix;
                if (j3 >= j2 || this.ix.st(lVar, 8192L) == -1) {
                    break;
                }
                j = Math.max(j, j3);
            } else {
                return st;
            }
        }
        return -1L;
    }

    @Override // com.byazt.iq.eb
    public boolean st(long j, re reVar) throws IOException {
        return st(j, reVar, 0, reVar.mi());
    }

    public boolean st(long j, re reVar, int i, int i2) throws IOException {
        if (!this.l) {
            if (j < 0 || i < 0 || i2 < 0 || reVar.mi() - i < i2) {
                return false;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = i3 + j;
                if (!ix(1 + j2) || this.st.ix(j2) != reVar.st(i + i3)) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.byazt.iq.q
    public g st() {
        return this.ix.st();
    }
}
