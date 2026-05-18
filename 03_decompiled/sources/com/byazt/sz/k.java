package com.byazt.sz;

import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.tmb.dm;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.ve.re;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 766, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k<T> extends ix {
    public final long ix;

    public interface st {
        void st(boolean z);
    }

    public k(int i) {
        super(i);
        this.ix = System.currentTimeMillis();
    }

    private void eb(com.byazt.cy.ix ixVar, final eb<T> ebVar, rt rtVar) {
        st(ixVar, ebVar, rtVar.re == 2, (com.byazt.ep.ix) null, 0L, new st() { // from class: com.byazt.sz.k.10
            @Override // com.byazt.sz.k.st
            public void st(boolean z) {
                if (z) {
                    return;
                }
                ebVar.st(-3, "no cache");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(com.byazt.cy.ix ixVar, rt rtVar, eb<T> ebVar) {
        if (ixVar == null) {
            return;
        }
        int l = l();
        if (rtVar.f) {
            l = 0;
        }
        int i = dm.st(this.st).st("load_only_online", new dm.ix.st().st(ixVar).st()) ? 0 : l;
        ixVar.k();
        if (i == 0) {
            k(ixVar, ebVar, rtVar);
            return;
        }
        if (i == 1) {
            st(ixVar, ebVar, rtVar);
            return;
        }
        if (i == 2) {
            ix(ixVar, ebVar, rtVar);
            return;
        }
        if (i == 3) {
            l(ixVar, ebVar, rtVar);
            return;
        }
        if (i == 4) {
            eb(ixVar, ebVar, rtVar);
        } else if (i == 5) {
            mi(ixVar, ebVar, rtVar);
        } else {
            ax.k("cache_tag", "仅实时：走到了兜底逻辑，预期不会走到！！！");
            k(ixVar, ebVar, rtVar);
        }
    }

    private void k(com.byazt.cy.ix ixVar, eb<T> ebVar, rt rtVar) {
        st(ixVar, ebVar, rtVar, (com.byazt.ep.ix) null);
    }

    private void l(com.byazt.cy.ix ixVar, eb<T> ebVar, rt rtVar) {
        final com.byazt.ep.l lVar = new com.byazt.ep.l(ebVar, st());
        st(ixVar, ebVar, rtVar, lVar);
        st(ixVar, ebVar, rtVar.re == 2, lVar, 0L, new st() { // from class: com.byazt.sz.k.9
            @Override // com.byazt.sz.k.st
            public void st(boolean z) {
                if (z) {
                    return;
                }
                lVar.st(false);
            }
        });
    }

    private void mi(com.byazt.cy.ix ixVar, eb<T> ebVar, rt rtVar) {
        double d;
        dm.k v = st().v();
        re.st st2 = com.byazt.ve.re.st(ixVar.k(), v);
        if (v.ix() > 0) {
            ixVar.k();
            try {
                d = Double.parseDouble(com.byazt.ad.st.st().st("DeviceRate", "bytebench_value"));
            } catch (Exception unused) {
                d = 0.0d;
            }
            if (d > 0.0d && d < v.ix()) {
                ixVar.k();
                st(ixVar, (eb) ebVar, rtVar, true, 0L, "device_score", String.valueOf(d));
                return;
            }
        }
        if (v.l() > 0) {
            ixVar.k();
            int l = e.l(jf.getContext());
            if (l == 2 ? (v.l() & 1) != 0 : !(l == 3 ? (2 & v.l()) == 0 : l == 4 ? (v.l() & 16) == 0 : l == 5 ? (4 & v.l()) == 0 : l != 6 || (v.l() & 8) == 0)) {
                ixVar.k();
                st(ixVar, (eb) ebVar, rtVar, true, 0L, HiAnalyticsConstant.BI_KEY_NET_TYPE, String.valueOf(l));
                return;
            }
        }
        if (v.k() > 0) {
            ixVar.k();
            int st3 = st2.st(v.k(), v);
            if (st3 > 0) {
                long currentTimeMillis = System.currentTimeMillis() - (st3 * 60000);
                ixVar.k();
                st(ixVar, (eb) ebVar, rtVar, true, currentTimeMillis, "good_cache", String.valueOf(st3));
                return;
            } else if (st3 == 0) {
                ixVar.k();
                st(ixVar, (eb) ebVar, rtVar, true, 0L, "behavior_score", String.valueOf(st3));
                return;
            }
        }
        ixVar.k();
        st(ixVar, (eb) ebVar, rtVar, false, 0L, "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re(final com.byazt.cy.ix ixVar, eb<T> ebVar, rt rtVar) {
        long j;
        final dm.k v = st().v();
        final re.st st2 = com.byazt.ve.re.st(ixVar.k(), v);
        final com.byazt.ep.k kVar = new com.byazt.ep.k(ebVar, st());
        kVar.st();
        st(ixVar, ebVar, rtVar, kVar);
        ixVar.k();
        final int st3 = st2.st(v.eb(), v);
        if (st3 < 0) {
            ixVar.k();
            kVar.st(false);
            return;
        }
        if (st3 > 0) {
            j = System.currentTimeMillis() - (st3 * 60000);
            ixVar.k();
        } else {
            j = 0;
        }
        st(ixVar, ebVar, rtVar.re == 2, kVar, j, new st() { // from class: com.byazt.sz.k.11
            @Override // com.byazt.sz.k.st
            public void st(boolean z) {
                ixVar.k();
                kVar.st(z);
                if (z) {
                    re.st stVar = st2;
                    int i = k.this.st;
                    com.byazt.cy.ix ixVar2 = ixVar;
                    dm.k kVar2 = v;
                    StringBuilder sb = new StringBuilder();
                    sb.append(st3);
                    stVar.st(i, ixVar2, kVar2, "backup_cache", sb.toString());
                }
            }
        });
    }

    private int l() {
        if (st() == null) {
            return com.byazt.sz.st.st(this.st);
        }
        if (st().lg() >= 0 && st().lg() <= 5) {
            return st().lg();
        }
        return com.byazt.sz.st.st(this.st);
    }

    public void st(final com.byazt.cy.ix ixVar, final rt rtVar, final eb<T> ebVar) {
        com.byazt.nf.mi.k(new Runnable() { // from class: com.byazt.sz.k.1
            @Override // java.lang.Runnable
            public void run() {
                k.this.ix(ixVar, rtVar, new re(ebVar));
            }
        });
    }

    private void st(final com.byazt.cy.ix ixVar, final eb<T> ebVar, final rt rtVar) {
        final com.byazt.ep.st stVar = new com.byazt.ep.st(ebVar, st()) { // from class: com.byazt.sz.k.6
            @Override // com.byazt.ep.st
            public void st() {
                k.this.st(ixVar, ebVar, rtVar, this);
            }
        };
        st(ixVar, ebVar, rtVar.re == 2, stVar, 0L, new st() { // from class: com.byazt.sz.k.7
            @Override // com.byazt.sz.k.st
            public void st(boolean z) {
                if (z) {
                    return;
                }
                stVar.st(false);
            }
        });
    }

    private void st(final com.byazt.cy.ix ixVar, final eb<T> ebVar, final rt rtVar, boolean z, long j, final String str, final String str2) {
        final dm.k v = st().v();
        final re.st st2 = com.byazt.ve.re.st(ixVar.k(), v);
        if (z) {
            ixVar.k();
            final com.byazt.ep.st stVar = new com.byazt.ep.st(ebVar, st()) { // from class: com.byazt.sz.k.12
                @Override // com.byazt.ep.st
                public void st() {
                    ixVar.k();
                    k.this.re(ixVar, ebVar, rtVar);
                }
            };
            st(ixVar, ebVar, rtVar.re == 2, stVar, j, new st() { // from class: com.byazt.sz.k.13
                @Override // com.byazt.sz.k.st
                public void st(boolean z2) {
                    ixVar.k();
                    if (z2) {
                        st2.st(k.this.st, ixVar, v, str, str2);
                    } else {
                        stVar.st(false);
                    }
                }
            });
        } else {
            ixVar.k();
            re(ixVar, ebVar, rtVar);
        }
    }

    private void st(final com.byazt.cy.ix ixVar, final eb<T> ebVar, final boolean z, final com.byazt.ep.ix ixVar2, long j, final st stVar) {
        List<zw> list;
        ixVar.k();
        if (!TextUtils.isEmpty(ixVar.jf())) {
            stVar.st(false);
            ixVar.k();
            return;
        }
        if (st(z) == null) {
            ax.k("cache_tag", "广告类型 " + this.st + " ---缓存请求结束--- rit: " + ixVar.k() + " 无配置");
            stVar.st(false);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int min = Math.min(dm.st(this.st).sl(), ixVar.sl());
        double e = dm.st(this.st).e();
        if (ix() != null) {
            ix().ix(ixVar.k());
            list = ix().st(ixVar.k(), j, min, e);
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (zw zwVar : list) {
                if (st(zwVar)) {
                    arrayList.add(zwVar);
                }
            }
            if (arrayList.isEmpty()) {
                stVar.st(false);
                return;
            }
            if (!st(z).st(ixVar, arrayList)) {
                stVar.st(false);
                return;
            }
            ixVar.k();
            arrayList.size();
            com.byazt.ak.st stVar2 = new com.byazt.ak.st(this.st);
            stVar2.st(currentTimeMillis);
            stVar2.ix(System.currentTimeMillis());
            stVar2.st(arrayList, new com.byazt.ak.eb() { // from class: com.byazt.sz.k.2
                @Override // com.byazt.ak.eb
                public void ix(List<zw> list2) {
                    ixVar.k();
                    list2.size();
                    if (list2.isEmpty()) {
                        stVar.st(false);
                    } else {
                        k.this.st(list2, ixVar, z, ixVar2, ebVar, stVar);
                    }
                }

                @Override // com.byazt.ak.eb
                public void l(List<zw> list2) {
                    Iterator<zw> it = list2.iterator();
                    while (it.hasNext()) {
                        k.this.ix().st(ixVar.k(), it.next());
                    }
                }

                @Override // com.byazt.ak.eb
                public void st(List<zw> list2) {
                    k.this.st(list2, ixVar, z, ixVar2, ebVar, stVar);
                }
            });
            return;
        }
        stVar.st(false);
    }

    private void ix(com.byazt.cy.ix ixVar, eb<T> ebVar, rt rtVar) {
        final com.byazt.ep.k kVar = new com.byazt.ep.k(ebVar, st());
        kVar.st();
        st(ixVar, ebVar, rtVar, kVar);
        st(ixVar, ebVar, rtVar.re == 2, kVar, 0L, new st() { // from class: com.byazt.sz.k.8
            @Override // com.byazt.sz.k.st
            public void st(boolean z) {
                kVar.st(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final com.byazt.cy.ix ixVar, final eb<T> ebVar, final rt rtVar, final com.byazt.ep.ix ixVar2) {
        ixVar.k();
        jf.st().st(ixVar, rtVar, this.st, new x.ix() { // from class: com.byazt.sz.k.3
            @Override // com.byazt.hv.x.ix
            public void st(int i, String str, com.byazt.tmb.ix ixVar3) {
                ixVar.k();
                if (k.this.st(rtVar.re == 2) != null) {
                    k.this.st(rtVar.re == 2).st(ixVar, i, str, ixVar3);
                }
                com.byazt.ep.ix ixVar4 = ixVar2;
                if (ixVar4 != null) {
                    ixVar4.st(i, str);
                    return;
                }
                eb ebVar2 = ebVar;
                if (ebVar2 != null) {
                    ebVar2.st(i, str);
                }
            }

            @Override // com.byazt.hv.x.ix
            public void st(com.byazt.tmb.st stVar, final com.byazt.tmb.ix ixVar3) {
                ixVar.k();
                com.byazt.uv.st st2 = k.this.st(rtVar.re == 2);
                if (st2 == null) {
                    return;
                }
                st2.st(k.this.st, stVar, ixVar3, rtVar, ixVar, ebVar, new mi() { // from class: com.byazt.sz.k.3.1
                    @Override // com.byazt.sz.mi
                    public void st(l lVar) {
                        ixVar.k();
                        if (lVar != null) {
                            com.byazt.ep.ix ixVar4 = ixVar2;
                            if (ixVar4 == null) {
                                lVar.st();
                            } else {
                                ixVar4.st(lVar);
                            }
                        }
                        com.byazt.ep.ix ixVar5 = ixVar2;
                        if (ixVar5 != null) {
                            ixVar5.l();
                        }
                    }

                    @Override // com.byazt.sz.mi
                    public void st(int i) {
                        eb ebVar2 = ebVar;
                        if (ebVar2 != null) {
                            ebVar2.st(i, com.byazt.hv.mi.st(i));
                        }
                        ixVar3.st(i);
                        com.byazt.tmb.ix.st(ixVar3);
                        com.byazt.ep.ix ixVar4 = ixVar2;
                        if (ixVar4 != null) {
                            ixVar4.l();
                        }
                    }
                });
            }
        });
    }

    public void st(final com.byazt.cy.ix ixVar, final rt rtVar) {
        if (ixVar == null) {
            return;
        }
        ixVar.g();
        if (!com.byazt.ie.k.st(ixVar.i())) {
            ixVar.g();
            return;
        }
        if (dm.st(this.st).st("forbid_preload", new dm.ix.st().st(ixVar).st())) {
            ixVar.g();
            ixVar.k();
            return;
        }
        if (l() == 0) {
            ixVar.g();
            return;
        }
        if (!ix().st(ixVar.k())) {
            ixVar.g();
            return;
        }
        if (!TextUtils.isEmpty(ixVar.jf())) {
            ixVar.g();
            if (st(rtVar.re == 2) != null) {
                st(rtVar.re == 2).st(ixVar);
                return;
            }
            return;
        }
        com.byazt.nf.mi.k(new Runnable() { // from class: com.byazt.sz.k.4
            @Override // java.lang.Runnable
            public void run() {
                ixVar.g();
                k.this.st(ixVar, (eb) null, rtVar, (com.byazt.ep.ix) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final List<zw> list, final com.byazt.cy.ix ixVar, boolean z, final com.byazt.ep.ix ixVar2, eb<T> ebVar, final st stVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_playAgain", false);
        bundle.putBoolean("is_cache", true);
        bundle.putLong(f.p, this.ix);
        st(z).st(this.st, list, ixVar, ebVar, bundle, new mi() { // from class: com.byazt.sz.k.5
            @Override // com.byazt.sz.mi
            public void st(int i) {
            }

            @Override // com.byazt.sz.mi
            public void st(l lVar) {
                com.byazt.ep.ix ixVar3 = ixVar2;
                if (ixVar3 != null) {
                    ixVar3.ix(lVar);
                    ixVar2.st(true);
                    list.size();
                    ixVar.k();
                } else {
                    lVar.st();
                    list.size();
                    ixVar.k();
                }
                stVar.st(true);
            }
        });
    }
}
