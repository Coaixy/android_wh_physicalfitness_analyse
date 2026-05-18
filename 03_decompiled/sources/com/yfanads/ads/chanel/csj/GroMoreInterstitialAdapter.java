package com.yfanads.ads.chanel.csj;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.yfanads.ads.chanel.csj.utils.CsjUtil;
import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.core.inter.YFInterstitialSetting;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.template.InterTemplateData;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GroMoreInterstitialAdapter extends CsjInterstitialAdapter {
    public GroMoreInterstitialAdapter(YFInterstitialSetting yFInterstitialSetting) {
        super(yFInterstitialSetting);
    }

    @Override // com.yfanads.ads.chanel.csj.CsjInterstitialAdapter, com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doLoadAD */
    public void lambda$startAdapterADLoad$0(final Context context) {
        CsjUtil.initGroMore(this.tag, this.sdkSupplier, context, getInitBean(), new InitUtils.InitListener() { // from class: com.yfanads.ads.chanel.csj.GroMoreInterstitialAdapter.1
            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void fail(String str, String str2) {
                GroMoreInterstitialAdapter.this.handleFailed(str, str2);
            }

            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void success() {
                GroMoreInterstitialAdapter groMoreInterstitialAdapter = GroMoreInterstitialAdapter.this;
                if (groMoreInterstitialAdapter.interTemplateData == null) {
                    groMoreInterstitialAdapter.interTemplateData = new InterTemplateData(context, "", ((BaseChanelAdapter) GroMoreInterstitialAdapter.this).sdkSupplier.getTemplateConf());
                }
                GroMoreInterstitialAdapter.this.startLoadAD(context);
            }
        });
        sendInterruptMsg();
    }

    @Override // com.yfanads.ads.chanel.csj.CsjInterstitialAdapter, com.yfanads.android.core.BaseChanelAdapter
    public String getAdReqId(int i) {
        if (isNative()) {
            TTFeedAd tTFeedAd = this.nativeAds;
            return tTFeedAd != null ? CsjUtil.getMReqId(tTFeedAd.getMediationManager().getBestEcpm()) : "";
        }
        TTFullScreenVideoAd tTFullScreenVideoAd = this.newVersionAd;
        return tTFullScreenVideoAd != null ? CsjUtil.getMReqId(tTFullScreenVideoAd.getMediationManager().getBestEcpm()) : "";
    }

    @Override // com.yfanads.ads.chanel.csj.CsjInterstitialAdapter, com.yfanads.android.core.BaseChanelAdapter
    public int getAdnId() {
        return YFAdsConst.ReportAdnIdValue.CSJ_GROMORE.getValue();
    }

    @Override // com.yfanads.ads.chanel.csj.CsjInterstitialAdapter, com.yfanads.android.core.BaseChanelAdapter
    public void startLoadAD(Context context) {
        if (context instanceof Activity) {
            super.startLoadAD(context);
            return;
        }
        YFLog.error(this.tag + " groMore context " + context);
        handleFailed(YFAdError.parseErr(YFAdError.ERROR_CSJ_CONTEXT));
    }

    @Override // com.yfanads.ads.chanel.csj.CsjInterstitialAdapter
    public void updPrice() {
        try {
            if (isNative()) {
                TTFeedAd tTFeedAd = this.nativeAds;
                if (tTFeedAd != null && tTFeedAd.getMediationManager() != null && this.nativeAds.getMediationManager().getBestEcpm() != null) {
                    this.ecpm = ((long) Double.parseDouble(this.nativeAds.getMediationManager().getBestEcpm().getEcpm())) + "";
                    YFLog.high(this.tag + "updPrice ep_" + this.ecpm);
                }
            } else {
                TTFullScreenVideoAd tTFullScreenVideoAd = this.newVersionAd;
                if (tTFullScreenVideoAd != null && tTFullScreenVideoAd.getMediationManager() != null && this.newVersionAd.getMediationManager().getBestEcpm() != null) {
                    this.ecpm = ((long) Double.parseDouble(this.newVersionAd.getMediationManager().getBestEcpm().getEcpm())) + "";
                    YFLog.high(this.tag + "updPrice ep_" + this.ecpm);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
