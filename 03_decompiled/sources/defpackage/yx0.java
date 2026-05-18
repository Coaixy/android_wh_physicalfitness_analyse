package defpackage;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity;
import kotlin.jvm.functions.Function1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class yx0 implements OnLoadMoreListener {
    public final /* synthetic */ Function1 OooO00o;

    @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
    public final void onLoadMore(RefreshLayout refreshLayout) {
        TiCeYuYueActivity.requestData$lambda$1(this.OooO00o, refreshLayout);
    }
}
