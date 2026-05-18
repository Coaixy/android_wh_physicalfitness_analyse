package com.byazt.gq;

import com.byazt.gq.q;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

@com.byazt.od.st(st = {0, 1, 277, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class st {
    public final Proxy dm;
    public final List<x> eb;
    public final ek ix;
    public final ix k;
    public final SocketFactory l;
    public final SSLSocketFactory lg;
    public final HostnameVerifier m;
    public final ProxySelector mi;
    public final List<v> re;
    public final q st;
    public final mi v;

    public st(String str, int i, ek ekVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, mi miVar, ix ixVar, Proxy proxy, List<x> list, List<v> list2, ProxySelector proxySelector) {
        this.st = new q.st().st(sSLSocketFactory != null ? "https" : "http").k(str).st(i).l();
        if (ekVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.ix = ekVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.l = socketFactory;
        if (ixVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.k = ixVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.eb = com.byazt.jj.l.st(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.re = com.byazt.jj.l.st(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.mi = proxySelector;
        this.dm = proxy;
        this.lg = sSLSocketFactory;
        this.m = hostnameVerifier;
        this.v = miVar;
    }

    public Proxy dm() {
        return this.dm;
    }

    public List<x> eb() {
        return this.eb;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof st)) {
            return false;
        }
        st stVar = (st) obj;
        return this.st.equals(stVar.st) && st(stVar);
    }

    public int hashCode() {
        int hashCode = (((((((((((this.st.hashCode() + 527) * 31) + this.ix.hashCode()) * 31) + this.k.hashCode()) * 31) + this.eb.hashCode()) * 31) + this.re.hashCode()) * 31) + this.mi.hashCode()) * 31;
        Proxy proxy = this.dm;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.lg;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.m;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        mi miVar = this.v;
        return hashCode4 + (miVar != null ? miVar.hashCode() : 0);
    }

    public ek ix() {
        return this.ix;
    }

    public ix k() {
        return this.k;
    }

    public SocketFactory l() {
        return this.l;
    }

    public SSLSocketFactory lg() {
        return this.lg;
    }

    public HostnameVerifier m() {
        return this.m;
    }

    public ProxySelector mi() {
        return this.mi;
    }

    public List<v> re() {
        return this.re;
    }

    public q st() {
        return this.st;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.st.mi());
        sb.append(":");
        sb.append(this.st.dm());
        if (this.dm != null) {
            sb.append(", proxy=");
            sb.append(this.dm);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.mi);
        }
        sb.append(com.alipay.sdk.util.f.d);
        return sb.toString();
    }

    public mi v() {
        return this.v;
    }

    public boolean st(st stVar) {
        return this.ix.equals(stVar.ix) && this.k.equals(stVar.k) && this.eb.equals(stVar.eb) && this.re.equals(stVar.re) && this.mi.equals(stVar.mi) && com.byazt.jj.l.st(this.dm, stVar.dm) && com.byazt.jj.l.st(this.lg, stVar.lg) && com.byazt.jj.l.st(this.m, stVar.m) && com.byazt.jj.l.st(this.v, stVar.v) && st().dm() == stVar.st().dm();
    }
}
