package com.kwad.components.ad.reward.presenter.f;

import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.c.y;
import com.kwad.sdk.components.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a extends d {
    private o Aa;

    @Override // com.kwad.components.ad.reward.presenter.f.d
    public final boolean kd() {
        return true;
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(o oVar) {
        this.Aa = oVar;
        oVar.a(new o.a() { // from class: com.kwad.components.ad.reward.presenter.f.a.1
            @Override // com.kwad.components.core.webview.tachikoma.b.o.a
            public final boolean isMuted() {
                return !a.this.tM.mVideoPlayConfig.isVideoSoundEnable() || (!com.kwad.sdk.core.config.e.hJ() && com.kwad.components.core.t.a.aN(a.this.getContext()).wC());
            }
        });
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        super.a(tVar, bVar);
        tVar.c(new x() { // from class: com.kwad.components.ad.reward.presenter.f.a.2
            @Override // com.kwad.components.core.webview.jshandler.x
            public final void a(y yVar) {
                super.a(yVar);
                long zv = yVar.zv();
                a.this.tM.sb.onVideoPlayError(yVar.errorCode, (int) zv);
                com.kwad.components.ad.reward.monitor.d.a(a.this.tM.sr, a.this.tM.mAdTemplate, a.this.tM.sQ, yVar.errorCode, zv);
                com.kwad.components.ad.reward.monitor.c.c(a.this.tM.sr, a.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.webview.jshandler.x
            public final void b(y yVar) {
                super.b(yVar);
                a.this.tM.sb.onVideoPlayStart();
                com.kwad.components.ad.reward.monitor.d.b(a.this.tM.sr, a.this.tM.mAdTemplate, a.this.tM.mPageEnterTime);
            }

            @Override // com.kwad.components.core.webview.jshandler.x
            public final void c(y yVar) {
                super.c(yVar);
                a.this.tM.sb.onVideoPlayEnd();
                a.this.tM.mAdTemplate.setmCurPlayTime(-1L);
                com.kwad.components.ad.reward.presenter.f.u(a.this.tM);
                if (yVar.zr()) {
                    com.kwad.components.ad.reward.g unused = a.this.tM;
                    com.kwad.components.ad.reward.g.a(a.this.tM.sj, new com.kwad.sdk.g.a<com.kwad.components.ad.reward.k.a>() { // from class: com.kwad.components.ad.reward.presenter.f.a.2.1
                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.kwad.sdk.g.a
                        /* renamed from: c, reason: merged with bridge method [inline-methods] */
                        public void accept(com.kwad.components.ad.reward.k.a aVar) {
                            com.kwad.components.ad.reward.g unused2 = a.this.tM;
                            aVar.kb();
                        }
                    });
                }
            }

            @Override // com.kwad.components.core.webview.jshandler.x
            public final void d(y yVar) {
                super.d(yVar);
                a.this.tM.mAdTemplate.setmCurPlayTime(yVar.qT);
            }
        });
    }

    public void a(ae.a aVar) {
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        float screenHeight = com.kwad.sdk.c.a.a.getScreenHeight(getContext());
        aVar.width = (int) ((com.kwad.sdk.c.a.a.getScreenWidth(getContext()) / bA) + 0.5f);
        aVar.height = (int) ((screenHeight / bA) + 0.5f);
    }
}
