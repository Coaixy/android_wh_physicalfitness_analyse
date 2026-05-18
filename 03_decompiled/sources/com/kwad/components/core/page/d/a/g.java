package com.kwad.components.core.page.d.a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.d.a.f;
import com.kwad.components.core.webview.b;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.av;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bg;
import com.kwad.components.core.webview.jshandler.bi;
import com.kwad.components.core.webview.tachikoma.c.l;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.download.a.b;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.a.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ao;
import com.kwad.sdk.utils.by;
import java.net.URI;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends a implements com.kwad.components.core.webview.jshandler.a.c {
    private static final Handler iS = new Handler(Looper.getMainLooper());
    public AdWebViewActivityProxy.a acX;
    private az adZ;
    private av aea;
    private bi aeb;
    private String aec;
    private Runnable aed;
    private com.kwad.components.core.webview.b iX;
    public AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    private boolean adg = false;
    private boolean adY = false;
    private boolean aee = false;
    private final com.kwad.sdk.core.c.c AR = new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.core.page.d.a.g.3
        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        /* renamed from: onActivityDestroyed */
        public final void b(Activity activity) {
            super.b(activity);
            if (g.this.mAdWebView == null || g.this.getActivity() == null || !g.this.getActivity().equals(activity)) {
                return;
            }
            g.this.mAdWebView.onActivityDestroy();
            g.a(g.this, (KsAdWebView) null);
        }

        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        /* renamed from: onActivityPaused */
        public final void c(Activity activity) {
            super.c(activity);
            g.this.hide();
        }

        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        /* renamed from: onActivityResumed */
        public final void d(Activity activity) {
            super.d(activity);
            g.this.show();
        }
    };
    private com.kwad.components.core.webview.jshandler.b adA = new com.kwad.components.core.webview.jshandler.b() { // from class: com.kwad.components.core.page.d.a.g.4
        @Override // com.kwad.components.core.webview.jshandler.b
        public final void uw() {
            if (g.this.aea != null) {
                g.this.aea.yv();
            }
        }
    };
    private com.kwad.components.core.webview.c iY = new com.kwad.components.core.webview.c() { // from class: com.kwad.components.core.page.d.a.g.5
        @Override // com.kwad.components.core.webview.c
        public final void a(com.kwad.components.core.webview.a aVar, com.kwad.sdk.core.webview.b bVar) {
            aVar.a(new bg(new bg.b() { // from class: com.kwad.components.core.page.d.a.g.5.1
                @Override // com.kwad.components.core.webview.jshandler.bg.b
                public final void a(bg.a aVar2) {
                    f.a aVar3 = g.this.adv.adz;
                    if (aVar3 == null || aVar2 == null) {
                        return;
                    }
                    aVar3.bn(aVar2.visibility);
                }
            }));
            g.this.aea = new av(new av.b() { // from class: com.kwad.components.core.page.d.a.g.5.2
                @Override // com.kwad.components.core.webview.jshandler.av.b
                public final void uz() {
                    g gVar = g.this;
                    gVar.adv.a(gVar.adA);
                }
            });
            g.this.aeb = new bi(new bi.a() { // from class: com.kwad.components.core.page.d.a.g.5.3
                @Override // com.kwad.components.core.webview.jshandler.bi.a
                public final void uA() {
                    g.this.adv.uk();
                }
            });
            aVar.a(g.this.aea);
            aVar.a(g.this.aeb);
            aVar.a(new com.kwad.components.core.webview.tachikoma.b.b(bVar, g.this.adv.mAdTemplate));
            l lVar = new l();
            lVar.atM = g.this.adv.mAutoShow ? 1 : 0;
            aVar.a(new com.kwad.components.core.webview.tachikoma.b.g(lVar));
        }

        @Override // com.kwad.components.core.webview.c
        public final void onPageFinished() {
            g.this.adg = true;
            if (!g.this.adY) {
                g.b(g.this, true);
                g gVar = g.this;
                com.kwad.sdk.commercial.f.a.n(gVar.mAdTemplate, gVar.acX.tT(), g.this.acX.tS());
            }
            if (g.this.adv.ul()) {
                g.this.show();
            }
        }

        @Override // com.kwad.components.core.webview.c
        public final void onReceivedHttpError(int i, String str, String str2) {
            String uri;
            g.this.adg = false;
            try {
                URI uri2 = new URI(g.this.acX.tS());
                if (TextUtils.isEmpty(uri2.getPath())) {
                    uri = new URI(g.this.acX.tS() + "/").normalize().toString();
                } else {
                    uri = uri2.normalize().toString();
                }
                if (!TextUtils.equals(str2, g.this.acX.tS()) && !TextUtils.equals(str2, uri)) {
                    g gVar = g.this;
                    com.kwad.sdk.commercial.f.a.b(gVar.mAdTemplate, gVar.acX.tT(), g.this.acX.tS(), i, str);
                    return;
                }
                g gVar2 = g.this;
                com.kwad.sdk.commercial.f.a.a(gVar2.mAdTemplate, gVar2.acX.tT(), g.this.acX.tS(), i, str);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }

        @Override // com.kwad.components.core.webview.c
        public final boolean ux() {
            return true;
        }

        @Override // com.kwad.components.core.webview.c
        public final boolean uy() {
            return true;
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(az azVar) {
            g.this.adZ = azVar;
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(as.a aVar) {
            g.this.adv.adD = aVar.isSuccess();
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(WebCloseStatus webCloseStatus) {
            com.kwad.sdk.core.webview.d.a.b bVar = g.this.adv.mWebCardCloseListener;
            if (bVar != null) {
                bVar.b(webCloseStatus);
            }
        }
    };

    private void fv() {
        com.kwad.components.core.webview.b bVar = new com.kwad.components.core.webview.b();
        this.iX = bVar;
        bVar.bi(true);
        this.iX.a(new b.a().be(this.adv.mAdTemplate).bs(this.adv.mPageUrl).f(this.mAdWebView).m(this.adv.mRootContainer).a(this.iY).b(this.adv.ady).a(this));
        uu();
        com.kwad.sdk.commercial.f.a.m(this.mAdTemplate, this.acX.tT(), this.acX.tS());
        if (this.mAdWebView.getClientConfig() != null) {
            this.mAdWebView.getClientConfig().a(new KsAdWebView.d() { // from class: com.kwad.components.core.page.d.a.g.1
                @Override // com.kwad.sdk.core.webview.KsAdWebView.d
                public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    com.kwad.sdk.core.d.c.w("LandPageWebViewLoadPresenter", "shouldOverrideUrlLoading url=" + str);
                    com.kwad.sdk.core.webview.b.c.b.ag(g.this.mAdWebView.getUniqueId(), "shouldOverrideUrlLoading");
                    AdInfo eM = com.kwad.sdk.core.response.b.e.eM(g.this.mAdTemplate);
                    g.this.aec = str;
                    if (!com.kwad.sdk.core.response.b.a.bo(eM) || !ao.dx(g.this.adv.mContext) || !ao.hO(str)) {
                        return false;
                    }
                    final c.a clientConfig = g.this.mAdWebView.getClientConfig();
                    final com.kwad.components.core.urlReplace.c cVar = new com.kwad.components.core.urlReplace.c();
                    final Object obj = new Object();
                    g.this.aed = new Runnable() { // from class: com.kwad.components.core.page.d.a.g.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            synchronized (obj) {
                                try {
                                    com.kwad.components.core.urlReplace.c cVar2 = cVar;
                                    if (cVar2 != null) {
                                        cVar2.wA();
                                    }
                                    c.a aVar = clientConfig;
                                    if (aVar != null && aVar.Pu() && clientConfig.Po()) {
                                        g gVar = g.this;
                                        if (gVar.a(clientConfig, gVar.aec) == 1) {
                                            com.kwad.sdk.core.adlog.c.h(g.this.mAdTemplate, false);
                                        } else {
                                            com.kwad.sdk.core.adlog.c.i(g.this.mAdTemplate, false);
                                        }
                                    } else {
                                        com.kwad.sdk.core.d.c.i("LandPageWebViewLoadPresenter", "deeplink unable");
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    };
                    g.iS.postDelayed(g.this.aed, com.kwad.sdk.core.response.b.a.bp(eM));
                    cVar.a(str, new com.kwad.components.core.urlReplace.a() { // from class: com.kwad.components.core.page.d.a.g.1.2
                        @Override // com.kwad.components.core.urlReplace.a
                        public final void onSuccess(String str2) {
                            synchronized (obj) {
                                try {
                                    g.this.aec = str2;
                                    if (g.this.aed != null) {
                                        g.iS.removeCallbacks(g.this.aed);
                                    }
                                    c.a aVar = clientConfig;
                                    if (aVar != null && aVar.Pu() && clientConfig.Po()) {
                                        g gVar = g.this;
                                        if (gVar.a(clientConfig, gVar.aec) == 1) {
                                            com.kwad.sdk.core.adlog.c.h(g.this.mAdTemplate, true);
                                        } else {
                                            com.kwad.sdk.core.adlog.c.i(g.this.mAdTemplate, true);
                                        }
                                    } else {
                                        com.kwad.sdk.core.d.c.i("LandPageWebViewLoadPresenter", "deeplink unable");
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                    return true;
                }
            });
        }
        this.mAdWebView.loadUrl(this.adv.mPageUrl);
        this.mAdWebView.onActivityCreate();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void uu() {
        KsAdWebView ksAdWebView;
        this.mAdWebView.setClientConfig(this.mAdWebView.getClientConfig().bU(true).fm(this.adv.mAdTemplate).bQ(false));
        if (com.kwad.sdk.core.response.b.a.bP(com.kwad.sdk.core.response.b.e.eM(this.adv.mAdTemplate)) > 0) {
            by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.page.d.a.g.6
                @Override // java.lang.Runnable
                @SuppressLint({"SetTextI18n"})
                public final void run() {
                    if (g.this.mAdWebView != null) {
                        g.this.mAdWebView.getClientConfig().bQ(true);
                        g.this.mAdWebView.getClientConfig().bS(true);
                    }
                }
            }, com.kwad.sdk.core.response.b.a.bP(com.kwad.sdk.core.response.b.e.eM(this.adv.mAdTemplate)));
        } else if (com.kwad.sdk.core.response.b.a.bP(com.kwad.sdk.core.response.b.e.eM(this.adv.mAdTemplate)) == 0 && (ksAdWebView = this.mAdWebView) != null) {
            ksAdWebView.getClientConfig().bQ(true);
        }
        this.mAdWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.core.page.d.a.g.7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                g.this.mAdWebView.getClientConfig().bQ(true);
                g.this.mAdWebView.getClientConfig().bR(true);
                return false;
            }
        });
    }

    @Override // com.kwad.components.core.page.d.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        b bVar = this.adv;
        this.acX = bVar.acX;
        this.mAdTemplate = bVar.mAdTemplate;
        fv();
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(this.AR);
    }

    public final void hide() {
        az azVar = this.adZ;
        if (azVar != null) {
            azVar.yy();
        }
        KsAdWebView ksAdWebView = this.adv.mAdWebView;
        if (ksAdWebView != null) {
            ksAdWebView.setVisibility(8);
        }
        az azVar2 = this.adZ;
        if (azVar2 != null) {
            azVar2.yz();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mAdWebView = (KsAdWebView) findViewById(R.id.ksad_video_webview);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.iX.kQ();
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.b(this.AR);
    }

    public final void show() {
        if (this.adg) {
            az azVar = this.adZ;
            if (azVar != null) {
                azVar.yw();
            }
            try {
                KsAdWebView ksAdWebView = this.adv.mAdWebView;
                if (ksAdWebView != null) {
                    ksAdWebView.setVisibility(0);
                }
            } catch (Exception e) {
                com.kwad.components.core.d.a.reportSdkCaughtException(e);
            }
            az azVar2 = this.adZ;
            if (azVar2 != null) {
                azVar2.yx();
            }
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.a.c
    public final void uf() {
        Activity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static /* synthetic */ boolean b(g gVar, boolean z) {
        gVar.adY = true;
        return true;
    }

    public static /* synthetic */ KsAdWebView a(g gVar, KsAdWebView ksAdWebView) {
        gVar.mAdWebView = null;
        return null;
    }

    public final int a(@NonNull c.a aVar, String str) {
        boolean z;
        int I;
        try {
            z = com.kwad.sdk.core.response.b.a.cp(com.kwad.sdk.core.response.b.e.eM(aVar.getAdTemplate()));
        } catch (Throwable unused) {
            z = false;
        }
        com.kwad.sdk.core.adlog.c.a aVar2 = new com.kwad.sdk.core.adlog.c.a();
        if (z) {
            if (aVar2.Ql == null) {
                aVar2.Ql = new a.C0779a();
            }
            aVar2.Ql.aKE = true;
            I = com.kwad.sdk.core.download.a.b.a(aVar.getContext(), str, new b.a() { // from class: com.kwad.components.core.page.d.a.g.2
                @Override // com.kwad.sdk.core.download.a.b.a
                public final void aJ(int i) {
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void onError(Throwable th) {
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void onPreStart() {
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void onStart() {
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void onSuccess() {
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void qs() {
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final boolean qt() {
                    return true;
                }
            });
        } else {
            I = com.kwad.sdk.core.download.a.b.I(aVar.getContext(), str);
        }
        if (I == 1) {
            if (aVar.ob() != null) {
                aVar.ob().onSuccess();
            }
            com.kwad.sdk.core.adlog.c.c(aVar.getAdTemplate(), "", 2, aVar2);
            com.kwad.sdk.core.adlog.c.l(aVar.getAdTemplate(), z);
        } else {
            if (aVar.ob() != null) {
                aVar.ob().onFailed();
            }
            if (I == -1 && !this.aee) {
                this.aee = true;
                com.kwad.sdk.core.adlog.c.d(aVar.getAdTemplate(), "", 2, aVar2);
                com.kwad.sdk.core.adlog.c.a(aVar.getAdTemplate(), z, 0);
            } else if (I == 0 && TextUtils.isEmpty(str)) {
                com.kwad.sdk.core.adlog.c.a(aVar.getAdTemplate(), z, 3);
            } else if (I == 0 && aVar.getContext() == null) {
                com.kwad.sdk.core.adlog.c.a(aVar.getAdTemplate(), z, 4);
            }
        }
        return I;
    }
}
