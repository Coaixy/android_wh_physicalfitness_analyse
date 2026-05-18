package com.kwad.sdk.a.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.hihonor.adsdk.base.ErrorCode;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements View.OnClickListener {
    private final boolean aGC;
    private final boolean aGD;
    private View aGE;
    private ImageView aGF;
    private TextView aGG;
    private Button aGH;
    private int aGI;
    private int aGJ;
    private boolean aGK;
    private final AdInfo mAdInfo;

    @NonNull
    private final AdTemplate mAdTemplate;

    @NonNull
    private final Context mContext;

    @NonNull
    private View mRootView = Hp();

    public e(@NonNull Context context, @NonNull AdTemplate adTemplate, boolean z, boolean z2, boolean z3) {
        this.mContext = context;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.aGC = z;
        this.aGD = z2;
        this.aGK = z3;
        nL();
    }

    @SuppressLint({"InflateParams"})
    private View Hp() {
        if (this.aGC && this.aGD) {
            this.mRootView = m.inflate(this.mContext, R.layout.ksad_install_tips_bottom, null);
        } else {
            this.mRootView = m.inflate(this.mContext, R.layout.ksad_install_tips, null);
        }
        ViewCompat.setElevation(this.mRootView, this.mContext.getResources().getDimension(R.dimen.ksad_install_tips_card_elevation));
        this.aGE = this.mRootView.findViewById(R.id.ksad_install_tips_close);
        this.aGF = (ImageView) this.mRootView.findViewById(R.id.ksad_install_tips_icon);
        this.aGG = (TextView) this.mRootView.findViewById(R.id.ksad_install_tips_content);
        this.aGH = (Button) this.mRootView.findViewById(R.id.ksad_install_tips_install);
        return this.mRootView;
    }

    private Animator J(View view) {
        ObjectAnimator ofFloat = (this.aGC && this.aGD) ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, 0.0f, this.aGJ) : ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, -this.aGI);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.42f, 0.85f, 0.64f));
        ofFloat.setDuration(260L);
        return ofFloat;
    }

    private void c(FrameLayout frameLayout) {
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.ksad_install_tips_card_height);
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.ksad_install_tips_card_margin);
        this.aGI = dimensionPixelSize + dimensionPixelSize2;
        ViewGroup.LayoutParams layoutParams = this.mRootView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : new FrameLayout.LayoutParams(-1, dimensionPixelSize);
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = dimensionPixelSize2;
        layoutParams2.rightMargin = dimensionPixelSize2;
        layoutParams2.topMargin = dimensionPixelSize2;
        this.mRootView.setTranslationY(-this.aGI);
        frameLayout.addView(this.mRootView, layoutParams2);
        show();
    }

    private void d(FrameLayout frameLayout) {
        int screenWidth = bt.getScreenWidth(this.mContext);
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.ksad_install_tips_bottom_margin_left);
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.ksad_install_tips_bottom_margin_bottom);
        int dimensionPixelOffset = this.mContext.getResources().getDimensionPixelOffset(R.dimen.ksad_install_tips_bottom_height);
        this.aGJ = screenWidth - dimensionPixelSize;
        ViewGroup.LayoutParams layoutParams = this.mRootView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : new FrameLayout.LayoutParams(-1, dimensionPixelOffset);
        layoutParams2.gravity = 80;
        layoutParams2.leftMargin = dimensionPixelSize;
        layoutParams2.rightMargin = 0;
        layoutParams2.bottomMargin = dimensionPixelSize2;
        this.mRootView.setTranslationX(this.aGJ);
        frameLayout.addView(this.mRootView, layoutParams2);
        show();
    }

    private void nL() {
        this.aGH.setText(this.aGC ? "安装" : "打开");
        this.aGE.setOnClickListener(this);
        this.aGH.setOnClickListener(this);
        KSImageLoader.loadAppIcon(this.aGF, com.kwad.sdk.core.response.b.a.ct(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate)), this.mAdTemplate, 8);
        String az = com.kwad.sdk.core.response.b.a.az(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate));
        if (az.length() >= 8) {
            az = az.substring(0, 7) + "...";
        }
        this.aGG.setText(this.mContext.getString(this.aGC ? R.string.ksad_install_tips : R.string.ksad_launch_tips, az));
    }

    private void show() {
        ObjectAnimator ofFloat = (this.aGC && this.aGD) ? ObjectAnimator.ofFloat(this.mRootView, (Property<View, Float>) View.TRANSLATION_X, this.aGJ, 0.0f) : ObjectAnimator.ofFloat(this.mRootView, (Property<View, Float>) View.TRANSLATION_Y, -this.aGI, 0.0f);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.27f, 0.87f));
        ofFloat.setDuration(300L);
        ofFloat.start();
    }

    public final void dismiss() {
        if (this.mRootView.getParent() == null) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) this.mRootView.getParent();
        Animator J = J(this.mRootView);
        J.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.sdk.a.a.e.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                viewGroup.removeView(e.this.mRootView);
            }
        });
        J.start();
        c.Hh().Hm();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dismiss();
        if (view.getId() == R.id.ksad_install_tips_install) {
            if (!this.aGC) {
                if (au.az(this.mContext, com.kwad.sdk.core.response.b.a.aC(this.mAdInfo))) {
                    com.kwad.sdk.core.adlog.c.cm(this.mAdTemplate);
                }
                com.kwad.sdk.core.adlog.c.q(this.mAdTemplate, 47);
                return;
            }
            if (this.aGK) {
                com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                bVar.dU(29);
                bVar.eb(23);
                com.kwad.sdk.core.adlog.c.e(this.mAdTemplate, null, bVar);
            } else {
                com.kwad.sdk.core.adlog.c.r(this.mAdTemplate, 45);
            }
            au.a(com.kwad.sdk.core.response.b.a.J(this.mAdInfo), new au.a() { // from class: com.kwad.sdk.a.a.e.3
                @Override // com.kwad.sdk.utils.au.a
                public final void d(Throwable th) {
                    com.kwad.sdk.commercial.a.a.j(e.this.mAdTemplate, ErrorCode.d.hnadse, Log.getStackTraceString(th));
                }

                @Override // com.kwad.sdk.utils.au.a
                public final void qp() {
                    com.kwad.sdk.core.adlog.c.k(e.this.mAdTemplate, 1);
                    com.kwad.sdk.commercial.a.a.bC(e.this.mAdTemplate);
                }
            });
            return;
        }
        if (view.getId() == R.id.ksad_install_tips_close) {
            if (!this.aGC) {
                com.kwad.sdk.core.adlog.c.q(this.mAdTemplate, 48);
                return;
            }
            if (!this.aGK) {
                com.kwad.sdk.core.adlog.c.r(this.mAdTemplate, 46);
                return;
            }
            com.kwad.sdk.core.adlog.c.b bVar2 = new com.kwad.sdk.core.adlog.c.b();
            bVar2.dU(69);
            bVar2.eb(23);
            bVar2.ef(1);
            com.kwad.sdk.core.adlog.c.e(this.mAdTemplate, null, bVar2);
        }
    }

    public final void b(FrameLayout frameLayout) {
        if (this.mRootView.getParent() != null) {
            return;
        }
        if (this.aGC && this.aGD) {
            d(frameLayout);
        } else {
            c(frameLayout);
        }
        this.mRootView.postDelayed(new bi() { // from class: com.kwad.sdk.a.a.e.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                e.this.dismiss();
            }
        }, 10000L);
    }
}
