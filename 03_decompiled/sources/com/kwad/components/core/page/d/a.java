package com.kwad.components.core.page.d;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.kwad.components.core.b.a;
import com.kwad.components.core.innerEc.InnerEcUserLoginBindInfo;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.d.a.f;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.core.page.d.a.a implements com.kwad.components.core.innerEc.c, com.kwad.components.core.webview.jshandler.a.c {
    public AdWebViewActivityProxy.a acX;
    private boolean adg = false;
    private volatile boolean adh = false;
    public AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    private com.kwad.components.core.b.a mTitleBarHelper;

    private void fv() {
        com.kwad.sdk.core.webview.a.c cVar = new com.kwad.sdk.core.webview.a.c() { // from class: com.kwad.components.core.page.d.a.4
            @Override // com.kwad.sdk.core.webview.a.c, android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                com.kwad.sdk.core.d.c.w("KsAdWebViewClient", "shouldOverrideUrlLoading url=" + str);
                if (TextUtils.isEmpty(com.kwad.sdk.core.config.e.KP()) || !str.contains(com.kwad.sdk.core.config.e.KP())) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                if (com.kwad.components.core.innerEc.f.a(str, a.this)) {
                    a.a(a.this, true);
                    by.postOnUiThread(new bi() { // from class: com.kwad.components.core.page.d.a.4.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            if (a.this.adv.adB != null) {
                                a.this.adv.adB.tM();
                            }
                        }
                    });
                } else {
                    com.kwad.sdk.core.adlog.c.a(a.this.mAdTemplate, "fail", "h5", 0);
                    a.this.qO();
                    com.kwad.components.core.innerEc.local.a.f(a.this.mAdTemplate, "h5");
                }
                return true;
            }
        };
        cVar.setClientConfig(this.mAdWebView.getClientConfig());
        this.mAdWebView.setWebViewClient(cVar);
        this.mAdWebView.setVisibility(0);
        com.kwad.sdk.core.d.c.d("H5AuthLoadPresenter", "loadUrl url: " + this.adv.mH5AuthUrl);
        this.mAdWebView.loadUrl(this.adv.mH5AuthUrl);
        this.mAdWebView.onActivityCreate();
    }

    private void ue() {
        com.kwad.components.core.b.a aVar = new com.kwad.components.core.b.a(this.adv.mRootContainer);
        this.mTitleBarHelper = aVar;
        aVar.a(new com.kwad.components.core.b.b("授权登录"));
        this.mTitleBarHelper.ak(true);
        this.mTitleBarHelper.al(false);
        this.mTitleBarHelper.a(new a.InterfaceC0694a() { // from class: com.kwad.components.core.page.d.a.2
            @Override // com.kwad.components.core.b.a.InterfaceC0694a
            public final void x(View view) {
                com.kwad.sdk.core.d.c.d("H5AuthLoadPresenter", "onBackClicked");
                a.this.getActivity().onBackPressed();
            }

            @Override // com.kwad.components.core.b.a.InterfaceC0694a
            public final void y(View view) {
                com.kwad.sdk.core.d.c.d("H5AuthLoadPresenter", "onCloseClicked");
                a.this.getActivity().finish();
            }
        });
        this.mTitleBarHelper.hW().setVisibility(0);
        this.adv.a(new f.a() { // from class: com.kwad.components.core.page.d.a.3
            @Override // com.kwad.components.core.page.d.a.f.a
            public final void bn(int i) {
                a.this.mTitleBarHelper.hW().setVisibility(0);
            }
        });
    }

    @Override // com.kwad.components.core.page.d.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.core.page.d.a.b bVar = this.adv;
        this.acX = bVar.acX;
        this.mAdTemplate = bVar.mAdTemplate;
        ue();
        fv();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mAdWebView = (KsAdWebView) findViewById(R.id.ksad_video_webview_h5auth);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.core.d.c.d("H5AuthLoadPresenter", "onUnbind hasGetCode: " + this.adh);
        if (this.adh) {
            return;
        }
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, "reject", "h5", 0);
        com.kwad.components.core.innerEc.local.a.g(this.mAdTemplate, "h5");
        by.postOnUiThread(new bi() { // from class: com.kwad.components.core.page.d.a.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (a.this.adv.adB != null) {
                    a.this.adv.adB.tO();
                }
            }
        });
    }

    @Override // com.kwad.components.core.innerEc.c
    public final void qO() {
        uf();
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, "fail", "h5", 0);
        com.kwad.components.core.innerEc.local.a.f(this.mAdTemplate, "h5");
        by.postOnUiThread(new bi() { // from class: com.kwad.components.core.page.d.a.6
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (a.this.adv.adB != null) {
                    a.this.adv.adB.aP(a.this.adh);
                }
            }
        });
    }

    @Override // com.kwad.components.core.webview.jshandler.a.c
    public final void uf() {
        Activity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.adh = true;
        return true;
    }

    @Override // com.kwad.components.core.innerEc.c
    public final void a(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo) {
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, "success", "h5", 1);
        com.kwad.components.core.innerEc.local.a.aO("h5");
        by.postOnUiThread(new bi() { // from class: com.kwad.components.core.page.d.a.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (a.this.adv.adB != null) {
                    a.this.adv.adB.tN();
                }
            }
        });
    }
}
