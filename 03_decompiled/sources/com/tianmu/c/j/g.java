package com.tianmu.c.j;

import com.tianmu.ad.model.INativeRewardAd;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends i implements INativeRewardAd {
    private String d0;

    public com.tianmu.c.q.c H0() {
        return (com.tianmu.c.q.c) this.k;
    }

    public List<String> I0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.k();
        }
        return null;
    }

    public String J0() {
        return this.d0;
    }

    @Override // com.tianmu.c.j.i, com.tianmu.c.j.c
    public com.tianmu.c.q.b W() {
        return new com.tianmu.c.q.c();
    }

    @Override // com.tianmu.ad.model.INativeRewardAd
    public void cache() {
        m0();
    }

    @Override // com.tianmu.c.j.i, com.tianmu.c.j.c, com.tianmu.ad.model.INativeAd
    public void destroy() {
        super.destroy();
    }

    @Override // com.tianmu.ad.model.INativeRewardAd
    public void reportAdClose(int i) {
        com.tianmu.c.q.c H0 = H0();
        if (H0 != null) {
            H0.a(p0(), i);
        }
    }
}
