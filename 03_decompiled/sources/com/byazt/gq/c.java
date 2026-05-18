package com.byazt.gq;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 277, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class c implements eb {
    public e eb;
    public final com.byazt.dt.m ix;
    public final boolean k;
    public final dw l;
    public boolean re;
    public final p st;

    @com.byazt.od.st(st = {0, 1, 277, 529})
    public final class st extends com.byazt.jj.ix {
        public final re l;

        public st(re reVar) {
            super("OkHttp %s", c.this.dm());
            this.l = reVar;
        }

        public void ix() {
            qj qjVar;
            dw dwVar = c.this.l;
            if (dwVar == null || (qjVar = dwVar.re) == null) {
                return;
            }
            qjVar.v();
        }

        @Override // com.byazt.jj.ix
        public void l() {
            qj qjVar;
            boolean z = false;
            try {
                try {
                    try {
                        dw dwVar = c.this.l;
                        if (dwVar != null && (qjVar = dwVar.re) != null) {
                            qjVar.st();
                        }
                        z lg = c.this.lg();
                        try {
                            if (c.this.ix.ix()) {
                                this.l.st(c.this, new IOException("Canceled"));
                            } else {
                                this.l.st(c.this, lg);
                            }
                            if (lg.l == 0) {
                                throw new IOException(lg.k);
                            }
                        } catch (IOException e) {
                            e = e;
                            z = true;
                            if (z) {
                                com.byazt.wt.eb.ix().st(4, "Callback failure for " + c.this.mi(), e);
                            } else {
                                c.this.eb.st(c.this, e);
                                this.l.st(c.this, e);
                            }
                            c.this.st.q().ix(this);
                        }
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    c.this.eb.st(c.this, new IOException(e3));
                    this.l.st(c.this, new IOException(e3));
                }
                c.this.st.q().ix(this);
            } catch (Throwable th) {
                c.this.st.q().ix(this);
                throw th;
            }
        }

        public String st() {
            return c.this.l.st().mi();
        }
    }

    private c(p pVar, dw dwVar, boolean z) {
        this.st = pVar;
        this.l = dwVar;
        this.k = z;
        this.ix = new com.byazt.dt.m(pVar, z);
    }

    private void m() {
        this.ix.st(com.byazt.wt.eb.ix().st("response.body().close()"));
    }

    public String dm() {
        return this.l.st().t();
    }

    @Override // com.byazt.gq.eb
    public z ix() throws IOException {
        synchronized (this) {
            if (this.re) {
                throw new IllegalStateException("Already Executed");
            }
            this.re = true;
        }
        m();
        try {
            try {
                qj qjVar = this.l.re;
                if (qjVar != null) {
                    qjVar.st();
                }
                this.st.q().st(this);
                z lg = lg();
                if (lg == null) {
                    throw new IOException("Canceled");
                }
                if (lg.l == 0) {
                    throw new IOException(lg.k);
                }
                this.st.q().ix(this);
                return lg;
            } catch (IOException e) {
                this.eb.st(this, e);
                this.st.q().ix(this);
                return null;
            } catch (Exception e2) {
                this.eb.st(this, new IOException(e2));
                this.st.q().ix(this);
                return null;
            }
        } catch (Throwable th) {
            this.st.q().ix(this);
            throw th;
        }
    }

    @Override // com.byazt.gq.eb
    public boolean k() {
        return this.ix.ix();
    }

    @Override // com.byazt.gq.eb
    public void l() {
        this.ix.st();
    }

    public z lg() throws IOException {
        ArrayList arrayList = new ArrayList(this.st.i());
        arrayList.add(this.ix);
        arrayList.add(new com.byazt.dt.st(this.st.re()));
        arrayList.add(new com.byazt.jk.st(this.st.mi()));
        arrayList.add(new com.byazt.jg.st(this.st));
        if (!this.k) {
            arrayList.addAll(this.st.p());
        }
        arrayList.add(new com.byazt.dt.ix(this.k));
        return new com.byazt.dt.mi(arrayList, null, null, null, 0, this.l, this, this.eb, this.st.st(), this.st.ix(), this.st.l()).st(this.l);
    }

    public String mi() {
        StringBuilder sb = new StringBuilder();
        sb.append(k() ? "canceled " : "");
        sb.append(this.k ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb.append(" to ");
        sb.append(dm());
        return sb.toString();
    }

    @Override // com.byazt.gq.eb
    /* renamed from: re, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c eb() {
        return st(this.st, this.l, this.k);
    }

    public static c st(p pVar, dw dwVar, boolean z) {
        c cVar = new c(pVar, dwVar, z);
        cVar.eb = pVar.x().st(cVar);
        return cVar;
    }

    @Override // com.byazt.gq.eb
    public dw st() {
        return this.l;
    }

    @Override // com.byazt.gq.eb
    public void st(re reVar) {
        try {
            synchronized (this) {
                if (!this.re) {
                    this.re = true;
                } else {
                    throw new IllegalStateException("Already Executed");
                }
            }
            m();
            this.st.q().st(new st(reVar));
        } catch (Throwable th) {
            if (reVar != null) {
                reVar.st(this, new IOException(th.getMessage()));
            }
        }
    }
}
