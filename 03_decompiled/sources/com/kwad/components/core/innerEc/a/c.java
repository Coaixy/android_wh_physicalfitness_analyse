package com.kwad.components.core.innerEc.a;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.openalliance.ad.constant.br;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.core.proxy.g {
    private final d Sy;
    private final e Sz;
    private boolean kT;
    private final com.kwad.components.core.widget.g kX;
    private final AdTemplate mAdTemplate;

    private c(Activity activity, AdTemplate adTemplate, d dVar) {
        super(activity);
        this.kX = new com.kwad.components.core.widget.g() { // from class: com.kwad.components.core.innerEc.a.c.2
            @Override // com.kwad.components.core.widget.g
            public final void k(boolean z) {
                if (c.this.kT) {
                    Activity activity2 = c.this.mActivity;
                    com.kwad.sdk.core.c.b.LQ();
                    if (activity2 == com.kwad.sdk.core.c.b.getCurrentActivity()) {
                        com.kwad.sdk.core.adlog.c.l(c.this.mAdTemplate, z ? 2 : 1);
                        c.this.dz();
                    }
                }
            }
        };
        this.mAdTemplate = adTemplate;
        this.Sy = dVar;
        this.Sz = new e() { // from class: com.kwad.components.core.innerEc.a.c.1
            @Override // com.kwad.components.core.innerEc.a.e
            public final void oH() {
                if (c.this.Sy != null) {
                    d unused = c.this.Sy;
                }
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void oI() {
                if (c.this.Sy != null) {
                    c.this.Sy.oI();
                }
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void pf() {
                c.this.dismiss();
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void ra() {
                if (c.this.Sy != null) {
                    c.this.Sy.ra();
                }
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void re() {
                if (c.this.Sy != null) {
                    d unused = c.this.Sy;
                }
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void rf() {
                if (c.this.Sy != null) {
                    c.this.Sy.rf();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dz() {
        b bVar = new b(this.mContext, this.mAdTemplate, this.Sz);
        this.Dz.removeAllViews();
        this.Dz.addView(bVar);
    }

    @Override // com.kwad.components.core.proxy.g, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
            com.kwad.sdk.core.d.c.d("AuthHintDialog", br.b.C);
            this.Sy.gf();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.g
    public final float dx() {
        return 0.0f;
    }

    @Override // com.kwad.components.core.proxy.g
    public final ViewGroup dy() {
        com.kwad.components.core.widget.f fVar = new com.kwad.components.core.widget.f(this.mContext);
        fVar.setOrientationChangeListener(this.kX);
        return fVar;
    }

    @Override // com.kwad.components.core.proxy.g
    public final int getLayoutId() {
        return 0;
    }

    @Override // com.kwad.components.core.proxy.g
    public final void h(View view) {
        dz();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.kT = z;
        com.kwad.sdk.core.d.c.d("AuthHintDialog", "onWindowFocusChanged: " + z);
    }

    @Override // com.kwad.components.core.proxy.g
    public final boolean rg() {
        return false;
    }

    public static boolean a(AdTemplate adTemplate, d dVar) {
        try {
            com.kwad.sdk.core.c.b.LQ();
            Activity currentActivity = com.kwad.sdk.core.c.b.getCurrentActivity();
            if (currentActivity != null && !currentActivity.isFinishing()) {
                new c(currentActivity, adTemplate, dVar).show();
                dVar.pe();
                return true;
            }
            com.kwad.sdk.core.d.c.d("AuthHintDialog", "showDialog fail activity:" + currentActivity);
            return false;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.d("AuthHintDialog", "showDialog fail error:" + th);
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            dVar.rf();
            return false;
        }
    }
}
