package defpackage;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.zjwh.android_wh_physicalfitness.mvi.choose.SchoolNumBackActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class kr0 implements OnItemClickListener {
    public final /* synthetic */ SchoolNumBackActivity OooO00o;

    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SchoolNumBackActivity.initData$lambda$4(this.OooO00o, baseQuickAdapter, view, i);
    }
}
