package com.byazt.y;

import com.byazt.lx.e;
import com.byazt.t.re;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 193, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends st {
    public e l;

    public re(e eVar, eb ebVar) {
        com.byazt.lx.re mi;
        this.l = eVar;
        this.st = new ArrayList();
        if (eVar != null && (mi = eVar.mi()) != null) {
            for (int i = 0; i < mi.st(); i++) {
                this.st.add(new re.ix(mi.st(i), mi.ix(i)));
            }
        }
        this.ix = ebVar;
    }

    @Override // com.byazt.y.st
    public boolean ix() {
        return this.l.l() >= 200 && this.l.l() < 300;
    }

    @Override // com.byazt.y.st
    public InputStream k() {
        return this.l.re().l();
    }

    @Override // com.byazt.y.st
    public List<re.ix> l() {
        return this.st;
    }

    @Override // com.byazt.y.st
    public int st() {
        return this.l.l();
    }

    @Override // com.byazt.y.st
    public String st(String str, String str2) {
        return st(str) != null ? st(str).ix : str2;
    }
}
