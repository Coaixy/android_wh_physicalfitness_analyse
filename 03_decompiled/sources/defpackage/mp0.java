package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class mp0 implements View.OnClickListener {
    public final /* synthetic */ RunHistoryActivity OooO00o;
    public final /* synthetic */ UploadFormatEntity OooO0O0;
    public final /* synthetic */ long OooO0OO;

    public /* synthetic */ mp0(RunHistoryActivity runHistoryActivity, UploadFormatEntity uploadFormatEntity, long j) {
        this.OooO00o = runHistoryActivity;
        this.OooO0O0 = uploadFormatEntity;
        this.OooO0OO = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RunHistoryActivity.uploadFailed$lambda$8(this.OooO00o, this.OooO0O0, this.OooO0OO, view);
    }
}
