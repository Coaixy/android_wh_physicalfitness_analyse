package com.kwad.sdk.core.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static c aYd;
    private static c aYe;

    public static c k(boolean z, boolean z2) {
        c cVar;
        com.kwad.sdk.core.d.c.d("KSUserAgentManager", "obtainUAGetter useKwaiUA: " + z + ", unionUAMark: " + z2);
        if (z) {
            if (aYd == null) {
                aYd = new b();
            }
            cVar = aYd;
        } else {
            if (aYe == null) {
                aYe = new d();
            }
            cVar = aYe;
        }
        cVar.bI(z2);
        com.kwad.sdk.core.d.c.d("KSUserAgentManager", "obtainUAGetter result: " + cVar);
        return cVar;
    }
}
