package com.byazt.pb;

import com.byazt.dt.dm;
import com.byazt.dt.v;
import com.byazt.gq.ab;
import com.byazt.gq.dw;
import com.byazt.gq.f;
import com.byazt.gq.p;
import com.byazt.gq.q;
import com.byazt.gq.z;
import com.byazt.iq.f;
import com.byazt.iq.g;
import com.byazt.iq.lg;
import com.byazt.iq.sl;
import com.byazt.jg.mi;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.ads.nativead.DetailedCreativeType;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 67, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st implements com.byazt.dt.l {
    public final mi ix;
    public final com.byazt.iq.k k;
    public final com.byazt.iq.eb l;
    public final p st;
    public int eb = 0;
    public long re = 262144;

    @com.byazt.od.st(st = {0, 1, 67, DetailedCreativeType.SMALL_IMG})
    public class eb extends AbstractC0245st {
        public long re;

        public eb(long j) throws IOException {
            super();
            this.re = j;
            if (j == 0) {
                st(true, (IOException) null);
            }
        }

        @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.ix) {
                return;
            }
            if (this.re != 0 && !com.byazt.jj.l.st(this, 100, TimeUnit.MILLISECONDS)) {
                st(false, (IOException) null);
            }
            this.ix = true;
        }

        @Override // com.byazt.pb.st.AbstractC0245st, com.byazt.iq.q
        public long st(com.byazt.iq.l lVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.ix) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.re;
            if (j2 == 0) {
                return -1L;
            }
            long st = super.st(lVar, Math.min(j2, j));
            if (st == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                st(false, (IOException) protocolException);
                throw protocolException;
            }
            long j3 = this.re - st;
            this.re = j3;
            if (j3 == 0) {
                st(true, (IOException) null);
            }
            return st;
        }
    }

    @com.byazt.od.st(st = {0, 1, 67, 100})
    public final class ix implements f {
        public final lg ix;
        public boolean l;

        public ix() {
            this.ix = new lg(st.this.k.st());
        }

        @Override // com.byazt.iq.f
        public void a_(com.byazt.iq.l lVar, long j) throws IOException {
            if (this.l) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            st.this.k.v(j);
            st.this.k.ix("\r\n");
            st.this.k.a_(lVar, j);
            st.this.k.ix("\r\n");
        }

        @Override // com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.l) {
                return;
            }
            this.l = true;
            st.this.k.ix("0\r\n\r\n");
            st.this.st(this.ix);
            st.this.eb = 3;
        }

        @Override // com.byazt.iq.f, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.l) {
                return;
            }
            st.this.k.flush();
        }

        @Override // com.byazt.iq.f
        public g st() {
            return this.ix;
        }
    }

    @com.byazt.od.st(st = {0, 1, 67, 68})
    public final class k implements f {
        public final lg ix;
        public long k;
        public boolean l;

        public k(long j) {
            this.ix = new lg(st.this.k.st());
            this.k = j;
        }

        @Override // com.byazt.iq.f
        public void a_(com.byazt.iq.l lVar, long j) throws IOException {
            if (this.l) {
                throw new IllegalStateException("closed");
            }
            com.byazt.jj.l.st(lVar.ix(), 0L, j);
            if (j <= this.k) {
                st.this.k.a_(lVar, j);
                this.k -= j;
            } else {
                throw new ProtocolException("expected " + this.k + " bytes but received " + j);
            }
        }

        @Override // com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.l) {
                return;
            }
            this.l = true;
            if (this.k > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            st.this.st(this.ix);
            st.this.eb = 3;
        }

        @Override // com.byazt.iq.f, java.io.Flushable
        public void flush() throws IOException {
            if (this.l) {
                return;
            }
            st.this.k.flush();
        }

        @Override // com.byazt.iq.f
        public g st() {
            return this.ix;
        }
    }

    @com.byazt.od.st(st = {0, 1, 67, 69})
    public class l extends AbstractC0245st {
        public boolean dm;
        public long mi;
        public final q re;

        public l(q qVar) {
            super();
            this.mi = -1L;
            this.dm = true;
            this.re = qVar;
        }

        private void ix() throws IOException {
            if (this.mi != -1) {
                st.this.l.e();
            }
            try {
                this.mi = st.this.l.t();
                String trim = st.this.l.e().trim();
                if (this.mi < 0 || !(trim.isEmpty() || trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.mi + trim + "\"");
                }
                if (this.mi == 0) {
                    this.dm = false;
                    com.byazt.dt.eb.st(st.this.st.re(), this.re, st.this.k());
                    st(true, (IOException) null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.ix) {
                return;
            }
            if (this.dm && !com.byazt.jj.l.st(this, 100, TimeUnit.MILLISECONDS)) {
                st(false, (IOException) null);
            }
            this.ix = true;
        }

        @Override // com.byazt.pb.st.AbstractC0245st, com.byazt.iq.q
        public long st(com.byazt.iq.l lVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.ix) {
                throw new IllegalStateException("closed");
            }
            if (!this.dm) {
                return -1L;
            }
            long j2 = this.mi;
            if (j2 == 0 || j2 == -1) {
                ix();
                if (!this.dm) {
                    return -1L;
                }
            }
            long st = super.st(lVar, Math.min(j, this.mi));
            if (st != -1) {
                this.mi -= st;
                return st;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            st(false, (IOException) protocolException);
            throw protocolException;
        }
    }

    @com.byazt.od.st(st = {0, 1, 67, 1034})
    public class re extends AbstractC0245st {
        public boolean re;

        public re() {
            super();
        }

        @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.ix) {
                return;
            }
            if (!this.re) {
                st(false, (IOException) null);
            }
            this.ix = true;
        }

        @Override // com.byazt.pb.st.AbstractC0245st, com.byazt.iq.q
        public long st(com.byazt.iq.l lVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.ix) {
                throw new IllegalStateException("closed");
            }
            if (this.re) {
                return -1L;
            }
            long st = super.st(lVar, j);
            if (st != -1) {
                return st;
            }
            this.re = true;
            st(true, (IOException) null);
            return -1L;
        }
    }

    @com.byazt.od.st(st = {0, 1, 67, 230})
    /* renamed from: com.byazt.pb.st$st, reason: collision with other inner class name */
    public abstract class AbstractC0245st implements com.byazt.iq.q {
        public boolean ix;
        public long l;
        public final lg st;

        private AbstractC0245st() {
            this.st = new lg(st.this.l.st());
            this.l = 0L;
        }

        @Override // com.byazt.iq.q
        public g st() {
            return this.st;
        }

        @Override // com.byazt.iq.q
        public long st(com.byazt.iq.l lVar, long j) throws IOException {
            try {
                long st = st.this.l.st(lVar, j);
                if (st > 0) {
                    this.l += st;
                }
                return st;
            } catch (IOException e) {
                st(false, e);
                throw e;
            }
        }

        public final void st(boolean z, IOException iOException) throws IOException {
            st stVar = st.this;
            int i = stVar.eb;
            if (i == 6) {
                return;
            }
            if (i == 5) {
                stVar.st(this.st);
                st stVar2 = st.this;
                stVar2.eb = 6;
                mi miVar = stVar2.ix;
                if (miVar != null) {
                    miVar.st(!z, stVar2, this.l, iOException);
                    return;
                }
                return;
            }
            throw new IllegalStateException("state: " + st.this.eb);
        }
    }

    public st(p pVar, mi miVar, com.byazt.iq.eb ebVar, com.byazt.iq.k kVar) {
        this.st = pVar;
        this.ix = miVar;
        this.l = ebVar;
        this.k = kVar;
    }

    private String mi() throws IOException {
        String eb2 = this.l.eb(this.re);
        this.re -= eb2.length();
        return eb2;
    }

    public f eb() {
        if (this.eb == 1) {
            this.eb = 2;
            return new ix();
        }
        throw new IllegalStateException("state: " + this.eb);
    }

    @Override // com.byazt.dt.l
    public void ix() throws IOException {
        this.k.flush();
    }

    public com.byazt.gq.f k() throws IOException {
        f.st stVar = new f.st();
        while (true) {
            String mi = mi();
            if (mi.length() == 0) {
                return stVar.st();
            }
            com.byazt.jj.st.st.st(stVar, mi);
        }
    }

    @Override // com.byazt.dt.l
    public void l() {
        com.byazt.jg.l ix2 = this.ix.ix();
        if (ix2 != null) {
            ix2.ix();
        }
    }

    public com.byazt.iq.q re() throws IOException {
        if (this.eb != 4) {
            throw new IllegalStateException("state: " + this.eb);
        }
        mi miVar = this.ix;
        if (miVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.eb = 5;
        miVar.k();
        return new re();
    }

    @Override // com.byazt.dt.l
    public com.byazt.iq.f st(dw dwVar, long j) {
        if ("chunked".equalsIgnoreCase(dwVar.st(HttpHeaders.TRANSFER_ENCODING))) {
            return eb();
        }
        if (j != -1) {
            return st(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public com.byazt.iq.q ix(long j) throws IOException {
        if (this.eb == 4) {
            this.eb = 5;
            return new eb(j);
        }
        throw new IllegalStateException("state: " + this.eb);
    }

    @Override // com.byazt.dt.l
    public void st(dw dwVar) throws IOException {
        st(dwVar.l(), com.byazt.dt.lg.st(dwVar, this.ix.ix().st().ix().type()));
    }

    @Override // com.byazt.dt.l
    public ab st(z zVar) throws IOException {
        String st = zVar.st("Content-Type");
        if (!com.byazt.dt.eb.l(zVar)) {
            return new dm(st, 0L, sl.st(ix(0L)));
        }
        if ("chunked".equalsIgnoreCase(zVar.st(HttpHeaders.TRANSFER_ENCODING))) {
            return new dm(st, -1L, sl.st(st(zVar.st().st())));
        }
        long st2 = com.byazt.dt.eb.st(zVar);
        if (st2 != -1) {
            return new dm(st, st2, sl.st(ix(st2)));
        }
        return new dm(st, -1L, sl.st(re()));
    }

    @Override // com.byazt.dt.l
    public void st() throws IOException {
        this.k.flush();
    }

    public void st(com.byazt.gq.f fVar, String str) throws IOException {
        if (this.eb == 0) {
            this.k.ix(str).ix("\r\n");
            int st = fVar.st();
            for (int i = 0; i < st; i++) {
                this.k.ix(fVar.st(i)).ix(": ").ix(fVar.ix(i)).ix("\r\n");
            }
            this.k.ix("\r\n");
            this.eb = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.eb);
    }

    @Override // com.byazt.dt.l
    public z.st st(boolean z) throws IOException {
        int i = this.eb;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.eb);
        }
        try {
            v st = v.st(mi());
            z.st st2 = new z.st().st(st.st).st(st.ix).st(st.l).st(k());
            if (z && st.ix == 100) {
                return null;
            }
            this.eb = 4;
            return st2;
        } catch (EOFException e) {
            IOException iOException = new IOException("unexpected end of stream on " + this.ix);
            iOException.initCause(e);
            throw iOException;
        }
    }

    public com.byazt.iq.f st(long j) {
        if (this.eb == 1) {
            this.eb = 2;
            return new k(j);
        }
        throw new IllegalStateException("state: " + this.eb);
    }

    public com.byazt.iq.q st(q qVar) throws IOException {
        if (this.eb == 4) {
            this.eb = 5;
            return new l(qVar);
        }
        throw new IllegalStateException("state: " + this.eb);
    }

    public void st(lg lgVar) {
        g st = lgVar.st();
        lgVar.st(g.l);
        st.re();
        st.eb();
    }
}
