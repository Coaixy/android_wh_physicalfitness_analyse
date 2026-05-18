package com.kwad.components.ad.splashscreen.presenter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsButtonBorderSpreadView;
import com.kwad.components.ad.splashscreen.widget.KsShakeView;
import com.kwad.components.ad.splashscreen.widget.KsSlideArrowView;
import com.kwad.components.ad.splashscreen.widget.KsSlidePopUpView;
import com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n extends i implements View.OnClickListener, com.kwad.components.ad.splashscreen.g, com.kwad.sdk.core.g.b {
    private KsSplashSlidePathView HG;
    private com.kwad.components.ad.splashscreen.d HJ;
    private KsSlideArrowView HK;
    private KsSlideArrowView HL;
    private double HM;
    private AdMatrixInfo.SplashSlideInfo HN;
    private float HO;
    private float HP;
    private float HQ;
    private float HR;
    private float HS;
    private boolean HT = false;
    private boolean HU = false;
    private TextView Ic;
    private TextView Id;
    private KsSlidePopUpView Ie;
    private KsButtonBorderSpreadView If;
    private KsShakeView Ig;
    private View Ih;
    private ImageView Ii;
    private com.kwad.sdk.core.g.d hf;
    private Vibrator hh;
    private float mActionBarHeight;
    private AdInfo mAdInfo;
    private long mStartTime;

    /* JADX INFO: Access modifiers changed from: private */
    public void mL() {
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.c(1, mM(), 53, 2);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void am(int i) {
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i, com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        View rootView;
        this.mStartTime = SystemClock.elapsedRealtime();
        super.at();
        if (this.Hc == null || (rootView = getRootView()) == null) {
            return;
        }
        rootView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.ad.splashscreen.h hVar = n.this.Hc;
                if (hVar != null) {
                    hVar.GE = SystemClock.elapsedRealtime() - n.this.mStartTime;
                }
            }
        });
        this.Hc.a(this);
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate);
        this.mAdInfo = eM;
        try {
            this.HN = eM.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo;
            this.HM = r0.convertDistance;
            ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_splash_slideTouchView);
            if (viewStub != null) {
                this.HG = (KsSplashSlidePathView) viewStub.inflate();
            } else {
                this.HG = (KsSplashSlidePathView) findViewById(R.id.ksad_splash_slideview_root);
            }
            KsSplashSlidePathView ksSplashSlidePathView = this.HG;
            if (ksSplashSlidePathView != null) {
                ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.a() { // from class: com.kwad.components.ad.splashscreen.presenter.n.3
                    @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
                    public final void a(float f, float f2, float f3, float f4) {
                        n nVar;
                        com.kwad.components.ad.splashscreen.h hVar;
                        final float px2dip = com.kwad.sdk.c.a.a.px2dip(n.this.mM(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                        if (px2dip < n.this.HM || (hVar = (nVar = n.this).Hc) == null) {
                            return;
                        }
                        hVar.a(1, nVar.mM(), 153, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.n.3.1
                            @Override // com.kwad.components.ad.splashscreen.h.a
                            public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                                bVar.ec(n.this.HN.style);
                                bVar.ed((int) px2dip);
                            }
                        });
                    }

                    @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
                    public final void c(MotionEvent motionEvent) {
                        if (n.this.HT && n.this.HU) {
                            float x = motionEvent.getX() + n.this.HQ;
                            float y = motionEvent.getY() + n.this.HR;
                            if (x >= n.this.HO && x <= n.this.HO + n.this.HS && y >= n.this.HP && y <= n.this.HP + n.this.mActionBarHeight) {
                                n.this.mL();
                                return;
                            }
                        }
                        if (com.kwad.components.ad.splashscreen.h.o(n.this.mAdInfo)) {
                            n.this.mL();
                        }
                    }
                });
                this.HG.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.4
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        n.this.HG.getLocationOnScreen(new int[2]);
                        n.this.HQ = r0[0];
                        n.this.HR = r0[1];
                        n.a(n.this, true);
                    }
                });
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.g.b
    public final void cd() {
        com.kwad.sdk.core.adlog.c.cs(this.Hc.mAdTemplate);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void fT() {
        KsShakeView ksShakeView = this.Ig;
        if (ksShakeView != null) {
            ksShakeView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.6
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    n.this.Ig.nO();
                }
            });
        }
        KsSlidePopUpView ksSlidePopUpView = this.Ie;
        if (ksSlidePopUpView != null) {
            ksSlidePopUpView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.7
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    n.this.Ie.nQ();
                }
            });
        }
        KsButtonBorderSpreadView ksButtonBorderSpreadView = this.If;
        if (ksButtonBorderSpreadView != null) {
            ksButtonBorderSpreadView.postDelayed(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.8
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    n.this.If.fT();
                }
            }, 300L);
        }
        KsSlideArrowView ksSlideArrowView = this.HK;
        if (ksSlideArrowView != null) {
            ksSlideArrowView.postDelayed(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.9
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    n.this.HK.fT();
                }
            }, 1000L);
        }
        KsSlideArrowView ksSlideArrowView2 = this.HL;
        if (ksSlideArrowView2 != null) {
            ksSlideArrowView2.postDelayed(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.10
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    n.this.HL.fT();
                }
            }, 800L);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void initView() {
        Context mM = mM();
        if (mM != null) {
            this.hh = (Vibrator) mM.getSystemService("vibrator");
        }
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_shake_combo_layout);
        if (viewStub != null) {
            this.Ih = viewStub.inflate();
        } else {
            this.Ih = findViewById(R.id.ksad_shake_combo_root);
        }
        this.Ie = (KsSlidePopUpView) findViewById(R.id.ksad_shake_combo_slide_popup_view);
        this.Ic = (TextView) findViewById(R.id.ksad_shake_combo_shake_main_text);
        this.Id = (TextView) findViewById(R.id.ksad_shake_combo_sub_text);
        this.Ig = (KsShakeView) findViewById(R.id.ksad_shake_combo_shake_icon);
        this.HK = (KsSlideArrowView) findViewById(R.id.ksad_shake_combo_slide_arrow_top);
        this.HL = (KsSlideArrowView) findViewById(R.id.ksad_shake_combo_slide_arrow_bottom);
        this.If = (KsButtonBorderSpreadView) findViewById(R.id.ksad_shake_combo_button_spread);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_shake_combo_button_background);
        this.Ii = imageView;
        imageView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                n.this.Ii.getLocationOnScreen(new int[2]);
                n.this.HO = r0[0];
                n.this.HP = r0[1];
                n.this.HS = r0.Ii.getWidth();
                n.this.mActionBarHeight = r0.Ii.getHeight();
                n.b(n.this, true);
            }
        });
        this.HK.setAnimationDelayTime(500);
        this.HL.setAnimationDelayTime(500);
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void lX() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.cb(mM());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mE() {
        AdTemplate adTemplate = this.Hc.mAdTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.HJ = com.kwad.components.ad.splashscreen.d.a(adTemplate, eM, this.Hc.mApkDownloadHelper, 9);
        TextView textView = this.Ic;
        if (textView != null) {
            textView.setText(com.kwad.sdk.core.response.b.b.dN(eM));
        }
        TextView textView2 = this.Id;
        if (textView2 != null) {
            textView2.setText(this.HJ.lR());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mF() {
        View view = this.Ih;
        if (view == null || this.Hc == null) {
            return;
        }
        view.setVisibility(0);
        com.kwad.sdk.core.adlog.c.b(this.Hc.mAdTemplate, 199, (JSONObject) null);
        com.kwad.components.core.webview.tachikoma.e.a.zz().cb(199);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mG() {
        float dF = com.kwad.sdk.core.response.b.b.dF(this.Hc.mAdTemplate);
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar == null) {
            com.kwad.sdk.core.g.d dVar2 = new com.kwad.sdk.core.g.d(dF);
            this.hf = dVar2;
            dVar2.a(this);
        } else {
            dVar.m(dF);
        }
        KsShakeView ksShakeView = this.Ig;
        if (ksShakeView != null) {
            ksShakeView.setOnClickListener(this);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mH() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.ca(mM());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mI() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.cb(mM());
        }
    }

    @Nullable
    public final Context mM() {
        Context context;
        View view;
        try {
            context = getContext();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
            context = null;
        }
        return (context != null || (view = this.Ih) == null) ? context : view.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.c(1, mM(), 158, 1);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i, com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.core.d.c.d("SplashShakeComboPresenter", "onUnbind");
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.b(this);
        }
        KsShakeView ksShakeView = this.Ig;
        if (ksShakeView != null) {
            ksShakeView.nP();
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void i(int i, String str) {
        if (this.Id != null) {
            if (i != 2) {
                str = "或点击" + str;
            }
            this.Id.setText(str);
        }
    }

    public static /* synthetic */ boolean a(n nVar, boolean z) {
        nVar.HU = true;
        return true;
    }

    public static /* synthetic */ boolean b(n nVar, boolean z) {
        nVar.HT = true;
        return true;
    }

    @Override // com.kwad.sdk.core.g.b
    public final void a(final double d) {
        boolean ps = com.kwad.components.core.e.c.b.ps();
        if (!this.Hc.Gp.Ad() || ps) {
            return;
        }
        this.Ig.b(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.presenter.n.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                n nVar = n.this;
                com.kwad.components.ad.splashscreen.h hVar = nVar.Hc;
                if (hVar != null) {
                    hVar.a(1, nVar.mM(), 157, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.n.2.1
                        @Override // com.kwad.components.ad.splashscreen.h.a
                        public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                            bVar.j(d);
                        }
                    });
                }
                n.this.Ig.nO();
            }
        });
        by.a(mM(), this.hh);
        mI();
    }
}
