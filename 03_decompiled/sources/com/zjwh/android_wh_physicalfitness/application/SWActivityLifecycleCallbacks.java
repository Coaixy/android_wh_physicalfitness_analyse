package com.zjwh.android_wh_physicalfitness.application;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.umeng.analytics.MobclickAgent;
import com.zjwh.android_wh_physicalfitness.advertise.AdConstant;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.manager.UmengManger;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.splash.AdActivity;
import com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity;
import com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\rH\u0002J\b\u0010\u001a\u001a\u00020\rH\u0002J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\rH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/application/SWActivityLifecycleCallbacks;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "coldStart", "", "(Z)V", "TAG", "", "enterBackgroundTime", "", "mColdStart", "mIsDebugMode", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "onEnterBackground", "onEnterForeground", "onStart", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onStop", "uploadTrackingData", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SWActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static volatile boolean appForeground;

    @NotNull
    private final String TAG;
    private long enterBackgroundTime;
    private boolean mColdStart;
    private final boolean mIsDebugMode;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/application/SWActivityLifecycleCallbacks$Companion;", "", "()V", "appForeground", "", "isAppBackground", "isAppForeground", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isAppBackground() {
            return !SWActivityLifecycleCallbacks.appForeground;
        }

        public final boolean isAppForeground() {
            return SWActivityLifecycleCallbacks.appForeground;
        }

        private Companion() {
        }
    }

    public SWActivityLifecycleCallbacks() {
        this(false, 1, null);
    }

    private final void onEnterBackground() {
        this.mColdStart = false;
        this.enterBackgroundTime = System.currentTimeMillis();
        uploadTrackingData();
        AdConstant adConstant = AdConstant.INSTANCE;
        adConstant.setHostIntent(true);
        adConstant.setNewIntent(false);
    }

    private final void onEnterForeground() {
        MyApplication mInstance = MyApplication.INSTANCE.getMInstance();
        if (this.mColdStart) {
            UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, "cold_start", "start");
            UserInfo userInfo = UserManager.getInstance().getUserInfo();
            if (userInfo != null && !userInfo.isLogout()) {
                UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.INFORMATION_START, "cold_start");
            }
            UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.INTERNET_COLD_START, Utils.getNetworkTypeName(mInstance) + "_cold_start");
            return;
        }
        UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "start");
        if (!ActivityStack.INSTANCE.containSport()) {
            UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_start");
        }
        String[] strArr = {"15s_down", "16s_20s", "21s_30s", "30s_45s", "46s_59s"};
        long currentTimeMillis = (System.currentTimeMillis() - this.enterBackgroundTime) / 1000;
        if (currentTimeMillis <= 15) {
            UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_time_" + strArr[0]);
            return;
        }
        if (currentTimeMillis <= 20) {
            UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_time_" + strArr[1]);
            return;
        }
        if (currentTimeMillis <= 30) {
            UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_time_" + strArr[2]);
            return;
        }
        if (currentTimeMillis <= 45) {
            UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_time_" + strArr[3]);
            return;
        }
        if (currentTimeMillis < 60) {
            UMengHelper.uMengEvent(mInstance, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_time_" + strArr[4]);
        }
    }

    private final void uploadTrackingData() {
        Object param = SPUtils.getParam(SpKey.SP_ALLOW_SECRET, Boolean.FALSE);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) param).booleanValue()) {
            EventTrackingManager.INSTANCE.uploadTracking(null);
            AdEventTrackingManager.INSTANCE.uploadADTracking(null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ActivityStack.INSTANCE.push(activity);
        if (!(activity instanceof AdActivity) && !(activity instanceof SplashActivity) && !(activity instanceof HomeActivity)) {
            String name = activity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String packageName = activity.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            if (StringsKt.contains$default((CharSequence) name, (CharSequence) packageName, false, 2, (Object) null)) {
                AdConstant adConstant = AdConstant.INSTANCE;
                adConstant.setHostIntent(false);
                adConstant.setNewIntent(true);
            }
        }
        if (this.mIsDebugMode) {
            Log.d(this.TAG, "onActivityCreated() called with: activity = [" + activity.getClass().getSimpleName() + "], savedInstanceState = [" + savedInstanceState + "]");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.mIsDebugMode) {
            Log.d(this.TAG, "onActivityDestroyed() called with: activity = [" + activity.getClass().getSimpleName() + "]");
        }
        ActivityStack.INSTANCE.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.mIsDebugMode) {
            Log.d(this.TAG, "onActivityPaused() called with: activity = [" + activity.getClass().getSimpleName() + "]");
        }
        Object param = SPUtils.getParam(SpKey.SP_ALLOW_SECRET, Boolean.FALSE);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) param).booleanValue() && UmengManger.INSTANCE.isOpenUmStaticsServer()) {
            if (Intrinsics.areEqual(activity.getClass().getSimpleName(), "HomeActivity")) {
                MobclickAgent.onPause(activity);
            }
            UMengHelper.uMengEvent(activity, "pageEnd", activity.getClass().getSimpleName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.mIsDebugMode) {
            Log.d(this.TAG, "onActivityResumed() called with: activity = [" + activity.getClass().getSimpleName() + "]");
        }
        Object param = SPUtils.getParam(SpKey.SP_ALLOW_SECRET, Boolean.FALSE);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) param).booleanValue() && UmengManger.INSTANCE.isOpenUmStaticsServer()) {
            if (Intrinsics.areEqual(activity.getClass().getSimpleName(), "HomeActivity")) {
                MobclickAgent.onResume(activity);
            }
            UMengHelper.uMengEvent(activity, "pageStart", activity.getClass().getSimpleName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (this.mIsDebugMode) {
            Log.d(this.TAG, "onActivitySaveInstanceState() called with: activity = [" + activity.getClass().getSimpleName() + "], outState = [" + outState + "]");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.mIsDebugMode) {
            Log.d(this.TAG, "onActivityStarted() called with: activity = [" + activity.getClass().getSimpleName() + "]");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.mIsDebugMode) {
            Log.d(this.TAG, "onActivityStopped() called with: activity = [" + activity.getClass().getSimpleName() + "]");
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        appForeground = true;
        AppExtendKt.log("应用到前台了");
        onEnterForeground();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        appForeground = false;
        AppExtendKt.log("应用到后台了");
        onEnterBackground();
    }

    public SWActivityLifecycleCallbacks(boolean z) {
        String simpleName = SWActivityLifecycleCallbacks.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.TAG = simpleName;
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(this);
    }

    public /* synthetic */ SWActivityLifecycleCallbacks(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
