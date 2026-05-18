package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionTiceDetailViewModel;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionTiceDetailActivity$btnActionWithDraw$1$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "onConfirm", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionTiceDetailActivity$btnActionWithDraw$1$1 implements MessageDialog.OnListener {
    final /* synthetic */ ReductionTiceDetailActivity this$0;

    public ReductionTiceDetailActivity$btnActionWithDraw$1$1(ReductionTiceDetailActivity reductionTiceDetailActivity) {
        this.this$0 = reductionTiceDetailActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onCancel(@Nullable BaseDialog baseDialog) {
        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        ReductionTiceDetailViewModel viewModel;
        viewModel = this.this$0.getViewModel();
        final ReductionTiceDetailActivity reductionTiceDetailActivity = this.this$0;
        viewModel.requestWithdraw(new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionTiceDetailActivity$btnActionWithDraw$1$1$onConfirm$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ReductionTiceDetailActivity.this.refreshLayout();
            }
        });
    }
}
