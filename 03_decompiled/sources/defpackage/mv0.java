package defpackage;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class mv0 implements SwipeRefreshLayout.OnRefreshListener {
    public final /* synthetic */ SportProgressActivity OooO00o;

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        SportProgressActivity.initData$lambda$0(this.OooO00o);
    }
}
