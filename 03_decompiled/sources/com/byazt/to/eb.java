package com.byazt.to;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.q;
import com.byazt.id.lg;
import com.byazt.oq.st;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, 669, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends l {
    public static volatile eb ix;
    public static File st;
    public AtomicBoolean l = new AtomicBoolean(true);
    public AtomicBoolean k = new AtomicBoolean(false);
    public boolean eb = false;
    public AtomicBoolean re = new AtomicBoolean(false);
    public AtomicInteger mi = new AtomicInteger(0);
    public AtomicLong dm = new AtomicLong();

    private eb() {
        dm();
    }

    private void dm() {
        com.byazt.qh.eb.ix(new lg("init") { // from class: com.byazt.to.eb.1
            @Override // java.lang.Runnable
            public void run() {
                dm.st();
                eb.this.l.set(false);
                eb.this.l();
                eb.this.re();
                if (com.byazt.cb.st.st().l() == null || !q.st(com.byazt.cb.st.st().l().getContext())) {
                    return;
                }
                com.byazt.cb.st.st().l().ix().post(new Runnable() { // from class: com.byazt.to.eb.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.byazt.cb.st.st().l() != null) {
                            com.byazt.cb.st.st();
                        }
                    }
                });
            }
        }, 10);
    }

    public static eb ix() {
        if (ix == null) {
            synchronized (eb.class) {
                try {
                    if (ix == null) {
                        ix = new eb();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    private void lg() {
        if (this.mi.getAndSet(0) <= 0 || System.currentTimeMillis() - this.dm.get() <= 600000) {
            return;
        }
        re();
    }

    public static File mi() {
        if (st == null) {
            try {
                File file = new File(new File(k.st(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                st = file;
            } catch (Throwable th) {
                ax.l("TemplateManager", "getTemplateDir error", th);
            }
        }
        return st;
    }

    public com.byazt.oq.st eb() {
        return dm.ix();
    }

    public boolean k() {
        return this.eb;
    }

    public void l() {
        com.byazt.oq.st ix2 = dm.ix();
        if (ix2 == null || !ix2.re()) {
            return;
        }
        boolean st2 = st(ix2);
        if (!st2) {
            dm.k();
        }
        this.eb = st2;
    }

    public void re() {
        st(false);
    }

    public boolean st(com.byazt.oq.st stVar) {
        if (stVar == null) {
            return false;
        }
        return st(stVar.st()) || st(stVar.eb()) || st(stVar.getResources());
    }

    @Override // com.byazt.to.l
    public File st() {
        return mi();
    }

    public void st(boolean z) {
        List<st.C0243st> list;
        boolean z2;
        if (this.l.get()) {
            return;
        }
        try {
            if (this.k.get()) {
                if (z) {
                    this.mi.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z3 = true;
            this.k.set(true);
            com.byazt.oq.st l = com.byazt.cb.st.st().l().l();
            com.byazt.oq.st ix2 = dm.ix();
            if (l != null && l.re()) {
                if (!dm.ix(l)) {
                    this.k.set(false);
                    this.dm.set(System.currentTimeMillis());
                    return;
                }
                if (com.byazt.cb.st.st().l() != null) {
                    com.byazt.cb.st.st().l().ix().post(new Runnable() { // from class: com.byazt.to.eb.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.byazt.qz.eb.st().ix();
                        }
                    });
                }
                dm.st(l);
                boolean st2 = (l.eb() == null || TextUtils.isEmpty(l.eb().st())) ? false : st(l.eb().st());
                if (l.st().size() != 0) {
                    list = st(l, ix2);
                    z2 = list != null;
                } else {
                    list = null;
                    z2 = st2;
                }
                if (!st2) {
                    List<st.C0243st> ix3 = ix(l, ix2);
                    if (list == null || ix3 == null) {
                        list = ix3;
                    } else {
                        list.addAll(ix3);
                    }
                    if (ix3 == null) {
                        z3 = false;
                    }
                    if (ix3 == null) {
                        this.k.set(false);
                    }
                    z2 = z3;
                }
                if (z2 && st(l)) {
                    dm.st(l);
                    dm.l();
                    ix(list);
                }
                l();
                this.k.set(false);
                this.dm.set(System.currentTimeMillis());
                lg();
                return;
            }
            this.k.set(false);
            st(109);
        } catch (Throwable unused) {
        }
    }
}
