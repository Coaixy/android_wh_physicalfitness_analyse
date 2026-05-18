package com.kwad.components.ad.fullscreen.c;

import com.kwad.components.core.video.m;
import com.kwad.components.core.webview.tachikoma.c.r;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.b {
    private m jL = new m() { // from class: com.kwad.components.ad.fullscreen.c.a.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            a.this.tM.gR();
        }
    };
    private final com.kwad.components.ad.reward.e.m jM = new com.kwad.components.ad.reward.e.m() { // from class: com.kwad.components.ad.fullscreen.c.a.2
        @Override // com.kwad.components.ad.reward.e.m
        public final void a(r rVar) {
            if (rVar == null || rVar.type != 1) {
                return;
            }
            a.this.tM.sc.release();
            a.this.tM.gR();
        }
    };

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
