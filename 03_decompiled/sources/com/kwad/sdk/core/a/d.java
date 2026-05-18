package com.kwad.sdk.core.a;

import androidx.annotation.NonNull;
import com.kwad.sdk.components.DevelopMangerComponents;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private static h aRR;

    public static void a(String str, Map<String, String> map, String str2) {
        qD().a(str, map, str2);
    }

    public static String av(String str) {
        return qD().av(str);
    }

    public static String getResponseData(String str) {
        com.kwad.sdk.components.d.f(DevelopMangerComponents.class);
        return qD().getResponseData(str);
    }

    public static void h(@NonNull Map<String, String> map) {
        qD().h(map);
    }

    private static h qD() {
        h hVar = aRR;
        if (hVar != null) {
            return hVar;
        }
        com.kwad.sdk.components.h hVar2 = (com.kwad.sdk.components.h) com.kwad.sdk.components.d.f(com.kwad.sdk.components.h.class);
        if (hVar2 != null) {
            hVar2.qD();
            aRR = hVar2.qD();
        } else {
            aRR = new a();
        }
        return aRR;
    }
}
