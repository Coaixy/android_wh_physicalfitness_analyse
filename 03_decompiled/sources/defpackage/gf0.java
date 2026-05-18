package defpackage;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.NoticeDetailBean;
import com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeDetailActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class gf0 implements View.OnClickListener {
    public final /* synthetic */ NoticeDetailBean OooO00o;
    public final /* synthetic */ NoticeDetailActivity OooO0O0;

    public /* synthetic */ gf0(NoticeDetailBean noticeDetailBean, NoticeDetailActivity noticeDetailActivity) {
        this.OooO00o = noticeDetailBean;
        this.OooO0O0 = noticeDetailActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NoticeDetailActivity.showData$lambda$1$lambda$0(this.OooO00o, this.OooO0O0, view);
    }
}
