package com.byazt.tcp;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hv.dm;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.nf.sl;
import com.byazt.vl.ax;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 500, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static boolean eb(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }

    public static void k(String str) {
        if (eb(str)) {
            st(((com.byazt.hh.st) com.byazt.zx.l.st("adapter_dex")).getDexPluginStrategy(str));
        }
    }

    public static Function<SparseArray<Object>, Object> l(String str) {
        com.byazt.hh.l dexPluginStrategy = ((com.byazt.hh.st) com.byazt.zx.l.st("adapter_dex")).getDexPluginStrategy(str);
        if (dexPluginStrategy != null) {
            return dexPluginStrategy.getInitBridge();
        }
        return null;
    }

    private static Function<SparseArray<Object>, Object> re(String str) {
        com.byazt.hh.l dexPluginStrategy = ((com.byazt.hh.st) com.byazt.zx.l.st("adapter_dex")).getDexPluginStrategy(str);
        if (dexPluginStrategy != null && com.byazt.hh.eb.st(str)) {
            return dexPluginStrategy.getManager();
        }
        return null;
    }

    public static Object st(String str, String str2) {
        Map<String, Map<String, Object>> adnStatusMap;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            com.byazt.hh.st stVar = (com.byazt.hh.st) com.byazt.zx.l.st("adapter_dex");
            if (stVar != null && (adnStatusMap = stVar.getAdnStatusMap()) != null && adnStatusMap.get(str) != null) {
                return adnStatusMap.get(str).get(str2);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Function<SparseArray<Object>, Object> ix(String str) {
        Function<SparseArray<Object>, Object> re = re(str);
        if (re == null) {
            return null;
        }
        try {
            return (Function) re.apply(com.byazt.kz.k.st().st(10000).st(Function.class).ix());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l() {
        boolean z;
        try {
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        if (!com.byazt.hh.eb.ix()) {
            com.byazt.hh.eb.st("dex_status", 3);
            return false;
        }
        if (!dm.iy().vr()) {
            com.byazt.hh.eb.st("dex_status", 3);
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        sl.st();
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        long currentTimeMillis3 = System.currentTimeMillis();
        if (!sl.mi("com.byted.mixed")) {
            com.byazt.hh.eb.st("dex_status", 3);
            return false;
        }
        z = sl.eb("com.byted.mixed");
        try {
            ax.st().st(currentTimeMillis2, System.currentTimeMillis() - currentTimeMillis3, 1, 1);
            return z;
        } catch (Throwable th2) {
            th = th2;
            try {
                ax.st().st(0L, 0L, -1, 1);
                com.byazt.hd.ax.st(th);
                com.byazt.hh.eb.st("dex_status", z ? 2 : 3);
                return false;
            } finally {
                com.byazt.hh.eb.st("dex_status", z ? 2 : 3);
            }
        }
    }

    public static void st(Map<String, Object> map) {
        com.byazt.hh.st stVar;
        Set<String> adnKeySet;
        if (map == null || (adnKeySet = (stVar = (com.byazt.hh.st) com.byazt.zx.l.st("adapter_dex")).getAdnKeySet()) == null) {
            return;
        }
        Iterator<String> it = adnKeySet.iterator();
        while (it.hasNext()) {
            com.byazt.hh.l dexPluginStrategy = stVar.getDexPluginStrategy(it.next());
            if (dexPluginStrategy != null && !TextUtils.isEmpty(dexPluginStrategy.getUnSupportVersion())) {
                map.put("unsupported_" + dexPluginStrategy.getAdnName() + "_version", dexPluginStrategy.getUnSupportVersion());
                dexPluginStrategy.saveUnSupportVersion(null);
            }
        }
    }

    public static boolean st(String str) {
        return (str == null || re(str) == null) ? false : true;
    }

    private static Function<SparseArray<Object>, Object> st(String str, int i) {
        Function<SparseArray<Object>, Object> re = re(str);
        if (re == null) {
            return null;
        }
        try {
            return (Function) re.apply(com.byazt.kz.k.st().st(i).st(Function.class).ix());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Function<SparseArray<Object>, Object> st(String str, int i, int i2) {
        try {
            switch (i) {
                case 1:
                    return st(str, 20001);
                case 2:
                    return st(str, 20004);
                case 3:
                    return st(str, 20007);
                case 4:
                case 6:
                default:
                    return null;
                case 5:
                    if (i2 == 4) {
                        return st(str, 20005);
                    }
                    if (i2 == 3) {
                        return st(str, 20001);
                    }
                    if (i2 == 5) {
                        return st(str, 20002);
                    }
                    return st(str, 20005);
                case 7:
                    return st(str, 20006);
                case 8:
                    return st(str, 20003);
                case 9:
                    return st(str, 20002);
                case 10:
                    if (i2 == 1) {
                        return st(str, 20004);
                    }
                    if (i2 == 2) {
                        return st(str, 20003);
                    }
                    return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void st() {
        if (dm.iy().vr() && com.byazt.hh.eb.eb() == 1) {
            mi.ix(new lg("loadDexpl") { // from class: com.byazt.tcp.eb.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.hh.st stVar;
                    boolean z;
                    try {
                        if (!eb.l() || (stVar = (com.byazt.hh.st) com.byazt.zx.l.st("adapter_dex")) == null) {
                            return;
                        }
                        Iterator<Map.Entry<String, com.byazt.np.st>> it = com.byazt.jyd.l.st().l().entrySet().iterator();
                        while (it.hasNext()) {
                            com.byazt.np.st value = it.next().getValue();
                            if (value != null) {
                                if (!value.eb()) {
                                    String st = value.st();
                                    com.byazt.hh.l dexPluginStrategy = stVar.getDexPluginStrategy(st);
                                    if (dexPluginStrategy != null && TextUtils.isEmpty(dexPluginStrategy.getAdnVersion())) {
                                    }
                                    if (!stVar.getAndUpdateInitStatus(st) && com.byazt.hh.eb.st(st)) {
                                        long currentTimeMillis = System.currentTimeMillis();
                                        eb.k(st);
                                        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                                        if (dexPluginStrategy == null || dexPluginStrategy.getInitBridge() == null) {
                                            z = false;
                                        } else {
                                            com.byazt.foz.st stVar2 = new com.byazt.foz.st(value);
                                            stVar2.l = true;
                                            stVar2.k();
                                            z = true;
                                        }
                                        ax.st().st(0L, currentTimeMillis2, z ? 1 : -1, 2);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        com.byazt.hd.ax.st(th);
                    }
                }
            });
        }
    }

    public static void st(final Runnable runnable) {
        if (com.byazt.hh.eb.eb() == 2) {
            com.byazt.nf.mi.k(new lg("") { // from class: com.byazt.tcp.eb.2
                @Override // java.lang.Runnable
                public void run() {
                    eb.l();
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            });
        } else if (runnable != null) {
            runnable.run();
        }
    }

    private static void st(com.byazt.hh.l lVar) {
        JSONObject optJSONObject;
        Class<?> cls;
        try {
            if (com.byazt.hh.eb.l() && lVar != null && lVar.getInitBridge() == null) {
                String adnName = lVar.getAdnName();
                if (TextUtils.isEmpty(adnName)) {
                    return;
                }
                String className = lVar.getClassName();
                if (TextUtils.isEmpty(className)) {
                    return;
                }
                String adnVersionListKey = lVar.getAdnVersionListKey();
                if (TextUtils.isEmpty(adnVersionListKey)) {
                    return;
                }
                String adnVersion = lVar.getAdnVersion();
                if (TextUtils.isEmpty(adnVersion)) {
                    com.byazt.hh.eb.st(adnName, "dex_status", 100);
                    return;
                }
                JSONObject re = sl.re("com.byted.mixed");
                if (re != null) {
                    if (re.has("adn_version") && (optJSONObject = re.optJSONObject("adn_version")) != null && optJSONObject.has(adnVersionListKey)) {
                        JSONArray jSONArray = optJSONObject.getJSONArray(adnVersionListKey);
                        if (jSONArray.length() > 0) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                if (TextUtils.equals(jSONArray.getString(i), adnVersion)) {
                                    if (re.has(className)) {
                                        String optString = re.optString(className);
                                        if (TextUtils.isEmpty(optString)) {
                                            return;
                                        }
                                        try {
                                            if (com.byazt.hh.eb.l()) {
                                                cls = sl.dm("com.byted.mixed").loadClass(optString);
                                            } else {
                                                cls = Class.forName(optString);
                                            }
                                            Object newInstance = cls.newInstance();
                                            if (newInstance instanceof Function) {
                                                lVar.saveManager((Function) newInstance);
                                                com.byazt.hh.eb.st(adnName, "dex_status", 500);
                                                return;
                                            }
                                            return;
                                        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                                            com.byazt.hh.eb.st(adnName, "dex_status", 400);
                                            return;
                                        }
                                    }
                                    return;
                                }
                            }
                            com.byazt.hh.eb.st(adnName, "dex_status", 300);
                            lVar.saveUnSupportVersion(adnVersion);
                            return;
                        }
                        return;
                    }
                    return;
                }
                com.byazt.hh.eb.st(adnName, "dex_status", 200);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }
}
