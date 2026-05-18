package com.kwad.components.core.webview;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.c.b;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge;
import com.kwad.components.core.webview.jsPublicBridge.KSAdPublicJSBridge;
import com.kwad.components.core.webview.jshandler.aa;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.ai;
import com.kwad.components.core.webview.jshandler.aj;
import com.kwad.components.core.webview.jshandler.al;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.ar;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.au;
import com.kwad.components.core.webview.jshandler.aw;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.components.core.webview.jshandler.bh;
import com.kwad.components.core.webview.jshandler.i;
import com.kwad.components.core.webview.jshandler.m;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.webview.jshandler.q;
import com.kwad.components.core.webview.jshandler.r;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.v;
import com.kwad.components.core.webview.jshandler.w;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.components.core.webview.tachikoma.b.f;
import com.kwad.components.core.webview.tachikoma.b.j;
import com.kwad.components.core.webview.tachikoma.b.k;
import com.kwad.components.core.webview.tachikoma.b.l;
import com.kwad.components.core.webview.tachikoma.b.s;
import com.kwad.components.core.webview.tachikoma.c.g;
import com.kwad.components.core.webview.tachikoma.c.t;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.core.download.d;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.utils.ae;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private KsAdWebView MV;
    private KsAdWebView.c ady;
    private ViewGroup anU;
    private com.kwad.components.core.webview.a.a anV;
    private aw anW;
    private d anX;
    private boolean anY;
    private com.kwad.components.core.webview.jshandler.a.c anZ;
    private KSAdPublicJSBridge aoa;
    private KSAdChinaMobileJSBridge aob;
    private boolean aoc = false;
    private as.b aod = new as.b() { // from class: com.kwad.components.core.webview.b.13
        @Override // com.kwad.components.core.webview.jshandler.as.b
        public final void a(as.a aVar) {
            if (b.this.iY != null) {
                b.this.iY.a(aVar);
            }
        }
    };
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private c iY;
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private String mPageUrl;

    public static class a {
        private KsAdWebView MV;
        private KsAdWebView.c ady;
        private ViewGroup anU;
        private boolean anY;
        private com.kwad.components.core.webview.jshandler.a.c anZ;
        private c iY;
        private AdTemplate mAdTemplate;
        private com.kwad.components.core.e.d.d mApkDownloadHelper;
        private String mPageUrl;
        private JSONObject mReportExtData;

        @Nullable
        public final a a(c cVar) {
            this.iY = cVar;
            return this;
        }

        @Nullable
        public final a b(KsAdWebView.c cVar) {
            this.ady = cVar;
            return this;
        }

        @Nullable
        public final a be(AdTemplate adTemplate) {
            this.mAdTemplate = adTemplate;
            return this;
        }

        public final a bj(boolean z) {
            this.anY = z;
            return this;
        }

        @NonNull
        public final a bs(String str) {
            this.mPageUrl = str;
            return this;
        }

        @NonNull
        public final a f(KsAdWebView ksAdWebView) {
            this.MV = ksAdWebView;
            return this;
        }

        public final AdTemplate getAdTemplate() {
            return this.mAdTemplate;
        }

        public final com.kwad.components.core.e.d.d iq() {
            return this.mApkDownloadHelper;
        }

        @NonNull
        public final a m(ViewGroup viewGroup) {
            this.anU = viewGroup;
            return this;
        }

        public final String tS() {
            return this.mPageUrl;
        }

        public final KsAdWebView.c us() {
            return this.ady;
        }

        public final ViewGroup yg() {
            return this.anU;
        }

        public final KsAdWebView yh() {
            return this.MV;
        }

        public final c yi() {
            return this.iY;
        }

        public final boolean yj() {
            return this.anY;
        }

        public final com.kwad.components.core.webview.jshandler.a.c yk() {
            return this.anZ;
        }

        public final a a(com.kwad.components.core.webview.jshandler.a.c cVar) {
            this.anZ = cVar;
            return this;
        }

        public final a f(com.kwad.components.core.e.d.d dVar) {
            this.mApkDownloadHelper = dVar;
            return this;
        }

        public final a f(JSONObject jSONObject) {
            this.mReportExtData = jSONObject;
            return this;
        }
    }

    private void bc() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(this.mAdTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        bVar2.mScreenOrientation = 0;
        bVar2.acz = this.MV;
        bVar2.ads = this.anU;
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
        com.kwad.components.core.webview.a.a aVar2 = this.anV;
        if (aVar2 != null) {
            aVar2.destroy();
            this.anV = null;
        }
        KSAdPublicJSBridge kSAdPublicJSBridge = this.aoa;
        if (kSAdPublicJSBridge != null) {
            kSAdPublicJSBridge.destroy();
            this.aoa = null;
        }
        if (this.aob != null) {
            this.aob = null;
        }
    }

    private static String br(String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                return Uri.parse(str).getHost();
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        return "";
    }

    private void e(KsAdWebView ksAdWebView) {
        bf();
        com.kwad.components.core.webview.a.a aVar = new com.kwad.components.core.webview.a.a(ksAdWebView, this.eX);
        this.anV = aVar;
        ksAdWebView.addJavascriptInterface(aVar, "KwaiAdForThird");
    }

    private void fv() {
        this.MV.setClientConfig(this.MV.getClientConfig().fm(this.mAdTemplate).eK(ye()).b(yd()).a(yc()).c(this.ady));
    }

    @NonNull
    private com.kwad.sdk.core.webview.d.a.a getClickListener() {
        return new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.core.webview.b.2
            @Override // com.kwad.sdk.core.webview.d.a.a
            public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
                if (b.this.iY != null) {
                    b.this.iY.a(aVar);
                }
            }
        };
    }

    private boolean xZ() {
        c cVar = this.iY;
        if (cVar == null) {
            return false;
        }
        return cVar.uy();
    }

    private boolean ya() {
        return false;
    }

    private am.a yb() {
        return new am.a() { // from class: com.kwad.components.core.webview.b.3
            @Override // com.kwad.components.core.webview.jshandler.am.a
            public final void onAdShow() {
                if (b.this.iY != null) {
                    b.this.iY.onAdShow();
                }
            }
        };
    }

    @NonNull
    private KsAdWebView.b yc() {
        return new KsAdWebView.b() { // from class: com.kwad.components.core.webview.b.4
            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onFailed() {
                if (b.this.anW != null) {
                    b.this.anW.onFailed();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onSuccess() {
                if (b.this.anW != null) {
                    b.this.anW.onSuccess();
                }
            }
        };
    }

    private KsAdWebView.e yd() {
        return new KsAdWebView.e() { // from class: com.kwad.components.core.webview.b.5
            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageFinished() {
                if (b.this.iY != null) {
                    b.this.iY.onPageFinished();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onReceivedHttpError(int i, String str, String str2) {
                if (b.this.iY != null) {
                    b.this.iY.onReceivedHttpError(i, str, str2);
                }
            }
        };
    }

    private int ye() {
        return com.kwad.sdk.core.response.b.a.V(e.eM(this.mAdTemplate)) ? 5 : 1;
    }

    public final void bi(boolean z) {
        this.aoc = true;
    }

    public final void kQ() {
        bf();
        if (this.anX != null) {
            com.kwad.sdk.core.download.b.Lt().a(this.anX);
        }
        this.anZ = null;
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void b(KsAdWebView ksAdWebView) {
        bf();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(ksAdWebView);
        this.eW = aVar;
        b(aVar, this.eX);
        c cVar = this.iY;
        if (cVar != null) {
            cVar.a(this.eW, this.eX);
        }
        ksAdWebView.addJavascriptInterface(this.eW, "KwaiAd");
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void c(KsAdWebView ksAdWebView) {
        KSAdPublicJSBridge kSAdPublicJSBridge = new KSAdPublicJSBridge(ksAdWebView);
        this.aoa = kSAdPublicJSBridge;
        ksAdWebView.addJavascriptInterface(kSAdPublicJSBridge, "KwaiAdPublic");
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void d(KsAdWebView ksAdWebView) {
        KSAdChinaMobileJSBridge kSAdChinaMobileJSBridge = new KSAdChinaMobileJSBridge(ksAdWebView);
        this.aob = kSAdChinaMobileJSBridge;
        ksAdWebView.addJavascriptInterface(kSAdChinaMobileJSBridge, "KSAdChinaMobile");
    }

    public final void a(a aVar) {
        this.mPageUrl = aVar.tS();
        this.mAdTemplate = aVar.getAdTemplate();
        this.anU = aVar.yg();
        this.MV = aVar.yh();
        this.iY = aVar.yi();
        this.mApkDownloadHelper = aVar.iq();
        this.anY = aVar.yj();
        this.ady = aVar.us();
        this.anZ = aVar.yk();
        fv();
        a(this.iY, this.MV);
        bc();
        if (com.kwad.sdk.core.config.e.KT().contains(br(this.mPageUrl)) && this.aoc) {
            return;
        }
        if (com.kwad.sdk.core.response.b.a.R(e.eM(this.mAdTemplate))) {
            e(this.MV);
        } else if (com.kwad.sdk.core.response.b.b.fk(this.mPageUrl)) {
            b(this.MV);
        }
        c(this.MV);
        d(this.MV);
    }

    private void b(com.kwad.components.core.webview.a aVar, com.kwad.sdk.core.webview.b bVar) {
        az azVar = new az();
        aVar.a(azVar);
        a(azVar);
        aVar.a(new v());
        aVar.a(new com.kwad.components.core.webview.jshandler.d());
        aVar.a(new w());
        aVar.a(new q());
        aVar.a(new r());
        am amVar = new am(bVar);
        aVar.b(new o(bVar));
        aVar.b(new n(bVar));
        amVar.a(yb());
        aVar.a(amVar);
        aVar.a(new af(bVar));
        aVar.a(new f());
        if (this.mApkDownloadHelper == null) {
            this.mApkDownloadHelper = new com.kwad.components.core.e.d.d(this.mAdTemplate);
        }
        if (!this.anY) {
            aVar.a(new ac(this.eX, this.mApkDownloadHelper, getClickListener(), xZ(), false, true));
            aVar.a(new z(this.eX, this.mApkDownloadHelper, getClickListener(), xZ(), 0, ya(), true));
        }
        aVar.a(new bc(this.eX, this.mApkDownloadHelper));
        aVar.a(new au(this.eX));
        aVar.a(new ar(this.eX.acz.getContext(), this.mAdTemplate));
        aVar.a(new bh(new bh.a() { // from class: com.kwad.components.core.webview.b.1
            @Override // com.kwad.components.core.webview.jshandler.bh.a
            public final void yf() {
                if (com.kwad.sdk.core.response.b.b.dL(b.this.mAdTemplate)) {
                    com.kwad.components.core.e.c.b.a(b.this.eX.acz.getContext(), new b.a().aD(b.this.mAdTemplate).am(com.kwad.sdk.core.response.b.b.dK(b.this.mAdTemplate)).pv());
                }
            }
        }));
        aVar.a(new aj(this.eX));
        aVar.a(new as(this.aod, this.mPageUrl));
        aw awVar = new aw();
        this.anW = awVar;
        aVar.a(awVar);
        aVar.a(new aa(new com.kwad.sdk.core.webview.d.a.b() { // from class: com.kwad.components.core.webview.b.6
            @Override // com.kwad.sdk.core.webview.d.a.b
            public final void b(WebCloseStatus webCloseStatus) {
                if (b.this.iY != null) {
                    b.this.iY.a(webCloseStatus);
                }
            }
        }));
        s sVar = new s();
        sVar.a(new s.a() { // from class: com.kwad.components.core.webview.b.7
            @Override // com.kwad.components.core.webview.tachikoma.b.s.a
            public final void a(t tVar) {
                if (TextUtils.isEmpty(tVar.message)) {
                    return;
                }
                ae.d(b.this.eX.acz.getContext(), tVar.message, 0L);
            }
        });
        aVar.a(sVar);
        aVar.a(new k());
        aVar.a(new ai(bVar));
        if (com.kwad.sdk.core.response.b.a.aJ(e.eM(this.mAdTemplate))) {
            final l lVar = new l();
            aVar.a(lVar);
            this.anX = new d(this.mAdTemplate) { // from class: com.kwad.components.core.webview.b.8
                @Override // com.kwad.sdk.core.download.d, com.kwad.sdk.core.download.c
                public final void b(String str, String str2, com.kwad.sdk.core.download.e eVar) {
                    super.b(str, str2, eVar);
                    com.kwad.components.core.webview.tachikoma.c.b bVar2 = new com.kwad.components.core.webview.tachikoma.c.b();
                    bVar2.atD = 1;
                    lVar.a(bVar2);
                }
            };
            com.kwad.sdk.core.download.b.Lt().a(this.anX, this.mAdTemplate);
        }
        aVar.a(new com.kwad.components.core.webview.tachikoma.b.d() { // from class: com.kwad.components.core.webview.b.9
            @Override // com.kwad.components.core.webview.tachikoma.b.d
            public final void a(g gVar) {
                com.kwad.components.core.p.a.vK().a(gVar.actionType, b.this.mAdTemplate, gVar.Qk);
            }
        });
        aVar.a(new j() { // from class: com.kwad.components.core.webview.b.10
            @Override // com.kwad.components.core.webview.tachikoma.b.j
            public final void a(com.kwad.components.core.webview.tachikoma.c.o oVar) {
                super.a(oVar);
                AdWebViewActivityProxy.launch(b.this.eX.acz.getContext(), new AdWebViewActivityProxy.a.C0726a().aW(oVar.title).aX(oVar.url).aQ(true).aU(b.this.mAdTemplate).tZ());
            }
        });
        aVar.a(new com.kwad.components.core.webview.jshandler.f());
        aVar.a(new i());
        aVar.a(new com.kwad.components.core.webview.jshandler.l());
        aVar.a(new com.kwad.components.core.webview.jshandler.e());
        com.kwad.components.core.webview.jshandler.ae aeVar = new com.kwad.components.core.webview.jshandler.ae(this.eX);
        aeVar.a(new ae.c() { // from class: com.kwad.components.core.webview.b.11
            @Override // com.kwad.components.core.webview.jshandler.ae.c
            public final void c(ae.a aVar2) {
                if (b.this.iY != null) {
                    b.this.iY.b(aVar2);
                }
            }
        });
        aVar.a(aeVar);
        aVar.a(new m(this.eX.acz.getContext(), this.mAdTemplate));
        aVar.a(new al(this.eX, new al.b() { // from class: com.kwad.components.core.webview.b.12
            @Override // com.kwad.components.core.webview.jshandler.al.b
            public final void a(al.a aVar2) {
                if (b.this.iY != null) {
                    b.this.iY.a(aVar2);
                }
            }
        }));
        aVar.a(new com.kwad.components.core.webview.jshandler.k());
        aVar.a(new u());
        aVar.a(new com.kwad.components.core.webview.jshandler.t());
        aVar.a(new com.kwad.components.core.webview.jshandler.s());
        aVar.a(new com.kwad.components.core.webview.jshandler.a.f(this.eX.getContext()));
        aVar.a(new com.kwad.components.core.webview.jshandler.a.d(this.eX.getContext()));
        aVar.a(new com.kwad.components.core.webview.jshandler.a.b(this.anZ));
        aVar.a(new com.kwad.components.core.webview.jshandler.a.a());
        aVar.a(new com.kwad.components.core.webview.jshandler.a.e(this.eX.getContext()));
    }

    private void a(az azVar) {
        c cVar = this.iY;
        if (cVar == null) {
            return;
        }
        cVar.a(azVar);
    }

    private static void a(c cVar, WebView webView) {
        if (cVar == null || !cVar.ux()) {
            return;
        }
        webView.getSettings().setAllowFileAccess(true);
    }
}
