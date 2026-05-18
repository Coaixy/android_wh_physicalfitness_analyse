package com.kwad.components.ad.reward.presenter.g;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.e.l;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.n.c;
import com.kwad.components.ad.reward.n.e;
import com.kwad.components.ad.reward.n.f;
import com.kwad.components.ad.reward.n.q;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.widget.d;
import com.kwad.sdk.widget.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.b implements c.a, com.kwad.sdk.app.a, com.kwad.sdk.core.webview.d.a.a, d {
    private static float AN = 0.4548105f;

    @Nullable
    private ViewGroup AG;

    @Nullable
    private q AH;
    private ViewGroup AI;
    private e AJ;
    private c AK;

    @Nullable
    private c AL;
    private AdInfo mAdInfo;
    private com.kwad.components.ad.reward.l.b.a sL;
    private int AO = 15;
    private long AP = -1;
    private boolean AQ = false;
    private final l mRewardVerifyListener = new l() { // from class: com.kwad.components.ad.reward.presenter.g.b.3
        @Override // com.kwad.components.ad.reward.e.l
        public final void onRewardVerify() {
            if (b.this.AK != null && g.P(b.this.tM.mAdTemplate)) {
                b.this.AK.lr();
            }
            if (b.this.AL != null) {
                b.this.AL.lr();
            }
        }
    };
    private com.kwad.sdk.core.c.c AR = new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.ad.reward.presenter.g.b.4
        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        public final void onBackToBackground() {
            super.onBackToBackground();
            b.this.Y(false);
        }

        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        public final void onBackToForeground() {
            super.onBackToForeground();
            b.this.Y(true);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(boolean z) {
        com.kwad.components.ad.reward.l.b.a aVar;
        com.kwad.components.ad.reward.l.b.a.a(this.sL, getContext(), this.tM.mAdTemplate);
        if (!this.sL.lh()) {
            if (z) {
                Z(false);
            }
        } else {
            if (!z) {
                this.AP = System.currentTimeMillis();
                return;
            }
            boolean ku = ku();
            if (ku && (aVar = this.sL) != null) {
                aVar.lg();
                com.kwad.components.ad.reward.b.gr().notifyRewardVerify();
                this.tM.sb.onRewardVerify();
            }
            Z(ku);
        }
    }

    private void Z(boolean z) {
        com.kwad.sdk.core.d.c.d("LaunchAppTaskPresenter", "showTaskToast hasShowCompletedToast: " + this.AQ + " completed: " + z);
        if (this.AQ) {
            return;
        }
        ae.c(getContext(), z ? "恭喜！任务达标啦，成功获取奖励~" : "哎呀，差一点就达标啦，再试一次~", 0);
        if (z) {
            this.AQ = true;
        }
    }

    private void aa(boolean z) {
        this.tM.a(1, getContext(), z ? 1 : 153, 1);
    }

    private boolean ku() {
        com.kwad.sdk.core.d.c.d("LaunchAppTaskPresenter", "checkUseAppTime appBackgroundTimestamp: " + this.AP);
        return this.AP >= 0 && System.currentTimeMillis() - this.AP > ((long) (this.AO * 1000));
    }

    @Override // com.kwad.sdk.app.a
    public final void T(String str) {
        if (TextUtils.equals(com.kwad.sdk.core.response.b.a.aC(this.mAdInfo), str)) {
            g gVar = this.tM;
            if (gVar.sL == null || !g.N(gVar.mAdTemplate)) {
                return;
            }
            this.tM.sL.le();
            com.kwad.sdk.core.c.b.LQ();
            if (com.kwad.sdk.core.c.b.isAppOnForeground()) {
                return;
            }
            this.AP = System.currentTimeMillis();
        }
    }

    @Override // com.kwad.sdk.app.a
    public final void U(String str) {
    }

    @Override // com.kwad.sdk.core.webview.d.a.a
    public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.sdk.core.d.c.d("LaunchAppTaskPresenter", "onBind");
        if (g.N(this.tM.mAdTemplate)) {
            this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
            this.AO = com.kwad.components.ad.reward.a.b.hI();
            com.kwad.sdk.core.c.b.LQ();
            com.kwad.sdk.core.c.b.a(this.AR);
            com.kwad.components.ad.reward.b.gr().a(this.mRewardVerifyListener);
            com.kwad.components.ad.reward.l.b.a kZ = com.kwad.components.ad.reward.l.d.kZ();
            this.sL = kZ;
            this.tM.sL = kZ;
            com.kwad.components.ad.reward.l.b.a.a(kZ, getContext(), this.tM.mAdTemplate);
            AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(R.id.ksad_root_container);
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ksad_activity_apk_info_area_native);
            this.AG = viewGroup;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                c cVar = new c(this.AG);
                this.AL = cVar;
                cVar.a(this.tM.mApkDownloadHelper);
                this.AL.a(this);
                this.AL.c(this.tM.mAdTemplate, false);
                ((KSFrameLayout) findViewById(R.id.ksad_right_area_webview_container)).setWidthBasedRatio(false);
                q qVar = new q((KsAdWebView) findViewById(R.id.ksad_right_area_webview), this.AG, this.tM.mApkDownloadHelper, this);
                this.AH = qVar;
                qVar.a(this.tM.mAdTemplate, adBaseFrameLayout);
            }
            com.kwad.sdk.app.b.HK().a(this);
            a(adBaseFrameLayout);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.core.d.c.d("LaunchAppTaskPresenter", "onUnbind");
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.b(this.AR);
        com.kwad.components.ad.reward.b.gr().b(this.mRewardVerifyListener);
        com.kwad.sdk.app.b.HK().b(this);
        e eVar = this.AJ;
        if (eVar != null) {
            eVar.lt();
            this.AJ = null;
        }
        c cVar = this.AL;
        if (cVar != null) {
            cVar.lq();
        }
        this.tM.sL = null;
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.tM.mAdTemplate)) {
            aa(false);
        }
    }

    @Override // com.kwad.components.ad.reward.n.c.a
    public final void d(boolean z, int i) {
        this.tM.b(1, getContext(), z ? 1 : 153, 1);
    }

    private void a(AdBaseFrameLayout adBaseFrameLayout) {
        getContext();
        if (!as.VD()) {
            com.kwad.sdk.core.d.c.d("LaunchAppTaskPresenter", "initBottomActionBar screen is horizontal");
            return;
        }
        ((ViewStub) findViewById(R.id.ksad_reward_apk_info_stub)).inflate();
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ksad_reward_apk_info_card_native_container);
        this.AI = viewGroup;
        viewGroup.setClickable(true);
        new h(this.AI, this);
        final KSFrameLayout kSFrameLayout = (KSFrameLayout) findViewById(R.id.ksad_reward_apk_info_card_root);
        kSFrameLayout.setRadius(getContext().getResources().getDimension(R.dimen.ksad_reward_apk_info_card_step_icon_radius));
        final float dimension = getContext().getResources().getDimension(R.dimen.ksad_reward_apk_info_card_height);
        kSFrameLayout.post(new bi() { // from class: com.kwad.components.ad.reward.presenter.g.b.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                kSFrameLayout.getHeight();
            }
        });
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.ksad_reward_apk_info_card_native_container);
        this.AI = viewGroup2;
        c cVar = new c(viewGroup2);
        this.AK = cVar;
        cVar.a(this.tM.mApkDownloadHelper);
        this.AK.a(this);
        this.AK.c(this.tM.mAdTemplate, false);
        e eVar = new e((KsAdWebView) findViewById(R.id.ksad_reward_apk_info_card_h5), this.AI, this.tM.mApkDownloadHelper, this);
        this.AJ = eVar;
        eVar.a(new f() { // from class: com.kwad.components.ad.reward.presenter.g.b.2
            @Override // com.kwad.components.ad.reward.n.f
            public final void i(String str, int i) {
                com.kwad.sdk.core.d.c.d("LaunchAppTaskPresenter", "onUpdateDownloadProgress downloadStatus: " + com.kwad.sdk.core.response.b.e.eM(b.this.tM.mAdTemplate).status);
                b.this.AK.j(str, i);
            }
        });
        this.AJ.a(this.tM.mAdTemplate, adBaseFrameLayout);
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        aa(true);
    }
}
