package com.byazt.bo;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.rf.k;
import com.byazt.tmb.vz;
import com.byazt.xn.eb;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 481, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static volatile ix st;

    public interface st {
    }

    private void ix(String str, String str2, String str3, String str4, String str5) {
        com.byazt.bo.st stVar = new com.byazt.bo.st();
        stVar.l(str).eb(str3).k(str4).ix(str2).st(str5).st(Long.valueOf(System.currentTimeMillis()));
        l.st().st(stVar, false);
        ix();
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(vz vzVar, String str, String str2) {
        if (vzVar == null) {
            return;
        }
        if (TextUtils.isEmpty(vzVar.st())) {
            ax.k("UGTemplateManager", "save ugen template error : tmpId is empty");
            return;
        }
        final String str3 = str2 + BundleUtil.UNDERLINE_TAG + vzVar.st();
        final String l = vzVar.l();
        final String ix = vzVar.ix();
        final String k = vzVar.k();
        if (TextUtils.isEmpty(str) && str2.equals("ad")) {
            str = dm.iy().i();
        }
        final String str4 = str;
        mi.st(new lg("saveUGenTemplate") { // from class: com.byazt.bo.ix.1
            @Override // java.lang.Runnable
            public void run() {
                ix.this.st(str3, l, ix, k, str4);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        int jm = jf.ix().jm();
        if (jm <= 0) {
            jm = 100;
        }
        List<com.byazt.bo.st> ix = l.st().ix();
        if (ix == null || ix.isEmpty() || jm >= ix.size()) {
            if (ix != null) {
                ix.size();
                return;
            }
            return;
        }
        int size = (int) (ix.size() - (jm * 0.75f));
        if (size <= 0) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.byazt.bo.st stVar : ix) {
            treeMap.put(stVar.k(), stVar);
        }
        HashSet hashSet = new HashSet();
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                com.byazt.bo.st stVar2 = (com.byazt.bo.st) entry.getValue();
                if (stVar2 != null) {
                    hashSet.add(stVar2.st());
                }
            }
        }
        st(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, String str2, String str3, String str4, String str5) {
        if (st(str, str3) != null) {
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                return;
            }
            ix(str2, str3, str5, str4, str);
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            st(str2, str, str3, str5, (st) null);
        } else {
            ix(str2, str3, str5, str4, str);
        }
    }

    private void st(final String str, final String str2, final String str3, final String str4, final st stVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        com.byazt.rf.l l = eb.st().ix().l();
        l.st(str);
        l.st(new com.byazt.ng.st() { // from class: com.byazt.bo.ix.2
            @Override // com.byazt.ng.st
            public void st(k kVar, com.byazt.kf.ix ixVar) {
                if (ixVar != null && ixVar.lg()) {
                    String eb = ixVar.eb();
                    if (TextUtils.isEmpty(eb)) {
                        return;
                    }
                    l.st().st(new com.byazt.bo.st().st(str2).ix(str3).l(str).eb(str4).k(eb).st(Long.valueOf(System.currentTimeMillis())), false);
                    ix.this.ix();
                    if (stVar != null) {
                        try {
                            new JSONObject(eb);
                        } catch (JSONException unused) {
                        }
                    }
                }
            }

            @Override // com.byazt.ng.st
            public void st(k kVar, IOException iOException) {
                if (stVar != null) {
                    iOException.getMessage();
                }
            }
        });
    }

    public Set<com.byazt.bo.st> st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return l.st().st(str);
    }

    public String st(String str, String str2, String str3) {
        com.byazt.bo.st st2 = st(str + BundleUtil.UNDERLINE_TAG + str2, str3);
        if (st2 == null) {
            return null;
        }
        st(st2);
        return st2.eb();
    }

    private com.byazt.bo.st st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return l.st().st(str, str2);
    }

    private void st(final com.byazt.bo.st stVar) {
        stVar.st(Long.valueOf(System.currentTimeMillis()));
        mi.st(new lg("updateTmplTime") { // from class: com.byazt.bo.ix.3
            @Override // java.lang.Runnable
            public void run() {
                l.st().st(stVar, true);
            }
        }, 10);
    }

    public void st(Set<String> set) {
        try {
            l.st().st(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
