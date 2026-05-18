package com.kwad.components.ad.splashscreen.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bb;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.R;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.by;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class s extends e implements com.kwad.components.ad.splashscreen.e, com.kwad.components.ad.splashscreen.g, com.kwad.sdk.core.j.c {
    private com.kwad.components.ad.splashscreen.e.b IC;
    private boolean ID;
    private long IF;
    private az IG;
    private ViewGroup II;

    @Nullable
    private KsAdWebView eU;
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private com.kwad.sdk.core.g.d hf;
    private Vibrator hh;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private long mStartTime;
    private boolean IE = false;
    private boolean IH = false;
    private final Runnable IJ = new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.s.1
        @Override // java.lang.Runnable
        public final void run() {
            s.a(s.this, true);
            com.kwad.components.ad.splashscreen.monitor.c.a(s.this.mAdTemplate, com.kwad.sdk.core.response.b.b.cO(s.this.mAdTemplate), SystemClock.elapsedRealtime() - s.this.IF, 1, "");
            s.this.mR();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public Vibrator F(Context context) {
        if (context != null) {
            return (Vibrator) getContext().getSystemService("vibrator");
        }
        return null;
    }

    private void bc() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(this.mAdTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        bVar2.mScreenOrientation = 0;
        AdBaseFrameLayout adBaseFrameLayout = this.Hc.mRootContainer;
        bVar2.baX = adBaseFrameLayout;
        bVar2.ads = adBaseFrameLayout;
        bVar2.acz = this.eU;
        bVar2.mReportExtData = null;
        bVar2.baZ = false;
        bVar2.bba = com.kwad.components.ad.splashscreen.h.o(this.mAdInfo);
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cF() {
        if (this.hf != null || this.IE) {
            return;
        }
        com.kwad.sdk.core.g.d dVar = new com.kwad.sdk.core.g.d(com.kwad.sdk.core.response.b.b.dF(this.Hc.mAdTemplate));
        this.hf = dVar;
        dVar.a(new com.kwad.sdk.core.g.b() { // from class: com.kwad.components.ad.splashscreen.presenter.s.6
            @Override // com.kwad.sdk.core.g.b
            public final void a(double d) {
                boolean ps = com.kwad.components.core.e.c.b.ps();
                if (!s.this.Hc.Gp.Ad() || ps) {
                    return;
                }
                s.this.f(d);
                if (s.this.hh == null) {
                    s sVar = s.this;
                    sVar.hh = sVar.F(sVar.getContext());
                }
                by.a(s.this.getContext(), s.this.hh);
                s.this.hf.cb(s.this.getContext());
            }

            @Override // com.kwad.sdk.core.g.b
            public final void cd() {
            }
        });
        this.hf.ca(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mR() {
        this.IE = true;
        KsAdWebView ksAdWebView = this.eU;
        if (ksAdWebView != null) {
            ksAdWebView.setVisibility(8);
        }
        ViewGroup viewGroup = this.II;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        final Presenter z = z(this.mAdInfo);
        if (z != null) {
            by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.s.8
                @Override // java.lang.Runnable
                public final void run() {
                    s.this.a(z, true);
                }
            });
        } else {
            mS();
        }
    }

    private void mS() {
        mQ();
        com.kwad.components.ad.splashscreen.e.b bVar = new com.kwad.components.ad.splashscreen.e.b((ViewGroup) getRootView(), (ViewStub) findViewById(R.id.ksad_splash_actionbar_native_stub), com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate), this.Hc.mApkDownloadHelper);
        this.IC = bVar;
        bVar.av(this.mAdTemplate);
        this.IC.a(this);
        this.IC.mR();
    }

    private z mT() {
        return new z(this.eX, this.Hc.mApkDownloadHelper, new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.splashscreen.presenter.s.9
            @Override // com.kwad.sdk.core.webview.d.a.a
            public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
                if (com.kwad.sdk.c.a.a.HS()) {
                    return;
                }
                if (aVar.PC() || com.kwad.components.ad.splashscreen.h.o(s.this.mAdInfo)) {
                    s.this.a(false, aVar.aqv, aVar.mO, aVar.aqw.Qk);
                }
            }
        });
    }

    private ac mU() {
        return new ac(this.eX, this.Hc.mApkDownloadHelper, new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.splashscreen.presenter.s.10
            @Override // com.kwad.sdk.core.webview.d.a.a
            public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
                if (aVar.aqt || !com.kwad.components.ad.splashscreen.h.o(s.this.mAdInfo)) {
                    s.this.a(false, aVar.aqt ? 1 : 3, aVar.mO, "");
                }
            }
        }, (byte) 0);
    }

    private Presenter z(AdInfo adInfo) {
        if (com.kwad.sdk.core.response.b.a.dt(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate))) {
            if (com.kwad.sdk.core.response.b.b.dZ(adInfo)) {
                return new m();
            }
            return null;
        }
        if (com.kwad.sdk.core.response.b.b.dX(this.mAdInfo)) {
            return new o();
        }
        if (com.kwad.sdk.core.response.b.b.dZ(this.mAdInfo)) {
            return new m();
        }
        if (com.kwad.sdk.core.response.b.b.ec(this.mAdInfo)) {
            return new q();
        }
        if (as.isOrientationPortrait() && com.kwad.sdk.core.response.b.b.ed(this.mAdInfo)) {
            return new l();
        }
        if (as.isOrientationPortrait() && com.kwad.sdk.core.response.b.b.ee(this.mAdInfo)) {
            return new n();
        }
        if (as.isOrientationPortrait() && com.kwad.sdk.core.response.b.b.ef(this.mAdInfo)) {
            return new p();
        }
        return null;
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void am(int i) {
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.mStartTime = SystemClock.elapsedRealtime();
        this.Hc.Gp.a(this);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ksad_splash_webview_container);
        this.II = viewGroup;
        viewGroup.setVisibility(0);
        try {
            this.eU = new KsAdWebView(getContext());
            this.eU.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.II.addView(this.eU);
        } catch (Throwable unused) {
        }
        AdTemplate adTemplate = this.Hc.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.ID = false;
        this.IE = false;
        String cO = com.kwad.sdk.core.response.b.b.cO(this.mAdTemplate);
        if (this.eU == null || TextUtils.isEmpty(cO) || this.Hc.Gu) {
            mR();
        } else {
            this.IF = SystemClock.elapsedRealtime();
            com.kwad.components.ad.splashscreen.monitor.c.au(this.mAdTemplate);
            a(this.eU, cO);
            by.a(this.IJ, null, com.kwad.sdk.core.response.b.b.ej(this.mAdInfo));
        }
        this.Hc.a(this);
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.ca(getContext());
        }
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.cb(getContext());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void lX() {
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.cb(getContext());
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void mQ() {
        if (this.ID) {
            return;
        }
        this.ID = true;
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKx = com.kwad.components.ad.splashscreen.local.b.t(this.mAdInfo);
        com.kwad.sdk.core.adlog.c.d(this.Hc.mAdTemplate, (JSONObject) null, new com.kwad.sdk.core.adlog.c.b().dU(TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED).b(c0779a));
        com.kwad.components.core.webview.tachikoma.e.a.zz().cb(TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        com.kwad.sdk.core.j.a aVar;
        super.onUnbind();
        com.kwad.components.ad.splashscreen.e.b bVar = this.IC;
        if (bVar != null) {
            bVar.onUnbind();
        }
        com.kwad.sdk.core.g.d dVar = this.hf;
        if (dVar != null) {
            dVar.cb(getContext());
        }
        az azVar = this.IG;
        if (azVar != null) {
            azVar.yy();
            this.IG.yz();
        }
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null && (aVar = hVar.Gp) != null) {
            aVar.b(this);
        }
        bf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(final double d) {
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.a(1, getContext(), 157, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.s.7
                @Override // com.kwad.components.ad.splashscreen.h.a
                public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                    bVar.j(d);
                }
            });
        }
    }

    @Override // com.kwad.components.ad.splashscreen.e
    public final void i(boolean z, boolean z2) {
        com.kwad.sdk.core.d.c.d("SplashWebViewPresenter", "isClick: " + z + ", isActionBar: " + z2);
        a(!z, z2 ? 1 : 2, 132, null);
    }

    public static /* synthetic */ boolean a(s sVar, boolean z) {
        sVar.IH = true;
        return true;
    }

    private void a(KsAdWebView ksAdWebView, final String str) {
        ksAdWebView.setBackgroundColor(0);
        ksAdWebView.setVisibility(0);
        bc();
        a((WebView) ksAdWebView, str);
        ksAdWebView.setClientConfig(ksAdWebView.getClientConfig().fm(this.Hc.mAdTemplate).b(new com.kwad.sdk.core.webview.f() { // from class: com.kwad.components.ad.splashscreen.presenter.s.3
            @Override // com.kwad.sdk.core.webview.f, com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageFinished() {
                super.onPageFinished();
                com.kwad.components.ad.splashscreen.monitor.c.b(s.this.mAdTemplate, str, SystemClock.elapsedRealtime() - s.this.IF);
            }

            @Override // com.kwad.sdk.core.webview.f, com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onReceivedHttpError(int i, String str2, String str3) {
                super.onReceivedHttpError(i, str2, str3);
                by.c(s.this.IJ);
                s.this.mR();
                com.kwad.components.ad.splashscreen.monitor.c.a(s.this.mAdTemplate, str, SystemClock.elapsedRealtime() - s.this.IF, 2, str2);
            }
        }));
        com.kwad.components.ad.splashscreen.monitor.c.d(str, this.mAdTemplate);
        try {
            ksAdWebView.loadUrl(str);
        } catch (Throwable unused) {
            mR();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void a(WebView webView, String str) {
        bf();
        webView.getSettings().setAllowFileAccess(true);
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(webView);
        this.eW = aVar;
        a(aVar, str);
        webView.addJavascriptInterface(this.eW, "KwaiAd");
    }

    private void a(com.kwad.components.core.webview.a aVar, final String str) {
        aVar.a(new bc(this.eX, this.Hc.mApkDownloadHelper));
        aVar.a(mU());
        aVar.a(mT());
        aVar.a(new af(this.eX));
        aVar.a(new com.kwad.components.core.webview.tachikoma.b.f());
        aVar.a(new com.kwad.components.core.webview.jshandler.as(new as.b() { // from class: com.kwad.components.ad.splashscreen.presenter.s.4
            @Override // com.kwad.components.core.webview.jshandler.as.b
            public final void a(as.a aVar2) {
                com.kwad.sdk.core.d.c.d("SplashWebViewPresenter", "updatePageStatus: " + aVar2);
                by.c(s.this.IJ);
                if (aVar2.status != 1) {
                    com.kwad.components.ad.splashscreen.monitor.c.a(s.this.mAdTemplate, str, SystemClock.elapsedRealtime() - s.this.IF, 3, "");
                    s.this.mR();
                    return;
                }
                s.this.Hc.GF = SystemClock.elapsedRealtime() - s.this.mStartTime;
                if (s.this.IH) {
                    s.this.Hc.isWebTimeout = true;
                } else if (s.this.IG != null) {
                    s.this.IG.yw();
                    s.this.IG.yx();
                }
                if (com.kwad.sdk.core.response.b.b.eh(s.this.mAdInfo)) {
                    s.this.mQ();
                }
            }
        }, str));
        aVar.a(new bb(new bb.a() { // from class: com.kwad.components.ad.splashscreen.presenter.s.5
            @Override // com.kwad.components.core.webview.jshandler.bb.a
            public final void cL() {
                s.this.cF();
            }
        }));
        aVar.a(new am(this.eX));
        aVar.b(new com.kwad.components.core.webview.jshandler.o(this.eX));
        aVar.b(new com.kwad.components.core.webview.jshandler.n(this.eX));
        az azVar = new az();
        this.IG = azVar;
        aVar.a(azVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(boolean r10, int r11, int r12, java.lang.String r13) {
        /*
            r9 = this;
            com.kwad.components.ad.splashscreen.h r0 = r9.Hc
            r0.Z()
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            r1 = 1
            r0 = r0 ^ r1
            r2 = 0
            if (r11 != r1) goto L10
            r3 = r1
            goto L11
        L10:
            r3 = r2
        L11:
            if (r0 != 0) goto L4c
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            com.kwad.components.ad.splashscreen.h r5 = r9.Hc     // Catch: org.json.JSONException -> L2a
            if (r5 == 0) goto L4c
            com.kwad.components.ad.splashscreen.d.a r5 = r5.Gn     // Catch: org.json.JSONException -> L2a
            if (r5 == 0) goto L2d
            java.lang.String r6 = "duration"
            long r7 = r5.getCurrentPosition()     // Catch: org.json.JSONException -> L2a
            r4.put(r6, r7)     // Catch: org.json.JSONException -> L2a
            goto L2d
        L2a:
            r10 = move-exception
            r2 = r12
            goto L48
        L2d:
            if (r10 == 0) goto L32
            r2 = 153(0x99, float:2.14E-43)
            goto L36
        L32:
            if (r3 == 0) goto L36
            r2 = 132(0x84, float:1.85E-43)
        L36:
            com.kwad.sdk.core.adlog.c.b r10 = new com.kwad.sdk.core.adlog.c.b     // Catch: org.json.JSONException -> L47
            r10.<init>()     // Catch: org.json.JSONException -> L47
            com.kwad.sdk.core.adlog.c.b r10 = r10.dS(r2)     // Catch: org.json.JSONException -> L47
            com.kwad.components.ad.splashscreen.h r5 = r9.Hc     // Catch: org.json.JSONException -> L47
            com.kwad.sdk.core.response.model.AdTemplate r5 = r5.mAdTemplate     // Catch: org.json.JSONException -> L47
            com.kwad.sdk.core.adlog.c.a(r5, r10, r4)     // Catch: org.json.JSONException -> L47
            goto L4d
        L47:
            r10 = move-exception
        L48:
            com.kwad.sdk.core.d.c.printStackTrace(r10)
            goto L4d
        L4c:
            r2 = r12
        L4d:
            com.kwad.components.core.e.d.a$a r10 = new com.kwad.components.core.e.d.a$a
            com.kwad.components.ad.splashscreen.h r4 = r9.Hc
            com.kwad.sdk.core.view.AdBaseFrameLayout r4 = r4.mRootContainer
            android.content.Context r4 = r4.getContext()
            r10.<init>(r4)
            com.kwad.components.ad.splashscreen.h r4 = r9.Hc
            com.kwad.sdk.core.response.model.AdTemplate r4 = r4.mAdTemplate
            com.kwad.components.core.e.d.a$a r10 = r10.aF(r4)
            com.kwad.components.ad.splashscreen.h r4 = r9.Hc
            com.kwad.components.core.e.d.d r4 = r4.mApkDownloadHelper
            com.kwad.components.core.e.d.a$a r10 = r10.b(r4)
            com.kwad.components.core.e.d.a$a r10 = r10.as(r3)
            com.kwad.components.core.e.d.a$a r10 = r10.aD(r11)
            if (r0 == 0) goto L75
            goto L76
        L75:
            r12 = r2
        L76:
            com.kwad.components.core.e.d.a$a r10 = r10.aC(r12)
            com.kwad.components.core.e.d.a$a r10 = r10.ao(r13)
            com.kwad.components.core.e.d.a$a r10 = r10.aB(r1)
            com.kwad.components.core.e.d.a$a r10 = r10.au(r0)
            com.kwad.components.ad.splashscreen.presenter.s$2 r11 = new com.kwad.components.ad.splashscreen.presenter.s$2
            r11.<init>()
            com.kwad.components.core.e.d.a$a r10 = r10.a(r11)
            com.kwad.components.core.e.d.a.a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.splashscreen.presenter.s.a(boolean, int, int, java.lang.String):void");
    }
}
