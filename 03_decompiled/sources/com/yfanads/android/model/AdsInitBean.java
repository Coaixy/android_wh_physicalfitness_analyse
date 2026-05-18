package com.yfanads.android.model;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.android.utils.YFAdsConst;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AdsInitBean extends InitBean {
    public int adnId;
    public String clasName;
    public boolean isGM;
    public String methodName;
    public String tag;

    public AdsInitBean(int i, String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
        this.isGM = 11 == i;
        this.adnId = i;
    }

    @Override // com.yfanads.android.model.InitBean
    public String toString() {
        return YFAdsConst.getSource(this.adnId) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.appId + "|k_" + this.addKey + "|w_" + this.wxAppId;
    }

    public void updData(YFAdsConst.AdSource adSource) {
        this.clasName = adSource.adapterName;
        this.methodName = adSource.initMethodName;
    }

    public AdsInitBean(int i, String str, String str2, String str3, String str4, YFAdsConst.AdSource adSource) {
        super(str, str2, str3, str4);
        this.clasName = adSource.adapterName;
        this.methodName = adSource.initMethodName;
        this.isGM = 11 == i;
        this.adnId = i;
    }
}
