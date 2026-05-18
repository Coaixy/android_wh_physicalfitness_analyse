package com.kwad.framework.filedownloader.download;

import android.os.SystemClock;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.framework.filedownloader.exception.FileDownloadNetworkPolicyException;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private final boolean aAG;
    private final int aAj;
    private final long aAr;
    long aAs;
    private final long aAt;
    private final com.kwad.framework.filedownloader.b.a aAy;
    private com.kwad.framework.filedownloader.e.a aBA;
    private volatile long aBB;
    private volatile long aBC;
    private final f aBg;
    private final int aBi;
    private final c aBy;
    private final com.kwad.framework.filedownloader.a.b aBz;
    private final String aoI;
    private final long contentLength;
    private volatile boolean nl;

    public static class a {
        Integer aAp;
        com.kwad.framework.filedownloader.download.a aAq;
        c aBD;
        Boolean aBd;
        f aBg;
        Integer aBk;
        com.kwad.framework.filedownloader.a.b aBz;
        String aoI;

        public final e CD() {
            com.kwad.framework.filedownloader.a.b bVar;
            com.kwad.framework.filedownloader.download.a aVar;
            Integer num;
            if (this.aBd == null || (bVar = this.aBz) == null || (aVar = this.aAq) == null || this.aBg == null || this.aoI == null || (num = this.aAp) == null || this.aBk == null) {
                throw new IllegalArgumentException();
            }
            return new e(bVar, aVar, this.aBD, num.intValue(), this.aBk.intValue(), this.aBd.booleanValue(), this.aBg, this.aoI, (byte) 0);
        }

        public final a a(c cVar) {
            this.aBD = cVar;
            return this;
        }

        public final a b(f fVar) {
            this.aBg = fVar;
            return this;
        }

        public final a bx(boolean z) {
            this.aBd = Boolean.valueOf(z);
            return this;
        }

        public final a c(com.kwad.framework.filedownloader.download.a aVar) {
            this.aAq = aVar;
            return this;
        }

        public final a cD(int i) {
            this.aBk = Integer.valueOf(i);
            return this;
        }

        public final a cE(int i) {
            this.aAp = Integer.valueOf(i);
            return this;
        }

        public final a cc(String str) {
            this.aoI = str;
            return this;
        }

        public final a d(com.kwad.framework.filedownloader.a.b bVar) {
            this.aBz = bVar;
            return this;
        }
    }

    public /* synthetic */ e(com.kwad.framework.filedownloader.a.b bVar, com.kwad.framework.filedownloader.download.a aVar, c cVar, int i, int i2, boolean z, f fVar, String str, byte b) {
        this(bVar, aVar, cVar, i, i2, z, fVar, str);
    }

    private void CC() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (com.kwad.framework.filedownloader.f.f.i(this.aAs - this.aBB, elapsedRealtime - this.aBC)) {
            sync();
            this.aBB = this.aAs;
            this.aBC = elapsedRealtime;
        }
    }

    private void sync() {
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.aBA.Dt();
            if (this.aBy != null) {
                this.aAy.a(this.aAj, this.aBi, this.aAs);
            } else {
                this.aBg.Cl();
            }
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", Integer.valueOf(this.aAj), Integer.valueOf(this.aBi), Long.valueOf(this.aAs), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        } catch (IOException e) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", e);
            }
        }
    }

    public final void pause() {
        this.nl = true;
    }

    public final void run() {
        com.kwad.framework.filedownloader.e.a aVar;
        boolean Cd;
        if (this.nl) {
            return;
        }
        long b = com.kwad.framework.filedownloader.f.f.b(this.aBi, this.aBz);
        if (b == 0) {
            throw new FileDownloadGiveUpRetryException(com.kwad.framework.filedownloader.f.f.c("there isn't any content need to download on %d-%d with the content-length is 0", Integer.valueOf(this.aAj), Integer.valueOf(this.aBi)));
        }
        long j = this.contentLength;
        if (j > 0 && b != j) {
            throw new FileDownloadGiveUpRetryException(com.kwad.framework.filedownloader.f.f.c("require %s with contentLength(%d), but the backend response contentLength is %d on downloadId[%d]-connectionIndex[%d], please ask your backend dev to fix such problem.", this.aAt == 0 ? com.kwad.framework.filedownloader.f.f.c("range[%d-)", Long.valueOf(this.aAs)) : com.kwad.framework.filedownloader.f.f.c("range[%d-%d)", Long.valueOf(this.aAs), Long.valueOf(this.aAt)), Long.valueOf(this.contentLength), Long.valueOf(b), Integer.valueOf(this.aAj), Integer.valueOf(this.aBi)));
        }
        long j2 = this.aAs;
        try {
            Cd = b.BZ().Cd();
            if (this.aBy != null && !Cd) {
                throw new IllegalAccessException("can't using multi-download when the output stream can't support seek");
            }
            aVar = com.kwad.framework.filedownloader.f.f.cq(this.aoI);
        } catch (Throwable th) {
            th = th;
            aVar = null;
        }
        try {
            this.aBA = aVar;
            if (Cd) {
                aVar.seek(this.aAs);
            }
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "start fetch(%d): range [%d, %d), seek to[%d]", Integer.valueOf(this.aBi), Long.valueOf(this.aAr), Long.valueOf(this.aAt), Long.valueOf(this.aAs));
            }
            InputStream inputStream = this.aBz.getInputStream();
            byte[] bArr = new byte[4096];
            if (this.nl) {
                com.kwad.sdk.crash.utils.b.closeQuietly(inputStream);
                com.kwad.sdk.crash.utils.b.closeQuietly(aVar);
                return;
            }
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                aVar.write(bArr, 0, read);
                long j3 = read;
                this.aAs += j3;
                this.aBg.onProgress(j3);
                CC();
                if (this.nl) {
                    break;
                } else if (this.aAG && com.kwad.framework.filedownloader.f.f.DD()) {
                    throw new FileDownloadNetworkPolicyException();
                }
            }
            if (aVar != null) {
                sync();
            }
            com.kwad.sdk.crash.utils.b.closeQuietly(inputStream);
            com.kwad.sdk.crash.utils.b.closeQuietly(aVar);
            long j4 = this.aAs - j2;
            if (b != -1 && b != j4) {
                throw new FileDownloadGiveUpRetryException(com.kwad.framework.filedownloader.f.f.c("fetched length[%d] != content length[%d], range[%d, %d) offset[%d] fetch begin offset", Long.valueOf(j4), Long.valueOf(b), Long.valueOf(this.aAr), Long.valueOf(this.aAt), Long.valueOf(this.aAs), Long.valueOf(j2)));
            }
            this.aBg.a(this.aBy, this.aAr, this.aAt);
        } catch (Throwable th2) {
            th = th2;
            com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) null);
            com.kwad.sdk.crash.utils.b.closeQuietly(aVar);
            throw th;
        }
    }

    private e(com.kwad.framework.filedownloader.a.b bVar, com.kwad.framework.filedownloader.download.a aVar, c cVar, int i, int i2, boolean z, f fVar, String str) {
        this.aBB = 0L;
        this.aBC = 0L;
        this.aBg = fVar;
        this.aoI = str;
        this.aBz = bVar;
        this.aAG = z;
        this.aBy = cVar;
        this.aBi = i2;
        this.aAj = i;
        this.aAy = b.BZ().Cb();
        this.aAr = aVar.aAr;
        this.aAt = aVar.aAt;
        this.aAs = aVar.aAs;
        this.contentLength = aVar.contentLength;
    }
}
