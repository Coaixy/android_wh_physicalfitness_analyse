package com.byazt.yd;

import android.text.TextUtils;
import com.byazt.be.mi;
import com.byazt.iv.uh;
import com.byazt.tmb.dm;
import com.byazt.tmb.ds;
import com.byazt.tmb.zw;
import com.byazt.xo.lg;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 744, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public volatile mi v;
    public static ConcurrentHashMap<String, ix> mi = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, List<String>> dm = new ConcurrentHashMap<>();
    public static ReferenceQueue<Object> lg = new ReferenceQueue<>();
    public static Map<Object, ix> m = new ConcurrentHashMap();

    private void eb() {
        if (re() != 3) {
            return;
        }
        try {
            for (Reference<? extends Object> poll = lg.poll(); poll != null; poll = lg.poll()) {
                ix ixVar = m.get(poll);
                if (ixVar != null) {
                    st(ixVar.l, ixVar.st);
                }
                m.remove(poll);
            }
        } catch (Exception unused) {
        }
    }

    private void k() {
        long currentTimeMillis = System.currentTimeMillis();
        this.v = new mi(3);
        com.byazt.uk.st.st("lqmt", "NewCache 初始化耗时: " + (System.currentTimeMillis() - currentTimeMillis));
    }

    private static int re() {
        if (dm.st() == null) {
            return 1;
        }
        return dm.st().k();
    }

    @Override // com.byazt.yd.st
    public void ix() {
        if (this.v == null) {
            synchronized (this) {
                try {
                    if (this.v == null) {
                        k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.byazt.yd.st
    public void l() {
        if (this.v == null) {
            ix();
        }
        if (this.v != null) {
            this.v.st();
        }
    }

    @Override // com.byazt.yd.st
    public void st(final ds dsVar, com.byazt.cy.ix ixVar, boolean z) {
        if (ixVar == null || dsVar == null || dsVar.st() == null) {
            return;
        }
        if (this.v == null) {
            ix();
        }
        try {
            final String k = ixVar.k();
            com.byazt.uk.st.st("lqmt", "saveCache start >>  rit: " + k + "  isUsing: " + z);
            final zw st = dsVar.st();
            String kr2 = st.kr();
            String ix = ix(k, kr2);
            if (mi.contains(ix)) {
                return;
            }
            com.byazt.uk.st.st("lqmt", "save-updateMemoryRecord start >>  rit: " + k + "  reqId: " + kr2);
            st(ix, k, kr2, z ? 2 : 1);
            st(new Runnable() { // from class: com.byazt.yd.l.1
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    l.this.v.st(k, new mi.ix(com.byazt.hd.st.ix(dsVar.ix().l().toString()), st.ci(), 1000 * st.sn(), st.kr()), false, uh.f(st), st.sw());
                    com.byazt.uk.st.st("lqmt", "saveMeta >>  rit: " + k + " saveDb cost: " + (System.currentTimeMillis() - currentTimeMillis));
                }
            });
        } catch (Throwable unused) {
        }
    }

    private String ix(String str, String str2) {
        return str + str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // com.byazt.yd.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(com.byazt.xo.mi r10, final java.lang.String r11, com.byazt.yd.st.InterfaceC0316st r12, com.byazt.yd.eb r13) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yd.l.st(com.byazt.xo.mi, java.lang.String, com.byazt.yd.st$st, com.byazt.yd.eb):void");
    }

    @Override // com.byazt.yd.st
    public void st(com.byazt.zk.k<lg, com.byazt.xo.mi> kVar, final zw zwVar, com.byazt.cy.ix ixVar, boolean z) {
        final String k;
        String kr2;
        String ix;
        if (zwVar == null || ixVar == null) {
            return;
        }
        if (this.v == null) {
            ix();
        }
        try {
            com.byazt.uk.st.st("lqmt", "removeCache>> start ");
            k = ixVar.k();
            kr2 = zwVar.kr();
            ix = ix(k, kr2);
        } catch (Throwable unused) {
        }
        if (this.eb.get()) {
            com.byazt.uk.st.st("lqmt", "removeCache-mIsRemoveCacheAd: true");
            return;
        }
        this.eb.set(true);
        st(ix, k, kr2, 3);
        com.byazt.uk.st.st("lqmt", "removeCache-updateMemoryRecord: 完成");
        st(new Runnable() { // from class: com.byazt.yd.l.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    l.this.v.st(k, zwVar.kr());
                    com.byazt.uk.st.st("lqmt", "removeCache-deleteCacheMeta  rit: " + k + "  cost: " + (System.currentTimeMillis() - currentTimeMillis));
                } catch (Throwable unused2) {
                }
            }
        });
        if (kVar != null) {
            kVar.st();
        }
    }

    @Override // com.byazt.yd.st
    public void st(String str, zw zwVar) {
        if (this.v == null) {
            ix();
        }
        if (this.v != null) {
            this.v.st(str, zwVar.kr());
        }
    }

    @Override // com.byazt.yd.st
    public void st(String str, String str2, boolean z, boolean z2, Object obj) {
        if (re() != 3 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z2 && z) {
            st(obj, str, str2);
        } else {
            st(str, str2);
        }
    }

    private void st(final Runnable runnable) {
        if (com.byazt.nf.mi.st()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("") { // from class: com.byazt.yd.l.4
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            });
        } else {
            runnable.run();
        }
    }

    private List<String> st(String str) {
        List<String> list = dm.get(str);
        StringBuilder sb = new StringBuilder("getUsedReqIdList: list : ");
        sb.append(list == null ? 0 : list.size());
        com.byazt.uk.st.st("lqmt", sb.toString());
        return list;
    }

    private void st(String str, String str2, String str3, int i) {
        int re = re();
        com.byazt.uk.st.st("lqmt", "updateMemoryRecord>> start rit: " + str2 + ", status: " + i + ", cacheStrategyType: " + re);
        if (re != 3) {
            return;
        }
        mi.put(str, new ix(str3, i, str2));
        if (i <= 1) {
            com.byazt.uk.st.st("lqmt", "updateMemoryRecord>> :status <= CACHE_STATUS_NOUSE");
            return;
        }
        List<String> list = dm.get(str2);
        StringBuilder sb = new StringBuilder("updateMemoryRecord>>: list1 : ");
        sb.append(list == null ? 0 : list.size());
        com.byazt.uk.st.st("lqmt", sb.toString());
        if (list == null) {
            list = new CopyOnWriteArrayList<>();
            list.add(str3);
        } else if (list.contains(str3)) {
            return;
        } else {
            list.add(str3);
        }
        com.byazt.uk.st.st("lqmt", "updateMemoryRecord>>: list2 : " + list.size());
        dm.put(str2, list);
    }

    private void st(Object obj, String str, String str2) {
        try {
            ix ixVar = mi.get(ix(str, str2));
            if (ixVar != null && obj != null) {
                PhantomReference phantomReference = new PhantomReference(obj, lg);
                com.byazt.uk.st.st("lqmt", ixVar.l + "，uuid：" + ixVar.st + " watching");
                m.put(phantomReference, ixVar);
            }
        } catch (Exception unused) {
        }
    }

    private void st(String str, String str2) {
        mi.remove(ix(str, str2));
        List<String> list = dm.get(str);
        StringBuilder sb = new StringBuilder("checkCaches>>: list1 : ");
        sb.append(list == null ? 0 : list.size());
        com.byazt.uk.st.st("lqmt", sb.toString());
        if (list == null) {
            return;
        }
        com.byazt.uk.st.st("lqmt", "checkCaches>>: rmCache : " + str2);
        list.remove(str2);
        dm.put(str, list);
    }
}
