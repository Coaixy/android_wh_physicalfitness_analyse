package com.zjwh.android_wh_physicalfitness.listener.sportState;

import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyViewModel;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000eJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000eJ\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000eJ$\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0013\u0018\u00010!J\u000e\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0004R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/sportState/ModeRunningContext;", "", "()V", "value", "Lcom/zjwh/android_wh_physicalfitness/listener/sportState/RunningModeState;", "modeState", "getModeState", "()Lcom/zjwh/android_wh_physicalfitness/listener/sportState/RunningModeState;", "setModeState", "(Lcom/zjwh/android_wh_physicalfitness/listener/sportState/RunningModeState;)V", "previousStates", "", "", "canState", "", "getReqError", "isFivePointRequested", "isPolicyRequested", "onEnterState", "", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "onExitState", "requestPolicy", "runningType", "", "setCanState", "setFivePointRequested", "requested", "setPolicyRequested", "setReqError", "startRunning", "onFailedCallBack", "Lkotlin/Function1;", "switchState", "newState", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ModeRunningContext {

    @NotNull
    public static final ModeRunningContext INSTANCE = new ModeRunningContext();

    @NotNull
    private static final Map<String, RunningModeState> previousStates = new LinkedHashMap();

    @NotNull
    private static RunningModeState modeState = new FreeRunningState();

    private ModeRunningContext() {
    }

    public final boolean canState() {
        return modeState.getCanState();
    }

    @NotNull
    public final RunningModeState getModeState() {
        return modeState;
    }

    public final boolean getReqError() {
        return modeState.getReqError();
    }

    public final boolean isFivePointRequested() {
        return modeState.getFivePointRequested();
    }

    public final boolean isPolicyRequested() {
        AppExtendKt.log("isPolicyRequested " + modeState.getPolicyRequested() + PPSLabelView.Code + modeState.runningType());
        return modeState.getPolicyRequested();
    }

    public final void onEnterState(@NotNull RunPolicyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        modeState.onEnterState(viewModel);
    }

    public final void onExitState(@NotNull RunPolicyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        modeState.onEnterState(viewModel);
    }

    public final void requestPolicy(@NotNull RunPolicyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        modeState.requestPolicy(viewModel);
    }

    public final int runningType() {
        return modeState.runningType();
    }

    public final void setCanState(boolean canState) {
        modeState.setCanState(canState);
    }

    public final void setFivePointRequested(boolean requested) {
        modeState.setFivePointRequested(requested);
    }

    public final void setModeState(@NotNull RunningModeState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, RunningModeState> map = previousStates;
        String simpleName = value.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        map.put(simpleName, modeState);
        modeState = value;
        AppExtendKt.log("isPolicyRequested " + value.getPolicyRequested() + PPSLabelView.Code + value.runningType());
        String simpleName2 = Reflection.getOrCreateKotlinClass(value.getClass()).getSimpleName();
        StringBuilder sb = new StringBuilder();
        sb.append("切换用户 ");
        sb.append(simpleName2);
        AppExtendKt.log(sb.toString());
    }

    public final void setPolicyRequested(boolean requested) {
        modeState.setPolicyRequested(requested);
    }

    public final void setReqError(boolean requested) {
        modeState.setReqError(requested);
    }

    public final void startRunning(@NotNull RunPolicyViewModel viewModel, @Nullable Function1<? super String, Unit> onFailedCallBack) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        modeState.startRunning(viewModel, onFailedCallBack);
    }

    public final void switchState(@NotNull RunningModeState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        RunningModeState runningModeState = previousStates.get(newState.getClass().getSimpleName());
        if (runningModeState != null) {
            newState.setPolicyRequested(runningModeState.getPolicyRequested());
            newState.setFivePointRequested(runningModeState.getFivePointRequested());
            newState.setCanState(runningModeState.getCanState());
        }
        AppExtendKt.log("状态切换" + runningModeState);
        setModeState(newState);
    }
}
