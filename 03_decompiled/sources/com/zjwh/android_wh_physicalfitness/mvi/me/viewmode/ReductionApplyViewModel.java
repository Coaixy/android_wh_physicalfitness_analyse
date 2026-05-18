package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReduceBtnStatus;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReductionApplyEntity;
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

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\bJ=\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\bJ\u001f\u0010\u000f\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\b¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionApplyViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "btnReductionStatus", "", "successListener", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReduceBtnStatus;", "Lkotlin/ExtensionFunctionType;", "launchReduction", "reason", "", "images", "failListener", "Lkotlin/Function0;", "requestData", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionApplyEntity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyViewModel extends ViewModel {
    public final void btnReductionStatus(@NotNull final Function1<? super ReduceBtnStatus, Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getReductionBtnStatus(new HttpCallback<ReduceBtnStatus>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyViewModel$btnReductionStatus$1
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

    public final void launchReduction(@NotNull String reason, @NotNull String images, @NotNull final Function0<Unit> failListener, @NotNull final Function1<? super String, Unit> successListener) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(failListener, "failListener");
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.applyReduction(reason, images, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyViewModel$launchReduction$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("申请减免失败");
                failListener.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                Function1<String, Unit> function1 = successListener;
                if (result == null) {
                    result = "";
                }
                function1.invoke(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestData(@NotNull final Function1<? super ReductionApplyEntity, Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getReductionSemesterPreview(new HttpCallback<ReductionApplyEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyViewModel$requestData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("信息获取失败");
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ReductionApplyEntity result) {
                if (result != null) {
                    successListener.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
