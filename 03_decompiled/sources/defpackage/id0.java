package defpackage;

import android.content.Context;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshHeaderCreator;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* synthetic */ class id0 implements DefaultRefreshHeaderCreator {
    @Override // com.scwang.smart.refresh.layout.listener.DefaultRefreshHeaderCreator
    public final RefreshHeader createRefreshHeader(Context context, RefreshLayout refreshLayout) {
        RefreshHeader initSmartRefreshLayout$lambda$6;
        initSmartRefreshLayout$lambda$6 = MyApplication.initSmartRefreshLayout$lambda$6(context, refreshLayout);
        return initSmartRefreshLayout$lambda$6;
    }
}
