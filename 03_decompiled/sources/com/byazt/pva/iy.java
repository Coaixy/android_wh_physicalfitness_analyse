package com.byazt.pva;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1302, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy<K, A> extends st<K, A> {
    public final A k;

    @Override // com.byazt.pva.st
    public void ix() {
        if (this.l != null) {
            super.ix();
        }
    }

    @Override // com.byazt.pva.st
    public A mi() {
        com.byazt.zja.l<A> lVar = this.l;
        A a2 = this.k;
        return lVar.st(0.0f, 0.0f, a2, a2, dm(), dm(), dm());
    }

    @Override // com.byazt.pva.st
    public float re() {
        return 1.0f;
    }

    @Override // com.byazt.pva.st
    public void st(float f) {
        this.ix = f;
    }

    @Override // com.byazt.pva.st
    public A st(com.byazt.zja.st<K> stVar, float f) {
        return mi();
    }
}
