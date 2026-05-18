package com.byazt.kwm;

import android.os.Process;
import android.text.TextUtils;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.umeng.analytics.pro.aw;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

@com.byazt.od.st(st = {0, 1, 1858, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t implements Runnable {
    public int ab;
    public final com.byazt.ytr.st ax;
    public boolean by;
    public volatile boolean c;
    public String dm;
    public volatile boolean dw;
    public com.byazt.yon.k e;
    public volatile long eb;
    public com.byazt.bk.lg ek;
    public long f;
    public volatile long g;
    public Thread gi;
    public volatile long i;
    public iy ix;
    public boolean j;
    public volatile long k;
    public final int l;
    public String lg;
    public String m;
    public volatile long mi;
    public long mp;
    public Future p;
    public volatile long q;
    public volatile boolean qj;
    public volatile long re;
    public final l sl;
    public volatile lg st;
    public final DownloadInfo t;
    public BaseException ut;
    public final re v;
    public boolean vr;
    public int wy;
    public volatile boolean x;
    public int y;
    public com.byazt.eox.eb yq;
    public int z;
    public final List<lg> iy = new ArrayList();
    public volatile long jf = -1;

    public t(DownloadInfo downloadInfo, v vVar, l lVar, iy iyVar, int i) {
        this.t = downloadInfo;
        this.v = vVar;
        this.sl = lVar;
        this.ax = com.byazt.ytr.st.st(downloadInfo.getId());
        this.ix = iyVar;
        this.l = i;
    }

    private void ix(lg lgVar) throws BaseException, com.byazt.leu.lg {
        l(lgVar);
        this.v.st(this, lgVar, this.ix, this.e);
        this.ix.l();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x022e, code lost:
    
        if (r31.x != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0235, code lost:
    
        r24 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0238, code lost:
    
        r24 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0206, code lost:
    
        r0 = r5.ix();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x020b, code lost:
    
        r0.l = -1;
        r9.ix(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0212, code lost:
    
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0157, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x015f, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x014b, code lost:
    
        r26 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x012d, code lost:
    
        r3 = r11 + 1;
        r22 = r13 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0135, code lost:
    
        if (r22 <= 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0137, code lost:
    
        r26 = r11;
        com.byazt.vej.st.eb("SegmentReader", "loopAndRead: redundant = ".concat(java.lang.String.valueOf(r22)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014d, code lost:
    
        r31.jf = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0150, code lost:
    
        r13 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0151, code lost:
    
        r11 = r26;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ce, code lost:
    
        if (r11 <= r3) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d2, code lost:
    
        if (r11 == Long.MAX_VALUE) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d6, code lost:
    
        if (r13 <= r11) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01fb, code lost:
    
        throw new com.byazt.leu.BaseException(1051, java.lang.String.format("range[%d, %d] , but readCurrent[%d] , readStart[%d]", java.lang.Long.valueOf(r6), java.lang.Long.valueOf(r11), java.lang.Long.valueOf(r13), java.lang.Long.valueOf(r6)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01fc, code lost:
    
        com.byazt.eox.re.st(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0204, code lost:
    
        if (r9 == null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0215, code lost:
    
        r5.st(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0222, code lost:
    
        r0 = r31.ax;
        r3 = r31.t;
        r4 = r31.dm;
        r5 = r31.lg;
        r8 = r31.m;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0222  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void k(com.byazt.kwm.lg r32) throws com.byazt.leu.BaseException {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.kwm.t.k(com.byazt.kwm.lg):void");
    }

    private void l(lg lgVar) throws BaseException {
        String str;
        String str2;
        com.byazt.bk.lg st;
        try {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                this.eb = 0L;
                this.k = currentTimeMillis;
                this.f = lgVar.eb();
                this.g = lgVar.re();
                if (this.g > 0 && this.f > this.g) {
                    throw new m(6, "createConn, ".concat(String.valueOf(lgVar)));
                }
                this.yq = new com.byazt.eox.eb();
                List<com.byazt.yon.l> st2 = com.byazt.eox.re.st(this.t.getExtraHeaders(), this.t.geteTag(), this.f, this.g);
                st2.add(new com.byazt.yon.l("Segment-Index", String.valueOf(lgVar.mi())));
                st2.add(new com.byazt.yon.l("Thread-Index", String.valueOf(this.l)));
                com.byazt.eox.re.st(st2, this.t);
                com.byazt.eox.re.ix(st2, this.t);
                str = this.ix.st;
                if (this.vr && !TextUtils.isEmpty(str) && str.startsWith("https")) {
                    str = str.replaceFirst("https", "http");
                }
                str2 = this.ix.ix;
                com.byazt.vej.st.l("SegmentReader", "createConnectionBegin: url = " + str + ", ip = " + str2 + ", segment = " + lgVar + ", threadIndex = " + this.l);
                this.dm = str;
                this.lg = str2;
                st = com.byazt.juy.l.st(this.t.isNeedDefaultHttpServiceBackUp(), this.t.getMaxBytes(), str, str2, st2, 0, currentTimeMillis - this.mp > 3000 && this.ax.ix("monitor_download_connect") > 0, this.t);
            } catch (Throwable th) {
                this.eb = System.currentTimeMillis();
                throw th;
            }
        } catch (BaseException e) {
            throw e;
        } catch (Throwable th2) {
            com.byazt.eox.re.st(th2, "createConn");
        }
        if (st == null) {
            throw new BaseException(1022, new IOException("download can't continue, chunk connection is null"));
        }
        this.ek = st;
        this.e = new com.byazt.yon.k(str, st);
        if (this.x) {
            throw new e("createConn");
        }
        if (st instanceof com.byazt.bk.st) {
            this.m = ((com.byazt.bk.st) st).eb();
        }
        com.byazt.hd.ax.st("SegmentReader", "createConnectionSuccess: url = " + str + ", ip = " + str2 + ", hostRealIp = " + this.m + ", threadIndex = " + this.l);
        this.eb = System.currentTimeMillis();
    }

    private void lg() {
        this.mp = this.k;
        this.k = -1L;
        this.eb = -1L;
        this.re = -1L;
        this.mi = -1L;
        m();
    }

    private void m() {
        com.byazt.bk.lg lgVar = this.ek;
        if (lgVar != null) {
            try {
                com.byazt.vej.st.l("SegmentReader", "closeConnection: thread = " + this.l);
                lgVar.k();
                lgVar.l();
            } catch (Throwable unused) {
            }
        }
    }

    private void sl() {
        this.ab = this.ix.k ? this.t.getRetryCount() : this.t.getBackUpUrlRetryCount();
        this.wy = 0;
    }

    private boolean st(lg lgVar) throws BaseException {
        v();
        while (true) {
            try {
                ix(lgVar);
                k(lgVar);
                lg();
                return true;
            } catch (m e) {
                this.ut = e;
                throw e;
            } catch (Throwable th) {
                try {
                    com.byazt.vej.st.eb("SegmentReader", "download: e = " + th + ", threadIndex = " + this.l + ", reconnect = " + this.c + ", closed = " + this.x);
                    if (this.x) {
                        lg();
                        return false;
                    }
                    if (this.c) {
                        this.c = false;
                        try {
                            Thread.interrupted();
                        } catch (Throwable th2) {
                            com.byazt.hd.ax.st(th2);
                        }
                        if (this.dw) {
                            this.dw = false;
                            throw new m(5, "download");
                        }
                    } else {
                        com.byazt.hd.ax.st(th);
                        if (th instanceof BaseException) {
                            e = th;
                        } else {
                            try {
                                com.byazt.eox.re.st((Throwable) th, "download");
                                e = null;
                            } catch (BaseException e2) {
                                e = e2;
                            }
                        }
                        if (e == null || !st(lgVar, e)) {
                            lg();
                            return false;
                        }
                    }
                    lg();
                } catch (Throwable th3) {
                    lg();
                    throw th3;
                }
            }
        }
    }

    private long t() {
        long j = this.q;
        this.q = 0L;
        if (j <= 0) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    private void v() {
        this.vr = false;
        sl();
    }

    public long dm() {
        return this.f;
    }

    public void eb() {
        com.byazt.vej.st.l("SegmentReader", "close: threadIndex = " + this.l);
        synchronized (this) {
            this.x = true;
            this.qj = true;
        }
        m();
        Future future = this.p;
        if (future != null) {
            this.p = null;
            try {
                future.cancel(true);
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
    }

    public boolean mi() {
        return this.by;
    }

    public void re() {
        st(false);
    }

    @Override // java.lang.Runnable
    public void run() {
        lg st;
        re reVar;
        re reVar2;
        Process.setThreadPriority(10);
        try {
            this.gi = Thread.currentThread();
            this.v.st(this);
            this.ix.st(this);
            while (true) {
                st = this.v.st(this, this.ix);
                if (st == null) {
                    com.byazt.vej.st.l("SegmentReader", "no more segment, thread_index = " + this.l);
                    break;
                }
                this.st = st;
                try {
                    try {
                    } catch (m e) {
                        com.byazt.vej.st.eb("SegmentReader", "run: SegmentApplyException, e = ".concat(String.valueOf(e)));
                        int i = this.z;
                        if (i >= 50) {
                            com.byazt.vej.st.eb("SegmentReader", "segment apply failed " + this.z + "times, thread_index = " + this.l);
                            this.st = null;
                            reVar = this.v;
                            break;
                        }
                        this.z = i + 1;
                        this.st = null;
                        reVar2 = this.v;
                    }
                    if (!st(st)) {
                        if (!this.x) {
                            com.byazt.vej.st.eb("SegmentReader", "download segment failed, segment = " + st + ", thread_index = " + this.l + ", failedException = " + this.ut);
                            break;
                        }
                        break;
                    }
                    this.iy.add(st);
                    this.st = null;
                    reVar2 = this.v;
                    reVar2.st(this, st);
                } catch (Throwable th) {
                    this.st = null;
                    this.v.st(this, st);
                    throw th;
                }
            }
            this.st = null;
            reVar = this.v;
            reVar.st(this, st);
        } catch (Throwable th2) {
            try {
                com.byazt.hd.ax.st(th2);
                try {
                    this.ix.ix(this);
                    this.v.ix(this);
                } catch (Throwable unused) {
                }
                this.gi = null;
            } finally {
                try {
                    this.ix.ix(this);
                    this.v.ix(this);
                } catch (Throwable unused2) {
                }
                this.gi = null;
            }
        }
    }

    public long ix() {
        long l;
        synchronized (this.v) {
            l = this.i + l();
        }
        return l;
    }

    public void ix(boolean z) {
        this.by = z;
    }

    public void ix(long j) {
        long j2 = this.jf;
        com.byazt.eox.eb ebVar = this.yq;
        if (j2 < 0 || ebVar == null) {
            return;
        }
        com.byazt.hd.ax.st("SegmentReader", "markProgress: curSegmentReadOffset = " + j2 + ", threadIndex = " + this.l);
        ebVar.st(j2, j);
    }

    public boolean st(iy iyVar) {
        int i = this.y;
        if (i >= 30) {
            return false;
        }
        this.y = i + 1;
        iy iyVar2 = this.ix;
        if (iyVar2 != null) {
            iyVar2.ix(this);
        }
        iyVar.st(this);
        this.ix = iyVar;
        sl();
        return true;
    }

    private boolean st(lg lgVar, BaseException baseException) {
        com.byazt.vej.st.eb("SegmentReader", "handleDownloadFailed:  e = " + baseException + ", curRetryCount = " + this.wy + ", retryCount = " + this.ab);
        this.ut = baseException;
        this.ix.ix();
        this.v.st(this, this.ix, lgVar, baseException, this.wy, this.ab);
        int i = this.wy;
        if (i < this.ab) {
            this.wy = i + 1;
            return true;
        }
        if (st(baseException)) {
            return true;
        }
        this.v.st(this, this.ix, lgVar, baseException);
        return false;
    }

    public long l() {
        synchronized (this.v) {
            try {
                long j = this.jf;
                long j2 = this.f;
                if (j2 < 0 || j <= j2) {
                    return 0L;
                }
                return j - j2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean st(BaseException baseException) {
        if (!com.byazt.eox.re.l(baseException)) {
            return false;
        }
        String str = this.ix.st;
        if (TextUtils.isEmpty(str) || !str.startsWith("https") || !this.t.isNeedHttpsToHttpRetry() || this.vr) {
            return false;
        }
        this.vr = true;
        sl();
        return true;
    }

    public void l(boolean z) {
        this.j = z;
    }

    private st st(l lVar, InputStream inputStream) throws InterruptedException, BaseException, IOException {
        int i;
        st ix = lVar.ix();
        try {
            i = inputStream.read(ix.st);
        } catch (Throwable th) {
            th = th;
            i = -1;
        }
        try {
            if (i != -1) {
                ix.l = i;
                if (i == -1) {
                    lVar.st(ix);
                }
                return ix;
            }
            throw new BaseException(1073, aw.s);
        } catch (Throwable th2) {
            th = th2;
            if (i == -1) {
                lVar.st(ix);
            }
            throw th;
        }
    }

    public boolean st(long j) {
        long j2 = this.g;
        if (j <= 0 && j2 > 0) {
            return false;
        }
        if (j > j2 && j2 > 0) {
            return false;
        }
        this.q = j;
        this.qj = true;
        return true;
    }

    public void st() {
        iy iyVar = this.ix;
        try {
            synchronized (this.v) {
                try {
                    long l = l();
                    if (l > 0) {
                        this.i += l;
                        iyVar.st(l);
                    }
                    this.jf = -1L;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void st(boolean z) {
        com.byazt.vej.st.l("SegmentReader", "reconnect: threadIndex = " + this.l);
        synchronized (this) {
            this.dw = z;
            this.c = true;
            this.qj = true;
        }
        m();
        Thread thread = this.gi;
        if (thread != null) {
            try {
                com.byazt.hd.ax.st("SegmentReader", "reconnect: t.interrupt threadIndex = " + this.l);
                thread.interrupt();
            } catch (Throwable unused) {
            }
        }
    }

    public void st(Future future) {
        this.p = future;
    }

    public long st(long j, long j2) {
        com.byazt.eox.eb ebVar = this.yq;
        if (ebVar == null) {
            return -1L;
        }
        return ebVar.ix(j, j2);
    }

    public long k() {
        return this.jf;
    }
}
