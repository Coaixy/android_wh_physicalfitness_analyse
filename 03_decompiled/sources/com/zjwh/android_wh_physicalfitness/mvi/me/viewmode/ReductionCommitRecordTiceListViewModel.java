package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyList;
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

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionCommitRecordTiceListViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "requestData", "", "failListener", "Lkotlin/Function0;", "successListener", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyList;", "Lkotlin/ExtensionFunctionType;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordTiceListViewModel extends ViewModel {
    public final void requestData(@NotNull final Function0<Unit> failListener, @NotNull final Function1<? super PhysicalFreeTestApplyList, Unit> successListener) {
        Intrinsics.checkNotNullParameter(failListener, "failListener");
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getPhysicalFreeTestList(new HttpCallback<PhysicalFreeTestApplyList>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionCommitRecordTiceListViewModel$requestData$1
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
            public void onSuccess(@Nullable PhysicalFreeTestApplyList result) {
                if (result != null) {
                    successListener.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
