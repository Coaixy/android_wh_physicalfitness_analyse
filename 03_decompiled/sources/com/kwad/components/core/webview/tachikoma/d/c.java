package com.kwad.components.core.webview.tachikoma.d;

import android.content.DialogInterface;
import android.widget.FrameLayout;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.c.z;
import com.kwad.components.core.webview.tachikoma.d.e;
import com.kwad.components.offline.api.tk.model.StyleTemplate;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.l;
import com.kwad.sdk.core.webview.c.g;
import com.kwad.sdk.utils.bt;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends a {
    private String BE;
    private FrameLayout aks;
    private e arS;
    private p aud;
    private az aue;
    private com.kwad.components.core.webview.tachikoma.f.e auf = new com.kwad.components.core.webview.tachikoma.f.e() { // from class: com.kwad.components.core.webview.tachikoma.d.c.2
        @Override // com.kwad.components.core.webview.tachikoma.f.e
        public final void hh() {
            if (c.this.aue != null) {
                c.this.aue.yw();
                c.this.aue.yx();
            }
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.e
        public final void hp() {
            if (c.this.aue != null) {
                c.this.aue.yy();
                c.this.aue.yz();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void zw() {
        e.a aVar = this.atX.auc;
        if (aVar != null) {
            aVar.hj();
        }
        com.kwad.components.core.webview.tachikoma.e.c.zF().u(getTkTemplateId(), getTKReaderScene());
        l lVar = this.atX.atZ;
        if (lVar != null) {
            lVar.callbackPageStatus(false, "render failed");
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(a.C0741a c0741a) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.a, com.kwad.components.core.webview.tachikoma.j
    public final void aA() {
        super.aA();
        b bVar = this.atX;
        if (bVar.aub) {
            com.kwad.components.core.webview.tachikoma.f.c cVar = bVar.akg;
            if (cVar != null) {
                cVar.H(true);
                return;
            }
            return;
        }
        e eVar = this.arS;
        if (eVar != null) {
            eVar.dismiss();
        }
        com.kwad.components.core.webview.tachikoma.f.c cVar2 = this.atX.akg;
        if (cVar2 != null) {
            cVar2.hq();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void aB() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        e eVar = this.arS;
        if (eVar != null) {
            eVar.a(this.auf);
        }
        if (this.atX.atZ != null) {
            this.gb.a(new g() { // from class: com.kwad.components.core.webview.tachikoma.d.c.1
                @Override // com.kwad.sdk.core.webview.c.g
                public final void callTKBridge(String str) {
                    c.this.atX.atZ.callTKBridge(str);
                }
            });
            this.atX.atZ.a(this.gb);
            this.gb.a("hasTKBridge", Boolean.TRUE);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void az() {
        l lVar = this.atX.atZ;
        if (lVar != null) {
            lVar.callbackPageStatus(true, null);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public String getRegisterViewKey() {
        return null;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public FrameLayout getTKContainer() {
        return this.aks;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public String getTKReaderScene() {
        return "tk_dialog";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public String getTkTemplateId() {
        StyleTemplate styleTemplate = this.atX.aki;
        return styleTemplate != null ? styleTemplate.templateId : this.BE;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.aks = (FrameLayout) findViewById(R.id.ksad_tk_dialog_container);
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.a
    public final void a(b bVar) {
        super.a(bVar);
        b bVar2 = this.atX;
        this.BE = bVar2.BE;
        this.arS = bVar2.arS;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        float f;
        float f2;
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        FrameLayout frameLayout = this.aks;
        if (frameLayout != null) {
            f = frameLayout.getHeight();
            f2 = this.aks.getWidth();
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        if (f != 0.0f && f2 != 0.0f) {
            aVar.width = (int) ((f2 / bA) + 0.5f);
            aVar.height = (int) ((f / bA) + 0.5f);
        } else {
            aVar.width = (int) ((bt.getScreenWidth(getContext()) / bA) + 0.5f);
            aVar.height = (int) ((bt.getScreenHeight(getContext()) / bA) + 0.5f);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.a, com.kwad.components.core.webview.tachikoma.j
    public final void a(p pVar) {
        this.aud = pVar;
        long j = this.atX.BK;
        if (pVar == null || j <= 0) {
            return;
        }
        z zVar = new z();
        zVar.qT = (int) ((j / 1000.0f) + 0.5f);
        this.aud.a(zVar);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
        this.aue = azVar;
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.a, com.kwad.components.core.webview.tachikoma.j
    public final void a(u uVar) {
        super.a(uVar);
        e eVar = this.arS;
        if (eVar != null) {
            eVar.dismiss();
        }
        com.kwad.components.core.webview.tachikoma.f.c cVar = this.atX.akg;
        if (cVar != null) {
            cVar.H(true);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.a, com.kwad.components.core.webview.tachikoma.j
    public void a(WebCloseStatus webCloseStatus) {
        super.a(webCloseStatus);
        l lVar = this.atX.atZ;
        if (lVar != null) {
            lVar.callbackDialogDismiss();
        }
    }

    public void a(TKRenderFailReason tKRenderFailReason) {
        e eVar = this.arS;
        if (eVar != null) {
            if (eVar.isShowing()) {
                this.arS.d(new DialogInterface.OnDismissListener() { // from class: com.kwad.components.core.webview.tachikoma.d.c.3
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        c.this.arS.e(this);
                        c.this.zw();
                    }
                });
            } else {
                zw();
            }
            this.arS.dismiss();
            return;
        }
        zw();
    }
}
