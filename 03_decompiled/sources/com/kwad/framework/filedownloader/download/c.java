package com.kwad.framework.filedownloader.download;

import com.kwad.framework.filedownloader.download.ConnectTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements Runnable {
    private final boolean aAG;
    private final int aAj;
    private final ConnectTask aBf;
    private final f aBg;
    private e aBh;
    final int aBi;
    private final String aoI;
    private volatile boolean nl;

    public static class a {
        private Boolean aBd;
        private f aBg;
        private final ConnectTask.a aBj = new ConnectTask.a();
        private Integer aBk;
        private String aoI;

        public final c Cq() {
            if (this.aBg == null || this.aoI == null || this.aBd == null || this.aBk == null) {
                throw new IllegalArgumentException(com.kwad.framework.filedownloader.f.f.c("%s %s %B", this.aBg, this.aoI, this.aBd));
            }
            ConnectTask BY = this.aBj.BY();
            return new c(BY.aAj, this.aBk.intValue(), BY, this.aBg, this.aBd.booleanValue(), this.aoI, (byte) 0);
        }

        public final a a(f fVar) {
            this.aBg = fVar;
            return this;
        }

        public final a b(com.kwad.framework.filedownloader.download.a aVar) {
            this.aBj.a(aVar);
            return this;
        }

        public final a bZ(String str) {
            this.aBj.bW(str);
            return this;
        }

        public final a bv(boolean z) {
            this.aBd = Boolean.valueOf(z);
            return this;
        }

        public final a c(com.kwad.framework.filedownloader.d.b bVar) {
            this.aBj.a(bVar);
            return this;
        }

        public final a cB(int i) {
            this.aBj.cA(i);
            return this;
        }

        public final a ca(String str) {
            this.aBj.bX(str);
            return this;
        }

        public final a cb(String str) {
            this.aoI = str;
            return this;
        }

        public final a i(Integer num) {
            this.aBk = num;
            return this;
        }
    }

    public /* synthetic */ c(int i, int i2, ConnectTask connectTask, f fVar, boolean z, String str, byte b) {
        this(i, i2, connectTask, fVar, z, str);
    }

    public final void Bv() {
        pause();
    }

    public final void pause() {
        this.nl = true;
        e eVar = this.aBh;
        if (eVar != null) {
            eVar.pause();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0126 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.framework.filedownloader.download.c.run():void");
    }

    private c(int i, int i2, ConnectTask connectTask, f fVar, boolean z, String str) {
        this.aAj = i;
        this.aBi = i2;
        this.nl = false;
        this.aBg = fVar;
        this.aoI = str;
        this.aBf = connectTask;
        this.aAG = z;
    }
}
