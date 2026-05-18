package com.kwad.components.ad.reward.presenter.platdetail.actionbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.ad.reward.e.g;
import com.kwad.components.ad.reward.n.h;
import com.kwad.components.ad.reward.n.r;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.ad.reward.widget.actionbar.ActionBarAppLandscape;
import com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortrait;
import com.kwad.components.ad.reward.widget.actionbar.ActionBarH5;
import com.kwad.components.core.t.x;
import com.kwad.components.core.video.m;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.b {

    @Nullable
    private ValueAnimator ff;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    /* renamed from: se, reason: collision with root package name */
    private RewardActionBarControl f6466se;
    private KsLogoView wm;
    private ActionBarAppLandscape yn;
    private ActionBarAppPortrait yo;
    private ActionBarH5 yp;
    private boolean yr;

    @Nullable
    private ViewGroup ys;

    @Nullable
    private ViewGroup yt;

    @Nullable
    private ViewGroup yu;
    private h yv;
    private boolean yw;
    private boolean yq = false;
    private final m wq = new m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.h
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            b.this.yw = true;
            if (!com.kwad.sdk.core.response.b.a.cW(b.this.mAdInfo) || b.this.yu == null) {
                return;
            }
            b.this.yu.setVisibility(8);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            b.this.yw = false;
            if (!com.kwad.sdk.core.response.b.a.cW(b.this.mAdInfo) || b.this.yu == null) {
                return;
            }
            b.this.yu.setVisibility(0);
        }
    };
    private RewardActionBarControl.b yx = new RewardActionBarControl.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.4
        @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.b
        public final void a(boolean z, a aVar) {
            b.this.yr = true;
            b.this.a(z, aVar);
        }
    };
    private g yy = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.5
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            b.this.yr = false;
            b.this.N(false);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void N(boolean z) {
        if (this.yq) {
            this.yq = false;
            this.wm.setVisibility(8);
            ViewGroup viewGroup = this.ys;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.yu;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            if (!com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
                if (z) {
                    h(this.yp, com.kwad.sdk.c.a.a.a(getContext(), 90.0f));
                    return;
                } else {
                    this.yp.setVisibility(8);
                    return;
                }
            }
            if (this.tM.mScreenOrientation == 1) {
                if (z) {
                    jo();
                    return;
                } else {
                    jp();
                    return;
                }
            }
            if (z) {
                ActionBarAppPortrait actionBarAppPortrait = this.yo;
                if (actionBarAppPortrait != null) {
                    h(actionBarAppPortrait, com.kwad.sdk.c.a.a.a(getContext(), 90.0f));
                    return;
                }
                return;
            }
            ActionBarAppPortrait actionBarAppPortrait2 = this.yo;
            if (actionBarAppPortrait2 != null) {
                actionBarAppPortrait2.setVisibility(8);
            }
        }
    }

    private void bl() {
        ValueAnimator valueAnimator = this.ff;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.ff.cancel();
        }
    }

    /* renamed from: do, reason: not valid java name */
    private void m99do() {
        if (com.kwad.sdk.core.response.b.a.cQ(this.mAdInfo)) {
            this.ys = (ViewGroup) findViewById(R.id.ksad_reward_jinniu_root);
        }
        this.wm.bh(this.mAdTemplate);
        com.kwad.components.ad.reward.g gVar = this.tM;
        this.mApkDownloadHelper = gVar.mApkDownloadHelper;
        RewardActionBarControl rewardActionBarControl = gVar.f6461se;
        this.f6466se = rewardActionBarControl;
        rewardActionBarControl.a(this.yx);
        this.tM.b(this.yy);
    }

    private void jm() {
        ViewStub viewStub = (ViewStub) findViewById(R.id.view_stub_action_bar_landscape);
        if (viewStub != null) {
            this.yn = (ActionBarAppLandscape) viewStub.inflate();
        } else {
            this.yn = (ActionBarAppLandscape) findViewById(R.id.ksad_video_play_bar_app_landscape);
        }
    }

    private void jn() {
        ViewStub viewStub = (ViewStub) findViewById(R.id.view_stub_action_bar);
        if (viewStub != null) {
            this.yo = (ActionBarAppPortrait) viewStub.inflate();
        } else {
            this.yo = (ActionBarAppPortrait) findViewById(R.id.ksad_video_play_bar_app_portrait);
        }
    }

    private void jo() {
        jn();
        g(this.yo, com.kwad.sdk.c.a.a.a(getContext(), 90.0f));
    }

    private void jp() {
        ActionBarAppPortrait actionBarAppPortrait = this.yo;
        if (actionBarAppPortrait != null) {
            actionBarAppPortrait.setVisibility(8);
        }
    }

    public final void O(boolean z) {
        com.kwad.sdk.core.adlog.c.b dS = new com.kwad.sdk.core.adlog.c.b().f(this.tM.mRootContainer.getTouchCoords()).dS(z ? 1 : 153);
        com.kwad.components.ad.reward.g gVar = this.tM;
        com.kwad.components.ad.reward.j.b.a(gVar.mAdTemplate, "native_id", (String) null, dS, gVar.mReportExtData);
        this.tM.sb.cW();
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdTemplate adTemplate = this.tM.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.tM.sc.a(this.wq);
        m99do();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.wm = (KsLogoView) findViewById(R.id.ksad_ad_label_play_bar);
        this.yp = (ActionBarH5) findViewById(R.id.ksad_video_play_bar_h5);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        RewardActionBarControl rewardActionBarControl = this.f6466se;
        if (rewardActionBarControl != null) {
            rewardActionBarControl.a((RewardActionBarControl.b) null);
        }
        this.tM.sc.b(this.wq);
        this.tM.c(this.yy);
        bl();
    }

    private void d(boolean z, a aVar) {
        this.yp.a(this.mAdTemplate, new ActionBarH5.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.10
            @Override // com.kwad.components.ad.reward.widget.actionbar.ActionBarH5.a
            public final void P(boolean z2) {
                b.this.O(z2);
            }
        });
        if (z) {
            g(this.yp, com.kwad.sdk.c.a.a.a(getContext(), 90.0f));
        } else {
            this.yp.setVisibility(0);
        }
        RewardActionBarControl.a(aVar, this.yp, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_DEFAULT);
    }

    private void f(final View view, int i) {
        bl();
        view.setVisibility(0);
        Interpolator create = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        ValueAnimator c = x.c(view, i, 0);
        this.ff = c;
        c.setInterpolator(create);
        this.ff.setDuration(500L);
        this.ff.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.11
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setVisibility(0);
            }
        });
        this.ff.start();
    }

    @Deprecated
    private void g(final View view, int i) {
        bl();
        view.setVisibility(0);
        ValueAnimator b = x.b(view, 0, i);
        this.ff = b;
        b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.ff.setDuration(500L);
        this.ff.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setVisibility(0);
            }
        });
        this.ff.start();
    }

    private void h(final View view, int i) {
        bl();
        view.setVisibility(0);
        ValueAnimator b = x.b(view, i, 0);
        this.ff = b;
        b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.ff.setDuration(300L);
        this.ff.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setVisibility(8);
            }
        });
        this.ff.start();
    }

    private void b(boolean z, a aVar) {
        jm();
        this.yn.a(this.mAdTemplate, this.mApkDownloadHelper, new ActionBarAppLandscape.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.8
            @Override // com.kwad.components.ad.reward.widget.actionbar.ActionBarAppLandscape.a
            public final void P(boolean z2) {
                b.this.O(z2);
            }
        });
        if (z) {
            g(this.yn, com.kwad.sdk.c.a.a.a(getContext(), 90.0f));
        } else {
            this.yn.setVisibility(0);
        }
        RewardActionBarControl.a(aVar, this.yn, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_DEFAULT);
    }

    private void c(boolean z, a aVar) {
        jn();
        this.yo.a(this.mAdTemplate, this.mApkDownloadHelper, new ActionBarAppPortrait.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.9
            @Override // com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortrait.a
            public final void P(boolean z2) {
                b.this.O(z2);
            }
        });
        if (z) {
            g(this.yo, com.kwad.sdk.c.a.a.a(getContext(), 90.0f));
        } else {
            this.yo.setVisibility(0);
        }
        RewardActionBarControl.a(aVar, this.yo, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_DEFAULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, a aVar) {
        ViewGroup viewGroup;
        if (this.yq) {
            return;
        }
        this.yq = true;
        this.wm.setVisibility(com.kwad.sdk.core.response.b.a.cW(this.mAdInfo) ? 8 : 0);
        getContext();
        final boolean z2 = !as.VD();
        if (com.kwad.sdk.core.response.b.a.bh(this.mAdInfo)) {
            if (this.yv == null) {
                h hVar = new h() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.6
                    @Override // com.kwad.components.ad.reward.n.h
                    public final int jq() {
                        return z2 ? R.id.ksad_common_app_card_land_stub : super.jq();
                    }
                };
                this.yv = hVar;
                hVar.a(new h.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.7
                    @Override // com.kwad.components.ad.reward.n.h.a
                    public final void jr() {
                        b.this.tM.a(1, b.this.getContext(), 29, 1);
                    }

                    @Override // com.kwad.components.ad.reward.n.h.a
                    public final void js() {
                        b.this.tM.a(1, b.this.getContext(), 30, 2);
                    }

                    @Override // com.kwad.components.ad.reward.n.h.a
                    public final void jt() {
                        b.this.tM.a(1, b.this.getContext(), 31, 2);
                    }

                    @Override // com.kwad.components.ad.reward.n.h.a
                    public final void ju() {
                        b.this.tM.a(1, b.this.getContext(), 32, 2);
                    }

                    @Override // com.kwad.components.ad.reward.n.h.a
                    public final void jv() {
                        b.this.tM.a(1, b.this.getContext(), 84, 2);
                    }

                    @Override // com.kwad.components.ad.reward.n.h.a
                    public final void jw() {
                        b.this.tM.a(1, b.this.getContext(), 53, 2);
                    }
                });
                this.yv.h((ViewGroup) getRootView());
                this.yv.b(r.a(this.mAdTemplate, this.mApkDownloadHelper));
            }
            this.yv.show();
            RewardActionBarControl.a(aVar, this.yv.hW(), RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_PLAYABLE_PORTRAIT);
            return;
        }
        if (com.kwad.sdk.core.response.b.a.cm(this.mAdInfo) == 1 && (viewGroup = this.ys) != null) {
            viewGroup.setVisibility(0);
            RewardActionBarControl.a(aVar, this.ys, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_JINNIU);
            return;
        }
        if (com.kwad.sdk.core.response.b.a.cW(this.mAdInfo)) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.ksad_reward_origin_live_root);
            this.yu = viewGroup2;
            if (viewGroup2 != null) {
                if (!this.yw) {
                    viewGroup2.setVisibility(0);
                }
                RewardActionBarControl.a(aVar, this.yu, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_ORIGIN_LIVE);
                return;
            }
        }
        if (com.kwad.sdk.core.response.b.a.cI(this.mAdTemplate)) {
            ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id.ksad_reward_live_subscribe_root);
            this.yt = viewGroup3;
            if (viewGroup3 != null) {
                Resources resources = viewGroup3.getResources();
                f(this.yt, (int) (resources.getDimension(R.dimen.ksad_live_subscribe_card_full_height) + resources.getDimension(R.dimen.ksad_live_subscribe_card_margin)));
                RewardActionBarControl.a(aVar, this.yt, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_LIVE_SUBSCRIBE);
                return;
            }
        }
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            if (this.tM.mScreenOrientation == 1) {
                b(z, aVar);
                return;
            } else {
                c(z, aVar);
                return;
            }
        }
        d(z, aVar);
    }
}
