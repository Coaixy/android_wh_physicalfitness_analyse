package com.byazt.ln;

import com.byazt.hv.jf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 402, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements k {
    public l ix;
    public List<k> st = new ArrayList();

    public re() {
        l lVar = new l(jf.ix().zh());
        this.ix = lVar;
        this.st.add(new eb(lVar));
        this.st.add(new mi(this.ix));
    }

    @Override // com.byazt.ln.k
    public boolean ix(com.byazt.uo.st stVar) {
        Iterator<k> it = this.st.iterator();
        while (it.hasNext()) {
            if (it.next().ix(stVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.ln.k
    public boolean st(com.byazt.uo.st stVar) {
        Iterator<k> it = this.st.iterator();
        while (it.hasNext()) {
            if (it.next().st(stVar)) {
                return true;
            }
        }
        return false;
    }
}
