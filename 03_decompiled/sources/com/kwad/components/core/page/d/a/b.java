package com.kwad.components.core.page.d.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.d.a.f;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.sdk.mvp.a {

    @NonNull
    public AdWebViewActivityProxy.a acX;

    @Nullable
    @Deprecated
    public com.kwad.components.core.webview.jshandler.b adA;

    @Nullable
    public com.kwad.components.core.page.a.a adB;
    public com.kwad.components.core.b.a adC;
    public boolean adD = false;
    public boolean adE = false;
    public WebView adw;

    @Nullable
    public com.kwad.components.core.page.a.b adx;

    @Nullable
    public KsAdWebView.c ady;

    @Nullable
    public f.a adz;

    @NonNull
    public AdTemplate mAdTemplate;

    @NonNull
    public KsAdWebView mAdWebView;
    public boolean mAutoShow;

    @NonNull
    public Context mContext;
    public String mH5AuthUrl;

    @Nullable
    public String mPageTitle;

    @NonNull
    public String mPageUrl;

    @NonNull
    public ViewGroup mRootContainer;
    public boolean mShowPermission;

    @Nullable
    public com.kwad.sdk.core.webview.d.a.b mWebCardCloseListener;

    private void aU(boolean z) {
        this.adE = z;
    }

    public final void a(KsAdWebView.c cVar) {
        this.ady = cVar;
    }

    @Override // com.kwad.sdk.mvp.a
    public final void release() {
        this.ady = null;
        this.adz = null;
        this.mWebCardCloseListener = null;
        this.adA = null;
    }

    public final void setH5AuthListener(@Nullable com.kwad.components.core.page.a.a aVar) {
        this.adB = aVar;
    }

    public final void setWebCardCloseListener(@Nullable com.kwad.sdk.core.webview.d.a.b bVar) {
        this.mWebCardCloseListener = bVar;
    }

    public final boolean tU() {
        return this.mShowPermission;
    }

    public final void ub() {
        com.kwad.components.core.webview.jshandler.b bVar = this.adA;
        if (bVar != null) {
            bVar.uw();
        }
    }

    public final boolean uj() {
        return this.adE;
    }

    public final void uk() {
        this.adA = null;
        aU(false);
    }

    public final boolean ul() {
        return !tU();
    }

    public final void a(f.a aVar) {
        this.adz = aVar;
    }

    public final void a(boolean z, View view) {
        KsAdWebView ksAdWebView = this.mAdWebView;
        if (ksAdWebView != null && ksAdWebView.canGoBack()) {
            this.mAdWebView.goBack();
            if (z) {
                com.kwad.sdk.core.adlog.c.cr(this.mAdTemplate);
                return;
            }
            return;
        }
        com.kwad.components.core.page.a.b bVar = this.adx;
        if (bVar != null) {
            bVar.tP();
        }
    }

    public final void a(com.kwad.components.core.webview.jshandler.b bVar) {
        this.adA = bVar;
        aU(true);
    }
}
