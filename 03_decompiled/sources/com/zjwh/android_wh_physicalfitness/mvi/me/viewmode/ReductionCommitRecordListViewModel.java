package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.reduction.CommitRecorderList;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReduceBtnStatus;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\bJ5\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\b¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionCommitRecordListViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "btnReductionStatus", "", "successListener", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReduceBtnStatus;", "Lkotlin/ExtensionFunctionType;", "requestData", "pageNum", "", "failListener", "Lkotlin/Function0;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/CommitRecorderList;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordListViewModel extends ViewModel {
    public final void btnReductionStatus(@NotNull final Function1<? super ReduceBtnStatus, Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getReductionBtnStatus(new HttpCallback<ReduceBtnStatus>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionCommitRecordListViewModel$btnReductionStatus$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("信息获取失败");
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ReduceBtnStatus result) {
                if (result != null) {
                    successListener.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestData(int pageNum, @NotNull final Function0<Unit> failListener, @NotNull final Function1<? super CommitRecorderList, Unit> successListener) {
        Intrinsics.checkNotNullParameter(failListener, "failListener");
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getReduceList(pageNum, new HttpCallback<CommitRecorderList>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionCommitRecordListViewModel$requestData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("信息获取失败");
                failListener.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable CommitRecorderList result) {
                if (result != null) {
                    successListener.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
