package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel;
import com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/run/OutdoorRunActivity$showFinishConfirmDialog$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomSelectDialog$OnListener;", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorRunActivity$showFinishConfirmDialog$1 implements BottomSelectDialog.OnListener {
    final /* synthetic */ boolean $complete;
    final /* synthetic */ OutdoorRunActivity this$0;

    public OutdoorRunActivity$showFinishConfirmDialog$1(boolean z, OutdoorRunActivity outdoorRunActivity) {
        this.$complete = z;
        this.this$0 = outdoorRunActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog.OnListener
    public void onCancel(@Nullable BaseDialog dialog) {
        OutdoorRunViewModel viewModel;
        OutdoorRunViewModel viewModel2;
        if (this.$complete) {
            viewModel2 = this.this$0.getViewModel();
            viewModel2.togglePause();
        } else {
            viewModel = this.this$0.getViewModel();
            viewModel.finishRun(true);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        OutdoorRunViewModel viewModel;
        OutdoorRunViewModel viewModel2;
        if (this.$complete) {
            viewModel2 = this.this$0.getViewModel();
            viewModel2.finishRun(true);
        } else {
            viewModel = this.this$0.getViewModel();
            viewModel.togglePause();
        }
    }
}
