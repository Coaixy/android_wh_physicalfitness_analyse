package com.byazt.cn;

import com.byazt.cn.k;
import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class m implements Closeable {
    public static final Logger ix = Logger.getLogger(eb.class.getName());
    public final com.byazt.iq.l eb;
    public final boolean k;
    public final com.byazt.iq.k l;
    public boolean mi;
    public int re;
    public final k.ix st;

    public m(com.byazt.iq.k kVar, boolean z) {
        this.l = kVar;
        this.k = z;
        com.byazt.iq.l lVar = new com.byazt.iq.l();
        this.eb = lVar;
        this.st = new k.ix(lVar);
        this.re = 16384;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.mi = true;
        this.l.close();
    }

    public synchronized void ix() throws IOException {
        if (this.mi) {
            throw new IOException("closed");
        }
        this.l.flush();
    }

    public int l() {
        return this.re;
    }

    public synchronized void st() throws IOException {
        try {
            if (this.mi) {
                throw new IOException("closed");
            }
            if (this.k) {
                Logger logger = ix;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(com.byazt.jj.l.st(">> CONNECTION %s", eb.st.eb()));
                }
                this.l.l(eb.st.dm());
                this.l.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void ix(ax axVar) throws IOException {
        try {
            if (!this.mi) {
                int i = 0;
                st(0, axVar.ix() * 6, (byte) 4, (byte) 0);
                while (i < 10) {
                    if (axVar.st(i)) {
                        this.l.dm(i == 4 ? 3 : i == 7 ? 4 : i);
                        this.l.mi(axVar.ix(i));
                    }
                    i++;
                }
                this.l.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void st(ax axVar) throws IOException {
        try {
            if (!this.mi) {
                this.re = axVar.k(this.re);
                if (axVar.l() != -1) {
                    this.st.st(axVar.l());
                }
                st(0, 0, (byte) 4, (byte) 1);
                this.l.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void ix(int i, long j) throws IOException {
        while (j > 0) {
            int min = (int) Math.min(this.re, j);
            long j2 = min;
            j -= j2;
            st(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.l.a_(this.eb, j2);
        }
    }

    public synchronized void st(int i, int i2, List<l> list) throws IOException {
        if (!this.mi) {
            this.st.st(list);
            long ix2 = this.eb.ix();
            int min = (int) Math.min(this.re - 4, ix2);
            long j = min;
            st(i, min + 4, (byte) 5, ix2 == j ? (byte) 4 : (byte) 0);
            this.l.mi(i2 & Integer.MAX_VALUE);
            this.l.a_(this.eb, j);
            if (ix2 > j) {
                ix(i, ix2 - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void st(boolean z, int i, int i2, List<l> list) throws IOException {
        if (!this.mi) {
            st(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void st(int i, ix ixVar) throws IOException {
        if (!this.mi) {
            if (ixVar.mi != -1) {
                st(i, 4, (byte) 3, (byte) 0);
                this.l.mi(ixVar.mi);
                this.l.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void st(boolean z, int i, com.byazt.iq.l lVar, int i2) throws IOException {
        if (!this.mi) {
            st(i, z ? (byte) 1 : (byte) 0, lVar, i2);
        } else {
            throw new IOException("closed");
        }
    }

    public void st(int i, byte b, com.byazt.iq.l lVar, int i2) throws IOException {
        st(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.l.a_(lVar, i2);
        }
    }

    public synchronized void st(boolean z, int i, int i2) throws IOException {
        if (!this.mi) {
            st(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.l.mi(i);
            this.l.mi(i2);
            this.l.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void st(int i, ix ixVar, byte[] bArr) throws IOException {
        try {
            if (!this.mi) {
                if (ixVar.mi != -1) {
                    st(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.l.mi(i);
                    this.l.mi(ixVar.mi);
                    if (bArr.length > 0) {
                        this.l.l(bArr);
                    }
                    this.l.flush();
                } else {
                    throw eb.st("errorCode.httpCode == -1", new Object[0]);
                }
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void st(int i, long j) throws IOException {
        if (this.mi) {
            throw new IOException("closed");
        }
        if (j != 0 && j <= 2147483647L) {
            st(i, 4, (byte) 8, (byte) 0);
            this.l.mi((int) j);
            this.l.flush();
        } else {
            throw eb.st("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
    }

    public void st(int i, int i2, byte b, byte b2) throws IOException {
        Logger logger = ix;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(eb.st(false, i, i2, b, b2));
        }
        int i3 = this.re;
        if (i2 > i3) {
            throw eb.st("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) == 0) {
            st(this.l, i2);
            this.l.lg(b & 255);
            this.l.lg(b2 & 255);
            this.l.mi(i & Integer.MAX_VALUE);
            return;
        }
        throw eb.st("reserved bit set: %s", Integer.valueOf(i));
    }

    private static void st(com.byazt.iq.k kVar, int i) throws IOException {
        kVar.lg((i >>> 16) & 255);
        kVar.lg((i >>> 8) & 255);
        kVar.lg(i & 255);
    }

    public void st(boolean z, int i, List<l> list) throws IOException {
        if (!this.mi) {
            this.st.st(list);
            long ix2 = this.eb.ix();
            int min = (int) Math.min(this.re, ix2);
            long j = min;
            byte b = ix2 == j ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            st(i, min, (byte) 1, b);
            this.l.a_(this.eb, j);
            if (ix2 > j) {
                ix(i, ix2 - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
