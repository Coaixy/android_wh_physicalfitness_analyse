package com.kwad.components.ad.reward.presenter;

import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class r extends b implements com.kwad.components.ad.reward.e.g, com.kwad.components.ad.reward.e.j, as.b {
    private com.kwad.components.core.webview.tachikoma.f.g jT;
    private boolean wM;

    @Nullable
    private a wN;

    @Nullable
    private q wO;

    @Nullable
    private o wP;
    private p wQ;
    private int wR;
    private boolean wS;
    private boolean wT;
    private boolean wU;
    private float wx;

    public class a extends com.kwad.components.core.video.m {
        private long videoDuration;
        private long wW;

        private a() {
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            this.wW = j2;
            this.videoDuration = j;
            if (r.this.tM.gN()) {
                return;
            }
            r.this.b(j, j2, false);
        }

        public /* synthetic */ a(r rVar, byte b) {
            this();
        }
    }

    public r(AdTemplate adTemplate, boolean z, boolean z2) {
        this.wR = 0;
        this.wS = false;
        this.wT = z;
        this.wU = z2;
        if (com.kwad.sdk.core.response.b.a.bO(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            p pVar = new p();
            this.wQ = pVar;
            a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j, long j2, boolean z) {
        q qVar;
        if (!iX() || j2 < 10000 || j2 < j * this.wx) {
            return;
        }
        if (!com.kwad.components.ad.reward.a.b.hO()) {
            o oVar = this.wP;
            if (oVar != null) {
                oVar.J(true ^ z);
                this.wR = 2;
                return;
            }
            return;
        }
        if (this.wS || (qVar = this.wO) == null) {
            return;
        }
        qVar.iS();
        this.wR = 1;
        this.wS = true;
    }

    private com.kwad.components.core.webview.tachikoma.f.g dh() {
        if (this.jT == null) {
            this.jT = new com.kwad.components.core.webview.tachikoma.f.g() { // from class: com.kwad.components.ad.reward.presenter.r.2
                @Override // com.kwad.components.core.webview.tachikoma.f.b
                public final void v(String str) {
                    r.this.iW();
                }
            };
        }
        return this.jT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iW() {
        if (this.wU) {
            q qVar = new q(this);
            this.wO = qVar;
            a((Presenter) qVar, true);
        }
        if (this.wT) {
            o oVar = new o(this);
            this.wP = oVar;
            a((Presenter) oVar, true);
        }
    }

    private boolean iX() {
        return this.wM;
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
        if (com.kwad.sdk.core.response.b.a.bO(eM)) {
            if (this.tM.ss) {
                com.kwad.components.core.webview.tachikoma.e.c.zF().a(dh());
            } else {
                by.runOnUiThreadDelay(new bi() { // from class: com.kwad.components.ad.reward.presenter.r.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        r.this.iW();
                    }
                }, 100L);
            }
        } else if (!com.kwad.sdk.core.response.b.a.bS(eM)) {
            com.kwad.components.core.p.a.vK().ba(this.tM.mAdTemplate);
        }
        this.tM.b(this);
        com.kwad.components.core.playable.a aVar = this.tM.sd;
        if (aVar != null) {
            aVar.a(this);
        }
        boolean hN = com.kwad.components.ad.reward.a.b.hN();
        this.wx = com.kwad.components.ad.reward.a.b.hM();
        if (hN) {
            a aVar2 = new a(this, (byte) 0);
            this.wN = aVar2;
            com.kwad.components.ad.reward.m.e eVar = this.tM.sc;
            if (eVar != null) {
                eVar.a(aVar2);
            }
        }
        com.kwad.components.ad.reward.a.gn().a(this);
    }

    @Override // com.kwad.components.ad.reward.e.g
    public final void cX() {
        RewardActionBarControl.ShowActionBarResult jy = this.tM.f6461se.jy();
        if (jy != null) {
            jy.equals(RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_PLAYABLE_PORTRAIT);
        }
        if (this.wQ == null || this.tM.gX()) {
            return;
        }
        if (iX()) {
            this.wQ.e(PlayableSource.PLAY_FINISHED_NORMAL);
        } else {
            this.wQ.iR();
        }
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dm() {
        this.tM.A(false);
        a aVar = this.wN;
        if (aVar == null || this.wR != 2) {
            return;
        }
        b(aVar.videoDuration, this.wN.wW, true);
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dn() {
    }

    @Override // com.kwad.components.ad.reward.e.g
    public final int getPriority() {
        return 0;
    }

    public final boolean onBackPressed() {
        boolean hb = this.tM.hb();
        if (!this.tM.gN() || hb) {
            return false;
        }
        com.kwad.components.ad.reward.a.gn().go();
        this.tM.A(false);
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        com.kwad.components.ad.reward.m.e eVar;
        super.onUnbind();
        this.tM.c(this);
        com.kwad.components.core.playable.a aVar = this.tM.sd;
        if (aVar != null) {
            aVar.b(this);
        }
        a aVar2 = this.wN;
        if (aVar2 != null && (eVar = this.tM.sc) != null) {
            eVar.b(aVar2);
        }
        com.kwad.components.ad.reward.a.gn().b(this);
        com.kwad.components.core.webview.tachikoma.e.c.zF().b(this.jT);
    }

    @Override // com.kwad.components.core.webview.jshandler.as.b
    public final void a(as.a aVar) {
        a aVar2;
        boolean isSuccess = aVar.isSuccess();
        this.wM = isSuccess;
        if (!isSuccess || (aVar2 = this.wN) == null) {
            return;
        }
        b(aVar2.videoDuration, this.wN.wW, false);
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void a(PlayableSource playableSource, @Nullable com.kwad.components.ad.reward.e.n nVar) {
        o oVar;
        q qVar;
        this.tM.A(true);
        int i = this.wR;
        if (i == 1 && (qVar = this.wO) != null) {
            qVar.iT();
        } else {
            if (i != 2 || (oVar = this.wP) == null) {
                return;
            }
            oVar.hide();
        }
    }

    public r(AdTemplate adTemplate) {
        this(adTemplate, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(com.kwad.components.ad.reward.e.g gVar) {
        return getPriority() - gVar.getPriority();
    }
}
