package defpackage;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionCommitRecordListActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class xn0 implements OnLoadMoreListener {
    public final /* synthetic */ ReductionCommitRecordListActivity OooO00o;
    public final /* synthetic */ Ref.IntRef OooO0O0;
    public final /* synthetic */ Function1 OooO0OO;

    public /* synthetic */ xn0(ReductionCommitRecordListActivity reductionCommitRecordListActivity, Ref.IntRef intRef, Function1 function1) {
        this.OooO00o = reductionCommitRecordListActivity;
        this.OooO0O0 = intRef;
        this.OooO0OO = function1;
    }

    @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
    public final void onLoadMore(RefreshLayout refreshLayout) {
        ReductionCommitRecordListActivity.setRefreshListener$lambda$2(this.OooO00o, this.OooO0O0, this.OooO0OO, refreshLayout);
    }
}
