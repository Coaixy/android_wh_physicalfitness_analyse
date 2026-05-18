package com.kwad.sdk.utils;

import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class t {
    private static boolean bnR;
    private static boolean bnS;

    public static boolean UA() {
        return ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).FF() && bnR;
    }

    public static boolean UB() {
        return (!((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(16L)) & bnR;
    }

    public static boolean UC() {
        return (!((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(4096L)) & bnR;
    }

    public static boolean UD() {
        return (!((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(1L)) & bnR;
    }

    public static boolean UE() {
        return (!((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(128L)) & bnR;
    }

    public static boolean UF() {
        return (!((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(128L)) & bnR;
    }

    public static boolean Ux() {
        return (!((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(2L)) & bnR;
    }

    public static boolean Uy() {
        return (!((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(4L)) & bnR;
    }

    public static boolean Uz() {
        return (!((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(2048L)) & bnR;
    }

    public static synchronized void cs(boolean z) {
        synchronized (t.class) {
            if (bnS) {
                return;
            }
            bnS = true;
            bnR = true;
            GlobalThreadPools.NY().execute(new bi() { // from class: com.kwad.sdk.utils.t.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    ((com.kwad.sdk.service.a.b) ServiceProvider.get(com.kwad.sdk.service.a.b.class)).Fp();
                }
            });
        }
    }
}
