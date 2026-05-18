package com.kwad.components.ad.reward.presenter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.core.t.x;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class t extends b implements View.OnClickListener, com.kwad.components.ad.reward.e.o, com.kwad.sdk.core.g.b {
    private com.kwad.sdk.core.g.d hf;
    private Vibrator hh;
    private TextView kA;

    @Nullable
    private Animator kB;
    private ViewGroup kt;
    private TextView ku;
    private TextView kv;
    private ImageView kw;
    private FrameLayout kx;
    private ImageView ky;
    private FrameLayout kz;
    private com.kwad.components.ad.reward.e.g mPlayEndPageListener = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.reward.presenter.t.1
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            if (t.this.kt != null) {
                t.this.kt.setVisibility(8);
            }
            if (t.this.kz != null) {
                t.this.kz.setVisibility(8);
            }
            if (t.this.hf != null) {
                t.this.hf.cb(t.this.getContext());
            }
            if (t.this.kB != null) {
                t.this.kB.cancel();
                t.this.kB = null;
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void du() {
        /*
            r9 = this;
            int r0 = com.kwad.sdk.R.id.ksad_root_container
            android.view.View r0 = r9.findViewById(r0)
            com.kwad.sdk.core.view.AdBaseFrameLayout r0 = (com.kwad.sdk.core.view.AdBaseFrameLayout) r0
            android.content.Context r1 = r9.getContext()
            int r2 = com.kwad.sdk.R.layout.ksad_shake_center
            r3 = 0
            android.view.View r1 = com.kwad.sdk.wrapper.m.a(r1, r2, r0, r3)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r9.kt = r1
            r1.setVisibility(r3)
            android.view.ViewGroup r1 = r9.kt
            android.content.res.Resources r1 = r1.getResources()
            r2 = 1
            com.kwad.components.ad.reward.g r4 = r9.tM     // Catch: java.lang.Throwable -> L33
            com.kwad.sdk.core.response.model.AdTemplate r4 = r4.mAdTemplate     // Catch: java.lang.Throwable -> L33
            com.kwad.sdk.core.response.model.AdInfo r4 = com.kwad.sdk.core.response.b.e.eM(r4)     // Catch: java.lang.Throwable -> L33
            int r4 = com.kwad.sdk.core.response.b.a.bj(r4)     // Catch: java.lang.Throwable -> L33
            r5 = 8
            if (r4 != r5) goto L37
            r4 = r2
            goto L38
        L33:
            r4 = move-exception
            com.kwad.sdk.core.d.c.printStackTrace(r4)
        L37:
            r4 = r3
        L38:
            int r5 = com.kwad.sdk.R.dimen.ksad_reward_shake_tips_icon_marginLeft
            int r5 = r1.getDimensionPixelSize(r5)
            com.kwad.components.ad.reward.g r6 = r9.tM
            int r6 = r6.mScreenOrientation
            r7 = 1112014848(0x42480000, float:50.0)
            if (r6 != r2) goto L56
            int r6 = com.kwad.sdk.R.dimen.ksad_reward_shake_tips_icon_marginBottom
            int r6 = r1.getDimensionPixelSize(r6)
            android.content.Context r8 = r9.getContext()
            int r8 = com.kwad.sdk.c.a.a.a(r8, r7)
            int r6 = r6 + r8
            goto L65
        L56:
            if (r4 == 0) goto L5f
            int r6 = com.kwad.sdk.R.dimen.ksad_reward_shake_tips_icon_live_shop_marginBottom
            int r6 = r1.getDimensionPixelSize(r6)
            goto L65
        L5f:
            int r6 = com.kwad.sdk.R.dimen.ksad_reward_shake_tips_icon_marginBottom
            int r6 = r1.getDimensionPixelSize(r6)
        L65:
            com.kwad.components.ad.reward.g r8 = r9.tM
            int r8 = r8.mScreenOrientation
            if (r8 != r2) goto L7b
            int r2 = com.kwad.sdk.R.dimen.ksad_reward_shake_tips_title_marginBottom
            int r2 = r1.getDimensionPixelSize(r2)
            android.content.Context r4 = r9.getContext()
            int r4 = com.kwad.sdk.c.a.a.a(r4, r7)
            int r2 = r2 + r4
            goto L8a
        L7b:
            if (r4 == 0) goto L84
            int r2 = com.kwad.sdk.R.dimen.ksad_reward_shake_tips_title_live_shop_marginBottom
            int r2 = r1.getDimensionPixelSize(r2)
            goto L8a
        L84:
            int r2 = com.kwad.sdk.R.dimen.ksad_reward_shake_tips_title_marginBottom
            int r2 = r1.getDimensionPixelSize(r2)
        L8a:
            int r4 = com.kwad.sdk.R.dimen.ksad_reward_shake_tips_height
            int r1 = r1.getDimensionPixelSize(r4)
            android.content.Context r4 = r9.getContext()
            int r7 = com.kwad.sdk.R.layout.ksad_shake_tips_title
            android.view.View r3 = com.kwad.sdk.wrapper.m.a(r4, r7, r0, r3)
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r9.kz = r3
            int r4 = com.kwad.sdk.R.id.ksad_shake_tips_label
            android.view.View r3 = r3.findViewById(r4)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r9.kA = r3
            android.widget.FrameLayout r3 = r9.kz
            r4 = 4
            r3.setVisibility(r4)
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r4 = -2
            r3.<init>(r4, r1)
            r3.leftMargin = r5
            r3.bottomMargin = r2
            r1 = 83
            r3.gravity = r1
            android.widget.FrameLayout r1 = r9.kz
            r0.addView(r1, r3)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r1.<init>(r4, r4)
            r2 = 17
            r1.gravity = r2
            android.view.ViewGroup r2 = r9.kt
            r0.addView(r2, r1)
            com.kwad.components.ad.reward.g r1 = r9.tM
            com.kwad.sdk.core.response.model.AdTemplate r1 = r1.mAdTemplate
            r2 = 185(0xb9, float:2.59E-43)
            r3 = 0
            com.kwad.sdk.core.adlog.c.b(r1, r2, r3)
            android.view.ViewGroup r1 = r9.kt
            com.kwad.components.ad.reward.presenter.t$6 r2 = new com.kwad.components.ad.reward.presenter.t$6
            r2.<init>()
            r1.post(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.reward.presenter.t.du():void");
    }

    private void initView() {
        this.ku = (TextView) this.kt.findViewById(R.id.ksad_shake_center_title);
        this.kv = (TextView) this.kt.findViewById(R.id.ksad_shake_center_sub_title);
        this.kw = (ImageView) this.kt.findViewById(R.id.ksad_shake_center_icon);
        this.kx = (FrameLayout) this.kt.findViewById(R.id.ksad_shake_center_circle_area);
        this.ky = (ImageView) this.kt.findViewById(R.id.ksad_shake_center_circle_area_bg);
        this.ku.setOnClickListener(this);
        this.kv.setOnClickListener(this);
        this.kx.setOnClickListener(this);
        this.kA.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
        this.tM.a(this);
        this.tM.b(this.mPlayEndPageListener);
        du();
        initView();
        a(eM);
        float em = com.kwad.sdk.core.response.b.b.em(eM);
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar == null) {
            com.kwad.sdk.core.g.d dVar2 = new com.kwad.sdk.core.g.d(em);
            this.hf = dVar2;
            dVar2.a(this);
        } else {
            dVar.m(em);
        }
        this.hf.ca(getContext());
        Context context = getContext();
        if (context != null) {
            this.hh = (Vibrator) context.getSystemService("vibrator");
        }
    }

    @Override // com.kwad.sdk.core.g.b
    public final void cd() {
    }

    @Override // com.kwad.components.ad.reward.e.o
    public final int dt() {
        return com.kwad.sdk.c.a.a.h(getContext(), R.dimen.ksad_reward_shake_tips_title_marginBottom) + com.kwad.sdk.c.a.a.h(getContext(), R.dimen.ksad_reward_shake_tips_height);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (com.kwad.sdk.core.response.b.b.ek(com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate))) {
            this.tM.a(1, getContext(), 158, 1);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        ViewGroup viewGroup = this.kt;
        if (viewGroup != null) {
            if (viewGroup.getParent() != null) {
                ((ViewGroup) this.kt.getParent()).removeView(this.kt);
            }
            this.kt = null;
        }
        by.b(getContext(), this.hh);
        this.hh = null;
        Animator animator = this.kB;
        if (animator != null) {
            animator.cancel();
            this.kB = null;
        }
        this.tM.c(this.mPlayEndPageListener);
    }

    private void a(AdInfo adInfo) {
        String eo = com.kwad.sdk.core.response.b.b.eo(adInfo);
        TextView textView = this.ku;
        if (textView != null) {
            textView.setText(eo);
        }
        TextView textView2 = this.kA;
        if (textView2 != null) {
            textView2.setText(eo);
        }
        String a2 = a(this.tM, adInfo);
        TextView textView3 = this.kv;
        if (textView3 != null) {
            textView3.setText("或点击" + a2);
        }
    }

    private static String a(com.kwad.components.ad.reward.g gVar, AdInfo adInfo) {
        String eq = com.kwad.sdk.core.response.b.b.eq(adInfo);
        com.kwad.components.core.e.d.d dVar = gVar.mApkDownloadHelper;
        if (!com.kwad.sdk.core.response.b.a.aJ(adInfo) || dVar == null) {
            return eq;
        }
        int pZ = dVar.pZ();
        AdMatrixInfo.DownloadTexts es = com.kwad.sdk.core.response.b.b.es(adInfo);
        if (pZ == 8) {
            return es.installAppLabel;
        }
        if (pZ != 12) {
            return es.adActionDescription;
        }
        return es.openAppLabel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Animator a(float f, float f2) {
        if (this.kt == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Resources resources = this.kt.getResources();
        Animator a2 = x.a((View) this.kw, (Interpolator) null, 100L, 16.0f);
        a2.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.t.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                t.this.kw.setPivotX(t.this.kw.getWidth());
                t.this.kw.setPivotY(t.this.kw.getHeight());
            }
        });
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.kt, "translationX", f - (this.kt.getLeft() + (this.kt.getWidth() / 2.0f)));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.kt, "translationY", f2 - (this.kt.getTop() + (this.kt.getHeight() / 2.0f)));
        float dimension = resources.getDimension(R.dimen.ksad_reward_shake_tips_height);
        final float dimension2 = resources.getDimension(R.dimen.ksad_reward_shake_tips_icon_size);
        float width = this.kx.getWidth();
        float width2 = this.kw.getWidth();
        if (width == 0.0f || width2 == 0.0f) {
            return null;
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(width, dimension);
        ofFloat3.addUpdateListener(new com.kwad.components.ad.widget.a(this.ky) { // from class: com.kwad.components.ad.reward.presenter.t.8
            @Override // com.kwad.components.ad.widget.a
            public final void a(ViewGroup.LayoutParams layoutParams, Object obj) {
                float floatValue = ((Float) obj).floatValue();
                if (layoutParams != null) {
                    int i = (int) floatValue;
                    layoutParams.height = i;
                    layoutParams.width = i;
                }
            }
        });
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(width2, dimension2);
        ofFloat4.addUpdateListener(new com.kwad.components.ad.widget.a(this.kw) { // from class: com.kwad.components.ad.reward.presenter.t.9
            @Override // com.kwad.components.ad.widget.a
            public final void a(ViewGroup.LayoutParams layoutParams, Object obj) {
                float floatValue = ((Float) obj).floatValue();
                if (layoutParams != null) {
                    int i = (int) floatValue;
                    layoutParams.height = i;
                    layoutParams.width = i;
                }
            }
        });
        int color = resources.getColor(R.color.ksad_shake_icon_bg_start_color);
        final int color2 = resources.getColor(R.color.ksad_reward_main_color);
        final int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ksad_reward_shake_tips_icon_stroke_size);
        ValueAnimator ofArgb = com.kwad.sdk.widget.a.ofArgb(color, color2);
        ofArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.t.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    GradientDrawable gradientDrawable = (GradientDrawable) t.this.ky.getBackground();
                    gradientDrawable.mutate();
                    gradientDrawable.setColor(intValue);
                    if (intValue == color2) {
                        gradientDrawable.setStroke(dimensionPixelSize, -1);
                    }
                    t.this.ky.setBackground(gradientDrawable);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                }
            }
        });
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat5.setDuration(200L);
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.t.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    t.this.ku.setAlpha(floatValue);
                    t.this.kv.setAlpha(floatValue);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                }
            }
        });
        ValueAnimator ofFloat6 = ValueAnimator.ofFloat(this.ku.getHeight(), 0.0f);
        ofFloat6.addUpdateListener(new com.kwad.components.ad.widget.a(this.ku) { // from class: com.kwad.components.ad.reward.presenter.t.12
            @Override // com.kwad.components.ad.widget.a
            public final void a(ViewGroup.LayoutParams layoutParams, Object obj) {
                layoutParams.height = (int) ((Float) obj).floatValue();
            }
        });
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(this.kv.getHeight(), 0.0f);
        ofFloat7.addUpdateListener(new com.kwad.components.ad.widget.a(this.kv) { // from class: com.kwad.components.ad.reward.presenter.t.13
            @Override // com.kwad.components.ad.widget.a
            public final void a(ViewGroup.LayoutParams layoutParams, Object obj) {
                layoutParams.height = (int) ((Float) obj).floatValue();
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofArgb, ofFloat6, ofFloat7);
        AnimatorSet animatorSet3 = new AnimatorSet();
        final Animator clone = a2.clone();
        clone.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.t.2
            private boolean kD = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.kD = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (this.kD) {
                    return;
                }
                clone.start();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                t.this.kw.setPivotX(dimension2);
                t.this.kw.setPivotY(dimension2);
            }
        });
        final ViewGroup.LayoutParams layoutParams = this.kz.getLayoutParams();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, resources.getDimension(R.dimen.ksad_reward_shake_tips_width)).setDuration(500L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.t.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    t.this.kz.setVisibility(0);
                    layoutParams.width = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    t.this.kz.setLayoutParams(layoutParams);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                }
            }
        });
        animatorSet3.playTogether(clone, duration, ObjectAnimator.ofFloat(this.kA, "alpha", 0.0f, 1.0f).setDuration(500L));
        animatorSet.playSequentially(a2, a2.clone(), a2.clone(), ofFloat5, animatorSet2, animatorSet3);
        return animatorSet;
    }

    @Override // com.kwad.sdk.core.g.b
    public final void a(double d) {
        com.kwad.sdk.core.c.b.LQ();
        Activity currentActivity = com.kwad.sdk.core.c.b.getCurrentActivity();
        Activity activity = getActivity();
        boolean z = activity != null && activity.equals(currentActivity);
        if (!com.kwad.components.core.e.c.b.ps() && z) {
            com.kwad.components.ad.reward.g gVar = this.tM;
            if (gVar != null && !gVar.hc()) {
                com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                bVar.j(d);
                this.tM.a(1, getContext(), 157, 1, 0L, false, bVar);
            }
            by.a(new bi() { // from class: com.kwad.components.ad.reward.presenter.t.5
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    com.kwad.sdk.core.d.c.d("RewardShakePresenter", "onShakeEvent openGate2");
                    t.this.hf.NB();
                }
            }, null, 500L);
            com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
            if (this.tM.hc()) {
                return;
            }
            by.a(getContext(), this.hh);
            return;
        }
        by.a(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.t.4
            @Override // java.lang.Runnable
            public final void run() {
                t.this.hf.NB();
            }
        }, null, 500L);
    }
}
