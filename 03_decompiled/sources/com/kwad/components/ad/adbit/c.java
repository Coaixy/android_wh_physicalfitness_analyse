package com.kwad.components.ad.adbit;

import android.os.SystemClock;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static void a(boolean z, boolean z2) {
        int i = z2 ? 1 : 2;
        try {
            d P = d.P();
            P.bE = i;
            P.bG = z ? "v1" : "v2";
            a(P);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(long j, boolean z, boolean z2) {
        int i = z2 ? 1 : 2;
        try {
            d Q = d.Q();
            Q.bE = i;
            Q.bF = SystemClock.elapsedRealtime() - j;
            Q.bG = z ? "v1" : "v2";
            a(Q);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static void a(final d dVar) {
        GlobalThreadPools.NY().execute(new bi() { // from class: com.kwad.components.ad.adbit.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.z(d.this);
            }
        });
    }
}
