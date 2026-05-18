package com.kwad.components.ad.reward.presenter.d.b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.e.l;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener, c {
    private static final String[] zT = {"未获得奖励", "已获得奖励1/2", "已获得全部奖励"};
    private final l mRewardVerifyListener = new l() { // from class: com.kwad.components.ad.reward.presenter.d.b.d.1
        @Override // com.kwad.components.ad.reward.e.l
        public final void onRewardVerify() {
            if (g.P(d.this.tM.mAdTemplate)) {
                d.this.jY();
            }
        }
    };
    private ViewGroup zP;
    private ImageView zQ;
    private ViewGroup zR;
    private TextView zS;

    /* renamed from: do, reason: not valid java name */
    private void m94do() {
        com.kwad.components.ad.reward.b.gr().a(this.mRewardVerifyListener);
        this.zP.setVisibility(0);
        this.zR.setVisibility(g.P(this.tM.mAdTemplate) ? 0 : 8);
    }

    private void jX() {
        ImageView imageView = this.zQ;
        if (imageView != null) {
            imageView.setVisibility(0);
            this.zQ.setOnClickListener(this);
        }
        ViewGroup viewGroup = this.zP;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
            this.zP.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jY() {
        this.zS.setText(zT[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        com.kwad.sdk.core.adlog.c.b dS = new com.kwad.sdk.core.adlog.c.b().f(this.tM.mRootContainer.getTouchCoords()).dS(41);
        g gVar = this.tM;
        com.kwad.components.ad.reward.j.b.a(gVar.mAdTemplate, (String) null, (String) null, dS, gVar.mReportExtData);
        this.tM.sb.cW();
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m94do();
    }

    @Override // com.kwad.components.ad.reward.presenter.d.b.c
    public final void jV() {
        g gVar = this.tM;
        if (gVar.sE) {
            if (com.kwad.sdk.core.response.b.a.aw(e.eM(gVar.mAdTemplate))) {
                this.zR.setVisibility(8);
            }
        } else if (g.N(gVar.mAdTemplate) || g.O(this.tM.mAdTemplate)) {
            if (this.tM.hd()) {
                return;
            }
            this.zS.setText(this.tM.sx ? zT[1] : zT[0]);
        } else if (this.tM.hd()) {
            jX();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.zQ || view == this.zP) {
            com.kwad.components.core.e.d.a.a(new a.C0705a(view.getContext()).aF(this.tM.mAdTemplate).b(this.tM.mApkDownloadHelper).as(false).aD(2).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.d.b.d.2
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    d.this.notifyAdClick();
                }
            }));
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.zP = (ViewGroup) findViewById(R.id.ksad_end_reward_icon_layout);
        this.zQ = (ImageView) findViewById(R.id.ksad_end_reward_icon);
        this.zR = (ViewGroup) findViewById(R.id.ksad_detail_reward_deep_task_view_playend);
        this.zS = (TextView) findViewById(R.id.ksad_reward_deep_task_count_down_playend);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.ad.reward.b.gr().b(this.mRewardVerifyListener);
        this.zP.setVisibility(8);
        this.zQ.setVisibility(8);
        this.zR.setVisibility(8);
    }
}
