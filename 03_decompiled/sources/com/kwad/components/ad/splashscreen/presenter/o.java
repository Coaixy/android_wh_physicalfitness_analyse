package com.kwad.components.ad.splashscreen.presenter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsShakeView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class o extends i implements View.OnClickListener, com.kwad.components.ad.splashscreen.g, com.kwad.sdk.core.g.b, com.kwad.sdk.widget.d {
    private boolean GS;
    private com.kwad.components.ad.splashscreen.d HJ;
    private TextView Id;
    private KsShakeView Ig;
    private ViewGroup Im;
    private com.kwad.sdk.core.g.d hf;
    private Vibrator hh;
    private long mStartTime;

    @Override // com.kwad.components.ad.splashscreen.g
    public final void am(int i) {
    }

    @Override // com.kwad.sdk.core.g.b
    public final void cd() {
        com.kwad.sdk.core.adlog.c.cs(this.Hc.mAdTemplate);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void fT() {
        this.Ig.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.o.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                o.this.Ig.nO();
            }
        });
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void i(int i, String str) {
        TextView textView = this.Id;
        if (textView != null) {
            if (i == 2) {
                textView.setText(str);
                return;
            }
            textView.setText("或点击" + str);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void initView() {
        this.mStartTime = SystemClock.elapsedRealtime();
        getRootView().post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.o.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                o.this.Hc.GE = SystemClock.elapsedRealtime() - o.this.mStartTime;
            }
        });
        Context context = getContext();
        if (context != null) {
            this.hh = (Vibrator) context.getSystemService("vibrator");
        }
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_shake_layout);
        if (viewStub != null) {
            this.Im = (ViewGroup) viewStub.inflate();
        } else {
            this.Im = (ViewGroup) findViewById(R.id.ksad_shake_root);
        }
        this.Id = (TextView) this.Im.findViewById(R.id.ksad_shake_action);
        KsShakeView ksShakeView = (KsShakeView) this.Im.findViewById(R.id.ksad_shake_view);
        this.Ig = ksShakeView;
        ksShakeView.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void lX() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.cb(getContext());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mE() {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate);
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        this.HJ = com.kwad.components.ad.splashscreen.d.a(hVar.mAdTemplate, eM, hVar.mApkDownloadHelper, 2);
        this.GS = com.kwad.sdk.core.response.b.d.eB(this.Hc.mAdTemplate);
        new com.kwad.sdk.widget.h(this.Ig.getContext(), this.Ig, this);
        this.Hc.a(this);
        TextView textView = this.Id;
        if (textView != null) {
            textView.setText(this.HJ.lR());
        }
        KsShakeView ksShakeView = this.Ig;
        if (ksShakeView != null) {
            ksShakeView.as(this.HJ.lS());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mF() {
        ViewGroup viewGroup = this.Im;
        if (viewGroup == null || this.Hc == null) {
            return;
        }
        viewGroup.setVisibility(0);
        com.kwad.sdk.core.adlog.c.b(this.Hc.mAdTemplate, 185, (JSONObject) null);
        com.kwad.components.core.webview.tachikoma.e.a.zz().cb(185);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mG() {
        float dF = com.kwad.sdk.core.response.b.b.dF(this.Hc.mAdTemplate);
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.m(dF);
            return;
        }
        com.kwad.sdk.core.g.d dVar2 = new com.kwad.sdk.core.g.d(dF);
        this.hf = dVar2;
        dVar2.a(this);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mH() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.ca(getContext());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mI() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.cb(getContext());
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.kwad.components.ad.splashscreen.h hVar;
        AdTemplate adTemplate;
        com.kwad.sdk.core.d.c.d("SplashShakePresenter", "onClick: " + view);
        if (!view.equals(this.Ig) || (hVar = this.Hc) == null || (adTemplate = hVar.mAdTemplate) == null || !com.kwad.sdk.core.response.b.b.ei(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            return;
        }
        this.Hc.c(1, getContext(), 158, 1);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.core.d.c.d("SplashShakePresenter", "onUnbind");
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.b(this);
        }
        KsShakeView ksShakeView = this.Ig;
        if (ksShakeView != null) {
            ksShakeView.nP();
        }
    }

    @Override // com.kwad.sdk.core.g.b
    public final void a(final double d) {
        boolean ps = com.kwad.components.core.e.c.b.ps();
        if (!this.Hc.Gp.Ad() || ps) {
            return;
        }
        this.Ig.b(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.presenter.o.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                o oVar = o.this;
                com.kwad.components.ad.splashscreen.h hVar = oVar.Hc;
                if (hVar != null) {
                    hVar.a(1, oVar.getContext(), 157, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.o.3.1
                        @Override // com.kwad.components.ad.splashscreen.h.a
                        public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                            bVar.j(d);
                        }
                    });
                }
                o.this.Ig.nO();
            }
        });
        by.a(getContext(), this.hh);
        mI();
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        com.kwad.components.ad.splashscreen.h hVar;
        com.kwad.sdk.core.d.c.d("SplashShakePresenter", "onSlide: enableSlickClick: " + this.GS);
        if (this.GS && (hVar = this.Hc) != null) {
            hVar.c(1, view.getContext(), 153, 1);
        }
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        com.kwad.components.ad.splashscreen.h hVar;
        com.kwad.sdk.core.d.c.d("SplashShakePresenter", "onSingleTap: " + view);
        if (com.kwad.sdk.core.response.b.b.ei(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate)) && (hVar = this.Hc) != null) {
            hVar.c(1, getContext(), 158, 1);
        }
    }
}
