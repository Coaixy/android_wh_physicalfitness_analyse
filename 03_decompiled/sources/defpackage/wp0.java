package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.homepage.ActivityBean;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class wp0 implements View.OnClickListener {
    public final /* synthetic */ ActivityBean OooO00o;
    public final /* synthetic */ int OooO0O0;
    public final /* synthetic */ RunHistoryDetailActivity OooO0OO;

    public /* synthetic */ wp0(ActivityBean activityBean, int i, RunHistoryDetailActivity runHistoryDetailActivity) {
        this.OooO00o = activityBean;
        this.OooO0O0 = i;
        this.OooO0OO = runHistoryDetailActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RunHistoryDetailActivity.setActivityConfig$lambda$36(this.OooO00o, this.OooO0O0, this.OooO0OO, view);
    }
}
