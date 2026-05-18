package com.kwad.framework.filedownloader.download;

import com.kuaishou.weapon.p0.g;
import com.kwad.framework.filedownloader.download.c;
import com.kwad.framework.filedownloader.download.e;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.framework.filedownloader.exception.FileDownloadHttpException;
import com.kwad.framework.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.kwad.framework.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.kwad.framework.filedownloader.y;
import com.kwad.sdk.crash.utils.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class DownloadLaunchRunnable implements f, Runnable {
    private static final ThreadPoolExecutor aAO = com.kwad.framework.filedownloader.f.b.ch("ConnectionBlock");
    private final d aAB;
    private final int aAC;
    private final com.kwad.framework.filedownloader.d.c aAD;
    private final com.kwad.framework.filedownloader.d.b aAE;
    private final boolean aAF;
    private final boolean aAG;
    private final y aAH;
    private boolean aAI;
    int aAJ;
    private final boolean aAK;
    private final ArrayList<c> aAL;
    private e aAM;
    private boolean aAN;
    private boolean aAP;
    private boolean aAQ;
    private boolean aAR;
    private final AtomicBoolean aAS;
    private volatile boolean aAT;
    private volatile Exception aAU;
    private String aAV;
    private long aAW;
    private long aAX;
    private long aAY;
    private long aAZ;
    private final com.kwad.framework.filedownloader.b.a aAy;
    private volatile boolean nl;

    public class DiscardSafely extends Throwable {
        private static final long serialVersionUID = 4243896780616180062L;

        public DiscardSafely() {
        }
    }

    public class RetryDirectly extends Throwable {
        private static final long serialVersionUID = -4127585119566978768L;

        public RetryDirectly() {
        }
    }

    public static class a {
        private com.kwad.framework.filedownloader.d.c aAD;
        private y aAH;
        private com.kwad.framework.filedownloader.d.b aAk;
        private Integer aBa;
        private Integer aBb;
        private Boolean aBc;
        private Boolean aBd;
        private Integer aBe;

        public final DownloadLaunchRunnable Cp() {
            if (this.aAD == null || this.aAH == null || this.aBa == null || this.aBb == null || this.aBc == null || this.aBd == null || this.aBe == null) {
                throw new IllegalArgumentException();
            }
            return new DownloadLaunchRunnable(this.aAD, this.aAk, this.aAH, this.aBa.intValue(), this.aBb.intValue(), this.aBc.booleanValue(), this.aBd.booleanValue(), this.aBe.intValue(), (byte) 0);
        }

        public final a a(y yVar) {
            this.aAH = yVar;
            return this;
        }

        public final a b(com.kwad.framework.filedownloader.d.b bVar) {
            this.aAk = bVar;
            return this;
        }

        public final a e(com.kwad.framework.filedownloader.d.c cVar) {
            this.aAD = cVar;
            return this;
        }

        public final a f(Integer num) {
            this.aBa = num;
            return this;
        }

        public final a g(Integer num) {
            this.aBb = num;
            return this;
        }

        public final a h(Integer num) {
            this.aBe = num;
            return this;
        }

        public final a a(Boolean bool) {
            this.aBc = bool;
            return this;
        }

        public final a b(Boolean bool) {
            this.aBd = bool;
            return this;
        }
    }

    public /* synthetic */ DownloadLaunchRunnable(com.kwad.framework.filedownloader.d.c cVar, com.kwad.framework.filedownloader.d.b bVar, y yVar, int i, int i2, boolean z, boolean z2, int i3, byte b) {
        this(cVar, bVar, yVar, i, i2, z, z2, i3);
    }

    private boolean Ck() {
        return (!this.aAP || this.aAD.CZ() > 1) && this.aAQ && this.aAK && !this.aAR;
    }

    private void Cm() {
        if (this.aAG && !com.kwad.framework.filedownloader.f.f.co(g.b)) {
            throw new FileDownloadGiveUpRetryException(com.kwad.framework.filedownloader.f.f.c("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.aAD.getId()), g.b));
        }
        if (this.aAG && com.kwad.framework.filedownloader.f.f.DD()) {
            throw new FileDownloadNetworkPolicyException();
        }
    }

    private void Cn() {
        int id = this.aAD.getId();
        if (this.aAD.AA()) {
            String targetFilePath = this.aAD.getTargetFilePath();
            int C = com.kwad.framework.filedownloader.f.f.C(this.aAD.getUrl(), targetFilePath);
            if (com.kwad.framework.filedownloader.f.c.a(id, targetFilePath, this.aAF, false)) {
                this.aAy.cv(id);
                this.aAy.cu(id);
                throw new DiscardSafely();
            }
            com.kwad.framework.filedownloader.d.c cs = this.aAy.cs(C);
            if (cs != null) {
                if (com.kwad.framework.filedownloader.f.c.a(id, cs, this.aAH, false)) {
                    this.aAy.cv(id);
                    this.aAy.cu(id);
                    throw new DiscardSafely();
                }
                List<com.kwad.framework.filedownloader.d.a> ct = this.aAy.ct(C);
                this.aAy.cv(C);
                this.aAy.cu(C);
                com.kwad.framework.filedownloader.f.f.cs(this.aAD.getTargetFilePath());
                if (com.kwad.framework.filedownloader.f.f.b(C, cs)) {
                    this.aAD.ac(cs.CW());
                    this.aAD.ae(cs.getTotal());
                    this.aAD.ce(cs.CX());
                    this.aAD.cL(cs.CZ());
                    this.aAy.b(this.aAD);
                    if (ct != null) {
                        for (com.kwad.framework.filedownloader.d.a aVar : ct) {
                            aVar.setId(id);
                            this.aAy.a(aVar);
                        }
                    }
                    throw new RetryDirectly();
                }
            }
            if (com.kwad.framework.filedownloader.f.c.a(id, this.aAD.CW(), this.aAD.Co(), targetFilePath, this.aAH)) {
                this.aAy.cv(id);
                this.aAy.cu(id);
                throw new DiscardSafely();
            }
        }
    }

    private void a(Map<String, List<String>> map, ConnectTask connectTask, com.kwad.framework.filedownloader.a.b bVar) {
        int id = this.aAD.getId();
        int responseCode = bVar.getResponseCode();
        this.aAQ = responseCode == 206 || responseCode == 1;
        boolean z = responseCode == 200 || responseCode == 201 || responseCode == 0;
        String CX = this.aAD.CX();
        String a2 = com.kwad.framework.filedownloader.f.f.a(id, bVar);
        if (responseCode != 412 && ((CX == null || CX.equals(a2) || !(z || this.aAQ)) && (!(responseCode == 201 && connectTask.BV()) && (responseCode != 416 || this.aAD.CW() <= 0)))) {
            this.aAV = connectTask.BW();
            if (!this.aAQ && !z) {
                throw new FileDownloadHttpException(responseCode, map, bVar.BO());
            }
            long b = com.kwad.framework.filedownloader.f.f.b(id, bVar);
            String a3 = this.aAD.AA() ? com.kwad.framework.filedownloader.f.f.a(bVar, this.aAD.getUrl()) : null;
            boolean z2 = b == -1;
            this.aAR = z2;
            this.aAB.a(this.aAP && this.aAQ, !z2 ? this.aAD.CW() + b : b, a2, a3);
            return;
        }
        if (this.aAP) {
            com.kwad.framework.filedownloader.f.d.d(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response requestHttpCode is %d", Integer.valueOf(id), CX, a2, Integer.valueOf(responseCode));
        }
        this.aAy.cu(this.aAD.getId());
        com.kwad.framework.filedownloader.f.f.D(this.aAD.getTargetFilePath(), this.aAD.Co());
        this.aAP = false;
        if (CX != null && CX.equals(a2)) {
            com.kwad.framework.filedownloader.f.d.d(this, "the old etag[%s] is the same to the new etag[%s], but the response status requestHttpCode is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", CX, a2, Integer.valueOf(responseCode), Integer.valueOf(id));
            a2 = null;
        }
        this.aAD.ac(0L);
        this.aAD.ae(0L);
        this.aAD.ce(a2);
        this.aAD.Da();
        this.aAy.a(id, this.aAD.CX(), this.aAD.CW(), this.aAD.getTotal(), this.aAD.CZ());
        throw new RetryDirectly();
    }

    private void b(List<com.kwad.framework.filedownloader.d.a> list, long j) {
        int id = this.aAD.getId();
        String CX = this.aAD.CX();
        String str = this.aAV;
        if (str == null) {
            str = this.aAD.getUrl();
        }
        String Co = this.aAD.Co();
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(id), Long.valueOf(j));
        }
        boolean z = this.aAP;
        long j2 = 0;
        for (com.kwad.framework.filedownloader.d.a aVar : list) {
            long CS = aVar.CT() == 0 ? j - aVar.CS() : (aVar.CT() - aVar.CS()) + 1;
            j2 += aVar.CS() - aVar.getStartOffset();
            if (CS != 0) {
                c Cq = new c.a().cB(id).i(Integer.valueOf(aVar.getIndex())).a(this).bZ(str).ca(z ? CX : null).c(this.aAE).bv(this.aAG).b(new com.kwad.framework.filedownloader.download.a(aVar.getStartOffset(), aVar.CS(), aVar.CT(), CS)).cb(Co).Cq();
                if (com.kwad.framework.filedownloader.f.d.aCM) {
                    com.kwad.framework.filedownloader.f.d.c(this, "enable multiple connection: %s", aVar);
                }
                this.aAL.add(Cq);
            } else if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(aVar.getId()), Integer.valueOf(aVar.getIndex()));
            }
        }
        if (j2 != this.aAD.CW()) {
            com.kwad.framework.filedownloader.f.d.d(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.aAD.CW()), Long.valueOf(j2));
            this.aAD.ac(j2);
        }
        ArrayList arrayList = new ArrayList(this.aAL.size());
        Iterator<c> it = this.aAL.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (this.nl) {
                next.pause();
            } else {
                arrayList.add(Executors.callable(next));
            }
        }
        if (this.nl) {
            this.aAD.d((byte) -2);
            return;
        }
        List<Future> invokeAll = aAO.invokeAll(arrayList);
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            for (Future future : invokeAll) {
                com.kwad.framework.filedownloader.f.d.c(this, "finish sub-task for [%d] %B %B", Integer.valueOf(id), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
            }
        }
    }

    private void d(long j, int i) {
        long j2 = j / i;
        int id = this.aAD.getId();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j3 = 0;
        while (i2 < i) {
            long j4 = i2 == i + (-1) ? 0L : (j3 + j2) - 1;
            com.kwad.framework.filedownloader.d.a aVar = new com.kwad.framework.filedownloader.d.a();
            aVar.setId(id);
            aVar.setIndex(i2);
            aVar.setStartOffset(j3);
            aVar.aa(j3);
            aVar.ab(j4);
            arrayList.add(aVar);
            this.aAy.a(aVar);
            j3 += j2;
            i2++;
        }
        this.aAD.cL(i);
        this.aAy.w(id, i);
        b(arrayList, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.kwad.framework.filedownloader.download.a x(java.util.List<com.kwad.framework.filedownloader.d.a> r21) {
        /*
            r20 = this;
            r0 = r20
            com.kwad.framework.filedownloader.d.c r1 = r0.aAD
            int r1 = r1.CZ()
            com.kwad.framework.filedownloader.d.c r2 = r0.aAD
            java.lang.String r2 = r2.Co()
            com.kwad.framework.filedownloader.d.c r3 = r0.aAD
            java.lang.String r3 = r3.getTargetFilePath()
            r4 = 0
            r5 = 1
            if (r1 <= r5) goto L1a
            r6 = r5
            goto L1b
        L1a:
            r6 = r4
        L1b:
            r7 = 0
            if (r6 == 0) goto L23
            boolean r9 = r0.aAK
            if (r9 == 0) goto L54
        L23:
            com.kwad.framework.filedownloader.d.c r9 = r0.aAD
            int r9 = r9.getId()
            com.kwad.framework.filedownloader.d.c r10 = r0.aAD
            boolean r9 = com.kwad.framework.filedownloader.f.f.b(r9, r10)
            if (r9 == 0) goto L54
            boolean r9 = r0.aAK
            if (r9 != 0) goto L40
            java.io.File r1 = new java.io.File
            r1.<init>(r2)
            long r9 = r1.length()
        L3e:
            r14 = r9
            goto L55
        L40:
            if (r6 == 0) goto L4d
            int r6 = r21.size()
            if (r1 != r6) goto L54
            long r9 = com.kwad.framework.filedownloader.d.a.y(r21)
            goto L3e
        L4d:
            com.kwad.framework.filedownloader.d.c r1 = r0.aAD
            long r9 = r1.CW()
            goto L3e
        L54:
            r14 = r7
        L55:
            com.kwad.framework.filedownloader.d.c r1 = r0.aAD
            r1.ac(r14)
            int r1 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r1 <= 0) goto L5f
            r4 = r5
        L5f:
            r0.aAP = r4
            if (r4 != 0) goto L71
            com.kwad.framework.filedownloader.b.a r1 = r0.aAy
            com.kwad.framework.filedownloader.d.c r4 = r0.aAD
            int r4 = r4.getId()
            r1.cu(r4)
            com.kwad.framework.filedownloader.f.f.D(r3, r2)
        L71:
            com.kwad.framework.filedownloader.download.a r1 = new com.kwad.framework.filedownloader.download.a
            com.kwad.framework.filedownloader.d.c r2 = r0.aAD
            long r2 = r2.getTotal()
            long r18 = r2 - r14
            r12 = 0
            r16 = 0
            r11 = r1
            r11.<init>(r12, r14, r16, r18)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.framework.filedownloader.download.DownloadLaunchRunnable.x(java.util.List):com.kwad.framework.filedownloader.download.a");
    }

    public final void Cj() {
        if (this.aAD.CZ() > 1) {
            List<com.kwad.framework.filedownloader.d.a> ct = this.aAy.ct(this.aAD.getId());
            if (this.aAD.CZ() == ct.size()) {
                this.aAD.ac(com.kwad.framework.filedownloader.d.a.y(ct));
            } else {
                this.aAD.ac(0L);
                this.aAy.cu(this.aAD.getId());
            }
        }
        this.aAB.Cs();
    }

    @Override // com.kwad.framework.filedownloader.download.f
    public final void Cl() {
        this.aAy.b(this.aAD.getId(), this.aAD.CW());
    }

    public final String Co() {
        return this.aAD.Co();
    }

    public final int getId() {
        return this.aAD.getId();
    }

    public final boolean isAlive() {
        return this.aAS.get() || this.aAB.isAlive();
    }

    @Override // com.kwad.framework.filedownloader.download.f
    public final void onProgress(long j) {
        if (this.nl) {
            return;
        }
        this.aAB.onProgress(j);
    }

    public final void pause() {
        this.nl = true;
        e eVar = this.aAM;
        if (eVar != null) {
            eVar.pause();
        }
        Iterator it = ((ArrayList) this.aAL.clone()).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                cVar.pause();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0181, code lost:
    
        r17 = r14;
        r10 = com.kwad.framework.filedownloader.download.b.BZ().a(r19.aAD.getId(), r19.aAD.getUrl(), r19.aAD.getPath(), r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a1, code lost:
    
        r17 = r14;
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x009d, code lost:
    
        if (com.kwad.framework.filedownloader.f.d.aCM == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x009f, code lost:
    
        com.kwad.framework.filedownloader.f.d.c(r19, "High concurrent cause, start runnable but already paused %d", java.lang.Integer.valueOf(r19.aAD.getId()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x00b0, code lost:
    
        r19.aAB.Cr();
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x00b7, code lost:
    
        if (r19.nl == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x00bc, code lost:
    
        if (r19.aAT == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x00bf, code lost:
    
        r19.aAB.Cw();
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x00c5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x00c6, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x011e, code lost:
    
        if (r19.nl == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0120, code lost:
    
        r19.aAD.d((byte) -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0125, code lost:
    
        if (r9 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0127, code lost:
    
        r9.BP();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x012a, code lost:
    
        r19.aAB.Cr();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0131, code lost:
    
        if (r19.nl == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0137, code lost:
    
        if (r19.aAT == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x013b, code lost:
    
        r19.aAB.Cw();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0142, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0143, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x015c, code lost:
    
        Cn();
        r14 = r19.aAD.getTotal();
        a(r14, r19.aAD.Co());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0172, code lost:
    
        if (Ck() == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0176, code lost:
    
        if (r19.aAP == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0178, code lost:
    
        r10 = r19.aAD.CZ();
        r17 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01a4, code lost:
    
        if (r10 <= 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01a8, code lost:
    
        if (r19.nl == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01aa, code lost:
    
        r19.aAD.d((byte) -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01af, code lost:
    
        if (r9 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01b1, code lost:
    
        r9.BP();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01b4, code lost:
    
        r19.aAB.Cr();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01bb, code lost:
    
        if (r19.nl == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01c1, code lost:
    
        if (r19.aAT == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01c5, code lost:
    
        r19.aAB.Cw();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01cc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01cd, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01d0, code lost:
    
        if (r10 != 1) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01d2, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01d5, code lost:
    
        r19.aAN = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d7, code lost:
    
        if (r11 == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01d9, code lost:
    
        a(r8.BX(), r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x020f, code lost:
    
        if (r9 == null) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0211, code lost:
    
        r9.BP();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01e1, code lost:
    
        if (r9 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e3, code lost:
    
        r9.BP();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01e8, code lost:
    
        r19.aAB.Cu();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ef, code lost:
    
        if (r19.aAP == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01f1, code lost:
    
        a(r10, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x020e, code lost:
    
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0209, code lost:
    
        d(r17, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e7, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d4, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0224, code lost:
    
        throw new java.lang.IllegalAccessException(com.kwad.framework.filedownloader.f.f.c("invalid connection count %d, the connection count must be larger than 0", r9));
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025d A[Catch: all -> 0x01f5, TryCatch #10 {all -> 0x01f5, blocks: (B:37:0x00cd, B:91:0x01e8, B:93:0x01f1, B:95:0x0209, B:125:0x0257, B:127:0x025d, B:133:0x0265, B:115:0x0229), top: B:124:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0270 A[Catch: all -> 0x0032, TryCatch #7 {all -> 0x0032, blocks: (B:3:0x0005, B:6:0x0014, B:8:0x001c, B:10:0x0020, B:26:0x0036, B:27:0x008e, B:29:0x0092, B:31:0x0097, B:168:0x009b, B:170:0x009f, B:33:0x00c8, B:43:0x0127, B:63:0x01b1, B:79:0x0211, B:139:0x0270, B:140:0x0273, B:118:0x0231, B:135:0x026a, B:104:0x0238), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[Catch: all -> 0x0032, SYNTHETIC, TRY_LEAVE, TryCatch #7 {all -> 0x0032, blocks: (B:3:0x0005, B:6:0x0014, B:8:0x001c, B:10:0x0020, B:26:0x0036, B:27:0x008e, B:29:0x0092, B:31:0x0097, B:168:0x009b, B:170:0x009f, B:33:0x00c8, B:43:0x0127, B:63:0x01b1, B:79:0x0211, B:139:0x0270, B:140:0x0273, B:118:0x0231, B:135:0x026a, B:104:0x0238), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x027f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.framework.filedownloader.download.DownloadLaunchRunnable.run():void");
    }

    private DownloadLaunchRunnable(com.kwad.framework.filedownloader.d.c cVar, com.kwad.framework.filedownloader.d.b bVar, y yVar, int i, int i2, boolean z, boolean z2, int i3) {
        this.aAC = 5;
        this.aAL = new ArrayList<>(5);
        this.aAW = 0L;
        this.aAX = 0L;
        this.aAY = 0L;
        this.aAZ = 0L;
        this.aAS = new AtomicBoolean(true);
        this.nl = false;
        this.aAI = false;
        this.aAD = cVar;
        this.aAE = bVar;
        this.aAF = z;
        this.aAG = z2;
        this.aAy = b.BZ().Cb();
        this.aAK = b.BZ().Cd();
        this.aAH = yVar;
        this.aAJ = i3;
        this.aAB = new d(cVar, i3, i, i2);
    }

    private void a(com.kwad.framework.filedownloader.download.a aVar, com.kwad.framework.filedownloader.a.b bVar) {
        if (!this.aAQ) {
            this.aAD.ac(0L);
            aVar = new com.kwad.framework.filedownloader.download.a(0L, 0L, aVar.aAt, aVar.contentLength);
        }
        e.a aVar2 = new e.a();
        aVar2.b(this).cE(this.aAD.getId()).cD(-1).bx(this.aAG).d(bVar).c(aVar).cc(this.aAD.Co());
        this.aAD.cL(1);
        this.aAy.w(this.aAD.getId(), 1);
        this.aAM = aVar2.CD();
        if (this.nl) {
            this.aAD.d((byte) -2);
            this.aAM.pause();
        } else {
            this.aAM.run();
        }
    }

    @Override // com.kwad.framework.filedownloader.download.f
    public final void b(Exception exc) {
        this.aAT = true;
        this.aAU = exc;
        if (this.nl) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.aAD.getId()));
            }
        } else {
            Iterator it = ((ArrayList) this.aAL.clone()).iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (cVar != null) {
                    cVar.Bv();
                }
            }
        }
    }

    private void a(int i, List<com.kwad.framework.filedownloader.d.a> list) {
        if (i > 1 && list.size() == i) {
            b(list, this.aAD.getTotal());
            return;
        }
        throw new IllegalArgumentException();
    }

    private void a(long j, String str) {
        com.kwad.framework.filedownloader.e.a aVar = null;
        if (j != -1) {
            try {
                aVar = com.kwad.framework.filedownloader.f.f.cq(this.aAD.Co());
                long length = new File(str).length();
                long j2 = j - length;
                long availableBytes = h.getAvailableBytes(str);
                if (availableBytes >= j2) {
                    if (!com.kwad.framework.filedownloader.f.e.Dy().aCS) {
                        aVar.setLength(j);
                    }
                } else {
                    throw new FileDownloadOutOfSpaceException(availableBytes, j2, length);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    aVar.close();
                }
                throw th;
            }
        }
        if (aVar != null) {
            aVar.close();
        }
    }

    @Override // com.kwad.framework.filedownloader.download.f
    public final void a(c cVar, long j, long j2) {
        if (this.nl) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.aAD.getId()));
                return;
            }
            return;
        }
        int i = cVar == null ? -1 : cVar.aBi;
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.aAD.getTotal()));
        }
        if (!this.aAN) {
            synchronized (this.aAL) {
                this.aAL.remove(cVar);
            }
        } else {
            if (j == 0 || j2 == this.aAD.getTotal()) {
                return;
            }
            com.kwad.framework.filedownloader.f.d.a(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.aAD.getTotal()), Integer.valueOf(this.aAD.getId()));
        }
    }

    @Override // com.kwad.framework.filedownloader.download.f
    public final boolean a(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int code = ((FileDownloadHttpException) exc).getCode();
            if (this.aAN && code == 416 && !this.aAI) {
                com.kwad.framework.filedownloader.f.f.D(this.aAD.getTargetFilePath(), this.aAD.Co());
                this.aAI = true;
                return true;
            }
        }
        return this.aAJ > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    @Override // com.kwad.framework.filedownloader.download.f
    public final void a(Exception exc, long j) {
        if (this.nl) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.aAD.getId()));
            }
        } else {
            int i = this.aAJ;
            int i2 = i - 1;
            this.aAJ = i2;
            if (i < 0) {
                com.kwad.framework.filedownloader.f.d.a(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(i2), Integer.valueOf(this.aAD.getId()));
            }
            this.aAB.a(exc, this.aAJ, j);
        }
    }
}
