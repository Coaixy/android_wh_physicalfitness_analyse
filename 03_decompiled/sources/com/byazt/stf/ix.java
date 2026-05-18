package com.byazt.stf;

@com.byazt.od.st(st = {0, 1, 314, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.juy.mi {
    @Override // com.byazt.juy.mi
    public int st(int i, com.byazt.bk.sl slVar) {
        if (slVar.ordinal() <= com.byazt.bk.sl.MODERATE.ordinal()) {
            return 1;
        }
        return slVar == com.byazt.bk.sl.GOOD ? i - 1 : i;
    }
}
