package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.mvi.setting.DestroyAccountActivity;
import kotlin.jvm.internal.Ref;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class sg implements View.OnClickListener {
    public final /* synthetic */ Ref.BooleanRef OooO00o;
    public final /* synthetic */ DestroyAccountActivity OooO0O0;

    public /* synthetic */ sg(Ref.BooleanRef booleanRef, DestroyAccountActivity destroyAccountActivity) {
        this.OooO00o = booleanRef;
        this.OooO0O0 = destroyAccountActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DestroyAccountActivity.agreeEvent$lambda$1(this.OooO00o, this.OooO0O0, view);
    }
}
