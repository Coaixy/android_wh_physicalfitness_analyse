package defpackage;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionCommitRecordTiceListActivity;
import kotlin.jvm.functions.Function1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class zn0 implements OnRefreshListener {
    public final /* synthetic */ ReductionCommitRecordTiceListActivity OooO00o;
    public final /* synthetic */ Function1 OooO0O0;

    public /* synthetic */ zn0(ReductionCommitRecordTiceListActivity reductionCommitRecordTiceListActivity, Function1 function1) {
        this.OooO00o = reductionCommitRecordTiceListActivity;
        this.OooO0O0 = function1;
    }

    @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
    public final void onRefresh(RefreshLayout refreshLayout) {
        ReductionCommitRecordTiceListActivity.setRefreshListener$lambda$1(this.OooO00o, this.OooO0O0, refreshLayout);
    }
}
