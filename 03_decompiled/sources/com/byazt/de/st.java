package com.byazt.de;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 162, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public com.byazt.epo.ix l;
    public boolean mi;
    public boolean re;
    public static final com.byazt.epo.st k = new com.byazt.epo.st();
    public static Map<String, Pair<Boolean, String>> eb = new ConcurrentHashMap();
    public static final Map<String, Boolean> dm = new ConcurrentHashMap();
    public final AtomicBoolean st = new AtomicBoolean(false);
    public final AtomicBoolean ix = new AtomicBoolean(false);

    public static st ix() {
        return new st();
    }

    public static com.byazt.epo.st k() {
        return k;
    }

    public static synchronized void l() {
        synchronized (st.class) {
            com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.de.st.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "------------------ GroMore 支持ADN初始化信息 start ---------------------");
                    for (Map.Entry entry : st.eb.entrySet()) {
                        if (entry.getValue() != null) {
                            if (!((Boolean) ((Pair) entry.getValue()).first).booleanValue()) {
                                com.byazt.orw.ix.k("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 初始化失败 " + ((String) ((Pair) entry.getValue()).second));
                            } else if (com.byazt.cm.ix.ix().l((String) entry.getKey())) {
                                com.byazt.orw.ix.k("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 自定义ADN调用初始化方法成功，请开发者确保接入的自定义ADN初始化结果");
                            } else {
                                com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 初始化成功");
                            }
                        }
                    }
                    com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "------------------ GroMore 支持ADN初始化信息 end ---------------------");
                }
            });
        }
    }

    public static void st(String str, Pair<Boolean, String> pair) {
        eb.put(str, pair);
    }

    public void eb() {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.de.st.4
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.epo.ix ixVar = st.this.l;
                if (ixVar != null) {
                    ixVar.st();
                }
            }
        });
    }

    public void re() {
        if (!this.re && this.mi && this.st.get() && this.ix.get()) {
            com.byazt.eex.st.st();
            l();
        }
    }

    public static Map<String, Object> ix(Map<String, Object> map, String str) {
        return k.ix(com.byazt.cm.ix.getContext(), map, str);
    }

    public static int st() {
        return eb.size();
    }

    public static final synchronized boolean l(String str, boolean z) {
        synchronized (st.class) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (z) {
                        str = str + "_pl";
                    }
                    Boolean bool = dm.get(str);
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String st(Map<String, Object> map, String str) {
        return k.st(com.byazt.cm.ix.getContext(), map, str);
    }

    public void ix(Map<String, com.byazt.np.st> map) {
        if (map == null) {
            return;
        }
        com.byazt.np.st remove = map.remove(MediationConstant.ADN_MINTEGRAL);
        final ArrayList arrayList = new ArrayList();
        if (remove != null) {
            arrayList.add(remove);
        }
        Runnable runnable = new Runnable() { // from class: com.byazt.de.st.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    new com.byazt.foz.st((com.byazt.np.st) it.next()).k();
                }
                st.this.st.set(true);
                st.this.re();
            }
        };
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            com.byazt.orw.eb.l(runnable);
        }
    }

    public static com.byazt.bx.st st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return k.st(str);
    }

    public void st(Map<String, com.byazt.np.st> map) {
        com.byazt.np.st remove;
        if (map == null || (remove = map.remove(MediationConstant.ADN_GDT)) == null) {
            return;
        }
        new com.byazt.foz.st(remove).k();
    }

    public void st(final Context context, Map<String, com.byazt.np.st> map) {
        if (map == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Iterator<Map.Entry<String, com.byazt.np.st>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            com.byazt.np.st value = it.next().getValue();
            if (value != null) {
                if (value.eb()) {
                    arrayList.add(value);
                } else {
                    arrayList2.add(value);
                }
            }
        }
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.de.st.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    new com.byazt.foz.st((com.byazt.np.st) it2.next()).k();
                }
                com.byazt.eex.ix.st(context, (List<com.byazt.np.st>) arrayList);
                st.this.ix.set(true);
                st.this.re();
            }
        });
    }

    public static final synchronized void ix(String str, boolean z) {
        synchronized (st.class) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (z) {
                        str = str + "_pl";
                    }
                    dm.put(str, Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void st(Context context, boolean z, boolean z2, com.byazt.epo.ix ixVar) {
        this.l = ixVar;
        this.st.set(false);
        this.ix.set(false);
        this.re = z;
        this.mi = z2;
        st(context);
    }

    public void st(Context context) {
        Map<String, com.byazt.np.st> l = com.byazt.jyd.l.st().l();
        st(l);
        eb();
        ix(l);
        st(context, l);
    }

    public static void st(String str, boolean z) {
        com.byazt.np.st st;
        if (TextUtils.isEmpty(str) || TextUtils.equals(MediationConstant.ADN_PANGLE, str) || l(str, z) || (st = com.byazt.cm.ix.ix().st(str)) == null) {
            return;
        }
        final com.byazt.foz.st stVar = new com.byazt.foz.st(st);
        if ((TextUtils.equals(MediationConstant.ADN_MINTEGRAL, str) || TextUtils.equals(MediationConstant.ADN_KLEVIN, str)) && !com.byazt.orw.eb.eb()) {
            com.byazt.orw.eb.ix(new Runnable() { // from class: com.byazt.de.st.5
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.foz.st.this.k();
                }
            });
        } else {
            stVar.k();
        }
    }
}
