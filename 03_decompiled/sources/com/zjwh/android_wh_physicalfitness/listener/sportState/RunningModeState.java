package com.zjwh.android_wh_physicalfitness.listener.sportState;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0003H&J(\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019H&¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/sportState/RunningModeState;", "", "canState", "", "getPermissions", "", "context", "Landroid/content/Context;", "runningType", "getReqError", "isFivePointRequested", "isPolicyRequested", "onEnterState", "", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "onExitState", "requestPolicy", "setCanState", "setFivePointRequested", "requested", "setPolicyRequested", "setReqError", "startRunning", "onFailedCallBack", "Lkotlin/Function1;", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface RunningModeState {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void startRunning$default(RunningModeState runningModeState, RunPolicyViewModel runPolicyViewModel, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startRunning");
            }
            if ((i & 2) != 0) {
                function1 = null;
            }
            runningModeState.startRunning(runPolicyViewModel, function1);
        }
    }

    boolean canState();

    int getPermissions(@NotNull Context context, int runningType);

    boolean getReqError();

    boolean isFivePointRequested();

    boolean isPolicyRequested();

    void onEnterState(@NotNull RunPolicyViewModel viewModel);

    void onExitState(@NotNull RunPolicyViewModel viewModel);

    void requestPolicy(@NotNull RunPolicyViewModel viewModel);

    int runningType();

    void setCanState(boolean canState);

    void setFivePointRequested(boolean requested);

    void setPolicyRequested(boolean requested);

    void setReqError(boolean requested);

    void startRunning(@NotNull RunPolicyViewModel viewModel, @Nullable Function1<? super String, Unit> onFailedCallBack);
}
