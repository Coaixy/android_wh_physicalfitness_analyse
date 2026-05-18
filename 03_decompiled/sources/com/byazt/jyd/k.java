package com.byazt.jyd;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.np.m;
import com.byazt.orw.eb;
import com.byazt.pk.sl;
import com.byazt.pk.t;
import com.byazt.pk.v;
import com.byazt.ys.qj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2138, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static volatile k st;
    public volatile Map<Integer, qj> ix = new ConcurrentHashMap();
    public Map<String, com.byazt.np.ix> l = new ConcurrentHashMap();

    private k() {
    }

    private synchronized void ix(JSONArray jSONArray, boolean z) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    try {
                        this.l.clear();
                        com.byazt.fcy.k.ix.clear();
                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            if (!z) {
                                jSONObject.put("save_time", System.currentTimeMillis());
                            }
                            com.byazt.np.ix st2 = com.byazt.np.ix.st(jSONObject, false);
                            if (st2 != null && !TextUtils.isEmpty(st2.ut())) {
                                this.l.put(st2.ut(), st2);
                                concurrentHashMap.put(st2.ut(), jSONObject.toString());
                            }
                        }
                        st(concurrentHashMap);
                        com.byazt.fcy.k.st();
                        com.byazt.wp.st.st().st("prime_rit_count", jSONArray.length());
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized boolean l() {
        return com.byazt.wp.st.st().ix("prime_rit_count", -1) <= 0;
    }

    public static k st() {
        if (st == null) {
            synchronized (k.class) {
                try {
                    if (st == null) {
                        st = new k();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized qj st(int i) {
        qj qjVar;
        qjVar = this.ix.get(Integer.valueOf(i));
        if (qjVar == null) {
            qjVar = com.byazt.wp.st.st(i);
            this.ix.put(Integer.valueOf(i), qjVar);
        }
        return qjVar;
    }

    public synchronized void st(JSONArray jSONArray, boolean z) {
        ix(jSONArray, z);
        st(jSONArray);
    }

    private void st(final JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        eb.k(new Runnable() { // from class: com.byazt.jyd.k.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.kn.ix.st().st(jSONArray);
            }
        });
    }

    public synchronized com.byazt.np.ix st(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.byazt.np.ix ixVar = this.l.get(str);
        if (ixVar == null && (ixVar = com.byazt.np.ix.mi(st(i, str))) != null) {
            this.l.put(str, ixVar);
        }
        if (i2 == 102) {
            return ixVar;
        }
        com.byazt.np.ix st2 = com.byazt.az.k.st(ixVar, i2);
        return st2 != null ? st2 : ixVar;
    }

    public synchronized void ix() {
        Map<String, com.byazt.np.ix> map = this.l;
        if (map != null) {
            map.clear();
        }
    }

    public String st(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            arrayList.add(1);
            arrayList.add(2);
            arrayList.add(3);
            arrayList.add(5);
            arrayList.add(7);
            arrayList.add(8);
            arrayList.add(9);
            arrayList.add(10);
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String ix = st(((Integer) it.next()).intValue()).ix(str);
            if (!TextUtils.isEmpty(ix)) {
                return ix;
            }
        }
        return null;
    }

    private synchronized void st(final Map<String, String> map) {
        if (map != null) {
            if (map.size() != 0) {
                eb.k(new Runnable() { // from class: com.byazt.jyd.k.2
                    @Override // java.lang.Runnable
                    public void run() {
                        for (Map.Entry entry : map.entrySet()) {
                            try {
                                String str = (String) entry.getKey();
                                String str2 = (String) entry.getValue();
                                com.byazt.np.ix ixVar = (com.byazt.np.ix) k.this.l.get(str);
                                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && ixVar != null) {
                                    k.this.st(ixVar.by()).st(str, str2);
                                    k.this.st(ixVar);
                                }
                            } catch (Throwable th) {
                                ax.st(th);
                            }
                        }
                        map.clear();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st(com.byazt.np.ix ixVar) {
        if (ixVar != null) {
            try {
                if (ixVar.ut() != null) {
                    if (ixVar.sl()) {
                        if (t.st().st(ixVar.v())) {
                            t.st().ix(ixVar.v());
                        }
                        if (t.st().st(ixVar.m())) {
                            t.st().ix(ixVar.m());
                        }
                    } else {
                        t.st().k(ixVar.ut());
                        t.st().lg(ixVar.ut());
                    }
                    for (m mVar : ixVar.oj()) {
                        if (mVar.k()) {
                            if (sl.st().st(mVar.l())) {
                                sl.st().ix(mVar.l());
                            }
                            if (v.st().st(mVar.ix())) {
                                v.st().ix(mVar.ix());
                            }
                        } else {
                            sl.st().delete(ixVar.ut(), mVar.f());
                            v.st().delete(ixVar.ut(), mVar.f());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
