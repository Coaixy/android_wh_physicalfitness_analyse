package com.byazt.pva;

import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends mi<Integer> {
    public ix(List<com.byazt.zja.st<Integer>> list) {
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
        return (lVar == 0 || (num = (Integer) lVar.st(stVar.re, stVar.mi.floatValue(), stVar.st, stVar.ix, f, k(), dm())) == null) ? com.byazt.fn.l.st(com.byazt.fn.dm.ix(f, 0.0f, 1.0f), stVar.st.intValue(), stVar.ix.intValue()) : num.intValue();
    }

    public int lg() {
        return l(l(), eb());
    }
}
