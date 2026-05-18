package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.chunk.w;
import java.io.Closeable;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class o implements Closeable {
    protected ErrorBehaviour biM = ErrorBehaviour.STRICT;
    public final k bjM;
    public final boolean bki;
    protected final c bkj;
    protected final a bkk;
    protected final w bkl;
    protected int bkm;
    private i<? extends Object> bkn;

    public o(InputStream inputStream, boolean z) {
        this.bkm = -1;
        a aVar = new a(inputStream);
        this.bkk = aVar;
        boolean z2 = true;
        aVar.cg(true);
        c Td = Td();
        this.bkj = Td;
        try {
            if (aVar.b(Td, 36) != 36) {
                new PngjException("Could not read first 36 bytes (PNG signature+IHDR chunk)");
            }
            this.bjM = Td.SD();
            if (Td.SE() == null) {
                z2 = false;
            }
            this.bki = z2;
            aV(5024024L);
            aT(901001001L);
            aU(2024024L);
            this.bkl = new w(Td.biS);
            a(m.SW());
            this.bkm = -1;
        } catch (RuntimeException e) {
            this.bkk.close();
            this.bkj.close();
            throw e;
        }
    }

    private void SZ() {
        while (true) {
            c cVar = this.bkj;
            if (cVar.biR >= 4) {
                return;
            }
            if (this.bkk.a(cVar) <= 0) {
                new PngjException("Premature ending reading first chunks");
            }
        }
    }

    private void Tc() {
        this.bkj.ci(false);
    }

    private static c Td() {
        return new c(false);
    }

    private void a(i<? extends Object> iVar) {
        this.bkn = iVar;
    }

    private void aT(long j) {
        this.bkj.aT(901001001L);
    }

    private void aU(long j) {
        this.bkj.aU(2024024L);
    }

    private void aV(long j) {
        this.bkj.aV(5024024L);
    }

    public final w Ta() {
        if (this.bkj.SB()) {
            SZ();
        }
        return this.bkl;
    }

    public final void Tb() {
        Tc();
        if (this.bkj.SB()) {
            SZ();
        }
        end();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        com.kwad.sdk.pngencrypt.a.a.closeQuietly(this.bkj);
        com.kwad.sdk.pngencrypt.a.a.closeQuietly(this.bkk);
    }

    public final void end() {
        try {
            if (this.bkj.SB()) {
                SZ();
            }
            if (this.bkj.SC() != null && !this.bkj.SC().isDone()) {
                this.bkj.SC().SJ();
            }
            while (!this.bkj.isDone() && this.bkk.a(this.bkj) > 0) {
            }
            close();
        } catch (Throwable th) {
            close();
            throw th;
        }
    }

    public final String toString() {
        return this.bjM.toString() + " interlaced=" + this.bki;
    }
}
