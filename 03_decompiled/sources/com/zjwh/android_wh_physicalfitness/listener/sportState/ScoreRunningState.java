package com.zjwh.android_wh_physicalfitness.listener.sportState;

import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J&\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001dH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/sportState/ScoreRunningState;", "Lcom/zjwh/android_wh_physicalfitness/listener/sportState/RunningModeState;", "()V", "canState", "", "fivePointRequested", "policyRequested", "reqError", "getPermissions", "", "context", "Landroid/content/Context;", "runningType", "getReqError", "isFivePointRequested", "isPolicyRequested", "onEnterState", "", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "onExitState", "requestPolicy", "setCanState", "setFivePointRequested", "requested", "setPolicyRequested", "setReqError", "startRunning", "onFailedCallBack", "Lkotlin/Function1;", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ScoreRunningState implements RunningModeState {
    private boolean canState;
    private boolean fivePointRequested;
    private boolean policyRequested;
    private boolean reqError;

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    /* renamed from: canState, reason: from getter */
    public boolean getCanState() {
        return this.canState;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0064 A[RETURN] */
    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getPermissions(@org.jetbrains.annotations.NotNull android.content.Context r9, int r10) {
        /*
            r8 = this;
            java.lang.String r10 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r10)
            com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils r10 = com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils.INSTANCE
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.String r1 = "OPEN_BACKGROUND_SENSOR"
            java.lang.Object r10 = r10.getSyncData(r1, r0)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            boolean r0 = com.gyf.immersionbar.OSUtils.isFlymeOS()
            java.lang.String r1 = "android.permission.ACTIVITY_RECOGNITION"
            java.lang.String r2 = "android.permission.MANAGE_EXTERNAL_STORAGE"
            java.lang.String r3 = "android.permission.BODY_SENSORS"
            r4 = 2
            if (r0 != 0) goto L4e
            java.lang.String r0 = com.zjwh.android_wh_physicalfitness.utils.DeviceInfo.getDeviceName()
            java.lang.String r5 = "getDeviceName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r5)
            java.lang.String r5 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            r5 = 0
            r6 = 0
            java.lang.String r7 = "meizu"
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r7, r5, r4, r6)
            if (r0 != 0) goto L4e
            if (r10 == 0) goto L43
            goto L4e
        L43:
            java.lang.String r10 = "android.permission.BODY_SENSORS_BACKGROUND"
            java.lang.String[] r10 = new java.lang.String[]{r3, r10, r2, r1}
            java.util.ArrayList r10 = kotlin.collections.CollectionsKt.arrayListOf(r10)
            goto L56
        L4e:
            java.lang.String[] r10 = new java.lang.String[]{r3, r2, r1}
            java.util.ArrayList r10 = kotlin.collections.CollectionsKt.arrayListOf(r10)
        L56:
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            java.lang.String r1 = "android.permission.ACCESS_COARSE_LOCATION"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            boolean r0 = com.hjq.permissions.XXPermissions.isGranted(r9, r0)
            if (r0 == 0) goto L66
            r9 = 1
            return r9
        L66:
            boolean r9 = com.hjq.permissions.XXPermissions.isGranted(r9, r10)
            if (r9 == 0) goto L6d
            goto L6e
        L6d:
            r4 = 3
        L6e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.listener.sportState.ScoreRunningState.getPermissions(android.content.Context, int):int");
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public boolean getReqError() {
        return this.reqError;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    /* renamed from: isFivePointRequested, reason: from getter */
    public boolean getFivePointRequested() {
        return this.fivePointRequested;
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
        RunPolicyViewModel.getPolicy$default(viewModel, 1, 0, false, 4, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public int runningType() {
        return 1;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void setCanState(boolean canState) {
        this.canState = canState;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.sportState.RunningModeState
    public void setFivePointRequested(boolean requested) {
        this.fivePointRequested = requested;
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
        if (!getPolicyRequested()) {
            if (onFailedCallBack != null) {
                onFailedCallBack.invoke("跑步策略尚未加载完成，请稍后再试。");
            }
        } else if (getFivePointRequested()) {
            setCanState(true);
            requestPolicy(viewModel);
        } else if (onFailedCallBack != null) {
            onFailedCallBack.invoke("点位暂未加载完成，请稍后再试或点击刷新按钮重新加载五个点位。");
        }
    }
}
