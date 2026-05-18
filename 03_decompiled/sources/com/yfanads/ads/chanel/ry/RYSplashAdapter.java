package com.yfanads.ads.chanel.ry;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.api.splash.SplashAdLoadListener;
import com.hihonor.adsdk.base.api.splash.SplashExpressAd;
import com.hihonor.adsdk.base.callback.AdListener;
import com.hihonor.adsdk.splash.SplashAdLoad;
import com.yfanads.ads.chanel.ry.utils.RYUtil;
import com.yfanads.android.core.splash.YFSplashSetting;
import com.yfanads.android.custom.SplashCustomAdapter;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RYSplashAdapter extends SplashCustomAdapter implements SplashAdLoadListener {
    private SplashExpressAd splashExpressAd;
    private final String tag;

    public RYSplashAdapter(YFSplashSetting yFSplashSetting) {
        super(yFSplashSetting);
        this.tag = "[RYSplashAdapter] ";
    }

    @Override // com.yfanads.android.custom.SplashCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    public void doDestroy() {
        SplashExpressAd splashExpressAd = this.splashExpressAd;
        if (splashExpressAd != null) {
            splashExpressAd.release();
            this.splashExpressAd = null;
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doLoadAD */
    public void lambda$startAdapterADLoad$0(final Context context) {
        RYUtil.initRY("[RYSplashAdapter] ", this.sdkSupplier, context, getInitBean(), new InitUtils.InitListener() { // from class: com.yfanads.ads.chanel.ry.RYSplashAdapter.1
            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void fail(String str, String str2) {
                RYSplashAdapter.this.handleFailed(str, str2);
            }

            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void success() {
                RYSplashAdapter.this.startLoadAD(context);
            }
        });
        sendInterruptMsg();
    }

    @Override // com.yfanads.android.custom.SplashCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doShowAD */
    public void lambda$showAds$1(Activity activity, ViewGroup viewGroup) {
        SplashExpressAd splashExpressAd;
        handleShowApiInvoke();
        if (Util.isActivityDestroyed(activity) || (splashExpressAd = this.splashExpressAd) == null || viewGroup == null) {
            handleShowFailed("[RYSplashAdapter]  activity is isActivityDestroyed");
        } else {
            splashExpressAd.setAdListener(new AdListener() { // from class: com.yfanads.ads.chanel.ry.RYSplashAdapter.2
                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdClicked() {
                    YFLog.high("[RYSplashAdapter]  onAdClicked ");
                    RYSplashAdapter.this.handleClick();
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdClosed() {
                    YFLog.high("[RYSplashAdapter]  onAdClosed ");
                    RYSplashAdapter.this.handleClose();
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdImpression() {
                    YFLog.high("[RYSplashAdapter]  onAdImpression ");
                    RYSplashAdapter.this.handleExposure();
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdImpressionFailed(int i, String str) {
                    YFLog.high("[RYSplashAdapter]  onAdImpressionFailed " + i + "," + str);
                    if (RYSplashAdapter.this.isStartShow()) {
                        RYSplashAdapter.this.handleRenderFailed(i, str);
                    }
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdSkip(int i) {
                    YFLog.high("[RYSplashAdapter]  onAdSkip " + i);
                    RYSplashAdapter.this.handleClose(true);
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onMiniAppStarted() {
                    YFLog.high("[RYSplashAdapter]  onMiniAppStarted ");
                    super.onMiniAppStarted();
                }
            });
            super.doShowAD(viewGroup, this.splashExpressAd.getExpressAdView());
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public int getAdnId() {
        return YFAdsConst.ReportAdnIdValue.RY.getValue();
    }

    @Override // com.hihonor.adsdk.base.callback.BaseListener
    public void onFailed(String str, String str2) {
        YFLog.high("[RYSplashAdapter]  onFailed " + str + "," + str2);
        handleFailed(str, str2);
    }

    @Override // com.hihonor.adsdk.base.api.splash.SplashAdLoadListener
    public void onLoadSuccess(SplashExpressAd splashExpressAd) {
        this.splashExpressAd = splashExpressAd;
        handleSucceed();
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void sendLossBiddingResult(SdkSupplier sdkSupplier, SdkSupplier sdkSupplier2) {
        SplashExpressAd splashExpressAd = this.splashExpressAd;
        if (splashExpressAd == null || sdkSupplier == null) {
            return;
        }
        splashExpressAd.sendLossNotification(sdkSupplier.ecpm, ErrorCode.AD_BID_FAILED, sdkSupplier.getAdnId());
        StringBuilder sb = new StringBuilder();
        sb.append("[RYSplashAdapter]  sendBiddingLossResult current=");
        SdkSupplier sdkSupplier3 = this.sdkSupplier;
        sb.append(sdkSupplier3 != null ? sdkSupplier3.toShortString() : "");
        sb.append(" win=");
        sb.append(UrlConst.isTestEnv() ? sdkSupplier.toShortString() : "");
        YFLog.high(sb.toString());
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void sendSucBiddingResult(SdkSupplier sdkSupplier) {
        SplashExpressAd splashExpressAd = this.splashExpressAd;
        if (splashExpressAd != null) {
            splashExpressAd.sendWinNotification(sdkSupplier != null ? (int) sdkSupplier.ecpm : 0L);
            StringBuilder sb = new StringBuilder();
            sb.append("[RYSplashAdapter]  sendBiddingSucResult current=");
            SdkSupplier sdkSupplier2 = this.sdkSupplier;
            String str = "";
            sb.append(sdkSupplier2 != null ? sdkSupplier2.toShortString() : "");
            sb.append("  loss=");
            if (UrlConst.isTestEnv() && sdkSupplier != null) {
                str = sdkSupplier.toShortString();
            }
            sb.append(str);
            YFLog.high(sb.toString());
        }
    }

    @Override // com.yfanads.android.custom.SplashCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    public void startLoadAD(Context context) {
        if (this.isDestroy || this.mSplashSetting == null) {
            YFLog.error("[RYSplashAdapter]  isDestroy or setting null");
            return;
        }
        int[] sizePx = getSizePx();
        new SplashAdLoad.Builder().setSplashAdLoadListener(this).setAdSlot(new AdSlot.Builder().setSlotId(this.sdkSupplier.getPotId()).setTimeOutMillis(this.sdkSupplier.requestTimeout > 0 ? (int) r0 : 3000).setLoadType(-1).build()).build().loadAd();
        StringBuilder sb = new StringBuilder();
        sb.append("[RYSplashAdapter] doLoadAD-- ");
        sb.append(Arrays.toString(sizePx));
        sb.append(" px, ");
        YFSplashSetting yFSplashSetting = this.mSplashSetting;
        sb.append(yFSplashSetting != null && yFSplashSetting.isCustom());
        YFLog.high(sb.toString());
    }
}
