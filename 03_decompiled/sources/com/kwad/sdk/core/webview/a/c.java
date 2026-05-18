package com.kwad.sdk.core.webview.a;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.annotation.NonNull;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.download.a.b;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.service.ServiceProvider;
import com.tencent.smtt.sdk.WebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends com.kwad.sdk.core.webview.a.a {
    private a Nd;
    private boolean bbo = false;
    private boolean bbp = false;
    private boolean bbq = false;
    private boolean bbr = false;
    private boolean aee = false;

    public static class a {
        private int acN;
        private KsAdWebView.c ady;
        private KsAdWebView.b asB;
        private boolean bbA;
        private KsAdWebView.e bbt;
        private KsAdWebView.d bbu;
        private boolean bbv;
        private AdTemplate mAdTemplate;
        private Context mContext;
        private boolean bbw = true;
        private boolean bbx = true;
        private boolean bby = false;
        private boolean bbz = false;
        private boolean bbn = true;
        private boolean bbB = false;
        private long bbC = 600;
        private long bbD = 0;

        public a(Context context) {
            this.mContext = context;
        }

        private boolean Pn() {
            return this.bbB;
        }

        public final KsAdWebView.d Pm() {
            return this.bbu;
        }

        public final boolean Po() {
            return this.bbx;
        }

        public final boolean Pp() {
            return this.bby;
        }

        public final boolean Pq() {
            return this.bbz;
        }

        public final boolean Pr() {
            return this.bbn;
        }

        public final boolean Ps() {
            return this.bbw;
        }

        public final boolean Pt() {
            return this.bbA;
        }

        public final boolean Pu() {
            if (!Pn()) {
                return true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.bbD;
            return j > 0 && currentTimeMillis - j <= this.bbC;
        }

        public final boolean Pv() {
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate == null) {
                return false;
            }
            return com.kwad.sdk.core.response.b.a.dC(e.eM(adTemplate));
        }

        public final boolean Pw() {
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate == null) {
                return false;
            }
            return com.kwad.sdk.core.response.b.a.dD(e.eM(adTemplate));
        }

        public final a a(KsAdWebView.d dVar) {
            this.bbu = dVar;
            return this;
        }

        public final void aO(long j) {
            this.bbD = j;
        }

        public final a b(KsAdWebView.e eVar) {
            this.bbt = eVar;
            return this;
        }

        public final a bO(boolean z) {
            this.bbB = true;
            return this;
        }

        public final a bP(boolean z) {
            this.bbv = true;
            return this;
        }

        public final a bQ(boolean z) {
            this.bbx = z;
            return this;
        }

        public final a bR(boolean z) {
            this.bby = true;
            return this;
        }

        public final a bS(boolean z) {
            this.bbz = true;
            return this;
        }

        public final a bT(boolean z) {
            this.bbw = z;
            return this;
        }

        public final a bU(boolean z) {
            this.bbA = true;
            return this;
        }

        public final a c(KsAdWebView.c cVar) {
            this.ady = cVar;
            return this;
        }

        public final a eK(int i) {
            this.acN = i;
            return this;
        }

        public final a fm(AdTemplate adTemplate) {
            this.mAdTemplate = adTemplate;
            return this;
        }

        public final AdTemplate getAdTemplate() {
            return this.mAdTemplate;
        }

        public final Context getContext() {
            return this.mContext;
        }

        public final KsAdWebView.e jB() {
            return this.bbt;
        }

        public final KsAdWebView.b ob() {
            return this.asB;
        }

        public final com.kwad.sdk.core.adlog.c.a pM() {
            return com.kwad.sdk.core.adlog.c.a.Jb().dQ(this.acN).dR(this.bbv ? 1 : 0);
        }

        public final void release() {
            this.asB = null;
            this.bbu = null;
            this.ady = null;
            this.bbt = null;
            this.mContext = null;
            this.mAdTemplate = null;
        }

        public final KsAdWebView.c us() {
            return this.ady;
        }

        public final a a(KsAdWebView.b bVar) {
            this.asB = bVar;
            return this;
        }
    }

    private int a(@NonNull a aVar, String str) {
        boolean z;
        int I;
        try {
            z = com.kwad.sdk.core.response.b.a.cp(e.eM(aVar.getAdTemplate()));
        } catch (Throwable unused) {
            z = false;
        }
        com.kwad.sdk.core.adlog.c.a aVar2 = new com.kwad.sdk.core.adlog.c.a();
        if (z) {
            if (aVar2.Ql == null) {
                aVar2.Ql = new a.C0779a();
            }
            aVar2.Ql.aKE = true;
            I = com.kwad.sdk.core.download.a.b.a(aVar.getContext(), str, new b.a() { // from class: com.kwad.sdk.core.webview.a.c.1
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

    private void eI(int i) {
        if (this.Nd.Pp()) {
            if (this.bbr) {
                return;
            }
            this.bbr = true;
            com.kwad.sdk.core.adlog.c.cx(this.Nd.getAdTemplate());
            return;
        }
        if (this.bbq) {
            return;
        }
        this.bbq = true;
        if (this.Nd.Pq()) {
            com.kwad.sdk.core.adlog.c.j(this.Nd.getAdTemplate(), i, 2);
        } else if (i == 0) {
            com.kwad.sdk.core.adlog.c.j(this.Nd.getAdTemplate(), i, 1);
        } else {
            com.kwad.sdk.core.adlog.c.j(this.Nd.getAdTemplate(), i, 0);
        }
    }

    private void eJ(int i) {
        if (this.bbp) {
            return;
        }
        this.bbp = true;
        if (!this.Nd.Pp()) {
            if (i < 0 && i != -1000) {
                com.kwad.sdk.core.adlog.c.k(this.Nd.getAdTemplate(), i, 1);
                return;
            } else if (!this.Nd.Pq() && i > 0) {
                com.kwad.sdk.core.adlog.c.k(this.Nd.getAdTemplate(), i, 2);
                return;
            }
        }
        com.kwad.sdk.core.adlog.c.k(this.Nd.getAdTemplate(), i, 0);
    }

    private boolean fF(String str) {
        int i;
        try {
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
        if (!str.startsWith("http") && !str.startsWith("https")) {
            if (!str.startsWith(WebView.SCHEME_TEL) && !str.startsWith("sms:")) {
                a aVar = this.Nd;
                if (aVar != null) {
                    try {
                        i = com.kwad.sdk.core.response.b.a.bQ(e.eM(aVar.getAdTemplate()));
                    } catch (Throwable unused) {
                        i = -1000;
                    }
                    if (!this.Nd.Pp() && !this.bbo) {
                        this.bbo = true;
                        com.kwad.sdk.core.adlog.c.u(this.Nd.getAdTemplate(), i);
                    }
                    if (this.Nd.Po()) {
                        eI(i);
                        a(this.Nd, str);
                        return true;
                    }
                    if (fG(str)) {
                        eJ(i);
                        return true;
                    }
                    eJ(i);
                }
                return false;
            }
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str));
            a aVar2 = this.Nd;
            if (aVar2 != null) {
                aVar2.getContext().startActivity(intent);
            }
            return true;
        }
        return false;
    }

    private static boolean fG(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("hwfastapp://") || str.startsWith("hap://app") || str.startsWith("intent://hapjs.org/") || str.startsWith("intent://");
    }

    public final void Q(String str) {
        this.mUniqueId = str;
    }

    public final void destroy() {
        a aVar = this.Nd;
        if (aVar != null) {
            aVar.release();
            this.Nd = null;
        }
    }

    public final a getClientConfig() {
        return this.Nd;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(android.webkit.WebView webView, String str) {
        super.onPageFinished(webView, str);
        com.kwad.sdk.core.webview.b.c.b.ag(this.mUniqueId, "onPageFinished");
        a aVar = this.Nd;
        if (aVar == null || aVar.jB() == null) {
            return;
        }
        this.Nd.jB().onPageFinished();
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(android.webkit.WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        com.kwad.sdk.core.webview.b.c.b.ag(this.mUniqueId, "onPageStart");
        a aVar = this.Nd;
        if (aVar == null || aVar.jB() == null) {
            return;
        }
        this.Nd.jB().onPageStart();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(android.webkit.WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        com.kwad.sdk.core.d.c.d("KsAdWebViewClient", "onReceivedError " + i);
        a aVar = this.Nd;
        if (aVar != null && aVar.jB() != null) {
            this.Nd.jB().onReceivedHttpError(i, str, str2);
        }
        com.kwad.sdk.core.webview.b.c.b.ai(str2, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        try {
            String uri = webResourceRequest.getUrl().toString();
            int statusCode = webResourceResponse.getStatusCode();
            a aVar = this.Nd;
            if (aVar == null || aVar.jB() == null) {
                return;
            }
            this.Nd.jB().onReceivedHttpError(statusCode, "http errorCode: " + statusCode, uri);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(android.webkit.WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        try {
            String url = sslError.getUrl();
            int primaryError = sslError.getPrimaryError();
            a aVar = this.Nd;
            if (aVar == null || aVar.jB() == null) {
                return;
            }
            this.Nd.jB().onReceivedHttpError(primaryError, "SSL errorCode: " + primaryError, url);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(android.webkit.WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return (renderProcessGoneDetail != null && renderProcessGoneDetail.didCrash()) || super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public final void setClientConfig(a aVar) {
        this.Nd = aVar;
        setNeedHybridLoad(aVar.Pr());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String str) {
        com.kwad.sdk.core.d.c.w("KsAdWebViewClient", "shouldOverrideUrlLoading url=" + str);
        com.kwad.sdk.core.webview.b.c.b.ag(this.mUniqueId, "shouldOverrideUrlLoading");
        a aVar = this.Nd;
        if (aVar == null || !aVar.Pu() || ((this.Nd.Pm() != null && this.Nd.Pm().shouldOverrideUrlLoading(webView, str)) || fF(str))) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
