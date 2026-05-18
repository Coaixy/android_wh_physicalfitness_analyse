package com.byazt.pva;

import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends mi<Integer> {
    public re(List<com.byazt.zja.st<Integer>> list) {
        super(list);
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public Integer st(com.byazt.zja.st<Integer> stVar, float f) {
        return Integer.valueOf(l(stVar, f));
    }

    public int l(com.byazt.zja.st<Integer> stVar, float f) {
        Integer num;
        if (stVar.st == null || stVar.ix == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.byazt.zja.l<A> lVar = this.l;
        return (lVar == 0 || (num = (Integer) lVar.st(stVar.re, stVar.mi.floatValue(), stVar.st, stVar.ix, f, k(), dm())) == null) ? com.byazt.fn.dm.st(stVar.dm(), stVar.lg(), f) : num.intValue();
    }

    public int lg() {
        return l(l(), eb());
    }
}
