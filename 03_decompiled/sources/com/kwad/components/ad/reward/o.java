package com.kwad.components.ad.reward;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class o {
    public static void a(int i, int i2, g gVar, com.kwad.components.ad.reward.model.c cVar) {
        if (i == 0) {
            com.kwad.sdk.core.adlog.c.o(cVar.getAdTemplate(), 1);
            return;
        }
        if (i == 1) {
            if (i2 == 0) {
                if (gVar.sM.lc()) {
                    com.kwad.sdk.core.adlog.c.o(cVar.getAdTemplate(), 1);
                    return;
                }
                return;
            } else if (gVar.sM.lc()) {
                com.kwad.sdk.core.adlog.c.o(cVar.getAdTemplate(), 5);
                return;
            } else {
                com.kwad.sdk.core.adlog.c.o(cVar.getAdTemplate(), 4);
                return;
            }
        }
        if (i != 2) {
            return;
        }
        if (i2 == 0) {
            if (gVar.sL.lc()) {
                com.kwad.sdk.core.adlog.c.o(cVar.getAdTemplate(), 1);
            }
        } else if (gVar.sL.lc()) {
            com.kwad.sdk.core.adlog.c.o(cVar.getAdTemplate(), 3);
        } else {
            com.kwad.sdk.core.adlog.c.o(cVar.getAdTemplate(), 2);
        }
    }
}
