package com.huawei.hms.ads;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class kp extends kr {
    private static final String Code = "OuterWebCCTAction";

    public kp(Context context, AdContentData adContentData) {
        super(context, adContentData);
    }

    @Override // com.huawei.hms.ads.kr
    public boolean Code() {
        AdContentData adContentData = this.Z;
        if (adContentData == null || !(jg.Code(adContentData.v()) || com.huawei.openalliance.ad.utils.ap.Z(this.I))) {
            return I();
        }
        fh.Code(Code, "handleUri by cct, pkgName is : %s", this.I.getPackageName());
        Intent intent = new Intent();
        intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
        String i = this.Z.i();
        if (!com.huawei.openalliance.ad.utils.bc.Code(i)) {
            Uri parse = Uri.parse(i);
            intent.setData(parse);
            if (!(this.I instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                kt.Code().Code(this.I, parse, true);
                Code(com.huawei.openalliance.ad.constant.v.B);
                return true;
            } catch (ActivityNotFoundException unused) {
                fh.Z(Code, "fail to open uri by cct");
            } catch (Throwable th) {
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
