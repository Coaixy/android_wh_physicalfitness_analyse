package com.byazt.ve;

import android.text.TextUtils;
import com.byazt.aji.c;
import com.byazt.aji.p;
import com.byazt.aji.x;
import com.byazt.gx.m;
import com.byazt.hd.lg;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.tmb.a;
import com.byazt.tmb.ez;
import com.byazt.tmb.mp;
import com.byazt.tmb.qm;
import com.byazt.tmb.zw;
import com.byazt.uj.ax;
import com.byazt.us.sl;
import com.byazt.ve.ix;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends ix<List<ax>> {
    public List<Long> ix;
    public final int l;

    public k(com.byazt.sz.ix ixVar, int i) {
        super(ixVar);
        this.ix = new CopyOnWriteArrayList();
        this.l = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(final com.byazt.cy.ix ixVar, final List<zw> list, final ix.st<List<ax>> stVar) {
        mi.ix(new Runnable() { // from class: com.byazt.ve.k.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ax st = k.this.st(ixVar, (zw) it.next());
                    if (st != null) {
                        arrayList.add(st);
                    }
                }
                ix.st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st(arrayList);
                }
            }
        });
    }

    @Override // com.byazt.ve.ix
    public /* bridge */ /* synthetic */ void st(com.byazt.cy.ix ixVar, List list, List<ax> list2) {
        st2(ixVar, (List<zw>) list, list2);
    }

    @Override // com.byazt.ve.ix
    public void st(final com.byazt.cy.ix ixVar, final List<zw> list, final ix.st<List<ax>> stVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        this.ix.add(Long.valueOf(currentTimeMillis));
        final int[] iArr = {0};
        final int[] iArr2 = {list.size()};
        if (jf.ix().nr() > 0) {
            lg.st().postDelayed(new Runnable() { // from class: com.byazt.ve.k.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (this) {
                        try {
                            if (k.this.ix.contains(Long.valueOf(currentTimeMillis))) {
                                k.this.ix.remove(Long.valueOf(currentTimeMillis));
                                k.this.ix(ixVar, list, stVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, jf.ix().nr());
        }
        Iterator<zw> it = list.iterator();
        while (it.hasNext()) {
            final long j = currentTimeMillis;
            st(it.next(), new com.byazt.gx.l() { // from class: com.byazt.ve.k.2
                @Override // com.byazt.gx.l
                public void st(String str) {
                    synchronized (this) {
                        int[] iArr3 = iArr;
                        int i = iArr3[0] + 1;
                        iArr3[0] = i;
                        k.this.st(j, ixVar, (List<zw>) list, (ix.st<List<ax>>) stVar, i, iArr2[0]);
                    }
                }

                @Override // com.byazt.gx.l
                public void st() {
                    synchronized (this) {
                        int[] iArr3 = iArr2;
                        int i = iArr3[0] - 1;
                        iArr3[0] = i;
                        k.this.st(j, ixVar, (List<zw>) list, (ix.st<List<ax>>) stVar, iArr[0], i);
                    }
                }
            });
            currentTimeMillis = currentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j, com.byazt.cy.ix ixVar, List<zw> list, ix.st<List<ax>> stVar, int i, int i2) {
        if (this.ix.contains(Long.valueOf(j))) {
            if (jf.ix().sw() != 1 || i == i2) {
                this.ix.remove(Long.valueOf(j));
                ix(ixVar, list, stVar);
            }
        }
    }

    private void st(zw zwVar, com.byazt.gx.l lVar) {
        if (a.v(zwVar)) {
            com.byazt.xi.st.st(zwVar, lVar);
            return;
        }
        if (a.m(zwVar)) {
            qm re = a.re(zwVar);
            if (re != null) {
                m.st(re.lg(), re.m(), lVar);
                return;
            }
            return;
        }
        lVar.st(null);
    }

    /* renamed from: st, reason: avoid collision after fix types in other method */
    public void st2(com.byazt.cy.ix ixVar, List<zw> list, List<ax> list2) {
        for (int i = 0; i < list2.size(); i++) {
            ax axVar = list2.get(i);
            zw zwVar = list.get(i);
            com.byazt.sz.ix ixVar2 = this.st;
            if (ixVar2 != null) {
                ixVar2.ix().st(ixVar, zwVar, (Object) axVar, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ax st(com.byazt.cy.ix ixVar, zw zwVar) {
        boolean z = ez.ek(zwVar) != null;
        int i = this.l;
        if (i == 1) {
            if (z) {
                return new com.byazt.ksu.l(jf.getContext(), zwVar, ixVar);
            }
            return new com.byazt.ksu.ix(jf.getContext(), zwVar, ixVar);
        }
        if (i != 5) {
            if (i != 9) {
                return null;
            }
            return new x(jf.getContext(), zwVar, ixVar, this.l);
        }
        if (z) {
            return new c(jf.getContext(), zwVar, ixVar, this.l);
        }
        return new p(jf.getContext(), zwVar, ixVar, this.l);
    }

    @Override // com.byazt.ve.ix, com.byazt.uv.st
    public void st(int i, com.byazt.cy.ix ixVar, zw zwVar) {
        int i2;
        if (zwVar == null) {
            return;
        }
        String eb = (ixVar == null || !((i2 = this.l) == 3 || i2 == 4)) ? null : com.byazt.nf.m.eb();
        com.byazt.sqp.st.ix(zwVar);
        if (zwVar.zc() && zwVar.r() != null && !zwVar.r().isEmpty()) {
            for (mp mpVar : zwVar.r()) {
                if (!TextUtils.isEmpty(mpVar.st())) {
                    com.byazt.xn.eb.st().l().st(new com.byazt.yi.ix(mpVar.st(), mpVar.mi()), com.byazt.tp.st.ix(), mpVar.ix(), mpVar.l(), eb);
                }
            }
        }
        if (TextUtils.isEmpty(ez.st(zwVar))) {
            return;
        }
        if (jf.ix().k(String.valueOf(uh.sl(zwVar))) && jf.ix().su()) {
            com.byazt.o.re st = ez.st(4, zwVar);
            st.putExtra("material_meta", zwVar);
            st.putExtra("ad_slot", Integer.valueOf(i));
            com.byazt.hi.l.st(st, (sl.st) null);
        }
    }
}
