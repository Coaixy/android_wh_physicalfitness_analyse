package com.byazt.kwm;

import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1858, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public final long ax;
    public BaseException dm;
    public final boolean e;
    public final com.byazt.ytr.st eb;
    public final long ek;
    public long iy;
    public final DownloadInfo l;
    public final l mi;
    public final com.byazt.zrc.re re;
    public final boolean t;
    public final List<sl> st = new LinkedList();
    public final List<sl> ix = new ArrayList();
    public volatile boolean lg = false;
    public volatile boolean m = false;
    public volatile boolean v = false;
    public volatile long f = 0;
    public volatile long q = 0;
    public final com.byazt.juy.m k = com.byazt.juy.l.c();
    public final com.byazt.yah.st sl = com.byazt.yah.st.st();

    public mi(DownloadInfo downloadInfo, com.byazt.zrc.re reVar, l lVar) {
        this.l = downloadInfo;
        this.re = reVar;
        this.mi = lVar;
        com.byazt.ytr.st st = com.byazt.ytr.st.st(downloadInfo.getId());
        this.eb = st;
        boolean z = st.st("sync_strategy", 0) == 1;
        this.t = z;
        if (z) {
            long st2 = st.st("sync_interval_ms_fg", 5000);
            long st3 = st.st("sync_interval_ms_bg", 1000);
            this.ax = Math.max(st2, 500L);
            this.ek = Math.max(st3, 500L);
        } else {
            this.ax = 0L;
            this.ek = 0L;
        }
        this.e = st.ix("monitor_rw") == 1;
    }

    private void ix(List<sl> list) throws IOException {
        Iterator<sl> it = list.iterator();
        while (it.hasNext()) {
            it.next().l();
        }
    }

    private void l() throws IOException {
        boolean z;
        boolean z2 = this.e;
        long nanoTime = z2 ? System.nanoTime() : 0L;
        DownloadInfo downloadInfo = this.l;
        com.byazt.juy.m mVar = this.k;
        List<sl> list = this.st;
        List<sl> list2 = this.ix;
        Map<Long, lg> sl = mVar.sl(downloadInfo.getId());
        if (sl == null) {
            sl = new HashMap<>(4);
        }
        synchronized (this) {
            try {
                st(list);
                try {
                    ix(list);
                    z = true;
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                    z = false;
                }
                st(list, sl);
                if (list2.size() > 0) {
                    l(list2);
                    list.removeAll(list2);
                    list2.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            downloadInfo.updateRealDownloadTime(true);
            mVar.st(downloadInfo.getId(), sl);
            mVar.st(downloadInfo);
            this.f = downloadInfo.getCurBytes();
        }
        if (z2) {
            this.iy += System.nanoTime() - nanoTime;
        }
    }

    private boolean st(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    public void st(sl slVar) {
        synchronized (this) {
            this.st.add(slVar);
        }
    }

    public void ix() {
        this.m = true;
        this.lg = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0175, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0176, code lost:
    
        r15 = r22;
        r17 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x017a, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x016e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x016f, code lost:
    
        r15 = r22;
        r17 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0173, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0241, code lost:
    
        r3.ix(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x00bf, code lost:
    
        if (r2 <= 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x00c2, code lost:
    
        r3.ix(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x014e, code lost:
    
        st(r10, r3.ix(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0153, code lost:
    
        if (com.byazt.bk.ix.st != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0159, code lost:
    
        if (r4.isOnlyWifi() != false) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x015f, code lost:
    
        if (r4.isDownloadFromReserveWifi() == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0165, code lost:
    
        if (r4.isPauseReserveOnWifi() != false) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016d, code lost:
    
        throw new com.byazt.leu.eb();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0189, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0188, code lost:
    
        throw new com.byazt.leu.l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x017d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x017e, code lost:
    
        r10 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0180, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x036c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c0 A[Catch: all -> 0x01b0, TryCatch #12 {all -> 0x01b0, blocks: (B:171:0x019c, B:173:0x01a0, B:176:0x01a6, B:178:0x01ac, B:179:0x01b4, B:181:0x01c3, B:225:0x023b, B:226:0x023d, B:116:0x02b6, B:118:0x02c0, B:120:0x02c4, B:163:0x033a, B:165:0x0340, B:166:0x0343, B:167:0x0354), top: B:6:0x0024, inners: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0340 A[Catch: all -> 0x01b0, TryCatch #12 {all -> 0x01b0, blocks: (B:171:0x019c, B:173:0x01a0, B:176:0x01a6, B:178:0x01ac, B:179:0x01b4, B:181:0x01c3, B:225:0x023b, B:226:0x023d, B:116:0x02b6, B:118:0x02c0, B:120:0x02c4, B:163:0x033a, B:165:0x0340, B:166:0x0343, B:167:0x0354), top: B:6:0x0024, inners: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01a0 A[Catch: all -> 0x01b0, TryCatch #12 {all -> 0x01b0, blocks: (B:171:0x019c, B:173:0x01a0, B:176:0x01a6, B:178:0x01ac, B:179:0x01b4, B:181:0x01c3, B:225:0x023b, B:226:0x023d, B:116:0x02b6, B:118:0x02c0, B:120:0x02c4, B:163:0x033a, B:165:0x0340, B:166:0x0343, B:167:0x0354), top: B:6:0x0024, inners: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01ac A[Catch: all -> 0x01b0, TryCatch #12 {all -> 0x01b0, blocks: (B:171:0x019c, B:173:0x01a0, B:176:0x01a6, B:178:0x01ac, B:179:0x01b4, B:181:0x01c3, B:225:0x023b, B:226:0x023d, B:116:0x02b6, B:118:0x02c0, B:120:0x02c4, B:163:0x033a, B:165:0x0340, B:166:0x0343, B:167:0x0354), top: B:6:0x0024, inners: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0260 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0385 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(com.byazt.kwm.k r27) throws com.byazt.leu.BaseException {
        /*
            Method dump skipped, instructions count: 982
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.kwm.mi.st(com.byazt.kwm.k):void");
    }

    private void l(List<sl> list) {
        Iterator<sl> it = list.iterator();
        while (it.hasNext()) {
            it.next().k();
        }
    }

    private void st(long j, boolean z) throws IOException {
        long j2 = j - this.q;
        if (this.t) {
            if (j2 <= (this.sl.ix() ? this.ax : this.ek)) {
                return;
            }
        } else {
            long curBytes = this.l.getCurBytes() - this.f;
            if (!z && !st(curBytes, j2)) {
                return;
            }
        }
        l();
        this.q = j;
    }

    private void st(eb ebVar) {
        synchronized (this) {
            this.ix.add((sl) ebVar);
        }
    }

    private void st(List<sl> list) throws IOException {
        Iterator<sl> it = list.iterator();
        while (it.hasNext()) {
            it.next().ix();
        }
    }

    private void st(List<sl> list, Map<Long, lg> map) {
        Iterator<sl> it = list.iterator();
        while (it.hasNext()) {
            lg eb = it.next().eb();
            lg lgVar = map.get(Long.valueOf(eb.l()));
            if (lgVar == null) {
                map.put(Long.valueOf(eb.l()), new lg(eb));
            } else {
                lgVar.st(eb.k());
                lgVar.l(eb.re());
            }
        }
    }

    public void st() {
        this.v = true;
        this.lg = true;
    }
}
