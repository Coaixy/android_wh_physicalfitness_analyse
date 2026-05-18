package com.byazt.zrc;

import com.byazt.bk.lg;
import com.byazt.juy.m;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;

@com.byazt.od.st(st = {0, 1, 52, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Runnable {
    public static final String st = "ix";
    public lg dm;
    public final DownloadTask eb;
    public com.byazt.yon.ix ix;
    public com.byazt.juy.eb k;
    public com.byazt.yon.ix l;
    public m lg;
    public volatile boolean m;
    public final re mi;
    public DownloadInfo re;
    public boolean sl;
    public volatile boolean v;

    public ix(com.byazt.yon.ix ixVar, DownloadTask downloadTask, re reVar) {
        this.sl = false;
        this.l = ixVar;
        this.eb = downloadTask;
        if (downloadTask != null) {
            this.re = downloadTask.getDownloadInfo();
        }
        this.mi = reVar;
        this.lg = com.byazt.juy.l.c();
        this.l.st(this);
    }

    private boolean eb() {
        return this.m || this.v;
    }

    private void k() {
        lg lgVar = this.dm;
        if (lgVar != null) {
            lgVar.k();
            this.dm = null;
        }
    }

    private String l() {
        return this.re.getConnectionUrl();
    }

    public void ix() {
        this.v = true;
        com.byazt.juy.eb ebVar = this.k;
        if (ebVar != null) {
            ebVar.l();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0017, code lost:
    
        r3.ix.st(false);
     */
    @Override // java.lang.Runnable
    @android.annotation.SuppressLint({"DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r3 = this;
            r0 = 10
            android.os.Process.setThreadPriority(r0)
            com.byazt.yon.ix r0 = r3.l
            r3.ix = r0
        L9:
            r0 = 0
            com.byazt.yon.ix r1 = r3.ix     // Catch: java.lang.Throwable -> L1d
            r1.st(r3)     // Catch: java.lang.Throwable -> L1d
            com.byazt.yon.ix r1 = r3.ix     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r3.st(r1)     // Catch: java.lang.Throwable -> L1d
            if (r1 != 0) goto L1f
            com.byazt.yon.ix r1 = r3.ix     // Catch: java.lang.Throwable -> L1d
            r1.st(r0)     // Catch: java.lang.Throwable -> L1d
            goto L4d
        L1d:
            r1 = move-exception
            goto L5d
        L1f:
            com.byazt.yon.ix r1 = r3.ix     // Catch: java.lang.Throwable -> L1d
            r1.st(r0)     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r3.eb()     // Catch: java.lang.Throwable -> L1d
            if (r1 != 0) goto L4d
            com.byazt.zrc.re r1 = r3.mi     // Catch: java.lang.Throwable -> L1d
            com.byazt.yon.ix r2 = r3.ix     // Catch: java.lang.Throwable -> L1d
            int r2 = r2.q()     // Catch: java.lang.Throwable -> L1d
            com.byazt.yon.ix r1 = r1.st(r2)     // Catch: java.lang.Throwable -> L1d
            r3.ix = r1     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r3.eb()     // Catch: java.lang.Throwable -> L1d
            if (r1 != 0) goto L4d
            com.byazt.yon.ix r1 = r3.ix     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L4d
            r1 = 50
            java.lang.Thread.sleep(r1)     // Catch: java.lang.Throwable -> L48
            goto L9
        L48:
            r1 = move-exception
            com.byazt.hd.ax.st(r1)     // Catch: java.lang.Throwable -> L1d
            goto L9
        L4d:
            com.byazt.yon.ix r1 = r3.ix
            if (r1 == 0) goto L54
            r1.st(r0)
        L54:
            r3.k()
            com.byazt.zrc.re r0 = r3.mi
            r0.st(r3)
            return
        L5d:
            com.byazt.yon.ix r2 = r3.ix
            if (r2 == 0) goto L64
            r2.st(r0)
        L64:
            r3.k()
            com.byazt.zrc.re r0 = r3.mi
            r0.st(r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zrc.ix.run():void");
    }

    public void st(long j, long j2) {
        com.byazt.juy.eb ebVar = this.k;
        if (ebVar == null) {
            return;
        }
        ebVar.st(j, j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0235, code lost:
    
        if (r2 < 0) goto L165;
     */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01a6 A[Catch: all -> 0x0178, BaseException -> 0x017a, TRY_LEAVE, TryCatch #8 {all -> 0x0178, blocks: (B:55:0x014d, B:57:0x0154, B:61:0x0160, B:62:0x0166, B:64:0x017d, B:166:0x018b, B:167:0x0199, B:179:0x01a2, B:181:0x01a6, B:192:0x01bb, B:193:0x01be), top: B:54:0x014d }] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[Catch: all -> 0x0178, BaseException -> 0x017a, SYNTHETIC, TRY_LEAVE, TryCatch #8 {all -> 0x0178, blocks: (B:55:0x014d, B:57:0x0154, B:61:0x0160, B:62:0x0166, B:64:0x017d, B:166:0x018b, B:167:0x0199, B:179:0x01a2, B:181:0x01a6, B:192:0x01bb, B:193:0x01be), top: B:54:0x014d }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010a A[Catch: all -> 0x00d8, BaseException -> 0x00dc, TRY_ENTER, TryCatch #14 {BaseException -> 0x00dc, all -> 0x00d8, blocks: (B:23:0x004f, B:25:0x0059, B:28:0x0064, B:34:0x00bb, B:36:0x00bf, B:45:0x00d4, B:46:0x0100, B:48:0x010a, B:50:0x010e, B:52:0x013e, B:163:0x0137, B:159:0x013d, B:199:0x00e6, B:201:0x00ea), top: B:22:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0257 A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:72:0x01dc, B:74:0x01e6, B:127:0x01ec, B:76:0x01f5, B:78:0x01fd, B:108:0x0203, B:81:0x020e, B:83:0x0212, B:85:0x021a, B:87:0x022b, B:89:0x0251, B:91:0x0257, B:92:0x0264, B:94:0x026c, B:99:0x025e, B:101:0x023a, B:103:0x0246, B:112:0x0277, B:114:0x027f, B:116:0x0287, B:118:0x028f, B:120:0x0297, B:123:0x02a0, B:137:0x01bf, B:142:0x01c9, B:147:0x01d3), top: B:71:0x01dc, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x026c A[Catch: all -> 0x01cf, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01cf, blocks: (B:72:0x01dc, B:74:0x01e6, B:127:0x01ec, B:76:0x01f5, B:78:0x01fd, B:108:0x0203, B:81:0x020e, B:83:0x0212, B:85:0x021a, B:87:0x022b, B:89:0x0251, B:91:0x0257, B:92:0x0264, B:94:0x026c, B:99:0x025e, B:101:0x023a, B:103:0x0246, B:112:0x0277, B:114:0x027f, B:116:0x0287, B:118:0x028f, B:120:0x0297, B:123:0x02a0, B:137:0x01bf, B:142:0x01c9, B:147:0x01d3), top: B:71:0x01dc, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x025e A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:72:0x01dc, B:74:0x01e6, B:127:0x01ec, B:76:0x01f5, B:78:0x01fd, B:108:0x0203, B:81:0x020e, B:83:0x0212, B:85:0x021a, B:87:0x022b, B:89:0x0251, B:91:0x0257, B:92:0x0264, B:94:0x026c, B:99:0x025e, B:101:0x023a, B:103:0x0246, B:112:0x0277, B:114:0x027f, B:116:0x0287, B:118:0x028f, B:120:0x0297, B:123:0x02a0, B:137:0x01bf, B:142:0x01c9, B:147:0x01d3), top: B:71:0x01dc, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean st(com.byazt.yon.ix r31) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zrc.ix.st(com.byazt.yon.ix):boolean");
    }

    public ix(com.byazt.yon.ix ixVar, DownloadTask downloadTask, lg lgVar, re reVar) {
        this(ixVar, downloadTask, reVar);
        this.dm = lgVar;
    }

    private void st(com.byazt.yon.ix ixVar, long j) {
        com.byazt.yon.ix eb = ixVar.k() ? ixVar.eb() : ixVar;
        if (eb != null) {
            if (eb.dm()) {
                this.lg.st(eb.v(), eb.ix(), j);
            }
            eb.ix(j);
            this.lg.st(eb.v(), eb.q(), eb.ix(), j);
            return;
        }
        if (ixVar.k()) {
            this.lg.st(ixVar.v(), ixVar.q(), j);
        }
    }

    public void st() {
        this.m = true;
        com.byazt.juy.eb ebVar = this.k;
        if (ebVar != null) {
            ebVar.ix();
        }
    }
}
