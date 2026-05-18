package com.zjwh.android_wh_physicalfitness.advertise.tianmu;

import android.content.Context;
import android.view.ViewGroup;
import com.getui.gs.sdk.GsManager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.SuspendAd;
import com.tianmu.ad.bean.SuspendAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.SuspendAdListener;
import com.tianmu.config.TianmuInitConfig;
import com.zjwh.android_wh_physicalfitness.advertise.AdManager;
import com.zjwh.android_wh_physicalfitness.advertise.AdMatchStrategyResolver;
import com.zjwh.android_wh_physicalfitness.advertise.AdPosition;
import com.zjwh.android_wh_physicalfitness.advertise.AdPvTrackIds;
import com.zjwh.android_wh_physicalfitness.entity.ad.AdUserMatchDTO;
import com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/tianmu/TianMuAdProvider;", "", "()V", "TIANMU_AD_UNIT_ID", "", "mSuspensionAd", "Lcom/tianmu/ad/SuspendAd;", "tianmuAdPosition", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "getSuspendAd", "", "context", "Landroid/content/Context;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onAdLoaded", "Lkotlin/Function0;", "init", "onPause", "onResume", "releaseAd", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class TianMuAdProvider {

    @NotNull
    private static final String TIANMU_AD_UNIT_ID = "4e7bd3a206cf";

    @Nullable
    private static SuspendAd mSuspensionAd;

    @NotNull
    public static final TianMuAdProvider INSTANCE = new TianMuAdProvider();

    @NotNull
    private static final AdPosition tianmuAdPosition = AdPosition.TIANMU_SUSPEND_AD;

    private TianMuAdProvider() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getSuspendAd$default(TianMuAdProvider tianMuAdProvider, Context context, ViewGroup viewGroup, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        tianMuAdProvider.getSuspendAd(context, viewGroup, function0);
    }

    public final void getSuspendAd(@NotNull Context context, @NotNull ViewGroup container, @Nullable final Function0<Unit> onAdLoaded) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        AdManager adManager = AdManager.INSTANCE;
        Intrinsics.checkNotNull(adMatchConfig);
        if (!AdManager.isSlotAllowed$default(adManager, adMatchConfig, 9, 0, 4, null)) {
            container.removeAllViews();
            releaseAd();
            AdPvTrackIds pvIdsForSlot = AdMatchStrategyResolver.INSTANCE.pvIdsForSlot(adMatchConfig, 9, -1, AdMatchStrategyResolver.Mode.BLOCKING_POLICY);
            long strategyId = pvIdsForSlot.getStrategyId();
            long crowdId = pvIdsForSlot.getCrowdId();
            int matchSourceType = pvIdsForSlot.getMatchSourceType();
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setTimeOrSwitchItem(-2, tianmuAdPosition, 6, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
            GsManager.getInstance().onEvent("TM_advert", UMengHelper.getJsonObject("advert_type", "Ad_slot_blocking"));
            return;
        }
        if (!AdManager.isSlotAllowed$default(adManager, adMatchConfig, 7, 0, 4, null)) {
            container.removeAllViews();
            releaseAd();
            AdPvTrackIds pvIdsForSlot2 = AdMatchStrategyResolver.INSTANCE.pvIdsForSlot(adMatchConfig, 7, -1, AdMatchStrategyResolver.Mode.BLOCKING_POLICY);
            long strategyId2 = pvIdsForSlot2.getStrategyId();
            long crowdId2 = pvIdsForSlot2.getCrowdId();
            int matchSourceType2 = pvIdsForSlot2.getMatchSourceType();
            AdEventTrackingManager adEventTrackingManager2 = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager2.statistics(adEventTrackingManager2.setTimeOrSwitchItem(-2, tianmuAdPosition, 6, Long.valueOf(strategyId2), Long.valueOf(crowdId2), Integer.valueOf(matchSourceType2)), EventTrackingManager.ExposureModel.NONE);
            GsManager.getInstance().onEvent("TM_advert", UMengHelper.getJsonObject("advert_type", "Ad_slot_blocking"));
            return;
        }
        AdPvTrackIds pvIdsForSlot3 = AdMatchStrategyResolver.INSTANCE.pvIdsForSlot(adMatchConfig, 9, -1, AdMatchStrategyResolver.Mode.DOMINANT_HIT);
        final long strategyId3 = pvIdsForSlot3.getStrategyId();
        final long crowdId3 = pvIdsForSlot3.getCrowdId();
        final int matchSourceType3 = pvIdsForSlot3.getMatchSourceType();
        container.removeAllViews();
        releaseAd();
        GsManager.getInstance().onEvent("TM_advert", UMengHelper.getJsonObject("advert_type", "Initiate_request"));
        AdEventTrackingManager adEventTrackingManager3 = AdEventTrackingManager.INSTANCE;
        adEventTrackingManager3.statistics(adEventTrackingManager3.setAdEventItem(1, false, tianmuAdPosition, 6, "", Long.valueOf(strategyId3), Long.valueOf(crowdId3), Integer.valueOf(matchSourceType3)), EventTrackingManager.ExposureModel.NONE);
        SuspendAd suspendAd = new SuspendAd(context, container);
        mSuspensionAd = suspendAd;
        suspendAd.setImagePadding(10);
        SuspendAd suspendAd2 = mSuspensionAd;
        if (suspendAd2 != null) {
            suspendAd2.setListener(new SuspendAdListener() { // from class: com.zjwh.android_wh_physicalfitness.advertise.tianmu.TianMuAdProvider$getSuspendAd$1
                @Override // com.tianmu.ad.base.BaseAdListener
                public void onAdFailed(@Nullable TianmuError p0) {
                    AdPosition adPosition;
                    GsManager.getInstance().onEvent("TM_advert", UMengHelper.getJsonObject("advert_type", "Request_failed"));
                    AdEventTrackingManager adEventTrackingManager4 = AdEventTrackingManager.INSTANCE;
                    adPosition = TianMuAdProvider.tianmuAdPosition;
                    adEventTrackingManager4.statistics(adEventTrackingManager4.setAdEventItem(2, false, adPosition, 6, "", Long.valueOf(strategyId3), Long.valueOf(crowdId3), Integer.valueOf(matchSourceType3)), EventTrackingManager.ExposureModel.NONE);
                }

                @Override // com.tianmu.ad.base.BaseAdListener
                public void onAdClick(@Nullable SuspendAdInfo p0) {
                    AdPosition adPosition;
                    GsManager.getInstance().onEvent("TM_advert", UMengHelper.getJsonObject("advert_type", "click"));
                    AdEventTrackingManager adEventTrackingManager4 = AdEventTrackingManager.INSTANCE;
                    adPosition = TianMuAdProvider.tianmuAdPosition;
                    adEventTrackingManager4.statistics(adEventTrackingManager4.setAdEventItem(7, true, adPosition, 6, "", Long.valueOf(strategyId3), Long.valueOf(crowdId3), Integer.valueOf(matchSourceType3)), EventTrackingManager.ExposureModel.NONE);
                }

                @Override // com.tianmu.ad.base.BaseAdListener
                public void onAdClose(@Nullable SuspendAdInfo p0) {
                    SuspendAd suspendAd3;
                    SuspendAd suspendAd4;
                    suspendAd3 = TianMuAdProvider.mSuspensionAd;
                    if (suspendAd3 != null) {
                        suspendAd4 = TianMuAdProvider.mSuspensionAd;
                        if (suspendAd4 != null) {
                            suspendAd4.release();
                        }
                        TianMuAdProvider tianMuAdProvider = TianMuAdProvider.INSTANCE;
                        TianMuAdProvider.mSuspensionAd = null;
                    }
                }

                @Override // com.tianmu.ad.base.BaseAdListener
                public void onAdExpose(@Nullable SuspendAdInfo p0) {
                    AdPosition adPosition;
                    GsManager.getInstance().onEvent("TM_advert", UMengHelper.getJsonObject("advert_type", UMengHelper.UMengValue.EXPOSURE));
                    AdEventTrackingManager adEventTrackingManager4 = AdEventTrackingManager.INSTANCE;
                    adPosition = TianMuAdProvider.tianmuAdPosition;
                    adEventTrackingManager4.statistics(adEventTrackingManager4.setAdEventItem(6, true, adPosition, 6, "", Long.valueOf(strategyId3), Long.valueOf(crowdId3), Integer.valueOf(matchSourceType3)), EventTrackingManager.ExposureModel.NONE);
                }

                @Override // com.tianmu.ad.listener.AdInfoListener
                public void onAdReceive(@Nullable SuspendAdInfo p0) {
                    AdPosition adPosition;
                    GsManager.getInstance().onEvent("TM_advert", UMengHelper.getJsonObject("advert_type", "Request_successful"));
                    AdEventTrackingManager adEventTrackingManager4 = AdEventTrackingManager.INSTANCE;
                    adPosition = TianMuAdProvider.tianmuAdPosition;
                    adEventTrackingManager4.statistics(adEventTrackingManager4.setAdEventItem(3, true, adPosition, 6, "", Long.valueOf(strategyId3), Long.valueOf(crowdId3), Integer.valueOf(matchSourceType3)), EventTrackingManager.ExposureModel.NONE);
                    Function0<Unit> function0 = onAdLoaded;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        SuspendAd suspendAd3 = mSuspensionAd;
        if (suspendAd3 != null) {
            suspendAd3.loadAd(TIANMU_AD_UNIT_ID);
        }
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TianmuSDK.getInstance().init(context, new TianmuInitConfig.Builder() { // from class: com.zjwh.android_wh_physicalfitness.advertise.tianmu.TianMuAdProvider$init$1
        }.appId("1002413").agreePrivacyStrategy(true).isCanUseLocation(false).isCanUsePhoneState(false).debug(false).build());
    }

    public final void onPause() {
        SuspendAd suspendAd = mSuspensionAd;
        if (suspendAd == null || suspendAd == null) {
            return;
        }
        suspendAd.pause();
    }

    public final void onResume() {
        SuspendAd suspendAd = mSuspensionAd;
        if (suspendAd == null || suspendAd == null) {
            return;
        }
        suspendAd.resume();
    }

    public final void releaseAd() {
        SuspendAd suspendAd = mSuspensionAd;
        if (suspendAd != null) {
            if (suspendAd != null) {
                suspendAd.release();
            }
            mSuspensionAd = null;
        }
    }
}
