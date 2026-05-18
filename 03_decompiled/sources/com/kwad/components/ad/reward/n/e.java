package com.kwad.components.ad.reward.n;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.ai;
import com.kwad.components.core.webview.jshandler.al;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.components.core.webview.jshandler.bf;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.utils.br;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e extends com.kwad.sdk.core.download.a.a implements al.b, as.b {
    private View CK;
    private bf CL;
    private f CM;
    private KsAdWebView eU;
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private com.kwad.sdk.core.webview.d.a.a fa;

    @Nullable
    private AdTemplate mAdTemplate;

    @Nullable
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private final com.kwad.components.ad.reward.e.l mRewardVerifyListener = new com.kwad.components.ad.reward.e.l() { // from class: com.kwad.components.ad.reward.n.e.1
        @Override // com.kwad.components.ad.reward.e.l
        public final void onRewardVerify() {
            if (e.this.CL != null) {
                e.this.CL.aj(true);
            }
        }
    };

    public e(KsAdWebView ksAdWebView, View view, @Nullable com.kwad.components.core.e.d.d dVar, com.kwad.sdk.core.webview.d.a.a aVar) {
        this.CK = view;
        this.eU = ksAdWebView;
        this.mApkDownloadHelper = dVar;
        this.fa = aVar;
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void aa(String str) {
        if (br.isNullString(str)) {
            lu();
            return;
        }
        bf();
        this.eU.setClientConfig(this.eU.getClientConfig().fm(this.mAdTemplate).b(getWebErrorListener()));
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.eU);
        this.eW = aVar;
        a(aVar, str);
        this.eU.addJavascriptInterface(this.eW, "KwaiAd");
        this.eU.loadUrl(str);
    }

    private void ae(boolean z) {
        com.kwad.sdk.core.d.c.d("BottomCardWebViewHelper", "switchWebView: " + z);
        KsAdWebView ksAdWebView = this.eU;
        if (ksAdWebView == null) {
            return;
        }
        ksAdWebView.setVisibility(z ? 0 : 8);
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    @NonNull
    private KsAdWebView.e getWebErrorListener() {
        return new KsAdWebView.e() { // from class: com.kwad.components.ad.reward.n.e.2
            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageFinished() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onReceivedHttpError(int i, String str, String str2) {
                com.kwad.sdk.core.d.c.d("BottomCardWebViewHelper", "onReceivedHttpError: " + i + ", " + str);
                e.this.lu();
            }
        };
    }

    private void k(String str, int i) {
        f fVar = this.CM;
        if (fVar != null) {
            fVar.i(str, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lu() {
        View view = this.CK;
        if (view != null) {
            view.setVisibility(0);
        }
        ae(false);
    }

    public final void lt() {
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.c(this);
        }
        com.kwad.components.ad.reward.b.gr().b(this.mRewardVerifyListener);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFailed() {
        AdTemplate adTemplate = this.mAdTemplate;
        k(adTemplate != null ? com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(adTemplate)) : "立即下载", 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFinished() {
        AdTemplate adTemplate = this.mAdTemplate;
        k(adTemplate == null ? "" : com.kwad.sdk.core.response.b.a.cF(adTemplate), 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onIdle() {
        AdTemplate adTemplate = this.mAdTemplate;
        k(adTemplate != null ? com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(adTemplate)) : "立即下载", 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onInstalled() {
        AdTemplate adTemplate = this.mAdTemplate;
        k(adTemplate != null ? com.kwad.sdk.core.response.b.a.af(com.kwad.sdk.core.response.b.e.eM(adTemplate)) : "立即打开", 100);
    }

    @Override // com.kwad.sdk.core.download.a.a
    public final void onPaused(int i) {
        k(com.kwad.sdk.core.response.b.a.ew(i), i);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onProgressUpdate(int i) {
        if (i != 0) {
            k(com.kwad.sdk.core.response.b.a.ev(i), i);
        }
    }

    private void b(AdTemplate adTemplate, ViewGroup viewGroup) {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(adTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        bVar2.mScreenOrientation = 0;
        bVar2.baX = null;
        bVar2.ads = viewGroup;
        bVar2.acz = this.eU;
        bVar2.mReportExtData = null;
        bVar2.baZ = true;
    }

    public final void a(f fVar) {
        this.CM = fVar;
    }

    public final void a(AdTemplate adTemplate, ViewGroup viewGroup) {
        KsAdWebView ksAdWebView = this.eU;
        if (ksAdWebView != null) {
            ksAdWebView.setBackgroundColor(0);
            if (this.eU.getBackground() != null) {
                this.eU.getBackground().setAlpha(0);
            }
        }
        com.kwad.components.ad.reward.b.gr().a(this.mRewardVerifyListener);
        this.mAdTemplate = adTemplate;
        b(adTemplate, viewGroup);
        aa(com.kwad.sdk.core.response.b.b.cQ(this.mAdTemplate));
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.b(this);
        }
    }

    private void a(com.kwad.components.core.webview.a aVar, String str) {
        aVar.a(new z(this.eX, this.mApkDownloadHelper, this.fa));
        aVar.a(new af(this.eX));
        aVar.a(new ae(this.eX));
        aVar.a(new as(this, str));
        bf bfVar = new bf();
        this.CL = bfVar;
        aVar.a(bfVar);
        aVar.a(new am(this.eX));
        aVar.b(new com.kwad.components.core.webview.jshandler.o(this.eX));
        aVar.b(new com.kwad.components.core.webview.jshandler.n(this.eX));
        aVar.a(new ai(this.eX));
        aVar.a(new com.kwad.components.core.webview.tachikoma.b.f());
        aVar.a(new al(this.eX, this));
        aVar.a(new bc(this.eX, this.mApkDownloadHelper));
        aVar.a(new com.kwad.components.ad.reward.i.b(this.eU.getContext(), this.mAdTemplate, PlayableSource.ACTIONBAR_CLICK));
    }

    @Override // com.kwad.components.core.webview.jshandler.as.b
    public final void a(as.a aVar) {
        com.kwad.sdk.core.d.c.d("BottomCardWebViewHelper", getClass().getName() + " updatePageStatus: " + aVar);
        if (aVar.status == 1) {
            ae(true);
        } else {
            lu();
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.al.b
    public final void a(@NonNull al.a aVar) {
        com.kwad.sdk.core.d.c.d("BottomCardWebViewHelper", "onAdFrameValid : " + aVar.toJson());
    }
}
