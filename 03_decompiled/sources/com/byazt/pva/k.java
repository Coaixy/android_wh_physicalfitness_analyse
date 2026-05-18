package com.byazt.pva;

import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends mi<Float> {
    public k(List<com.byazt.zja.st<Float>> list) {
        super(list);
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public Float st(com.byazt.zja.st<Float> stVar, float f) {
        return Float.valueOf(l(stVar, f));
    }

    public float l(com.byazt.zja.st<Float> stVar, float f) {
        Float f2;
        if (stVar.st == null || stVar.ix == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.byazt.zja.l<A> lVar = this.l;
        return (lVar == 0 || (f2 = (Float) lVar.st(stVar.re, stVar.mi.floatValue(), stVar.st, stVar.ix, f, k(), dm())) == null) ? com.byazt.fn.dm.st(stVar.re(), stVar.mi(), f) : f2.floatValue();
    }

    public float lg() {
        return l(l(), eb());
    }
}
