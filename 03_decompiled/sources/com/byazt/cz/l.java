package com.byazt.cz;

import android.text.TextUtils;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.byazt.hd.ax;
import com.byazt.id.lg;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.tmb.dm;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements eb {
    public static ReferenceQueue<Object> ix = new ReferenceQueue<>();
    public final int l;
    public Map<Object, st> st = new ConcurrentHashMap();

    @com.byazt.od.st(st = {0, 1, GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public String ix;
        public String st;

        public st(String str, String str2) {
            this.st = str;
            this.ix = str2;
        }
    }

    public l(int i) {
        this.l = i;
    }

    @Override // com.byazt.cz.eb
    public void ix(final com.byazt.cy.ix ixVar, final List<zw> list) {
        if (TextUtils.isEmpty(ixVar.jf())) {
            mi.k(new lg("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.byazt.cz.l.3
                @Override // java.lang.Runnable
                public void run() {
                    for (zw zwVar : list) {
                        if (zwVar.sn() <= 0) {
                            zwVar.eb((System.currentTimeMillis() + 10500000) / 1000);
                        }
                        int unused = l.this.l;
                        ixVar.k();
                        com.byazt.be.eb.st(l.this.l).st(ixVar.k(), zwVar.nr(), false);
                    }
                }
            });
        }
    }

    @Override // com.byazt.cz.eb
    public boolean st(String str) {
        return true;
    }

    @Override // com.byazt.cz.eb
    public void ix(String str) {
        for (Reference<? extends Object> poll = ix.poll(); poll != null; poll = ix.poll()) {
            st stVar = this.st.get(poll);
            if (stVar != null) {
                com.byazt.be.eb.st(this.l).st(stVar.st, stVar.ix, false);
            }
        }
        com.byazt.be.eb.st(this.l).ix(str);
        com.byazt.be.eb.st(this.l).l(str);
    }

    @Override // com.byazt.cz.eb
    public void st(final com.byazt.cy.ix ixVar, final zw zwVar) {
        if (TextUtils.isEmpty(ixVar.jf())) {
            if (zwVar.sn() <= 0) {
                zwVar.eb((System.currentTimeMillis() + 10500000) / 1000);
            }
            mi.k(new lg("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.byazt.cz.l.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = l.this.l;
                    ixVar.k();
                    com.byazt.be.eb.st(l.this.l).st(ixVar, zwVar, false);
                }
            });
        }
    }

    @Override // com.byazt.cz.eb
    public void st(final com.byazt.cy.ix ixVar, final List<zw> list) {
        if (TextUtils.isEmpty(ixVar.jf())) {
            ixVar.k();
            dm.l st2 = dm.st(this.l);
            if (((st2 != null ? st2.m() : 0) & 1) != 1) {
                return;
            }
            ixVar.k();
            zw zwVar = list.get(0);
            if (zwVar != null) {
                try {
                    if (st2.st("disable_trans_cache", new dm.ix.st().st(ixVar).st(zwVar).st())) {
                        ixVar.k();
                        return;
                    }
                } catch (Exception unused) {
                    ax.ix("PreloadStrategyRecovery", "onNetMetaTimeoutNotUse error");
                }
            }
            mi.k(new lg("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.byazt.cz.l.2
                @Override // java.lang.Runnable
                public void run() {
                    for (zw zwVar2 : list) {
                        if (zwVar2.sn() <= 0) {
                            zwVar2.eb((System.currentTimeMillis() + 10500000) / 1000);
                        }
                        int unused2 = l.this.l;
                        ixVar.k();
                        com.byazt.be.eb.st(l.this.l).st(ixVar, zwVar2, false);
                    }
                }
            });
        }
    }

    @Override // com.byazt.cz.eb
    public zw st(String str, long j) {
        dm.l st2 = dm.st(this.l);
        zw st3 = com.byazt.be.eb.st(this.l).st(str, true, j);
        if (st3 != null && st2 != null) {
            try {
                if (st2.st("delete_on_load", new dm.ix.st().st(st3).st())) {
                    com.byazt.be.eb.st(this.l).st(str, st3.nr());
                }
            } catch (Exception unused) {
                ax.ix("PreloadStrategyRecovery", "deleteCacheMeta error");
            }
        }
        return st3;
    }

    @Override // com.byazt.cz.eb
    public List<zw> st(String str, long j, int i, double d) {
        dm.l st2 = dm.st(this.l);
        List<zw> st3 = com.byazt.be.eb.st(this.l).st(str, true, j, i, d);
        for (zw zwVar : st3) {
            if (zwVar != null && st2 != null) {
                if (st2.st("delete_on_load", new dm.ix.st().st(zwVar).st())) {
                    try {
                        com.byazt.be.eb.st(this.l).st(str, zwVar.nr());
                    } catch (Exception unused) {
                        ax.ix("PreloadStrategyRecovery", "deleteCacheMeta error");
                    }
                }
            }
        }
        st3.size();
        return st3;
    }

    @Override // com.byazt.cz.eb
    public void st(final com.byazt.cy.ix ixVar, final zw zwVar, final Object obj, boolean z) {
        final String k = ixVar.k();
        dm.l st2 = dm.st(this.l);
        int m = st2 != null ? st2.m() : 0;
        if (z) {
            if (zwVar.ci() != 0) {
                this.st.put(new PhantomReference(obj, ix), new st(k, zwVar.nr()));
            }
        } else {
            if ((m & 2) != 2) {
                return;
            }
            try {
                if (st2.st("disable_trans_cache", new dm.ix.st().st(ixVar).st(zwVar).st())) {
                    return;
                }
            } catch (Exception unused) {
                ax.ix("PreloadStrategyRecovery", "isDisableSdkBidding error");
            }
            mi.k(new lg("PreloadStrategyRecovery-onLoad") { // from class: com.byazt.cz.l.4
                @Override // java.lang.Runnable
                public void run() {
                    if (zwVar.ci() != 0) {
                        l.this.st.put(new PhantomReference(obj, l.ix), new st(k, zwVar.nr()));
                    }
                    com.byazt.be.eb.st(l.this.l).st(ixVar, zwVar, true);
                }
            });
        }
    }

    @Override // com.byazt.cz.eb
    public void st(final zw zwVar) {
        final int sl = uh.sl(zwVar);
        mi.k(new lg("PreloadStrategyRecovery-onShow") { // from class: com.byazt.cz.l.5
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                com.byazt.be.eb st2 = com.byazt.be.eb.st(l.this.l);
                StringBuilder sb = new StringBuilder();
                sb.append(sl);
                st2.st(sb.toString(), zwVar.nr());
                System.currentTimeMillis();
            }
        });
    }

    @Override // com.byazt.cz.eb
    public void st(String str, zw zwVar) {
        com.byazt.be.eb.st(this.l).st(str, zwVar.nr());
    }
}
