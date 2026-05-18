package com.kwad.components.ad.splashscreen.presenter.endcard;

import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bx;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends com.kwad.components.ad.splashscreen.presenter.a.c implements com.kwad.sdk.core.j.c {
    private FrameLayout dc;
    private az de;

    private void ap(int i) {
        a.C0779a c0779a = new a.C0779a();
        bx bxVar = this.Hc.mTimerHelper;
        if (bxVar != null) {
            c0779a.duration = bxVar.getTime();
        }
        com.kwad.sdk.core.adlog.c.b b = new com.kwad.sdk.core.adlog.c.b().eb(6).b(c0779a);
        if (i == 2) {
            b.dT(14);
        } else {
            b.dT(1);
        }
        com.kwad.sdk.core.adlog.c.b(this.Hc.mAdTemplate, b, (JSONObject) null);
    }

    private void no() {
        try {
            this.Hc.mRootContainer.findViewById(R.id.splash_play_card_view).setVisibility(8);
        } catch (NullPointerException e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.Hc.Gp.a(this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void az() {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yw();
            this.de.yx();
        }
        no();
        this.dc.setVisibility(0);
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yA();
        }
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yB();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final FrameLayout getTKContainer() {
        return this.dc;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTKReaderScene() {
        return "tk_splash_end_card";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.ei(this.Hc.mAdTemplate);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.dc = (FrameLayout) findViewById(R.id.splash_end_card_view);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        super.onUnbind();
        this.Hc.Gp.b(this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        no();
        this.dc.setVisibility(8);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.components.core.webview.tachikoma.j
    public final void a(WebCloseStatus webCloseStatus) {
        super.a(webCloseStatus);
        ap(webCloseStatus.closeType);
        if (webCloseStatus.closeType == 2) {
            this.Hc.mn();
        } else {
            com.kwad.components.ad.splashscreen.monitor.a.mo().ak(this.Hc.mAdTemplate);
            this.Hc.mj();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        aVar.width = com.kwad.sdk.c.a.a.px2dip(getContext(), this.Hc.mRootContainer.getWidth());
        aVar.height = com.kwad.sdk.c.a.a.px2dip(getContext(), this.Hc.mRootContainer.getHeight());
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
        super.a(azVar);
        this.de = azVar;
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        super.a(tVar, bVar);
        tVar.c(a(bVar));
    }

    @NonNull
    private z a(com.kwad.sdk.core.webview.b bVar) {
        return new z(bVar, this.Hc.mApkDownloadHelper, new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.h.1
            @Override // com.kwad.sdk.core.webview.d.a.a
            public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
                if (aVar != null) {
                    h.this.Hc.mRootContainer.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.h.1.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            h.this.Hc.Z();
                        }
                    });
                }
            }
        });
    }
}
