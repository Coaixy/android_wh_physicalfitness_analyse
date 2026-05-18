package com.byazt.pva;

import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek extends mi<com.byazt.ni.ix> {
    public ek(List<com.byazt.zja.st<com.byazt.ni.ix>> list) {
        super(list);
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public com.byazt.ni.ix st(com.byazt.zja.st<com.byazt.ni.ix> stVar, float f) {
        com.byazt.ni.ix ixVar;
        com.byazt.zja.l<A> lVar = this.l;
        if (lVar == 0) {
            return (f != 1.0f || (ixVar = stVar.ix) == null) ? stVar.st : ixVar;
        }
        float f2 = stVar.re;
        Float f3 = stVar.mi;
        float floatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        com.byazt.ni.ix ixVar2 = stVar.st;
        com.byazt.ni.ix ixVar3 = stVar.ix;
        return (com.byazt.ni.ix) lVar.st(f2, floatValue, ixVar2, ixVar3 == null ? ixVar2 : ixVar3, f, eb(), dm());
    }
}
