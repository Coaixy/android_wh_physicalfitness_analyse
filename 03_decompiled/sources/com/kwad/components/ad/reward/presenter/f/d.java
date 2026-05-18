package com.kwad.components.ad.reward.presenter.f;

import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.RewardRenderResult;
import com.kwad.components.ad.reward.e.l;
import com.kwad.components.ad.reward.k.d;
import com.kwad.components.ad.reward.k.e;
import com.kwad.components.ad.reward.k.h;
import com.kwad.components.ad.reward.k.i;
import com.kwad.components.ad.reward.k.j;
import com.kwad.components.ad.reward.k.k;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.video.m;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ah;
import com.kwad.components.core.webview.jshandler.ak;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bj;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.h;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.b.y;
import com.kwad.components.core.webview.tachikoma.c.n;
import com.kwad.components.core.webview.tachikoma.c.q;
import com.kwad.components.core.webview.tachikoma.c.r;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.c.z;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.TKAdLiveShopItemInfo;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.j;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class d extends com.kwad.components.ad.reward.presenter.b implements DialogInterface.OnDismissListener, com.kwad.components.ad.reward.k.a.e, y.a {
    protected com.kwad.components.ad.reward.k.a.d Ai;
    private p Aj;
    private o Ak;
    private i Al;
    private j Am;
    private z An;
    private boolean Ao;
    private com.kwad.components.core.webview.tachikoma.b.h Ap;

    @Nullable
    protected e Aq;
    private bj.b Ar = new bj.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.1
        @Override // com.kwad.components.core.webview.jshandler.bj.b
        public final void ae(int i) {
            com.kwad.sdk.core.adlog.c.b f = new com.kwad.sdk.core.adlog.c.b().dS(i).f(d.this.tM.mRootContainer.getTouchCoords());
            com.kwad.components.core.e.d.a.a(new a.C0705a(d.this.getContext()).aF(d.this.tM.mAdTemplate).b(d.this.tM.mApkDownloadHelper).as(false));
            com.kwad.components.ad.reward.j.b.a(d.this.tM.mAdTemplate, d.this.km(), (String) null, f, (JSONObject) null);
        }
    };
    private final j.a kl = new j.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.5
        @Override // com.kwad.sdk.utils.j.a
        public final void onAudioBeOccupied() {
            if (d.this.Ak == null || com.kwad.components.ad.reward.a.b.hJ()) {
                return;
            }
            n nVar = new n();
            nVar.atO = true;
            d.this.Ak.c(nVar);
        }

        @Override // com.kwad.sdk.utils.j.a
        public final void onAudioBeReleased() {
        }
    };
    private final l mRewardVerifyListener = new l() { // from class: com.kwad.components.ad.reward.presenter.f.d.6
        @Override // com.kwad.components.ad.reward.e.l
        public final void onRewardVerify() {
            if (d.this.Al != null) {
                com.kwad.components.core.webview.tachikoma.c.h hVar = new com.kwad.components.core.webview.tachikoma.c.h();
                hVar.atH = 1;
                d.this.Al.a(hVar);
            }
        }
    };
    private final com.kwad.components.ad.reward.e.g mPlayEndPageListener = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.7
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            if (d.this.Am != null) {
                by.runOnUiThreadDelay(new bi() { // from class: com.kwad.components.ad.reward.presenter.f.d.7.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        com.kwad.components.core.webview.tachikoma.c.p pVar = new com.kwad.components.core.webview.tachikoma.c.p();
                        pVar.scene = 1;
                        d.this.Am.a(pVar);
                        if (d.this.Ap != null) {
                            d.this.Ap.bn(d.this.tM.sV);
                        }
                    }
                }, 0L);
            }
        }
    };
    private final m jL = new m() { // from class: com.kwad.components.ad.reward.presenter.f.d.8
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            d.this.iO();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayError(int i, int i2) {
            d.this.kk();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            d.this.a(j, j2);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            d.this.e(0.0d);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPreparing() {
            d.this.e(0.0d);
        }
    };

    public d() {
        if (kd()) {
            this.Aq = new e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iO() {
        if (this.tM.sw) {
            kk();
        } else {
            kj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ke() {
        com.kwad.components.ad.reward.g gVar = this.tM;
        com.kwad.sdk.core.adlog.c.b(gVar.mAdTemplate, 17, gVar.mReportExtData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kf() {
        this.tM.C(km());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg() {
        com.kwad.components.ad.reward.j.b.a(this.tM.mAdTemplate, km(), "endTopBar", new com.kwad.sdk.core.adlog.c.b().dS(39).f(this.tM.mRootContainer.getTouchCoords()), this.tM.mReportExtData);
        this.tM.sb.cW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        com.kwad.components.ad.reward.j.b.a(this.tM.mAdTemplate, km(), (String) null, new com.kwad.sdk.core.adlog.c.b().dS(40).f(this.tM.mRootContainer.getTouchCoords()), this.tM.mReportExtData);
        this.tM.sb.cW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ki() {
        com.kwad.components.ad.reward.j.b.a(this.tM.mAdTemplate, km(), (String) null, new com.kwad.sdk.core.adlog.c.b().dS(41).f(this.tM.mRootContainer.getTouchCoords()), this.tM.mReportExtData);
        this.tM.sb.cW();
    }

    private void kj() {
        z zVar = this.An;
        zVar.aiB = true;
        zVar.atW = false;
        zVar.qT = com.kwad.sdk.core.response.b.a.N(com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate));
        kl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kk() {
        z zVar = this.An;
        zVar.atW = true;
        zVar.aiB = false;
        kl();
    }

    private void kl() {
        z zVar;
        p pVar = this.Aj;
        if (pVar == null || (zVar = this.An) == null) {
            return;
        }
        pVar.a(zVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String km() {
        com.kwad.components.ad.reward.k.a.d dVar = this.Ai;
        if (dVar == null) {
            return null;
        }
        return dVar.getTkTemplateId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRewardVerify() {
        this.tM.sb.onRewardVerify();
    }

    public void a(WebCloseStatus webCloseStatus) {
    }

    public void aA() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void aB() {
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public void at() {
        super.at();
        this.Ao = true;
        this.tM.a(this);
        if (this.Ai == null) {
            this.Ai = new com.kwad.components.ad.reward.k.a.d(this.tM, -1L, getContext());
        }
        if (this.An == null) {
            this.An = new z();
        }
        this.Ai.a(this.tM.getActivity(), this.tM.mAdResultData, this);
        e eVar = this.Aq;
        if (eVar != null) {
            eVar.A(this.tM);
        }
    }

    public void az() {
        e eVar = this.Aq;
        if (eVar != null) {
            eVar.az();
        }
    }

    public void f(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public String getRegisterViewKey() {
        return null;
    }

    public com.kwad.sdk.widget.g getTouchCoordsView() {
        return this.tM.mRootContainer;
    }

    public boolean kd() {
        return false;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        com.kwad.components.ad.reward.k.a.d dVar = this.Ai;
        if (dVar == null || dVar.kO() == null) {
            return;
        }
        this.Ai.kO().ih();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onUnbind() {
        super.onUnbind();
        if (this.Ao) {
            e eVar = this.Aq;
            if (eVar != null) {
                eVar.B(this.tM);
            }
            this.tM.b(this);
            com.kwad.components.ad.reward.k.a.d dVar = this.Ai;
            if (dVar != null) {
                dVar.kQ();
            }
            com.kwad.components.ad.reward.m.e eVar2 = this.tM.sc;
            if (eVar2 != null) {
                eVar2.b(this.jL);
                this.tM.sc.b(this.kl);
            }
            com.kwad.components.ad.reward.b.gr().b(this.mRewardVerifyListener);
            this.tM.c(this.mPlayEndPageListener);
        }
    }

    private void d(long j, long j2) {
        if (j2 < Math.min(com.kwad.sdk.core.response.b.a.ak(this.tM.mAdTemplate.adInfoList.get(0)), j) - 800) {
            this.tM.sN = (int) (((r3 - j2) / 1000.0f) + 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(double d) {
        z zVar = this.An;
        zVar.atW = false;
        zVar.aiB = false;
        zVar.qT = (int) ((d / 1000.0d) + 0.5d);
        kl();
    }

    public void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        k kVar = new k();
        kVar.a(new k.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.9
            @Override // com.kwad.components.ad.reward.k.k.a
            public final void d(r rVar) {
                com.kwad.components.ad.reward.c.gu().c(rVar);
            }
        });
        tVar.c(kVar);
        long j = this.tM.sP;
        tVar.c(new com.kwad.components.ad.reward.k.g(j > 0 ? ((int) j) / 1000 : 0));
        i iVar = new i();
        this.Al = iVar;
        tVar.c(iVar);
        com.kwad.components.ad.reward.k.j jVar = new com.kwad.components.ad.reward.k.j();
        this.Am = jVar;
        tVar.c(jVar);
        com.kwad.components.ad.reward.b.gr().a(this.mRewardVerifyListener);
        this.tM.b(this.mPlayEndPageListener);
        tVar.c(new ak(new ak.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.10
            @Override // com.kwad.components.core.webview.jshandler.ak.b
            public final void a(ak.a aVar) {
                d.this.getTKContainer().setVisibility(8);
            }
        }));
        com.kwad.components.ad.reward.k.d dVar = new com.kwad.components.ad.reward.k.d();
        dVar.a(new d.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.11
            @Override // com.kwad.components.ad.reward.k.d.a
            public final void a(final q qVar) {
                com.kwad.components.core.e.d.a.a(new a.C0705a(d.this.getContext()).aF(d.this.tM.mAdTemplate).b(d.this.tM.mApkDownloadHelper).aD(1).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.11.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        if (qVar.atQ) {
                            d.this.kg();
                        } else {
                            d.this.kh();
                        }
                    }
                }));
            }
        });
        tVar.c(dVar);
        com.kwad.components.ad.reward.k.e eVar = new com.kwad.components.ad.reward.k.e();
        eVar.a(new e.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.12
            @Override // com.kwad.components.ad.reward.k.e.a
            public final void kn() {
                com.kwad.components.core.e.d.a.a(new a.C0705a(d.this.getContext()).aF(d.this.tM.mAdTemplate).b(d.this.tM.mApkDownloadHelper).aD(2).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.12.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        d.this.ki();
                    }
                }));
            }
        });
        tVar.c(eVar);
        tVar.c(new com.kwad.components.ad.reward.k.h(new h.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.13
            @Override // com.kwad.components.ad.reward.k.h.a
            public final void af(int i) {
                if (com.kwad.components.ad.reward.g.P(d.this.tM.mAdTemplate)) {
                    if (!com.kwad.components.ad.reward.g.N(d.this.tM.mAdTemplate) || d.this.tM.sL == null) {
                        if (com.kwad.components.ad.reward.g.O(d.this.tM.mAdTemplate) && d.this.tM.sM != null && !d.this.tM.sM.lc()) {
                            d.this.tM.sM.lb();
                        }
                    } else if (!d.this.tM.sL.lc()) {
                        d.this.tM.sL.lb();
                    }
                }
                if (d.this.tM.gZ() != RewardRenderResult.DEFAULT) {
                    d.this.tM.sB = i;
                }
                d.this.notifyRewardVerify();
            }
        }));
        tVar.c(new com.kwad.components.ad.reward.k.c() { // from class: com.kwad.components.ad.reward.presenter.f.d.14
            @Override // com.kwad.components.ad.reward.k.c
            public final void ko() {
                super.ko();
                d.this.kf();
            }
        });
        tVar.c(new com.kwad.components.ad.reward.k.f() { // from class: com.kwad.components.ad.reward.presenter.f.d.15
            @Override // com.kwad.components.ad.reward.k.f
            public final void W(boolean z) {
                super.W(z);
                com.kwad.components.ad.reward.presenter.f.v(d.this.tM);
            }
        });
        tVar.c(new com.kwad.components.ad.reward.k.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.16
            @Override // com.kwad.components.ad.reward.k.b
            public final void ko() {
                super.ko();
                d.this.ke();
            }
        });
        tVar.c(new com.kwad.components.core.webview.tachikoma.b.q() { // from class: com.kwad.components.ad.reward.presenter.f.d.2
            @Override // com.kwad.components.core.webview.tachikoma.b.q, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
                com.kwad.components.core.t.n.i(d.this.getContext(), d.this.tM.mAdTemplate);
            }
        });
        tVar.c(new com.kwad.components.ad.reward.i.b(getContext(), this.tM.mAdTemplate, PlayableSource.ACTIONBAR_CLICK));
        com.kwad.components.core.webview.tachikoma.b.h hVar = new com.kwad.components.core.webview.tachikoma.b.h();
        this.Ap = hVar;
        hVar.a(new h.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.3
            @Override // com.kwad.components.core.webview.tachikoma.b.h.a
            public final void a(com.kwad.components.core.webview.tachikoma.b.h hVar2) {
                hVar2.bn(d.this.tM.sV);
            }
        });
        tVar.c(this.Ap);
        tVar.c(new ah());
        tVar.c(new bj(bVar, this.tM.mApkDownloadHelper, this.Ar));
        tVar.c(new y(this));
    }

    public void a(p pVar) {
        this.Aj = pVar;
        com.kwad.components.ad.reward.m.e eVar = this.tM.sc;
        if (eVar != null) {
            eVar.a(this.jL);
        }
    }

    public void a(u uVar) {
        com.kwad.components.ad.reward.presenter.f.a(this.tM, false);
    }

    public void a(TKRenderFailReason tKRenderFailReason) {
        e eVar = this.Aq;
        if (eVar != null) {
            eVar.kq();
        }
    }

    public void a(az azVar) {
        e eVar = this.Aq;
        if (eVar != null) {
            eVar.b(azVar);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(a.C0741a c0741a) {
        char c;
        com.kwad.components.ad.reward.g gVar = this.tM;
        if (gVar == null || gVar.sb == null) {
            return;
        }
        try {
            a.c cVar = new a.c();
            cVar.parseJson(new JSONObject(c0741a.aoO));
            String str = c0741a.aoN;
            switch (str.hashCode()) {
                case -1552949011:
                    if (str.equals("rewardVerifyCallback")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -1228923142:
                    if (str.equals("adCloseCallback")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -402746255:
                    if (str.equals("videoPlayEndCallback")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 601135198:
                    if (str.equals("videoPlayErrorCallback")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1620545720:
                    if (str.equals("videoPlayStartCallback")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1852274314:
                    if (str.equals("adClickCallback")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1917267918:
                    if (str.equals("adSkipWithPlayTimeCallback")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    this.tM.sb.cW();
                    break;
                case 1:
                    this.tM.sb.onVideoPlayStart();
                    break;
                case 2:
                    this.tM.sb.onVideoPlayError(cVar.errorCode, cVar.aoP);
                    break;
                case 3:
                    this.tM.sb.onVideoPlayEnd();
                    break;
                case 4:
                    this.tM.sb.onVideoSkipToEnd(cVar.aoQ);
                    break;
                case 5:
                    this.tM.sb.i(cVar.aoR);
                    break;
                case 6:
                    this.tM.sb.onRewardVerify();
                    break;
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.e("TKBasePresenter", "onOutCallback Error: " + th.getMessage());
        }
    }

    public void a(n nVar) {
        com.kwad.components.ad.reward.m.e eVar = this.tM.sc;
        if (eVar != null) {
            eVar.setAudioEnabled(!nVar.atO, true);
        }
    }

    public void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
        this.tM.sb.cW();
    }

    public final void a(com.kwad.components.ad.reward.c.b bVar) {
        com.kwad.components.ad.reward.g gVar = this.tM;
        if (gVar != null) {
            gVar.b(bVar);
        }
    }

    public void a(o oVar) {
        this.Ak = oVar;
        com.kwad.components.ad.reward.m.e eVar = this.tM.sc;
        if (eVar != null) {
            eVar.a(this.kl);
        }
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.presenter.f.d.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                boolean z = com.kwad.components.core.t.a.aN(d.this.getContext()).wC() || !d.this.tM.mVideoPlayConfig.isVideoSoundEnable();
                n nVar = new n();
                nVar.atO = z;
                d.this.Ak.c(nVar);
                if (d.this.tM.sc != null) {
                    d.this.tM.sc.setAudioEnabled(!z, false);
                }
            }
        });
    }

    public final void a(long j, long j2) {
        d(j, j2);
        e(j2);
    }

    @Override // com.kwad.components.core.webview.tachikoma.b.y.a
    public final void a(TKAdLiveShopItemInfo tKAdLiveShopItemInfo) {
        this.tM.mAdTemplate.tkLiveShopItemInfo = tKAdLiveShopItemInfo;
    }
}
