package com.kwad.components.core.page;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.offline.api.core.adInnerEc.ExternalExitListener;
import com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends com.kwad.components.core.n.d<com.kwad.components.core.page.d.a.b> implements YodaWebPageListener {
    private static final Set<WeakReference<f>> acZ = new HashSet();
    private AdWebViewActivityProxy.a acX;
    private ExternalExitListener acY;
    private WebView acz;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private String mPageTitle;
    private String mPageUrl;

    public f(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.n.d
    /* renamed from: ua, reason: merged with bridge method [inline-methods] */
    public com.kwad.components.core.page.d.a.b al() {
        com.kwad.components.core.page.d.a.b bVar = new com.kwad.components.core.page.d.a.b();
        bVar.mContext = this.mContext;
        bVar.mAdTemplate = this.mAdTemplate;
        bVar.acX = this.acX;
        bVar.mPageTitle = this.mPageTitle;
        bVar.mPageUrl = this.mPageUrl;
        bVar.mRootContainer = this.oe;
        bVar.adw = this.acz;
        return bVar;
    }

    @Override // com.kwad.components.core.n.d
    public final void a(@NonNull ViewGroup viewGroup) {
    }

    @Override // com.kwad.components.core.n.d, com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        WebView webView = this.acz;
        if (webView != null) {
            webView.destroy();
            this.acz = null;
        }
        ((com.kwad.components.core.page.d.a.b) this.aaN).adw = null;
        this.mContext = null;
        super.ad();
    }

    public final void c(Context context, AdWebViewActivityProxy.a aVar) {
        this.acX = aVar;
        this.mContext = context;
        this.mAdTemplate = aVar.getAdTemplate();
        this.mPageUrl = aVar.tS();
        this.mPageTitle = aVar.tR();
    }

    @Override // com.kwad.components.core.n.d
    public final int getLayoutId() {
        return R.layout.ksad_merchant_landing_view;
    }

    @Override // com.kwad.components.core.n.d
    public final void initData() {
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onBackground() {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onBackground");
    }

    @Override // com.kwad.components.core.n.d
    @NonNull
    public final Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        presenter.a(new com.kwad.components.core.page.b.a());
        return presenter;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onForeground() {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onForeground");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onKey " + i + PPSLabelView.Code + keyEvent.getAction());
        return false;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onLeave() {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onLeave");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onLoadPage() {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onLoadPage");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onPageFinished() {
        AdTemplate adTemplate = this.mAdTemplate;
        boolean z = false;
        if (adTemplate != null) {
            boolean dF = com.kwad.sdk.core.response.b.a.dF(com.kwad.sdk.core.response.b.e.eM(adTemplate));
            if (com.kwad.sdk.core.response.b.b.et(this.mAdTemplate) && this.mAdTemplate.isDoAuth && !dF) {
                z = true;
            }
            if (z) {
                by.postOnUiThread(new bi() { // from class: com.kwad.components.core.page.f.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        ae.c(f.this.mContext, com.kwad.sdk.core.response.b.b.eu(f.this.mAdTemplate), 0);
                        f.this.mAdTemplate.isDoAuth = false;
                    }
                });
            }
        }
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onPageFinished enableInnerEcToast: " + z);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onPagePause() {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onPagePause");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onPageResume() {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onPageFinished");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onReceivedError() {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onReceivedError");
        com.kwad.components.core.innerEc.logger.a.l(this.mAdTemplate, this.mPageUrl);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onReentry() {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onReentry");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onVisibleChange(boolean z) {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "onVisibleChange " + z);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final boolean overrideUrlLoading(WebView webView, String str) {
        com.kwad.sdk.core.d.c.w("MerchantLandingPageView", "overrideUrlLoading url:" + str);
        return true;
    }

    public final void setExternalExitListener(ExternalExitListener externalExitListener) {
        this.acY = externalExitListener;
    }

    @Override // com.kwad.components.core.n.d
    public final ViewGroup tp() {
        return this;
    }

    private void b(com.kwad.components.core.b.b bVar) {
        T t = this.aaN;
        if (t == 0 || ((com.kwad.components.core.page.d.a.b) t).adC == null) {
            return;
        }
        ((com.kwad.components.core.page.d.a.b) t).adC.a(bVar);
    }

    public static void a(WebView webView, com.kwad.components.core.b.b bVar) {
        f a2 = a(webView);
        if (a2 != null) {
            a2.b(bVar);
        }
    }

    public final void b(Activity activity) {
        FrameLayout frameLayout = (FrameLayout) this.oe.findViewById(R.id.ksad_merchant_web_container);
        WebView a2 = com.kwad.components.core.innerEc.f.a(activity, this, this.acY);
        this.acz = a2;
        if (a2 != null) {
            frameLayout.addView(a2, -1, -1);
        }
    }

    private static f a(WebView webView) {
        f fVar;
        WebView webView2;
        if (webView == null) {
            return null;
        }
        for (WeakReference<f> weakReference : acZ) {
            if (weakReference != null && weakReference.get() != null && (fVar = weakReference.get()) != null && (webView2 = fVar.acz) != null && webView.equals(webView2)) {
                return fVar;
            }
        }
        return null;
    }
}
