package com.kwad.components.core.e.c;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.c.b;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.ai;
import com.kwad.components.core.webview.jshandler.ak;
import com.kwad.components.core.webview.jshandler.al;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.ag;
import com.kwad.sdk.utils.au;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends c implements View.OnClickListener {

    @Nullable
    public b PG;
    public b.C0704b PH;
    private Runnable PP;
    private KsAdWebView eU;
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private az eZ;
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private boolean PQ = false;
    private com.kwad.sdk.core.webview.d.a.a fa = new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.core.e.c.e.1
        @Override // com.kwad.sdk.core.webview.d.a.a
        public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
            com.kwad.sdk.core.d.c.d("DownloadTipsDialogWebCardPresenter", "onAdClicked convertBridgeClicked: " + e.this.PQ);
            e.a(e.this, true);
        }
    };
    private al.b fb = new al.b() { // from class: com.kwad.components.core.e.c.e.4
        @Override // com.kwad.components.core.webview.jshandler.al.b
        public final void a(al.a aVar) {
            com.kwad.sdk.core.d.c.d("DownloadTipsDialogWebCardPresenter", "onAdFrameValid=" + aVar);
            e.this.eU.setTranslationY((float) (aVar.height + aVar.bottomMargin));
        }
    };
    private ak.b fc = new ak.b() { // from class: com.kwad.components.core.e.c.e.5
        @Override // com.kwad.components.core.webview.jshandler.ak.b
        public final void a(ak.a aVar) {
            com.kwad.sdk.core.d.c.d("DownloadTipsDialogWebCardPresenter", "handleWebCardHide");
            e.this.bk();
        }
    };
    private as.b fe = new as.b() { // from class: com.kwad.components.core.e.c.e.6
        @Override // com.kwad.components.core.webview.jshandler.as.b
        public final void a(as.a aVar) {
            com.kwad.sdk.core.d.c.i("DownloadTipsDialogWebCardPresenter", "updatePageStatus mPageState: " + aVar);
            if (aVar.status == 1) {
                e.this.py();
                return;
            }
            e.this.bk();
            if (e.this.getContext() != null) {
                ae.V(e.this.getContext(), ag.dk(e.this.getContext()));
            }
        }
    };

    private void bc() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(this.PI.mAdTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        AdBaseFrameLayout adBaseFrameLayout = this.PI.mRootContainer;
        bVar2.baX = adBaseFrameLayout;
        bVar2.ads = adBaseFrameLayout;
        bVar2.acz = this.eU;
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void be() {
        com.kwad.sdk.core.d.c.d("DownloadTipsDialogWebCardPresenter", "setupJsBridge");
        bf();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.eU);
        this.eW = aVar;
        a(aVar);
        this.eU.addJavascriptInterface(this.eW, "KwaiAd");
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bk() {
        com.kwad.sdk.core.d.c.d("DownloadTipsDialogWebCardPresenter", "hideWithOutAnimation  convertBridgeClicked: " + this.PQ);
        if (this.eU.getVisibility() != 0) {
            return;
        }
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yy();
        }
        this.eU.setVisibility(4);
        az azVar2 = this.eZ;
        if (azVar2 != null) {
            azVar2.yz();
        }
        if (this.PQ) {
            com.kwad.sdk.core.adlog.c.ct(this.mAdTemplate);
        }
        b bVar = this.PG;
        if (bVar == null || !bVar.isShowing()) {
            return;
        }
        this.PG.an(this.PQ);
    }

    private void pw() {
        be();
        this.eU.loadUrl(this.PH.url);
        this.eU.postDelayed(px(), 1500L);
        this.eU.setBackgroundColor(0);
        this.eU.getBackground().setAlpha(0);
        this.eU.setVisibility(0);
    }

    private Runnable px() {
        if (this.PP == null) {
            this.PP = new Runnable() { // from class: com.kwad.components.core.e.c.e.2
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.bk();
                    if (e.this.getContext() != null) {
                        ae.V(e.this.getContext(), ag.dk(e.this.getContext()));
                    }
                }
            };
        }
        return this.PP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void py() {
        Runnable runnable = this.PP;
        if (runnable != null) {
            this.eU.removeCallbacks(runnable);
        }
    }

    private void release() {
        this.eU.setVisibility(8);
        this.eU.release();
        bf();
    }

    @Override // com.kwad.components.core.e.c.c, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        d dVar = this.PI;
        this.PG = dVar.PG;
        this.PH = dVar.PH;
        this.mAdTemplate = dVar.mAdTemplate;
        dVar.mRootContainer.setOnClickListener(this);
        this.mApkDownloadHelper = this.PI.mApkDownloadHelper;
        bc();
        pw();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.kwad.sdk.core.adlog.c.ct(this.mAdTemplate);
        b bVar = this.PG;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.eU = (KsAdWebView) findViewById(R.id.ksad_download_tips_web_card_webView);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        release();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        py();
    }

    public static /* synthetic */ boolean a(e eVar, boolean z) {
        eVar.PQ = true;
        return true;
    }

    private void a(com.kwad.components.core.webview.a aVar) {
        aVar.a(new ac(this.eX, this.mApkDownloadHelper, this.fa));
        aVar.a(new z(this.eX, this.mApkDownloadHelper, this.fa, 1));
        aVar.a(new af(this.eX));
        aVar.a(new ai(this.eX));
        aVar.a(new com.kwad.components.core.webview.jshandler.ae(this.eX));
        aVar.a(new al(this.eX, this.fb));
        aVar.a(new as(this.fe, this.PH.url));
        az azVar = new az();
        this.eZ = azVar;
        aVar.a(azVar);
        aVar.a(new bc(this.eX, this.mApkDownloadHelper, new com.kwad.sdk.core.download.a.c() { // from class: com.kwad.components.core.e.c.e.3
            @Override // com.kwad.sdk.core.download.a.c, com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                super.onInstalled();
                AdInfo eM = com.kwad.sdk.core.response.b.e.eM(e.this.mAdTemplate);
                String aC = com.kwad.sdk.core.response.b.a.aC(eM);
                if (com.kwad.sdk.core.response.b.a.aS(eM) && com.kwad.sdk.core.response.b.a.aJ(eM) && au.aw(e.this.getContext(), aC) && com.kwad.components.core.r.a.wl().wp() && com.kwad.sdk.core.response.b.a.aR(eM) == 1) {
                    e.this.PG.dismiss();
                }
            }
        }));
        aVar.a(new ak(this.fc));
        aVar.a(new am(this.eX));
        aVar.b(new o(this.eX));
        aVar.b(new n(this.eX));
    }
}
