package com.kwad.components.ad.interstitial.g;

import android.app.Activity;
import android.content.DialogInterface;
import com.kwad.components.ad.interstitial.d;
import com.kwad.components.ad.interstitial.f.c;
import com.kwad.components.core.page.widget.a;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static boolean e(final c cVar) {
        Activity ownerActivity;
        d dVar = cVar.lc;
        if (dVar != null && (ownerActivity = dVar.getOwnerActivity()) != null && !ownerActivity.isFinishing()) {
            AdInfo eM = e.eM(cVar.mAdTemplate);
            int dQ = com.kwad.components.ad.interstitial.c.b.dQ();
            int dR = com.kwad.components.ad.interstitial.c.b.dR();
            if (dQ > com.kwad.sdk.core.response.b.a.cB(eM) && dR < com.kwad.sdk.core.response.b.a.cC(eM)) {
                if (com.kwad.sdk.core.response.b.a.cD(eM) == 2) {
                    com.kwad.components.ad.interstitial.h.b.f(cVar);
                    return true;
                }
                if (com.kwad.sdk.core.response.b.a.cD(eM) == 1) {
                    new com.kwad.components.core.page.widget.a(ownerActivity, com.kwad.sdk.core.response.b.a.cE(eM), new a.InterfaceC0730a() { // from class: com.kwad.components.ad.interstitial.g.a.1
                        @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
                        public final void a(DialogInterface dialogInterface) {
                            dialogInterface.dismiss();
                            com.kwad.sdk.core.adlog.c.c(c.this.mAdTemplate, (JSONObject) null, new com.kwad.sdk.core.adlog.c.b().dZ(8));
                        }

                        @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
                        public final void b(DialogInterface dialogInterface) {
                            c cVar2 = c.this;
                            cVar2.a(false, -1, cVar2.cx);
                            dialogInterface.dismiss();
                            com.kwad.sdk.core.adlog.c.e(c.this.mAdTemplate, null, new com.kwad.sdk.core.adlog.c.b().dU(151).dZ(8));
                            c.this.lc.dismiss();
                        }

                        @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
                        public final void c(DialogInterface dialogInterface) {
                        }
                    }).show();
                    com.kwad.sdk.core.adlog.c.d(cVar.mAdTemplate, new JSONObject(), new com.kwad.sdk.core.adlog.c.b().dU(149).dZ(8));
                    return true;
                }
            }
        }
        return false;
    }
}
