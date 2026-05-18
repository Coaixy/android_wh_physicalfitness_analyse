package com.byazt.ln;

import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 402, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final LruCache<String, com.byazt.tmb.k> st = new LruCache<>(10);

    public static void ix(final zw zwVar) {
        if (l(zwVar) && com.byazt.pq.dm.k(zwVar)) {
            final String ix = zwVar.iv() != null ? zwVar.iv().ix() : "";
            com.byazt.nf.mi.st(new com.byazt.id.lg("preloadAppInfo") { // from class: com.byazt.ln.st.1
                @Override // java.lang.Runnable
                public void run() {
                    jf.st().st(zwVar, ix);
                }
            });
        }
    }

    public static boolean k(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        if (!TextUtils.isEmpty(zwVar.iv() != null ? zwVar.iv().ix() : "") && zwVar.hb() == 4 && TextUtils.isEmpty(zwVar.dq())) {
            return zwVar.or() == null || zwVar.or().ix() == 0;
        }
        return false;
    }

    public static boolean l(zw zwVar) {
        return k(zwVar) && com.byazt.pq.dm.st(zwVar) == 2;
    }

    public static void st(String str, com.byazt.tmb.k kVar) {
        if (TextUtils.isEmpty(str) || kVar == null || !kVar.mi()) {
            return;
        }
        st.put(str, kVar);
    }

    public static com.byazt.tmb.k st(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        String za = zwVar.za();
        String gi = uh.gi(zwVar);
        com.byazt.tmb.eb iv = zwVar.iv();
        return st(za + BundleUtil.UNDERLINE_TAG + gi + BundleUtil.UNDERLINE_TAG + (iv != null ? iv.ix() : null));
    }

    public static com.byazt.tmb.k st(String str) {
        com.byazt.tmb.k kVar = st.get(str);
        if (kVar == null || !kVar.mi()) {
            return null;
        }
        return kVar;
    }

    public static void st(com.byazt.tmb.st stVar) {
        List<zw> ix;
        if (stVar == null || (ix = stVar.ix()) == null || ix.isEmpty()) {
            return;
        }
        Iterator<zw> it = ix.iterator();
        while (it.hasNext()) {
            ix(it.next());
        }
    }
}
