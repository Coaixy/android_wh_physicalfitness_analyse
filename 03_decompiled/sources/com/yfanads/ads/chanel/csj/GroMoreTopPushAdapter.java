package com.yfanads.ads.chanel.csj;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.yfanads.ads.chanel.csj.utils.CsjUtil;
import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.core.toppush.YFTopPushSetting;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.template.TopPushTemplateData;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GroMoreTopPushAdapter extends CsjTopPushAdapter {
    public GroMoreTopPushAdapter(YFTopPushSetting yFTopPushSetting) {
        super(yFTopPushSetting);
    }

    @Override // com.yfanads.ads.chanel.csj.CsjTopPushAdapter, com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doLoadAD */
    public void lambda$startAdapterADLoad$0(final Context context) {
        CsjUtil.initGroMore(this.tag, this.sdkSupplier, context, getInitBean(), new InitUtils.InitListener() { // from class: com.yfanads.ads.chanel.csj.GroMoreTopPushAdapter.1
            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void fail(String str, String str2) {
                GroMoreTopPushAdapter.this.handleFailed(str, str2);
            }

            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void success() {
                GroMoreTopPushAdapter groMoreTopPushAdapter = GroMoreTopPushAdapter.this;
                if (groMoreTopPushAdapter.interTemplateData == null) {
                    groMoreTopPushAdapter.interTemplateData = new TopPushTemplateData(context, "", ((BaseChanelAdapter) GroMoreTopPushAdapter.this).sdkSupplier.getTemplateConf());
                }
                GroMoreTopPushAdapter.this.startLoadAD(context);
            }
        });
        sendInterruptMsg();
    }

    @Override // com.yfanads.ads.chanel.csj.CsjTopPushAdapter, com.yfanads.android.core.BaseChanelAdapter
    public String getAdReqId(int i) {
        TTFeedAd tTFeedAd;
        return (!isNative() || (tTFeedAd = this.nativeAds) == null) ? "" : CsjUtil.getMReqId(tTFeedAd.getMediationManager().getBestEcpm());
    }

    @Override // com.yfanads.ads.chanel.csj.CsjTopPushAdapter, com.yfanads.android.core.BaseChanelAdapter
    public int getAdnId() {
        return YFAdsConst.ReportAdnIdValue.CSJ_GROMORE.getValue();
    }

    @Override // com.yfanads.ads.chanel.csj.CsjTopPushAdapter, com.yfanads.android.core.BaseChanelAdapter
    public void startLoadAD(Context context) {
        if (context instanceof Activity) {
            super.startLoadAD(context);
            return;
        }
        YFLog.error(this.tag + " groMore context " + context);
        handleFailed(YFAdError.parseErr(YFAdError.ERROR_CSJ_CONTEXT));
    }

    @Override // com.yfanads.ads.chanel.csj.CsjTopPushAdapter
    public void updPrice() {
        TTFeedAd tTFeedAd;
        try {
            if (!isNative() || (tTFeedAd = this.nativeAds) == null || tTFeedAd.getMediationManager() == null || this.nativeAds.getMediationManager().getBestEcpm() == null) {
                return;
            }
            this.ecpm = ((long) Double.parseDouble(this.nativeAds.getMediationManager().getBestEcpm().getEcpm())) + "";
            YFLog.high(this.tag + "updPrice ep_" + this.ecpm);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
