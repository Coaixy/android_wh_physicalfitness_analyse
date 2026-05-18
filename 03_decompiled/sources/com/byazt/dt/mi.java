package com.byazt.dt;

import com.byazt.gq.dw;
import com.byazt.gq.e;
import com.byazt.gq.g;
import com.byazt.gq.z;
import java.io.IOException;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1320, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class mi implements g.st {
    public final e dm;
    public final int eb;
    public final com.byazt.jg.mi ix;
    public final com.byazt.jg.l k;
    public final l l;
    public final int lg;
    public final int m;
    public final com.byazt.gq.eb mi;
    public final dw re;
    public int sl;
    public final List<g> st;
    public final int v;

    public mi(List<g> list, com.byazt.jg.mi miVar, l lVar, com.byazt.jg.l lVar2, int i, dw dwVar, com.byazt.gq.eb ebVar, e eVar, int i2, int i3, int i4) {
        this.st = list;
        this.k = lVar2;
        this.ix = miVar;
        this.l = lVar;
        this.eb = i;
        this.re = dwVar;
        this.mi = ebVar;
        this.dm = eVar;
        this.lg = i2;
        this.m = i3;
        this.v = i4;
    }

    @Override // com.byazt.gq.g.st
    public com.byazt.gq.eb call() {
        return this.mi;
    }

    public e dm() {
        return this.dm;
    }

    public com.byazt.gq.lg eb() {
        return this.k;
    }

    @Override // com.byazt.gq.g.st
    public int ix() {
        return this.lg;
    }

    @Override // com.byazt.gq.g.st
    public int k() {
        return this.v;
    }

    @Override // com.byazt.gq.g.st
    public int l() {
        return this.m;
    }

    public l mi() {
        return this.l;
    }

    public com.byazt.jg.mi re() {
        return this.ix;
    }

    @Override // com.byazt.gq.g.st
    public dw st() {
        return this.re;
    }

    @Override // com.byazt.gq.g.st
    public z st(dw dwVar) throws IOException {
        return st(dwVar, this.ix, this.l, this.k);
    }

    public z st(dw dwVar, com.byazt.jg.mi miVar, l lVar, com.byazt.jg.l lVar2) throws IOException {
        if (this.eb < this.st.size()) {
            this.sl++;
            if (this.l != null && !this.k.st(dwVar.st())) {
                throw new IllegalStateException("network interceptor " + this.st.get(this.eb - 1) + " must retain the same host and port");
            }
            if (this.l != null && this.sl > 1) {
                throw new IllegalStateException("network interceptor " + this.st.get(this.eb - 1) + " must call proceed() exactly once");
            }
            mi miVar2 = new mi(this.st, miVar, lVar, lVar2, this.eb + 1, dwVar, this.mi, this.dm, this.lg, this.m, this.v);
            g gVar = this.st.get(this.eb);
            z st = gVar.st(miVar2);
            if (lVar != null && this.eb + 1 < this.st.size() && miVar2.sl != 1) {
                throw new IllegalStateException("network interceptor " + gVar + " must call proceed() exactly once");
            }
            if (st == null) {
                throw new NullPointerException("interceptor " + gVar + " returned a null response");
            }
            if (st.dm() != null) {
                return st;
            }
            throw new IllegalStateException("interceptor " + gVar + " returned a response with no body");
        }
        throw new AssertionError();
    }
}
