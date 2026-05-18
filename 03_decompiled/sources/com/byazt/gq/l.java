package com.byazt.gq;

import com.byazt.jk.k;
import com.tencent.smtt.sdk.TbsListener;
import com.tianmu.http.constant.HttpConstant;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 277, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class l implements Closeable, Flushable {
    public final com.byazt.jk.k ix;
    public final com.byazt.jk.re st;

    @com.byazt.od.st(st = {0, 1, 277, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st extends ab {
        public final com.byazt.iq.eb ix;
        public final String k;
        public final String l;
        public final k.l st;

        @Override // com.byazt.gq.ab
        public long ix() {
            try {
                String str = this.k;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.byazt.gq.ab
        public com.byazt.iq.eb l() {
            return this.ix;
        }

        @Override // com.byazt.gq.ab
        public jf st() {
            String str = this.l;
            if (str != null) {
                return jf.st(str);
            }
            return null;
        }
    }

    private void st(k.st stVar) {
        if (stVar != null) {
            try {
                stVar.l();
            } catch (IOException unused) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.ix.close();
    }

    public void delete() throws IOException {
        this.ix.delete();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.ix.flush();
    }

    public void update(z zVar, z zVar2) {
        k.st stVar;
        ix ixVar = new ix(zVar2);
        try {
            stVar = ((st) zVar.dm()).st.st();
            if (stVar != null) {
                try {
                    ixVar.st(stVar);
                    stVar.ix();
                } catch (IOException unused) {
                    st(stVar);
                }
            }
        } catch (IOException unused2) {
            stVar = null;
        }
    }

    @com.byazt.od.st(st = {0, 1, 277, 877})
    public static final class ix {
        public final String dm;
        public final String eb;
        public final f k;
        public final String l;
        public final f lg;
        public final iy m;
        public final int mi;
        public final x re;
        public final long sl;
        public final long v;
        public static final String st = com.byazt.wt.eb.ix().l() + "-Sent-Millis";
        public static final String ix = com.byazt.wt.eb.ix().l() + "-Received-Millis";

        public ix(z zVar) {
            this.l = zVar.st().st().toString();
            this.k = com.byazt.dt.eb.ix(zVar);
            this.eb = zVar.st().ix();
            this.re = zVar.ix();
            this.mi = zVar.l();
            this.dm = zVar.eb();
            this.lg = zVar.mi();
            this.m = zVar.re();
            this.v = zVar.t();
            this.sl = zVar.ax();
        }

        public void st(k.st stVar) throws IOException {
            com.byazt.iq.k st2 = com.byazt.iq.sl.st(stVar.st(0));
            st2.ix(this.l).lg(10);
            st2.ix(this.eb).lg(10);
            st2.sl(this.k.st()).lg(10);
            int st3 = this.k.st();
            for (int i = 0; i < st3; i++) {
                st2.ix(this.k.st(i)).ix(": ").ix(this.k.ix(i)).lg(10);
            }
            st2.ix(new com.byazt.dt.v(this.re, this.mi, this.dm).toString()).lg(10);
            st2.sl(this.lg.st() + 2).lg(10);
            int st4 = this.lg.st();
            for (int i2 = 0; i2 < st4; i2++) {
                st2.ix(this.lg.st(i2)).ix(": ").ix(this.lg.ix(i2)).lg(10);
            }
            st2.ix(st).ix(": ").sl(this.v).lg(10);
            st2.ix(ix).ix(": ").sl(this.sl).lg(10);
            if (st()) {
                st2.lg(10);
                st2.ix(this.m.ix().st()).lg(10);
                st(st2, this.m.l());
                st(st2, this.m.k());
                st2.ix(this.m.st().st()).lg(10);
            }
            st2.close();
        }

        private boolean st() {
            return this.l.startsWith(HttpConstant.HTTPS);
        }

        private void st(com.byazt.iq.k kVar, List<Certificate> list) throws IOException {
            try {
                kVar.sl(list.size()).lg(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    kVar.ix(com.byazt.iq.re.st(list.get(i).getEncoded()).ix()).lg(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }
    }
}
