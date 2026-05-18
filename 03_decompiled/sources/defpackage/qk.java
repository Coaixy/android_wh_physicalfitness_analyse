package defpackage;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zjwh.android_wh_physicalfitness.mvi.exam.ExamModuleActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class qk implements OnRefreshListener {
    public final /* synthetic */ ExamModuleActivity OooO00o;

    @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
    public final void onRefresh(RefreshLayout refreshLayout) {
        ExamModuleActivity.initData$lambda$0(this.OooO00o, refreshLayout);
    }
}
