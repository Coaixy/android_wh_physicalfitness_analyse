package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/run/RunEndActivity$finishSport$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomSelectDialog$OnListener;", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunEndActivity$finishSport$1 implements BottomSelectDialog.OnListener {
    final /* synthetic */ boolean $hasStopTime;
    final /* synthetic */ boolean $isAroundEnd;
    final /* synthetic */ boolean $isDisEnough;
    final /* synthetic */ RunEndActivity this$0;

    public RunEndActivity$finishSport$1(RunEndActivity runEndActivity, boolean z, boolean z2, boolean z3) {
        this.this$0 = runEndActivity;
        this.$isAroundEnd = z;
        this.$isDisEnough = z2;
        this.$hasStopTime = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog.OnListener
    public void onCancel(@Nullable BaseDialog dialog) {
        if ((this.$isAroundEnd && this.$isDisEnough) || this.$hasStopTime) {
            this.this$0.getPresenter().finishSport(true);
        } else {
            if (this.this$0.isFinishing()) {
                return;
            }
            MessageDialog.Builder cancel = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this.this$0).setTitle("未完成提醒").setMessage("本次跑步还未完成，是否确定提交？").setCancelable(false)).setCanceledOnTouchOutside(false)).setConfirm("再跑跑").setCancel("不跑了");
            final RunEndActivity runEndActivity = this.this$0;
            cancel.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunEndActivity$finishSport$1$onCancel$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog dialog2) {
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                    RunEndActivity.this.getPresenter().finishSport(true);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog2) {
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                }
            }).show();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        this.this$0.runPause();
    }
}
