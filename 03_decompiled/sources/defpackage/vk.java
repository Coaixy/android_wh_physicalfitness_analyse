package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class vk implements View.OnClickListener {
    public final /* synthetic */ ExerciseDetailActivity OooO00o;
    public final /* synthetic */ ExerciseRecordBean OooO0O0;

    public /* synthetic */ vk(ExerciseDetailActivity exerciseDetailActivity, ExerciseRecordBean exerciseRecordBean) {
        this.OooO00o = exerciseDetailActivity;
        this.OooO0O0 = exerciseRecordBean;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ExerciseDetailActivity.showView$lambda$2$lambda$1(this.OooO00o, this.OooO0O0, view);
    }
}
