package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionDetailBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionDetailActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class bo0 implements View.OnClickListener {
    public final /* synthetic */ ReductionDetailActivity OooO00o;
    public final /* synthetic */ ActivityReductionDetailBinding OooO0O0;

    public /* synthetic */ bo0(ReductionDetailActivity reductionDetailActivity, ActivityReductionDetailBinding activityReductionDetailBinding) {
        this.OooO00o = reductionDetailActivity;
        this.OooO0O0 = activityReductionDetailBinding;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ReductionDetailActivity.btnActionWithDraw$lambda$0(this.OooO00o, this.OooO0O0, view);
    }
}
