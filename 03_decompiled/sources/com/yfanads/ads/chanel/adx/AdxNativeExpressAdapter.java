package com.yfanads.ads.chanel.adx;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.ads.chanel.adx.AdxNativeExpressAdapter;
import com.yfanads.ads.chanel.adx.model.AdxNativeAds;
import com.yfanads.ads.chanel.adx.utils.AdxSdkUtil;
import com.yfanads.android.adx.AdxSDK;
import com.yfanads.android.adx.R;
import com.yfanads.android.adx.api.AdVideoPlayConfig;
import com.yfanads.android.adx.api.AdxScene;
import com.yfanads.android.adx.api.LoadManager;
import com.yfanads.android.adx.core.model.AdxImage;
import com.yfanads.android.adx.core.model.AdxNativeAd;
import com.yfanads.android.adx.service.a;
import com.yfanads.android.adx.service.c;
import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.core.nat.YFNativeExpressSetting;
import com.yfanads.android.core.render.api.YFNativeCall;
import com.yfanads.android.custom.NativeExpressCustomAdapter;
import com.yfanads.android.custom.view.AdBannerViewHolder;
import com.yfanads.android.custom.view.AdBaseViewHolder;
import com.yfanads.android.custom.view.OnFeedClickListener;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.libs.thirdpart.lottie.LottieAnimationView;
import com.yfanads.android.libs.utils.YFOptional;
import com.yfanads.android.model.AdInfo;
import com.yfanads.android.model.DownloadAppInfo;
import com.yfanads.android.model.FeedCom;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.template.BannerTemplateData;
import com.yfanads.android.model.template.BaseTemplateData;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.ViewUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import defpackage.o0OoOoOo;
import defpackage.oo0oOO0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AdxNativeExpressAdapter extends NativeExpressCustomAdapter implements YFNativeCall {
    private boolean isAuto;
    private boolean isShakeAction;
    private boolean isShakeActionOne;
    List<AdxNativeAd> nativeAds2;

    public static class AdxExpViewListener extends NativeExpressCustomAdapter.ExpViewListener<AdxNativeExpressAdapter> implements AdxNativeAd.AdInteractionListener {
        private final AdClickListener clickListener;
        private final int index;
        private boolean isDownloadDialogShow;
        private final ViewGroup viewGroup;

        public interface AdClickListener {
            void handleClick();
        }

        public AdxExpViewListener(int i, ViewGroup viewGroup, AdxNativeExpressAdapter adxNativeExpressAdapter, AdClickListener adClickListener) {
            super(adxNativeExpressAdapter);
            this.isDownloadDialogShow = false;
            this.index = i;
            this.viewGroup = viewGroup;
            this.clickListener = adClickListener;
        }

        private void updActionShake() {
            AdClickListener adClickListener;
            if (getAdapter() == null || !getAdapter().needUpdateAction() || (adClickListener = this.clickListener) == null) {
                return;
            }
            adClickListener.handleClick();
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
            return false;
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onAdClickedSuccess(boolean z, boolean z2, boolean z3) {
            YFLog.high("onAdClickedSuccess " + z + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + z2);
            if (!z2 || this.isDownloadDialogShow) {
                return;
            }
            getAdapter().downLoadToast();
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onAdHide() {
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onAdShakeCancel() {
            updActionShake();
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onAdShakeSuccess(boolean z, boolean z2, boolean z3) {
            YFLog.high("onAdShakeSuccess " + z + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + z2);
            updActionShake();
            if (!z2 || this.isDownloadDialogShow) {
                return;
            }
            getAdapter().downLoadToast();
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onAdShow() {
            YFLog.high("onAdShow ~" + this.index);
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onDownloadTipsDismiss() {
            this.isDownloadDialogShow = false;
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onDownloadTipsShow() {
            this.isDownloadDialogShow = true;
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onExposure(boolean z) {
            if (z) {
                getAdapter().handleExposure();
            } else {
                getAdapter().handleFailed(YFAdError.ERROR_ADX_EXPOSURE, "exposure url empty");
            }
        }

        @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
        public void onHandleClick(boolean z) {
            YFLog.debug("onHandleClick ~" + this.index);
            getAdapter().handleClick(this.index, z);
        }
    }

    public AdxNativeExpressAdapter(YFNativeExpressSetting yFNativeExpressSetting) {
        super(yFNativeExpressSetting);
    }

    private void bindImageViews(Activity activity, final AdBannerViewHolder adBannerViewHolder, final AdxNativeAd adxNativeAd, final BannerTemplateData bannerTemplateData, Map<View, Integer> map, int i) {
        if (activity != null) {
            adxNativeAd.registerViewForInteraction(activity, a.NATIVE_EXPRESS, adBannerViewHolder.viewGroup, map, new AdxNativeAd.InteractionConf(this.isAuto, bannerTemplateData), new AdxExpViewListener(i, adBannerViewHolder.showArea, this, new AdxExpViewListener.AdClickListener() { // from class: com.yfanads.ads.chanel.adx.OooO0O0
                @Override // com.yfanads.ads.chanel.adx.AdxNativeExpressAdapter.AdxExpViewListener.AdClickListener
                public final void handleClick() {
                    AdxNativeExpressAdapter.this.lambda$bindImageViews$5(bannerTemplateData, adBannerViewHolder, adxNativeAd);
                }
            }));
            final FragmentManager fragmentManager = activity.getFragmentManager();
            adBannerViewHolder.dislikeBtn.setOnClickListener(new View.OnClickListener() { // from class: o0O000Oo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AdxNativeExpressAdapter.this.lambda$bindImageViews$6(fragmentManager, adxNativeAd, view);
                }
            });
        }
        if (bannerTemplateData.isTemplateV3()) {
            adBannerViewHolder.showImg.post(new Runnable() { // from class: o0O000o0
                @Override // java.lang.Runnable
                public final void run() {
                    AdxNativeExpressAdapter.this.lambda$bindImageViews$7(adxNativeAd, adBannerViewHolder);
                }
            });
        }
    }

    private void bindMediaView(Activity activity, final AdBannerViewHolder adBannerViewHolder, final AdxNativeAd adxNativeAd, final BannerTemplateData bannerTemplateData, Map<View, Integer> map, final int i) {
        if (activity != null) {
            adxNativeAd.registerViewForInteraction(activity, a.NATIVE_EXPRESS, adBannerViewHolder.viewGroup, map, new AdxNativeAd.InteractionConf(this.isAuto, bannerTemplateData), new AdxExpViewListener(i, adBannerViewHolder.showArea, this, new AdxExpViewListener.AdClickListener() { // from class: com.yfanads.ads.chanel.adx.OooO00o
                @Override // com.yfanads.ads.chanel.adx.AdxNativeExpressAdapter.AdxExpViewListener.AdClickListener
                public final void handleClick() {
                    AdxNativeExpressAdapter.this.lambda$bindMediaView$2(bannerTemplateData, adBannerViewHolder, adxNativeAd);
                }
            }));
            final FragmentManager fragmentManager = activity.getFragmentManager();
            adBannerViewHolder.dislikeBtn.setOnClickListener(new View.OnClickListener() { // from class: o0O000O
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AdxNativeExpressAdapter.this.lambda$bindMediaView$3(fragmentManager, adxNativeAd, view);
                }
            });
        }
        AdVideoPlayConfig build = new AdVideoPlayConfig.Builder().videoAutoPlayType(1).videoSoundEnable(true ^ bannerTemplateData.isMute()).build();
        YFLog.debug(this.tag + "[video] bindMediaView videoPlayConfig.isVideoSoundEnable:" + build.isVideoSoundEnable());
        final View videoView = adxNativeAd.getVideoView(getContext(), build);
        adxNativeAd.setVideoPlayListener(new AdxNativeAd.VideoPlayListener() { // from class: com.yfanads.ads.chanel.adx.AdxNativeExpressAdapter.4
            @Override // com.yfanads.android.adx.core.model.AdxNativeAd.VideoPlayListener
            public void onVideoPlayComplete() {
                AdxNativeExpressAdapter.this.updateWithVideoPlayComplete(adBannerViewHolder, i);
            }

            @Override // com.yfanads.android.adx.core.model.AdxNativeAd.VideoPlayListener
            public void onVideoPlayError(int i2, int i3) {
            }

            @Override // com.yfanads.android.adx.core.model.AdxNativeAd.VideoPlayListener
            public void onVideoPlayStart() {
                AdxNativeExpressAdapter.this.updateWithVideoPlayStart(adBannerViewHolder, bannerTemplateData, adxNativeAd, videoView);
            }
        });
    }

    private void complianceContent(AdBannerViewHolder adBannerViewHolder, BannerTemplateData bannerTemplateData, AdxNativeAd adxNativeAd) {
        if (adxNativeAd.getInteractionType() == 1) {
            complianceView(adBannerViewHolder, bannerTemplateData, new DownloadAppInfo(adxNativeAd.getAppName(), adxNativeAd.getAppVersion(), adxNativeAd.getCorporationName(), adxNativeAd.getIntroductionInfoUrl(), adxNativeAd.getPermissionInfoUrl(), adxNativeAd.getAppPrivacyUrl()));
        } else {
            adBannerViewHolder.complianceContent.setVisibility(8);
        }
    }

    private AdxNativeAd getAdNative(int i) {
        if (!YFListUtils.isEmpty(this.nativeAds2) && i < this.nativeAds2.size()) {
            return this.nativeAds2.get(i);
        }
        YFLog.error("bindData error " + i);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindData$0(boolean z, AdxNativeAd adxNativeAd, int i, View view) {
        if (z) {
            adxNativeAd.reportAdInfo(18, null);
        }
        closeAds(i);
        adxNativeAd.unRegisterViewAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindImageViews$5(BannerTemplateData bannerTemplateData, AdBannerViewHolder adBannerViewHolder, AdxNativeAd adxNativeAd) {
        bannerTemplateData.resetActivityStyle(BaseTemplateData.InteractiveStyle.CLICK_V3.getValue());
        updateShakeAction(bannerTemplateData);
        adBannerViewHolder.updateShowView(getContext(), bannerTemplateData);
        updateDownload(bannerTemplateData, adBannerViewHolder, adxNativeAd);
        YFOptional.ofNullable(adxNativeAd).ifPresentRun(new o0OoOoOo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindImageViews$6(FragmentManager fragmentManager, final AdxNativeAd adxNativeAd, View view) {
        showFeedBackDialog(fragmentManager, "dislike", new OnFeedClickListener() { // from class: com.yfanads.ads.chanel.adx.AdxNativeExpressAdapter.5
            @Override // com.yfanads.android.custom.view.OnFeedClickListener
            public void onDismiss() {
            }

            @Override // com.yfanads.android.custom.view.OnFeedClickListener
            public void onTraceFeed() {
                adxNativeAd.traceData(((BaseChanelAdapter) AdxNativeExpressAdapter.this).sdkSupplier != null ? ((BaseChanelAdapter) AdxNativeExpressAdapter.this).sdkSupplier.getTemplateConf() : null, new FeedCom(c.a.f12505a.e, AdxSdkUtil.getReqAdId(((BaseChanelAdapter) AdxNativeExpressAdapter.this).sdkSupplier), AdxNativeExpressAdapter.this.getRequestId()), false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindImageViews$7(AdxNativeAd adxNativeAd, AdBannerViewHolder adBannerViewHolder) {
        int videoWidth = adxNativeAd.getVideoWidth();
        int videoHeight = adxNativeAd.getVideoHeight();
        updateMaterialArea(adBannerViewHolder.showImg, adBannerViewHolder.showImg.getWidth(), adBannerViewHolder.showImg.getHeight(), videoWidth, videoHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindMediaView$2(BannerTemplateData bannerTemplateData, AdBannerViewHolder adBannerViewHolder, AdxNativeAd adxNativeAd) {
        bannerTemplateData.resetActivityStyle(BaseTemplateData.InteractiveStyle.CLICK_V3.getValue());
        updateShakeAction(bannerTemplateData);
        adBannerViewHolder.updateShowView(getContext(), bannerTemplateData);
        updateDownload(bannerTemplateData, adBannerViewHolder, adxNativeAd);
        YFOptional.ofNullable(adxNativeAd).ifPresentRun(new o0OoOoOo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindMediaView$3(FragmentManager fragmentManager, final AdxNativeAd adxNativeAd, View view) {
        showFeedBackDialog(fragmentManager, "dislike", new OnFeedClickListener() { // from class: com.yfanads.ads.chanel.adx.AdxNativeExpressAdapter.3
            @Override // com.yfanads.android.custom.view.OnFeedClickListener
            public void onDismiss() {
            }

            @Override // com.yfanads.android.custom.view.OnFeedClickListener
            public void onTraceFeed() {
                adxNativeAd.traceData(((BaseChanelAdapter) AdxNativeExpressAdapter.this).sdkSupplier != null ? ((BaseChanelAdapter) AdxNativeExpressAdapter.this).sdkSupplier.getTemplateConf() : null, new FeedCom(c.a.f12505a.e, AdxSdkUtil.getReqAdId(((BaseChanelAdapter) AdxNativeExpressAdapter.this).sdkSupplier), AdxNativeExpressAdapter.this.getRequestId()), false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateWithVideoPlayStart$4(AdBaseViewHolder adBaseViewHolder, AdxNativeAd adxNativeAd, BannerTemplateData bannerTemplateData, View view) {
        int width = adBaseViewHolder.mediaViewFrame.getWidth();
        int height = adBaseViewHolder.mediaViewFrame.getHeight();
        int videoWidth = adxNativeAd.getVideoWidth();
        int videoHeight = adxNativeAd.getVideoHeight();
        if (bannerTemplateData.isTemplateV3()) {
            updateMaterialArea(adBaseViewHolder.mediaViewFrame, width, height, videoWidth, videoHeight);
        } else if (videoWidth > 0 && videoHeight > 0) {
            ViewUtils.setViewSize(adBaseViewHolder.mediaViewFrame, (int) ((videoWidth / videoHeight) * height), height);
        }
        if (view == null || view.getParent() != null) {
            return;
        }
        adBaseViewHolder.mediaViewFrame.removeAllViews();
        adBaseViewHolder.mediaViewFrame.addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadInterstitialAds() {
        AdxSDK.getLoadManager().loadNativeAd(new AdxScene.Builder(AdxSdkUtil.getAdId(this.sdkSupplier)).setEcpm(getEcpm()).setReqId(getRequestId()).adStyle(2).build(), new LoadManager.NativeAdListener() { // from class: com.yfanads.ads.chanel.adx.AdxNativeExpressAdapter.2
            @Override // com.yfanads.android.adx.api.LoadManager.NativeAdListener
            public void onError(int i, String str) {
                YFLog.high(AdxNativeExpressAdapter.this.tag + " onError " + i + str);
                AdxNativeExpressAdapter.this.handleFailed(i, str);
            }

            @Override // com.yfanads.android.adx.api.LoadManager.NativeAdListener
            public void onNativeAdLoad(List<AdxNativeAd> list) {
                YFLog.high(AdxNativeExpressAdapter.this.tag + "onNativeAdLoad");
                if (list != null) {
                    try {
                        if (!list.isEmpty() && list.get(0) != null) {
                            AdxNativeExpressAdapter.this.updData(list);
                            AdxNativeExpressAdapter.this.handleSucceed();
                        }
                    } catch (Exception e) {
                        YFLog.warn(AdxNativeExpressAdapter.this.tag + "updData error" + e.getMessage());
                        AdxNativeExpressAdapter.this.handleFailed(YFAdError.ERROR_EXCEPTION_LOAD, "");
                        return;
                    }
                }
                AdxNativeExpressAdapter.this.handleFailed(YFAdError.ERROR_DATA_NULL, "");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean needUpdateAction() {
        return this.isShakeAction && this.isShakeActionOne;
    }

    private void registerViewForInteraction(Activity activity, AdBannerViewHolder adBannerViewHolder, boolean z, BannerTemplateData bannerTemplateData, AdxNativeAd adxNativeAd, int i) {
        LottieAnimationView lottieAnimationView;
        HashMap hashMap = new HashMap();
        if (bannerTemplateData.isTemplateV3()) {
            if (bannerTemplateData.isWholeClick()) {
                hashMap.put(adBannerViewHolder.viewGroup, 4);
            }
            hashMap.put(adBannerViewHolder.adCloseDelay, 4);
            if (bannerTemplateData.isShake()) {
                hashMap.put(adBannerViewHolder.showArea, 1);
            }
        } else {
            View view = adBannerViewHolder.dyClickView;
            if (view != null) {
                hashMap.put(view, 4);
            }
        }
        if (bannerTemplateData.isTitleDesClick()) {
            TextView textView = adBannerViewHolder.adDes;
            if (textView != null) {
                hashMap.put(textView, 4);
            }
            TextView textView2 = adBannerViewHolder.titleDes;
            if (textView2 != null) {
                hashMap.put(textView2, 4);
            }
        }
        if (bannerTemplateData.isCtaClick()) {
            if (bannerTemplateData.isTemplateV3() && bannerTemplateData.isShake() && (lottieAnimationView = adBannerViewHolder.mDownloadBar) != null) {
                hashMap.put(lottieAnimationView, 5);
            }
            TextView textView3 = adBannerViewHolder.mDownload;
            if (textView3 != null) {
                hashMap.put(textView3, 5);
            }
        }
        if (!z) {
            bindImageViews(activity, adBannerViewHolder, adxNativeAd, bannerTemplateData, hashMap, i);
        } else {
            adBannerViewHolder.onClickView.setOnClickListener(new View.OnClickListener() { // from class: o0O000
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    YFLog.debug("onClickView");
                }
            });
            bindMediaView(activity, adBannerViewHolder, adxNativeAd, bannerTemplateData, hashMap, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updData(List<AdxNativeAd> list) {
        setEcpm(list.get(0).getECPM());
        if (!isDevelop()) {
            this.nativeAds2 = list;
            return;
        }
        this.developAds.clear();
        Iterator<AdxNativeAd> it = list.iterator();
        while (it.hasNext()) {
            this.developAds.add(new AdxNativeAds(it.next(), this.sdkSupplier.getTemplateConf(), this));
        }
    }

    private void updateDownload(BannerTemplateData bannerTemplateData, AdBannerViewHolder adBannerViewHolder, AdxNativeAd adxNativeAd) {
        if (!bannerTemplateData.showDownloadBtn()) {
            adBannerViewHolder.mDownload.setVisibility(8);
            return;
        }
        if (!bannerTemplateData.isTemplateV3()) {
            adBannerViewHolder.mDownload.setVisibility(0);
            adBannerViewHolder.mDownload.setText(TextUtils.isEmpty(adxNativeAd.getActionDescription()) ? getContext().getString(R.string.yf_default_download_text) : adxNativeAd.getActionDescription());
        } else if (bannerTemplateData.isShake()) {
            adBannerViewHolder.mDownload.setVisibility(8);
            adBannerViewHolder.mDownloadBar.setVisibility(0);
        } else {
            adBannerViewHolder.mDownload.setVisibility(0);
            adBannerViewHolder.mDownloadBar.setVisibility(8);
            adBannerViewHolder.mDownload.setText(TextUtils.isEmpty(adxNativeAd.getActionDescription()) ? getContext().getString(R.string.yf_default_download_text) : adxNativeAd.getActionDescription());
        }
    }

    private void updateShakeAction(BannerTemplateData bannerTemplateData) {
        this.isShakeActionOne = bannerTemplateData.isActionOne();
        this.isShakeAction = bannerTemplateData.isShake() || bannerTemplateData.isTwist();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWithVideoPlayComplete(AdBaseViewHolder adBaseViewHolder, int i) {
        try {
            int width = adBaseViewHolder.mediaViewFrame.getWidth();
            int height = adBaseViewHolder.mediaViewFrame.getHeight();
            YFLog.high("NativeExpress onVideoPlayComplete width " + width + " , height = " + height);
            ImageView imageView = new ImageView(getContext());
            imageView.setLayoutParams(new FrameLayout.LayoutParams(width, height));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            AdxNativeAd adNative = getAdNative(i);
            if (adNative == null) {
                imageView.setBackgroundResource(R.mipmap.yf_ad_no_bg);
                adBaseViewHolder.mediaViewFrame.addView(imageView);
                return;
            }
            if (adNative.getEndVideoCoverImage() == null || TextUtils.isEmpty(adNative.getEndVideoCoverImage().getImageUrl())) {
                adNative.getEndVideoBitmap(new oo0oOO0(imageView), width, height);
            } else {
                ViewUtils.loadImage(adNative.getEndVideoCoverImage().getImageUrl(), imageView);
            }
            adBaseViewHolder.mediaViewFrame.addView(imageView);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWithVideoPlayStart(final AdBaseViewHolder adBaseViewHolder, final BannerTemplateData bannerTemplateData, final AdxNativeAd adxNativeAd, final View view) {
        adBaseViewHolder.mediaViewFrame.post(new Runnable() { // from class: o0O0000O
            @Override // java.lang.Runnable
            public final void run() {
                AdxNativeExpressAdapter.this.lambda$updateWithVideoPlayStart$4(adBaseViewHolder, adxNativeAd, bannerTemplateData, view);
            }
        });
    }

    @Override // com.yfanads.android.custom.NativeExpressCustomAdapter
    public void bindData(Activity activity, BannerTemplateData bannerTemplateData, final int i, AdBannerViewHolder adBannerViewHolder) {
        AdxImage adxImage;
        final AdxNativeAd adNative = getAdNative(i);
        if (adNative == null) {
            YFLog.error("bindData error " + i);
            return;
        }
        final boolean z = adNative.getMaterialType() == 1;
        YFLog.high("bindData " + i + " isVideo " + z + " isSupportShake " + this.isSupportShake);
        if (!this.isSupportShake && bannerTemplateData.isAction()) {
            if (bannerTemplateData.isOnlyAction()) {
                bannerTemplateData.setWholeClick();
            }
            bannerTemplateData.resetActivityStyle(BaseTemplateData.InteractiveStyle.CLICK_V3.getValue());
        }
        this.isAuto = bannerTemplateData.isAutoClick();
        updateShakeAction(bannerTemplateData);
        if (z) {
            adBannerViewHolder.showStyleView(AdBaseViewHolder.Style.TYPE_VIDEO, false);
            if (adNative.getVideoCoverImage() == null || adNative.getVideoCoverImage().getImageUrl() == null) {
                ViewUtils.loadImageByLocal(R.mipmap.yf_ad_no_bg, adBannerViewHolder.imageBlur);
            } else {
                ViewUtils.loadBlurImage(adNative.getVideoCoverImage().getImageUrl(), adBannerViewHolder.imageBlur, 20);
            }
        } else {
            adBannerViewHolder.showStyleView(AdBaseViewHolder.Style.TYPE_IMG, false);
            if (!YFListUtils.isEmpty(adNative.getImageList()) && (adxImage = adNative.getImageList().get(0)) != null && adxImage.isValid() && !TextUtils.isEmpty(adxImage.getImageUrl())) {
                ViewUtils.loadBlurImage(adxImage.getImageUrl(), adBannerViewHolder.imageBlur, 20);
                ViewUtils.loadImage(adxImage.getImageUrl(), adBannerViewHolder.showImg);
            }
        }
        bannerTemplateData.setAdx(true);
        bannerTemplateData.updAdLog(R.mipmap.yf_ad_logo);
        adBannerViewHolder.updateShowView(getContext(), bannerTemplateData);
        String adDescription = TextUtils.isEmpty(adNative.getTitle()) ? adNative.getAdDescription() : adNative.getTitle();
        String title = TextUtils.isEmpty(adNative.getAdDescription()) ? adNative.getTitle() : adNative.getAdDescription();
        if (bannerTemplateData.isShowTitleAndDes()) {
            TextView textView = adBannerViewHolder.titleDes;
            if (adDescription == null) {
                adDescription = "";
            }
            textView.setText(adDescription);
        }
        TextView textView2 = adBannerViewHolder.adDes;
        if (title == null) {
            title = "";
        }
        textView2.setText(title);
        if (bannerTemplateData.isShowAdIcon() && !TextUtils.isEmpty(adNative.getAppIconUrl())) {
            adBannerViewHolder.adIcon.setVisibility(0);
            ViewUtils.loadCircleImage(adNative.getAppIconUrl(), adBannerViewHolder.adIcon, (bannerTemplateData.scale * 15) / 100);
        }
        updateDownload(bannerTemplateData, adBannerViewHolder, adNative);
        adBannerViewHolder.getCloseView(bannerTemplateData).setOnClickListener(new View.OnClickListener() { // from class: o0O00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdxNativeExpressAdapter.this.lambda$bindData$0(z, adNative, i, view);
            }
        });
        registerViewForInteraction(activity, adBannerViewHolder, z, bannerTemplateData, adNative, i);
        complianceContent(adBannerViewHolder, bannerTemplateData, adNative);
    }

    @Override // com.yfanads.android.custom.NativeExpressCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    public void doDestroy() {
        List<AdxNativeAd> list = this.nativeAds2;
        if (list != null) {
            Iterator<AdxNativeAd> it = list.iterator();
            while (it.hasNext()) {
                it.next().destroy(a.NATIVE_EXPRESS);
            }
            this.nativeAds2.clear();
            this.nativeAds2 = null;
        }
        super.doDestroy();
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doLoadAD */
    public void lambda$startAdapterADLoad$0(Context context) {
        AdxSdkUtil.initAD(this.tag, context, getInitBean(), isListPackage(), new InitUtils.InitListener() { // from class: com.yfanads.ads.chanel.adx.AdxNativeExpressAdapter.1
            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void fail(String str, String str2) {
                AdxNativeExpressAdapter.this.handleFailed(str, str2);
            }

            @Override // com.yfanads.android.utils.InitUtils.InitListener
            public void success() {
                AdxNativeExpressAdapter.this.loadInterstitialAds();
            }
        });
        sendInterruptMsg();
    }

    @Override // com.yfanads.android.custom.NativeExpressCustomAdapter
    public void doShowAD(Activity activity) {
        doShowNativeAd(activity);
    }

    @Override // com.yfanads.android.custom.NativeExpressCustomAdapter, com.yfanads.android.core.BaseChanelAdapter
    public AdInfo getAdInfo() {
        return !YFListUtils.isEmpty(this.nativeAds2) ? AdxSdkUtil.getAdInfo(this.nativeAds2.get(0), getRequestId()) : (!isDevelop() || YFListUtils.isEmpty(this.developAds)) ? super.getAdInfo() : AdxSdkUtil.getAdInfo(this.developAds.get(0), getRequestId());
    }

    @Override // com.yfanads.android.custom.NativeExpressCustomAdapter
    public int getAdType() {
        return 12;
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public int getAdnId() {
        return YFAdsConst.ReportAdnIdValue.ADX.getValue();
    }

    @Override // com.yfanads.android.custom.NativeExpressCustomAdapter
    public int getSize() {
        List<AdxNativeAd> list = this.nativeAds2;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void sendSucBiddingResult(SdkSupplier sdkSupplier) {
        if (YFListUtils.isEmpty(this.nativeAds2)) {
            return;
        }
        Iterator<AdxNativeAd> it = this.nativeAds2.iterator();
        while (it.hasNext()) {
            it.next().reportAdInfo(19, null);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.tag);
        sb.append(" sendBiddingSucResult current=");
        SdkSupplier sdkSupplier2 = this.sdkSupplier;
        String str = "";
        sb.append(sdkSupplier2 != null ? sdkSupplier2.toShortString() : "");
        sb.append(" loss=");
        if (UrlConst.isTestEnv() && sdkSupplier != null) {
            str = sdkSupplier.toShortString();
        }
        sb.append(str);
        YFLog.high(sb.toString());
    }
}
