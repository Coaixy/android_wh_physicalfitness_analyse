package com.kwad.components.ad.reward.presenter.d.a;

import android.widget.FrameLayout;
import com.kwad.components.ad.l.b;
import com.kwad.components.ad.reward.e.l;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.j;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.b implements b.a {
    private com.kwad.components.ad.l.b dM;
    private FrameLayout fk;
    private DetailVideoView mDetailVideoView;
    private int xb = Integer.MIN_VALUE;
    private final l mRewardVerifyListener = new l() { // from class: com.kwad.components.ad.reward.presenter.d.a.c.1
        @Override // com.kwad.components.ad.reward.e.l
        public final void onRewardVerify() {
            if (c.this.dM == null || !g.P(c.this.tM.mAdTemplate)) {
                return;
            }
            c.this.dM.aj(true);
        }
    };
    private com.kwad.sdk.core.webview.d.a.a fa = new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.reward.presenter.d.a.c.2
        @Override // com.kwad.sdk.core.webview.d.a.a
        public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
            c.this.tM.sb.cW();
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        g gVar = this.tM;
        AdTemplate adTemplate = gVar.mAdTemplate;
        j jVar = gVar.sf;
        this.dM = jVar;
        if (jVar == null) {
            return;
        }
        com.kwad.components.ad.reward.b.gr().a(this.mRewardVerifyListener);
        this.dM.a(this.fa);
        com.kwad.components.ad.l.b bVar = this.dM;
        FrameLayout frameLayout = this.fk;
        g gVar2 = this.tM;
        bVar.a(frameLayout, gVar2.mRootContainer, adTemplate, gVar2.mApkDownloadHelper, gVar2.mScreenOrientation);
        this.dM.a((b.InterfaceC0660b) null);
        com.kwad.components.ad.l.b bVar2 = this.dM;
        if (bVar2 != null) {
            bVar2.a(this);
        }
    }

    @Override // com.kwad.components.ad.l.b.a
    public final void jS() {
        iH();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.fk = (FrameLayout) findViewById(R.id.ksad_web_card_container);
        this.mDetailVideoView = (DetailVideoView) findViewById(R.id.ksad_video_player);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        int i;
        super.onUnbind();
        com.kwad.components.ad.l.b bVar = this.dM;
        if (bVar != null) {
            bVar.od();
            this.dM.nP();
        }
        com.kwad.components.ad.reward.b.gr().b(this.mRewardVerifyListener);
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView == null || (i = this.xb) == Integer.MIN_VALUE) {
            return;
        }
        com.kwad.sdk.c.a.a.q(detailVideoView, i);
    }
}
