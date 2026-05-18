package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class v implements q {
    public final Inflater ix;
    public boolean k;
    public int l;
    public final eb st;

    public v(eb ebVar, Inflater inflater) {
        if (ebVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.st = ebVar;
        this.ix = inflater;
    }

    private void l() throws IOException {
        int i = this.l;
        if (i == 0) {
            return;
        }
        int remaining = i - this.ix.getRemaining();
        this.l -= remaining;
        this.st.dm(remaining);
    }

    @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.k) {
            return;
        }
        this.ix.end();
        this.k = true;
        this.st.close();
    }

    public final boolean ix() throws IOException {
        if (!this.ix.needsInput()) {
            return false;
        }
        l();
        if (this.ix.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.st.eb()) {
            return true;
        }
        ek ekVar = this.st.l().st;
        int i = ekVar.l;
        int i2 = ekVar.ix;
        int i3 = i - i2;
        this.l = i3;
        this.ix.setInput(ekVar.st, i2, i3);
        return false;
    }

    @Override // com.byazt.iq.q
    public long st(l lVar, long j) throws IOException {
        boolean ix;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.k) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            ix = ix();
            try {
                ek eb = lVar.eb(1);
                int inflate = this.ix.inflate(eb.st, eb.l, (int) Math.min(j, 8192 - eb.l));
                if (inflate > 0) {
                    eb.l += inflate;
                    long j2 = inflate;
                    lVar.ix += j2;
                    return j2;
                }
                if (!this.ix.finished() && !this.ix.needsDictionary()) {
                }
                l();
                if (eb.ix != eb.l) {
                    return -1L;
                }
                lVar.st = eb.ix();
                e.st(eb);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!ix);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.byazt.iq.q
    public g st() {
        return this.st.st();
    }
}
