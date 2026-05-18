package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionApplyTiceViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "applyPhysicalFreeTest", "", "physicalId", "", "reason", "", "images", "failListener", "Lkotlin/Function0;", "successListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyTiceViewModel extends ViewModel {
    public final void applyPhysicalFreeTest(long physicalId, @NotNull String reason, @NotNull String images, @NotNull final Function0<Unit> failListener, @NotNull final Function0<Unit> successListener) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(failListener, "failListener");
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.applyPhysicalFreeTest(physicalId, reason, images, new HttpCallback<Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyTiceViewModel$applyPhysicalFreeTest$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "申请失败";
                }
                toastUtil.showToast(message);
                failListener.invoke();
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
                    ToastUtil.INSTANCE.showToast("申请失败");
                    failListener.invoke();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
