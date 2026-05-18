package com.huawei.hms.ads;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.ads.kw;
import com.huawei.openalliance.ad.download.app.AppDownloadTask;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class kc extends kr {
    private static final String Code = "AppDeepLinkAction";

    public kc(Context context, AdContentData adContentData) {
        super(context, adContentData);
    }

    private void B() {
        jk.Code(this.I, this.Z, com.huawei.openalliance.ad.constant.aj.D, (Integer) 3, Integer.valueOf(com.huawei.openalliance.ad.utils.h.Code(this.I, this.Z.y().k()) ? 2 : 1));
    }

    @Override // com.huawei.hms.ads.kr
    public boolean Code() {
        String str;
        AdContentData adContentData;
        fh.V(Code, "handle AppDeepLinkAction");
        try {
            adContentData = this.Z;
        } catch (ActivityNotFoundException unused) {
            str = "activity not exist";
            fh.I(Code, str);
            B();
            return I();
        } catch (Exception unused2) {
            str = "handle intent url fail";
            fh.I(Code, str);
            B();
            return I();
        }
        if (adContentData != null && adContentData.y() != null) {
            com.huawei.openalliance.ad.inter.data.AppInfo y = this.Z.y();
            kw.a aVar = new kw.a();
            aVar.Code(y).Code(this.Z);
            Intent V = com.huawei.openalliance.ad.utils.h.V(this.I, y.j(), y.k(), aVar.Code());
            if (V == null) {
                fh.I(Code, "cannot find target activity");
                B();
                return I();
            }
            V.addFlags(268435456);
            aVar.Code(V);
            com.huawei.openalliance.ad.utils.h.Code(this.I, V, aVar.Code());
            if (!TextUtils.isEmpty(y.Code())) {
                AppDownloadTask Code2 = new AppDownloadTask.a().Code(y).Code();
                Code2.Code(this.Z);
                Code2.I(System.currentTimeMillis());
                com.huawei.openalliance.ad.download.app.k.Code(this.I).Code(y.Code(), Code2);
                com.huawei.openalliance.ad.download.app.k.Code(this.I).Code();
            }
            Code(com.huawei.openalliance.ad.constant.v.Code);
            jk.Code(this.I, this.Z, "intentSuccess", (Integer) 3, (Integer) null);
            return true;
        }
        fh.V(Code, "getAppInfo is null");
        return I();
    }

    @Override // com.huawei.hms.ads.kr
    public void V() {
        Code(com.huawei.openalliance.ad.constant.v.Code);
    }
}
