package com.kwad.components.core.innerEc.a;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.c.n;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i extends Presenter implements com.kwad.components.core.webview.tachikoma.j, com.kwad.sdk.core.j.c {
    private com.kwad.components.core.widget.a.c Pk;
    private a Sv;
    private az eZ;
    private com.kwad.components.core.webview.tachikoma.i gb;
    private AdTemplate mAdTemplate;

    private void am(boolean z) {
        if (!z) {
            this.Sv.rc();
        }
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.a.i.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                i.this.Sv.Su.pf();
            }
        });
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(a.C0741a c0741a) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void aA() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void aB() {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        a aVar = (a) Sr();
        this.Sv = aVar;
        this.mAdTemplate = aVar.mAdTemplate;
        this.Pk = aVar.Pk;
        this.gb = new com.kwad.components.core.webview.tachikoma.i(getContext()) { // from class: com.kwad.components.core.innerEc.a.i.1
            @Override // com.kwad.components.core.webview.tachikoma.i
            public final boolean pl() {
                return true;
            }
        };
        this.gb.a((Activity) null, com.kwad.sdk.core.response.b.c.ex(this.mAdTemplate), this);
        this.Pk.a(this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void az() {
        com.kwad.sdk.core.d.c.d("AuthHintPresenter", "onTkLoadSuccess");
        this.Sv.Su.re();
        this.Sv.rb();
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        com.kwad.sdk.core.d.c.d("AuthHintPresenter", "onPageVisible");
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yA();
        }
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        com.kwad.sdk.core.d.c.d("AuthHintPresenter", "onPageInvisible");
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yB();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void f(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getRegisterViewKey() {
        return null;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final FrameLayout getTKContainer() {
        return this.Sv.St;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTKReaderScene() {
        return "tk_inner_ec_auth";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.cL(this.mAdTemplate).innerEcAuthInfo.templateId;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final com.kwad.sdk.widget.g getTouchCoordsView() {
        return this.Sv.St;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.gb.kQ();
        this.Pk.b(this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(o oVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(p pVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(n nVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(u uVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        com.kwad.sdk.core.d.c.d("AuthHintPresenter", "onTkLoadFailed");
        am(true);
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.a.i.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                i.this.Sv.Su.rf();
            }
        });
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
        com.kwad.sdk.core.d.c.d("AuthHintPresenter", "onAdClicked");
        am(false);
        com.kwad.components.core.innerEc.f.a(getContext(), this.mAdTemplate, (a.C0705a) null, new k() { // from class: com.kwad.components.core.innerEc.a.i.3
            @Override // com.kwad.components.core.innerEc.a.k
            public final void k(int i, String str) {
                i.this.Sv.Su.ra();
            }

            @Override // com.kwad.components.core.innerEc.a.k
            public final void oG() {
            }

            @Override // com.kwad.components.core.innerEc.a.k
            public final void oH() {
                i.this.Sv.Su.oH();
            }

            @Override // com.kwad.components.core.innerEc.a.k
            public final void oI() {
                i.this.Sv.Su.oI();
            }
        });
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        float screenHeight = com.kwad.sdk.c.a.a.getScreenHeight(getContext());
        aVar.width = (int) ((com.kwad.sdk.c.a.a.getScreenWidth(getContext()) / bA) + 0.5f);
        aVar.height = (int) ((screenHeight / bA) + 0.5f);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(WebCloseStatus webCloseStatus) {
        com.kwad.sdk.core.d.c.d("AuthHintPresenter", "onPageClose");
        am(false);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
        this.eZ = azVar;
        this.Sv.eZ = azVar;
    }
}
