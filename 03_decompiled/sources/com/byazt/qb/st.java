package com.byazt.qb;

import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.byazt.xo.mi;
import com.byazt.xo.re;
import com.byazt.yd.eb;
import com.byazt.yd.st;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 964, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public boolean eb;
    public String ix;
    public com.byazt.cy.ix l;
    public eb mi;
    public com.byazt.yd.st st;
    public mi k = new mi();
    public com.byazt.ak.st re = new com.byazt.ak.st(4);

    public st(com.byazt.yd.st stVar) {
        this.st = stVar;
        stVar.ix();
        this.eb = jf.ix().vu();
    }

    public void st(com.byazt.xo.eb ebVar, com.byazt.zk.ix<re, mi> ixVar) {
        if (ebVar == null || ixVar == null) {
            return;
        }
        this.k.ix(true);
        this.l = ebVar.k();
        this.ix = ebVar.re();
        this.mi = ebVar.mi();
        if (com.byazt.zk.eb.st(this.l, ebVar.eb())) {
            this.k.ix(1);
            this.k.st("no cache");
            ixVar.st(this.k);
            return;
        }
        st(this.ix, ixVar);
    }

    private void st(final String str, final com.byazt.zk.ix<re, mi> ixVar) {
        final long currentTimeMillis = System.currentTimeMillis();
        this.st.st(this.k, str, new st.InterfaceC0316st() { // from class: com.byazt.qb.st.1
            @Override // com.byazt.yd.st.InterfaceC0316st
            public void st(final re reVar) {
                com.byazt.uk.st.st("lqmt", "缓存读取总耗时： " + (System.currentTimeMillis() - currentTimeMillis));
                if (ixVar == null) {
                    return;
                }
                if (reVar == null || reVar.ix() == null) {
                    if (reVar == null) {
                        st.this.k.ix(1);
                        st.this.k.st("no ad model cache");
                        ixVar.st(st.this.k);
                        return;
                    } else if (reVar.ix() == null) {
                        st.this.k.ix(1);
                        st.this.k.st("no splash material");
                        ixVar.st(st.this.k);
                        return;
                    }
                }
                zw ix = reVar.ix();
                st.this.re.st(currentTimeMillis);
                st.this.re.ix(System.currentTimeMillis());
                ArrayList arrayList = new ArrayList();
                arrayList.add(ix);
                st.this.re.st(arrayList, new com.byazt.ak.eb() { // from class: com.byazt.qb.st.1.1
                    @Override // com.byazt.ak.eb
                    public void ix(List<zw> list) {
                        if (list != null && !list.isEmpty()) {
                            ixVar.ix(reVar);
                            return;
                        }
                        st.this.k.ix(22);
                        st.this.k.st("check server cache unavailable");
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        ixVar.st(st.this.k);
                    }

                    @Override // com.byazt.ak.eb
                    public void l(List<zw> list) {
                        Iterator<zw> it = list.iterator();
                        while (it.hasNext()) {
                            st.this.st.st(str, it.next());
                        }
                    }

                    @Override // com.byazt.ak.eb
                    public void st(List<zw> list) {
                        if (!st.this.eb) {
                            ixVar.ix(reVar);
                        } else {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            st.this.st(reVar, (com.byazt.zk.ix<re, mi>) ixVar);
                        }
                    }
                });
            }

            @Override // com.byazt.yd.st.InterfaceC0316st
            public void st() {
                com.byazt.uk.st.st("lqmt", "缓存读取失败");
                com.byazt.zk.ix ixVar2 = ixVar;
                if (ixVar2 == null) {
                    return;
                }
                ixVar2.st(st.this.k);
            }
        }, this.mi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final re reVar, final com.byazt.zk.ix<re, mi> ixVar) {
        if (ixVar == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        zw ix = reVar.ix();
        jf.st().st(ix.yj(), ix.oe(), new x.st() { // from class: com.byazt.qb.st.2
            @Override // com.byazt.hv.x.st
            public void st(boolean z, long j, long j2) {
                ax.st(st.this.l, j, j2, System.currentTimeMillis() - currentTimeMillis, 4, 1, z ? 1 : 0);
                if (z) {
                    ixVar.ix(reVar);
                    return;
                }
                st.this.k.ix(22);
                st.this.k.st("check server cache unavailable");
                st.this.k.st(j);
                ixVar.st(st.this.k);
            }
        });
    }
}
