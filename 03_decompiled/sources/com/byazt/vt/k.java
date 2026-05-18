package com.byazt.vt;

@com.byazt.od.st(st = {0, 1, 901, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {
    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        com.byazt.mr.ix t = lVar.t();
        if (t != null) {
            if (t.isMemoryCache()) {
                lVar.st(new m());
                return;
            } else if (t.isDiskCache()) {
                lVar.st(new re());
                return;
            }
        }
        lVar.st(new v());
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "cache_policy";
    }
}
