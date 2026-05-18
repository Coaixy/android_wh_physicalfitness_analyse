package com.byazt.jg;

import com.byazt.gq.wy;
import java.util.LinkedHashSet;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 742, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k {
    public final Set<wy> st = new LinkedHashSet();

    public synchronized void ix(wy wyVar) {
        this.st.remove(wyVar);
    }

    public synchronized boolean l(wy wyVar) {
        return this.st.contains(wyVar);
    }

    public synchronized void st(wy wyVar) {
        this.st.add(wyVar);
    }
}
