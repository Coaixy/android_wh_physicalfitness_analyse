package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyDetailModel;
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

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u000f\u001a\u00020\u00102\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\b\u0014J\u0014\u0010\u0015\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionTiceDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "id", "", "getId", "()J", "setId", "(J)V", "physicalName", "", "getPhysicalName", "()Ljava/lang/String;", "setPhysicalName", "(Ljava/lang/String;)V", "requestDetailData", "", "successListener", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyDetailModel;", "Lkotlin/ExtensionFunctionType;", "requestWithdraw", "Lkotlin/Function0;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionTiceDetailViewModel extends ViewModel {
    private long id = -1;

    @NotNull
    private String physicalName = "";

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getPhysicalName() {
        return this.physicalName;
    }

    public final void requestDetailData(@NotNull final Function1<? super PhysicalFreeTestApplyDetailModel, Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getPhysicalFreeTestDetail(this.id, new HttpCallback<PhysicalFreeTestApplyDetailModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionTiceDetailViewModel$requestDetailData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("信息获取失败");
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable PhysicalFreeTestApplyDetailModel result) {
                if (result != null) {
                    successListener.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestWithdraw(@NotNull final Function0<Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.withdrawPhysicalFreeTest(this.id, new HttpCallback<Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionTiceDetailViewModel$requestWithdraw$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "撤回失败";
                }
                toastUtil.showToast(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Boolean result) {
                if (Intrinsics.areEqual(result, Boolean.TRUE)) {
                    successListener.invoke();
                } else {
                    ToastUtil.INSTANCE.showToast("撤回失败");
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setPhysicalName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.physicalName = str;
    }
}
