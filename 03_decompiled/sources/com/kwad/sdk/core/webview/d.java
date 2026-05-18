package com.kwad.sdk.core.webview;

import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.core.webview.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private long bbj;
    private long bbk;
    private boolean bbl;
    private boolean bbm;

    public static void d(c.a aVar) {
        if (aVar != null) {
            com.kwad.sdk.core.adlog.c.b(aVar.getAdTemplate(), aVar.pM());
        }
    }

    public final void a(c.a aVar) {
        if (aVar != null) {
            com.kwad.sdk.core.adlog.c.a pM = aVar.pM();
            a.C0779a c0779a = new a.C0779a();
            c0779a.a(aVar.getAdTemplate(), null, null, null);
            AdTrackLog adTrackLog = c0779a.aKS;
            if (adTrackLog != null) {
                adTrackLog.setKsUaPattern(aVar.Pv());
                c0779a.aKS.setUnionMark(aVar.Pw());
            }
            pM.a(c0779a);
            com.kwad.sdk.core.adlog.c.a(aVar.getAdTemplate(), pM);
        }
        if (aVar != null) {
            this.bbj = System.currentTimeMillis();
            this.bbk = System.currentTimeMillis();
        }
    }

    public final void b(c.a aVar) {
        if (aVar != null) {
            com.kwad.sdk.core.adlog.c.l(aVar.getAdTemplate(), System.currentTimeMillis() - this.bbj);
        }
    }

    public final void c(c.a aVar) {
        if (aVar == null || this.bbl) {
            return;
        }
        this.bbl = true;
        long j = 0;
        if (this.bbj > 0) {
            j = System.currentTimeMillis() - this.bbj;
            this.bbj = -1L;
        }
        com.kwad.sdk.core.adlog.c.a(aVar.getAdTemplate(), aVar.pM(), j);
    }

    public final void e(c.a aVar) {
        if (aVar == null || this.bbm) {
            return;
        }
        this.bbm = true;
        long j = 0;
        if (this.bbk > 0) {
            j = System.currentTimeMillis() - this.bbk;
            this.bbk = -1L;
        }
        com.kwad.sdk.core.adlog.c.b(aVar.getAdTemplate(), aVar.pM(), j);
    }
}
