package com.byazt.dt;

import com.byazt.gq.dw;
import com.byazt.gq.g;
import com.byazt.gq.gi;
import com.byazt.gq.p;
import com.byazt.gq.q;
import com.byazt.gq.wy;
import com.byazt.gq.z;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

@com.byazt.od.st(st = {0, 1, 1320, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class m implements g {
    public volatile boolean eb;
    public final boolean ix;
    public Object k;
    public com.byazt.jg.mi l;
    public final p st;

    public m(p pVar, boolean z) {
        this.st = pVar;
        this.ix = z;
    }

    public boolean ix() {
        return this.eb;
    }

    public void st() {
        this.eb = true;
        com.byazt.jg.mi miVar = this.l;
        if (miVar != null) {
            miVar.eb();
        }
    }

    public void st(Object obj) {
        this.k = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006e  */
    @Override // com.byazt.gq.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byazt.gq.z st(com.byazt.gq.g.st r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.dt.m.st(com.byazt.gq.g$st):com.byazt.gq.z");
    }

    private com.byazt.gq.st st(q qVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        com.byazt.gq.mi miVar;
        if (qVar.k()) {
            sSLSocketFactory = this.st.m();
            hostnameVerifier = this.st.v();
            miVar = this.st.sl();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            miVar = null;
        }
        return new com.byazt.gq.st(qVar.mi(), qVar.dm(), this.st.dm(), this.st.lg(), sSLSocketFactory, hostnameVerifier, miVar, this.st.ax(), this.st.k(), this.st.g(), this.st.jf(), this.st.eb());
    }

    private boolean st(IOException iOException, boolean z, dw dwVar) {
        this.l.st(iOException);
        if (this.st.f()) {
            return !(z && (dwVar.k() instanceof sl)) && st(iOException, z) && this.l.re();
        }
        return false;
    }

    private boolean st(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private dw st(z zVar) throws IOException {
        String st;
        q l;
        Proxy k;
        if (zVar != null) {
            com.byazt.jg.l ix = this.l.ix();
            wy st2 = ix != null ? ix.st() : null;
            int l2 = zVar.l();
            String ix2 = zVar.st().ix();
            if (l2 == 307 || l2 == 308) {
                if (!ix2.equals("GET") && !ix2.equals("HEAD")) {
                    return null;
                }
            } else {
                if (l2 == 401) {
                    return this.st.t().st(st2, zVar);
                }
                if (l2 == 407) {
                    if (st2 != null) {
                        k = st2.ix();
                    } else {
                        k = this.st.k();
                    }
                    if (k.type() == Proxy.Type.HTTP) {
                        return this.st.ax().st(st2, zVar);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (l2 == 408) {
                    if (!this.st.f() || (zVar.st().k() instanceof sl)) {
                        return null;
                    }
                    if (zVar.v() == null || zVar.v().l() != 408) {
                        return zVar.st();
                    }
                    return null;
                }
                switch (l2) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            }
            if (!this.st.iy() || (st = zVar.st("Location")) == null || (l = zVar.st().st().l(st)) == null) {
                return null;
            }
            if (!l.l().equals(zVar.st().st().l()) && !this.st.e()) {
                return null;
            }
            dw.st re = zVar.st().re();
            if (re.l(ix2)) {
                boolean k2 = re.k(ix2);
                if (re.eb(ix2)) {
                    re.st("GET", (gi) null);
                } else {
                    re.st(ix2, k2 ? zVar.st().k() : null);
                }
                if (!k2) {
                    re.ix(HttpHeaders.TRANSFER_ENCODING);
                    re.ix("Content-Length");
                    re.ix("Content-Type");
                }
            }
            if (!st(zVar, l)) {
                re.ix("Authorization");
            }
            return re.st(l).st();
        }
        throw new IllegalStateException();
    }

    private boolean st(z zVar, q qVar) {
        q st = zVar.st().st();
        return st.mi().equals(qVar.mi()) && st.dm() == qVar.dm() && st.l().equals(qVar.l());
    }
}
