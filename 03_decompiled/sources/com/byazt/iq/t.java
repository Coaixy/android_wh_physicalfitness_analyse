package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.nio.ByteBuffer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class t implements k {
    public final f ix;
    public boolean l;
    public final l st = new l();

    public t(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.ix = fVar;
    }

    @Override // com.byazt.iq.f
    public void a_(l lVar, long j) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        this.st.a_(lVar, j);
        jf();
    }

    @Override // com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.l) {
            return;
        }
        try {
            l lVar = this.st;
            long j = lVar.ix;
            if (j > 0) {
                this.ix.a_(lVar, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.ix.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.l = true;
        if (th != null) {
            jf.st(th);
        }
    }

    @Override // com.byazt.iq.k
    public k dm(int i) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        this.st.dm(i);
        return jf();
    }

    @Override // com.byazt.iq.k, com.byazt.iq.f, java.io.Flushable
    public void flush() throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        l lVar = this.st;
        long j = lVar.ix;
        if (j > 0) {
            this.ix.a_(lVar, j);
        }
        this.ix.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.l;
    }

    @Override // com.byazt.iq.k
    public k ix(re reVar) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        this.st.ix(reVar);
        return jf();
    }

    @Override // com.byazt.iq.k
    public k jf() throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        long mi = this.st.mi();
        if (mi > 0) {
            this.ix.a_(this.st, mi);
        }
        return this;
    }

    @Override // com.byazt.iq.k
    public l l() {
        return this.st;
    }

    @Override // com.byazt.iq.k
    public k lg(int i) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        this.st.lg(i);
        return jf();
    }

    @Override // com.byazt.iq.k
    public k mi(int i) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        this.st.mi(i);
        return jf();
    }

    @Override // com.byazt.iq.k
    public k sl(long j) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        this.st.sl(j);
        return jf();
    }

    @Override // com.byazt.iq.f
    public g st() {
        return this.ix.st();
    }

    public String toString() {
        return "buffer(" + this.ix + ")";
    }

    @Override // com.byazt.iq.k
    public k v(long j) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        this.st.v(j);
        return jf();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        int write = this.st.write(byteBuffer);
        jf();
        return write;
    }

    @Override // com.byazt.iq.k
    public k l(byte[] bArr) throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        this.st.l(bArr);
        return jf();
    }

    @Override // com.byazt.iq.k
    public k ix(String str) throws IOException {
        if (!this.l) {
            this.st.ix(str);
            return jf();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.byazt.iq.k
    public k l(byte[] bArr, int i, int i2) throws IOException {
        if (!this.l) {
            this.st.l(bArr, i, i2);
            return jf();
        }
        throw new IllegalStateException("closed");
    }
}
