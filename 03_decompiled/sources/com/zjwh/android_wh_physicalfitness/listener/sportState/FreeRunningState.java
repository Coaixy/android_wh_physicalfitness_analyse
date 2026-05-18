package com.zjwh.android_wh_physicalfitness.listener.sportState;

import android.content.Context;
import com.hjq.permissions.XXPermissions;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0004H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0004H\u0016J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0004H\u0016J&\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001cH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/sportState/FreeRunningState;", "Lcom/zjwh/android_wh_physicalfitness/listener/sportState/RunningModeState;", "()V", "canState", "", "policyRequested", "reqError", "getPermissions", "", "context", "Landroid/content/Context;", "runningType", "getReqError", "isFivePointRequested", "isPolicyRequested", "onEnterState", "", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "onExitState", "requestPolicy", "setCanState", "setFivePointRequested", "requested", "setPolicyRequested", "setReqError", "startRunning", "onFailedCallBack", "Lkotlin/Function1;", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FreeRunningState implements RunningModeState {
    private boolean canState;
    private boolean policyRequested;
    private boolean reqError;

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    /* renamed from: canState, reason: from getter */
    public boolean getCanState() {
        return this.canState;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public int getPermissions(@NotNull Context context, int runningType) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XXPermissions.isGranted(context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION") ? 1 : 0;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public boolean getReqError() {
        return this.reqError;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public boolean isFivePointRequested() {
        return true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    /* renamed from: isPolicyRequested, reason: from getter */
    public boolean getPolicyRequested() {
        return this.policyRequested;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void onEnterState(@NotNull RunPolicyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.policyRequested) {
            return;
        }
        requestPolicy(viewModel);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void onExitState(@NotNull RunPolicyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void requestPolicy(@NotNull RunPolicyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        RunPolicyViewModel.getPolicy$default(viewModel, 4, 0, false, 4, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public int runningType() {
        return 4;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void setCanState(boolean canState) {
        this.canState = canState;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void setFivePointRequested(boolean requested) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void setPolicyRequested(boolean requested) {
        this.policyRequested = requested;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void setReqError(boolean requested) {
        this.reqError = requested;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void startRunning(@NotNull RunPolicyViewModel viewModel, @Nullable Function1<? super String, Unit> onFailedCallBack) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.policyRequested) {
            setCanState(true);
            requestPolicy(viewModel);
        } else if (onFailedCallBack != null) {
            onFailedCallBack.invoke("没有跑步策略");
        }
    }
}
