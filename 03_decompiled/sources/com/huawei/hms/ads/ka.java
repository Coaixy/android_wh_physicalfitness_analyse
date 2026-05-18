package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ka extends kr {
    private static final String Code = "AgentAction";

    public ka(Context context, AdContentData adContentData) {
        super(context, adContentData);
    }

    private boolean B() {
        AdContentData adContentData = this.Z;
        if (adContentData == null || adContentData.S() == null) {
            return false;
        }
        long p = this.Z.S().p();
        String q = this.Z.S().q();
        fh.Code(Code, "agent id is %s, click url is %s", Long.valueOf(p), q);
        return com.huawei.openalliance.ad.utils.g.Code(this.I, q, p);
    }

    @Override // com.huawei.hms.ads.kr
    public boolean Code() {
        fh.V(Code, "in decouple handle agent action");
        if (!B()) {
            return I();
        }
        Code(com.huawei.openalliance.ad.constant.v.g);
        return true;
    }
}
