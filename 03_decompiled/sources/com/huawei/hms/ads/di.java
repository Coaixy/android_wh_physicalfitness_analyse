package com.huawei.hms.ads;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class di extends dh {
    private ej Code;

    public di(Context context) {
        this.Code = ej.Code(context);
    }

    @Override // com.huawei.hms.ads.dh
    public boolean Code() {
        if (this.Code.j() >= com.huawei.openalliance.ad.utils.z.Code()) {
            return true;
        }
        return V();
    }
}
