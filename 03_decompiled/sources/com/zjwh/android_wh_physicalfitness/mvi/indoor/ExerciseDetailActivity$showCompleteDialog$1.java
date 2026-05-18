package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract;
import com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailActivity$showCompleteDialog$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExerciseInfoDialog$OnOkClickListener;", "onClick", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseDetailActivity$showCompleteDialog$1 implements ExerciseInfoDialog.OnOkClickListener {
    final /* synthetic */ ExerciseDetailActivity this$0;

    public ExerciseDetailActivity$showCompleteDialog$1(ExerciseDetailActivity exerciseDetailActivity) {
        this.this$0 = exerciseDetailActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.OnOkClickListener
    public void onClick() {
        ExerciseDetailContract.IPresenter iPresenter;
        ArrayList<PrizeListBean> prizeList;
        iPresenter = this.this$0.mPresenter;
        if (iPresenter == null || (prizeList = iPresenter.getPrizeList()) == null) {
            return;
        }
        this.this$0.setPrizeDialog(prizeList);
    }
}
