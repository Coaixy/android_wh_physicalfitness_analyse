package com.kwad.components.ad.reward.presenter.f;

import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.e.j;
import com.kwad.components.ad.reward.e.n;
import com.kwad.components.ad.reward.k.l;
import com.kwad.components.ad.reward.k.u;
import com.kwad.components.ad.reward.page.BackPressHandleResult;
import com.kwad.components.core.j.a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f extends a implements j, com.kwad.components.core.innerEc.live.base.f, a.InterfaceC0720a {
    protected FrameLayout Ad;
    private u Af;
    private List<com.kwad.components.core.j.c> bO;
    private com.kwad.components.core.webview.tachikoma.e nJ;
    private boolean Ae = false;
    private com.kwad.components.core.innerEc.live.base.f zf = new com.kwad.components.core.innerEc.live.base.f() { // from class: com.kwad.components.ad.reward.presenter.f.f.1
        @Override // com.kwad.components.core.innerEc.live.base.f
        public final void b(LiveDetailReward liveDetailReward) {
            com.kwad.sdk.core.d.c.w("TkRewardPagePresenter", "jky TKLivePresenter onUpdateLiveDetailReward: " + liveDetailReward);
            if (f.this.Af != null) {
                f.this.Af.a(liveDetailReward);
            }
        }
    };
    private final com.kwad.components.core.webview.tachikoma.f.a sn = new com.kwad.components.core.webview.tachikoma.f.a() { // from class: com.kwad.components.ad.reward.presenter.f.f.2
        @Override // com.kwad.components.core.webview.tachikoma.f.a
        public final void kr() {
            if (f.this.nJ != null) {
                com.kwad.components.core.webview.tachikoma.c.a aVar = new com.kwad.components.core.webview.tachikoma.c.a();
                aVar.atC = f.this.tM.iP ? 1 : 0;
                f.this.nJ.b(aVar);
            }
        }
    };

    private void X(boolean z) {
        com.kwad.sdk.core.d.c.d("TkRewardPagePresenter", "fullTK: " + z);
        FrameLayout frameLayout = this.Ad;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(z ? 0 : 8);
    }

    private com.kwad.components.core.webview.tachikoma.c eF() {
        return new com.kwad.components.core.webview.tachikoma.c() { // from class: com.kwad.components.ad.reward.presenter.f.f.7
            @Override // com.kwad.components.core.webview.tachikoma.c, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
                com.kwad.components.core.webview.tachikoma.c.c cVar2 = new com.kwad.components.core.webview.tachikoma.c.c();
                cVar2.atE = com.kwad.components.ad.reward.model.b.dS();
                cVar.b(cVar2);
            }
        };
    }

    private com.kwad.components.core.webview.tachikoma.e eG() {
        return new com.kwad.components.core.webview.tachikoma.e() { // from class: com.kwad.components.ad.reward.presenter.f.f.6
            @Override // com.kwad.components.core.webview.tachikoma.e, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
                com.kwad.components.core.webview.tachikoma.c.a aVar = new com.kwad.components.core.webview.tachikoma.c.a();
                aVar.atC = f.this.tM.iP ? 1 : 0;
                cVar.b(aVar);
            }
        };
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        if (!this.Ae) {
            X(true);
        }
        com.kwad.components.ad.reward.g gVar = this.tM;
        gVar.ss = true ^ this.Ae;
        gVar.a((a.InterfaceC0720a) this);
        com.kwad.components.ad.reward.a.gn().a(this);
        this.tM.a(this.zf);
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dm() {
        FrameLayout frameLayout;
        if (this.Ae || (frameLayout = this.Ad) == null) {
            return;
        }
        frameLayout.setVisibility(0);
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dn() {
    }

    @IdRes
    public int dw() {
        return R.id.ksad_js_reward_card;
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void f(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public FrameLayout getTKContainer() {
        return this.Ad;
    }

    public String getTKReaderScene() {
        return "tk_reward";
    }

    public String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.eb(this.tM.mAdTemplate);
    }

    public final BackPressHandleResult hE() {
        com.kwad.components.ad.reward.k.a.d dVar = this.Ai;
        return dVar == null ? BackPressHandleResult.NOT_HANDLED : dVar.hE();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.Ad = (FrameLayout) findViewById(dw());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.tM.b(this.zf);
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void onError(int i, String str) {
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void onRequestResult(int i) {
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.b((a.InterfaceC0720a) this);
        com.kwad.components.ad.reward.a.gn().b(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
        if (aVar == null || com.kwad.sdk.core.response.b.e.b(this.tM.mAdResultData.getProceedTemplateList(), aVar.creativeId, aVar.adStyle)) {
            this.tM.sb.cW();
            return;
        }
        if (aVar.adTemplate != null && !aVar.bcl) {
            this.tM.sb.cW();
            return;
        }
        com.kwad.components.core.j.c a2 = com.kwad.components.ad.reward.g.a(this.bO, aVar.creativeId);
        if (a2 != null) {
            this.tM.a(a2);
        }
    }

    @Override // com.kwad.components.core.innerEc.live.base.f
    public final void b(LiveDetailReward liveDetailReward) {
        com.kwad.sdk.core.d.c.w("TkRewardPagePresenter", "jky neo TK onUpdateLiveDetailReward: " + liveDetailReward);
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.mLiveDetailRewardFromAdLive != null) {
            adTemplate.updateLiveDetailRewardFromAdLive(liveDetailReward);
        }
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void e(@Nullable List<com.kwad.components.core.j.c> list) {
        if (list == null || list.size() == 0 || this.Ai == null) {
            return;
        }
        this.bO = list;
        List<AdTemplate> a2 = a(list, this.tM.mAdTemplate);
        com.kwad.sdk.core.webview.b yL = this.Ai.yL();
        if (yL != null) {
            yL.setAdTemplateList(a2);
        }
        l kP = this.Ai.kP();
        if (kP != null) {
            kP.g(a2);
        } else {
            this.Ai.h(a2);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        super.a(tKRenderFailReason);
        com.kwad.components.ad.reward.monitor.c.a(this.mAdTemplate, tKRenderFailReason);
        com.kwad.sdk.core.d.c.d("TkRewardPagePresenter", "onTkLoadFailed");
        this.Ae = true;
        this.tM.ss = false;
        X(false);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.a, com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        super.a(tVar, bVar);
        tVar.c(new com.kwad.components.ad.reward.c.f(new com.kwad.components.ad.reward.c.d() { // from class: com.kwad.components.ad.reward.presenter.f.f.3
            @Override // com.kwad.components.ad.reward.c.d
            public final void a(com.kwad.components.ad.reward.c.b bVar2) {
                com.kwad.sdk.core.d.c.d("TkRewardPagePresenter", "onUpdateExtraReward : " + bVar2.m92if());
                f.this.a(bVar2);
            }
        }));
        this.nJ = eG();
        this.tM.a(this.sn);
        tVar.c(this.nJ);
        tVar.c(new com.kwad.components.core.webview.tachikoma.b(new b.a() { // from class: com.kwad.components.ad.reward.presenter.f.f.4
            @Override // com.kwad.components.core.webview.tachikoma.b.a
            public final void eP() {
                com.kwad.components.ad.reward.model.b.L(f.this.tM.mContext);
            }
        }));
        tVar.c(eF());
        tVar.c(new com.kwad.components.core.webview.jshandler.j(new p() { // from class: com.kwad.components.ad.reward.presenter.f.f.5
            @Override // com.kwad.components.core.webview.jshandler.p
            public final void a(com.kwad.components.core.webview.jshandler.j jVar, String str) {
                if (TextUtils.equals(str, "autoCallApp")) {
                    jVar.bk(com.kwad.components.ad.reward.g.g(com.kwad.sdk.core.response.b.e.eM(f.this.tM.mAdTemplate)) && com.kwad.sdk.core.local.a.LT() && f.this.tM.mScreenOrientation == 0);
                }
            }
        }));
        tVar.c(new com.kwad.components.core.innerEc.live.a.j(this));
        u uVar = new u();
        this.Af = uVar;
        tVar.c(uVar);
    }

    private static List<AdTemplate> a(List<com.kwad.components.core.j.c> list, AdTemplate adTemplate) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adTemplate);
        arrayList.addAll(com.kwad.components.core.j.c.q(list));
        return arrayList;
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void a(PlayableSource playableSource, @Nullable n nVar) {
        FrameLayout frameLayout;
        if (this.Ae || (frameLayout = this.Ad) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(com.kwad.components.core.webview.tachikoma.c.u uVar) {
        com.kwad.components.ad.reward.e.b bVar;
        com.kwad.sdk.core.d.c.d("TkRewardPagePresenter", "onSkipClick: " + uVar.aoQ);
        com.kwad.components.ad.reward.g gVar = this.tM;
        if (gVar != null && (bVar = gVar.sb) != null) {
            bVar.onVideoSkipToEnd(uVar.aoQ * 1000);
        }
        com.kwad.components.ad.reward.presenter.f.u(this.tM);
        com.kwad.components.ad.reward.g.a(this.tM.sj, new com.kwad.sdk.g.a<com.kwad.components.ad.reward.k.a>() { // from class: com.kwad.components.ad.reward.presenter.f.f.8
            private static void c(com.kwad.components.ad.reward.k.a aVar) {
                aVar.kc();
            }

            @Override // com.kwad.sdk.g.a
            public final /* synthetic */ void accept(com.kwad.components.ad.reward.k.a aVar) {
                c(aVar);
            }
        });
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(WebCloseStatus webCloseStatus) {
        super.a(webCloseStatus);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.a, com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        float f;
        float f2;
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        FrameLayout frameLayout = this.Ad;
        if (frameLayout != null) {
            f = frameLayout.getHeight();
            f2 = this.Ad.getWidth();
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        if (f != 0.0f && f2 != 0.0f) {
            aVar.width = (int) ((f2 / bA) + 0.5f);
            aVar.height = (int) ((f / bA) + 0.5f);
        } else {
            super.a(aVar);
        }
    }
}
