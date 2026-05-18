package com.kwad.sdk;

import androidx.annotation.NonNull;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g {
    private static AdHttpProxy aFo;

    @NonNull
    public static AdHttpProxy EF() {
        AdHttpProxy adHttpProxy = aFo;
        if (adHttpProxy != null) {
            return adHttpProxy;
        }
        if (com.kwad.framework.a.a.oF.booleanValue()) {
            return EG();
        }
        try {
            if (com.kwad.sdk.core.network.a.c.Mf() != null) {
                aFo = new com.kwad.sdk.core.network.c.b();
            } else {
                aFo = new com.kwad.sdk.core.network.c.a();
            }
        } catch (Throwable unused) {
            aFo = new com.kwad.sdk.core.network.c.a();
        }
        return aFo;
    }

    private static AdHttpProxy EG() {
        com.kwad.sdk.components.d.f(DevelopMangerComponents.class);
        return new Random().nextInt(5) != 0 ? new com.kwad.sdk.core.network.c.b() : new com.kwad.sdk.core.network.c.a();
    }
}
