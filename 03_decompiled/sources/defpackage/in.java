package defpackage;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zjwh.android_wh_physicalfitness.mvi.extra.ExtraPointRecordListActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class in implements OnRefreshListener {
    public final /* synthetic */ Ref.IntRef OooO00o;
    public final /* synthetic */ ExtraPointRecordListActivity OooO0O0;
    public final /* synthetic */ Function1 OooO0OO;

    public /* synthetic */ in(Ref.IntRef intRef, ExtraPointRecordListActivity extraPointRecordListActivity, Function1 function1) {
        this.OooO00o = intRef;
        this.OooO0O0 = extraPointRecordListActivity;
        this.OooO0OO = function1;
    }

    @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
    public final void onRefresh(RefreshLayout refreshLayout) {
        ExtraPointRecordListActivity.setRefreshListener$lambda$1(this.OooO00o, this.OooO0O0, this.OooO0OO, refreshLayout);
    }
}
