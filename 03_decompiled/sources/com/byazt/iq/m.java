package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class m implements q {
    public final eb ix;
    public final v k;
    public final Inflater l;
    public int st = 0;
    public final CRC32 eb = new CRC32();

    public m(q qVar) {
        if (qVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.l = inflater;
        eb st = sl.st(qVar);
        this.ix = st;
        this.k = new v(st, inflater);
    }

    private void ix() throws IOException {
        this.ix.st(10L);
        byte ix = this.ix.l().ix(3L);
        boolean z = ((ix >> 1) & 1) == 1;
        if (z) {
            st(this.ix.l(), 0L, 10L);
        }
        st("ID1ID2", 8075, this.ix.lg());
        this.ix.dm(8L);
        if (((ix >> 2) & 1) == 1) {
            this.ix.st(2L);
            if (z) {
                st(this.ix.l(), 0L, 2L);
            }
            long v = this.ix.l().v();
            this.ix.st(v);
            if (z) {
                st(this.ix.l(), 0L, v);
            }
            this.ix.dm(v);
        }
        if (((ix >> 3) & 1) == 1) {
            long st = this.ix.st((byte) 0);
            if (st == -1) {
                throw new EOFException();
            }
            if (z) {
                st(this.ix.l(), 0L, st + 1);
            }
            this.ix.dm(st + 1);
        }
        if (((ix >> 4) & 1) == 1) {
            long st2 = this.ix.st((byte) 0);
            if (st2 == -1) {
                throw new EOFException();
            }
            if (z) {
                st(this.ix.l(), 0L, st2 + 1);
            }
            this.ix.dm(st2 + 1);
        }
        if (z) {
            st("FHCRC", this.ix.v(), (short) this.eb.getValue());
            this.eb.reset();
        }
    }

    private void l() throws IOException {
        st("CRC", this.ix.sl(), (int) this.eb.getValue());
        st("ISIZE", this.ix.sl(), (int) this.l.getBytesWritten());
    }

    @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.k.close();
    }

    @Override // com.byazt.iq.q
    public long st(l lVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return 0L;
        }
        if (this.st == 0) {
            ix();
            this.st = 1;
        }
        if (this.st == 1) {
            long j2 = lVar.ix;
            long st = this.k.st(lVar, j);
            if (st != -1) {
                st(lVar, j2, st);
                return st;
            }
            this.st = 2;
        }
        if (this.st == 2) {
            l();
            this.st = 3;
            if (!this.ix.eb()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.byazt.iq.q
    public g st() {
        return this.ix.st();
    }

    private void st(l lVar, long j, long j2) {
        ek ekVar = lVar.st;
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
            int min = (int) Math.min(ekVar.l - r6, j2);
            this.eb.update(ekVar.st, (int) (ekVar.ix + j), min);
            j2 -= min;
            ekVar = ekVar.re;
            j = 0;
        }
    }

    private void st(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
