package com.zjwh.android_wh_physicalfitness.advertise.guandian;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.yfanads.android.YFAdsConfig;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.core.inter.YFAdInterstitialAds;
import com.yfanads.android.core.inter.YFInterstitialListener;
import com.yfanads.android.core.mixbanner.YFAdMixBannerAd;
import com.yfanads.android.core.nat.YFNativeExpressListener;
import com.yfanads.android.core.reward.YFAdRewardAds;
import com.yfanads.android.core.reward.YFRewardServerCallBackInf;
import com.yfanads.android.core.reward.YFRewardVideoListener;
import com.yfanads.android.core.splash.YFAdSplashAds;
import com.yfanads.android.core.splash.YFSplashListener;
import com.yfanads.android.model.ExpView;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.YFLocation;
import com.yfanads.android.utils.ScreenUtil;
import com.yfanads.android.utils.YFLog;
import com.zjwh.android_wh_physicalfitness.advertise.AdConstant;
import com.zjwh.android_wh_physicalfitness.advertise.AdManager;
import com.zjwh.android_wh_physicalfitness.advertise.AdMatchStrategyResolver;
import com.zjwh.android_wh_physicalfitness.advertise.AdPosition;
import com.zjwh.android_wh_physicalfitness.advertise.AdPvTrackIds;
import com.zjwh.android_wh_physicalfitness.advertise.IAdCallback;
import com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.ad.AdUserMatchDTO;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.sw.map.LocationUtils;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0002J\u0016\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\"\u0010.\u001a\u001e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00010/j\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u0001`1J\u000e\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020+JI\u00104\u001a\u00020(2\u0006\u00105\u001a\u0002062\u0006\u0010*\u001a\u0002072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010=\u001a\u0004\u0018\u0001092\u0006\u0010>\u001a\u00020?¢\u0006\u0002\u0010@JI\u0010A\u001a\u00020(2\u0006\u00105\u001a\u0002062\u0006\u0010*\u001a\u0002072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010=\u001a\u0004\u0018\u0001092\u0006\u0010>\u001a\u00020?¢\u0006\u0002\u0010@JY\u0010B\u001a\u00020(2\u0006\u00103\u001a\u00020+2\u0006\u0010C\u001a\u0002092\u0006\u0010D\u001a\u00020-2\u0006\u00105\u001a\u0002062\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010=\u001a\u0004\u0018\u0001092\u0006\u0010>\u001a\u00020?¢\u0006\u0002\u0010EJN\u0010F\u001a\u00020(2\u0006\u0010*\u001a\u0002072\u0006\u0010G\u001a\u00020026\u0010H\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(L\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(M\u0012\u0004\u0012\u00020(0IJ\u0006\u0010N\u001a\u00020(J\"\u0010O\u001a\u001e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00010/j\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u0001`1J\u001e\u0010P\u001a\u00020(2\u0006\u0010*\u001a\u0002072\u0006\u0010D\u001a\u00020-2\u0006\u00105\u001a\u000206R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001a\u0010\u001a\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\nR\u001a\u0010!\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR\u001a\u0010$\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\n¨\u0006Q"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/guandian/GuandianAdProvider;", "", "()V", "easyNativeExpress", "Lcom/yfanads/android/core/mixbanner/YFAdMixBannerAd;", "easyRewardVideoAdLoading", "", "getEasyRewardVideoAdLoading", "()Z", "setEasyRewardVideoAdLoading", "(Z)V", "fcAdSplash", "Lcom/yfanads/android/core/splash/YFAdSplashAds;", "getFcAdSplash", "()Lcom/yfanads/android/core/splash/YFAdSplashAds;", "setFcAdSplash", "(Lcom/yfanads/android/core/splash/YFAdSplashAds;)V", "interstitialAdLoader1", "Lcom/yfanads/android/core/inter/YFAdInterstitialAds;", "getInterstitialAdLoader1", "()Lcom/yfanads/android/core/inter/YFAdInterstitialAds;", "setInterstitialAdLoader1", "(Lcom/yfanads/android/core/inter/YFAdInterstitialAds;)V", "interstitialAdLoading", "getInterstitialAdLoading", "setInterstitialAdLoading", "interstitialAdShowing", "getInterstitialAdShowing", "setInterstitialAdShowing", "sdkIsInit", "splashAdShow", "getSplashAdShow", "setSplashAdShow", "splashExposed", "getSplashExposed", "setSplashExposed", "splashSuccess", "getSplashSuccess", "setSplashSuccess", "closeAds", "", "getAd", "activity", "Landroid/content/Context;", "viewGroup", "Landroid/view/ViewGroup;", "getUserValue", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "init", "context", "loadInteraction", "ad", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "Landroid/app/Activity;", "adType", "", "strategyId", "", "crowdId", "matchSourceType", br.f.L, "Lcom/zjwh/android_wh_physicalfitness/advertise/IAdCallback;", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;Landroid/app/Activity;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Lcom/zjwh/android_wh_physicalfitness/advertise/IAdCallback;)V", "loadRunHistoryAd", "loadSplash", "startType", TtmlNode.RUBY_CONTAINER, "(Landroid/content/Context;ILandroid/view/ViewGroup;Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Lcom/zjwh/android_wh_physicalfitness/advertise/IAdCallback;)V", "loadVideoAd", ba.r, "adSuccess", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "AdSuccess", "AdFinish", "onActivityDestroyed", "setExValue", "splashShowAd", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class GuandianAdProvider {

    @NotNull
    public static final GuandianAdProvider INSTANCE = new GuandianAdProvider();

    @Nullable
    private static YFAdMixBannerAd easyNativeExpress;
    private static boolean easyRewardVideoAdLoading;

    @Nullable
    private static YFAdSplashAds fcAdSplash;

    @Nullable
    private static YFAdInterstitialAds interstitialAdLoader1;
    private static boolean interstitialAdLoading;
    private static boolean interstitialAdShowing;
    private static boolean sdkIsInit;
    private static boolean splashAdShow;
    private static boolean splashExposed;
    private static boolean splashSuccess;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdPosition.values().length];
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_INFORMATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_REVERSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_HOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private GuandianAdProvider() {
    }

    private final void closeAds() {
        YFAdMixBannerAd yFAdMixBannerAd = easyNativeExpress;
        if (yFAdMixBannerAd != null) {
            if (yFAdMixBannerAd != null) {
                yFAdMixBannerAd.destroy();
            }
            easyNativeExpress = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAd$lambda$0(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "$viewGroup");
        YFAdMixBannerAd yFAdMixBannerAd = easyNativeExpress;
        if (yFAdMixBannerAd != null) {
            yFAdMixBannerAd.setViewAcceptedSize(ScreenUtil.px2dip(MyApplication.INSTANCE.getMInstance(), viewGroup.getWidth()), 0);
        }
    }

    public final void getAd(@NotNull final Context activity, @NotNull final ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        closeAds();
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        AdManager adManager = AdManager.INSTANCE;
        Intrinsics.checkNotNull(adMatchConfig);
        if (AdManager.isSlotAllowed$default(adManager, adMatchConfig, 4, 0, 4, null)) {
            AdMatchStrategyResolver adMatchStrategyResolver = AdMatchStrategyResolver.INSTANCE;
            AdPosition adPosition = AdPosition.HOME_NATIVE_EXPRESS;
            AdPvTrackIds pvIdsForAd$default = AdMatchStrategyResolver.pvIdsForAd$default(adMatchStrategyResolver, adPosition, null, 2, null);
            final long strategyId = pvIdsForAd$default.getStrategyId();
            final long crowdId = pvIdsForAd$default.getCrowdId();
            final int matchSourceType = pvIdsForAd$default.getMatchSourceType();
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(1, false, adPosition, 0, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            viewGroup.removeAllViews();
            easyNativeExpress = new YFAdMixBannerAd(activity, new YFNativeExpressListener() { // from class: com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider$getAd$1
                @Override // com.yfanads.android.callback.BaseExpAdListener
                public void onAdClosed(@Nullable ExpView p0) {
                }

                @Override // com.yfanads.android.callback.BaseExpAdListener, com.yfanads.android.callback.BaseAdListener
                public void onAdFailed(@Nullable YFAdError p0) {
                    AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                    adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(2, false, AdPosition.HOME_NATIVE_EXPRESS, 0, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
                }

                @Override // com.yfanads.android.callback.BaseAdListener
                public void onAdRenderFailed() {
                }

                @Override // com.yfanads.android.core.nat.YFNativeExpressListener
                public void onAdRenderSuccess(@Nullable List<ExpView> list) {
                    ExpView expView = list != null ? list.get(0) : null;
                    if ((expView != null ? expView.getView() : null) != null) {
                        viewGroup.removeAllViews();
                        viewGroup.addView(expView.getView());
                    }
                }

                @Override // com.yfanads.android.callback.BaseExpAdListener, com.yfanads.android.callback.BaseAdListener
                public void onAdSuccess() {
                    YFAdMixBannerAd yFAdMixBannerAd;
                    YFAdMixBannerAd yFAdMixBannerAd2;
                    yFAdMixBannerAd = GuandianAdProvider.easyNativeExpress;
                    if (yFAdMixBannerAd != null) {
                        yFAdMixBannerAd2 = GuandianAdProvider.easyNativeExpress;
                        Intrinsics.checkNotNull(yFAdMixBannerAd2);
                        Context context = activity;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        yFAdMixBannerAd2.showAds((Activity) context);
                    }
                    AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                    adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(3, false, AdPosition.HOME_NATIVE_EXPRESS, 0, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
                }

                @Override // com.yfanads.android.callback.BaseExpAdListener
                public void onAdClicked(@Nullable ExpView p0) {
                    AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                    adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(7, true, AdPosition.HOME_NATIVE_EXPRESS, 0, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
                }

                @Override // com.yfanads.android.callback.BaseExpAdListener
                public void onAdExposure(@Nullable ExpView p0) {
                    AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                    adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(6, true, AdPosition.HOME_NATIVE_EXPRESS, 0, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
                }

                @Override // com.yfanads.android.callback.BaseExpAdListener
                public void onAdRenderFailed(@Nullable ExpView p0) {
                }
            });
            viewGroup.post(new Runnable() { // from class: es
                @Override // java.lang.Runnable
                public final void run() {
                    GuandianAdProvider.getAd$lambda$0(viewGroup);
                }
            });
            YFAdMixBannerAd yFAdMixBannerAd = easyNativeExpress;
            if (yFAdMixBannerAd != null) {
                yFAdMixBannerAd.setAdsNumbers(1);
            }
            YFAdMixBannerAd yFAdMixBannerAd2 = easyNativeExpress;
            if (yFAdMixBannerAd2 != null) {
                yFAdMixBannerAd2.loadOnly("2098008");
            }
        }
    }

    public final boolean getEasyRewardVideoAdLoading() {
        return easyRewardVideoAdLoading;
    }

    @Nullable
    public final YFAdSplashAds getFcAdSplash() {
        return fcAdSplash;
    }

    @Nullable
    public final YFAdInterstitialAds getInterstitialAdLoader1() {
        return interstitialAdLoader1;
    }

    public final boolean getInterstitialAdLoading() {
        return interstitialAdLoading;
    }

    public final boolean getInterstitialAdShowing() {
        return interstitialAdShowing;
    }

    public final boolean getSplashAdShow() {
        return splashAdShow;
    }

    public final boolean getSplashExposed() {
        return splashExposed;
    }

    public final boolean getSplashSuccess() {
        return splashSuccess;
    }

    @NotNull
    public final HashMap<String, Object> getUserValue() {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        return userInfo == null ? new HashMap<>() : MapsKt.hashMapOf(TuplesKt.to("UserID", String.valueOf(userInfo.getUid())));
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SWLatLng lastLocation = LocationUtils.getLastLocation(context);
        YFLog.debug("最后一个位置 " + lastLocation.getGLat() + "," + lastLocation.getGLon());
        YFAdsConfig.YFAdsConfigBuilder yFLocation = new YFAdsConfig.YFAdsConfigBuilder("2098").setCanUseLocation(false).setCanUsePhoneState(false).setCanUseWifiState(false).setCanUseWriteExternal(false).setCanUseAndroidId(false).setCloseAppReceiver(true).setYFLocation(new YFLocation(lastLocation.getGLat(), lastLocation.getGLon()));
        Object param = SPUtils.getParam("personaliseService", Boolean.TRUE);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
        YFAdsConfig builder = yFLocation.setLimitPersonal(((Boolean) param).booleanValue() ^ true).setCustomDefine(setExValue()).setUserDefine(getUserValue()).builder();
        Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
        YFAdsManager.getInstance().init(MyApplication.INSTANCE.getMInstance(), builder);
    }

    public final void loadInteraction(@NotNull final AdPosition ad, @NotNull final Activity activity, final int adType, @Nullable final Long strategyId, @Nullable final Long crowdId, @Nullable final Integer matchSourceType, @NotNull final IAdCallback callback) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = ActivityStack.INSTANCE.currentActivity();
        int i = WhenMappings.$EnumSwitchMapping$0[ad.ordinal()];
        final String str = i != 1 ? i != 2 ? i != 3 ? "2098006" : "2098004" : "2098005" : "2098003";
        AppExtendKt.log("开始请求广告，" + ad);
        if (interstitialAdLoading) {
            UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "Ad_hot_interstitialAdLoading_" + str);
            AppExtendKt.log("调用广告loadInteraction方法，插屏正在请求中" + ad);
            return;
        }
        if (interstitialAdShowing) {
            UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "Ad_hot_interstitialAdShowing_" + str);
            AppExtendKt.log("调用广告loadInteraction方法，插屏正在显示中" + ad);
            return;
        }
        YFAdInterstitialAds yFAdInterstitialAds = interstitialAdLoader1;
        if (yFAdInterstitialAds != null && yFAdInterstitialAds != null && yFAdInterstitialAds.isReady()) {
            interstitialAdLoading = false;
            interstitialAdShowing = false;
            UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "Ad_hot_" + str);
            AppExtendKt.log("调用广告loadInteraction方法，插屏isReady");
            YFAdInterstitialAds yFAdInterstitialAds2 = interstitialAdLoader1;
            if (yFAdInterstitialAds2 != null) {
                yFAdInterstitialAds2.showAds(currentActivity);
                return;
            }
            return;
        }
        AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
        adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(1, false, ad, adType, "", strategyId, crowdId, matchSourceType), EventTrackingManager.ExposureModel.NONE);
        AdManager.INSTANCE.updateLoadTime(ad);
        YFAdInterstitialAds yFAdInterstitialAds3 = interstitialAdLoader1;
        if (yFAdInterstitialAds3 != null) {
            yFAdInterstitialAds3.destroy();
        }
        interstitialAdLoader1 = null;
        interstitialAdLoading = false;
        interstitialAdShowing = false;
        YFAdInterstitialAds yFAdInterstitialAds4 = new YFAdInterstitialAds(currentActivity, new YFInterstitialListener() { // from class: com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider$loadInteraction$1
            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdClicked() {
                callback.onAdClicked(AdPosition.this, adType, str, strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdClosed() {
                GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
                guandianAdProvider.setInterstitialAdShowing(false);
                AdConstant.INSTANCE.setNewIntent(true);
                callback.onAdDismiss(AdPosition.this, adType, str, strategyId, crowdId, matchSourceType);
                YFAdInterstitialAds interstitialAdLoader12 = guandianAdProvider.getInterstitialAdLoader1();
                if (interstitialAdLoader12 != null) {
                    interstitialAdLoader12.destroy();
                }
                guandianAdProvider.setInterstitialAdLoader1(null);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdExposure() {
                AdManager.INSTANCE.setInteractionIsShow(true);
                GuandianAdProvider.INSTANCE.setInterstitialAdShowing(true);
                callback.onAdExposed(AdPosition.this, adType, str, strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdFailed(@Nullable YFAdError p0) {
                callback.onRequestFailed(AdPosition.this, p0 != null ? p0.msg : null, adType, str, strategyId, crowdId, matchSourceType);
                GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
                guandianAdProvider.setInterstitialAdShowing(false);
                guandianAdProvider.setInterstitialAdLoading(false);
                AdConstant.INSTANCE.setNewIntent(true);
                AdManager.INSTANCE.setInteractionIsShow(false);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdRenderFailed() {
                GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
                guandianAdProvider.setInterstitialAdShowing(false);
                guandianAdProvider.setInterstitialAdLoading(false);
                AdManager.INSTANCE.setInteractionIsShow(false);
                AdConstant.INSTANCE.setNewIntent(true);
                callback.onRenderFailed(AdPosition.this, "", adType, str, strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdSuccess() {
                AdManager adManager = AdManager.INSTANCE;
                adManager.updateLoadTime(AdPosition.this);
                adManager.setInteractionIsShow(true);
                callback.onRequestSucceeded(AdPosition.this, adType, str, strategyId, crowdId, matchSourceType);
                ActivityStack activityStack = ActivityStack.INSTANCE;
                Activity currentActivity2 = activityStack.currentActivity();
                boolean containSport = activityStack.containSport();
                AppExtendKt.log("是否运动界面" + containSport);
                if (!containSport) {
                    GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
                    guandianAdProvider.setInterstitialAdLoading(false);
                    YFAdInterstitialAds interstitialAdLoader12 = guandianAdProvider.getInterstitialAdLoader1();
                    if (interstitialAdLoader12 != null) {
                        interstitialAdLoader12.showAds(currentActivity2);
                        return;
                    }
                    return;
                }
                GuandianAdProvider guandianAdProvider2 = GuandianAdProvider.INSTANCE;
                guandianAdProvider2.setInterstitialAdLoading(false);
                YFAdInterstitialAds interstitialAdLoader13 = guandianAdProvider2.getInterstitialAdLoader1();
                if (interstitialAdLoader13 != null) {
                    interstitialAdLoader13.showAds(activity);
                }
                AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                AdEventTrackingManager.statistics$default(adEventTrackingManager2, adEventTrackingManager2.setInteractionStatistics(-4, true, AdPosition.this, str, adType, strategyId, crowdId, matchSourceType), null, 2, null);
            }
        });
        interstitialAdLoader1 = yFAdInterstitialAds4;
        interstitialAdLoading = true;
        yFAdInterstitialAds4.loadOnly(str);
    }

    public final void loadRunHistoryAd(@NotNull final AdPosition ad, @NotNull Activity activity, final int adType, @Nullable final Long strategyId, @Nullable final Long crowdId, @Nullable final Integer matchSourceType, @NotNull final IAdCallback callback) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = WhenMappings.$EnumSwitchMapping$0[ad.ordinal()];
        final String str = i != 1 ? i != 2 ? i != 3 ? "2098006" : "2098004" : "2098005" : "2098003";
        if (interstitialAdLoading) {
            AppExtendKt.log("调用广告loadRunHistoryAd方法，插屏正在请求中");
            UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "Ad_hot_interstitialAdLoading_" + str);
            return;
        }
        if (interstitialAdShowing) {
            AppExtendKt.log("调用广告loadRunHistoryAd方法，插屏正在展示中");
            UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "Ad_hot_interstitialAdShowing_" + str);
            return;
        }
        YFAdInterstitialAds yFAdInterstitialAds = interstitialAdLoader1;
        if (yFAdInterstitialAds != null && yFAdInterstitialAds != null && yFAdInterstitialAds.isReady()) {
            Activity currentActivity = ActivityStack.INSTANCE.currentActivity();
            interstitialAdLoading = false;
            interstitialAdShowing = false;
            UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "Ad_hot_" + str);
            AppExtendKt.log("调用广告loadRunHistoryAd方法，插屏isReady");
            YFAdInterstitialAds yFAdInterstitialAds2 = interstitialAdLoader1;
            if (yFAdInterstitialAds2 != null) {
                yFAdInterstitialAds2.showAds(currentActivity);
                return;
            }
            return;
        }
        AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
        adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(1, false, ad, adType, "", strategyId, crowdId, matchSourceType), EventTrackingManager.ExposureModel.NONE);
        AdManager.INSTANCE.updateLoadTime(ad);
        YFAdInterstitialAds yFAdInterstitialAds3 = interstitialAdLoader1;
        if (yFAdInterstitialAds3 != null) {
            yFAdInterstitialAds3.destroy();
        }
        interstitialAdLoader1 = null;
        interstitialAdLoading = false;
        interstitialAdShowing = false;
        YFAdInterstitialAds yFAdInterstitialAds4 = new YFAdInterstitialAds(activity, new YFInterstitialListener() { // from class: com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider$loadRunHistoryAd$1
            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdClicked() {
                callback.onAdClicked(AdPosition.this, adType, str, strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdClosed() {
                callback.onAdDismiss(AdPosition.this, adType, str, strategyId, crowdId, matchSourceType);
                GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
                guandianAdProvider.setInterstitialAdShowing(false);
                YFAdInterstitialAds interstitialAdLoader12 = guandianAdProvider.getInterstitialAdLoader1();
                if (interstitialAdLoader12 != null) {
                    interstitialAdLoader12.destroy();
                }
                guandianAdProvider.setInterstitialAdLoader1(null);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdExposure() {
                GuandianAdProvider.INSTANCE.setInterstitialAdShowing(true);
                callback.onAdExposed(AdPosition.this, adType, str, strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdFailed(@Nullable YFAdError p0) {
                GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
                guandianAdProvider.setInterstitialAdShowing(false);
                guandianAdProvider.setInterstitialAdLoading(false);
                callback.onRequestFailed(AdPosition.this, p0 != null ? p0.msg : null, adType, str, strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdRenderFailed() {
                GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
                guandianAdProvider.setInterstitialAdShowing(false);
                guandianAdProvider.setInterstitialAdLoading(false);
                callback.onRenderFailed(AdPosition.this, "", adType, str, strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdSuccess() {
                AdManager.INSTANCE.updateLoadTime(AdPosition.this);
                callback.onRequestSucceeded(AdPosition.this, adType, str, strategyId, crowdId, matchSourceType);
                GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
                guandianAdProvider.setInterstitialAdLoading(false);
                Activity currentActivity2 = ActivityStack.INSTANCE.currentActivity();
                YFAdInterstitialAds interstitialAdLoader12 = guandianAdProvider.getInterstitialAdLoader1();
                if (interstitialAdLoader12 != null) {
                    interstitialAdLoader12.showAds(currentActivity2);
                }
            }
        });
        interstitialAdLoader1 = yFAdInterstitialAds4;
        interstitialAdLoading = true;
        yFAdInterstitialAds4.loadOnly(str);
    }

    public final void loadSplash(@NotNull Context context, final int startType, @NotNull ViewGroup container, @NotNull final AdPosition ad, final int adType, @Nullable final Long strategyId, @Nullable final Long crowdId, @Nullable final Integer matchSourceType, @NotNull final IAdCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(callback, "callback");
        splashAdShow = false;
        splashExposed = false;
        splashSuccess = false;
        YFAdSplashAds yFAdSplashAds = new YFAdSplashAds(context, new YFSplashListener() { // from class: com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider$loadSplash$1
            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdClicked() {
                callback.onAdClicked(ad, adType, "", strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdClosed() {
                callback.onAdDismiss(ad, adType, "", strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdExposure() {
                AppExtendKt.log("开屏广告曝光成功 " + startType);
                GuandianAdProvider.INSTANCE.setSplashExposed(true);
                callback.onAdExposed(ad, adType, "", strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdFailed(@Nullable YFAdError p0) {
                callback.onRequestFailed(ad, "", adType, "", strategyId, crowdId, matchSourceType);
                String str = p0 != null ? p0.msg : null;
                AppExtendKt.log("开屏广告加载失败" + str + PPSLabelView.Code + startType);
                YFAdSplashAds fcAdSplash2 = GuandianAdProvider.INSTANCE.getFcAdSplash();
                if (fcAdSplash2 != null) {
                    fcAdSplash2.destroy();
                }
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdRenderFailed() {
                YFAdSplashAds fcAdSplash2 = GuandianAdProvider.INSTANCE.getFcAdSplash();
                if (fcAdSplash2 != null) {
                    fcAdSplash2.destroy();
                }
                AppExtendKt.log("开屏广告渲染失败 " + startType);
                callback.onRenderFailed(ad, "", adType, "", strategyId, crowdId, matchSourceType);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdSuccess() {
                AppExtendKt.log("开屏加载广告成功 " + startType);
                GuandianAdProvider.INSTANCE.setSplashSuccess(true);
                AdManager.INSTANCE.updateLoadTime(ad);
                callback.onRequestSucceeded(ad, adType, "", strategyId, crowdId, matchSourceType);
            }
        });
        fcAdSplash = yFAdSplashAds;
        yFAdSplashAds.loadOnly(startType == 1 ? "2098001" : "2098002");
    }

    /* JADX WARN: Type inference failed for: r15v1, types: [T, com.yfanads.android.core.i, com.yfanads.android.core.reward.YFAdRewardAds] */
    public final void loadVideoAd(@NotNull final Activity activity, @NotNull String userId, @NotNull final Function2<? super Boolean, ? super Boolean, Unit> adSuccess) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(adSuccess, "adSuccess");
        if (easyRewardVideoAdLoading) {
            return;
        }
        AdMatchStrategyResolver adMatchStrategyResolver = AdMatchStrategyResolver.INSTANCE;
        final AdPosition adPosition = AdPosition.GAME_VIDEO_AD;
        AdPvTrackIds pvIdsForAd$default = AdMatchStrategyResolver.pvIdsForAd$default(adMatchStrategyResolver, adPosition, null, 2, null);
        final long strategyId = pvIdsForAd$default.getStrategyId();
        final long crowdId = pvIdsForAd$default.getCrowdId();
        final int matchSourceType = pvIdsForAd$default.getMatchSourceType();
        AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
        adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(1, false, adPosition, 0, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final int i = 0;
        final String str = "2098007";
        ?? yFAdRewardAds = new YFAdRewardAds(activity, new YFRewardVideoListener() { // from class: com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider$loadVideoAd$1
            private boolean isAdFinish;

            /* renamed from: isAdFinish, reason: from getter */
            public final boolean getIsAdFinish() {
                return this.isAdFinish;
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdClicked() {
                AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(7, true, AdPosition.this, i, str, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdClosed() {
                adSuccess.invoke(Boolean.TRUE, Boolean.valueOf(this.isAdFinish));
                GuandianAdProvider.INSTANCE.setEasyRewardVideoAdLoading(false);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdExposure() {
                AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(6, true, AdPosition.this, i, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdFailed(@Nullable YFAdError p0) {
                Function2<Boolean, Boolean, Unit> function2 = adSuccess;
                Boolean bool = Boolean.FALSE;
                function2.invoke(bool, bool);
                GuandianAdProvider.INSTANCE.setEasyRewardVideoAdLoading(false);
                AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(2, false, AdPosition.this, i, str, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdRenderFailed() {
                adSuccess.invoke(Boolean.TRUE, Boolean.FALSE);
                GuandianAdProvider.INSTANCE.setEasyRewardVideoAdLoading(false);
                AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(5, false, AdPosition.this, i, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            }

            @Override // com.yfanads.android.callback.BaseAdListener
            public void onAdSuccess() {
                GuandianAdProvider.INSTANCE.setEasyRewardVideoAdLoading(false);
                AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(3, true, AdPosition.this, i, str, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            }

            @Override // com.yfanads.android.core.reward.YFRewardVideoListener
            public void onRewardServerInf(@NotNull YFRewardServerCallBackInf p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                GuandianAdProvider.INSTANCE.setEasyRewardVideoAdLoading(false);
                this.isAdFinish = true;
                Function2<Boolean, Boolean, Unit> function2 = adSuccess;
                Boolean bool = Boolean.TRUE;
                function2.invoke(bool, bool);
                AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(16, true, AdPosition.this, i, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            }

            @Override // com.yfanads.android.core.reward.YFRewardVideoListener
            public void onVideoCacheFailed() {
            }

            @Override // com.yfanads.android.core.reward.YFRewardVideoListener
            public void onVideoCached() {
                GuandianAdProvider.INSTANCE.setEasyRewardVideoAdLoading(false);
                YFAdRewardAds yFAdRewardAds2 = objectRef.element;
                if (yFAdRewardAds2 != null) {
                    yFAdRewardAds2.showAds(activity);
                }
                AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
                adEventTrackingManager2.statistics(adEventTrackingManager2.setAdEventItem(17, true, AdPosition.this, i, "", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            }

            @Override // com.yfanads.android.core.reward.YFRewardVideoListener
            public void onVideoComplete() {
            }

            @Override // com.yfanads.android.core.reward.YFRewardVideoListener
            public void onVideoSkip() {
                GuandianAdProvider.INSTANCE.setEasyRewardVideoAdLoading(false);
                adSuccess.invoke(Boolean.TRUE, Boolean.valueOf(this.isAdFinish));
            }

            public final void setAdFinish(boolean z) {
                this.isAdFinish = z;
            }
        }, userId);
        objectRef.element = yFAdRewardAds;
        easyRewardVideoAdLoading = true;
        yFAdRewardAds.loadOnly("2098007");
    }

    public final void onActivityDestroyed() {
        interstitialAdLoading = false;
        interstitialAdShowing = false;
        AdManager.INSTANCE.setInteractionIsShow(false);
    }

    public final void setEasyRewardVideoAdLoading(boolean z) {
        easyRewardVideoAdLoading = z;
    }

    @NotNull
    public final HashMap<String, Object> setExValue() {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        return userInfo == null ? new HashMap<>() : MapsKt.hashMapOf(TuplesKt.to("C1", String.valueOf(userInfo.getUnid())));
    }

    public final void setFcAdSplash(@Nullable YFAdSplashAds yFAdSplashAds) {
        fcAdSplash = yFAdSplashAds;
    }

    public final void setInterstitialAdLoader1(@Nullable YFAdInterstitialAds yFAdInterstitialAds) {
        interstitialAdLoader1 = yFAdInterstitialAds;
    }

    public final void setInterstitialAdLoading(boolean z) {
        interstitialAdLoading = z;
    }

    public final void setInterstitialAdShowing(boolean z) {
        interstitialAdShowing = z;
    }

    public final void setSplashAdShow(boolean z) {
        splashAdShow = z;
    }

    public final void setSplashExposed(boolean z) {
        splashExposed = z;
    }

    public final void setSplashSuccess(boolean z) {
        splashSuccess = z;
    }

    public final void splashShowAd(@NotNull Activity activity, @NotNull ViewGroup container, @NotNull AdPosition ad) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(ad, "ad");
        if (splashAdShow || !splashSuccess) {
            return;
        }
        splashAdShow = true;
        YFAdSplashAds yFAdSplashAds = fcAdSplash;
        if (yFAdSplashAds != null) {
            yFAdSplashAds.showAds(activity, container);
        }
    }
}
