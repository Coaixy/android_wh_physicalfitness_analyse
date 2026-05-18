package com.zjwh.android_wh_physicalfitness.mvi.splash;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00140\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0005\"\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0005\"\u0004\b\u000b\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/splash/SplashViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "isAdDismiss", "", "()Z", "setAdDismiss", "(Z)V", "isClicked", "setClicked", "isLeftActivity", "setLeftActivity", "getSplashPv", "Lkotlinx/coroutines/Job;", "deviceId", "", "userInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "requestUserInfo", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SplashViewModel extends ViewModel {
    private boolean isAdDismiss;
    private boolean isClicked;
    private boolean isLeftActivity;

    @NotNull
    public final Job getSplashPv(@NotNull String deviceId, @Nullable UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        return FlowKt.launchIn(FlowKt.onEach(DiscoveryApiManager.INSTANCE.getSplashPv(deviceId, userInfo), new SplashViewModel$getSplashPv$1(null)), ViewModelKt.getViewModelScope(this));
    }

    /* renamed from: isAdDismiss, reason: from getter */
    public final boolean getIsAdDismiss() {
        return this.isAdDismiss;
    }

    /* renamed from: isClicked, reason: from getter */
    public final boolean getIsClicked() {
        return this.isClicked;
    }

    /* renamed from: isLeftActivity, reason: from getter */
    public final boolean getIsLeftActivity() {
        return this.isLeftActivity;
    }

    @NotNull
    public final Flow<HttpResult<UserInfo>> requestUserInfo() {
        return CommonApiManager.INSTANCE.getSplashRequestUserInfo();
    }

    public final void setAdDismiss(boolean z) {
        this.isAdDismiss = z;
    }

    public final void setClicked(boolean z) {
        this.isClicked = z;
    }

    public final void setLeftActivity(boolean z) {
        this.isLeftActivity = z;
    }
}
