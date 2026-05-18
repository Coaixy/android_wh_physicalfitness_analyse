package com.kwad.components.core.page.b;

import android.webkit.WebView;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.core.page.d.a.a {
    @Override // com.kwad.components.core.page.d.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        c.w("MerchantWebViewPresenter", "onBind mCallerContext.mPageUrl:  " + this.adv.mPageUrl);
        WebView webView = this.adv.adw;
        if (webView != null) {
            try {
                c.w("MerchantWebViewPresenter", "onBind mCallerContext mMerchantWebView classLoader: " + webView.getClass().getClassLoader());
                final String str = this.adv.mPageUrl;
                c.d("MerchantWebViewPresenter", "onBind delay: 100");
                by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.page.b.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.adv.adw.loadUrl(str);
                    }
                }, 100L);
            } catch (Throwable th) {
                c.w("MerchantWebViewPresenter", "onBind loadUrl error: " + th.getMessage());
                c.printStackTraceOnly(th);
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }
}
