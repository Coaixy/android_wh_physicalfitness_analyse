package com.kwad.sdk.core.webview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kwad.sdk.core.webview.a.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.utils.cd;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KsAdWebView extends com.kwad.sdk.core.webview.c {
    private long Hk;
    private c.a Nd;
    private com.kwad.sdk.core.webview.a.c bbe;
    private String bbf;
    private boolean bbg;

    @Nullable
    private com.kwad.sdk.core.webview.d bbh;
    private String mUniqueId;

    public class a implements DownloadListener {
        private a() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            boolean r = cb.r(KsAdWebView.this, 100);
            com.kwad.sdk.core.d.c.d("KsAdWebView", "onDownloadStart: currentVisible " + r);
            if (r) {
                if (KsAdWebView.this.Nd == null || KsAdWebView.this.Nd.Pu()) {
                    if (KsAdWebView.this.Nd == null || KsAdWebView.this.Nd.getAdTemplate() == null || !KsAdWebView.this.Nd.Ps()) {
                        try {
                            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str));
                            intent.setFlags(268435456);
                            KsAdWebView.this.getContext().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            com.kwad.sdk.core.d.c.printStackTrace(e);
                            return;
                        }
                    }
                    com.kwad.sdk.core.response.b.e.eM(KsAdWebView.this.Nd.getAdTemplate()).adConversionInfo.appDownloadUrl = str;
                    KsAdWebView.this.Nd.getAdTemplate().isWebViewDownload = true;
                    c.a readyClientConfig = KsAdWebView.this.getReadyClientConfig();
                    if (readyClientConfig != null) {
                        readyClientConfig.fm(KsAdWebView.this.Nd.getAdTemplate());
                    }
                    ((com.kwad.sdk.service.a.a) ServiceProvider.get(com.kwad.sdk.service.a.a.class)).k(m.wrapContextIfNeed(KsAdWebView.this.getContext()), KsAdWebView.this.Nd.getAdTemplate());
                }
            }
        }

        public /* synthetic */ a(KsAdWebView ksAdWebView, byte b) {
            this();
        }
    }

    public interface b {
        void onFailed();

        void onSuccess();
    }

    public interface c {
        void ut();
    }

    public interface d {
        boolean shouldOverrideUrlLoading(WebView webView, String str);
    }

    public interface e {
        void onPageFinished();

        void onPageStart();

        void onReceivedHttpError(int i, String str, String str2);
    }

    public KsAdWebView(Context context) {
        super(context);
        this.bbg = false;
        init(context);
    }

    private void a(Context context, WebSettings webSettings) {
        boolean z;
        boolean z2;
        String userAgentString = webSettings.getUserAgentString();
        c.a aVar = this.Nd;
        if (aVar != null) {
            z = aVar.Pv();
            z2 = this.Nd.Pw();
        } else {
            z = false;
            z2 = false;
        }
        com.kwad.sdk.core.i.c k = com.kwad.sdk.core.i.a.k(z, z2);
        com.kwad.sdk.core.d.c.d("KsAdWebView", "setWebViewUserAgent: uaGetter：" + k);
        String str = userAgentString + k.cd(context);
        com.kwad.sdk.core.d.c.d("KsAdWebView", "setWebViewUserAgent: " + str);
        webSettings.setUserAgentString(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c.a getReadyClientConfig() {
        com.kwad.sdk.core.webview.a.c cVar = this.bbe;
        if (cVar == null || cVar.getClientConfig() == null) {
            return null;
        }
        return this.bbe.getClientConfig();
    }

    private void init(Context context) {
        com.kwad.sdk.core.d.c.i("KsAdWebView", "init");
        setAccessibilityStateDisable(context);
        WebSettings b2 = cd.b(this);
        b2.setUseWideViewPort(true);
        b2.setDomStorageEnabled(true);
        setVerticalScrollBarEnabled(false);
        com.kwad.sdk.core.webview.a.c cVar = new com.kwad.sdk.core.webview.a.c() { // from class: com.kwad.sdk.core.webview.KsAdWebView.1
            @Override // com.kwad.sdk.core.webview.a.c, android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (KsAdWebView.this.bbh != null) {
                    KsAdWebView.this.bbh.c(KsAdWebView.this.Nd);
                }
                if (KsAdWebView.this.bbh == null || KsAdWebView.this.bbg || KsAdWebView.this.getProgress() < 100) {
                    return;
                }
                KsAdWebView.this.bbh.e(KsAdWebView.this.Nd);
            }

            @Override // com.kwad.sdk.core.webview.a.c, android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                if (KsAdWebView.this.bbh != null) {
                    com.kwad.sdk.core.webview.d unused = KsAdWebView.this.bbh;
                    com.kwad.sdk.core.webview.d.d(KsAdWebView.this.Nd);
                }
            }
        };
        this.bbe = cVar;
        cVar.Q(this.mUniqueId);
        setWebViewClient(this.bbe);
        setWebChromeClient(new com.kwad.sdk.core.webview.a.b());
        setDownloadListener(new a(this, (byte) 0));
        this.Nd = new c.a(getContext());
    }

    private void setAccessibilityStateDisable(Context context) {
    }

    @Override // com.kwad.sdk.core.webview.c, android.webkit.WebView
    public void destroy() {
        this.bbg = true;
        super.destroy();
        c.a aVar = this.Nd;
        if (aVar != null) {
            aVar.release();
            this.Nd = null;
        }
        com.kwad.sdk.core.webview.a.c cVar = this.bbe;
        if (cVar != null) {
            cVar.destroy();
            this.bbe = null;
        }
    }

    public c.a getClientConfig() {
        return this.Nd;
    }

    public long getLoadTime() {
        return this.Hk;
    }

    public String getLoadUrl() {
        return this.bbf;
    }

    public String getUniqueId() {
        return this.mUniqueId;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        a(getContext(), getSettings());
        com.kwad.sdk.core.webview.b.c.b.fR(this.mUniqueId);
        this.bbf = str;
        this.Hk = System.currentTimeMillis();
        super.loadUrl(str);
    }

    public final void onActivityCreate() {
        com.kwad.sdk.core.webview.d dVar = this.bbh;
        if (dVar != null) {
            dVar.a(this.Nd);
        }
    }

    public final void onActivityDestroy() {
        this.bbg = true;
        release();
        com.kwad.sdk.core.webview.d dVar = this.bbh;
        if (dVar != null) {
            dVar.b(this.Nd);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        c.a aVar = this.Nd;
        if (aVar == null || aVar.us() == null) {
            return;
        }
        this.Nd.us().ut();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c.a aVar;
        if (motionEvent.getAction() == 1 && (aVar = this.Nd) != null) {
            aVar.aO(System.currentTimeMillis());
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setClientConfig(c.a aVar) {
        this.bbe.setClientConfig(aVar);
        c.a aVar2 = this.Nd;
        if (aVar2 == null || !aVar2.Pt()) {
            return;
        }
        this.bbh = new com.kwad.sdk.core.webview.d();
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (com.kwad.framework.a.a.oF.booleanValue() && !(webChromeClient instanceof com.kwad.sdk.core.webview.a.b)) {
            throw new IllegalArgumentException("client is not instanceof KSWebChromeClient");
        }
        super.setWebChromeClient(webChromeClient);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (com.kwad.framework.a.a.oF.booleanValue() && !(webViewClient instanceof com.kwad.sdk.core.webview.a.a)) {
            throw new IllegalArgumentException("Not supported set webViewClient, please check it");
        }
        super.setWebViewClient(webViewClient);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bbg = false;
        init(context);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bbg = false;
        init(context);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        this.bbg = false;
        init(context);
    }
}
