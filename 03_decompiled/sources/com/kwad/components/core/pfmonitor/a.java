package com.kwad.components.core.pfmonitor;

import com.kwad.components.core.pfmonitor.b;
import com.kwad.components.core.pfmonitor.model.e;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class a implements b.InterfaceC0733b, Runnable {
    private e ahC;
    private com.kwad.components.core.pfmonitor.model.c ahD;
    private int ahE = 0;
    private final int ahF;

    public a(e eVar, int i) {
        this.ahF = i;
        this.ahC = eVar;
    }

    public final int getStatus() {
        return this.ahE;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.ahE = 1;
        try {
            com.kwad.components.core.pfmonitor.model.c a2 = b.a(new File(this.ahC.vu()), null, this.ahF, this);
            this.ahD = a2;
            a2.a(this.ahC);
            this.ahE = 2;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            this.ahE = 3;
        }
        if (this.ahD == null) {
            this.ahE = 3;
        }
    }

    public final com.kwad.components.core.pfmonitor.model.c vq() {
        if (this.ahE == 2) {
            return this.ahD;
        }
        return null;
    }
}
