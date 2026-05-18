package com.kwad.components.core.page.d;

import android.annotation.SuppressLint;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.ai;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends Presenter {
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private as.b fe = new as.b() { // from class: com.kwad.components.core.page.d.c.1
        @Override // com.kwad.components.core.webview.jshandler.as.b
        public final void a(as.a aVar) {
        }
    };
    private AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;

    private void a(com.kwad.components.core.webview.a aVar) {
        aVar.a(new af(this.eX));
        aVar.a(new ai(this.eX));
        aVar.a(new as(this.fe, com.kwad.sdk.core.response.b.a.aW(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate))));
        aVar.a(new am(this.eX));
        aVar.b(new o(this.eX));
        aVar.b(new n(this.eX));
    }

    private void bc() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(this.mAdTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        bVar2.mScreenOrientation = 0;
        bVar2.acz = this.mAdWebView;
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void be() {
        bf();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.mAdWebView);
        this.eW = aVar;
        a(aVar);
        this.mAdWebView.addJavascriptInterface(this.eW, "KwaiAd");
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.mAdTemplate = ((com.kwad.components.core.page.recycle.e) Sr()).adTemplate;
        KsAdWebView ksAdWebView = (KsAdWebView) getRootView().findViewById(R.id.ksad_video_webView);
        this.mAdWebView = ksAdWebView;
        this.mAdWebView.setClientConfig(ksAdWebView.getClientConfig().bU(true).fm(this.mAdTemplate));
        bc();
        be();
        this.mAdWebView.loadUrl(com.kwad.sdk.core.response.b.a.aW(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate)));
        this.mAdWebView.onActivityCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        bf();
        KsAdWebView ksAdWebView = this.mAdWebView;
        if (ksAdWebView != null) {
            ksAdWebView.onActivityDestroy();
            this.mAdWebView = null;
        }
    }
}
