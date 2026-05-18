package com.byazt.oa;

import com.byazt.gq.p;

@com.byazt.od.st(st = {0, 1, 1271, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends com.byazt.lx.k {
    public p st;

    public mi(p pVar) {
        this.st = pVar;
    }

    @Override // com.byazt.lx.k
    public void ix(int i) {
        if (i < 5) {
            this.st.q().ix(5);
        } else {
            this.st.q().ix(i);
        }
    }

    @Override // com.byazt.lx.k
    public void st(int i) {
        this.st.q().st(i);
    }
}
