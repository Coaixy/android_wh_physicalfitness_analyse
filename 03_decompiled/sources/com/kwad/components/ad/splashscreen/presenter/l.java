package com.kwad.components.ad.splashscreen.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsRotateTypeTwoView;
import com.kwad.components.ad.splashscreen.widget.KsSlideArrowView;
import com.kwad.components.ad.splashscreen.widget.KsSlideRoundView;
import com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l extends i implements View.OnClickListener, com.kwad.components.ad.splashscreen.g, com.kwad.sdk.core.g.a {
    private TextView HE;
    private KsSlideRoundView HF;
    private KsSplashSlidePathView HG;
    private KsRotateTypeTwoView HH;
    private View HI;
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
    private com.kwad.sdk.core.g.c hg;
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
        rootView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.ad.splashscreen.h hVar = l.this.Hc;
                if (hVar != null) {
                    hVar.GE = SystemClock.elapsedRealtime() - l.this.mStartTime;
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
                ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.a() { // from class: com.kwad.components.ad.splashscreen.presenter.l.2
                    @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
                    public final void a(float f, float f2, float f3, float f4) {
                        l lVar;
                        com.kwad.components.ad.splashscreen.h hVar;
                        final float px2dip = com.kwad.sdk.c.a.a.px2dip(l.this.mM(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                        if (px2dip < l.this.HM || (hVar = (lVar = l.this).Hc) == null) {
                            return;
                        }
                        hVar.a(1, lVar.mM(), 153, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.l.2.1
                            @Override // com.kwad.components.ad.splashscreen.h.a
                            public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                                bVar.ec(l.this.HN.style);
                                bVar.ed((int) px2dip);
                            }
                        });
                    }

                    @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
                    public final void c(MotionEvent motionEvent) {
                        if (l.this.HT && l.this.HU) {
                            float x = motionEvent.getX() + l.this.HQ;
                            float y = motionEvent.getY() + l.this.HR;
                            if (x >= l.this.HO && x <= l.this.HO + l.this.HS && y >= l.this.HP && y <= l.this.HP + l.this.mActionBarHeight) {
                                l.this.mL();
                                return;
                            }
                        }
                        if (com.kwad.components.ad.splashscreen.h.o(l.this.mAdInfo)) {
                            l.this.mL();
                        }
                    }
                });
                this.HG.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.3
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        l.this.HG.getLocationOnScreen(new int[2]);
                        l.this.HQ = r0[0];
                        l.this.HR = r0[1];
                        l.a(l.this, true);
                    }
                });
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.g.a
    public final void ce() {
        com.kwad.sdk.core.adlog.c.cs(this.Hc.mAdTemplate);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void fT() {
        KsSlideArrowView ksSlideArrowView = this.HK;
        if (ksSlideArrowView != null && this.HL != null) {
            ksSlideArrowView.postDelayed(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.5
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    l.this.HK.fT();
                }
            }, 200L);
            this.HL.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.6
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    l.this.HL.fT();
                }
            });
        }
        KsRotateTypeTwoView ksRotateTypeTwoView = this.HH;
        if (ksRotateTypeTwoView != null) {
            ksRotateTypeTwoView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.7
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    l.this.HH.fT();
                }
            });
        }
        KsSlideRoundView ksSlideRoundView = this.HF;
        if (ksSlideRoundView != null) {
            ksSlideRoundView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.8
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    l.this.HF.fT();
                }
            });
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void initView() {
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_rotate_combo_layout);
        if (viewStub != null) {
            this.HI = viewStub.inflate();
        } else {
            this.HI = findViewById(R.id.ksad_rotate_combo_root);
        }
        this.HF = (KsSlideRoundView) findViewById(R.id.ksad_rotate_combo_slide_round_img);
        this.HE = (TextView) findViewById(R.id.ksad_rotate_combo_action_text);
        this.HH = (KsRotateTypeTwoView) findViewById(R.id.ksad_rotate_combo_rotate_view);
        this.HK = (KsSlideArrowView) findViewById(R.id.ksad_rotate_combo_slide_arrow_top);
        this.HL = (KsSlideArrowView) findViewById(R.id.ksad_rotate_combo_slide_arrow_bottom);
        this.HK.setAnimationDelayTime(200);
        this.HL.setAnimationDelayTime(200);
        this.HF.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                l.this.HF.getLocationOnScreen(new int[2]);
                l.this.HO = r0[0];
                l.this.HP = r0[1];
                l.this.HS = r0.HF.getWidth();
                l.this.mActionBarHeight = r0.HF.getHeight();
                l.b(l.this, true);
            }
        });
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void lX() {
        com.kwad.sdk.core.g.c cVar = this.hg;
        if (cVar != null) {
            cVar.cb(mM());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mE() {
        AdTemplate adTemplate = this.Hc.mAdTemplate;
        com.kwad.components.ad.splashscreen.d a2 = com.kwad.components.ad.splashscreen.d.a(adTemplate, com.kwad.sdk.core.response.b.e.eM(adTemplate), this.Hc.mApkDownloadHelper, 10);
        this.HJ = a2;
        TextView textView = this.HE;
        if (textView != null) {
            textView.setText(a2.lR());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mF() {
        View view = this.HI;
        if (view == null || this.Hc == null) {
            return;
        }
        view.setVisibility(0);
        com.kwad.sdk.core.adlog.c.b(this.Hc.mAdTemplate, 200, (JSONObject) null);
        com.kwad.components.core.webview.tachikoma.e.a.zz().cb(200);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mG() {
        AdMatrixInfo.RotateInfo dG = com.kwad.sdk.core.response.b.b.dG(this.Hc.mAdTemplate);
        com.kwad.sdk.core.g.c cVar = this.hg;
        if (cVar == null) {
            com.kwad.sdk.core.g.c cVar2 = new com.kwad.sdk.core.g.c(dG);
            this.hg = cVar2;
            cVar2.a(this);
        } else {
            cVar.b(dG);
        }
        KsRotateTypeTwoView ksRotateTypeTwoView = this.HH;
        if (ksRotateTypeTwoView != null) {
            ksRotateTypeTwoView.setOnClickListener(this);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mH() {
        com.kwad.sdk.core.g.c cVar = this.hg;
        if (cVar != null) {
            cVar.ca(mM());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mI() {
        com.kwad.sdk.core.g.c cVar = this.hg;
        if (cVar != null) {
            cVar.cb(mM());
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
        return (context != null || (view = this.HI) == null) ? context : view.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.c(1, mM(), 162, 1);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i, com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.core.d.c.d("SplashRotateComboPresenter", "onUnbind");
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.b(this);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void i(int i, String str) {
        if (this.HE != null) {
            if (i != 2) {
                str = "扭动或点击" + str;
            }
            this.HE.setText(str);
        }
    }

    @Override // com.kwad.sdk.core.g.a
    public final void r(final String str) {
        boolean Ad = this.Hc.Gp.Ad();
        boolean ps = com.kwad.components.core.e.c.b.ps();
        if (!Ad || ps) {
            return;
        }
        this.HK.nN();
        this.HL.nN();
        this.HF.nN();
        this.HH.nN();
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.a(1, mM(), 161, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.l.9
                @Override // com.kwad.components.ad.splashscreen.h.a
                public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                    bVar.ed(str);
                }
            });
        }
        mK();
        mI();
    }

    public static /* synthetic */ boolean a(l lVar, boolean z) {
        lVar.HU = true;
        return true;
    }

    public static /* synthetic */ boolean b(l lVar, boolean z) {
        lVar.HT = true;
        return true;
    }
}
