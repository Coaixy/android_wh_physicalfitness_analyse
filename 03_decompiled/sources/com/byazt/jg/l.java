package com.byazt.jg;

import com.byazt.cn.mi;
import com.byazt.gq.dw;
import com.byazt.gq.e;
import com.byazt.gq.g;
import com.byazt.gq.iy;
import com.byazt.gq.lg;
import com.byazt.gq.m;
import com.byazt.gq.p;
import com.byazt.gq.q;
import com.byazt.gq.v;
import com.byazt.gq.wy;
import com.byazt.gq.x;
import com.byazt.gq.z;
import com.byazt.iq.sl;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

@com.byazt.od.st(st = {0, 1, 742, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l extends mi.ix implements lg {
    public com.byazt.iq.eb ax;
    public final wy dm;
    public com.byazt.iq.k ek;
    public int ix;
    public Socket lg;
    public Socket m;
    public final m mi;
    public x sl;
    public boolean st;
    public com.byazt.cn.mi t;
    public iy v;
    public int l = 1;
    public final List<Reference<mi>> k = new ArrayList();
    public long eb = Long.MAX_VALUE;

    public l(m mVar, wy wyVar) {
        this.mi = mVar;
        this.dm = wyVar;
    }

    private dw re() {
        return new dw.st().st(this.dm.st().st()).st("Host", com.byazt.jj.l.st(this.dm.st().st(), true)).st("Proxy-Connection", HttpHeaders.KEEP_ALIVE).st("User-Agent", com.byazt.jj.k.st()).st();
    }

    public boolean eb() {
        return this.t != null;
    }

    public void ix() {
        com.byazt.jj.l.st(this.lg);
    }

    public iy k() {
        return this.v;
    }

    public Socket l() {
        return this.m;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r16, int r17, int r18, boolean r19, com.byazt.gq.eb r20, com.byazt.gq.e r21) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jg.l.st(int, int, int, boolean, com.byazt.gq.eb, com.byazt.gq.e):void");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.dm.st().st().mi());
        sb.append(":");
        sb.append(this.dm.st().st().dm());
        sb.append(", proxy=");
        sb.append(this.dm.ix());
        sb.append(" hostAddress=");
        sb.append(this.dm.l());
        sb.append(" cipherSuite=");
        iy iyVar = this.v;
        sb.append(iyVar != null ? iyVar.ix() : "none");
        sb.append(" protocol=");
        sb.append(this.sl);
        sb.append('}');
        return sb.toString();
    }

    private void st(int i, int i2, int i3, com.byazt.gq.eb ebVar, e eVar) throws IOException {
        dw re = re();
        q st = re.st();
        for (int i4 = 0; i4 < 21; i4++) {
            st(i, i2, ebVar, eVar);
            re = st(i2, i3, re, st);
            if (re == null) {
                return;
            }
            com.byazt.jj.l.st(this.lg);
            this.lg = null;
            this.ek = null;
            this.ax = null;
        }
    }

    private void st(int i, int i2, com.byazt.gq.eb ebVar, e eVar) throws IOException {
        Proxy ix = this.dm.ix();
        Socket createSocket = (ix.type() == Proxy.Type.DIRECT || ix.type() == Proxy.Type.HTTP) ? this.dm.st().l().createSocket() : new Socket(ix);
        this.lg = createSocket;
        createSocket.setSoTimeout(i2);
        try {
            com.byazt.wt.eb.ix().st(this.lg, this.dm.l(), i);
            try {
                this.ax = sl.st(sl.ix(this.lg));
                this.ek = sl.st(sl.st(this.lg));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.dm.l());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private void st(ix ixVar, com.byazt.gq.eb ebVar, e eVar) throws IOException {
        if (this.dm.st().lg() == null) {
            this.sl = x.HTTP_1_1;
            this.m = this.lg;
            return;
        }
        st(ixVar);
        try {
            if (this.sl == x.HTTP_2) {
                this.m.setSoTimeout(0);
                com.byazt.cn.mi st = new mi.st(true).st(this.m, this.dm.st().st().mi(), this.ax, this.ek).st(this).st();
                this.t = st;
                st.l();
            }
        } catch (Throwable unused) {
        }
    }

    private void st(ix ixVar) throws IOException {
        SSLSocket sSLSocket;
        com.byazt.gq.st st = this.dm.st();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) st.lg().createSocket(this.lg, st.st().mi(), st.st().dm(), true);
            } catch (AssertionError e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            v st2 = ixVar.st(sSLSocket);
            if (st2.k()) {
                com.byazt.wt.eb.ix().st(sSLSocket, st.st().mi(), st.eb());
            }
            try {
                sSLSocket.startHandshake();
            } catch (Throwable unused) {
            }
            iy st3 = iy.st(sSLSocket.getSession());
            if (st.m().verify(st.st().mi(), sSLSocket.getSession())) {
                st.v().st(st.st().mi(), st3.l());
                String st4 = st2.k() ? com.byazt.wt.eb.ix().st(sSLSocket) : null;
                this.m = sSLSocket;
                this.ax = sl.st(sl.ix(sSLSocket));
                this.ek = sl.st(sl.st(this.m));
                this.v = st3;
                this.sl = st4 != null ? x.st(st4) : x.HTTP_1_1;
                com.byazt.wt.eb.ix().ix(sSLSocket);
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) st3.l().get(0);
            throw new SSLPeerUnverifiedException("Hostname " + st.st().mi() + " not verified:\n    certificate: " + com.byazt.gq.mi.st((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + com.byazt.wd.eb.st(x509Certificate));
        } catch (AssertionError e2) {
            e = e2;
            if (!com.byazt.jj.l.st(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                com.byazt.wt.eb.ix().ix(sSLSocket2);
            }
            com.byazt.jj.l.st((Socket) sSLSocket2);
            throw th;
        }
    }

    private dw st(int i, int i2, dw dwVar, q qVar) throws IOException {
        String str = "CONNECT " + com.byazt.jj.l.st(qVar, true) + " HTTP/1.1";
        while (true) {
            com.byazt.pb.st stVar = new com.byazt.pb.st(null, null, this.ax, this.ek);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.ax.st().st(i, timeUnit);
            this.ek.st().st(i2, timeUnit);
            stVar.st(dwVar.l(), str);
            stVar.ix();
            z st = stVar.st(false).st(dwVar).st();
            long st2 = com.byazt.dt.eb.st(st);
            if (st2 == -1) {
                st2 = 0;
            }
            com.byazt.iq.q ix = stVar.ix(st2);
            com.byazt.jj.l.ix(ix, Integer.MAX_VALUE, timeUnit);
            ix.close();
            int l = st.l();
            if (l == 200) {
                if (this.ax.l().eb() && this.ek.l().eb()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (l == 407) {
                dw st3 = this.dm.st().k().st(this.dm, st);
                if (st3 != null) {
                    if ("close".equalsIgnoreCase(st.st("Connection"))) {
                        return st3;
                    }
                    dwVar = st3;
                } else {
                    throw new IOException("Failed to authenticate with proxy");
                }
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + st.l());
            }
        }
    }

    public boolean st(com.byazt.gq.st stVar, wy wyVar) {
        if (this.k.size() >= this.l || this.st || !com.byazt.jj.st.st.st(this.dm.st(), stVar)) {
            return false;
        }
        if (stVar.st().mi().equals(st().st().st().mi())) {
            return true;
        }
        if (this.t == null || wyVar == null) {
            return false;
        }
        Proxy.Type type = wyVar.ix().type();
        Proxy.Type type2 = Proxy.Type.DIRECT;
        if (type != type2 || this.dm.ix().type() != type2 || !this.dm.l().equals(wyVar.l()) || wyVar.st().m() != com.byazt.wd.eb.st || !st(stVar.st())) {
            return false;
        }
        try {
            stVar.v().st(stVar.st().mi(), k().l());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean st(q qVar) {
        if (qVar.dm() != this.dm.st().st().dm()) {
            return false;
        }
        if (qVar.mi().equals(this.dm.st().st().mi())) {
            return true;
        }
        return this.v != null && com.byazt.wd.eb.st.st(qVar.mi(), (X509Certificate) this.v.l().get(0));
    }

    public com.byazt.dt.l st(p pVar, g.st stVar, mi miVar) throws SocketException {
        if (this.t != null) {
            return new com.byazt.cn.re(pVar, stVar, miVar, this.t);
        }
        this.m.setSoTimeout(stVar.l());
        com.byazt.iq.g st = this.ax.st();
        long l = stVar.l();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        st.st(l, timeUnit);
        this.ek.st().st(stVar.k(), timeUnit);
        return new com.byazt.pb.st(pVar, miVar, this.ax, this.ek);
    }

    @Override // com.byazt.gq.lg
    public wy st() {
        return this.dm;
    }

    public boolean st(boolean z) {
        if (this.m.isClosed() || this.m.isInputShutdown() || this.m.isOutputShutdown()) {
            return false;
        }
        com.byazt.cn.mi miVar = this.t;
        if (miVar != null) {
            return !miVar.k();
        }
        if (z) {
            try {
                int soTimeout = this.m.getSoTimeout();
                try {
                    this.m.setSoTimeout(1);
                    return !this.ax.eb();
                } finally {
                    this.m.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.byazt.cn.mi.ix
    public void st(com.byazt.cn.lg lgVar) throws IOException {
        lgVar.st(com.byazt.cn.ix.REFUSED_STREAM);
    }

    @Override // com.byazt.cn.mi.ix
    public void st(com.byazt.cn.mi miVar) {
        synchronized (this.mi) {
            this.l = miVar.st();
        }
    }
}
