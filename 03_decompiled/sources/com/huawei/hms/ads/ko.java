package com.huawei.hms.ads;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.ads.kw;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ko extends kr {
    private static final String Code = "OuterWebAction";

    public ko(Context context, AdContentData adContentData) {
        super(context, adContentData);
    }

    private String B() {
        for (String str : ej.Code(this.I).n()) {
            if (com.huawei.openalliance.ad.utils.h.Code(this.I, str)) {
                return str;
            }
        }
        return "";
    }

    @Override // com.huawei.hms.ads.kr
    public boolean Code() {
        Context context;
        String str;
        AdContentData adContentData = this.Z;
        if (adContentData == null || !(jg.Code(adContentData.v()) || com.huawei.openalliance.ad.utils.ap.Z(this.I))) {
            return I();
        }
        fh.V(Code, "handle outer browser action");
        Intent intent = new Intent();
        intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
        String i = this.Z.i();
        if (!com.huawei.openalliance.ad.utils.bc.Code(i)) {
            intent.setData(Uri.parse(i));
            if (!(this.I instanceof Activity)) {
                intent.addFlags(268435456);
            }
            kw.a aVar = new kw.a();
            aVar.Code(this.Z).Code(intent);
            kw Code2 = aVar.Code();
            try {
                if (jg.V(this.Z.v())) {
                    fh.Code(Code, "handleUri, use default browser");
                    String B = B();
                    if (TextUtils.isEmpty(B)) {
                        fh.I(Code, "can not find default browser");
                    } else {
                        intent.setPackage(B);
                    }
                }
                PackageManager packageManager = this.I.getPackageManager();
                if (packageManager == null) {
                    context = this.I;
                    str = com.huawei.openalliance.ad.constant.as.F;
                } else {
                    if (!packageManager.queryIntentActivities(intent, 65536).isEmpty()) {
                        Code(com.huawei.openalliance.ad.constant.v.B);
                        com.huawei.openalliance.ad.utils.h.Code(this.I, intent, Code2);
                        return true;
                    }
                    context = this.I;
                    str = com.huawei.openalliance.ad.constant.as.Code;
                }
                com.huawei.openalliance.ad.utils.av.Code(context, Code2, str);
            } catch (ActivityNotFoundException unused) {
                com.huawei.openalliance.ad.utils.av.Code(this.I, Code2, com.huawei.openalliance.ad.constant.as.V);
                fh.Z(Code, "fail to open uri");
            } catch (Throwable th) {
                com.huawei.openalliance.ad.utils.av.Code(this.I, Code2, "unknown exception : " + th.getClass().getSimpleName());
                fh.Z(Code, "handle uri exception: %s", th.getClass().getSimpleName());
            }
        }
        return I();
    }

    @Override // com.huawei.hms.ads.kr
    public void V() {
        Code(com.huawei.openalliance.ad.constant.v.B);
    }
}
