package com.kwad.components.ad.reward.presenter;

import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n extends b {
    private com.kwad.components.core.video.m jL = new com.kwad.components.core.video.m() { // from class: com.kwad.components.ad.reward.presenter.n.2
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            try {
                super.onMediaPlayCompleted();
                n.this.iO();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    };
    private final com.kwad.components.ad.reward.e.m jM = new com.kwad.components.ad.reward.e.m() { // from class: com.kwad.components.ad.reward.presenter.n.3
        @Override // com.kwad.components.ad.reward.e.m
        public final void a(com.kwad.components.core.webview.tachikoma.c.r rVar) {
            if (rVar == null || rVar.type != 1) {
                return;
            }
            n.this.tM.sc.release();
            n.this.tM.gR();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void iO() {
        com.kwad.components.ad.reward.g gVar = this.tM;
        if (com.kwad.components.core.t.n.e(gVar.mAdTemplate, gVar.sw)) {
            com.kwad.components.ad.reward.g gVar2 = this.tM;
            com.kwad.components.core.t.n.i(gVar2.mContext, gVar2.mAdTemplate);
        }
        if (!i.z(this.tM)) {
            com.kwad.components.ad.reward.g gVar3 = this.tM;
            if (!com.kwad.components.core.t.n.e(gVar3.mAdTemplate, gVar3.sw)) {
                this.tM.gR();
                return;
            }
        }
        by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.n.1
            @Override // java.lang.Runnable
            public final void run() {
                n.this.tM.gR();
            }
        }, 200L);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.sc.a(this.jL);
        com.kwad.components.ad.reward.c.gu().a(this.jM);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.jL);
        com.kwad.components.ad.reward.c.gu().b(this.jM);
    }
}
