package com.byazt.de;

import com.byazt.mjm.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 162, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static volatile ix l;
    public final Map<String, com.byazt.sa.k> ix = new ConcurrentHashMap();
    public v st;

    private ix() {
    }

    public static ix st() {
        if (l == null) {
            synchronized (ix.class) {
                try {
                    if (l == null) {
                        l = new ix();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public synchronized Map<String, com.byazt.sa.k> ix() {
        return this.ix;
    }

    public Collection<com.byazt.sa.k> l() {
        return this.ix.values();
    }

    private com.byazt.sa.k ix(String str) {
        if (str == null) {
            return null;
        }
        return this.ix.get(str);
    }

    private com.byazt.sa.k l(String str) {
        return MediationConstant.ADN_PANGLE.equalsIgnoreCase(str) ? new com.byazt.gs.st() : new k();
    }

    public com.byazt.sa.k st(String str, v vVar) {
        this.st = vVar;
        return st(str);
    }

    public synchronized com.byazt.sa.k st(String str) {
        com.byazt.sa.k ix;
        v vVar;
        try {
            ix = ix(str);
            if (ix == null) {
                com.byazt.np.st st = com.byazt.cm.ix.ix().st(str);
                if (st == null && (vVar = this.st) != null) {
                    st = new com.byazt.np.st(vVar.eb(), this.st.l(), this.st.k());
                    this.st = null;
                }
                if (st != null && !st.eb()) {
                    ix = l(str);
                }
                if (ix != null) {
                    st(str, ix);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return ix;
    }

    private void st(String str, com.byazt.sa.k kVar) {
        if (str == null) {
            return;
        }
        this.ix.put(str, kVar);
    }
}
