package defpackage;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.zjwh.android_wh_physicalfitness.mvi.course.CourseListActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class v8 implements OnLoadMoreListener {
    public final /* synthetic */ CourseListActivity OooO00o;

    @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
    public final void onLoadMore(RefreshLayout refreshLayout) {
        CourseListActivity.initData$lambda$3(this.OooO00o, refreshLayout);
    }
}
