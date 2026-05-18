package com.zjwh.android_wh_physicalfitness.advertise;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003JC\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0010JC\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0010JC\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0010J;\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0014J;\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0014JM\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0018JC\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0010JM\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0018JC\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/IAdCallback;", "Lcom/zjwh/android_wh_physicalfitness/advertise/IAdRequestCallback;", "Lcom/zjwh/android_wh_physicalfitness/advertise/IAdRenderCallback;", "Lcom/zjwh/android_wh_physicalfitness/advertise/IAdDisplayCallback;", "onAdClicked", "", "position", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "adType", "", "adId", "", "strategyId", "", "crowdId", "matchSourceType", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onAdDismiss", "onAdExposed", "onAdOff", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onAdTimeNot", "onRenderFailed", MediationConstant.KEY_ERROR_MSG, "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onRenderSucceeded", "onRequestFailed", "onRequestSucceeded", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IAdCallback extends IAdRequestCallback, IAdRenderCallback, IAdDisplayCallback {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onAdClicked(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, int i, @NotNull String adId, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(adId, "adId");
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(7, true, position, i, adId, l, l2, num), EventTrackingManager.ExposureModel.NONE);
            AppExtendKt.log("广告点击" + position);
        }

        public static void onAdDismiss(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, int i, @NotNull String adId, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(adId, "adId");
            AppExtendKt.log("广告关闭" + position);
        }

        public static void onAdExposed(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, int i, @NotNull String adId, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(adId, "adId");
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(6, true, position, i, adId, l, l2, num), EventTrackingManager.ExposureModel.NONE);
            AppExtendKt.log("广告曝光" + position);
        }

        public static void onAdOff(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, int i, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setTimeOrSwitchItem(-2, position, i, l, l2, num), EventTrackingManager.ExposureModel.NONE);
            AppExtendKt.log("广告位被屏蔽" + position);
        }

        public static void onAdTimeNot(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, int i, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setTimeOrSwitchItem(-1, position, i, l, l2, num), EventTrackingManager.ExposureModel.NONE);
            AppExtendKt.log("广告时间未到" + position);
        }

        public static void onRenderFailed(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, @Nullable String str, int i, @NotNull String adId, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(adId, "adId");
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(5, false, position, i, adId, l, l2, num), EventTrackingManager.ExposureModel.NONE);
            AppExtendKt.log("渲染失败" + position);
        }

        public static void onRenderSucceeded(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, int i, @NotNull String adId, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(adId, "adId");
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(4, false, position, i, adId, l, l2, num), EventTrackingManager.ExposureModel.NONE);
            AppExtendKt.log("渲染成功" + position);
        }

        public static void onRequestFailed(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, @Nullable String str, int i, @NotNull String adId, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(adId, "adId");
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(2, false, position, i, adId, l, l2, num), EventTrackingManager.ExposureModel.NONE);
            AppExtendKt.log("请求失败" + position);
        }

        public static void onRequestSucceeded(@NotNull IAdCallback iAdCallback, @NotNull AdPosition position, int i, @NotNull String adId, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(adId, "adId");
            AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
            adEventTrackingManager.statistics(adEventTrackingManager.setAdEventItem(3, false, position, i, adId, l, l2, num), EventTrackingManager.ExposureModel.NONE);
            AppExtendKt.log("请求成功" + position);
        }
    }

    void onAdClicked(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onAdDismiss(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onAdExposed(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onAdOff(@NotNull AdPosition position, int adType, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onAdTimeNot(@NotNull AdPosition position, int adType, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onRenderFailed(@NotNull AdPosition position, @Nullable String errorMsg, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onRenderSucceeded(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdRequestCallback
    void onRequestFailed(@NotNull AdPosition position, @Nullable String errorMsg, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdRequestCallback
    void onRequestSucceeded(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);
}
