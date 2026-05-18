package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.mvi.me.AttendanceListActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class oOO00OO implements View.OnClickListener {
    public final /* synthetic */ AttendanceListActivity OooO00o;
    public final /* synthetic */ int OooO0O0;
    public final /* synthetic */ int OooO0OO;

    public /* synthetic */ oOO00OO(AttendanceListActivity attendanceListActivity, int i, int i2) {
        this.OooO00o = attendanceListActivity;
        this.OooO0O0 = i;
        this.OooO0OO = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AttendanceListActivity.showMoreError$lambda$0(this.OooO00o, this.OooO0O0, this.OooO0OO, view);
    }
}
