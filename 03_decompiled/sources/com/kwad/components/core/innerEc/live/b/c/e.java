package com.kwad.components.core.innerEc.live.b.c;

import android.content.Intent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.live.a.b;
import com.kwad.components.core.innerEc.live.a.d;
import com.kwad.components.core.innerEc.live.a.k;
import com.kwad.components.core.innerEc.live.a.l;
import com.kwad.components.core.innerEc.live.a.m;
import com.kwad.components.core.innerEc.live.a.n;
import com.kwad.components.core.innerEc.live.a.o;
import com.kwad.components.core.innerEc.live.a.p;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCActivityLiveInfo;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCFeedPush;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCShopEntranceControl;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.core.response.model.LiveRewardInfo;
import com.kwad.sdk.utils.af;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends com.kwad.components.core.innerEc.live.b.a.a implements com.kwad.components.core.innerEc.live.base.f, com.kwad.components.core.webview.tachikoma.j {
    private LiveInfo Tf;
    private com.kwad.components.core.innerEc.live.config.b Uw;
    private com.kwad.components.core.innerEc.live.g.d VD;
    private com.kwad.components.core.webview.tachikoma.i Vh;
    private com.kwad.components.core.innerEc.live.a.c Vi;
    private com.kwad.components.core.innerEc.live.a.i Vj;
    private com.kwad.components.core.innerEc.live.a.g Vk;
    private com.kwad.components.core.innerEc.live.a.f Vl;
    private com.kwad.components.core.innerEc.live.a.h Vm;
    private l Vn;
    private com.kwad.components.core.innerEc.live.base.d Vo;
    private com.kwad.components.core.innerEc.live.base.c Vp;
    private com.kwad.components.core.innerEc.live.base.e Vq;
    private com.kwad.components.core.innerEc.live.f.a Vr;
    private com.kwad.components.core.innerEc.live.a.d Vs;
    private com.kwad.components.core.innerEc.live.a.b Vt;
    private n Vu;
    private k Vv;
    private com.kwad.components.core.innerEc.live.a.a Vw;
    private o Vx;
    private m Vy;
    private az de;
    private FrameLayout dt;
    private AdInfo mAdInfo;
    private boolean JZ = false;
    private final com.kwad.components.core.innerEc.live.base.a Uc = new com.kwad.components.core.innerEc.live.base.a() { // from class: com.kwad.components.core.innerEc.live.b.c.e.1
        @Override // com.kwad.components.core.innerEc.live.base.a
        public final void c(float f, float f2) {
            if (e.this.Vy != null) {
                e.this.Vy.a(m.a(e.this.getContext(), f, f2));
            }
        }
    };
    private final SCMessageListener Vz = new com.kwad.components.core.innerEc.live.g.c() { // from class: com.kwad.components.core.innerEc.live.b.c.e.3
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.components.core.innerEc.live.g.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void g(@NonNull PbSCFeedPush pbSCFeedPush) {
            if (e.this.Vk != null) {
                com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "displayLikeCount:" + pbSCFeedPush.getDisplayLikeCount() + ", displayWatchingCount:" + pbSCFeedPush.getDisplayWatchingCount());
                e.this.Vo = new com.kwad.components.core.innerEc.live.base.d();
                e.this.Vo.SZ = pbSCFeedPush.getDisplayLikeCount();
                e.this.Vo.Ta = pbSCFeedPush.getDisplayWatchingCount();
                e.this.TC.SZ = pbSCFeedPush.getDisplayLikeCount();
                e.this.TC.Ta = pbSCFeedPush.getDisplayWatchingCount();
                e.this.Vk.a(e.this.Vo);
            }
        }
    };
    private final com.kwad.components.core.innerEc.live.g.b VA = new com.kwad.components.core.innerEc.live.g.b() { // from class: com.kwad.components.core.innerEc.live.b.c.e.4
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.components.core.innerEc.live.g.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void g(@NonNull PbSCActivityLiveInfo pbSCActivityLiveInfo) {
            if (e.this.Vl != null) {
                e.this.Vp = new com.kwad.components.core.innerEc.live.base.c();
                e.this.Vp.SX = pbSCActivityLiveInfo.getAccumulatedWatchCount();
                e.this.Vp.SY = pbSCActivityLiveInfo.getLiteAccumulatedWatchCount();
                e.this.Vl.a(e.this.Vp);
            }
        }
    };
    private final com.kwad.components.core.innerEc.live.g.e VB = new com.kwad.components.core.innerEc.live.g.e() { // from class: com.kwad.components.core.innerEc.live.b.c.e.5
        @Override // com.kwad.components.core.innerEc.live.g.e, com.kwad.components.core.innerEc.live.g.a
        /* renamed from: a */
        public final void g(@NonNull PbSCShopEntranceControl pbSCShopEntranceControl) {
            if (e.this.Vm != null) {
                e.this.Vq = new com.kwad.components.core.innerEc.live.base.e();
                e.this.Vq.Tc = pbSCShopEntranceControl.getOnSaleCount();
                e.this.Vq.Tb = pbSCShopEntranceControl.isShowYellowCart();
                e.this.Vm.a(e.this.Vq);
            }
        }
    };
    private final com.kwad.components.core.innerEc.live.config.a Uz = new com.kwad.components.core.innerEc.live.config.a() { // from class: com.kwad.components.core.innerEc.live.b.c.e.6
        @Override // com.kwad.components.core.innerEc.live.config.a
        public final void a(@NonNull com.kwad.components.core.innerEc.live.config.net.g gVar) {
            com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "onAfterConfigUpdatedLiveFail call JsHandlerLiveStartPlay");
            if (e.this.Vj != null) {
                e.this.Vj.a(gVar);
            }
        }

        @Override // com.kwad.components.core.innerEc.live.config.a
        public final void b(@NonNull com.kwad.components.core.innerEc.live.config.net.g gVar) {
            com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "onAfterConfigUpdated call JsHandlerLiveStartPlay");
            if (e.this.Vj != null) {
                e.this.Vj.a(gVar);
            }
        }
    };
    private final com.kwad.components.core.innerEc.live.end.c VC = new com.kwad.components.core.innerEc.live.end.c() { // from class: com.kwad.components.core.innerEc.live.b.c.e.7
        @Override // com.kwad.components.core.innerEc.live.end.c
        public final void sf() {
            com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "onLiveStop");
            if (e.this.Vs != null) {
                e.this.Vs.a(d.a.rv().aK(true));
            }
        }
    };
    private final com.kwad.sdk.core.j.c VE = new com.kwad.sdk.core.j.c() { // from class: com.kwad.components.core.innerEc.live.b.c.e.9
        @Override // com.kwad.sdk.core.j.c
        public final void bt() {
            if (e.this.de != null) {
                e.this.de.yA();
            } else {
                e.a(e.this, true);
            }
        }

        @Override // com.kwad.sdk.core.j.c
        public final void bu() {
            if (e.this.de != null) {
                e.this.de.yB();
            }
        }
    };

    private static LiveInfo aH(AdTemplate adTemplate) {
        boolean z = com.kwad.sdk.core.response.b.e.eG(adTemplate) == 2;
        LiveInfo liveInfo = adTemplate.liveInfo;
        if (z && liveInfo != null) {
            LiveRewardInfo liveRewardInfo = liveInfo.rewardInfo;
            LiveDetailReward liveDetailReward = adTemplate.mLiveDetailRewardFromAdLive;
            liveRewardInfo.rewardTimeSecond = liveDetailReward.countDownSecond;
            liveRewardInfo.rewardVerified = liveDetailReward.success;
            com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "initLiveDetailInfo rewardTimeSecond = " + liveInfo.rewardInfo.rewardTimeSecond + ", rewardVerified:" + liveInfo.rewardInfo.rewardVerified);
        }
        return liveInfo;
    }

    private com.kwad.components.core.innerEc.live.g.d sd() {
        com.kwad.components.core.innerEc.live.g.d dVar = this.VD;
        if (dVar != null) {
            return dVar;
        }
        com.kwad.components.core.innerEc.live.g.d dVar2 = new com.kwad.components.core.innerEc.live.g.d(this.TC) { // from class: com.kwad.components.core.innerEc.live.b.c.e.8
            @Override // com.kwad.components.core.innerEc.live.g.d
            public final void a(com.kwad.components.core.innerEc.live.f.a aVar) {
                com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "call JsHandlerProductIntroduction");
                if (e.this.Vn != null) {
                    e.this.Vr = aVar;
                    e.this.Vn.a(e.this.Vr);
                }
            }
        };
        this.VD = dVar2;
        return dVar2;
    }

    private void se() {
        this.Vh = new com.kwad.components.core.webview.tachikoma.i(getContext());
        com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "initTKLiveAdPage LiveDetailFragment mLiveDetailInfo: " + this.Tf);
        this.Vw = new com.kwad.components.core.innerEc.live.a.a();
        this.Vx = new o();
        this.Vi = new com.kwad.components.core.innerEc.live.a.c(this.Tf);
        this.Vj = new com.kwad.components.core.innerEc.live.a.i();
        this.Vk = new com.kwad.components.core.innerEc.live.a.g();
        this.Vs = new com.kwad.components.core.innerEc.live.a.d();
        this.Vn = new l();
        this.Vl = new com.kwad.components.core.innerEc.live.a.f();
        this.Vm = new com.kwad.components.core.innerEc.live.a.h();
        this.TC.Ut = new p();
        this.Vu = new n(new n.a() { // from class: com.kwad.components.core.innerEc.live.b.c.e.10
            @Override // com.kwad.components.core.innerEc.live.a.n.a
            public final void rw() {
                com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "onCallShowSoftInput: ");
                e.this.TC.Up.apply(null);
            }
        });
        this.Vt = new com.kwad.components.core.innerEc.live.a.b(new b.a() { // from class: com.kwad.components.core.innerEc.live.b.c.e.2
            @Override // com.kwad.components.core.innerEc.live.a.b.a
            public final void aJ(boolean z) {
                com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "onExplainCardHide: " + z);
                e.this.TC.Ur.apply(Boolean.valueOf(z));
            }
        });
        this.Vv = new k(getActivity());
        this.Vy = new m();
        this.Vh.a("cardMarginBottom", (Object) 0);
        com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "initTKLiveAdPage mAdResultData: " + this.TC.mAdResultData);
        com.kwad.components.core.innerEc.logger.a.aR(this.TC.mAdTemplate);
        this.Vh.a(getActivity(), this.TC.mAdResultData, this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(a.C0741a c0741a) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void aA() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void aB() {
    }

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.core.innerEc.live.b.a.b bVar = this.TC;
        this.Uw = bVar.Uh;
        AdTemplate adTemplate = bVar.mAdTemplate;
        this.Tf = aH(adTemplate);
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        com.kwad.components.core.innerEc.live.b.a.b bVar2 = this.TC;
        bVar2.Uc = this.Uc;
        bVar2.Ug.a(this.VE);
        this.TC.Ug.zZ();
        se();
        this.Uw.a(this.Uz);
        this.TC.Uj.registerSCMessageListener(this.Vz);
        this.TC.Uj.registerSCMessageListener(sd());
        this.TC.Uj.registerSCMessageListener(this.VA);
        this.TC.Uj.registerSCMessageListener(this.VB);
        this.TC.Um.a(this.VC);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void az() {
        az azVar;
        com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "onTkLoadSuccess: ");
        az azVar2 = this.de;
        if (azVar2 != null) {
            azVar2.yw();
            this.de.yx();
        }
        if (this.JZ && (azVar = this.de) != null) {
            azVar.yA();
        }
        this.dt.setVisibility(0);
        this.TC.Us.sI();
        Iterator<com.kwad.sdk.g.b<Object, Object>> it = this.TC.Uq.iterator();
        while (it.hasNext()) {
            it.next().apply(null);
        }
        com.kwad.components.core.innerEc.live.a aVar = com.kwad.components.core.innerEc.live.b.ST;
        if (aVar != null) {
            aVar.rr();
        }
        com.kwad.components.core.innerEc.logger.a.aS(this.TC.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void f(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getRegisterViewKey() {
        return "";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final FrameLayout getTKContainer() {
        return this.dt;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTKReaderScene() {
        return "tk_adinnerec_full_live_card";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.ed(this.TC.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final com.kwad.sdk.widget.g getTouchCoordsView() {
        return null;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.ksad_live_ad_container);
        this.dt = frameLayout;
        frameLayout.setVisibility(0);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        com.kwad.components.core.innerEc.live.video.a.b bVar = this.TC.Uk;
        if (bVar != null) {
            bVar.destroy();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        this.TC.Ug.b(this.VE);
        com.kwad.components.core.webview.tachikoma.i iVar = this.Vh;
        if (iVar != null) {
            iVar.kQ();
        }
        this.Uw.b(this.Uz);
        this.TC.Uj.unregisterSCMessageListener(this.Vz);
        this.TC.Uj.registerSCMessageListener(this.VD);
        this.TC.Uj.unregisterSCMessageListener(this.VA);
        this.TC.Uj.unregisterSCMessageListener(this.VB);
        this.TC.Um.b(this.VC);
        this.Vo = null;
        this.Vr = null;
        this.TC.Uq.clear();
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(com.kwad.components.core.webview.tachikoma.b.o oVar) {
    }

    @Override // com.kwad.components.core.innerEc.live.base.f
    public final void b(LiveDetailReward liveDetailReward) {
        if (liveDetailReward == null) {
            return;
        }
        com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "onUpdateLiveDetailReward: " + liveDetailReward);
        if (liveDetailReward.success) {
            af.di(getContext()).i(new Intent("REWARD_LIVE_ACTION_VERIFY"));
        } else {
            Intent intent = new Intent("REWARD_LIVE_ACTION_PROGRESS");
            intent.putExtra("countDownSecond", liveDetailReward.countDownSecond);
            intent.putExtra("hasRewardTime", liveDetailReward.hasRewardTime);
            af.di(getContext()).i(intent);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(com.kwad.components.core.webview.tachikoma.b.p pVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(com.kwad.components.core.webview.tachikoma.c.n nVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(u uVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
    }

    public static /* synthetic */ boolean a(e eVar, boolean z) {
        eVar.JZ = true;
        return true;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        com.kwad.sdk.core.d.c.d("LiveDetailTKPresenter", "onTkLoadFailed: " + tKRenderFailReason.name());
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        this.dt.setVisibility(8);
        this.TC.Us.b(tKRenderFailReason);
        com.kwad.components.core.innerEc.live.a aVar = com.kwad.components.core.innerEc.live.b.ST;
        if (aVar != null) {
            aVar.rs();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        tVar.c(this.Vi);
        tVar.c(this.Vj);
        this.Vj.a(this.TC.Uo);
        com.kwad.components.core.innerEc.live.a.g gVar = new com.kwad.components.core.innerEc.live.a.g();
        this.Vk = gVar;
        tVar.c(gVar);
        com.kwad.components.core.innerEc.live.base.d dVar = this.Vo;
        if (dVar != null) {
            this.Vk.a(dVar);
        }
        this.TC.Uu = new com.kwad.components.core.innerEc.live.a.e();
        tVar.c(this.TC.Uu);
        tVar.c(this.Vl);
        com.kwad.components.core.innerEc.live.base.c cVar = this.Vp;
        if (cVar != null) {
            this.Vl.a(cVar);
        }
        tVar.c(this.Vm);
        com.kwad.components.core.innerEc.live.base.e eVar = this.Vq;
        if (eVar != null) {
            this.Vm.a(eVar);
        }
        l lVar = new l();
        this.Vn = lVar;
        tVar.c(lVar);
        com.kwad.components.core.innerEc.live.f.a aVar = this.Vr;
        if (aVar != null) {
            this.Vn.a(aVar);
        }
        tVar.c(this.Vs);
        if (this.TC.Um.sC()) {
            this.Vs.a(d.a.rv().aK(true));
        }
        tVar.c(this.Vu);
        tVar.c(this.Vt);
        tVar.c(this.Vv);
        tVar.c(this.Vw);
        tVar.c(this.Vx);
        tVar.c(this.Vy);
        tVar.c(this.TC.Ut);
        tVar.c(new com.kwad.components.core.innerEc.live.a.j(this));
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        aVar.width = (int) (getTKContainer().getWidth() / bA);
        aVar.height = (int) (getTKContainer().getHeight() / bA);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(WebCloseStatus webCloseStatus) {
        getActivity().onBackPressed();
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
        this.de = azVar;
        azVar.bm(true);
    }
}
