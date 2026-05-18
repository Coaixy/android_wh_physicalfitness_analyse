package com.kwad.components.core.t;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.bi;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    private static volatile b akJ;

    private b() {
    }

    private static void bc(AdTemplate adTemplate) {
        if (com.kwad.components.core.innerEc.f.aG(adTemplate)) {
            com.kwad.components.core.innerEc.f.init();
        }
    }

    @NonNull
    public static b wE() {
        if (akJ == null) {
            synchronized (b.class) {
                try {
                    if (akJ == null) {
                        akJ = new b();
                    }
                } finally {
                }
            }
        }
        return akJ;
    }

    public final boolean a(final AdTemplate adTemplate, @Nullable JSONObject jSONObject, @Nullable com.kwad.sdk.core.adlog.c.b bVar) {
        boolean z = false;
        if (((DevelopMangerComponents) com.kwad.sdk.components.d.f(DevelopMangerComponents.class)) != null) {
            com.kwad.sdk.core.d.c.d("AdEventHelper", "processAdImpress notImpression: false");
        }
        if (bVar != null) {
            bVar.b(adTemplate, null, null, null);
        }
        boolean b = com.kwad.sdk.core.adlog.c.b(adTemplate, jSONObject, bVar);
        try {
            SceneImpl sceneImpl = adTemplate.mAdScene;
            if (sceneImpl != null && sceneImpl.adStyle == 10000) {
                z = true;
            }
            int i = adTemplate.adStyle;
            if (i == 3 || i == 2 || i == 13 || z) {
                com.kwad.sdk.core.response.b.e.eM(adTemplate);
                if (b && com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.d.a.class) != null) {
                    com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.d.a.class);
                }
            }
        } catch (Throwable unused) {
        }
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.components.core.t.b.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.core.c.a os = com.kwad.components.core.c.a.os();
                if (os != null) {
                    os.w(com.kwad.sdk.core.response.b.e.eW(adTemplate));
                }
            }
        });
        com.kwad.components.core.c.g.oF().ay(adTemplate);
        bc(adTemplate);
        if (b && com.kwad.sdk.core.response.b.a.dE(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            com.kwad.components.core.innerEc.logger.a.aL(adTemplate);
        }
        return b;
    }
}
