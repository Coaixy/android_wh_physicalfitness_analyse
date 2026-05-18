package com.byazt.ra;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import com.byazt.mjm.dm;
import com.byazt.mjm.sl;
import com.byazt.mjm.st;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 101, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static volatile AtomicBoolean ix = new AtomicBoolean(false);
    public static volatile boolean k;
    public static volatile SparseArray<Object> l;
    public static volatile boolean st;
    public com.byazt.ls.l eb;
    public long mi;
    public com.byazt.hv.l re;

    private void k() {
        com.byazt.tcp.eb.st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.eb != null) {
            k = true;
            re.eb = SystemClock.elapsedRealtime();
            if (this.mi != 0) {
                re.mi = SystemClock.elapsedRealtime() - this.mi;
            }
            com.byazt.orw.ix.ix("TMe", "sdk init call callback success");
            com.byazt.kz.eb st2 = com.byazt.kz.eb.st().st(true);
            if (this.re != null) {
                com.byazt.kz.k st3 = com.byazt.kz.k.st();
                st3.st(23, this.re.l());
                st2.st(st3.ix());
            }
            l = st2.ix();
            this.eb.st(0, l);
            com.byazt.eex.k.l();
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        if (ix.get()) {
            com.byazt.orw.ix.ix("TMe", "通知成功或失败了不在通知");
            return;
        }
        ix.set(true);
        com.byazt.orw.ix.ix("TMe", "通知成功=----notifySdkSuccess");
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.ra.k.2
            @Override // java.lang.Runnable
            public void run() {
                k.this.l();
            }
        });
    }

    public void st(Context context, com.byazt.dx.st stVar, com.byazt.ls.l lVar, long j, com.byazt.hv.l lVar2) {
        this.eb = lVar;
        this.mi = j;
        this.re = lVar2;
        if (stVar == null) {
            com.byazt.orw.ix.ix("TMe", "init csjm configValueSet is null");
            return;
        }
        com.byazt.cm.st.v().l(stVar.eb());
        if (com.byazt.hv.dm.iy().jz()) {
            com.byazt.ct.re.st(stVar);
        }
        com.byazt.orw.ix.ix("TMe", "init csjm " + st);
        if (st) {
            com.byazt.orw.ix.ix("TMe", "init csjm already");
            if (lVar == null || l == null) {
                com.byazt.orw.ix.ix("TMe", "sdk正在初始化....");
                return;
            } else {
                lVar.st(0, l);
                return;
            }
        }
        com.byazt.orw.ix.ix("TMe", "init csjm ");
        st = true;
        ix.set(false);
        com.byazt.dg.st.st().ix();
        com.byazt.dg.st.st().st(new com.byazt.dg.ix() { // from class: com.byazt.ra.k.1
            @Override // com.byazt.dg.ix
            public void st() {
                com.byazt.dg.st.st().st((com.byazt.dg.ix) null);
                k.this.ix();
            }

            @Override // com.byazt.dg.ix
            public void st(int i, String str) {
                com.byazt.dg.st.st().st((com.byazt.dg.ix) null);
                k.this.st(i, str);
            }
        });
        com.byazt.mjm.m.st(context, st(stVar));
        com.byazt.mjm.m.k();
    }

    private void ix(int i, String str) {
        if (i == 40004) {
            com.byazt.orw.ix.ix("TMe", "sdk init call code is 40004 callback success");
            l();
        } else if (this.eb != null) {
            re.eb = SystemClock.elapsedRealtime();
            com.byazt.orw.ix.ix("TMe", "sdk init call callback fail");
            l = com.byazt.kz.eb.st().st(false).st(i).st(str).ix();
            this.eb.st(0, l);
            com.byazt.eex.k.l();
        }
    }

    public boolean st() {
        return k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, String str) {
        if (!ix.get()) {
            ix.set(true);
            ix(i, str);
        } else {
            com.byazt.orw.ix.ix("TMe", "通知成功或失败了不在通知");
        }
    }

    private com.byazt.mjm.st st(com.byazt.dx.st stVar) {
        return new st.C0217st().st(stVar.eb()).ix(stVar.re()).st(stVar.k()).l(stVar.ek()).ix(stVar.e()).st(l.st(stVar.iy())).st(stVar.f()).st(stVar.ax()).l(stVar.q()).st(stVar.g()).k(stVar.sl()).st(new sl.st().st(stVar.mi()).ix(stVar.dm()).st(stVar.lg()).st(stVar.m()).ix(stVar.v()).st(stVar.t()).st(l.st(stVar.f())).st()).st(new dm.st().st(stVar.i()).st(stVar.jf()).ix(stVar.p()).l(stVar.x()).st()).st(stVar.ix()).st();
    }
}
