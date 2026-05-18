package com.kwad.components.ad.reward.presenter;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m extends b {
    private long ke;

    @NonNull
    private com.kwad.components.ad.reward.e.b sb;
    private com.kwad.components.core.video.m wp;
    private com.kwad.components.core.video.m wq = new com.kwad.components.core.video.m() { // from class: com.kwad.components.ad.reward.presenter.m.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            m mVar = m.this;
            com.kwad.components.ad.reward.g gVar = mVar.tM;
            if (gVar.sr && gVar.sw) {
                mVar.sb.onVideoSkipToEnd(m.this.ke);
            } else {
                gVar.sR = true;
                mVar.sb.onVideoPlayEnd();
            }
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(m.this.tM.mAdTemplate);
            if (com.kwad.sdk.core.response.b.a.aS(eM) && com.kwad.sdk.core.response.b.a.aR(eM) == 1) {
                return;
            }
            f.u(m.this.tM);
            com.kwad.components.ad.reward.g gVar2 = m.this.tM;
            if (gVar2.sR) {
                com.kwad.components.ad.reward.l.j(gVar2);
            }
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            m mVar = m.this;
            com.kwad.components.ad.reward.g gVar = mVar.tM;
            gVar.sQ = j2;
            if (gVar.sw) {
                return;
            }
            mVar.ke = j2;
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            m.this.sb.onVideoPlayStart();
            m.this.tM.sR = false;
        }
    };
    private final com.kwad.components.core.video.m jL = new com.kwad.components.core.video.m() { // from class: com.kwad.components.ad.reward.presenter.m.2
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            m mVar = m.this;
            if (mVar.tM.sw) {
                mVar.sb.onVideoSkipToEnd(m.this.ke);
            } else {
                mVar.sb.onVideoPlayEnd();
            }
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(m.this.tM.mAdTemplate);
            if (com.kwad.sdk.core.response.b.a.aS(eM) && com.kwad.sdk.core.response.b.a.aR(eM) == 1) {
                return;
            }
            f.u(m.this.tM);
            com.kwad.components.ad.reward.g gVar = m.this.tM;
            if (gVar.sR) {
                com.kwad.components.ad.reward.l.j(gVar);
            }
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayError(int i, int i2) {
            m.this.sb.onVideoPlayError(i, i2);
            m.this.iH();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            m mVar = m.this;
            com.kwad.components.ad.reward.g gVar = mVar.tM;
            gVar.sQ = j2;
            gVar.sR = j - j2 < 800;
            if (gVar.sw) {
                return;
            }
            mVar.ke = j2;
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            m.this.sb.onVideoPlayStart();
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.reward.g gVar = this.tM;
        gVar.sQ = 0L;
        gVar.sR = false;
        this.sb = gVar.sb;
        if (gVar.sc.ln()) {
            this.wp = this.wq;
        } else {
            this.wp = this.jL;
        }
        this.tM.sc.a(this.wp);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.wp);
    }
}
