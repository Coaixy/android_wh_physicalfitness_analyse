package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordActivity$uploadFailed$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "onConfirm", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRecordActivity$uploadFailed$1 implements MessageDialog.OnListener {
    final /* synthetic */ long $flag;
    final /* synthetic */ UploadFormatEntity $uploadFormatEntity;
    final /* synthetic */ ExerciseRecordActivity this$0;

    public ExerciseRecordActivity$uploadFailed$1(ExerciseRecordActivity exerciseRecordActivity, UploadFormatEntity uploadFormatEntity, long j) {
        this.this$0 = exerciseRecordActivity;
        this.$uploadFormatEntity = uploadFormatEntity;
        this.$flag = j;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onCancel(@Nullable BaseDialog baseDialog) {
        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        UploadRecordContract.IPresenter iPresenter;
        iPresenter = this.this$0.mSavePresenter;
        if (iPresenter != null) {
            iPresenter.uploadRecord(this.$uploadFormatEntity, this.$flag);
        }
    }
}
