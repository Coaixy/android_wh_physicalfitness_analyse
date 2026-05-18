package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunActivity$showGiveUpTip$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRunActivity$showGiveUpTip$1 implements MessageDialog.OnListener {
    final /* synthetic */ ExerciseRunActivity this$0;

    public ExerciseRunActivity$showGiveUpTip$1(ExerciseRunActivity exerciseRunActivity) {
        this.this$0 = exerciseRunActivity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0009, code lost:
    
        r1 = r0.this$0.mPresenter;
     */
    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCancel(@org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.common.BaseDialog r1) {
        /*
            r0 = this;
            com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivity r1 = r0.this$0
            boolean r1 = r1.isFinishing()
            if (r1 == 0) goto L9
            return
        L9:
            com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivity r1 = r0.this$0
            com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract$IPresenter r1 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivity.access$getMPresenter$p(r1)
            if (r1 == 0) goto L14
            r1.giveUpSportRecord()
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivity$showGiveUpTip$1.onCancel(com.zjwh.android_wh_physicalfitness.common.BaseDialog):void");
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        this.this$0.runPause();
    }
}
