package com.yfanads.ads.chanel.hw;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.BiddingInfo;
import com.huawei.hms.ads.BiddingParam;
import com.huawei.hms.ads.ReportUrlListener;
import com.huawei.hms.ads.splash.SplashAd;
import com.huawei.hms.ads.splash.SplashAdDisplayListener;
import com.huawei.hms.ads.splash.SplashView;
import com.huawei.hms.ads.splash.listener.SplashListener;
import com.huawei.hms.ads.splash.listener.SplashLoadListener;
import com.yfanads.ads.chanel.hw.utls.HwUtil;
import com.yfanads.android.core.splash.YFSplashSetting;
import com.yfanads.android.custom.SplashCustomAdapter;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class HwSplashAdapter extends SplashCustomAdapter {
    private SplashAd splashAd;

    public HwSplashAdapter(YFSplashSetting yFSplashSetting) {
        super(yFSplashSetting);
    }

    private int getScreenOrientation(Activity activity) {
        return activity.getResources().getConfiguration().orientation == 2 ? 0 : 1;
    }

    private SplashView getSplashView() {
        SplashView m85getSplashView = this.splashAd.m85getSplashView();
        m85getSplashView.setAudioFocusType(1);
        m85getSplashView.setAdDisplayListener(new SplashAdDisplayListener() { // from class: com.yfanads.ads.chanel.hw.HwSplashAdapter.2
            @Override // com.huawei.hms.ads.splash.SplashAdDisplayListener
            public void onAdClick() {
                YFLog.high(HwSplashAdapter.this.tag + " onAdClick");
                HwSplashAdapter.this.handleClick();
            }

            @Override // com.huawei.hms.ads.splash.SplashAdDisplayListener
            public void onAdShowed() {
                YFLog.high(HwSplashAdapter.this.tag + " onAdShowed");
                HwSplashAdapter.this.handleExposure();
            }
        });
        return m85getSplashView;
    }

    private void loadInterstitialAd(Context context) {
        int i;
        AdParam.Builder builder = new AdParam.Builder();
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.setRequestedOrientation(14);
            i = getScreenOrientation(activity);
        } else {
            i = 1;
        }
        if (isBidding()) {
            BiddingParam.Builder builder2 = new BiddingParam.Builder();
            builder2.setBidFloor(Float.valueOf(getEcpm()));
            builder2.setBidFloorCur("CNY");
            builder.addBiddingParamMap(this.sdkSupplier.getPotId(), builder2.build());
        }
        SplashAd splashAd = new SplashAd(context);
        this.splashAd = splashAd;
        splashAd.setAdParam(getPotID(), i, builder.build());
        this.splashAd.setSplashListener(new SplashListener() { // from class: com.yfanads.ads.chanel.hw.HwSplashAdapter.3
            @Override // com.huawei.hms.ads.splash.listener.SplashListener
            public void onAdDismissed() {
                YFLog.high(HwSplashAdapter.this.tag + " onAdDismissed");
                HwSplashAdapter.this.handleClose();
            }

            @Override // com.huawei.hms.ads.splash.listener.SplashListener
            public void onAdError(int i2) {
                YFLog.high(HwSplashAdapter.this.tag + " onAdError " + i2);
                HwSplashAdapter.this.handleRenderFailed(i2, "");
            }

            @Override // com.huawei.hms.ads.splash.listener.SplashListener
            public void onAdShowStart() {
                YFLog.high(HwSplashAdapter.this.tag + " onAdShowStart");
            }
        });
        this.splashAd.loadAd(new SplashLoadListener() { // from class: com.yfanads.ads.chanel.hw.HwSplashAdapter.4
            @Override // com.huawei.hms.ads.splash.listener.SplashLoadListener
            public void onAdFailed(int i2) {
                YFLog.high(HwSplashAdapter.this.tag + " onAdFailed" + i2);
            }

            @Override // com.huawei.hms.ads.splash.listener.SplashLoadListener
            public void onAdLoaded() {
                YFLog.high(HwSplashAdapter.this.tag + " handleSucceed");
                if (HwSplashAdapter.this.isBidding()) {
                    HwSplashAdapter.this.setEcpm();
                }
                HwSplashAdapter.this.handleSucceed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcpm() {
        try {
            SplashAd splashAd = this.splashAd;
            if (splashAd != null) {
                BiddingInfo biddingInfo = splashAd.getBiddingInfo();
                if (biddingInfo == null || biddingInfo.getPrice() == null) {
                    setEcpmByStr("0");
                } else {
                    setEcpmByStr(HwUtil.price2penny(biddingInfo.getPrice()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.yfanads.android.custom.SplashCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    public void doDestroy() {
        try {
            if (this.splashAd != null) {
                this.splashAd = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doLoadAD */
    public void lambda$startAdapterADLoad$0(final Context context) {
        HwUtil.initHw(this.tag, this.sdkSupplier, context, getInitBean(), new InitUtils.InitListener() { // from class: com.yfanads.ads.chanel.hw.HwSplashAdapter.1
            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void fail(String str, String str2) {
                HwSplashAdapter.this.handleFailed(str, str2);
            }

            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void success() {
                HwSplashAdapter.this.startLoadAD(context);
            }
        });
        sendInterruptMsg();
    }

    @Override // com.yfanads.android.custom.SplashCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doShowAD */
    public void lambda$showAds$1(Activity activity, ViewGroup viewGroup) {
        handleShowApiInvoke();
        SplashView splashView = getSplashView();
        if (viewGroup == null) {
            handleShowFailed(this.tag + " splashView is null");
            return;
        }
        viewGroup.removeAllViews();
        viewGroup.addView(splashView, new RelativeLayout.LayoutParams(-1, -1));
        viewGroup.bringToFront();
        if (this.splashAd.isLoaded()) {
            this.splashAd.showAd(false);
            return;
        }
        handleShowFailed(this.tag + " splashAd is not loaded");
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public int getAdnId() {
        return YFAdsConst.ReportAdnIdValue.HW.getValue();
    }

    @Override // com.yfanads.android.custom.SplashCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    public boolean isSupportCache() {
        return false;
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void sendLossBiddingResult(SdkSupplier sdkSupplier, SdkSupplier sdkSupplier2) {
        SplashAd splashAd = this.splashAd;
        if (splashAd != null) {
            splashAd.sendBiddingFailed(HwUtil.getLossBiddingInfo(sdkSupplier), new ReportUrlListener() { // from class: com.yfanads.ads.chanel.hw.HwSplashAdapter.6
                @Override // com.huawei.hms.ads.ReportUrlListener
                public void reportFailed(String str, int i) {
                    YFLog.high(HwSplashAdapter.this.tag + " sendBiddingLossResult reportFailed " + str + " code=" + i);
                }

                @Override // com.huawei.hms.ads.ReportUrlListener
                public void reportSuccess() {
                    YFLog.high(HwSplashAdapter.this.tag + " sendBiddingLossResult reportSuccess");
                }
            });
            StringBuilder sb = new StringBuilder();
            sb.append(this.tag);
            sb.append(" sendBiddingLossResult current=");
            SdkSupplier sdkSupplier3 = this.sdkSupplier;
            sb.append(sdkSupplier3 != null ? sdkSupplier3.toShortString() : "");
            sb.append(" win=");
            sb.append(UrlConst.isTestEnv() ? sdkSupplier.toShortString() : "");
            YFLog.high(sb.toString());
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void sendSucBiddingResult(SdkSupplier sdkSupplier) {
        SplashAd splashAd = this.splashAd;
        if (splashAd != null) {
            splashAd.sendBiddingSuccess(HwUtil.getWinBiddingInfo(sdkSupplier), new ReportUrlListener() { // from class: com.yfanads.ads.chanel.hw.HwSplashAdapter.5
                @Override // com.huawei.hms.ads.ReportUrlListener
                public void reportFailed(String str, int i) {
                    YFLog.high(HwSplashAdapter.this.tag + " sendBiddingSucResult reportFailed " + str + " code=" + i);
                }

                @Override // com.huawei.hms.ads.ReportUrlListener
                public void reportSuccess() {
                    YFLog.high(HwSplashAdapter.this.tag + " sendBiddingSucResult reportSuccess");
                }
            });
            StringBuilder sb = new StringBuilder();
            sb.append(this.tag);
            sb.append(" sendBiddingSucResult current=");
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
        if (!this.isDestroy && this.mSplashSetting != null) {
            loadInterstitialAd(context);
            return;
        }
        YFLog.error(this.tag + " isDestroy or setting null");
    }
}
