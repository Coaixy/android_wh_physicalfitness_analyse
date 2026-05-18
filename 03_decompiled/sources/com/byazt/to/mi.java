package com.byazt.to;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.id.lg;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 669, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static volatile mi st;
    public AtomicBoolean ix = new AtomicBoolean(false);

    public interface st {
        void ix();

        void st();
    }

    private mi() {
    }

    private JSONObject l(String str) {
        com.byazt.cb.l l = com.byazt.cb.st.st().l();
        if (l == null) {
            return null;
        }
        com.byazt.rf.l eb = l.eb();
        eb.st(str);
        com.byazt.kf.ix st2 = eb.st();
        if (st2 != null) {
            try {
                if (st2.lg() && st2.eb() != null) {
                    return new JSONObject(st2.eb());
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return null;
    }

    public Set<com.byazt.oq.ix> ix(String str) {
        return re.st().ix(str);
    }

    private void ix() {
        if (com.byazt.cb.st.st().l() == null) {
            return;
        }
        int st2 = com.byazt.cb.st.st().l().st();
        if (st2 <= 0) {
            st2 = 100;
        }
        List<com.byazt.oq.ix> ix = re.st().ix();
        if (ix == null || ix.isEmpty() || st2 >= ix.size()) {
            if (ix != null) {
                ix.size();
                return;
            }
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.byazt.oq.ix ixVar : ix) {
            treeMap.put(ixVar.mi(), ixVar);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (ix.size() - (st2 * 0.75f));
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                ((Long) entry.getKey()).longValue();
                com.byazt.oq.ix ixVar2 = (com.byazt.oq.ix) entry.getValue();
                if (ixVar2 != null) {
                    hashSet.add(ixVar2.ix());
                }
            }
        }
        st(hashSet);
        this.ix.set(false);
    }

    public static mi st() {
        if (st == null) {
            synchronized (mi.class) {
                try {
                    if (st == null) {
                        st = new mi();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public com.byazt.oq.ix st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return re.st().st(str);
    }

    private JSONObject st(String str, st stVar) {
        if (com.byazt.cb.st.st().l() == null) {
            stVar.ix();
            return null;
        }
        com.byazt.rf.l eb = com.byazt.cb.st.st().l().eb();
        eb.st(str);
        com.byazt.kf.ix st2 = eb.st();
        if (st2 != null) {
            try {
                if (st2.lg() && st2.eb() != null) {
                    return new JSONObject(st2.eb());
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
        stVar.ix();
        return null;
    }

    private void ix(String str, String str2, String str3, String str4, String str5, String str6) {
        re.st().st(new com.byazt.oq.ix().st(str).ix(str2).l(str3).k(str4).eb(str5).re(str6).st(Long.valueOf(System.currentTimeMillis())), false);
        ix();
    }

    public void st(com.byazt.oq.k kVar, String str) {
        String str2;
        if (kVar == null) {
            ax.k("TmplDiffManager", "saveTemplate error: tplInfo == null");
            return;
        }
        final String str3 = kVar.st;
        final String str4 = kVar.l;
        final String str5 = kVar.ix;
        final String str6 = kVar.k;
        final String str7 = kVar.eb;
        if (com.byazt.cb.st.st().l() != null) {
            str2 = com.byazt.cb.st.st().l().re();
        } else {
            str2 = "";
        }
        final String str8 = TextUtils.isEmpty(str) ? str2 : str;
        if (TextUtils.isEmpty(str3)) {
            ax.k("TmplDiffManager", "saveTemplate error:tmpId is empty");
        } else {
            com.byazt.qh.eb.st(new lg("saveTemplate") { // from class: com.byazt.to.mi.1
                @Override // java.lang.Runnable
                public void run() {
                    mi.this.st(str3, str4, str5, str6, str7, str8);
                }
            }, 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st(String str, String str2, String str3, String str4, String str5, String str6) {
        if (st(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                ix(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4)) {
            st(str2, str6, str);
        } else if (TextUtils.isEmpty(str3)) {
            st(str2, str6, str);
        } else {
            ix(str6, str, str3, str2, str4, str5);
        }
        boolean st2 = dm.st(str5);
        if (!ix.eb() || st2) {
            eb.ix().st(true);
        }
    }

    private void st(String str, String str2, String str3) {
        JSONObject l;
        if (TextUtils.isEmpty(str) || (l = l(str)) == null) {
            return;
        }
        String optString = l.optString("md5");
        String optString2 = l.optString("version");
        String optString3 = l.optString("data");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3)) {
            return;
        }
        com.byazt.oq.ix st2 = new com.byazt.oq.ix().st(str2).ix(str3).l(optString).k(str).eb(optString3).re(optString2).st(Long.valueOf(System.currentTimeMillis()));
        re.st().st(st2, false);
        ix();
        if (dm.st(optString2)) {
            st2.re(optString2);
            eb.ix().st(true);
        }
    }

    public void st(com.byazt.oq.k kVar, st stVar) {
        st(kVar, kVar.ix(), stVar);
    }

    public void st(com.byazt.oq.k kVar, String str, final st stVar) {
        String str2;
        if (stVar == null) {
            return;
        }
        if (kVar == null) {
            ax.k("TmplDiffManager", "saveTemplate error: tplInfo == null");
            stVar.ix();
            return;
        }
        final String str3 = kVar.st;
        final String str4 = kVar.l;
        final String str5 = kVar.ix;
        final String str6 = kVar.k;
        final String str7 = kVar.eb;
        if (com.byazt.cb.st.st().l() != null) {
            str2 = com.byazt.cb.st.st().l().re();
        } else {
            str2 = "";
        }
        final String str8 = TextUtils.isEmpty(str) ? str2 : str;
        if (TextUtils.isEmpty(str3)) {
            ax.k("TmplDiffManager", "saveTemplate error:tmpId is empty");
            stVar.ix();
        } else {
            com.byazt.qh.eb.st(new lg("saveTemplate") { // from class: com.byazt.to.mi.2
                @Override // java.lang.Runnable
                public void run() {
                    mi.this.st(str3, str4, str5, str6, str7, str8, stVar);
                }
            }, 10);
        }
    }

    public synchronized void st(String str, String str2, String str3, String str4, String str5, String str6, st stVar) {
        try {
            if (st(str) != null) {
                if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                    ix(str6, str, str3, str2, str4, str5);
                    stVar.st();
                }
                stVar.st();
                return;
            }
            if (TextUtils.isEmpty(str4)) {
                st(str2, str6, str, stVar);
            } else if (TextUtils.isEmpty(str3)) {
                st(str2, str6, str, stVar);
            } else {
                ix(str6, str, str3, str2, str4, str5);
                stVar.st();
            }
            boolean st2 = dm.st(str5);
            if (!ix.eb() || st2) {
                eb.ix().st(true);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void st(String str, String str2, String str3, st stVar) {
        if (TextUtils.isEmpty(str)) {
            stVar.ix();
            return;
        }
        JSONObject st2 = st(str, stVar);
        if (st2 != null) {
            String optString = st2.optString("md5");
            String optString2 = st2.optString("version");
            String optString3 = st2.optString("data");
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
                com.byazt.oq.ix st3 = new com.byazt.oq.ix().st(str2).ix(str3).l(optString).k(str).eb(optString3).re(optString2).st(Long.valueOf(System.currentTimeMillis()));
                if (st3 != null && com.byazt.cb.st.st().ix() != null) {
                    if (TextUtils.isEmpty(st3.ix())) {
                        stVar.ix();
                        return;
                    }
                    re.st().st(st3, false);
                    ix();
                    if (dm.st(optString2)) {
                        st3.re(optString2);
                        eb.ix().st(true);
                    }
                    stVar.st();
                    return;
                }
                stVar.ix();
                return;
            }
            stVar.ix();
        }
    }

    public void st(Set<String> set) {
        try {
            re.st().st(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
