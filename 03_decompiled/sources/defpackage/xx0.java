package defpackage;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class xx0 implements OnRefreshListener {
    public final /* synthetic */ Ref.IntRef OooO00o;
    public final /* synthetic */ Function1 OooO0O0;

    public /* synthetic */ xx0(Ref.IntRef intRef, Function1 function1) {
        this.OooO00o = intRef;
        this.OooO0O0 = function1;
    }

    @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
    public final void onRefresh(RefreshLayout refreshLayout) {
        TiCeYuYueActivity.requestData$lambda$0(this.OooO00o, this.OooO0O0, refreshLayout);
    }
}
