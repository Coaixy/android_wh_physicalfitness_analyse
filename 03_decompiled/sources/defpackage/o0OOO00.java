package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.ai.RecordInfo;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiReportServerActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class o0OOO00 implements View.OnClickListener {
    public final /* synthetic */ AiReportServerActivity OooO00o;
    public final /* synthetic */ RecordInfo OooO0O0;
    public final /* synthetic */ long OooO0OO;

    public /* synthetic */ o0OOO00(AiReportServerActivity aiReportServerActivity, RecordInfo recordInfo, long j) {
        this.OooO00o = aiReportServerActivity;
        this.OooO0O0 = recordInfo;
        this.OooO0OO = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AiReportServerActivity.setOnDeleteClickListener$lambda$1(this.OooO00o, this.OooO0O0, this.OooO0OO, view);
    }
}
