package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.request.QCompleteUserInfo;
import com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class g3 implements View.OnClickListener {
    public final /* synthetic */ BindAccountActivity OooO00o;
    public final /* synthetic */ QCompleteUserInfo OooO0O0;

    public /* synthetic */ g3(BindAccountActivity bindAccountActivity, QCompleteUserInfo qCompleteUserInfo) {
        this.OooO00o = bindAccountActivity;
        this.OooO0O0 = qCompleteUserInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BindAccountActivity.completeUserInfo$lambda$2(this.OooO00o, this.OooO0O0, view);
    }
}
