package com.kwad.components.core.page.widget.a;

import android.app.Activity;
import android.app.Fragment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.a.b;
import com.kwad.components.core.proxy.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private j agP;

    public final j a(String str, Activity activity, j jVar) {
        return a(str, activity, jVar, new f(), -1);
    }

    public final void dismiss() {
        j jVar = this.agP;
        if (jVar != null) {
            jVar.dismiss();
        }
    }

    private j a(String str, Activity activity, j jVar, g gVar, int i) {
        return a(str, activity, jVar, gVar, -1, null);
    }

    private j a(String str, Activity activity, j jVar, g gVar, int i, @Nullable c cVar) {
        if (gVar == null) {
            gVar = new f();
        }
        e ba = gVar.ba(str);
        ba.aha = i;
        ba.ahc = null;
        ba.agV = 0.8f;
        ba.agW = com.kwad.sdk.c.a.a.a(activity, 4.0f);
        a(activity, ba);
        return a(activity, jVar, ba);
    }

    private static void a(Activity activity, e eVar) {
        float f = eVar.agT;
        if (f >= 1.0f) {
            eVar.agS = true;
            eVar.agT = 1.0f;
        } else if (f < 0.0f) {
            eVar.agT = 0.0f;
        }
        if (eVar.agS) {
            eVar.agU = com.kwad.sdk.c.a.a.k(activity);
            return;
        }
        float f2 = eVar.agT;
        if (f2 <= 0.0f || f2 > 1.0f) {
            return;
        }
        eVar.agU = com.kwad.sdk.c.a.a.k(activity) * f;
    }

    private j a(Activity activity, j jVar, e eVar) {
        j a2 = a(jVar, eVar);
        this.agP = a2;
        a2.a(activity.getFragmentManager(), "WEB_HALF_DIALOG");
        return this.agP;
    }

    private j a(j jVar, e eVar) {
        a a2 = a.a(eVar);
        if (!eVar.agY) {
            a2.bs((int) eVar.agU);
        }
        return a(a2, jVar, eVar);
    }

    private b a(@NonNull a aVar, final j jVar, e eVar) {
        aVar.a(new b.a() { // from class: com.kwad.components.core.page.widget.a.d.1
            @Override // com.kwad.components.core.page.widget.a.b.a
            public final Fragment vi() {
                return jVar;
            }
        });
        int i = eVar.aha;
        if (i > 0) {
            aVar.br(i);
        }
        return aVar;
    }
}
