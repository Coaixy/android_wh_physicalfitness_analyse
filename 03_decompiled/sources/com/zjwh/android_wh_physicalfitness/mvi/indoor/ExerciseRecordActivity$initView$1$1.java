package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.listener.OnRecordClickListener;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordActivity$initView$1$1", "Lcom/zjwh/android_wh_physicalfitness/listener/OnRecordClickListener;", "onPunch", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "onUpload", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRecordActivity$initView$1$1 implements OnRecordClickListener {
    final /* synthetic */ ExerciseRecordActivity this$0;

    public ExerciseRecordActivity$initView$1$1(ExerciseRecordActivity exerciseRecordActivity) {
        this.this$0 = exerciseRecordActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.OnRecordClickListener
    public void onPunch(@NotNull ExerciseRecordBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.this$0.recordBean = new ExerciseRecordBean(bean.getIndoorId(), bean.getComplete(), bean.getState(), bean.getTotalStep(), bean.getTotalTime(), false, bean.getMinRunTime(), bean.getStartTime(), bean.getMinSteps(), null, null, 0L, null, 0L, 0, 15872, null);
        this.this$0.checkGPS();
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.OnRecordClickListener
    public void onUpload(@NotNull ExerciseRecordBean bean) {
        UploadRecordContract.IPresenter iPresenter;
        UploadRecordContract.IPresenter iPresenter2;
        ExerciseRecordContract.IPresenter iPresenter3;
        Intrinsics.checkNotNullParameter(bean, "bean");
        iPresenter = this.this$0.mSavePresenter;
        if (iPresenter == null) {
            ExerciseRecordActivity exerciseRecordActivity = this.this$0;
            exerciseRecordActivity.mSavePresenter = new UploadRecordPImpl(exerciseRecordActivity, exerciseRecordActivity);
        }
        iPresenter2 = this.this$0.mSavePresenter;
        if (iPresenter2 != null) {
            iPresenter3 = this.this$0.mPresenter;
            if (iPresenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                iPresenter3 = null;
            }
            iPresenter2.uploadRecord(iPresenter3.getSportRecord(Long.valueOf(bean.getTimestamp())), bean.getTimestamp());
        }
    }
}
