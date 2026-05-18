package com.byazt.juy;

import android.os.SystemClock;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.tencent.smtt.sdk.TbsListener;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

@com.byazt.od.st(st = {0, 1, 40, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static String ix = "ResponseHandler";
    public long ab;
    public final com.byazt.zrc.re ax;
    public final boolean c;
    public com.byazt.stf.v dm;
    public boolean dw;
    public long e;
    public final com.byazt.yon.ix eb;
    public long ek;
    public volatile long f;
    public final com.byazt.ytr.st g;
    public long gi;
    public final boolean i;
    public volatile long iy;
    public final com.byazt.yah.st jf;
    public final String k;
    public final DownloadInfo l;
    public g lg;
    public com.byazt.yon.eb m;
    public m mi;
    public final long p;
    public final boolean q;
    public long qj;
    public final com.byazt.bk.lg re;
    public volatile boolean sl;
    public volatile boolean t;
    public BaseException v;
    public final long x;
    public long z;
    public boolean st = false;
    public volatile long wy = 0;
    public volatile long mp = 0;

    public eb(DownloadInfo downloadInfo, String str, com.byazt.bk.lg lgVar, com.byazt.yon.ix ixVar, com.byazt.zrc.re reVar) {
        this.l = downloadInfo;
        this.k = str;
        m c = l.c();
        this.mi = c;
        if (c instanceof com.byazt.stf.k) {
            com.byazt.stf.k kVar = (com.byazt.stf.k) c;
            this.dm = kVar.st();
            this.lg = kVar.re();
        }
        this.re = lgVar;
        this.eb = ixVar;
        this.ax = reVar;
        long ax = ixVar.ax();
        this.ek = ax;
        this.e = ax;
        if (ixVar.k()) {
            this.f = ixVar.iy();
        } else {
            this.f = ixVar.l(false);
        }
        this.iy = ixVar.e();
        this.jf = com.byazt.yah.st.st();
        com.byazt.ytr.st st = com.byazt.ytr.st.st(downloadInfo.getId());
        this.g = st;
        boolean z = st.st("sync_strategy", 0) == 1;
        this.i = z;
        if (z) {
            long st2 = st.st("sync_interval_ms_fg", 5000);
            long st3 = st.st("sync_interval_ms_bg", 1000);
            this.p = Math.max(st2, 500L);
            this.x = Math.max(st3, 500L);
        } else {
            this.p = 0L;
            this.x = 0L;
        }
        this.c = st.ix("monitor_rw") == 1;
        this.q = com.byazt.eox.st.st(65536);
    }

    private void dm() {
        long nanoTime = this.c ? System.nanoTime() : 0L;
        try {
            this.m.st();
            this.l.updateRealDownloadTime(true);
            boolean z = this.l.getChunkCount() > 1;
            t st = com.byazt.stf.sl.st(com.byazt.eox.re.ix());
            if (z) {
                st(this.lg);
                if (st != null) {
                    st.l(this.l);
                } else {
                    this.lg.st(this.l.getId(), this.l.getCurBytes());
                }
            } else if (st != null) {
                st.l(this.l);
            } else {
                this.lg.st(this.eb.v(), this.ek);
            }
            this.wy = this.ek;
        } catch (Exception unused) {
        }
        if (this.c) {
            this.z += System.nanoTime() - nanoTime;
        }
    }

    private boolean ix(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    private void mi() {
        ExecutorService sl;
        if (this.re == null || (sl = l.sl()) == null) {
            return;
        }
        sl.execute(new Runnable() { // from class: com.byazt.juy.eb.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eb.this.re.k();
                } catch (Throwable unused) {
                }
            }
        });
    }

    private boolean re() {
        return this.sl || this.t;
    }

    public long eb() {
        return this.wy;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x045b A[Catch: all -> 0x038d, TRY_LEAVE, TryCatch #22 {all -> 0x038d, blocks: (B:190:0x02e8, B:223:0x0383, B:225:0x0389, B:227:0x0390, B:261:0x043f, B:262:0x0441, B:145:0x0442, B:147:0x045b, B:183:0x04b2, B:185:0x04b8, B:186:0x04bb, B:187:0x04bd), top: B:8:0x0028, inners: #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b8 A[Catch: all -> 0x038d, TryCatch #22 {all -> 0x038d, blocks: (B:190:0x02e8, B:223:0x0383, B:225:0x0389, B:227:0x0390, B:261:0x043f, B:262:0x0441, B:145:0x0442, B:147:0x045b, B:183:0x04b2, B:185:0x04b8, B:186:0x04bb, B:187:0x04bd), top: B:8:0x0028, inners: #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0383 A[Catch: all -> 0x038d, TRY_ENTER, TryCatch #22 {all -> 0x038d, blocks: (B:190:0x02e8, B:223:0x0383, B:225:0x0389, B:227:0x0390, B:261:0x043f, B:262:0x0441, B:145:0x0442, B:147:0x045b, B:183:0x04b2, B:185:0x04b8, B:186:0x04bb, B:187:0x04bd), top: B:8:0x0028, inners: #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k() throws com.byazt.leu.BaseException {
        /*
            Method dump skipped, instructions count: 1361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.juy.eb.k():void");
    }

    public void l() {
        if (this.t) {
            return;
        }
        synchronized (this.ax) {
            this.t = true;
        }
        mi();
    }

    public void ix() {
        if (this.sl) {
            return;
        }
        this.sl = true;
        mi();
    }

    public long st() {
        return this.ek;
    }

    public void st(long j, long j2, long j3) {
        this.ek = j;
        this.e = j;
        this.iy = j2;
        this.f = j3;
    }

    public void st(long j, long j2) {
        this.iy = j;
        this.f = j2;
    }

    private com.byazt.jz.ix st(InputStream inputStream) {
        int ut = l.ut();
        if (this.g.st("rw_concurrent", 0) == 1 && this.l.getChunkCount() == 1 && this.l.getTotalBytes() > 20971520) {
            try {
                com.byazt.jz.st stVar = new com.byazt.jz.st(inputStream, ut, this.g.st("rw_concurrent_max_buffer_count", 4));
                this.dw = true;
                return stVar;
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
        com.byazt.jz.l lVar = new com.byazt.jz.l(inputStream, ut);
        this.dw = false;
        return lVar;
    }

    private void st(boolean z) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = uptimeMillis - this.mp;
        if (this.i) {
            if (j <= (this.jf.ix() ? this.p : this.x)) {
                return;
            }
        } else {
            long j2 = this.ek - this.wy;
            if (!z && !ix(j2, j)) {
                return;
            }
        }
        dm();
        this.mp = uptimeMillis;
    }

    private void st(m mVar) {
        t tVar;
        com.byazt.yon.ix ixVar;
        com.byazt.yon.ix ixVar2;
        if (mVar == null) {
            return;
        }
        boolean z = mVar instanceof com.byazt.gt.eb;
        if (z) {
            tVar = com.byazt.stf.sl.st(com.byazt.eox.re.ix());
            if (tVar == null) {
                return;
            }
        } else {
            tVar = null;
        }
        t tVar2 = tVar;
        if (this.eb.k()) {
            ixVar = this.eb.eb();
        } else {
            ixVar = this.eb;
        }
        com.byazt.yon.ix ixVar3 = ixVar;
        if (ixVar3 != null) {
            ixVar3.ix(this.ek);
            if (z && tVar2 != null) {
                tVar2.st(ixVar3.v(), ixVar3.q(), ixVar3.ix(), this.ek);
                ixVar2 = ixVar3;
            } else {
                ixVar2 = ixVar3;
                mVar.st(ixVar3.v(), ixVar3.q(), ixVar3.ix(), this.ek);
            }
            if (ixVar2.dm()) {
                if (ixVar2.lg()) {
                    long m = ixVar2.m();
                    if (m > this.ek) {
                        if (z && tVar2 != null) {
                            tVar2.st(ixVar2.v(), ixVar2.ix(), m);
                            return;
                        } else {
                            mVar.st(ixVar2.v(), ixVar2.ix(), m);
                            return;
                        }
                    }
                }
                if (z && tVar2 != null) {
                    tVar2.st(ixVar2.v(), ixVar2.ix(), this.ek);
                    return;
                } else {
                    mVar.st(ixVar2.v(), ixVar2.ix(), this.ek);
                    return;
                }
            }
            return;
        }
        if (this.eb.k()) {
            if (z && tVar2 != null) {
                tVar2.st(this.eb.v(), this.eb.q(), this.ek);
            } else {
                mVar.st(this.eb.v(), this.eb.q(), this.ek);
            }
        }
    }
}
