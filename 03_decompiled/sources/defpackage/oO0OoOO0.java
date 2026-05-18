package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportRecordEntity;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class oO0OoOO0 implements View.OnClickListener {
    public final /* synthetic */ AiSportReportActivity OooO00o;
    public final /* synthetic */ AiSportRecordEntity OooO0O0;
    public final /* synthetic */ long OooO0OO;

    public /* synthetic */ oO0OoOO0(AiSportReportActivity aiSportReportActivity, AiSportRecordEntity aiSportRecordEntity, long j) {
        this.OooO00o = aiSportReportActivity;
        this.OooO0O0 = aiSportRecordEntity;
        this.OooO0OO = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AiSportReportActivity.setOnDeleteClickListener$lambda$7(this.OooO00o, this.OooO0O0, this.OooO0OO, view);
    }
}
