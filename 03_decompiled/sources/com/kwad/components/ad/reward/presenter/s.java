package com.kwad.components.ad.reward.presenter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.ad.l.b;
import com.kwad.components.ad.reward.presenter.RewardPreEndCardPresenter;
import com.kwad.components.core.j.a;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.webview.jshandler.y;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class s extends b implements com.kwad.components.ad.reward.e.g, a.InterfaceC0720a, y.b {
    private List<com.kwad.components.core.j.c> bO;

    @Nullable
    private com.kwad.components.ad.reward.d sh;
    private ImageView vX;
    private View wY;
    private KsLogoView wZ;
    private DetailVideoView xa;
    private int xb;
    private View xc;
    private FrameLayout xd;
    private Animator xe;
    private Animator xf;
    private Animator xg;
    private AdTemplate xh;
    private boolean xp;

    @RewardPreEndCardPresenter.PreEndPageStatus
    private int wX = 1;
    private long xi = 500;
    private long xj = 50;
    private float xk = 1.2254902f;
    private float xl = 0.80472106f;
    private float xm = 0.0f;
    private boolean xn = false;
    private long showTime = -1;
    private long xo = -1;
    private com.kwad.components.core.video.m jL = new com.kwad.components.core.video.m() { // from class: com.kwad.components.ad.reward.presenter.s.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            s.this.k(j2);
        }
    };
    private com.kwad.sdk.core.webview.d.a.a fa = new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.reward.presenter.s.5
        @Override // com.kwad.sdk.core.webview.d.a.a
        public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
            if (aVar == null || com.kwad.sdk.core.response.b.e.b(s.this.mAdTemplate, aVar.creativeId, aVar.adStyle)) {
                s.this.tM.sb.cW();
                return;
            }
            com.kwad.components.core.j.c a2 = com.kwad.components.ad.reward.g.a((List<com.kwad.components.core.j.c>) s.this.bO, aVar.creativeId);
            if (a2 != null) {
                s.this.tM.a(a2);
            }
        }
    };

    private boolean K(boolean z) {
        int b = b(iZ());
        ab(b);
        com.kwad.components.ad.reward.d dVar = this.sh;
        boolean aW = dVar != null ? dVar.aW() : false;
        com.kwad.sdk.core.d.c.d("RewardPreEndCardPresenter", "webLoadSuccess: " + aW);
        if (!aW) {
            return false;
        }
        int a2 = a(iZ());
        float f = -b;
        this.xm = f;
        Animator a3 = a(true, f, a2, true, z);
        this.xe = a3;
        a3.start();
        Animator iY = iY();
        this.xg = iY;
        iY.start();
        this.wX = 2;
        return true;
    }

    private void L(boolean z) {
        Animator a2 = a(false, (iZ() - ja()) + this.xm, a(ja()), false, z);
        this.xf = a2;
        a2.start();
        com.kwad.sdk.core.local.a.LS();
        com.kwad.sdk.core.local.a.cB(this.xh);
        this.wX = 3;
        com.kwad.components.ad.reward.d dVar = this.sh;
        if (dVar != null) {
            dVar.gB();
        }
    }

    private void ab(int i) {
        ViewGroup.LayoutParams layoutParams = this.wY.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.height = i;
            layoutParams2.bottomMargin = -i;
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, i);
            layoutParams3.height = i;
            layoutParams3.bottomMargin = -i;
            this.wY.setLayoutParams(layoutParams3);
        }
    }

    private void f(List<AdTemplate> list) {
        com.kwad.components.ad.reward.d dVar = new com.kwad.components.ad.reward.d(list, this.tM.mReportExtData, this);
        this.sh = dVar;
        this.tM.sh = dVar;
        dVar.setShowLandingPage(com.kwad.sdk.core.response.b.b.cZ(this.mAdTemplate));
        this.sh.a(this.fa);
        com.kwad.components.ad.reward.d dVar2 = this.sh;
        FrameLayout frameLayout = this.xd;
        com.kwad.components.ad.reward.g gVar = this.tM;
        dVar2.a(frameLayout, gVar.mRootContainer, this.mAdTemplate, gVar.mApkDownloadHelper, gVar.mScreenOrientation);
        com.kwad.sdk.core.d.c.d("RewardPreEndCardPresenter", "startPreloadWebView");
        this.sh.a(new b.InterfaceC0660b() { // from class: com.kwad.components.ad.reward.presenter.s.2
            @Override // com.kwad.components.ad.l.b.InterfaceC0660b
            public final void jb() {
                com.kwad.sdk.core.d.c.d("RewardPreEndCardPresenter", "onPreloadSuccess");
                s.this.tM.sK = true;
            }
        });
    }

    private Animator iY() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.xc, "alpha", 255.0f, 0.0f);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        ofFloat.setDuration(200L);
        return ofFloat;
    }

    private float iZ() {
        return com.kwad.sdk.c.a.a.j(getActivity()) / this.xk;
    }

    private float ja() {
        return com.kwad.sdk.c.a.a.j(getActivity()) / this.xl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(long j) {
        AdTemplate adTemplate = this.xh;
        if (adTemplate == null || this.xp) {
            return;
        }
        if (this.showTime <= 0) {
            this.showTime = com.kwad.sdk.core.response.b.b.cW(adTemplate);
            this.xo = com.kwad.sdk.core.response.b.b.cV(this.xh) + this.showTime;
        }
        long j2 = this.showTime;
        if (j2 > 0 && !this.xn && j > j2) {
            this.xp = !K(true);
            com.kwad.sdk.core.d.c.d("RewardPreEndCardPresenter", "showError: " + this.xp);
            if (this.xp) {
                return;
            } else {
                this.xn = true;
            }
        }
        boolean z = this.wX == 3;
        long j3 = this.xo;
        if (j3 <= 0 || z || j <= j3) {
            return;
        }
        L(true);
    }

    @Override // com.kwad.components.core.webview.jshandler.y.b
    public final void W(AdTemplate adTemplate) {
        com.kwad.components.core.j.c cVar = new com.kwad.components.core.j.c(adTemplate, com.kwad.components.core.j.e.AGGREGATION);
        com.kwad.components.ad.reward.g gVar = this.tM;
        if (gVar != null) {
            gVar.b(cVar);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.sc.a(this.jL);
        this.tM.b((com.kwad.components.ad.reward.e.g) this);
        this.tM.a(this);
        this.xb = com.kwad.sdk.c.a.a.N(this.xa);
        com.kwad.sdk.c.a.a.q(this.xa, 49);
        this.wZ.bh(this.mAdTemplate);
    }

    @Override // com.kwad.components.ad.reward.e.g
    public final void cX() {
        int i;
        if (this.xh == null || (i = this.wX) == 3) {
            return;
        }
        if (i == 1) {
            K(false);
            L(false);
        } else if (i == 2) {
            L(true);
        }
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void e(@Nullable List<com.kwad.components.core.j.c> list) {
        com.kwad.sdk.core.d.c.d("RewardPreEndCardPresenter", "onInnerAdLoad: " + list);
        if (list == null || list.size() == 0) {
            return;
        }
        this.xh = list.get(0).getAdTemplate();
        this.bO = list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mAdTemplate);
        arrayList.addAll(com.kwad.components.core.j.c.q(list));
        f(arrayList);
    }

    @Override // com.kwad.components.ad.reward.e.g
    public final int getPriority() {
        return 0;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.wY = findViewById(R.id.ksad_middle_end_card);
        this.xa = (DetailVideoView) findViewById(R.id.ksad_video_player);
        this.wZ = (KsLogoView) findViewById(R.id.ksad_splash_logo_container);
        this.vX = (ImageView) findViewById(R.id.ksad_blur_video_cover);
        this.xc = findViewById(R.id.ksad_play_web_card_webView);
        this.xd = (FrameLayout) findViewById(R.id.ksad_middle_end_card_webview_container);
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void onError(int i, String str) {
        com.kwad.sdk.core.d.c.w("RewardPreEndCardPresenter", "onError : msg " + str);
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void onRequestResult(int i) {
        com.kwad.sdk.core.d.c.w("RewardPreEndCardPresenter", "onRequestResult : adNumber " + i);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.ad.reward.g gVar = this.tM;
        gVar.sK = false;
        gVar.sc.b(this.jL);
        this.tM.c(this);
        this.tM.b((a.InterfaceC0720a) this);
        com.kwad.components.ad.reward.d dVar = this.sh;
        if (dVar != null) {
            dVar.nP();
        }
        Animator animator = this.xg;
        if (animator != null) {
            animator.cancel();
        }
        DetailVideoView detailVideoView = this.xa;
        if (detailVideoView != null) {
            com.kwad.sdk.c.a.a.q(detailVideoView, this.xb);
        }
        Animator animator2 = this.xe;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.xg = null;
        this.xe = null;
    }

    private int b(float f) {
        return (int) (f + getContext().getResources().getDimensionPixelSize(R.dimen.ksad_reward_middle_end_card_logo_view_height) + getContext().getResources().getDimensionPixelSize(R.dimen.ksad_reward_middle_end_card_logo_view_margin_bottom));
    }

    private Animator a(boolean z, float f, int i, boolean z2, boolean z3) {
        ValueAnimator ofFloat;
        com.kwad.sdk.core.d.c.d("RewardPreEndCardPresenter", "getUpAnimator: translationY0: " + f + ", videoTargetHeight: " + i);
        if (z) {
            ofFloat = ObjectAnimator.ofFloat(this.wY, "translationY", f);
        } else {
            int height = this.wY.getHeight();
            final ViewGroup.LayoutParams layoutParams = this.wY.getLayoutParams();
            ofFloat = ValueAnimator.ofFloat(height, Math.abs(f));
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.s.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    layoutParams.height = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    s.this.wY.setLayoutParams(layoutParams);
                }
            });
        }
        ObjectAnimator ofFloat2 = z2 ? ObjectAnimator.ofFloat(this.wZ, "alpha", 0.0f, 255.0f) : null;
        final ViewGroup.LayoutParams layoutParams2 = this.vX.getLayoutParams();
        ValueAnimator a2 = this.xa.a(this.mAdTemplate, i, new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.s.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                if (layoutParams3 != null) {
                    layoutParams3.height = intValue;
                    s.this.vX.setLayoutParams(layoutParams2);
                }
            }
        });
        long j = z3 ? this.xi : this.xj;
        Interpolator create = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(create);
        if (ofFloat2 != null) {
            if (z3) {
                animatorSet.playTogether(ofFloat, ofFloat2, a2);
            } else {
                animatorSet.playTogether(ofFloat, ofFloat2);
            }
        } else if (z3) {
            animatorSet.playTogether(ofFloat, a2);
        } else {
            animatorSet.playTogether(ofFloat);
        }
        return animatorSet;
    }

    private int a(float f) {
        return (int) (com.kwad.sdk.c.a.a.k(getActivity()) - f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(com.kwad.components.ad.reward.e.g gVar) {
        return getPriority() - gVar.getPriority();
    }
}
