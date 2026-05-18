package com.zjwh.android_wh_physicalfitness.advertise;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bf\u0018\u00002\u00020\u0001JC\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\u000eJC\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\u000eJC\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\u000eJ;\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\u0012J;\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/IAdDisplayCallback;", "", "onAdClicked", "", "position", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "adType", "", "adId", "", "strategyId", "", "crowdId", "matchSourceType", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onAdDismiss", "onAdExposed", "onAdOff", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onAdTimeNot", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IAdDisplayCallback {
    void onAdClicked(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onAdDismiss(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onAdExposed(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onAdOff(@NotNull AdPosition position, int adType, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);

    void onAdTimeNot(@NotNull AdPosition position, int adType, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType);
}
