package com.byazt.hf;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.C;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 794, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l extends eb implements Handler.Callback {
    public static int e = 200;
    public static int ek = 10;
    public volatile boolean ax;
    public final AtomicInteger dm;
    public re eb;
    public final String f;
    public volatile String g;
    public final String iy;
    public final HashMap<String, List<com.byazt.ul.ix>> jf;
    public final Object k;
    public final long lg;
    public final long m;
    public int mi;
    public volatile int q;
    public int re;
    public final List<com.byazt.ul.ix> sl;
    public com.byazt.vv.eb st;
    public final List<com.byazt.ul.ix> t;
    public volatile Handler v;

    public l(com.byazt.ul.eb ebVar, com.byazt.qp.ix ixVar) {
        super(ebVar, ixVar);
        this.k = new Object();
        this.re = 0;
        this.mi = 0;
        this.dm = new AtomicInteger(0);
        this.lg = 5000L;
        this.m = 5000000000L;
        this.sl = new ArrayList();
        this.t = new CopyOnWriteArrayList();
        this.ax = false;
        this.iy = "after_upload";
        this.f = "prepare_upload";
        this.q = 0;
        this.g = "DEFAULT";
        this.jf = new HashMap<>();
        this.st = new com.byazt.vv.l(ebVar, this);
        this.eb = new re(this.ix, this.l);
    }

    private boolean dm() {
        return com.byazt.bw.st.st(this.ix) && this.ix.l();
    }

    private void lg() {
        long nanoTime;
        synchronized (this.k) {
            try {
                try {
                    if (this.re == 0 && com.byazt.bw.st.st(this.ix)) {
                        int ix = this.st.ix() + this.st.st();
                        int ix2 = this.ix.dm().ix();
                        if (ix != 0 && ix2 != 0) {
                            this.re = (ix / ix2) + 4;
                        }
                    }
                    long nanoTime2 = System.nanoTime();
                    this.k.wait(5000L);
                    nanoTime = System.nanoTime() - nanoTime2;
                } catch (InterruptedException e2) {
                    com.byazt.bw.l.l("_error", "wait exception:" + e2.getMessage(), this.ix);
                }
                if (nanoTime < 5000000000L && 5000000000L - nanoTime >= 50000000) {
                    if (k()) {
                        com.byazt.bw.l.l("_error", "return wait serverBusy", this.ix);
                        return;
                    }
                    if (this.l.l()) {
                        com.byazt.bw.l.l("_error", "return wait otherError", this.ix);
                        return;
                    }
                    com.byazt.bw.ix.st(com.byazt.qp.ix.st.ix(), 1, this.ix);
                    int i = this.mi;
                    if (i < this.re) {
                        this.mi = i + 1;
                        com.byazt.bw.l.ix("_flush", "afterUpload send flush again:" + this.mi, this.ix);
                        st(72, "continue");
                    } else {
                        this.mi = 0;
                        this.re = 0;
                        if (this.v.hasMessages(72)) {
                            this.v.removeMessages(72);
                        }
                        com.byazt.bw.l.l("_flush", "afterUpload send flush end", this.ix);
                    }
                    return;
                }
                com.byazt.bw.l.l("_error", "return wait timeout", this.ix);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
            boolean st = this.ix.k().st(this.ix.getContext());
            if (i == 1) {
                synchronized (l.class) {
                    try {
                        if (!this.t.isEmpty()) {
                            int size = this.t.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                st(this.t.get(i2), 1, st);
                            }
                        }
                        this.ax = true;
                        this.t.clear();
                    } finally {
                    }
                }
            } else if (i == 3) {
                l((com.byazt.ul.ix) null, 3, st);
            } else if (i == 5) {
                ArrayList arrayList = new ArrayList(this.sl);
                this.sl.clear();
                l(arrayList, "timeout_dispatch", 5);
            } else if (i == 74) {
                st((com.byazt.ul.ix) message.obj, 74, st);
            } else if (i == 71) {
                l((com.byazt.ul.ix) null, 71, st);
            } else if (i == 72) {
                l((com.byazt.ul.ix) null, 72, st);
            }
        } catch (Throwable th) {
            com.byazt.bw.l.l("_ms", "error:" + th.getMessage(), this.ix);
        }
        return true;
    }

    public Handler ix() {
        return this.v;
    }

    public boolean k() {
        return com.byazt.bw.st.st(this.ix) && this.l.ix();
    }

    @Override // com.byazt.hf.eb
    public void l() {
        super.l();
        this.v = new Handler(mi(), this);
        this.l.st(this.v);
        this.v.sendEmptyMessage(1);
    }

    public com.byazt.vv.eb st() {
        return this.st;
    }

    private void ix(com.byazt.ul.ix ixVar, int i, boolean z) {
        this.dm.set(0);
        com.byazt.bw.ix.st(com.byazt.qp.ix.st.v(), 1, this.ix);
        this.st.st(ixVar, i, z);
        com.byazt.bw.st.st(ixVar, this.ix, "_ad");
        com.byazt.bw.st.dm(ixVar, this.ix);
    }

    public boolean st(int i, String str, com.byazt.ul.ix ixVar) {
        if (this.ix == null) {
            return false;
        }
        return this.st.st(i, str, ixVar);
    }

    public void st(com.byazt.ul.ix ixVar, boolean z) {
        if (ixVar == null) {
            return;
        }
        if (z) {
            if (this.v != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ixVar);
                l(arrayList, "ignore_result_dispatch", 78);
                return;
            }
            com.byazt.bw.l.l("_error", "other thread handler is null，ignore is true", this.ix);
            return;
        }
        if (this.ax) {
            Message obtain = Message.obtain();
            obtain.obj = ixVar;
            obtain.what = 74;
            this.v.sendMessage(obtain);
            return;
        }
        this.t.add(ixVar);
    }

    private void l(com.byazt.ul.ix ixVar, int i, boolean z) {
        if (dm()) {
            com.byazt.bw.l.st("_error", " upload cancel cause config " + com.byazt.bw.st.l(ixVar, this.ix), this.ix);
            return;
        }
        boolean k = k();
        boolean z2 = false;
        boolean z3 = com.byazt.bw.st.lg(ixVar, this.ix) || i == 3;
        boolean st = com.byazt.bw.st.st(i);
        com.byazt.bw.l.l("_error", "serbusy:" + k + " isCsjBusy:" + z3 + " flush:" + st, this.ix);
        if (k && !st && z3) {
            if (i == 3) {
                com.byazt.bw.l.l("_error", "start do flush", this.ix);
                l((com.byazt.ul.ix) null, 72, z);
                return;
            } else {
                if (i != 74 && i != 1) {
                    com.byazt.bw.l.l("_error", "server busy", this.ix);
                    return;
                }
                boolean hasMessages = this.v.hasMessages(3);
                com.byazt.bw.l.l("_error", "server busy return : hasBusyMsg:".concat(String.valueOf(hasMessages)), this.ix);
                if (hasMessages) {
                    return;
                }
                this.eb.st(3, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, this.v);
                return;
            }
        }
        if (!z) {
            com.byazt.bw.l.l("_error", "AdThread NET IS NOT AVAILABLE!!!", this.ix);
            return;
        }
        boolean st2 = st(i, "needUpload check", ixVar);
        if (st2) {
            List<com.byazt.ul.ix> st3 = this.st.st(i, ixVar, k, this.q + BundleUtil.UNDERLINE_TAG + this.g);
            if (st3 != null && !st3.isEmpty()) {
                com.byazt.bw.l.ix("_ms", "prepare get size =" + st3.size(), this.ix);
                st(st3, i);
            } else {
                com.byazt.bw.l.ix("_ms", "prepare get no event need upload", this.ix);
                st("prepare_upload");
                com.byazt.bw.l.st("_ms", "prepare upload end needUpload:".concat(String.valueOf(z2)), this.ix);
            }
        } else {
            com.byazt.bw.l.ix("_ms", "prepare upload no need", this.ix);
            this.jf.clear();
            st("prepare_upload");
        }
        z2 = st2;
        com.byazt.bw.l.st("_ms", "prepare upload end needUpload:".concat(String.valueOf(z2)), this.ix);
    }

    private void ix(List<com.byazt.ul.ix> list, String str, int i) {
        this.sl.addAll(list);
        com.byazt.ul.k k = this.ix.k();
        if (k != null && k.sl() != null) {
            ek = k.sl().k();
        }
        if (this.sl.size() >= ek) {
            if (this.v.hasMessages(5)) {
                this.v.removeMessages(5);
            }
            ArrayList arrayList = new ArrayList(this.sl);
            this.sl.clear();
            l(arrayList, "max_size_dispatch", i);
            return;
        }
        st(str);
    }

    public void st(int i, String str) {
        try {
            if (!this.ix.k().st(this.ix.getContext())) {
                com.byazt.bw.l.l("_error", "AdThread NET IS NOT AVAILABLE", this.ix);
                return;
            }
            boolean st = st(i, str + " check", (com.byazt.ul.ix) null);
            com.byazt.bw.l.ix("_flush", "notify runOnce check: " + st + PPSLabelView.Code + str, this.ix);
            if (st) {
                Message obtain = Message.obtain();
                obtain.what = i;
                this.v.sendMessage(obtain);
            }
        } catch (Throwable th) {
            com.byazt.bw.l.l(th.getMessage(), this.ix);
        }
    }

    private void st(com.byazt.ul.ix ixVar, int i, boolean z) {
        try {
            ix(ixVar, i, z);
            l(ixVar, i, z);
        } catch (Throwable th) {
            com.byazt.bw.l.l("_error", "run exception:" + th.getMessage(), this.ix);
            com.byazt.bw.ix.st(com.byazt.qp.ix.st.l(), 1, this.ix);
        }
    }

    private void st(String str) {
        if (!this.sl.isEmpty()) {
            com.byazt.ul.k k = this.ix.k();
            if (this.v.hasMessages(5)) {
                this.v.removeMessages(5);
            }
            long j = e;
            if (k != null && k.sl() != null) {
                j = k.sl().l();
            }
            this.v.sendEmptyMessageDelayed(5, j);
            this.sl.size();
            return;
        }
        com.byazt.bw.l.st("_ms", "do nothing", this.ix);
    }

    private void l(List<com.byazt.ul.ix> list, String str, int i) {
        this.eb.st(list, str, i, this.k);
        if (i != 78) {
            st(i);
        }
    }

    private void st(List<com.byazt.ul.ix> list, String str, int i) {
        l(list, str, i);
    }

    private void st(List<com.byazt.ul.ix> list, int i) {
        com.byazt.bw.st.st(list, this.ix);
        com.byazt.ul.ix ixVar = list.get(0);
        if (ixVar == null) {
            com.byazt.bw.l.l("_error", "adLogEvent is null", this.ix);
            return;
        }
        if (list.size() <= 1 && !com.byazt.bw.st.ix(this.ix) && !com.byazt.bw.st.k(this.ix)) {
            if (ixVar.eb() == 1) {
                st(list, "highPriority", i);
                return;
            }
            if (ixVar.k() == 0 && ixVar.eb() == 2) {
                if (ixVar.ix() == 3) {
                    st(list, "version_v3_single_directly", i);
                    return;
                } else {
                    ix(list, "singleOptimize", i);
                    return;
                }
            }
            if (ixVar.k() == 1) {
                st(list, "stats_directly", i);
                return;
            }
            if (ixVar.k() == 3) {
                st(list, "adType_v3_directly", i);
                return;
            } else if (ixVar.k() != 2) {
                com.byazt.bw.l.l("_error", "adLogEvent adType error", this.ix);
                return;
            } else {
                st(list, "other_directly", i);
                return;
            }
        }
        if (ixVar.k() == 0 && ixVar.eb() == 2 && i == 74) {
            if (ixVar.ix() == 3) {
                st(list, "version_v3_batch", i);
                return;
            } else {
                ix(list, "batchOptimize", i);
                return;
            }
        }
        st(list, "batchRead", i);
    }

    private void st(int i) {
        st("after_upload");
        if (i != 72) {
            this.mi = 0;
            this.re = 0;
            if (this.v.hasMessages(72)) {
                this.v.removeMessages(72);
                return;
            }
            return;
        }
        lg();
    }
}
