package defpackage;

import android.content.DialogInterface;
import com.hihonor.adsdk.base.dialog.DateFlowTipActivity;
import com.hihonor.adsdk.base.g.j.d.h1.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final /* synthetic */ class mb implements DialogInterface.OnClickListener {
    public final /* synthetic */ DateFlowTipActivity OooO00o;
    public final /* synthetic */ a OooO0O0;

    public /* synthetic */ mb(DateFlowTipActivity dateFlowTipActivity, a aVar) {
        this.OooO00o = dateFlowTipActivity;
        this.OooO0O0 = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.OooO00o.hnadsb(this.OooO0O0, dialogInterface, i);
    }
}
