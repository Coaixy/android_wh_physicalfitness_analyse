package com.kwad.components.ad.fullscreen.c;

import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.RewardRenderResult;
import com.kwad.components.ad.reward.e.g;
import com.kwad.components.ad.reward.page.BackPressHandleResult;
import com.kwad.components.ad.reward.presenter.d;
import com.kwad.components.ad.reward.presenter.e;
import com.kwad.components.ad.reward.presenter.j;
import com.kwad.components.ad.reward.presenter.k;
import com.kwad.components.ad.reward.presenter.l;
import com.kwad.components.ad.reward.presenter.m;
import com.kwad.components.ad.reward.presenter.r;
import com.kwad.components.ad.reward.presenter.v;
import com.kwad.components.core.e.e.f;
import com.kwad.components.core.innerEc.a.h;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.b implements g, f, com.kwad.components.core.innerEc.a.g {
    private com.kwad.components.ad.fullscreen.b jO;
    private com.kwad.components.core.n.b jP;

    @Nullable
    private r jQ;
    private FrameLayout jR;
    private com.kwad.components.ad.reward.presenter.f.b jS;
    private com.kwad.components.core.webview.tachikoma.f.g jT;

    @Nullable
    private com.kwad.components.ad.reward.presenter.e.a jU;
    private com.kwad.components.ad.reward.presenter.f.f jV;
    private boolean jW = false;
    private ViewGroup mRootContainer;

    public b(com.kwad.components.core.n.b bVar, ViewGroup viewGroup, com.kwad.components.ad.fullscreen.b bVar2, com.kwad.components.ad.reward.g gVar) {
        this.jP = bVar;
        this.jO = bVar2;
        this.mRootContainer = viewGroup;
        this.tM = gVar;
        db();
    }

    private void db() {
        if (this.jO == null) {
            return;
        }
        dg();
        AdInfo cU = this.jO.cU();
        boolean dh = com.kwad.sdk.core.response.b.a.dh(cU);
        boolean ey = com.kwad.sdk.core.response.b.b.ey(cU);
        if (dh) {
            this.tM.a(RewardRenderResult.LIVE_TK);
            com.kwad.components.core.webview.tachikoma.e.c.zF().a(dh());
            dd();
        } else if (ey) {
            com.kwad.components.core.webview.tachikoma.e.c.zF().a(dh());
            this.tM.a(RewardRenderResult.TK_IMAGE);
            de();
        } else if (!a(this.tM)) {
            this.tM.a(RewardRenderResult.DEFAULT);
            dc();
        } else {
            this.tM.a(RewardRenderResult.FULLSCREEN_TK);
            df();
            com.kwad.components.core.webview.tachikoma.e.c.zF().a(dh());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dc() {
        com.kwad.components.core.webview.tachikoma.e.c.zF().b(this.jT);
        com.kwad.components.core.e.e.g.qw().a(this);
        h.rj().a(this);
        AdTemplate adTemplate = this.jO.getAdTemplate();
        AdInfo cU = this.jO.cU();
        boolean z = this.jO.cV() && !as.isOrientationPortrait();
        if (this.jO.js) {
            a(this);
        }
        a(new v(), true);
        if (com.kwad.sdk.core.response.b.a.aT(cU)) {
            a(new d(), true);
        }
        a(new m(), true);
        a(new com.kwad.components.ad.reward.presenter.platdetail.c(), true);
        if (com.kwad.sdk.core.response.b.b.dI(cU)) {
            a(new com.kwad.components.ad.reward.presenter.f.h(), true);
        }
        if (!z) {
            a(new com.kwad.components.ad.reward.presenter.platdetail.actionbar.c(), true);
        }
        a(new com.kwad.components.ad.reward.presenter.c.a(), true);
        if (com.kwad.sdk.core.response.b.b.dV(adTemplate)) {
            a(new com.kwad.components.ad.fullscreen.c.a.f(), true);
        }
        if (com.kwad.sdk.core.response.b.a.bh(cU)) {
            a(new com.kwad.components.ad.reward.presenter.platdetail.b(), true);
        }
        a(new l(), true);
        if (com.kwad.sdk.core.response.b.a.cW(cU)) {
            a(new com.kwad.components.ad.reward.presenter.b.c(), true);
            a(new com.kwad.components.ad.reward.presenter.b.b(), true);
            a(new k(), true);
            a(new com.kwad.components.ad.reward.presenter.b.a(), true);
        }
        r rVar = new r(adTemplate, false, false);
        this.jQ = rVar;
        a((Presenter) rVar, true);
        a(new c(), true);
        a(new a(), true);
        a(new com.kwad.components.ad.reward.presenter.d.b(adTemplate, false), true);
        a(new e(cU, this.mRootContainer), true);
        a(new j(), true);
        try {
            com.kwad.components.ad.reward.g gVar = this.tM;
            if (gVar.mStartRenderTime > 0) {
                com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(gVar.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.tM.mStartRenderTime);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void dd() {
        com.kwad.components.ad.fullscreen.c.c.c cVar = new com.kwad.components.ad.fullscreen.c.c.c();
        this.jS = cVar;
        a(cVar);
    }

    private void de() {
        com.kwad.components.ad.fullscreen.c.c.a aVar = new com.kwad.components.ad.fullscreen.c.c.a();
        this.jV = aVar;
        a(aVar);
    }

    private void df() {
        a((Presenter) new com.kwad.components.ad.fullscreen.c.c.b(), true);
    }

    private void dg() {
        AdInfo cU = this.jO.cU();
        if (!this.jO.js) {
            a(this);
        }
        if (com.kwad.sdk.core.response.b.b.ev(cU) && as.isOrientationPortrait()) {
            com.kwad.components.ad.reward.presenter.e.a aVar = new com.kwad.components.ad.reward.presenter.e.a();
            this.jU = aVar;
            a((Presenter) aVar, true);
        }
    }

    private com.kwad.components.core.webview.tachikoma.f.g dh() {
        if (this.jT == null) {
            this.jT = new com.kwad.components.core.webview.tachikoma.f.g() { // from class: com.kwad.components.ad.fullscreen.c.b.1
                @Override // com.kwad.components.core.webview.tachikoma.f.g
                public final void a(String str, long j, long j2, long j3) {
                    try {
                        if (b.this.tM.mStartRenderTime > 0) {
                            com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(b.this.tM.mAdTemplate), 2, SystemClock.elapsedRealtime() - b.this.tM.mStartRenderTime);
                        }
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                    b.this.tM.mC = true;
                }

                @Override // com.kwad.components.core.webview.tachikoma.f.b
                public final void v(String str) {
                    if ("tk_fullscreen".equals(str) || "tk_live_video".equals(str)) {
                        b bVar = b.this;
                        bVar.a(bVar);
                        com.kwad.components.ad.reward.g.a(b.this.getContext(), b.this.tM, b.this.di());
                        b.this.dc();
                        return;
                    }
                    if ("tk_image_video".equals(str)) {
                        b bVar2 = b.this;
                        bVar2.a(bVar2);
                        b.this.tM.a(RewardRenderResult.DEFAULT);
                        b.this.dc();
                    }
                }
            };
        }
        return this.jT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FrameLayout di() {
        if (this.jR == null) {
            this.jR = (FrameLayout) this.mRootContainer.findViewById(R.id.ksad_reward_play_layout);
        }
        return this.jR;
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.b(this);
    }

    @Override // com.kwad.components.ad.reward.e.g
    public final void cX() {
        this.tM.D(true);
    }

    @Override // com.kwad.components.core.e.e.f
    public final void dismiss() {
        this.tM.E(false);
        this.tM.gK();
    }

    @Override // com.kwad.components.core.innerEc.a.g
    public final void dj() {
        this.tM.gL();
        this.tM.E(true);
    }

    @Override // com.kwad.components.core.innerEc.a.g
    public final void dk() {
        this.tM.E(false);
        this.tM.gK();
    }

    @Override // com.kwad.components.ad.reward.e.g
    public final int getPriority() {
        return 0;
    }

    public final boolean onBackPressed() {
        r rVar = this.jQ;
        if (rVar != null && rVar.onBackPressed()) {
            return true;
        }
        com.kwad.components.ad.reward.presenter.e.a aVar = this.jU;
        if (aVar != null && aVar.hE() == BackPressHandleResult.HANDLED) {
            return true;
        }
        com.kwad.components.ad.reward.presenter.f.b bVar = this.jS;
        return bVar != null && bVar.hE() == BackPressHandleResult.HANDLED;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.jR = (FrameLayout) this.mRootContainer.findViewById(R.id.ksad_reward_play_layout);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.c(this);
        com.kwad.components.core.e.e.g.qw().b(this);
        h.rj().b(this);
        com.kwad.components.core.webview.tachikoma.e.c.zF().b(this.jT);
    }

    @Override // com.kwad.components.core.e.e.f
    public final void show() {
        this.tM.gL();
        this.tM.E(true);
    }

    private static boolean a(com.kwad.components.ad.reward.g gVar) {
        if (!com.kwad.sdk.core.config.e.JH()) {
            com.kwad.components.ad.reward.monitor.c.a(gVar.mAdTemplate, TKRenderFailReason.SWITCH_CLOSE);
            return false;
        }
        if (com.kwad.sdk.core.response.b.a.bh(com.kwad.sdk.core.response.b.e.eM(gVar.mAdTemplate))) {
            return false;
        }
        AdMatrixInfo.FullScreenInfo dQ = com.kwad.sdk.core.response.b.b.dQ(gVar.mAdTemplate);
        if (dQ != null && dQ.renderType == 1) {
            return true;
        }
        com.kwad.components.ad.reward.monitor.c.a(gVar.mAdTemplate, TKRenderFailReason.TK_FILE_LOAD_ERROR);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        if (this.jW) {
            return;
        }
        bVar.a((Presenter) new com.kwad.components.ad.reward.presenter.a(this.tM), true);
        this.jW = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        return getPriority() - gVar.getPriority();
    }
}
