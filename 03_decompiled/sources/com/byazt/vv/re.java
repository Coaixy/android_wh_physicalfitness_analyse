package com.byazt.vv;

import com.acse.ottn.p3;
import com.byazt.dz.mi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

@com.byazt.od.st(st = {0, 1, 1274, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements eb {
    public List<com.byazt.dz.st> st = new ArrayList();

    public re(Queue<String> queue, com.byazt.ul.eb ebVar) {
        if (com.byazt.qp.st.st(ebVar)) {
            this.st.add(new com.byazt.dz.l(ebVar.mi(), queue, ebVar));
        }
        if (com.byazt.qp.st.eb(ebVar)) {
            this.st.add(new com.byazt.dz.k(ebVar.st() != null ? ebVar.st() : ebVar.dm(), queue, ebVar));
        }
        if (com.byazt.qp.st.ix(ebVar)) {
            this.st.add(new com.byazt.dz.eb(ebVar.dm(), queue, ebVar));
        }
        if (com.byazt.qp.st.l(ebVar)) {
            this.st.add(new com.byazt.dz.re(ebVar.dm(), queue, ebVar));
        }
        if (com.byazt.qp.st.k(ebVar)) {
            this.st.add(new com.byazt.dz.ix(ebVar.lg(), queue, ebVar));
        }
        if (com.byazt.qp.st.re(ebVar)) {
            this.st.add(new mi(ebVar.re(), queue, ebVar));
        }
    }

    @Override // com.byazt.vv.eb
    public int ix() {
        return 0;
    }

    @Override // com.byazt.vv.eb
    public List<com.byazt.ul.ix> st(int i, com.byazt.ul.ix ixVar, boolean z, String str) {
        return null;
    }

    @Override // com.byazt.vv.eb
    public void st(com.byazt.ul.ix ixVar, int i, boolean z) {
        Iterator<com.byazt.dz.st> it = this.st.iterator();
        while (it.hasNext()) {
            it.next().ix(ixVar);
        }
    }

    @Override // com.byazt.vv.eb
    public ix st(int i, List<com.byazt.ul.ix> list, int i2) {
        Iterator<com.byazt.dz.st> it = this.st.iterator();
        ix ixVar = null;
        while (it.hasNext()) {
            ixVar = it.next().st(i, list, i2);
            if (ixVar.st()) {
                break;
            }
        }
        return ixVar;
    }

    @Override // com.byazt.vv.eb
    public List<com.byazt.ul.ix> st(int i, com.byazt.ul.ix ixVar, boolean z, List<String> list) {
        Iterator<com.byazt.dz.st> it = this.st.iterator();
        while (it.hasNext()) {
            List<com.byazt.ul.ix> st = it.next().st(i, ixVar, z, list, p3.f);
            if (st != null && st.size() != 0) {
                return st;
            }
        }
        return null;
    }

    @Override // com.byazt.vv.eb
    public boolean st(int i, String str, com.byazt.ul.ix ixVar) {
        Iterator<com.byazt.dz.st> it = this.st.iterator();
        while (it.hasNext()) {
            if (it.next().st(i, str, ixVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.vv.eb
    public int st() {
        int size = this.st.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.st.get(i2).st();
        }
        return i;
    }
}
