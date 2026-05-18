package com.bytedance.sdk.openadsdk.mediation.ad;

import androidx.annotation.Nullable;
import com.byazt.od.st;

@st(st = {0, 86, 87, 88, 89, 730, 731})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class MediationSplashRequestInfo implements IMediationSplashRequestInfo {
    private String ix;
    private String k;
    private String l;
    private String st;

    public MediationSplashRequestInfo(String str, String str2, String str3, String str4) {
        this.st = str;
        this.ix = str2;
        this.l = str3;
        this.k = str4;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationSplashRequestInfo
    @Nullable
    public String getAdnName() {
        return this.st;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationSplashRequestInfo
    @Nullable
    public String getAdnSlotId() {
        return this.ix;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationSplashRequestInfo
    @Nullable
    public String getAppId() {
        return this.l;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationSplashRequestInfo
    @Nullable
    public String getAppkey() {
        return this.k;
    }
}
