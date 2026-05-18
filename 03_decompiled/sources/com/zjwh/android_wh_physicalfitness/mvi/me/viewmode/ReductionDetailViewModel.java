package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReductionDetail;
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

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\t\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0002\b\u000eJ\u0014\u0010\u000f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "id", "", "getId", "()J", "setId", "(J)V", "requestDetailData", "", "successListener", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionDetail;", "Lkotlin/ExtensionFunctionType;", "requestReduceBack", "Lkotlin/Function0;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionDetailViewModel extends ViewModel {
    private long id = -1;

    public final long getId() {
        return this.id;
    }

    public final void requestDetailData(@NotNull final Function1<? super ReductionDetail, Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getReduceDetail(this.id, new HttpCallback<ReductionDetail>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionDetailViewModel$requestDetailData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("信息获取失败");
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ReductionDetail result) {
                if (result != null) {
                    successListener.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestReduceBack(@NotNull final Function0<Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.reduceBack(this.id, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionDetailViewModel$requestReduceBack$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("信息获取失败");
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                successListener.invoke();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setId(long j) {
        this.id = j;
    }
}
