package com.kwad.components.ad.reward.presenter.h;

import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.k.a.d;
import com.kwad.components.ad.reward.m.e;
import com.kwad.components.ad.reward.presenter.f.g;
import com.kwad.components.ad.reward.presenter.i;
import com.kwad.components.core.n.a.b;
import com.kwad.components.core.video.m;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.c.n;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.c.w;
import com.kwad.components.core.webview.tachikoma.f;
import com.kwad.components.core.webview.tachikoma.j;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends g implements j {
    private boolean AV;
    private f AW;
    private long AX;
    private d Ai;
    private AdInfo mAdInfo;
    private boolean xD;
    private boolean xE;
    private g.b xF = new g.b() { // from class: com.kwad.components.ad.reward.presenter.h.a.1
        @Override // com.kwad.components.ad.reward.g.b
        public final boolean interceptPlayCardResume() {
            return a.this.AA != null && a.this.AA.getVisibility() == 0;
        }
    };
    private final com.kwad.components.core.n.a.a wi = new b() { // from class: com.kwad.components.ad.reward.presenter.h.a.2
        @Override // com.kwad.components.core.n.a.b, com.kwad.components.core.n.a.a
        public final void c(com.kwad.components.core.proxy.f fVar) {
            a.this.AV = false;
            if (a.this.AW == null) {
                return;
            }
            w wVar = new w();
            if (com.kwad.components.core.r.a.wl().wr()) {
                com.kwad.components.core.r.a.wl().bc(false);
                if (com.kwad.sdk.core.response.b.a.aR(a.this.mAdInfo) == 0) {
                    wVar.atT = 1;
                    a.this.AW.a(wVar);
                    return;
                } else if (com.kwad.components.core.r.a.wl().wn()) {
                    wVar.atT = 1;
                    a.this.AW.a(wVar);
                    return;
                } else {
                    wVar.atT = 0;
                    a.this.AW.a(wVar);
                    return;
                }
            }
            if (com.kwad.components.core.r.a.wl().wp() && com.kwad.sdk.core.response.b.a.aR(a.this.mAdInfo) == 1) {
                if (com.kwad.components.core.r.a.wl().wq() != 1) {
                    if (com.kwad.components.core.r.a.wl().wq() == 3) {
                        wVar.atT = 1;
                        com.kwad.components.core.r.a.wl().bL(0);
                        a.this.AW.a(wVar);
                        return;
                    }
                    return;
                }
                if (!au.aw(a.this.getContext(), com.kwad.sdk.core.response.b.a.aC(a.this.mAdInfo))) {
                    wVar.atT = 0;
                    a.this.AW.a(wVar);
                } else {
                    wVar.atT = 2;
                    com.kwad.components.core.r.a.wl().bL(2);
                    a.this.AW.a(wVar);
                }
            }
        }

        @Override // com.kwad.components.core.n.a.b, com.kwad.components.core.n.a.a
        public final void d(com.kwad.components.core.proxy.f fVar) {
            super.d(fVar);
            a.this.AV = true;
        }
    };
    private final m jL = new m() { // from class: com.kwad.components.ad.reward.presenter.h.a.3
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            long h = com.kwad.components.ad.reward.g.h(a.this.mAdInfo);
            long aQ = com.kwad.sdk.core.response.b.a.aQ(a.this.mAdInfo) * 1000;
            if (j2 <= a.this.AX || h - j2 <= aQ || a.this.xD) {
                return;
            }
            if (com.kwad.sdk.core.response.b.a.aR(a.this.mAdInfo) == 1) {
                if (au.aw(a.this.getContext(), com.kwad.sdk.core.response.b.a.aC(a.this.mAdInfo))) {
                    return;
                }
            } else if (a.this.tM.iP) {
                return;
            }
            a.b(a.this, true);
            a.this.Ai.a(a.this.tM.getActivity(), a.this.tM.mAdResultData, a.this);
            a.this.kv();
        }
    };

    private void iO() {
        boolean z = i.z(this.tM);
        c.d("jky", "onPlayCompleted: " + z);
        if (z) {
            by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.h.a.6
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.tM.sb != null) {
                        a.this.tM.sb.onRewardVerify();
                    }
                    a.this.tM.sc.pause();
                    a.this.tM.gR();
                }
            }, 200L);
            return;
        }
        com.kwad.components.ad.reward.e.b bVar = this.tM.sb;
        if (bVar != null) {
            bVar.onRewardVerify();
        }
        this.tM.sc.pause();
        this.tM.gR();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kv() {
        this.AA.setVisibility(0);
        e eVar = this.tM.sc;
        if (eVar != null) {
            eVar.pause();
        }
        this.xE = true;
    }

    private f kw() {
        return new f() { // from class: com.kwad.components.ad.reward.presenter.h.a.5
            @Override // com.kwad.components.core.webview.tachikoma.b.w, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
            }
        };
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void aA() {
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        getContext();
        if (as.VD()) {
            this.AV = false;
            c.d("TkRewardVideoTaskPresenter", "onBind: ");
            if (this.Ai == null) {
                this.Ai = new d(this.tM, -1L, getContext(), new DialogInterface.OnDismissListener() { // from class: com.kwad.components.ad.reward.presenter.h.a.4
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        if (a.this.AW == null) {
                            return;
                        }
                        w wVar = new w();
                        if (com.kwad.components.core.r.a.wl().wr()) {
                            com.kwad.components.core.r.a.wl().bc(false);
                            if (com.kwad.sdk.core.response.b.a.aR(a.this.mAdInfo) == 0) {
                                wVar.atT = 1;
                                a.this.AW.a(wVar);
                                return;
                            } else if (com.kwad.components.core.r.a.wl().wn()) {
                                wVar.atT = 1;
                                a.this.AW.a(wVar);
                                return;
                            } else {
                                wVar.atT = 0;
                                a.this.AW.a(wVar);
                                return;
                            }
                        }
                        if (com.kwad.components.core.r.a.wl().wp() && com.kwad.sdk.core.response.b.a.aR(a.this.mAdInfo) == 1) {
                            if (com.kwad.components.core.r.a.wl().wq() == 1) {
                                if (au.aw(a.this.getContext(), com.kwad.sdk.core.response.b.a.aC(a.this.mAdInfo))) {
                                    return;
                                }
                                wVar.atT = 0;
                                a.this.AW.a(wVar);
                                return;
                            }
                            if (com.kwad.components.core.r.a.wl().wq() == 3) {
                                wVar.atT = 1;
                                com.kwad.components.core.r.a.wl().bL(0);
                                a.this.AW.a(wVar);
                            }
                        }
                    }
                });
            }
            this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
            this.AX = com.kwad.sdk.core.response.b.a.aP(r0) * 1000;
            e eVar = this.tM.sc;
            if (eVar != null) {
                eVar.a(this.jL);
            }
            this.tM.a(this.xF);
            this.tM.aaL.add(this.wi);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void f(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTKReaderScene() {
        return "tk_reward_task_card";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.eg(this.tM.mAdTemplate);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final com.kwad.sdk.widget.g getTouchCoordsView() {
        return this.tM.mRootContainer;
    }

    @Override // com.kwad.components.ad.reward.presenter.f.g
    public final int je() {
        return R.id.ksad_js_task;
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        e eVar = this.tM.sc;
        if (eVar != null) {
            eVar.b(this.jL);
        }
        this.tM.b(this.xF);
        this.tM.aaL.remove(this.wi);
        d dVar = this.Ai;
        if (dVar != null) {
            dVar.kQ();
            this.Ai = null;
        }
        this.AA.setVisibility(8);
        com.kwad.components.core.r.a.wl().clear();
        this.xD = false;
        this.xE = false;
        this.AV = false;
    }

    public static /* synthetic */ boolean b(a aVar, boolean z) {
        aVar.xD = true;
        return true;
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(o oVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(p pVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(n nVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(u uVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        c.d("TkRewardVideoTaskPresenter", "onTkLoadFailed: ");
        this.AA.setVisibility(8);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        f kw = kw();
        this.AW = kw;
        tVar.c(kw);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
        this.tM.sb.cW();
        c.d("jky", "onAdClicked convertPageType: " + aVar.bci);
        if (com.kwad.sdk.core.response.b.a.aS(this.mAdInfo)) {
            com.kwad.components.core.r.a.wl().bK(aVar.bci);
            if (aVar.bci == -1) {
                com.kwad.components.core.r.a.wl().bc(false);
                com.kwad.components.core.r.a.wl().bL(0);
            } else {
                if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
                    if (com.kwad.components.core.r.a.wl().wq() == 2) {
                        com.kwad.components.core.r.a.wl().bL(3);
                        return;
                    } else {
                        com.kwad.components.core.r.a.wl().bL(1);
                        return;
                    }
                }
                com.kwad.components.core.r.a.wl().bc(true);
            }
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        aVar.width = (int) ((bt.getScreenWidth(getContext()) / bA) + 0.5f);
        aVar.height = (int) ((bt.getScreenHeight(getContext()) / bA) + 0.5f);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(WebCloseStatus webCloseStatus) {
        boolean z = false;
        this.tM.su = webCloseStatus != null && webCloseStatus.interactSuccess;
        int wm = com.kwad.components.core.r.a.wl().wm();
        com.kwad.components.ad.reward.g gVar = this.tM;
        e eVar = gVar.sc;
        if (eVar != null) {
            if (gVar.su) {
                eVar.lk();
                if (wm == 1) {
                    iO();
                    z = true;
                }
            }
            if (this.xE && !this.AV && !z) {
                this.tM.sc.resume();
            }
        }
        this.AA.setVisibility(8);
    }
}
