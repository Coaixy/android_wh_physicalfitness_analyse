package com.kwad.framework.filedownloader.services;

import com.kwad.framework.filedownloader.a.c;
import com.kwad.framework.filedownloader.e.b;
import com.kwad.framework.filedownloader.f.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private final b aCq;

    public interface a {
        c.b Cf();
    }

    public static class b {
        c.InterfaceC0764c aCr;
        Integer aCs;
        c.e aCt;
        c.b aCu;
        a aCv;
        c.a aCw;
        c.d aCx;

        public final b a(c.b bVar) {
            this.aCu = bVar;
            return this;
        }

        public final b cP(int i) {
            this.aCs = Integer.MAX_VALUE;
            return this;
        }

        public final String toString() {
            return com.kwad.framework.filedownloader.f.f.c("component: database[%s], maxNetworkCount[%s], outputStream[%s], connection[%s], connectionCountAdapter[%s]", this.aCr, this.aCs, this.aCt, this.aCu, this.aCw);
        }

        public final b a(a aVar) {
            this.aCv = aVar;
            return this;
        }
    }

    public c() {
        this.aCq = null;
    }

    private static c.d Dh() {
        return new com.kwad.framework.filedownloader.services.b();
    }

    private static int Di() {
        return com.kwad.framework.filedownloader.f.e.Dy().aCR;
    }

    private static c.e Dj() {
        return new b.a();
    }

    private static c.b Dk() {
        return new c.b();
    }

    private static c.a Dl() {
        return new com.kwad.framework.filedownloader.a.a();
    }

    public final int Cc() {
        Integer num;
        b bVar = this.aCq;
        if (bVar != null && (num = bVar.aCs) != null) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "initial FileDownloader manager with the customize maxNetworkThreadCount: %d", num);
            }
            return com.kwad.framework.filedownloader.f.e.cT(num.intValue());
        }
        return Di();
    }

    public final com.kwad.framework.filedownloader.b.a Dc() {
        c.InterfaceC0764c interfaceC0764c;
        b bVar = this.aCq;
        if (bVar == null || (interfaceC0764c = bVar.aCr) == null) {
            return new com.kwad.framework.filedownloader.b.c();
        }
        com.kwad.framework.filedownloader.b.a Dx = interfaceC0764c.Dx();
        return Dx != null ? Dx : new com.kwad.framework.filedownloader.b.c();
    }

    public final c.e Dd() {
        c.e eVar;
        b bVar = this.aCq;
        if (bVar != null && (eVar = bVar.aCt) != null) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "initial FileDownloader manager with the customize output stream: %s", eVar);
            }
            return eVar;
        }
        return Dj();
    }

    public final c.b De() {
        c.b Cf;
        b bVar = this.aCq;
        if (bVar == null) {
            return Dk();
        }
        a aVar = bVar.aCv;
        return (aVar == null || (Cf = aVar.Cf()) == null) ? Dk() : Cf;
    }

    public final c.a Df() {
        c.a aVar;
        b bVar = this.aCq;
        if (bVar != null && (aVar = bVar.aCw) != null) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "initial FileDownloader manager with the customize connection count adapter: %s", aVar);
            }
            return aVar;
        }
        return Dl();
    }

    public final c.d Dg() {
        c.d dVar;
        b bVar = this.aCq;
        if (bVar != null && (dVar = bVar.aCx) != null) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "initial FileDownloader manager with the customize id generator: %s", dVar);
            }
            return dVar;
        }
        return Dh();
    }

    public c(b bVar) {
        this.aCq = bVar;
    }
}
