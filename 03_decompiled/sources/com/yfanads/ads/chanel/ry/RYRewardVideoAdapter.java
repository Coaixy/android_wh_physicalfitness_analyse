package com.yfanads.ads.chanel.ry;

import android.app.Activity;
import android.content.Context;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.api.reward.RewardAdLoadListener;
import com.hihonor.adsdk.base.api.reward.RewardExpressAd;
import com.hihonor.adsdk.base.api.reward.RewardItem;
import com.hihonor.adsdk.base.callback.AdListener;
import com.hihonor.adsdk.reward.RewardAdLoad;
import com.yfanads.ads.chanel.ry.utils.RYUtil;
import com.yfanads.android.core.reward.YFRewardServerCallBackInf;
import com.yfanads.android.core.reward.YFRewardVideoSetting;
import com.yfanads.android.custom.RewardCustomAdapter;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RYRewardVideoAdapter extends RewardCustomAdapter implements RewardAdLoadListener {
    RewardExpressAd ad;

    public RYRewardVideoAdapter(YFRewardVideoSetting yFRewardVideoSetting) {
        super(yFRewardVideoSetting);
    }

    @Override // com.yfanads.android.custom.RewardCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    public void doDestroy() {
        RewardExpressAd rewardExpressAd = this.ad;
        if (rewardExpressAd != null) {
            rewardExpressAd.release();
            this.ad = null;
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doLoadAD */
    public void lambda$startAdapterADLoad$0(final Context context) {
        RYUtil.initRY(this.tag, this.sdkSupplier, context, getInitBean(), new InitUtils.InitListener() { // from class: com.yfanads.ads.chanel.ry.RYRewardVideoAdapter.1
            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void fail(String str, String str2) {
                RYRewardVideoAdapter.this.handleFailed(str, str2);
            }

            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void success() {
                RYRewardVideoAdapter.this.startLoadAD(context);
            }
        });
        sendInterruptMsg();
    }

    @Override // com.yfanads.android.custom.RewardCustomAdapter
    public void doShowAD(Activity activity) {
        RewardExpressAd rewardExpressAd = this.ad;
        if (rewardExpressAd != null) {
            rewardExpressAd.setAdListener(new AdListener() { // from class: com.yfanads.ads.chanel.ry.RYRewardVideoAdapter.2
                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdClicked() {
                    YFLog.debug(RYRewardVideoAdapter.this.tag + " onAdClicked ");
                    RYRewardVideoAdapter.this.handleClick();
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdClosed() {
                    YFLog.debug(RYRewardVideoAdapter.this.tag + " onAdClosed ");
                    RYRewardVideoAdapter.this.handleClose();
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdImpression() {
                    YFLog.debug(RYRewardVideoAdapter.this.tag + " onAdImpression ");
                    RYRewardVideoAdapter.this.handleExposure();
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdImpressionFailed(int i, String str) {
                    YFLog.debug(RYRewardVideoAdapter.this.tag + " onAdImpressionFailed ");
                    if (RYRewardVideoAdapter.this.isStartShow()) {
                        RYRewardVideoAdapter.this.handleRenderFailed(i, str);
                    }
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onAdSkip(int i) {
                    YFLog.debug(RYRewardVideoAdapter.this.tag + " onAdSkip ");
                    RYRewardVideoAdapter.this.handleClose(true);
                }

                @Override // com.hihonor.adsdk.base.callback.AdListener
                public void onMiniAppStarted() {
                    super.onMiniAppStarted();
                }
            });
            this.ad.show(activity, new RewardExpressAd.RewardAdStatusListener() { // from class: com.yfanads.ads.chanel.ry.RYRewardVideoAdapter.3
                @Override // com.hihonor.adsdk.base.api.reward.RewardExpressAd.RewardAdStatusListener
                public void onRewardAdClosed() {
                    YFLog.debug(RYRewardVideoAdapter.this.tag + " onRewardAdClosed ");
                    RYRewardVideoAdapter.this.handleClose();
                }

                @Override // com.hihonor.adsdk.base.api.reward.RewardExpressAd.RewardAdStatusListener
                public void onRewardAdOpened() {
                    YFLog.debug(RYRewardVideoAdapter.this.tag + " onRewardAdOpened ");
                }

                @Override // com.hihonor.adsdk.base.api.reward.RewardExpressAd.RewardAdStatusListener
                public void onRewarded(RewardItem rewardItem) {
                    try {
                        YFLog.high(RYRewardVideoAdapter.this.tag + " onReward");
                        RYRewardVideoAdapter.this.reportSdk(YFAdsConst.ReportETypeValue.SDK_REWARD.getValue());
                        YFRewardServerCallBackInf yFRewardServerCallBackInf = new YFRewardServerCallBackInf();
                        YFRewardServerCallBackInf.RyRewardInf ryRewardInf = new YFRewardServerCallBackInf.RyRewardInf(rewardItem.getType(), 0.0d);
                        yFRewardServerCallBackInf.rewardInf = ryRewardInf;
                        YFRewardVideoSetting yFRewardVideoSetting = RYRewardVideoAdapter.this.rewardSetting;
                        if (yFRewardVideoSetting != null) {
                            ryRewardInf.setAppExtra(yFRewardVideoSetting.getAppExtra());
                        }
                        RYRewardVideoAdapter.this.handleReward(yFRewardServerCallBackInf);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }

                @Override // com.hihonor.adsdk.base.api.reward.RewardExpressAd.RewardAdStatusListener
                public void onVideoError(int i) {
                    YFLog.high(RYRewardVideoAdapter.this.tag + "onVideoError " + i);
                }
            });
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public int getAdnId() {
        return YFAdsConst.ReportAdnIdValue.RY.getValue();
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public boolean isReady() {
        return isStartShow();
    }

    @Override // com.hihonor.adsdk.base.callback.BaseListener
    public void onFailed(String str, String str2) {
        handleFailed(str, str2);
    }

    @Override // com.hihonor.adsdk.base.api.reward.RewardAdLoadListener
    public void onLoadSuccess(RewardExpressAd rewardExpressAd) {
        YFLog.high(this.tag + " onLoadSuccess");
        this.ad = rewardExpressAd;
        handleSucceed();
        setVideoCached(true);
        handleCached();
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void sendLossBiddingResult(SdkSupplier sdkSupplier, SdkSupplier sdkSupplier2) {
        RewardExpressAd rewardExpressAd = this.ad;
        if (rewardExpressAd == null || sdkSupplier == null) {
            return;
        }
        rewardExpressAd.sendLossNotification(sdkSupplier.ecpm, ErrorCode.AD_BID_FAILED, sdkSupplier.getAdnId());
        StringBuilder sb = new StringBuilder();
        sb.append(this.tag);
        sb.append(" sendBiddingLossResult current=");
        SdkSupplier sdkSupplier3 = this.sdkSupplier;
        sb.append(sdkSupplier3 != null ? sdkSupplier3.toShortString() : "");
        sb.append(" win=");
        sb.append(UrlConst.isTestEnv() ? sdkSupplier.toShortString() : "");
        YFLog.high(sb.toString());
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void sendSucBiddingResult(SdkSupplier sdkSupplier) {
        RewardExpressAd rewardExpressAd = this.ad;
        if (rewardExpressAd != null) {
            rewardExpressAd.sendWinNotification(sdkSupplier != null ? (int) sdkSupplier.ecpm : 0L);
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

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void startLoadAD(Context context) {
        if (!this.isDestroy && this.rewardSetting != null) {
            new RewardAdLoad.Builder().setRewardAdLoadListener(this).setAdSlot(new AdSlot.Builder().setSlotId(this.sdkSupplier.getPotId()).build()).build().loadAd();
        } else {
            YFLog.error(this.tag + " isDestroy or setting null");
        }
    }
}
