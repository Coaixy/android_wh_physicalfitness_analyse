package com.kwad.components.ad.reward;

import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.page.BackPressHandleResult;
import com.kwad.components.ad.reward.presenter.r;
import com.kwad.components.ad.reward.presenter.t;
import com.kwad.components.ad.reward.presenter.u;
import com.kwad.components.ad.reward.presenter.v;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n extends com.kwad.components.ad.reward.presenter.b implements com.kwad.components.ad.reward.e.g, com.kwad.components.core.e.e.f, com.kwad.components.core.innerEc.a.g {
    private com.kwad.components.core.n.b jP;

    @Nullable
    private r jQ;
    private FrameLayout jR;
    private com.kwad.components.ad.reward.presenter.f.b jS;

    @Nullable
    private com.kwad.components.ad.reward.presenter.e.a jU;
    private com.kwad.components.ad.reward.presenter.f.f jV;
    private Context mContext;
    private com.kwad.components.ad.reward.model.c mModel;
    private ViewGroup mRootContainer;
    private g tM;

    @Nullable
    private a tN;
    private boolean jW = false;
    private com.kwad.components.core.webview.tachikoma.f.g mw = new com.kwad.components.core.webview.tachikoma.f.g() { // from class: com.kwad.components.ad.reward.n.1
        @Override // com.kwad.components.core.webview.tachikoma.f.g
        public final void a(String str, long j, long j2, long j3) {
            try {
                if (n.this.tM.mStartRenderTime > 0) {
                    com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(n.this.tM.mAdTemplate), 2, SystemClock.elapsedRealtime() - n.this.tM.mStartRenderTime);
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
            n.this.tM.mC = true;
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.b
        public final void v(String str) {
            if ("tk_reward".equals(str) || "tk_live_video".equals(str)) {
                n nVar = n.this;
                nVar.a(nVar);
                g.a(n.this.getContext(), n.this.tM, n.this.di());
                n.this.tM.a(RewardRenderResult.DEFAULT);
                n nVar2 = n.this;
                nVar2.a(nVar2.jP, n.this.mModel);
                return;
            }
            if ("tk_image_video".equals(str)) {
                n nVar3 = n.this;
                nVar3.a(nVar3);
                n.this.tM.a(RewardRenderResult.DEFAULT);
                n nVar4 = n.this;
                nVar4.a(nVar4.jP, n.this.mModel);
            }
        }
    };

    public interface a {
        void onUnbind();
    }

    public n(com.kwad.components.core.n.b bVar, Context context, ViewGroup viewGroup, com.kwad.components.ad.reward.model.c cVar, g gVar) {
        boolean z = false;
        this.mContext = context;
        this.mRootContainer = viewGroup;
        this.mModel = cVar;
        this.tM = gVar;
        this.jP = bVar;
        a(cVar);
        AdInfo cU = cVar.cU();
        boolean ey = com.kwad.sdk.core.response.b.b.ey(cU);
        boolean z2 = (com.kwad.sdk.core.response.b.a.cW(cU) && a(this.tM.mAdResultData.adGlobalConfigInfo)) || com.kwad.sdk.core.response.b.a.bh(cU) || g.P(cVar.getAdTemplate());
        if (com.kwad.sdk.core.response.b.a.dh(cU) && a(this.tM.mAdResultData.adGlobalConfigInfo)) {
            z = true;
        }
        com.kwad.sdk.core.d.c.d("RewardPresenter", "notFullTk: " + z2 + ", mLoadStrategy: " + this.tM.sW);
        if (z) {
            com.kwad.components.core.webview.tachikoma.e.c.zF().a(this.mw);
            gVar.a(RewardRenderResult.LIVE_TK);
            dd();
        } else if (ey) {
            com.kwad.components.core.webview.tachikoma.e.c.zF().a(this.mw);
            gVar.a(RewardRenderResult.TK_IMAGE);
            de();
        } else if (z2 || !this.tM.sW.equals(LoadStrategy.FULL_TK)) {
            gVar.a(RewardRenderResult.DEFAULT);
            a(bVar, cVar);
        } else {
            com.kwad.components.core.webview.tachikoma.e.c.zF().a(this.mw);
            gVar.a(RewardRenderResult.NEO_TK);
            hD();
        }
    }

    private void dd() {
        com.kwad.components.ad.reward.presenter.f.b bVar = new com.kwad.components.ad.reward.presenter.f.b();
        this.jS = bVar;
        a(bVar);
    }

    private void de() {
        com.kwad.components.ad.reward.presenter.f.c cVar = new com.kwad.components.ad.reward.presenter.f.c();
        this.jV = cVar;
        a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FrameLayout di() {
        if (this.jR == null) {
            this.jR = (FrameLayout) this.mRootContainer.findViewById(R.id.ksad_reward_play_layout);
        }
        return this.jR;
    }

    private void hD() {
        com.kwad.components.ad.reward.presenter.f.f fVar = new com.kwad.components.ad.reward.presenter.f.f();
        this.jV = fVar;
        a(fVar);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.b(this);
        com.kwad.components.ad.reward.c.a.ic().setCallerContext(this.tM);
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

    public final BackPressHandleResult hE() {
        r rVar = this.jQ;
        if (rVar != null && rVar.onBackPressed()) {
            return BackPressHandleResult.HANDLED;
        }
        com.kwad.components.ad.reward.presenter.e.a aVar = this.jU;
        if (aVar != null) {
            BackPressHandleResult hE = aVar.hE();
            BackPressHandleResult backPressHandleResult = BackPressHandleResult.HANDLED;
            if (hE == backPressHandleResult) {
                return backPressHandleResult;
            }
        }
        com.kwad.components.ad.reward.presenter.f.b bVar = this.jS;
        if (bVar != null) {
            return bVar.hE();
        }
        com.kwad.components.ad.reward.presenter.f.f fVar = this.jV;
        return fVar != null ? fVar.hE() : BackPressHandleResult.NOT_HANDLED;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.jR = (FrameLayout) this.mRootContainer.findViewById(R.id.ksad_reward_play_layout);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.jP = null;
        com.kwad.components.core.webview.tachikoma.e.c.zF().b(this.mw);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.c(this);
        a aVar = this.tN;
        if (aVar != null) {
            aVar.onUnbind();
        }
        com.kwad.components.core.e.e.g.qw().b(this);
        com.kwad.components.core.innerEc.a.h.rj().b(this);
        com.kwad.components.ad.reward.c.a.ic().reset();
    }

    @Override // com.kwad.components.core.e.e.f
    public final void show() {
        this.tM.gL();
        this.tM.E(true);
    }

    private static boolean a(AdGlobalConfigInfo adGlobalConfigInfo) {
        return adGlobalConfigInfo == null || adGlobalConfigInfo.neoPageType != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(n nVar) {
        if (this.jW) {
            return;
        }
        nVar.a((Presenter) new com.kwad.components.ad.reward.presenter.a(this.tM), true);
        this.jW = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.kwad.components.core.n.b bVar, com.kwad.components.ad.reward.model.c cVar) {
        if (this.mModel == null) {
            return;
        }
        com.kwad.components.core.e.e.g.qw().a(this);
        com.kwad.components.core.innerEc.a.h.rj().a(this);
        AdInfo cU = this.mModel.cU();
        AdTemplate adTemplate = this.mModel.getAdTemplate();
        if (cVar.js) {
            a(this);
        }
        a(new v(), true);
        if (com.kwad.sdk.core.response.b.a.aT(cU)) {
            a(new com.kwad.components.ad.reward.presenter.d(), true);
        }
        a(new com.kwad.components.ad.reward.presenter.m(), true);
        a(new com.kwad.components.ad.reward.presenter.h(), true);
        a(new com.kwad.components.ad.reward.presenter.platdetail.c(), true);
        a(new com.kwad.components.ad.reward.presenter.platdetail.a.e(), true);
        boolean iz = cVar.iz();
        boolean iA = cVar.iA();
        boolean z = cVar.cV() && !as.isOrientationPortrait();
        if (!iz && !iA && !z) {
            a(new com.kwad.components.ad.reward.presenter.platdetail.actionbar.c(), true);
        }
        a(new com.kwad.components.ad.reward.presenter.n(), true);
        a(new com.kwad.components.ad.reward.presenter.c(cU), true);
        a(new com.kwad.components.ad.reward.presenter.d.b(adTemplate, true), true);
        a(new com.kwad.components.ad.reward.presenter.c.a(), true);
        a(new u(), true);
        a(new com.kwad.components.ad.reward.presenter.e(cU, this.mRootContainer), true);
        r rVar = new r(adTemplate);
        this.jQ = rVar;
        a((Presenter) rVar, true);
        a(new com.kwad.components.ad.reward.presenter.l(), true);
        g gVar = this.tM;
        if (gVar.sr && com.kwad.components.ad.reward.d.a.b(gVar.mContext, com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            a(new com.kwad.components.ad.reward.presenter.a.a(), true);
        }
        if (com.kwad.sdk.core.response.b.b.dW(adTemplate)) {
            a(new t(), true);
        }
        if (com.kwad.sdk.core.response.b.a.bh(cU)) {
            a(new com.kwad.components.ad.reward.presenter.platdetail.b(), true);
        }
        if (com.kwad.sdk.core.response.b.a.cW(cU)) {
            a(new com.kwad.components.ad.reward.presenter.b.c(), true);
            a(new com.kwad.components.ad.reward.presenter.b.a(), true);
            a(new com.kwad.components.ad.reward.presenter.b.b(), true);
            a(new com.kwad.components.ad.reward.presenter.k(), true);
        }
        a(new com.kwad.components.ad.reward.presenter.j(), true);
        try {
            g gVar2 = this.tM;
            if (gVar2.mStartRenderTime > 0) {
                com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(gVar2.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.tM.mStartRenderTime);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void a(com.kwad.components.ad.reward.model.c cVar) {
        AdInfo cU = cVar.cU();
        if (!cVar.js) {
            a(this);
        }
        if (g.g(cU)) {
            a(new com.kwad.components.ad.reward.presenter.g());
        }
        if (com.kwad.sdk.core.response.b.a.aS(cU) && as.VD()) {
            a(new com.kwad.components.ad.reward.presenter.h.a());
        }
        if (com.kwad.sdk.core.response.b.b.dI(cU)) {
            a(new com.kwad.components.ad.reward.presenter.f.h());
        }
        if (com.kwad.sdk.core.response.b.b.ev(cU) && as.isOrientationPortrait()) {
            com.kwad.components.ad.reward.presenter.e.a aVar = new com.kwad.components.ad.reward.presenter.e.a();
            this.jU = aVar;
            a(aVar);
        }
    }

    public final void a(@Nullable a aVar) {
        this.tN = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(com.kwad.components.ad.reward.e.g gVar) {
        return getPriority() - gVar.getPriority();
    }
}
