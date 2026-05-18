package com.byazt.qp;

import android.os.Handler;
import android.os.Looper;
import com.byazt.hd.ax;
import com.byazt.hf.l;
import com.byazt.ul.eb;
import com.byazt.ul.k;
import com.byazt.ul.lg;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, 1332, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements lg {
    public volatile l eb;
    public eb mi;
    public volatile Handler re;
    public static final com.byazt.xt.st st = new com.byazt.xt.st();
    public static final long l = System.currentTimeMillis();
    public static long k = 0;
    public volatile int ix = 0;
    public final Comparator<com.byazt.ul.ix> dm = new Comparator<com.byazt.ul.ix>() { // from class: com.byazt.qp.ix.1
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(com.byazt.ul.ix ixVar, com.byazt.ul.ix ixVar2) {
            return ix.this.st(ixVar, ixVar2);
        }
    };

    public ix(eb ebVar) {
        this.mi = ebVar;
    }

    public boolean ix() {
        return this.ix == 1;
    }

    public l k() {
        return this.eb;
    }

    public boolean l() {
        return this.ix == 2;
    }

    public void st(int i) {
        this.ix = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int st(com.byazt.ul.ix ixVar, com.byazt.ul.ix ixVar2) {
        long j;
        long j2;
        long j3;
        long j4;
        if (ixVar == null) {
            return ixVar2 == null ? 0 : -1;
        }
        if (ixVar2 == null) {
            return 1;
        }
        if (ixVar.eb() == ixVar2.eb()) {
            if (ixVar.st() != null) {
                j = ixVar.st().st();
                j2 = ixVar.st().ix();
            } else {
                j = 0;
                j2 = 0;
            }
            if (ixVar2.st() != null) {
                j4 = ixVar2.st().st();
                j3 = ixVar2.st().ix();
            } else {
                j3 = 0;
                j4 = 0;
            }
            if (j == 0 || j4 == 0) {
                return 0;
            }
            long j5 = j - j4;
            if (Math.abs(j5) > 2147483647L) {
                return 0;
            }
            if (j5 != 0) {
                return (int) j5;
            }
            if (j2 == 0 || j3 == 0) {
                return 0;
            }
            return (int) (j2 - j3);
        }
        return ixVar.eb() - ixVar2.eb();
    }

    @Override // com.byazt.ul.lg
    public void st(boolean z) {
        eb ebVar = this.mi;
        if (ebVar == null) {
            return;
        }
        st(ebVar.eb());
        if (z) {
            st();
        }
    }

    public void st(Handler handler) {
        this.re = handler;
    }

    public boolean st(String str) {
        try {
            if (this.eb != null || com.byazt.go.st.st(str) || this.mi == null) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.eb != null) {
                        return false;
                    }
                    this.eb = new l(this.mi, this);
                    this.eb.re();
                    return true;
                } finally {
                }
            }
        } catch (Throwable th) {
            com.byazt.bw.l.l(th.getMessage(), this.mi);
            return false;
        }
    }

    @Override // com.byazt.ul.lg
    public void st(com.byazt.ul.ix ixVar) {
        eb ebVar;
        if (ixVar != null && (ebVar = this.mi) != null) {
            String eb = ebVar.eb();
            ixVar.st(System.currentTimeMillis());
            st(eb);
            k k2 = this.mi.k();
            l lVar = this.eb;
            if (lVar != null) {
                st(k2, ixVar);
                lVar.st(ixVar, ixVar.eb() == 4);
                return;
            }
            return;
        }
        com.byazt.bw.l.k("error : log config is null", this.mi);
    }

    private void st(final k kVar, com.byazt.ul.ix ixVar) {
        if (kVar != null) {
            try {
                if (kVar.l()) {
                    final long ix = (ixVar == null || ixVar.st() == null) ? 0L : ixVar.st().ix();
                    if (ix == 1) {
                        k = System.currentTimeMillis();
                    }
                    AtomicLong iy = st.iy();
                    com.byazt.bw.ix.st(iy, 1, this.mi);
                    if (iy.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor dm = kVar.dm();
                            if (dm == null) {
                                dm = kVar.lg();
                            }
                            if (dm != null) {
                                dm.execute(new com.byazt.bz.ix("report") { // from class: com.byazt.qp.ix.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ix.this.st(kVar, ix);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        st(kVar, ix);
                    }
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(k kVar, long j) {
        l lVar = this.eb;
        if (kVar == null || lVar == null) {
            return;
        }
        com.byazt.xt.st stVar = st;
        lVar.st(kVar.st(stVar.st(j, this.mi)), true);
        stVar.re();
    }

    @Override // com.byazt.ul.lg
    public void st() {
        eb ebVar = this.mi;
        if (ebVar != null && ebVar.k() != null) {
            com.byazt.bw.l.ix("flushMemoryAndDB", ebVar);
            k k2 = ebVar.k();
            final l lVar = this.eb;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                if (lVar != null) {
                    lVar.st(72, "start_child2");
                    return;
                }
                return;
            }
            Executor dm = k2.dm();
            if (dm == null) {
                dm = k2.lg();
            }
            if (dm == null) {
                com.byazt.bw.l.ix("discard flush executor is null", ebVar);
                return;
            } else {
                dm.execute(new com.byazt.bz.ix("flush") { // from class: com.byazt.qp.ix.3
                    @Override // java.lang.Runnable
                    public void run() {
                        l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.st(72, "start_child1");
                        }
                    }
                });
                return;
            }
        }
        com.byazt.bw.l.ix("discard flush config is null", ebVar);
    }
}
