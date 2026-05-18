package com.huawei.hms.ads;

import android.content.Context;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cr implements da {
    private static final String I = "BaseDeviceImpl";
    protected Context Code;
    protected com.huawei.openalliance.ad.utils.at V;

    public cr(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.Code = applicationContext;
        this.V = com.huawei.openalliance.ad.utils.at.Code(applicationContext);
    }

    @Override // com.huawei.hms.ads.da
    public boolean B() {
        return false;
    }

    @Override // com.huawei.hms.ads.da
    public String C() {
        return null;
    }

    @Override // com.huawei.hms.ads.da
    public int Code(View view) {
        return 0;
    }

    @Override // com.huawei.hms.ads.da
    public boolean I() {
        return true;
    }

    @Override // com.huawei.hms.ads.da
    public boolean S() {
        return false;
    }

    @Override // com.huawei.hms.ads.da
    public boolean V() {
        return true;
    }

    @Override // com.huawei.hms.ads.da
    public String Z() {
        return null;
    }

    @Override // com.huawei.hms.ads.da
    public boolean Code() {
        return true;
    }

    @Override // com.huawei.hms.ads.da
    public boolean Code(Context context) {
        return false;
    }

    @Override // com.huawei.hms.ads.da
    public boolean Code(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            fh.I(I, "check widget available error");
            return false;
        }
    }
}
