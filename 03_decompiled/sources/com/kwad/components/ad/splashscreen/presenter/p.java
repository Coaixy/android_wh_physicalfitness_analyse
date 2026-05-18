package com.kwad.components.ad.splashscreen.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsSlideHandView;
import com.kwad.components.ad.splashscreen.widget.KsSlideRoundView;
import com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p extends e {
    private KsSlideRoundView HF;
    private KsSplashSlidePathView HG;
    private double HM;
    private AdMatrixInfo.SplashSlideInfo HN;
    private float HO;
    private float HP;
    private float HQ;
    private float HR;
    private float HS;
    private boolean HT = false;
    private boolean HU = false;
    private com.kwad.components.ad.splashscreen.e.a Hv;
    private View Ip;
    private TextView Iq;
    private KsSlideHandView Ir;
    private com.kwad.components.core.e.d.d Is;
    private float mActionBarHeight;
    private AdInfo mAdInfo;
    private long mStartTime;

    private void ao() {
        View view = this.Ip;
        if (view == null || this.Hc == null) {
            return;
        }
        view.setVisibility(0);
        com.kwad.sdk.core.adlog.c.b(this.Hc.mAdTemplate, 243, (JSONObject) null);
        com.kwad.components.core.webview.tachikoma.e.a.zz().cb(243);
    }

    private void initView() {
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_slide_combo_layout);
        if (viewStub != null) {
            this.Ip = viewStub.inflate();
        } else {
            this.Ip = findViewById(R.id.ksad_slide_combo_root);
        }
        this.Ir = (KsSlideHandView) findViewById(R.id.ksad_slide_combo_slide_hand);
        this.Iq = (TextView) findViewById(R.id.ksad_slide_combo_action_sub_text);
        this.HF = (KsSlideRoundView) findViewById(R.id.ksad_slide_combo_round_bg);
        this.Iq.setText(mO());
        this.HF.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.p.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                p.this.HF.getLocationOnScreen(new int[2]);
                p.this.HO = r0[0];
                p.this.HP = r0[1];
                p.this.HS = r0.HF.getWidth();
                p.this.mActionBarHeight = r0.HF.getHeight();
                p.b(p.this, true);
            }
        });
    }

    private void jl() {
        KsSlideHandView ksSlideHandView = this.Ir;
        if (ksSlideHandView != null) {
            ksSlideHandView.fT();
        }
        KsSlideRoundView ksSlideRoundView = this.HF;
        if (ksSlideRoundView != null) {
            ksSlideRoundView.fT();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mL() {
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.c(1, mM(), 53, 2);
        }
    }

    private void mN() {
        com.kwad.components.ad.splashscreen.e.a aVar = this.Hv;
        if (aVar != null) {
            aVar.setAdTemplate(this.Hc.mAdTemplate);
            return;
        }
        com.kwad.components.ad.splashscreen.e.a aVar2 = new com.kwad.components.ad.splashscreen.e.a(mM(), this.Hc.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.p.5
            {
                super(r3);
            }

            @Override // com.kwad.components.ad.splashscreen.e.a
            public final void j(int i, String str) {
                if (p.this.Iq != null) {
                    p.this.Iq.setText(str);
                }
            }
        };
        this.Hv = aVar2;
        this.Is.b(aVar2);
    }

    private String mO() {
        try {
            return TextUtils.isEmpty(com.kwad.sdk.core.response.b.b.dQ(this.mAdInfo)) ? com.kwad.sdk.core.response.b.b.dQ(this.mAdInfo) : "跳转详情页或第三方应用";
        } catch (Exception unused) {
            return "跳转详情页或第三方应用";
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar == null) {
            return;
        }
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(hVar.mAdTemplate);
        this.mAdInfo = eM;
        this.Is = this.Hc.mApkDownloadHelper;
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
            ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.a() { // from class: com.kwad.components.ad.splashscreen.presenter.p.1
                @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
                public final void a(float f, float f2, float f3, float f4) {
                    p pVar;
                    com.kwad.components.ad.splashscreen.h hVar2;
                    final float px2dip = com.kwad.sdk.c.a.a.px2dip(p.this.mM(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                    if (px2dip < p.this.HM || (hVar2 = (pVar = p.this).Hc) == null) {
                        return;
                    }
                    hVar2.a(1, pVar.mM(), 153, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.p.1.1
                        @Override // com.kwad.components.ad.splashscreen.h.a
                        public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                            bVar.ec(p.this.HN.style);
                            bVar.ed((int) px2dip);
                        }
                    });
                }

                @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
                public final void c(MotionEvent motionEvent) {
                    if (p.this.HT && p.this.HU) {
                        float x = motionEvent.getX() + p.this.HQ;
                        float y = motionEvent.getY() + p.this.HR;
                        if (x >= p.this.HO && x <= p.this.HO + p.this.HS && y >= p.this.HP && y <= p.this.HP + p.this.mActionBarHeight) {
                            p.this.mL();
                            return;
                        }
                    }
                    if (com.kwad.components.ad.splashscreen.h.o(p.this.mAdInfo)) {
                        p.this.mL();
                    }
                }
            });
            this.HG.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.p.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    p.this.HG.getLocationOnScreen(new int[2]);
                    p.this.HQ = r0[0];
                    p.this.HR = r0[1];
                    p.a(p.this, true);
                }
            });
        }
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.p.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                p.this.Hc.GE = SystemClock.elapsedRealtime() - p.this.mStartTime;
            }
        });
        initView();
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            mN();
        }
        ao();
        jl();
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
        return (context != null || (view = this.Ip) == null) ? context : view.getContext();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mStartTime = SystemClock.elapsedRealtime();
    }

    public static /* synthetic */ boolean a(p pVar, boolean z) {
        pVar.HU = true;
        return true;
    }

    public static /* synthetic */ boolean b(p pVar, boolean z) {
        pVar.HT = true;
        return true;
    }
}
