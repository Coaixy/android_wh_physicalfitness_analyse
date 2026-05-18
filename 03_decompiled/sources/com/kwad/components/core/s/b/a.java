package com.kwad.components.core.s.b;

import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.f;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.i;
import com.kwad.components.core.webview.tachikoma.j;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.n;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.c.g;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.bt;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends Presenter implements j {
    private FrameLayout aks;
    private az akt;
    protected boolean aku;
    protected com.kwad.components.core.s.a.b akv;
    private com.kwad.components.core.n.a.a akw = new com.kwad.components.core.n.a.a() { // from class: com.kwad.components.core.s.b.a.1
        @Override // com.kwad.components.core.n.a.a
        public final void c(f fVar) {
            a.this.wx();
        }

        @Override // com.kwad.components.core.n.a.a
        public final void d(f fVar) {
            a.this.wy();
        }

        @Override // com.kwad.components.core.n.a.a
        public final void hf() {
        }

        @Override // com.kwad.components.core.n.a.a
        public final void hg() {
            a.this.wz();
        }
    };
    private i gb;

    private void ww() {
        az azVar = this.akt;
        if (azVar == null) {
            return;
        }
        if (this.aku) {
            azVar.yA();
            return;
        }
        azVar.yw();
        this.akt.yx();
        this.aku = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wx() {
        ww();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wy() {
        az azVar = this.akt;
        if (azVar == null || !this.aku) {
            return;
        }
        azVar.yB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wz() {
        az azVar = this.akt;
        if (azVar == null || !this.aku) {
            return;
        }
        azVar.yy();
        this.akt.yz();
        n nVar = this.akv.akl;
        if (nVar != null) {
            nVar.callbackDismiss();
        }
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
        this.akv = (com.kwad.components.core.s.a.b) Sr();
        this.aks = (FrameLayout) findViewById(R.id.ksad_js_container);
        i iVar = new i(getContext(), 1000, 0);
        this.gb = iVar;
        iVar.a(this.akv.aki);
        n nVar = this.akv.akl;
        if (nVar != null) {
            nVar.a(this.gb);
            this.gb.a(new g() { // from class: com.kwad.components.core.s.b.a.2
                @Override // com.kwad.sdk.core.webview.c.g
                public final void callTKBridge(String str) {
                    n nVar2 = a.this.akv.akl;
                    if (nVar2 != null) {
                        nVar2.callTKBridge(str);
                    }
                }
            });
            this.gb.a("hasTKBridge", Boolean.TRUE);
        }
        this.gb.a(getActivity(), this.akv.mAdResultData, this);
        this.akv.aaL.add(this.akw);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void az() {
        ww();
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
        return this.aks;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTKReaderScene() {
        return "tk_activity";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTkTemplateId() {
        return this.akv.aki.templateId;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final com.kwad.sdk.widget.g getTouchCoordsView() {
        return this.akv.mRootContainer;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        wz();
        this.gb.kQ();
        this.akv.aaL.remove(this.akw);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(o oVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(p pVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(com.kwad.components.core.webview.tachikoma.c.n nVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(u uVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        aVar.width = (int) ((bt.getScreenWidth(getContext()) / bA) + 0.5f);
        aVar.height = (int) ((bt.getScreenHeight(getContext()) / bA) + 0.5f);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(WebCloseStatus webCloseStatus) {
        getActivity().finish();
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
        this.akt = azVar;
    }
}
