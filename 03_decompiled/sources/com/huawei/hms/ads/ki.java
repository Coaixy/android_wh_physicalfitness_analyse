package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ki extends kr {
    private static final String Code = "HarmonyAppAction";

    public ki(Context context, AdContentData adContentData) {
        super(context, adContentData);
    }

    @Override // com.huawei.hms.ads.kr
    public boolean Code() {
        try {
            fh.V(Code, "handle harmony app action");
            com.huawei.openalliance.ad.inter.data.AppInfo y = this.Z.y();
            if (y == null || TextUtils.isEmpty(y.Code())) {
                fh.V(Code, "parameters occur error");
            } else if (Boolean.parseBoolean((String) com.huawei.openalliance.ad.utils.bk.Code(this.I, this.Z, 11, String.class))) {
                Code(com.huawei.openalliance.ad.constant.v.Z);
                return true;
            }
        } catch (Throwable th) {
            fh.I(Code, "handle uri exception: %s", th.getClass().getSimpleName());
        }
        return I();
    }

    @Override // com.huawei.hms.ads.kr
    public void V() {
        Code(com.huawei.openalliance.ad.constant.v.Z);
    }
}
