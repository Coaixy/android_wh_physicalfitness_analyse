package com.zjwh.android_wh_physicalfitness.application;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.zjwh.android_wh_physicalfitness.advertise.AdConstant;
import com.zjwh.android_wh_physicalfitness.advertise.AdManager;
import com.zjwh.android_wh_physicalfitness.advertise.AdMatchStrategyResolver;
import com.zjwh.android_wh_physicalfitness.advertise.AdPosition;
import com.zjwh.android_wh_physicalfitness.advertise.AdPvTrackIds;
import com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity;
import com.zjwh.android_wh_physicalfitness.mvi.splash.AdActivity;
import com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity;
import com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/application/AdActivityLifecycleCallbacks;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "isFirst", "", "(Z)V", "lastIsAppForeground", "mForegroundActivityCount", "", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AdActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private final boolean isFirst;
    private boolean lastIsAppForeground;
    private int mForegroundActivityCount;

    public AdActivityLifecycleCallbacks() {
        this(false, 1, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z = true;
        int i = this.mForegroundActivityCount + 1;
        this.mForegroundActivityCount = i;
        boolean z2 = i > 0;
        if (!this.lastIsAppForeground && z2) {
            ActivityStack activityStack = ActivityStack.INSTANCE;
            boolean containSport = activityStack.containSport();
            boolean z3 = (activity instanceof SplashActivity) || (activity instanceof AdActivity);
            if (activityStack.contain(LoginActivity.class)) {
                return;
            }
            AdManager adManager = AdManager.INSTANCE;
            boolean checkCanLoad = adManager.checkCanLoad(AdPosition.HOT_SPLASH, true);
            AdPosition adPosition = AdPosition.INTERSTITIAL_HOME_HOST;
            boolean checkCanLoad2 = adManager.checkCanLoad(adPosition, true);
            if (containSport || z3 || (!checkCanLoad && !checkCanLoad2)) {
                z = false;
            }
            UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_" + z);
            if (z) {
                AdConstant adConstant = AdConstant.INSTANCE;
                if (adConstant.isHostIntent()) {
                    if (checkCanLoad) {
                        activity.startActivity(new Intent(activity, (Class<?>) AdActivity.class));
                    } else {
                        AdPvTrackIds pvIdsForEnterPage = AdMatchStrategyResolver.INSTANCE.pvIdsForEnterPage(2, "2");
                        long strategyId = pvIdsForEnterPage.getStrategyId();
                        long crowdId = pvIdsForEnterPage.getCrowdId();
                        int matchSourceType = pvIdsForEnterPage.getMatchSourceType();
                        AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
                        AdEventTrackingManager.statistics$default(adEventTrackingManager, adEventTrackingManager.setSplashOrAd(2, "2", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), null, 2, null);
                        adConstant.setHostIntent(false);
                        adManager.loadInteraction(adPosition, activity);
                    }
                }
            }
        }
        this.lastIsAppForeground = z2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.isFirst && (activity instanceof SplashActivity)) {
            return;
        }
        int i = this.mForegroundActivityCount - 1;
        this.mForegroundActivityCount = i;
        this.lastIsAppForeground = i > 0;
    }

    public AdActivityLifecycleCallbacks(boolean z) {
        this.isFirst = z;
    }

    public /* synthetic */ AdActivityLifecycleCallbacks(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
