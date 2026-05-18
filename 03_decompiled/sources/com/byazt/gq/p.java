package com.byazt.gq;

import android.os.Bundle;
import com.byazt.gq.e;
import com.byazt.gq.f;
import com.byazt.gq.z;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

@com.byazt.od.st(st = {0, 1, 277, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class p implements Cloneable {
    public Set<String> ab;
    public final SocketFactory ax;
    public final boolean c;
    public final List<g> dm;
    public final int dw;
    public final com.byazt.wd.l e;
    public final List<x> eb;
    public final SSLSocketFactory ek;
    public final mi f;
    public final ix g;
    public final int gi;
    public final ek i;
    public final HostnameVerifier iy;
    public final m jf;
    public final Proxy k;
    public final ax l;
    public final e.st lg;
    public final ProxySelector m;
    public final List<g> mi;
    public final boolean p;
    public final ix q;
    public final int qj;
    public final List<v> re;
    public final l sl;
    public final com.byazt.jk.re t;
    public final t v;
    public final boolean x;
    public final int z;
    public static final List<x> st = com.byazt.jj.l.st(x.HTTP_2, x.HTTP_1_1);
    public static final List<v> ix = com.byazt.jj.l.st(v.st, v.l);

    @com.byazt.od.st(st = {0, 1, 277, 1676})
    public static final class st {
        public TimeUnit ab;
        public com.byazt.wd.l ax;
        public int c;
        public ProxySelector dm;
        public int dw;
        public mi e;
        public final List<g> eb;
        public HostnameVerifier ek;
        public ix f;
        public ek g;
        public int gi;
        public boolean i;
        public Proxy ix;
        public ix iy;
        public boolean jf;
        public List<v> k;
        public List<x> l;
        public t lg;
        public l m;
        public e.st mi;
        public TimeUnit mp;
        public boolean p;
        public m q;
        public Bundle qj;
        public final List<g> re;
        public SocketFactory sl;
        public ax st;
        public SSLSocketFactory t;
        public com.byazt.jk.re v;
        public TimeUnit wy;
        public int x;
        public Set<String> z;

        public st() {
            this("");
        }

        public st st(g gVar) {
            if (gVar == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.eb.add(gVar);
            return this;
        }

        public st(String str) {
            this.eb = new ArrayList();
            this.re = new ArrayList();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.ab = timeUnit;
            this.wy = timeUnit;
            this.mp = timeUnit;
            this.st = new ax(str);
            this.l = p.st;
            this.k = p.ix;
            this.mi = e.st(e.st);
            this.dm = ProxySelector.getDefault();
            this.lg = t.st;
            this.sl = SocketFactory.getDefault();
            this.ek = com.byazt.wd.eb.st;
            this.e = mi.st;
            ix ixVar = ix.st;
            this.iy = ixVar;
            this.f = ixVar;
            this.q = new m();
            this.g = ek.st;
            this.jf = true;
            this.i = true;
            this.p = true;
            this.x = 10000;
            this.c = 10000;
            this.dw = 10000;
            this.gi = 0;
        }

        public st st(e eVar) {
            if (eVar != null) {
                this.mi = e.st(eVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public p st() {
            return new p(this);
        }
    }

    static {
        com.byazt.jj.st.st = new com.byazt.jj.st() { // from class: com.byazt.gq.p.1
            @Override // com.byazt.jj.st
            public void ix(m mVar, com.byazt.jg.l lVar) {
                mVar.st(lVar);
            }

            @Override // com.byazt.jj.st
            public void st(f.st stVar, String str) {
                stVar.st(str);
            }

            @Override // com.byazt.jj.st
            public void st(f.st stVar, String str, String str2) {
                stVar.ix(str, str2);
            }

            @Override // com.byazt.jj.st
            public boolean st(m mVar, com.byazt.jg.l lVar) {
                return mVar.ix(lVar);
            }

            @Override // com.byazt.jj.st
            public com.byazt.jg.l st(m mVar, com.byazt.gq.st stVar, com.byazt.jg.mi miVar, wy wyVar) {
                return mVar.st(stVar, miVar, wyVar);
            }

            @Override // com.byazt.jj.st
            public boolean st(com.byazt.gq.st stVar, com.byazt.gq.st stVar2) {
                return stVar.st(stVar2);
            }

            @Override // com.byazt.jj.st
            public Socket st(m mVar, com.byazt.gq.st stVar, com.byazt.jg.mi miVar) {
                return mVar.st(stVar, miVar);
            }

            @Override // com.byazt.jj.st
            public com.byazt.jg.k st(m mVar) {
                return mVar.st;
            }

            @Override // com.byazt.jj.st
            public int st(z.st stVar) {
                return stVar.l;
            }

            @Override // com.byazt.jj.st
            public void st(v vVar, SSLSocket sSLSocket, boolean z) {
                vVar.st(sSLSocket, z);
            }
        };
    }

    public p() {
        this(new st());
    }

    private X509TrustManager c() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e) {
            throw com.byazt.jj.l.st("No System TLS", (Exception) e);
        }
    }

    private SSLSocketFactory st(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw com.byazt.jj.l.st("No System TLS", (Exception) e);
        }
    }

    public ix ax() {
        return this.q;
    }

    public ek dm() {
        return this.i;
    }

    public boolean e() {
        return this.p;
    }

    public ProxySelector eb() {
        return this.m;
    }

    public m ek() {
        return this.jf;
    }

    public boolean f() {
        return this.c;
    }

    public List<x> g() {
        return this.eb;
    }

    public List<g> i() {
        return this.mi;
    }

    public int ix() {
        return this.gi;
    }

    public boolean iy() {
        return this.x;
    }

    public List<v> jf() {
        return this.re;
    }

    public Proxy k() {
        return this.k;
    }

    public int l() {
        return this.qj;
    }

    public SocketFactory lg() {
        return this.ax;
    }

    public SSLSocketFactory m() {
        return this.ek;
    }

    public com.byazt.jk.re mi() {
        l lVar = this.sl;
        return lVar != null ? lVar.st : this.t;
    }

    public List<g> p() {
        return this.dm;
    }

    public ax q() {
        return this.l;
    }

    public t re() {
        return this.v;
    }

    public mi sl() {
        return this.f;
    }

    public ix t() {
        return this.g;
    }

    public HostnameVerifier v() {
        return this.iy;
    }

    public e.st x() {
        return this.lg;
    }

    public p(st stVar) {
        boolean z;
        this.l = stVar.st;
        this.k = stVar.ix;
        this.eb = stVar.l;
        List<v> list = stVar.k;
        this.re = list;
        this.mi = com.byazt.jj.l.st(stVar.eb);
        this.dm = com.byazt.jj.l.st(stVar.re);
        this.lg = stVar.mi;
        this.m = stVar.dm;
        this.v = stVar.lg;
        this.sl = stVar.m;
        this.t = stVar.v;
        this.ax = stVar.sl;
        this.ab = stVar.z;
        Iterator<v> it = list.iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                z = (z || it.next().st()) ? true : z;
            }
        }
        SSLSocketFactory sSLSocketFactory = stVar.t;
        if (sSLSocketFactory == null && z) {
            X509TrustManager c = c();
            this.ek = st(c);
            this.e = com.byazt.wd.l.st(c);
        } else {
            this.ek = sSLSocketFactory;
            this.e = stVar.ax;
        }
        this.iy = stVar.ek;
        this.f = stVar.e.st(this.e);
        this.q = stVar.iy;
        this.g = stVar.f;
        m mVar = stVar.q;
        this.jf = mVar;
        if (mVar != null) {
            mVar.st(stVar.qj);
        }
        this.i = stVar.g;
        this.p = stVar.jf;
        this.x = stVar.i;
        this.c = stVar.p;
        this.dw = stVar.x;
        this.gi = stVar.c;
        this.qj = stVar.dw;
        this.z = stVar.gi;
        if (this.mi.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.mi);
        }
        if (this.dm.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.dm);
        }
    }

    public int st() {
        return this.dw;
    }

    public eb st(dw dwVar) {
        return c.st(this, dwVar, false);
    }
}
