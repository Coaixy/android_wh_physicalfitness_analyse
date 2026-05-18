package com.kwad.components.ad.interstitial.f;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.kwad.components.ad.interstitial.f.c;
import com.kwad.components.core.video.a;
import com.kwad.components.core.widget.KsAutoCloseView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.widget.KSFrameLayout;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends b {
    public static float mV = 1.3333334f;
    private static float mW = 0.749f;
    private static float mX = 0.8f;
    private static float mY = 1.0f;
    private com.kwad.sdk.core.video.videoview.a cx;
    private com.kwad.components.core.widget.a.c fn;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private boolean mT;
    private KSFrameLayout mU;
    private c.b mZ;
    private KsAutoCloseView mm;
    private c mp;
    private com.kwad.sdk.core.j.d na = new com.kwad.sdk.core.j.d() { // from class: com.kwad.components.ad.interstitial.f.d.5
        @Override // com.kwad.sdk.core.j.d, com.kwad.sdk.core.j.c
        public final void bt() {
            if (!d.this.mAdTemplate.mPvReported && !d.this.mp.mt && d.this.mp.kW != null) {
                d.this.mp.kW.onAdShow();
                d.this.mp.lc.getTimerHelper().startTiming();
                com.kwad.components.ad.interstitial.report.c.eU().a(d.this.mp.mAdTemplate, 1);
            }
            com.kwad.sdk.core.adlog.c.b ee = new com.kwad.sdk.core.adlog.c.b().ee(d.this.mp.mD);
            if (!d.this.mAdTemplate.mPvReported) {
                com.kwad.components.ad.interstitial.report.c.eU().D(d.this.mAdTemplate);
            }
            com.kwad.components.core.t.b.wE().a(d.this.mAdTemplate, null, ee);
            d.this.mm.setCountDownPaused(false);
        }

        @Override // com.kwad.sdk.core.j.d, com.kwad.sdk.core.j.c
        public final void bu() {
            d.this.mm.setCountDownPaused(true);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static ViewGroup.LayoutParams N(int i) {
        int i2 = (int) (i * mW);
        return new ViewGroup.LayoutParams((int) (i2 / 0.749f), i2);
    }

    private c.b ef() {
        c.b bVar = new c.b() { // from class: com.kwad.components.ad.interstitial.f.d.4
            @Override // com.kwad.components.ad.interstitial.f.c.b
            public final void c(long j, long j2) {
                com.kwad.components.ad.interstitial.report.a.eQ().b(d.this.mAdTemplate, j, j2);
            }
        };
        this.mZ = bVar;
        return bVar;
    }

    private void eg() {
        final com.kwad.components.ad.interstitial.h.d dVar = this.mp.mq;
        dVar.setAdTemplate(this.mAdTemplate);
        if (com.kwad.sdk.core.response.b.a.bh(this.mAdInfo)) {
            dVar.c(com.kwad.sdk.core.response.b.a.aY(this.mAdInfo).materialUrl, this.mAdTemplate);
            dVar.d(true, true);
            dVar.u(false);
        } else {
            dVar.u(true);
            String url = com.kwad.sdk.core.response.b.a.by(this.mAdInfo).getUrl();
            if (TextUtils.isEmpty(url)) {
                dVar.d(false, false);
            } else {
                dVar.c(url, this.mAdTemplate);
                dVar.d(true, false);
            }
            com.kwad.sdk.core.video.videoview.a aVar = this.mp.cx;
            this.cx = aVar;
            if (aVar.getParent() != null) {
                ((ViewGroup) this.cx.getParent()).removeView(this.cx);
            }
            if (com.kwad.sdk.core.response.b.a.bg(this.mAdInfo)) {
                dVar.a(com.kwad.sdk.core.response.b.a.aZ(this.mAdInfo).height / com.kwad.sdk.core.response.b.a.aZ(this.mAdInfo).width, this.cx);
            }
            dVar.v(this.mp.bZ.isVideoSoundEnable());
            final int N = com.kwad.sdk.core.response.b.a.N(this.mAdInfo);
            this.mp.a(new a.c() { // from class: com.kwad.components.ad.interstitial.f.d.6
                @Override // com.kwad.components.core.video.a.c
                public final void aq() {
                    dVar.d(false, false);
                }

                @Override // com.kwad.components.core.video.a.c
                public final void ar() {
                    d.this.cx.setVisibility(8);
                    if (d.this.mp.M(d.this.getContext())) {
                        return;
                    }
                    dVar.fj();
                }

                @Override // com.kwad.components.core.video.a.c
                @SuppressLint({"SetTextI18n"})
                public final void d(long j) {
                    int i = N - ((int) (j / 1000));
                    if (i >= 0) {
                        dVar.A(String.valueOf(i));
                    } else {
                        dVar.fh();
                    }
                }

                @Override // com.kwad.components.core.video.a.c
                public final void onVideoPlayStart() {
                    dVar.u(true);
                }
            });
            dVar.a(this.mAdTemplate, this.mAdInfo);
            dVar.u(true);
            this.mp.my.add(new c.d() { // from class: com.kwad.components.ad.interstitial.f.d.7
                @Override // com.kwad.components.ad.interstitial.f.c.d
                public final void ed() {
                    dVar.fk();
                    d.this.cx.setVisibility(0);
                }
            });
        }
        this.mp.a(getContext(), this.mAdInfo, this.mAdTemplate, dVar.getBlurBgView());
        String Q = com.kwad.sdk.core.response.b.a.Q(this.mAdInfo);
        if (TextUtils.isEmpty(Q)) {
            Q = com.kwad.sdk.core.response.b.a.aa(this.mAdInfo);
        }
        KSImageLoader.loadImage(dVar.getTailFrameView(), Q, this.mAdTemplate);
        if (!c(this.mAdInfo)) {
            this.mm.bq(false);
        } else {
            this.mm.bq(true);
            eh();
        }
    }

    private void eh() {
        AdInfo adInfo = this.mAdInfo;
        int i = adInfo.adInsertScreenInfo.autoCloseTime;
        if (com.kwad.sdk.core.response.b.a.bg(adInfo)) {
            i = Math.min(i, com.kwad.sdk.core.response.b.a.N(this.mAdInfo));
            this.mp.mq.fh();
            this.mp.mq.fi();
        }
        this.mm.ak(i);
        com.kwad.sdk.core.adlog.c.b(this.mAdTemplate, 165, (JSONObject) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(boolean z) {
        c cVar = this.mp;
        if (!cVar.mt && !z && !cVar.mr && !cVar.f6455ms && com.kwad.components.ad.interstitial.g.a.e(cVar)) {
            this.mp.f6455ms = true;
            com.kwad.components.ad.interstitial.c.b.K(getContext());
            return;
        }
        this.mp.a(z, -1, this.cx);
        this.mp.lc.dismiss();
        com.kwad.sdk.core.video.videoview.a aVar = this.cx;
        if (aVar != null) {
            aVar.release();
        }
        this.mp.aa();
    }

    @Override // com.kwad.components.ad.interstitial.f.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        c cVar = (c) Sr();
        this.mp = cVar;
        this.mAdTemplate = cVar.mAdTemplate;
        com.kwad.components.ad.interstitial.report.c.eU().C(this.mp.mAdTemplate);
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.mp.mAdTemplate);
        this.mAdInfo = eM;
        int i = com.kwad.sdk.core.response.b.a.bb(eM).width;
        if (i > 0) {
            mV = r0.height / i;
        }
        this.mp.gc.setBackgroundColor(Color.parseColor("#99000000"));
        this.mp.mq.setVisibility(0);
        this.mp.mq.H(this.mAdTemplate);
        this.mp.a(ef());
        eg();
        this.mp.mq.setViewListener(new com.kwad.components.ad.interstitial.h.e() { // from class: com.kwad.components.ad.interstitial.f.d.2
            @Override // com.kwad.components.ad.interstitial.h.e
            public final void a(KSFrameLayout kSFrameLayout) {
                d.this.mU = kSFrameLayout;
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void ej() {
                d.this.o(false);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void ek() {
                d.this.e(3, d.this.mp.mq.fl() ? 53 : 85);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void el() {
                d.this.e(1, 39);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void em() {
                d.this.e(1, 29);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void en() {
                d.this.e(3, 85);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void eo() {
                d.this.e(3, 85);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void ep() {
                d.this.e(2, 53);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void eq() {
                d.this.e(2, 30);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void er() {
                d.this.e(2, 31);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void es() {
                d.this.e(2, 32);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void et() {
                d.this.e(2, 15);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void eu() {
                d.this.e(2, 16);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void ev() {
                d.this.e(2, 17);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void ew() {
                d.this.e(2, 35);
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void p(boolean z) {
                if (d.this.cx != null) {
                    d.this.cx.setVideoSoundEnable(z);
                }
            }

            @Override // com.kwad.components.ad.interstitial.h.e
            public final void q(boolean z) {
                d.this.mT = z;
            }
        });
        com.kwad.components.core.widget.a.c cVar2 = new com.kwad.components.core.widget.a.c(this.mp.mq, 100);
        this.fn = cVar2;
        cVar2.a(this.na);
        this.fn.zZ();
        final boolean ba = com.kwad.sdk.core.response.b.a.ba(this.mAdInfo);
        getContext();
        final boolean VD = as.VD();
        this.mp.mq.setRatio(c(VD, ba));
        final ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ksad_interstitial_native);
        viewGroup.setVisibility(0);
        viewGroup.post(new bi() { // from class: com.kwad.components.ad.interstitial.f.d.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                ViewGroup.LayoutParams a2 = VD ? d.a(d.this.getRootView().getWidth(), ba) : d.N(d.this.getRootView().getHeight());
                ViewParent parent = d.this.mp.mq.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(d.this.mp.mq);
                }
                viewGroup.addView(d.this.mp.mq);
                d.this.mp.mq.f(a2.width, a2.height);
                viewGroup.requestLayout();
                viewGroup.post(new bi() { // from class: com.kwad.components.ad.interstitial.f.d.3.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        if (d.this.cx != null) {
                            d.this.cx.requestLayout();
                        }
                    }
                });
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        KsAutoCloseView ksAutoCloseView = (KsAutoCloseView) findViewById(R.id.ksad_interstitial_auto_close);
        this.mm = ksAutoCloseView;
        ksAutoCloseView.setViewListener(new KsAutoCloseView.a() { // from class: com.kwad.components.ad.interstitial.f.d.1
            @Override // com.kwad.components.core.widget.KsAutoCloseView.a
            public final void ei() {
                d.this.o(true);
            }

            @Override // com.kwad.components.core.widget.KsAutoCloseView.a
            public final void ej() {
                d.this.o(false);
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.mp.b(this.mZ);
        com.kwad.components.core.widget.a.c cVar = this.fn;
        if (cVar != null) {
            cVar.b(this.na);
            this.fn.Aa();
        }
    }

    private static float c(boolean z, boolean z2) {
        if (z && z2) {
            return mV;
        }
        return 0.749f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i, int i2) {
        if (this.mp.a(new c.C0654c(getContext()).l(this.mT).a(this.mU.getTouchCoords()).L(i).M(i2)) && com.kwad.components.ad.interstitial.d.b.t(this.mAdTemplate)) {
            c cVar = this.mp;
            if (cVar.lc != null) {
                cVar.a(false, -1, cVar.cx);
                this.mp.lc.dismiss();
                this.mp.aa();
            }
        }
    }

    private static boolean c(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.autoCloseTime > 0 && !com.kwad.sdk.core.response.b.a.bO(adInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ViewGroup.LayoutParams a(int i, boolean z) {
        float f;
        if (z) {
            f = mX;
        } else {
            f = mY;
        }
        int i2 = (int) (i * f);
        return new ViewGroup.LayoutParams(i2, (int) (i2 * (z ? mV : 0.749f)));
    }
}
