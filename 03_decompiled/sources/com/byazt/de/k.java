package com.byazt.de;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.adapter.ks.BuildConfig;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 162, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends com.byazt.ls.k implements com.byazt.sa.k {
    public Function<SparseArray<Object>, Object> eb;
    public Function<SparseArray<Object>, Object> ix;
    public String l;
    public com.byazt.mjm.l re;
    public l st;
    public List<com.byazt.sa.l> k = new CopyOnWriteArrayList();
    public long mi = 0;
    public int dm = 0;

    public k() {
        l st = l.st(com.byazt.cm.st.v().y());
        this.st = st;
        this.ix = st.st();
    }

    public static String ix(String str) {
        str.hashCode();
        switch (str) {
            case "sigmob":
                return "a.b.c.d.e.f.sob.SobFunction";
            case "xiaomi":
                return "a.b.c.d.e.f.xmi.XmiFunction";
            case "ks":
                return "a.b.c.d.e.f.kou.KouFunction";
            case "gdt":
                return "a.b.c.d.e.f.gng.GngFunction";
            case "admob":
                return "a.b.c.d.e.f.aob.AobFunction";
            case "baidu":
                return "a.b.c.d.e.f.bdu.BduFunction";
            case "unity":
                return "a.b.c.d.e.f.uty.UtyFunction";
            case "mintegral":
                return "a.b.c.d.e.f.mal.MalFunction";
            default:
                return null;
        }
    }

    private int lg() {
        com.byazt.gs.l ix = com.byazt.cm.st.v().ix();
        if (ix != null) {
            return ix.qj();
        }
        return 0;
    }

    private void m() {
        com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", dm() + "版本号：" + ix() + " , 聚合版本号：" + com.byazt.ra.ix.l());
    }

    private void sl() {
        Iterator<com.byazt.sa.l> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().st();
        }
        this.k.clear();
    }

    private void v() {
        String l = com.byazt.ra.ix.l();
        if (TextUtils.isEmpty(st())) {
            com.byazt.orw.ix.k("TTMediationSDK_SDK_Init", dm() + "版本号：" + ix() + " , ***" + dm() + "Adapter未接入，请检查***, 聚合版本号：" + l);
            return;
        }
        com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", dm() + "版本号：" + ix() + " , " + dm() + "Adapter版本号：" + st() + " , 聚合版本号：" + l);
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8122) {
            this.eb = (Function) pluginValueSet.objectValue(AVMDLDataLoader.KeyIsLiveContainerString, Function.class);
            sl();
        } else if (i == 8123) {
            SparseArray sparseArray = (SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class);
            if (sparseArray == null) {
                sparseArray = (SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class);
            }
            if (sparseArray == null) {
                sparseArray = (SparseArray) pluginValueSet.objectValue(8022, SparseArray.class);
            }
            if (sparseArray != null) {
                PluginValueSet ix = com.byazt.n.st.st((SparseArray<Object>) sparseArray).ix();
                st(new com.byazt.rc.st(ix.intValue(-999900), ix.stringValue(-999901)));
                return null;
            }
        } else if (i == 8212) {
            if (this.re != null) {
                this.re.st(pluginValueSet.intValue(8095));
            }
        } else if (i == 8266) {
            this.eb = (Function) pluginValueSet.objectValue(AVMDLDataLoader.KeyIsLiveContainerString, Function.class);
        } else if (i == 8270) {
            this.dm = pluginValueSet.intValue(8557);
            this.mi = pluginValueSet.longValue(8556) - pluginValueSet.longValue(8555);
        }
        return null;
    }

    public String dm() {
        return this.l;
    }

    @Override // com.byazt.sa.k
    public long eb() {
        return this.mi;
    }

    @Override // com.byazt.sa.k
    public void k() {
        try {
            if (com.byazt.tcp.eb.l(dm()) != null) {
                m();
            } else {
                v();
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.sa.k
    public String l() {
        return null;
    }

    @Override // com.byazt.sa.k
    public void mi() {
        this.dm = 0;
        this.mi = 0L;
    }

    @Override // com.byazt.sa.k
    public int re() {
        return this.dm;
    }

    @Override // com.byazt.sa.ix
    public void st(@NonNull Context context, @NonNull Map<String, Object> map, @NonNull com.byazt.sa.l lVar) {
        int i;
        long j;
        Function<SparseArray<Object>, Object> l;
        if (!this.k.contains(lVar)) {
            this.k.add(lVar);
        }
        com.byazt.kz.k st = com.byazt.kz.k.st();
        eb.st(st);
        st.st(3, map.get("app_id"));
        st.st(8550, Boolean.valueOf(com.byazt.hv.dm.iy().jz()));
        st.st(8, com.byazt.cm.st.v().f());
        st.st(AVMDLDataLoader.KeyIsLiveWatchDurationThreshold, map.get("app_key"));
        String str = (String) map.get(MediationConstant.EXTRA_ADN_NAME);
        this.l = str;
        st.st(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, st(str));
        st.st(8560, ix(this.l));
        st.st(8003, map.get(MediationConstant.EXTRA_ADN_NAME));
        st.st(8410, BuildConfig.ADAPTER_VERSION);
        st.st(8411, com.byazt.esl.ix.l());
        st.st(8412, "17.2.0.72");
        st.st(8413, com.bytedance.msdk.adapter.BaiduMobAds.BuildConfig.ADAPTER_VERSION);
        st.st(8414, com.bytedance.msdk.adapter.gdt.BuildConfig.ADAPTER_VERSION);
        st.st(8417, "4.25.2.0");
        st.st(8558, "5.3.3.7");
        st.st(7, Integer.valueOf(lg()));
        st.st(8425, map);
        st.st(8300, this);
        st(this.l, "initAdn name: " + this.l);
        int i2 = 0;
        try {
            if (com.byazt.hh.eb.st(this.l) && com.byazt.hh.eb.eb() == 2 && com.byazt.tcp.eb.l(this.l) == null) {
                j = System.currentTimeMillis();
                com.byazt.tcp.eb.k(this.l);
            } else {
                j = -1;
            }
            l = com.byazt.tcp.eb.l(this.l);
            st(this.l, "initAdn: dexBridge: ".concat(String.valueOf(l)));
            if (com.byazt.tcp.eb.st(this.l)) {
                com.byazt.hh.eb.st(this.l, "dex_status", l == null ? 10000 : 20000);
                if (com.byazt.hh.eb.eb() == 2 && j != -1) {
                    com.byazt.vl.ax.st().st(0L, System.currentTimeMillis() - j, 1, 2);
                }
            }
            i = 1;
        } catch (Throwable th) {
            th = th;
        }
        if (l == null) {
            st(this.l, "initAdn: 走Adapter aar的ADN初始化");
            st.st(8100).st(Boolean.class);
            Boolean bool = (Boolean) this.ix.apply(st.ix());
            if (bool != null && bool.booleanValue()) {
                i2 = 1;
            }
            i = i2;
            com.byazt.hh.eb.st(this.l, "adn_init", i);
        }
        st(this.l, "initAdn: 走dexpl的ADN初始化");
        st.st(8563, com.byazt.tcp.eb.st(this.l, "adn_init"));
        try {
            this.eb = l;
            l.apply(com.byazt.kz.k.st().st(8240).st(Void.class).st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).st(8424, st.ix()).ix());
            com.byazt.hh.eb.st(this.l, "dex_status", 30000);
        } catch (Throwable th2) {
            th = th2;
            i2 = 1;
            ax.st(th);
            i = i2;
            com.byazt.hh.eb.st(this.l, "adn_init", i);
        }
        com.byazt.hh.eb.st(this.l, "adn_init", i);
    }

    @Override // com.byazt.sa.k
    public Map<String, Object> ix(Context context, Map<String, Object> map) {
        if (this.eb != null) {
            Object apply = this.eb.apply(com.byazt.kz.k.st().st(AVMDLDataLoader.KeyIsLiveGetLoaderType).st(String.class).st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).st(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).ix());
            if (apply instanceof Map) {
                return (Map) apply;
            }
        }
        return null;
    }

    @Override // com.byazt.sa.k
    public String ix() {
        try {
            Function<SparseArray<Object>, Object> function = this.eb;
            if (function != null) {
                Object apply = function.apply(com.byazt.kz.k.st().st(8104).st(String.class).ix());
                return apply instanceof String ? (String) apply : "";
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return "";
    }

    private void st(String str, String str2) {
        if (str != null) {
            str.equals(MediationConstant.ADN_GDT);
        }
    }

    public static String st(String str) {
        str.hashCode();
        switch (str) {
            case "klevin":
                return MediationConstant.KLEVIN_ADN_CLASS_NAME;
            case "sigmob":
                return MediationConstant.SIGMOB_ADN_CLASS_NAME;
            case "xiaomi":
                return MediationConstant.XIAOMI_ADN_CLASS_NAME;
            case "ks":
                return MediationConstant.KS_ADN_CLASS_NAME;
            case "gdt":
                return MediationConstant.GDT_ADN_CLASS_NAME;
            case "admob":
                return MediationConstant.ADMOB_ADN_CLASS_NAME;
            case "baidu":
                return MediationConstant.BAIDU_ADN_CLASS_NAME;
            case "unity":
                return MediationConstant.UNITY_ADN_CLASS_NAME;
            case "mintegral":
                return MediationConstant.MINTEGRAL_ADN_CLASS_NAME;
            default:
                return null;
        }
    }

    @Override // com.byazt.sa.k
    public String st() {
        Function<SparseArray<Object>, Object> function = this.eb;
        if (function != null) {
            Object apply = function.apply(com.byazt.kz.k.st().st(AVMDLDataLoader.KeyIsLiveLoaderP2pEnable).st(String.class).ix());
            if (apply instanceof String) {
                return (String) apply;
            }
        }
        return "";
    }

    @Override // com.byazt.sa.k
    public String st(Context context, Map<String, Object> map) {
        if (this.eb != null) {
            Object apply = this.eb.apply(com.byazt.kz.k.st().st(8102).st(String.class).st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).st(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).ix());
            if (apply instanceof String) {
                return (String) apply;
            }
        }
        return null;
    }

    @Override // com.byazt.sa.k
    public void st(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> function = this.eb;
        if (function != null) {
            function.apply(com.byazt.kz.k.st().st(8242).st(Void.class).st(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).ix());
        }
    }

    @Override // com.byazt.sa.k
    public int st(com.byazt.mjm.l lVar) {
        Function<SparseArray<Object>, Object> function = this.eb;
        if (function != null) {
            this.re = lVar;
            Object apply = function.apply(com.byazt.kz.k.st().st(8126).st(Integer.class).ix());
            if (apply != null) {
                return ((Integer) apply).intValue();
            }
        }
        return 0;
    }

    @Override // com.byazt.sa.k
    public void st(com.byazt.mjm.ax axVar, SparseArray<Object> sparseArray) {
        Function<SparseArray<Object>, Object> function = this.eb;
        if (function == null || axVar == null) {
            return;
        }
        function.apply(com.byazt.kz.k.st().st(8124).st(Void.class).st(8517, sparseArray).ix());
    }

    private void st(com.byazt.rc.st stVar) {
        Iterator<com.byazt.sa.l> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().st(stVar);
        }
        this.k.clear();
    }
}
