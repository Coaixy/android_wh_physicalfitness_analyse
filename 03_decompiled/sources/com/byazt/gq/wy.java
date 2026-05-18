package com.byazt.gq;

import java.net.InetSocketAddress;
import java.net.Proxy;

@com.byazt.od.st(st = {0, 1, 277, 168})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class wy {
    public final Proxy ix;
    public final InetSocketAddress l;
    public final st st;

    public wy(st stVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (stVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.st = stVar;
        this.ix = proxy;
        this.l = inetSocketAddress;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof wy)) {
            return false;
        }
        wy wyVar = (wy) obj;
        return wyVar.st.equals(this.st) && wyVar.ix.equals(this.ix) && wyVar.l.equals(this.l);
    }

    public int hashCode() {
        return ((((this.st.hashCode() + 527) * 31) + this.ix.hashCode()) * 31) + this.l.hashCode();
    }

    public Proxy ix() {
        return this.ix;
    }

    public boolean k() {
        return this.st.lg != null && this.ix.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress l() {
        return this.l;
    }

    public st st() {
        return this.st;
    }

    public String toString() {
        return "Route{" + this.l + com.alipay.sdk.util.f.d;
    }
}
