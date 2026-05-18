package com.zjwh.android_wh_physicalfitness.advertise;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JM\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u000fJC\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/IAdRequestCallback;", "", "onRequestFailed", "", "position", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", MediationConstant.KEY_ERROR_MSG, "", "adType", "", "adId", "strategyId", "", "crowdId", "matchSourceType", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onRequestSucceeded", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IAdRequestCallback {
    void onRequestFailed(@NotNull AdPosition position, @Nullable String errorMsg, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onRequestSucceeded(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);
}
