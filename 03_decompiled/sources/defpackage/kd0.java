package defpackage;

import android.content.Context;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshFooterCreator;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* synthetic */ class kd0 implements DefaultRefreshFooterCreator {
    @Override // com.scwang.smart.refresh.layout.listener.DefaultRefreshFooterCreator
    public final RefreshFooter createRefreshFooter(Context context, RefreshLayout refreshLayout) {
        RefreshFooter initSmartRefreshLayout$lambda$8;
        initSmartRefreshLayout$lambda$8 = MyApplication.initSmartRefreshLayout$lambda$8(context, refreshLayout);
        return initSmartRefreshLayout$lambda$8;
    }
}
