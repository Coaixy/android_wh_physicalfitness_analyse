package com.kwad.framework.filedownloader.download;

import com.kwad.framework.filedownloader.a.c;
import com.kwad.framework.filedownloader.f.c;
import com.kwad.framework.filedownloader.services.c;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private com.kwad.framework.filedownloader.services.c aAu;
    private c.a aAv;
    private c.b aAw;
    private c.e aAx;
    private volatile com.kwad.framework.filedownloader.b.a aAy;
    private c.d aAz;

    public static final class a {
        private static final b aAA = new b();
    }

    public static b BZ() {
        return a.aAA;
    }

    private c.a Ce() {
        c.a aVar = this.aAv;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            try {
                if (this.aAv == null) {
                    this.aAv = Ch().Df();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aAv;
    }

    private c.b Cf() {
        c.b bVar = this.aAw;
        if (bVar != null) {
            return bVar;
        }
        synchronized (this) {
            try {
                if (this.aAw == null) {
                    this.aAw = Ch().De();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aAw;
    }

    private c.e Cg() {
        c.e eVar = this.aAx;
        if (eVar != null) {
            return eVar;
        }
        synchronized (this) {
            try {
                if (this.aAx == null) {
                    this.aAx = Ch().Dd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aAx;
    }

    private com.kwad.framework.filedownloader.services.c Ch() {
        com.kwad.framework.filedownloader.services.c cVar = this.aAu;
        if (cVar != null) {
            return cVar;
        }
        synchronized (this) {
            try {
                if (this.aAu == null) {
                    this.aAu = new com.kwad.framework.filedownloader.services.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aAu;
    }

    public final c.d Ca() {
        c.d dVar = this.aAz;
        if (dVar != null) {
            return dVar;
        }
        synchronized (this) {
            try {
                if (this.aAz == null) {
                    this.aAz = Ch().Dg();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aAz;
    }

    public final synchronized com.kwad.framework.filedownloader.b.a Cb() {
        if (this.aAy != null) {
            return this.aAy;
        }
        this.aAy = Ch().Dc();
        a(this.aAy.BQ());
        return this.aAy;
    }

    public final int Cc() {
        return Ch().Cc();
    }

    public final boolean Cd() {
        Cg();
        return true;
    }

    public final void a(c.b bVar) {
        synchronized (this) {
            this.aAu = new com.kwad.framework.filedownloader.services.c(bVar);
            this.aAw = null;
            this.aAx = null;
            this.aAy = null;
            this.aAz = null;
        }
    }

    public final void b(c.b bVar) {
        synchronized (this) {
            this.aAu = new com.kwad.framework.filedownloader.services.c(bVar);
        }
    }

    public final com.kwad.framework.filedownloader.a.b bY(String str) {
        try {
            return Cf().bV(str);
        } catch (Throwable unused) {
            c.b bVar = new c.b();
            this.aAw = bVar;
            return bVar.bV(str);
        }
    }

    public final com.kwad.framework.filedownloader.e.a b(File file) {
        return Cg().c(file);
    }

    public final int a(int i, String str, String str2, long j) {
        return Ce().Y(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x004e, code lost:
    
        if (r15.CW() <= 0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:62:0x0032, B:64:0x0039, B:66:0x0040, B:68:0x0046, B:11:0x005c, B:27:0x006a, B:29:0x0076, B:10:0x0059), top: B:61:0x0032 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(com.kwad.framework.filedownloader.b.a.InterfaceC0759a r23) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.framework.filedownloader.download.b.a(com.kwad.framework.filedownloader.b.a$a):void");
    }
}
