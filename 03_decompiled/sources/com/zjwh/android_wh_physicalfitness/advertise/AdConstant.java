package com.zjwh.android_wh_physicalfitness.advertise;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/AdConstant;", "", "()V", AdConstant.AD_INTERSTITIAL, "", "isHostIntent", "", "()Z", "setHostIntent", "(Z)V", "isNewIntent", "setNewIntent", "loadHomeHotStartAdTime", "", "getLoadHomeHotStartAdTime", "()J", "setLoadHomeHotStartAdTime", "(J)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AdConstant {

    @NotNull
    public static final String AD_INTERSTITIAL = "AD_INTERSTITIAL";

    @NotNull
    public static final AdConstant INSTANCE = new AdConstant();
    private static boolean isHostIntent;
    private static boolean isNewIntent;
    private static long loadHomeHotStartAdTime;

    private AdConstant() {
    }

    public final long getLoadHomeHotStartAdTime() {
        return loadHomeHotStartAdTime;
    }

    public final boolean isHostIntent() {
        return isHostIntent;
    }

    public final boolean isNewIntent() {
        return isNewIntent;
    }

    public final void setHostIntent(boolean z) {
        isHostIntent = z;
    }

    public final void setLoadHomeHotStartAdTime(long j) {
        loadHomeHotStartAdTime = j;
    }

    public final void setNewIntent(boolean z) {
        isNewIntent = z;
    }
}
