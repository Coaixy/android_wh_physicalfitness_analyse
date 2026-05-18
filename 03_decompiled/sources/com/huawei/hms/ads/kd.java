package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.hms.ads.kw;
import com.huawei.openalliance.ad.beans.metadata.ApkInfo;
import com.huawei.openalliance.ad.beans.metadata.MetaData;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class kd extends kr {
    private static final String Code = "AppEnterAction";

    public kd(Context context, AdContentData adContentData) {
        super(context, adContentData);
    }

    @Override // com.huawei.hms.ads.kr
    public boolean Code() {
        boolean z;
        ApkInfo e;
        fh.V(Code, "handle app enter action");
        MetaData S = this.Z.S();
        if (S == null || (e = S.e()) == null) {
            z = false;
        } else {
            String Code2 = e.Code();
            kw.a aVar = new kw.a();
            aVar.Code(e).Code(this.Z);
            z = com.huawei.openalliance.ad.utils.h.Code(this.I, Code2, aVar.Code());
        }
        if (!z) {
            return I();
        }
        Code("app");
        jk.Code(this.I, this.Z, (Integer) 1);
        return true;
    }

    @Override // com.huawei.hms.ads.kr
    public void V() {
        Code("app");
    }
}
