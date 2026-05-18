package com.kwad.components.core.c;

import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ae;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static void ag(String str) {
        if (ov() && com.kwad.sdk.l.Gq().Fw()) {
            ae.V(ServiceProvider.getContext(), str);
        }
    }

    public static void b(e eVar) {
        ag("使用缓存策略: " + eVar.oA());
    }

    public static boolean ov() {
        return false;
    }
}
