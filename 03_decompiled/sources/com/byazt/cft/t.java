package com.byazt.cft;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.mjm.e;
import com.byazt.ys.q;
import com.huawei.openalliance.ad.constant.br;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 37, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t extends ix implements com.byazt.per.eb {
    public View e;
    public com.byazt.eqa.ix f;
    public boolean ix;
    public com.byazt.eqa.l iy;
    public com.byazt.eqa.k q;
    public boolean st;

    public t(Context context) {
        super(context);
        this.st = false;
        this.ix = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(ViewGroup viewGroup) {
        boolean z;
        List<com.byazt.hxk.mi> st;
        com.byazt.esl.l lVar;
        com.byazt.vmi.re.st(this.re);
        List<com.byazt.np.m> list = null;
        if (this.sl) {
            com.byazt.vmi.re.st((List<com.byazt.esl.l>) null, this.re, 0);
            l(new com.byazt.rc.st(40052, com.byazt.rc.st.st(40052)));
            return;
        }
        int ix = ix.ix(this.eb);
        if (ix != 0) {
            com.byazt.vmi.re.st((List<com.byazt.esl.l>) null, this.re, ix);
            l(new com.byazt.rc.st(ix, com.byazt.rc.st.st(ix)));
            return;
        }
        List<com.byazt.esl.l> g = this.l.g();
        if (viewGroup == null) {
            com.byazt.vmi.re.st(g, this.re, 0);
            l(new com.byazt.rc.st(40052, com.byazt.rc.st.st(40052)));
            return;
        }
        try {
            list = ix();
        } catch (Throwable th) {
            ax.st(th);
        }
        if (list != null && list.size() > 0) {
            HashMap<String, com.byazt.esl.l> ix2 = ix(g);
            for (com.byazt.np.m mVar : list) {
                if (mVar != null) {
                    String f = mVar.f();
                    com.byazt.esl.l lVar2 = ix2.get(f);
                    if (lVar2 != null && lVar2.vr(this.eb) && !lVar2.ja()) {
                        st(lVar2, viewGroup);
                    } else if (mVar.g() && com.byazt.jkx.st.st().k(this.eb, f, q()) && com.byazt.jkx.st.st().st(f, this.re, false) == 3 && (st = com.byazt.jkx.st.st().st(f, this.re, q())) != null && st.size() > 0 && (lVar = st.get(0).st) != null && lVar.vr(this.eb) && !lVar.ja()) {
                        com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.eb, br.b.V) + "adSlotId：" + lVar.oy() + "，广告类型：" + com.byazt.esl.st.st(lVar.tf()) + ",isReady()：" + lVar.vr(this.eb));
                        ix(lVar);
                        st(lVar, viewGroup);
                    }
                    z = true;
                    break;
                }
            }
        }
        z = false;
        boolean z2 = z;
        if (!z && g != null && g.size() > 0) {
            Iterator<com.byazt.esl.l> it = g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.byazt.esl.l next = it.next();
                if (next != null && next.vr(this.eb) && !next.ja()) {
                    st(next, viewGroup);
                    z2 = true;
                    break;
                }
            }
        }
        if (!z2) {
            com.byazt.vmi.re.st(g, this.re, 0);
            l(new com.byazt.rc.st(40052, com.byazt.rc.st.st(40052)));
            return;
        }
        this.sl = true;
        if (this.k != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.k);
            st(arrayList);
        }
        com.byazt.vmi.re.st(this.k, this.re, false, 0);
    }

    @Override // com.byazt.eqa.ix
    public void eb() {
        String str;
        long j;
        com.byazt.eqa.ix ixVar = this.f;
        if (ixVar != null) {
            ixVar.eb();
        }
        com.byazt.pk.t.st().mi(this.eb);
        if (this.k != null) {
            com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.eb, "show_listen") + "adSlotId：" + this.k.oy() + "，广告类型：" + com.byazt.esl.st.st(this.k.tf()));
            com.byazt.pk.v.st().ix(this.eb, this.k.oy());
        }
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            com.byazt.bsy.l.st(lVar.ds(), this.eb, this.k.oy());
        }
        p();
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        com.byazt.vmi.re.st(this.k, this.re, 0, str, j, false);
        com.byazt.wq.st.mi(this.re.q());
        com.byazt.wq.st.l(this.re.q());
        com.byazt.az.k.st(1, this.re.q(), this.k.h(), this.k.w());
        com.byazt.oo.l.st(this.eb, this.k);
    }

    @Override // com.byazt.per.eb
    public Activity getActivity() {
        com.byazt.eqa.k kVar = this.q;
        if (kVar != null) {
            return kVar.getActivity();
        }
        return null;
    }

    public View i() {
        SoftReference<Context> softReference = this.dm;
        Context context = softReference != null ? softReference.get() : null;
        if (this.e == null && context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ix(frameLayout);
            this.e = frameLayout;
            st(this.k);
        }
        return this.e;
    }

    public boolean jf() {
        List<com.byazt.np.m> list;
        try {
            list = ix();
        } catch (Throwable th) {
            ax.st(th);
            list = null;
        }
        return com.byazt.ys.ax.st(this.l.mi(), this.l.m(), this.l.dm(), this.re, this.sl, this.eb, this.re.eb(), list);
    }

    @Override // com.byazt.eqa.ix
    public void k() {
        String str;
        long j;
        com.byazt.eqa.ix ixVar = this.f;
        if (ixVar != null) {
            ixVar.k();
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        String str2 = str;
        long j2 = j;
        com.byazt.wq.st.eb(this.re.q());
        com.byazt.esl.l lVar = this.k;
        com.byazt.vmi.re.ix(lVar, this.re, 0, str2, j2, lVar.mp());
    }

    @Override // com.byazt.per.eb
    public void k_() {
        com.byazt.eqa.k kVar = this.q;
        if (kVar != null) {
            kVar.st();
        }
    }

    @Override // com.byazt.per.eb
    public void l() {
        com.byazt.eqa.k kVar = this.q;
        if (kVar != null) {
            kVar.l();
        }
    }

    @Override // com.byazt.per.eb
    public void l_() {
        com.byazt.eqa.k kVar = this.q;
        if (kVar != null) {
            kVar.ix();
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void mi() {
        com.byazt.eqa.l lVar = this.iy;
        if (lVar != null) {
            lVar.st();
        }
    }

    public void p() {
        if (this.k.eu() && com.byazt.jkx.st.st().k(this.eb, this.k.oy(), q())) {
            com.byazt.jkx.st.st().st(this.k.oy(), this.re, this.l.z(), true, this.l.ab(), this.l.vr(), this.dm.get());
        }
    }

    public View re() {
        return null;
    }

    public void x() {
        this.ix = true;
    }

    private void l(final com.byazt.rc.st stVar) {
        com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.cft.t.3
            @Override // java.lang.Runnable
            public void run() {
                if (t.this.f != null) {
                    t.this.f.st(stVar);
                }
            }
        });
    }

    public void st(com.byazt.wf.ix ixVar, com.byazt.mjm.v vVar, com.byazt.eqa.l lVar) {
        st(ixVar);
        this.l.st(vVar);
        this.iy = lVar;
        this.lg = this;
        this.l.z().put("ad_load_timeout", Integer.valueOf(ixVar.ek()));
        if (com.byazt.cm.ix.ix().mp()) {
            com.byazt.mjm.m.st(new e() { // from class: com.byazt.cft.t.1
                @Override // com.byazt.mjm.e
                public void st() {
                    t.this.lg();
                }
            });
        } else {
            lg();
        }
    }

    public void st(com.byazt.eqa.ix ixVar) {
        this.f = ixVar;
    }

    public void st(com.byazt.eqa.k kVar) {
        this.q = kVar;
    }

    public void st(final ViewGroup viewGroup) {
        final String[] strArr = new String[1];
        final boolean ut = com.byazt.cm.ix.ix().ut();
        if (ut) {
            strArr[0] = q.st();
        }
        com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.cft.t.2
            @Override // java.lang.Runnable
            public void run() {
                t.this.ix(viewGroup);
                if (ut) {
                    t tVar = t.this;
                    com.byazt.vmi.re.st(tVar.k, tVar.re, strArr[0], 2);
                }
            }
        });
    }

    private void st(com.byazt.esl.l lVar, ViewGroup viewGroup) {
        this.k = lVar;
        if (this.ix) {
            lVar.jx();
        }
        com.byazt.bru.ix ixVar = this.t;
        if (ixVar != null) {
            this.k.st(ixVar);
        }
        com.byazt.pll.ix ixVar2 = this.ax;
        if (ixVar2 != null) {
            this.k.st(ixVar2);
        }
        this.l.st(this.k);
        this.k.eb(true);
        this.k.st(this.lg);
        if (this.k.eu() && com.byazt.jkx.st.st().k(this.eb, this.k.oy(), q())) {
            com.byazt.esl.l lVar2 = this.k;
            com.byazt.fcy.re.st(lVar2, this.eb, lVar2.oy());
        }
        com.byazt.jkx.st.st().st(this.l.g(), this.eb, this.re, q(), this.k);
        com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.eb, br.b.V) + "展示的广告类型：" + com.byazt.esl.st.st(this.k.tf()) + ",slotId：" + this.k.oy() + ",slotType:" + this.k.od());
        com.byazt.pk.t st = com.byazt.pk.t.st();
        StringBuilder sb = new StringBuilder();
        sb.append(this.eb);
        st.ix(sb.toString());
        com.byazt.pk.sl.st().ix(this.eb, this.k.oy());
        this.k.st(viewGroup);
    }

    @Override // com.byazt.cft.ix
    public void st() {
        if (this.k == null) {
            com.byazt.jkx.st st = com.byazt.jkx.st.st();
            List<com.byazt.esl.l> g = this.l.g();
            String str = this.eb;
            com.byazt.wf.ix ixVar = this.re;
            st.st(g, str, ixVar, ixVar.eb(), this.k);
        }
        super.st();
    }

    @Override // com.byazt.eqa.ix
    public void st(@NonNull com.byazt.rc.st stVar) {
        String str;
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        com.byazt.vmi.re.st(this.k, this.re, stVar, 1, 0, str, j);
        l(stVar);
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void ix(@NonNull com.byazt.rc.st stVar) {
        com.byazt.eqa.l lVar = this.iy;
        if (lVar != null) {
            lVar.st(stVar);
        }
    }

    @Override // com.byazt.eqa.ix
    public void st(int i) {
        com.byazt.eqa.ix ixVar = this.f;
        if (ixVar != null) {
            ixVar.st(1);
        }
        com.byazt.hxk.k.st().st(this.dm.get(), this.eb, q());
    }

    @Override // com.byazt.eqa.ix
    public void ix(int i) {
        com.byazt.eqa.ix ixVar = this.f;
        if (ixVar != null) {
            ixVar.ix(i);
        }
        com.byazt.hxk.k.st().st(this.dm.get(), this.eb, q());
    }

    public void st(ViewGroup viewGroup, Activity activity) {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            lVar.st(viewGroup, activity);
        }
    }
}
