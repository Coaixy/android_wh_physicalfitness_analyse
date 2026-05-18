package com.kwad.components.ad.draw.presenter.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.kwad.components.ad.draw.presenter.b.a;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.t.x;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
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
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.draw.b.a {
    private ViewGroup dU;
    private KsAdWebView eU;
    private al.a eV;
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private az eZ;
    private ValueAnimator ff;
    private ValueAnimator fg;
    private AdTemplate mAdTemplate;
    private d mApkDownloadHelper;
    private int eY = -1;
    private l mVideoPlayStateListener = new m() { // from class: com.kwad.components.ad.draw.presenter.b.c.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            c.this.release();
        }
    };
    private a.b eP = new a.b() { // from class: com.kwad.components.ad.draw.presenter.b.c.2
        @Override // com.kwad.components.ad.draw.presenter.b.a.b
        public final boolean aW() {
            return c.this.bg();
        }
    };
    private com.kwad.sdk.core.webview.d.a.a fa = new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.draw.presenter.b.c.3
        @Override // com.kwad.sdk.core.webview.d.a.a
        public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
            if (c.this.dG.f1do != null) {
                c.this.dG.f1do.onAdClicked();
            }
        }
    };
    private al.b fb = new al.b() { // from class: com.kwad.components.ad.draw.presenter.b.c.4
        @Override // com.kwad.components.core.webview.jshandler.al.b
        public final void a(al.a aVar) {
            c.this.eV = aVar;
            c.this.eU.setTranslationY(aVar.height + aVar.bottomMargin);
        }
    };
    private ak.b fc = new ak.b() { // from class: com.kwad.components.ad.draw.presenter.b.c.5
        @Override // com.kwad.components.core.webview.jshandler.ak.b
        public final void a(ak.a aVar) {
            c.this.bj();
        }
    };
    private as.b fe = new as.b() { // from class: com.kwad.components.ad.draw.presenter.b.c.6
        @Override // com.kwad.components.core.webview.jshandler.as.b
        public final void a(as.a aVar) {
            c.this.eY = aVar.status;
            com.kwad.sdk.core.d.c.i("DrawPlayWebCard", "updatePageStatus mPageState: " + aVar);
        }
    };

    private void bc() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(this.dG.mAdTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        bVar2.mScreenOrientation = 0;
        AdBaseFrameLayout adBaseFrameLayout = this.dG.mRootContainer;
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
        this.eU.loadUrl(com.kwad.sdk.core.response.b.b.cQ(this.mAdTemplate));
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bg() {
        if (this.eY == 1) {
            bh();
            return true;
        }
        bm();
        return false;
    }

    private void bh() {
        if (this.eV == null) {
            bi();
            return;
        }
        bl();
        this.dU.setVisibility(8);
        this.eU.setVisibility(0);
        KsAdWebView ksAdWebView = this.eU;
        al.a aVar = this.eV;
        ValueAnimator c = x.c(ksAdWebView, aVar.height + aVar.bottomMargin, 0);
        this.ff = c;
        c.setInterpolator(new DecelerateInterpolator(2.0f));
        this.ff.setDuration(300L);
        this.ff.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.b.c.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (c.this.eZ != null) {
                    c.this.eZ.yx();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (c.this.eZ != null) {
                    c.this.eZ.yw();
                }
            }
        });
        this.ff.start();
    }

    private void bi() {
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yw();
        }
        this.dU.setVisibility(8);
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
        this.fg.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.b.c.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                c.this.eU.setVisibility(4);
                c.this.dU.setVisibility(0);
                if (c.this.eZ != null) {
                    c.this.eZ.yz();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (c.this.eZ != null) {
                    c.this.eZ.yy();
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
        this.dU.setVisibility(0);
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
        com.kwad.sdk.core.d.c.w("DrawPlayWebCard", "show webCard fail, reason: " + (i == -1 ? "timeout" : i != 1 ? "h5error" : "others"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        this.eY = -1;
        this.eU.setVisibility(8);
        bf();
    }

    @Override // com.kwad.components.ad.draw.b.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.draw.b.b bVar = this.dG;
        this.mAdTemplate = bVar.mAdTemplate;
        bVar.dL.a(this.eP);
        com.kwad.components.ad.draw.b.b bVar2 = this.dG;
        this.mApkDownloadHelper = bVar2.mApkDownloadHelper;
        bVar2.dI.b(this.mVideoPlayStateListener);
        bc();
        bd();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.dU = (ViewGroup) findViewById(R.id.ksad_ad_normal_container);
        this.eU = (KsAdWebView) findViewById(R.id.ksad_play_web_card_webView);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.dG.dL.a((a.b) null);
        this.dG.dI.a(this.mVideoPlayStateListener);
        bl();
        release();
    }

    private void a(com.kwad.components.core.webview.a aVar) {
        aVar.a(new ac(this.eX, this.mApkDownloadHelper, this.fa, (byte) 0));
        aVar.a(new z(this.eX, this.mApkDownloadHelper, this.fa));
        aVar.a(new af(this.eX));
        aVar.a(new ai(this.eX));
        aVar.a(new ae(this.eX));
        aVar.a(new al(this.eX, this.fb));
        aVar.a(new as(this.fe, com.kwad.sdk.core.response.b.b.cQ(this.mAdTemplate)));
        az azVar = new az();
        this.eZ = azVar;
        aVar.a(azVar);
        aVar.a(new bc(this.eX, this.mApkDownloadHelper));
        aVar.a(new ak(this.fc));
        aVar.a(new am(this.eX));
        aVar.b(new o(this.eX));
        aVar.b(new n(this.eX));
    }
}
