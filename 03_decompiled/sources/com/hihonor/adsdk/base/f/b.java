package com.hihonor.adsdk.base.f;

import android.content.Context;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.common.f.b0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends d {
    public b(BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.base.f.f
    public String hnadsa() {
        return "AppDirectHandler";
    }

    @Override // com.hihonor.adsdk.base.f.a
    public int hnadsb() {
        return 2;
    }

    @Override // com.hihonor.adsdk.base.f.d
    public boolean hnadsf() {
        return true;
    }

    @Override // com.hihonor.adsdk.base.f.a
    public void hnadsa(@NonNull Context context) {
        if (hnadsb(context)) {
            b0.hnadsb(context.getString(R.string.ads_page_unsupport));
        } else {
            b0.hnadsb(context.getString(R.string.ads_app_not_installed));
        }
    }

    public boolean hnadsb(Context context) {
        BaseAd baseAd = this.hnadsa;
        String appPackage = baseAd == null ? "" : baseAd.getAppPackage();
        boolean hnadsa = com.hihonor.adsdk.base.j.b.hnadsa(context, appPackage);
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "isAppInstalled#" + appPackage + " is installed? " + hnadsa, new Object[0]);
        return hnadsa;
    }
}
