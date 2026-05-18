package com.kwad.sdk.crash.online.monitor.block;

import com.kwad.sdk.service.ServiceProvider;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private static com.kwad.sdk.crash.online.monitor.a.a bek;

    public static com.kwad.sdk.crash.online.monitor.a.a Qo() {
        return bek;
    }

    public static boolean Qp() {
        com.kwad.sdk.crash.online.monitor.a.a aVar = bek;
        return aVar != null && aVar.Qs();
    }

    public static void d(com.kwad.sdk.crash.online.monitor.a.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            if (aVar.Qv()) {
                com.kwad.sdk.core.d.c.d("perfMonitor.BlockManager", "allFuncDisable");
                return;
            }
            if (!a.Qm()) {
                com.kwad.sdk.core.d.c.d("perfMonitor.BlockManager", "!hasBlockMonitor");
                return;
            }
            a.a(aVar);
            bek = aVar;
            boolean bY = a.bY(true);
            com.kwad.sdk.core.d.c.d("perfMonitor.BlockManager", "hasTenBlockHook:" + bY);
            if (aVar.aJk < new Random().nextFloat()) {
                return;
            }
            b.a(aVar);
            if (aVar.Qt() && bY) {
                c.b(aVar);
            }
            if (aVar.Qu()) {
                com.kwad.sdk.core.d.c.d("perfMonitor.BlockManager", "hasOtherBlockMonitor:" + a.bZ(false));
            }
        } catch (Throwable th) {
            try {
                ServiceProvider.reportSdkCaughtException(th);
            } catch (Exception unused) {
            }
        }
    }
}
