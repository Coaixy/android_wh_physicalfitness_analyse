package com.tianmu.ad.bean;

import com.tianmu.biz.bean.AdType;
import com.tianmu.c.b.b.b;
import com.tianmu.c.b.d.c;
import com.tianmu.c.d.e;
import com.tianmu.c.j.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SuspendAdInfo extends b {
    private c x;

    public SuspendAdInfo(l lVar, e eVar) {
        super(eVar);
        a(lVar);
    }

    @Override // com.tianmu.c.b.b.b
    public String a() {
        return AdType.TYPE_FLOW;
    }

    @Override // com.tianmu.c.b.b.b
    public void release() {
        super.release();
        c cVar = this.x;
        if (cVar != null) {
            cVar.f();
        }
    }

    public void setAdView(c cVar) {
        this.x = cVar;
    }
}
