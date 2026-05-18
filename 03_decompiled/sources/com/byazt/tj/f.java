package com.byazt.tj;

import android.graphics.Path;
import com.byazt.kx.q;
import com.byazt.pva.st;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f implements st.InterfaceC0251st, t {
    public final com.byazt.pva.t eb;
    public final String ix;
    public final com.byazt.ya.dm k;
    public final boolean l;
    public boolean re;
    public final Path st = new Path();
    public final ix mi = new ix();

    public f(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.iy iyVar) {
        this.ix = iyVar.st();
        this.l = iyVar.l();
        this.k = dmVar;
        com.byazt.pva.t st = iyVar.ix().st();
        this.eb = st;
        lVar.st(st);
        st.st(this);
    }

    private void ix() {
        this.re = false;
        this.k.invalidateSelf();
    }

    @Override // com.byazt.tj.t
    public Path k() {
        if (this.re) {
            return this.st;
        }
        this.st.reset();
        if (this.l) {
            this.re = true;
            return this.st;
        }
        Path mi = this.eb.mi();
        if (mi == null) {
            return this.st;
        }
        this.st.set(mi);
        this.st.setFillType(Path.FillType.EVEN_ODD);
        this.mi.st(this.st);
        this.re = true;
        return this.st;
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        ix();
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            l lVar = list.get(i);
            if (lVar instanceof jf) {
                jf jfVar = (jf) lVar;
                if (jfVar.getType() == q.st.SIMULTANEOUSLY) {
                    this.mi.st(jfVar);
                    jfVar.st(this);
                }
            }
            if (lVar instanceof q) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((q) lVar);
            }
        }
        this.eb.st((List<q>) arrayList);
    }
}
