package com.kwad.components.core.page.d;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.ai;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.aq;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends d {
    private WebView acz;
    private int adr = -1;
    private ViewGroup ads;
    private final a adt;
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private AdTemplate mAdTemplate;
    private final boolean mIsRewardLandPage;

    public interface a {
        void bm(int i);
    }

    public g(a aVar, boolean z) {
        this.adt = aVar;
        this.mIsRewardLandPage = z;
    }

    private void aZ(String str) {
        be();
        this.acz.loadUrl(str);
    }

    private void bc() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(this.mAdTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        bVar2.ads = this.ads;
        bVar2.acz = this.acz;
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void be() {
        bf();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.acz);
        this.eW = aVar;
        a(aVar);
        this.acz.addJavascriptInterface(this.eW, "KwaiAd");
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    private aq.a getOpenNewPageListener() {
        return new aq.a() { // from class: com.kwad.components.core.page.d.g.2
            @Override // com.kwad.components.core.webview.jshandler.aq.a
            public final void a(com.kwad.components.core.webview.a.b bVar) {
                AdWebViewActivityProxy.launch(g.this.acz.getContext(), new AdWebViewActivityProxy.a.C0726a().aW(bVar.title).aX(bVar.url).aQ(true).aU(g.this.mAdTemplate).tZ());
            }
        };
    }

    private as.b ui() {
        return new as.b() { // from class: com.kwad.components.core.page.d.g.1
            @Override // com.kwad.components.core.webview.jshandler.as.b
            public final void a(as.a aVar) {
                g.this.adr = aVar.status;
                if (g.this.adt != null) {
                    g.this.adt.bm(aVar.status);
                }
                if (aVar.status == 1) {
                    g.this.ads.setVisibility(0);
                } else {
                    g.this.acz.setVisibility(8);
                }
            }
        };
    }

    @Override // com.kwad.components.core.page.d.d, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdTemplate adTemplate = this.adp.mAdTemplate;
        this.mAdTemplate = adTemplate;
        String dc = com.kwad.sdk.core.response.b.b.dc(adTemplate);
        if (!TextUtils.isEmpty(dc)) {
            bc();
            aZ(dc);
        } else {
            a aVar = this.adt;
            if (aVar != null) {
                aVar.bm(this.adr);
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.acz = (WebView) findViewById(R.id.ksad_landing_page_webview);
        this.ads = (ViewGroup) findViewById(R.id.ksad_web_card_container);
        this.acz.setBackgroundColor(0);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        bf();
    }

    private void a(com.kwad.components.core.webview.a aVar) {
        com.kwad.sdk.core.d.c.d("LandPageWebViewPresenter", "registerWebCardHandler");
        com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.adp.mAdTemplate);
        aVar.a(new af(this.eX));
        aVar.a(new ai(this.eX));
        aVar.a(new bc(this.eX, dVar));
        aVar.a(new ae(this.eX));
        aVar.a(new az());
        aVar.a(new as(ui(), com.kwad.sdk.core.response.b.b.dc(this.mAdTemplate)));
        aVar.a(new am(this.eX));
        aVar.b(new o(this.eX));
        aVar.b(new n(this.eX));
        aVar.a(new aq(getOpenNewPageListener()));
        aVar.a(new ac(this.eX, dVar, null, (byte) 0));
        aVar.a(new z(this.eX, dVar, null, 2, this.mIsRewardLandPage));
    }
}
