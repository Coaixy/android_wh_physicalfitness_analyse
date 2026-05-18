package com.byazt.gq;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

@com.byazt.od.st(st = {0, 1, 277, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class v {
    public static final dm[] dm;
    public static final v ix;
    public static final v l;
    public static final v st;
    public final boolean eb;
    public final boolean k;
    public final String[] mi;
    public final String[] re;

    static {
        dm[] dmVarArr = {dm.v, dm.t, dm.sl, dm.ax, dm.e, dm.ek, dm.mi, dm.lg, dm.dm, dm.m, dm.eb, dm.re, dm.l, dm.k, dm.ix};
        dm = dmVarArr;
        st st2 = new st(true).st(dmVarArr);
        mp mpVar = mp.TLS_1_3;
        mp mpVar2 = mp.TLS_1_2;
        mp mpVar3 = mp.TLS_1_1;
        mp mpVar4 = mp.TLS_1_0;
        v st3 = st2.st(mpVar, mpVar2, mpVar3, mpVar4).st(true).st();
        st = st3;
        ix = new st(st3).st(mpVar4).st(true).st();
        l = new st(false).st();
    }

    public v(st stVar) {
        this.k = stVar.st;
        this.re = stVar.ix;
        this.mi = stVar.l;
        this.eb = stVar.k;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        v vVar = (v) obj;
        boolean z = this.k;
        if (z != vVar.k) {
            return false;
        }
        return !z || (Arrays.equals(this.re, vVar.re) && Arrays.equals(this.mi, vVar.mi) && this.eb == vVar.eb);
    }

    public int hashCode() {
        if (this.k) {
            return ((((Arrays.hashCode(this.re) + 527) * 31) + Arrays.hashCode(this.mi)) * 31) + (!this.eb ? 1 : 0);
        }
        return 17;
    }

    public List<dm> ix() {
        String[] strArr = this.re;
        if (strArr != null) {
            return dm.st(strArr);
        }
        return null;
    }

    public boolean k() {
        return this.eb;
    }

    public List<mp> l() {
        String[] strArr = this.mi;
        if (strArr != null) {
            return mp.st(strArr);
        }
        return null;
    }

    public boolean st() {
        return this.k;
    }

    public String toString() {
        if (!this.k) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.re != null ? ix().toString() : "[all enabled]") + ", tlsVersions=" + (this.mi != null ? l().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.eb + ")";
    }

    @com.byazt.od.st(st = {0, 1, 277, 810})
    public static final class st {
        public String[] ix;
        public boolean k;
        public String[] l;
        public boolean st;

        public st(boolean z) {
            this.st = z;
        }

        public st ix(String... strArr) {
            if (!this.st) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.l = (String[]) strArr.clone();
            return this;
        }

        public st st(dm... dmVarArr) {
            if (!this.st) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[dmVarArr.length];
            for (int i = 0; i < dmVarArr.length; i++) {
                strArr[i] = dmVarArr[i].iy;
            }
            return st(strArr);
        }

        public st(v vVar) {
            this.st = vVar.k;
            this.ix = vVar.re;
            this.l = vVar.mi;
            this.k = vVar.eb;
        }

        public st st(String... strArr) {
            if (this.st) {
                if (strArr.length != 0) {
                    this.ix = (String[]) strArr.clone();
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public st st(mp... mpVarArr) {
            if (this.st) {
                String[] strArr = new String[mpVarArr.length];
                for (int i = 0; i < mpVarArr.length; i++) {
                    strArr[i] = mpVarArr[i].re;
                }
                return ix(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public st st(boolean z) {
            if (this.st) {
                this.k = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public v st() {
            return new v(this);
        }
    }

    private v ix(SSLSocket sSLSocket, boolean z) {
        String[] st2 = this.re != null ? com.byazt.jj.l.st(dm.st, sSLSocket.getEnabledCipherSuites(), this.re) : sSLSocket.getEnabledCipherSuites();
        String[] st3 = this.mi != null ? com.byazt.jj.l.st(com.byazt.jj.l.dm, sSLSocket.getEnabledProtocols(), this.mi) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int st4 = com.byazt.jj.l.st(dm.st, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && st4 != -1) {
            st2 = com.byazt.jj.l.st(st2, supportedCipherSuites[st4]);
        }
        return new st(this).st(st2).ix(st3).st();
    }

    public void st(SSLSocket sSLSocket, boolean z) {
        v ix2 = ix(sSLSocket, z);
        String[] strArr = ix2.mi;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = ix2.re;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean st(SSLSocket sSLSocket) {
        if (!this.k) {
            return false;
        }
        String[] strArr = this.mi;
        if (strArr != null && !com.byazt.jj.l.ix(com.byazt.jj.l.dm, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.re;
        return strArr2 == null || com.byazt.jj.l.ix(dm.st, strArr2, sSLSocket.getEnabledCipherSuites());
    }
}
