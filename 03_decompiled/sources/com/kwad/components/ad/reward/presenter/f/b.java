package com.kwad.components.ad.reward.presenter.f;

import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import com.kwad.components.ad.reward.k.u;
import com.kwad.components.ad.reward.page.BackPressHandleResult;
import com.kwad.components.core.innerEc.live.a.j;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b;
import com.kwad.components.core.webview.tachikoma.c.y;
import com.kwad.sdk.R;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends d implements com.kwad.components.core.innerEc.live.base.f {
    private FrameLayout Ad;
    private u Af;
    private boolean Ae = false;
    private com.kwad.components.core.innerEc.live.base.f zf = new com.kwad.components.core.innerEc.live.base.f() { // from class: com.kwad.components.ad.reward.presenter.f.b.1
        @Override // com.kwad.components.core.innerEc.live.base.f
        public final void b(LiveDetailReward liveDetailReward) {
            com.kwad.sdk.core.d.c.w("TKLivePresenter", "jky TKLivePresenter onUpdateLiveDetailReward: " + liveDetailReward);
            if (b.this.Af != null) {
                b.this.Af.a(liveDetailReward);
            }
        }
    };

    private void V(boolean z) {
        this.Ad.setVisibility(z ? 0 : 8);
    }

    private com.kwad.components.core.webview.tachikoma.c eF() {
        return new com.kwad.components.core.webview.tachikoma.c() { // from class: com.kwad.components.ad.reward.presenter.f.b.2
            @Override // com.kwad.components.core.webview.tachikoma.c, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
                com.kwad.components.core.webview.tachikoma.c.c cVar2 = new com.kwad.components.core.webview.tachikoma.c.c();
                cVar2.atE = com.kwad.components.ad.reward.model.b.dS();
                cVar.b(cVar2);
            }
        };
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.a(this.zf);
        if (this.Ae) {
            return;
        }
        V(true);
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

    @Override // com.kwad.components.core.webview.tachikoma.j
    public String getTKReaderScene() {
        return "tk_live_video";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.ec(this.tM.mAdTemplate);
    }

    public final BackPressHandleResult hE() {
        com.kwad.components.ad.reward.k.a.d dVar = this.Ai;
        return dVar == null ? BackPressHandleResult.NOT_HANDLED : dVar.hE();
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d
    public final boolean kd() {
        return true;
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

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        super.a(tVar, bVar);
        tVar.c(eF());
        tVar.c(new com.kwad.components.core.webview.tachikoma.b(new b.a() { // from class: com.kwad.components.ad.reward.presenter.f.b.3
            @Override // com.kwad.components.core.webview.tachikoma.b.a
            public final void eP() {
                com.kwad.components.ad.reward.model.b.L(b.this.tM.mContext);
            }
        }));
        tVar.c(new x() { // from class: com.kwad.components.ad.reward.presenter.f.b.4
            @Override // com.kwad.components.core.webview.jshandler.x
            public final void a(y yVar) {
                super.a(yVar);
                long zv = yVar.zv();
                b.this.tM.sb.onVideoPlayError(yVar.errorCode, (int) zv);
                com.kwad.components.ad.reward.monitor.d.a(b.this.tM.sr, b.this.tM.mAdTemplate, b.this.tM.sQ, yVar.errorCode, zv);
                com.kwad.components.ad.reward.monitor.c.c(b.this.tM.sr, b.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.webview.jshandler.x
            public final void b(y yVar) {
                super.b(yVar);
                b.this.tM.sb.onVideoPlayStart();
                com.kwad.components.ad.reward.monitor.d.b(b.this.tM.sr, b.this.tM.mAdTemplate, b.this.tM.mPageEnterTime);
            }

            @Override // com.kwad.components.core.webview.jshandler.x
            public final void c(y yVar) {
                super.c(yVar);
                b.this.tM.sb.onVideoPlayEnd();
                b.this.tM.mAdTemplate.setmCurPlayTime(-1L);
                com.kwad.components.ad.reward.presenter.f.u(b.this.tM);
            }

            @Override // com.kwad.components.core.webview.jshandler.x
            public final void d(y yVar) {
                super.d(yVar);
                b.this.tM.mAdTemplate.setmCurPlayTime(yVar.qT);
            }
        });
        tVar.c(new j(this));
        u uVar = new u();
        this.Af = uVar;
        tVar.c(uVar);
    }

    @Override // com.kwad.components.core.innerEc.live.base.f
    public final void b(LiveDetailReward liveDetailReward) {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.mLiveDetailRewardFromAdLive != null) {
            adTemplate.updateLiveDetailRewardFromAdLive(liveDetailReward);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(final com.kwad.components.core.webview.tachikoma.c.u uVar) {
        com.kwad.sdk.core.d.c.d("TKLivePresenter", "onSkipClick: " + uVar.aoQ);
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.presenter.f.b.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (b.this.tM != null && b.this.tM.sb != null) {
                    b.this.tM.sb.onVideoSkipToEnd(uVar.aoQ * 1000);
                }
                com.kwad.components.ad.reward.presenter.f.u(b.this.tM);
            }
        });
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        super.a(tKRenderFailReason);
        com.kwad.components.ad.reward.monitor.c.a(this.mAdTemplate, tKRenderFailReason);
        this.Ae = true;
        V(false);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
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
        if (f == 0.0f || f2 == 0.0f) {
            f = com.kwad.sdk.c.a.a.getScreenHeight(getContext());
            f2 = com.kwad.sdk.c.a.a.getScreenWidth(getContext());
        }
        aVar.width = (int) ((f2 / bA) + 0.5f);
        aVar.height = (int) ((f / bA) + 0.5f);
    }
}
