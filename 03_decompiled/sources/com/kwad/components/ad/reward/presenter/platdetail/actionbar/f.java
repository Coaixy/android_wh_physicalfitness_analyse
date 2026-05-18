package com.kwad.components.ad.reward.presenter.platdetail.actionbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.e.g;
import com.kwad.components.ad.reward.k.q;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.t.x;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.ai;
import com.kwad.components.core.webview.jshandler.ak;
import com.kwad.components.core.webview.jshandler.al;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends com.kwad.components.ad.reward.presenter.b {

    @Nullable
    private KsAdWebView eU;
    private al.a eV;
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private az eZ;
    private ValueAnimator ff;
    private ValueAnimator fg;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private String mUrl;

    /* renamed from: se, reason: collision with root package name */
    private RewardActionBarControl f6467se;
    private KsLogoView wm;
    private boolean yT;
    private long yU;
    private int eY = -1;
    private RewardActionBarControl.d yB = new RewardActionBarControl.d() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.1
        @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.d
        public final boolean f(a aVar) {
            f fVar = f.this;
            fVar.yT = fVar.f(aVar);
            return f.this.yT;
        }
    };
    private g mPlayEndPageListener = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.2
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            f.this.release();
        }
    };
    private com.kwad.sdk.core.webview.d.a.a fa = new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.3
        @Override // com.kwad.sdk.core.webview.d.a.a
        public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
            f.this.tM.sb.cW();
        }
    };
    private al.b fb = new al.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.5
        @Override // com.kwad.components.core.webview.jshandler.al.b
        public final void a(al.a aVar) {
            f.this.eV = aVar;
            f.this.eU.setTranslationY(aVar.height + aVar.bottomMargin);
        }
    };
    private ak.b fc = new ak.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.6
        @Override // com.kwad.components.core.webview.jshandler.ak.b
        public final void a(ak.a aVar) {
            f.this.yT = false;
            f.this.bj();
        }
    };
    private as.b fe = new as.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.7
        @Override // com.kwad.components.core.webview.jshandler.as.b
        public final void a(as.a aVar) {
            f.this.eY = aVar.status;
            long elapsedRealtime = SystemClock.elapsedRealtime() - f.this.yU;
            com.kwad.sdk.core.d.c.i("RewardActionBarWeb", "load time:" + elapsedRealtime + ", pageStatus: " + f.this.eY);
            if (f.this.eY == 1) {
                com.kwad.components.core.p.a.vK().i(f.this.tM.mAdTemplate, elapsedRealtime);
            } else {
                com.kwad.components.ad.reward.monitor.d.a(f.this.tM.mAdTemplate, f.this.tM.sr, "play_card", com.kwad.sdk.core.response.b.b.cQ(f.this.tM.mAdTemplate), System.currentTimeMillis() - f.this.eU.getLoadTime(), 3);
            }
            if (f.this.tM.gT()) {
                return;
            }
            f.this.f6467se.jx();
        }
    };

    private void X(AdTemplate adTemplate) {
        KsLogoView ksLogoView;
        if (!com.kwad.sdk.core.response.b.a.cQ(com.kwad.sdk.core.response.b.e.eM(adTemplate)) || com.kwad.sdk.utils.as.isOrientationPortrait() || (ksLogoView = this.wm) == null) {
            return;
        }
        ksLogoView.setVisibility(0);
    }

    private void bc() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(this.tM.mAdTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        com.kwad.components.ad.reward.g gVar = this.tM;
        bVar2.mScreenOrientation = gVar.mScreenOrientation;
        AdBaseFrameLayout adBaseFrameLayout = gVar.mRootContainer;
        bVar2.baX = adBaseFrameLayout;
        bVar2.ads = adBaseFrameLayout;
        bVar2.acz = this.eU;
    }

    private void bd() {
        this.eY = -1;
        be();
        this.eU.setBackgroundColor(0);
        this.eU.getBackground().setAlpha(0);
        this.eU.setVisibility(4);
        this.eU.setClientConfig(this.eU.getClientConfig().fm(this.tM.mAdTemplate).b(jB()));
        this.yU = SystemClock.elapsedRealtime();
        this.mUrl = com.kwad.sdk.core.response.b.b.cQ(this.tM.mAdTemplate);
        com.kwad.sdk.core.d.c.d("RewardActionBarWeb", "startPreloadWebView url: " + this.mUrl);
        com.kwad.components.ad.reward.g gVar = this.tM;
        com.kwad.components.ad.reward.monitor.d.a(gVar.mAdTemplate, gVar.sr, "play_card", this.mUrl);
        this.eU.loadUrl(this.mUrl);
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void be() {
        bf();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.eU);
        this.eW = aVar;
        a(aVar);
        this.eU.addJavascriptInterface(this.eW, "KwaiAd");
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    private void bi() {
        X(this.tM.mAdTemplate);
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yw();
        }
        this.eU.setVisibility(0);
        az azVar2 = this.eZ;
        if (azVar2 != null) {
            azVar2.yx();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bj() {
        if (this.eU.getVisibility() != 0) {
            return;
        }
        if (this.eV == null) {
            bk();
            return;
        }
        bl();
        KsAdWebView ksAdWebView = this.eU;
        al.a aVar = this.eV;
        ValueAnimator c = x.c(ksAdWebView, 0, aVar.height + aVar.bottomMargin);
        this.fg = c;
        c.setInterpolator(new DecelerateInterpolator(2.0f));
        this.fg.setDuration(300L);
        this.fg.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                f.this.eU.setVisibility(4);
                if (f.this.eZ != null) {
                    f.this.eZ.yz();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (f.this.eZ != null) {
                    f.this.eZ.yy();
                }
            }
        });
        this.fg.start();
    }

    private void bk() {
        if (this.eU.getVisibility() != 0) {
            return;
        }
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yy();
        }
        this.eU.setVisibility(4);
        az azVar2 = this.eZ;
        if (azVar2 != null) {
            azVar2.yz();
        }
    }

    private void bl() {
        ValueAnimator valueAnimator = this.ff;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.ff.cancel();
        }
        ValueAnimator valueAnimator2 = this.fg;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.fg.cancel();
        }
    }

    private void bm() {
        int i = this.eY;
        com.kwad.sdk.core.d.c.w("RewardActionBarWeb", "show webCard fail, reason: " + (i == -1 ? "timeout" : i != 1 ? "h5error" : "others"));
    }

    /* renamed from: do, reason: not valid java name */
    private void m100do() {
        if (this.eU == null || !com.kwad.sdk.core.response.b.b.cS(this.tM.mAdTemplate)) {
            return;
        }
        this.mApkDownloadHelper = this.tM.mApkDownloadHelper;
        bc();
        bd();
        this.tM.b(this.mPlayEndPageListener);
    }

    private KsAdWebView.e jB() {
        return new KsAdWebView.e() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.4
            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageFinished() {
                com.kwad.components.ad.reward.monitor.d.a(f.this.tM.sr, "play_card", f.this.mUrl, System.currentTimeMillis() - f.this.eU.getLoadTime());
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onReceivedHttpError(int i, String str, String str2) {
                com.kwad.components.ad.reward.monitor.d.a(f.this.tM.mAdTemplate, f.this.tM.sr, "play_card", com.kwad.sdk.core.response.b.b.cQ(f.this.tM.mAdTemplate), System.currentTimeMillis() - f.this.eU.getLoadTime(), 2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        this.eY = -1;
        KsAdWebView ksAdWebView = this.eU;
        if (ksAdWebView != null) {
            ksAdWebView.setVisibility(8);
        }
        bf();
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.reward.monitor.d.a(this.tM.sr, "play_card");
        RewardActionBarControl rewardActionBarControl = this.tM.f6461se;
        this.f6467se = rewardActionBarControl;
        rewardActionBarControl.a(this.yB);
        m100do();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.eU = (KsAdWebView) findViewById(R.id.ksad_play_web_card_webView);
        this.wm = (KsLogoView) findViewById(R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        RewardActionBarControl rewardActionBarControl = this.f6467se;
        if (rewardActionBarControl != null) {
            rewardActionBarControl.a((RewardActionBarControl.d) null);
        }
        this.tM.c(this.mPlayEndPageListener);
        bl();
        release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(a aVar) {
        KsAdWebView ksAdWebView = this.eU;
        if (ksAdWebView == null) {
            return false;
        }
        if (ksAdWebView.getVisibility() == 0) {
            return true;
        }
        if (this.eY == 1) {
            g(aVar);
            return true;
        }
        bm();
        return false;
    }

    private void g(final a aVar) {
        if (this.eV == null) {
            bi();
            return;
        }
        X(this.tM.mAdTemplate);
        bl();
        this.eU.setVisibility(0);
        KsAdWebView ksAdWebView = this.eU;
        al.a aVar2 = this.eV;
        ValueAnimator c = x.c(ksAdWebView, aVar2.height + aVar2.bottomMargin, 0);
        this.ff = c;
        c.setInterpolator(new DecelerateInterpolator(2.0f));
        this.ff.setDuration(500L);
        this.ff.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (f.this.eZ != null) {
                    f.this.eZ.yx();
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a(RewardActionBarControl.ShowActionBarResult.SHOW_H5_SUCCESS, f.this.eU);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (f.this.eZ != null) {
                    f.this.eZ.yw();
                }
            }
        });
        this.ff.start();
    }

    private void a(com.kwad.components.core.webview.a aVar) {
        aVar.a(new ac(this.eX, this.mApkDownloadHelper, this.fa, (byte) 0));
        aVar.a(new com.kwad.components.core.webview.tachikoma.b.f());
        aVar.a(new q(this.eX, this.mApkDownloadHelper, this.tM, -1L, this.fa, null));
        aVar.a(new af(this.eX));
        aVar.a(new ai(this.eX));
        aVar.a(new ae(this.eX));
        aVar.a(new al(this.eX, this.fb));
        aVar.a(new as(this.fe, com.kwad.sdk.core.response.b.b.cQ(this.tM.mAdTemplate)));
        az azVar = new az();
        this.eZ = azVar;
        aVar.a(azVar);
        aVar.a(new bc(this.eX, this.mApkDownloadHelper));
        aVar.a(new ak(this.fc));
        aVar.a(new am(this.eX));
        aVar.b(new o(this.eX));
        aVar.b(new n(this.eX));
        aVar.a(new com.kwad.components.ad.reward.i.b(getContext(), this.tM.mAdTemplate, PlayableSource.ACTIONBAR_CLICK));
    }
}
