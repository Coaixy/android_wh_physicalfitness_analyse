package com.byazt.pva;

import com.tencent.smtt.sdk.TbsListener;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends mi<com.byazt.kx.k> {
    public final com.byazt.kx.k k;

    public eb(List<com.byazt.zja.st<com.byazt.kx.k>> list) {
        super(list);
        com.byazt.kx.k kVar = list.get(0).st;
        int l = kVar != null ? kVar.l() : 0;
        this.k = new com.byazt.kx.k(new float[l], new int[l]);
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public com.byazt.kx.k st(com.byazt.zja.st<com.byazt.kx.k> stVar, float f) {
        this.k.st(stVar.st, stVar.ix, f);
        return this.k;
    }
}
