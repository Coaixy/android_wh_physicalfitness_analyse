package com.byazt.el;

import com.byazt.el.ix;
import java.util.UUID;

@com.byazt.od.st(st = {0, 1, 1687, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class l implements ix, Comparable<l>, Runnable {
    public ix.st st = ix.st.NORMAL;
    public String ix = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public ix.st st() {
        return this.st;
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        if (st().st() < lVar.st().st()) {
            return 1;
        }
        return st().st() > lVar.st().st() ? -1 : 0;
    }
}
