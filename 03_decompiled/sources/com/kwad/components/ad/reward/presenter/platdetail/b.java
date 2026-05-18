package com.kwad.components.ad.reward.presenter.platdetail;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.bo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.b {
    private View xV;
    private View xW;
    private View xX;
    private View xY;
    private Animator yb;
    private Animator yc;
    private Animator yd;
    private bo yg;
    private bo yh;
    private final long xS = 1600;
    private final long xT = 3000;
    private final long xU = 5000;
    private boolean xZ = false;
    private boolean ya = false;
    private Animator ye = null;
    private long yf = 3000;
    private Interpolator yi = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
    private m jL = new m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.1
        private boolean yj = false;

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayPaused() {
            super.onMediaPlayPaused();
            b.this.xZ = true;
            com.kwad.sdk.core.d.c.d("RewardImagePlayerPresenter", "onMediaPlayPaused : ");
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            if (j2 < b.this.yf || this.yj) {
                return;
            }
            this.yj = true;
            b.this.jl();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            b.this.xZ = false;
            com.kwad.sdk.core.d.c.d("RewardImagePlayerPresenter", "onMediaPlayStart : ");
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlaying() {
            super.onMediaPlaying();
            b.this.xZ = false;
            com.kwad.sdk.core.d.c.d("RewardImagePlayerPresenter", "onMediaPlaying : ");
            if (b.this.ye == null || b.this.ye.isRunning()) {
                return;
            }
            b.this.ye.start();
            b.a(b.this, (Animator) null);
        }
    };

    public static /* synthetic */ View b(b bVar, View view) {
        bVar.xW = null;
        return null;
    }

    private void jj() {
        this.yg = new bo(getContext().getResources().getDimensionPixelSize(R.dimen.ksad_image_player_sweep_wave_width_start), getContext().getResources().getDimensionPixelSize(R.dimen.ksad_image_player_sweep_wave_height_start));
        this.yh = new bo(getContext().getResources().getDimensionPixelSize(R.dimen.ksad_image_player_sweep_wave_width_end), getContext().getResources().getDimensionPixelSize(R.dimen.ksad_image_player_sweep_wave_height_end));
    }

    private View jk() {
        ImageView imageView = new ImageView(getContext());
        imageView.setClickable(false);
        imageView.setFocusable(false);
        imageView.setFocusableInTouchMode(false);
        imageView.setLongClickable(false);
        imageView.setBackgroundColor(Color.parseColor("#222222"));
        imageView.setAlpha(0.2f);
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jl() {
        this.yb = b(this.xV, 1600L);
        this.yc = a(this.xX, this.xY);
        this.yd = c(this.xV, 1600L);
        this.yb.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                b.r(b.this.xW);
                b.b(b.this, (View) null);
                if (b.this.ya) {
                    return;
                }
                b bVar = b.this;
                bVar.a(bVar.yc);
            }
        });
        this.yc.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                b bVar = b.this;
                bVar.a(bVar.yd);
                b.r(b.this.xX);
                b.r(b.this.xY);
                b.c(b.this, (View) null);
                b.d(b.this, null);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                b.b(b.this, true);
            }
        });
        this.yd.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                b bVar = b.this;
                bVar.a(bVar.yd);
            }
        });
        a(this.yb);
    }

    private Animator q(View view) {
        if (this.yg == null || this.yh == null) {
            jj();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", -(com.kwad.sdk.c.a.a.getScreenHeight(getContext()) + ((this.yh.getHeight() + this.yg.getHeight()) / 2)));
        float Wn = this.yh.Wn() / this.yg.Wn();
        float Wo = this.yh.Wo() / this.yg.Wo();
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, Wn);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, Wo);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.8f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(3000L);
        animatorSet.playTogether(ofFloat2, ofFloat3, ofFloat, ofFloat4);
        animatorSet.setInterpolator(this.yi);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(View view) {
        if (view != null) {
            try {
                if (view.getParent() != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.sc.a(this.jL);
        FrameLayout T = this.tM.sc.lp().T(getContext());
        this.xV = T;
        if (T.getParent() != null) {
            return;
        }
        ((FrameLayout) findViewById(R.id.ksad_reward_play_layout)).addView(this.xV, -1, -1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = -this.yg.getHeight();
        ViewGroup viewGroup = (FrameLayout) findViewById(R.id.ksad_root_container);
        View jk = jk();
        this.xW = jk;
        viewGroup.addView(jk, -1, -1);
        View a2 = a(R.drawable.ksad_image_player_sweep1, viewGroup);
        this.xX = a2;
        viewGroup.addView(a2, layoutParams);
        View a3 = a(R.drawable.ksad_image_player_sweep2, viewGroup);
        this.xY = a3;
        viewGroup.addView(a3, layoutParams);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        jj();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.xV = null;
        com.kwad.components.ad.reward.m.b lp = this.tM.sc.lp();
        if (lp != null) {
            lp.release();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.xZ = true;
        Animator animator = this.yc;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.yb;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.yd;
        if (animator3 != null) {
            animator3.cancel();
        }
        this.tM.sc.b(this.jL);
    }

    public static /* synthetic */ Animator a(b bVar, Animator animator) {
        bVar.ye = null;
        return null;
    }

    public static /* synthetic */ View c(b bVar, View view) {
        bVar.xX = null;
        return null;
    }

    public static /* synthetic */ View d(b bVar, View view) {
        bVar.xY = null;
        return null;
    }

    private Animator c(View view, long j) {
        Animator b = b(view, 1600L);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f);
        ofFloat.setDuration(5000L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(b, ofFloat);
        animatorSet.setDuration(1600L);
        return animatorSet;
    }

    public static /* synthetic */ boolean b(b bVar, boolean z) {
        bVar.ya = true;
        return true;
    }

    private View a(@DrawableRes int i, ViewGroup viewGroup) {
        ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.ksad_image_player_sweep, viewGroup, false);
        imageView.setImageDrawable(getContext().getResources().getDrawable(i));
        return imageView;
    }

    private Animator b(View view, long j) {
        float[] fArr = {1.0f, 1.106f, 1.0f, 1.106f, 1.0f};
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", fArr);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", fArr);
        AnimatorSet animatorSet = new AnimatorSet();
        View view2 = this.xW;
        if (view2 != null) {
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, "alpha", 0.2f, 0.0f));
        } else {
            animatorSet.playTogether(ofFloat, ofFloat2);
        }
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(this.yi);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@NonNull Animator animator) {
        if (!this.xZ) {
            animator.start();
        } else {
            this.ye = animator;
        }
    }

    private Animator a(View view, View view2) {
        Animator q = q(view);
        Animator q2 = q(view2);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f);
        ofFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, q2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(q, animatorSet);
        return animatorSet2;
    }
}
