package com.yfanads.ads.chanel.csj;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationAdSlot;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.ads.chanel.csj.utils.CsjUtil;
import com.yfanads.android.core.shop.YFShopMallSetting;
import com.yfanads.android.custom.ShopMallCustomAdapter;
import com.yfanads.android.custom.view.AdShopMallHolder;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.template.ShopMallTemplateData;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CsjShopMallAdapter extends ShopMallCustomAdapter implements TTAdNative.FullScreenVideoAdListener, TTFullScreenVideoAd.FullScreenVideoAdInteractionListener {
    public TTFullScreenVideoAd newVersionAd;

    public CsjShopMallAdapter(YFShopMallSetting yFShopMallSetting) {
        super(yFShopMallSetting);
    }

    private void getTestData(ShopMallTemplateData shopMallTemplateData) {
        if (UrlConst.isTestEnv()) {
            try {
                String amount = UrlConst.getAmount();
                if (!TextUtils.isEmpty(amount) && amount.contains("&")) {
                    String[] split = amount.split("&");
                    shopMallTemplateData.setAmount(Integer.parseInt(split[0]), split[1]);
                }
            } catch (Exception e) {
                YFLog.error(this.tag + " bindData test custom " + e.getMessage());
            }
        }
    }

    private void loadInterstitialAd(Context context) {
        CsjUtil.getADManger().createAdNative(context).loadFullScreenVideoAd(new AdSlot.Builder().setCodeId(this.sdkSupplier.getPotId()).setMediationAdSlot(new MediationAdSlot.Builder().setMuted(this.sdkSupplier.isMute()).setVolume(0.7f).build()).setSupportDeepLink(true).build(), this);
    }

    @Override // com.yfanads.android.custom.ShopMallCustomAdapter
    public void bindData(Activity activity, ShopMallTemplateData shopMallTemplateData, AdShopMallHolder adShopMallHolder) {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.newVersionAd;
        if (tTFullScreenVideoAd == null || tTFullScreenVideoAd.getMediaExtraInfo() == null) {
            return;
        }
        Object obj = this.newVersionAd.getMediaExtraInfo().get("mall_new_user_bonus");
        if (obj != null) {
            try {
                YFLog.high(this.tag + " bindData by mall_new_user_bonus " + obj);
                shopMallTemplateData.setAmount(1, (String) obj);
                return;
            } catch (Exception e) {
                YFLog.error(this.tag + " bindData0 " + e.getMessage());
            }
        }
        try {
            Object obj2 = this.newVersionAd.getMediaExtraInfo().get("mall_bonus");
            if (obj2 instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj2;
                String optString = jSONObject.optString("amount");
                int optInt = jSONObject.optInt("type");
                YFLog.high(this.tag + " bindData by mall_bonus " + optInt + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + optString);
                shopMallTemplateData.setAmount(optInt, optString);
                return;
            }
        } catch (Exception e2) {
            YFLog.error(this.tag + " bindData1 " + e2.getMessage());
        }
        try {
            Object obj3 = this.newVersionAd.getMediaExtraInfo().get("coupon");
            if (obj3 instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj3;
                boolean optBoolean = jSONObject2.optBoolean("has_coupon");
                Integer valueOf = Integer.valueOf(jSONObject2.optInt("amount"));
                YFLog.high(this.tag + " bindData by coupon " + optBoolean + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + valueOf);
                shopMallTemplateData.setAmount(3, String.valueOf(valueOf));
                return;
            }
        } catch (Exception e3) {
            YFLog.error(this.tag + " bindData2 " + e3.getMessage());
        }
        getTestData(shopMallTemplateData);
    }

    @Override // com.yfanads.android.custom.ShopMallCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    public void doDestroy() {
        super.doDestroy();
        try {
            TTFullScreenVideoAd tTFullScreenVideoAd = this.newVersionAd;
            if (tTFullScreenVideoAd != null && tTFullScreenVideoAd.getMediationManager() != null) {
                this.newVersionAd.getMediationManager().destroy();
            }
            this.newVersionAd = null;
        } catch (Exception e) {
            YFLog.error(this.tag + " doDestroy " + e.getMessage());
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doLoadAD */
    public void lambda$startAdapterADLoad$0(final Context context) {
        CsjUtil.initCsj(this.tag, this.sdkSupplier, context, getInitBean(), new InitUtils.InitListener() { // from class: com.yfanads.ads.chanel.csj.CsjShopMallAdapter.1
            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void fail(String str, String str2) {
                CsjShopMallAdapter.this.handleFailed(str, str2);
            }

            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void success() {
                CsjShopMallAdapter.this.startLoadAD(context);
            }
        });
        sendInterruptMsg();
    }

    @Override // com.yfanads.android.custom.ShopMallCustomAdapter
    public void doShowAD(Activity activity) {
        try {
            addView(activity);
        } catch (Exception e) {
            YFLog.error(this.tag + " updPrice " + e.getMessage());
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public String getAdReqId(int i) {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.newVersionAd;
        return tTFullScreenVideoAd != null ? CsjUtil.getReqId(tTFullScreenVideoAd.getMediaExtraInfo()) : "";
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public int getAdnId() {
        return YFAdsConst.ReportAdnIdValue.CSJ.getValue();
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public boolean isBidding() {
        SdkSupplier sdkSupplier = this.sdkSupplier;
        return sdkSupplier != null && sdkSupplier.isBidding() && CsjUtil.isSupportBidding;
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public boolean isReady() {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.newVersionAd;
        return (tTFullScreenVideoAd == null || tTFullScreenVideoAd.getMediaExtraInfo() == null || !this.newVersionAd.getMediationManager().isReady()) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onAdClose() {
        YFLog.high(this.tag + "newVersionAd onAdClose");
        closeAds();
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onAdShow() {
        YFLog.high(this.tag + "newVersionAd onAdShow");
        handleExposure();
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() {
        YFLog.high(this.tag + "newVersionAd onAdVideoBarClick");
        handleClick();
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
    public void onError(int i, String str) {
        handleFailed(i, str);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
    public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
        try {
            YFLog.high(this.tag + "onFullScreenVideoAdLoad");
            this.newVersionAd = tTFullScreenVideoAd;
            if (tTFullScreenVideoAd == null) {
                handleFailed(YFAdError.ERROR_DATA_NULL, "new ints ad null");
            } else {
                tTFullScreenVideoAd.setFullScreenVideoAdInteractionListener(this);
                handleSucceed();
            }
        } catch (Throwable th) {
            YFLog.error(this.tag + " onFullScreenVideoAdLoad " + th.getMessage());
            handleFailed(YFAdError.ERROR_EXCEPTION_LOAD, "");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
    public void onFullScreenVideoCached() {
        YFLog.high(this.tag + "onFullScreenVideoCached");
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onSkippedVideo() {
        YFLog.high(this.tag + "newVersionAd onSkippedVideo");
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onVideoComplete() {
        YFLog.high(this.tag + "newVersionAd onVideoComplete");
    }

    @Override // com.yfanads.android.custom.ShopMallCustomAdapter
    public void skipToFloatingMallPage(Activity activity, String str) {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.newVersionAd;
        if (tTFullScreenVideoAd == null || activity == null) {
            handleShowFailed();
        } else {
            tTFullScreenVideoAd.showFullScreenVideoAd(activity);
        }
        super.skipToFloatingMallPage(activity, str);
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void startLoadAD(Context context) {
        if (!this.isDestroy && this.setting != null) {
            loadInterstitialAd(context);
            return;
        }
        YFLog.error(this.tag + " isDestroy or setting null");
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
    public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
        String str = "";
        if (tTFullScreenVideoAd != null) {
            try {
                str = tTFullScreenVideoAd.toString();
            } catch (Throwable th) {
                YFLog.error(this.tag + " onFullScreenVideoCached " + th.getMessage());
                return;
            }
        }
        YFLog.high(this.tag + "onFullScreenVideoCached( " + str + ")");
    }
}
