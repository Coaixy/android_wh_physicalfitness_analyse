package com.byazt.vt;

import java.util.Collection;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 901, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends st {
    private byte[] ix(com.byazt.gg.l lVar, String str) {
        com.byazt.mr.k l = lVar.sl().l(lVar.t());
        if (l == null) {
            return null;
        }
        return l.st((com.byazt.mr.k) str);
    }

    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        String rawCacheKey = lVar.getRawCacheKey();
        com.byazt.mr.ix t = lVar.t();
        byte[] st = (lVar.ax() || t.isQueryAll()) ? st(lVar, rawCacheKey) : ix(lVar, rawCacheKey);
        if (st == null) {
            lVar.st(new v());
            return;
        }
        lVar.st(new ix(st, null));
        if (t.isRawMemoryCache()) {
            lVar.sl().ix(t).st(rawCacheKey, st);
        }
    }

    private byte[] st(com.byazt.gg.l lVar, String str) {
        lVar.sl().l(lVar.t());
        Collection<com.byazt.mr.k> l = lVar.sl().l();
        if (l == null) {
            return null;
        }
        Iterator<com.byazt.mr.k> it = l.iterator();
        while (it.hasNext()) {
            byte[] st = it.next().st((com.byazt.mr.k) str);
            if (st != null) {
                return st;
            }
        }
        return null;
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "disk_cache";
    }
}
