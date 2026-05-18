package com.byazt.oa;

import com.byazt.gq.z;
import com.byazt.lx.e;
import com.byazt.lx.iy;
import com.byazt.lx.v;

@com.byazt.od.st(st = {0, 1, 1271, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends e {
    public z st;

    public lg(z zVar) {
        this.st = zVar;
    }

    @Override // com.byazt.lx.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.st.close();
    }

    @Override // com.byazt.lx.e
    public v dm() {
        z zVar = this.st;
        if (zVar == null) {
            return null;
        }
        return new v(zVar.ek());
    }

    @Override // com.byazt.lx.e
    public String eb() {
        return this.st.eb();
    }

    @Override // com.byazt.lx.e
    public long ix() {
        return this.st.t();
    }

    @Override // com.byazt.lx.e
    public boolean k() {
        return this.st.k();
    }

    @Override // com.byazt.lx.e
    public int l() {
        z zVar = this.st;
        if (zVar != null) {
            return zVar.l();
        }
        return 0;
    }

    @Override // com.byazt.lx.e
    public com.byazt.lx.re mi() {
        return new com.byazt.lx.re(this.st.mi().st);
    }

    @Override // com.byazt.lx.e
    public iy re() {
        return new m(this.st.dm());
    }

    @Override // com.byazt.lx.e
    public long st() {
        return this.st.ax();
    }

    public String toString() {
        return this.st.toString();
    }

    @Override // com.byazt.lx.e
    public String st(String str) {
        return this.st.st(str);
    }

    @Override // com.byazt.lx.e
    public String st(String str, String str2) {
        return this.st.st(str, str2);
    }
}
