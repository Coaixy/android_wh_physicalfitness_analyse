package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class uk implements View.OnClickListener {
    public final /* synthetic */ ExerciseRecordBean OooO00o;
    public final /* synthetic */ ExerciseDetailActivity OooO0O0;

    public /* synthetic */ uk(ExerciseRecordBean exerciseRecordBean, ExerciseDetailActivity exerciseDetailActivity) {
        this.OooO00o = exerciseRecordBean;
        this.OooO0O0 = exerciseDetailActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ExerciseDetailActivity.showView$lambda$2$lambda$0(this.OooO00o, this.OooO0O0, view);
    }
}
