package defpackage;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.zjwh.android_wh_physicalfitness.mvi.survey.WinnerListActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class p81 implements OnLoadMoreListener {
    public final /* synthetic */ WinnerListActivity OooO00o;

    @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
    public final void onLoadMore(RefreshLayout refreshLayout) {
        WinnerListActivity.initView$lambda$1(this.OooO00o, refreshLayout);
    }
}
