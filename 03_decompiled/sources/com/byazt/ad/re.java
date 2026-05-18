package com.byazt.ad;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.st;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.igexin.assist.util.AssistUtils;
import com.umeng.analytics.pro.bm;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 730, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements st.ix, l, Function {
    public Function<SparseArray<Object>, Object> l;
    public AtomicBoolean st = new AtomicBoolean(false);
    public AtomicBoolean ix = new AtomicBoolean(false);

    private Function<SparseArray<Object>, Object> eb() {
        Function<SparseArray<Object>, Object> st = jf.st(10003);
        if (st != null && isPitayaInitSuccess()) {
            return st;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        com.byazt.iv.st k = com.byazt.hv.dm.iy().k();
        if (k != null) {
            k.st(this);
        }
    }

    private void re() {
        if (this.l == null) {
            this.l = new dm() { // from class: com.byazt.ad.re.2
                @Override // com.byazt.ad.dm, com.byazt.ls.k
                public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
                    com.byazt.kz.ix ixVar = new com.byazt.kz.ix((SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class));
                    try {
                        if (i == 1) {
                            JSONObject jSONObject = (JSONObject) ixVar.k().objectValue(10, JSONObject.class);
                            st.st().st(jSONObject.optString(bm.e), jSONObject.optString("key"), jSONObject.optString("value"));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("success", true);
                            return (T) com.byazt.kz.k.st().st(37, jSONObject2).ix();
                        }
                        if (i != 2) {
                            return (T) super.applyFunction(i, pluginValueSet, cls);
                        }
                        JSONObject jSONObject3 = (JSONObject) ixVar.k().objectValue(10, JSONObject.class);
                        String optString = jSONObject3.optString(bm.e);
                        String optString2 = jSONObject3.optString("key");
                        String st = st.st().st(optString, optString2);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put(optString2, st);
                        return (T) com.byazt.kz.k.st().st(37, jSONObject4).ix();
                    } catch (JSONException e) {
                        com.byazt.hd.ax.st(e);
                        return (T) com.byazt.kz.k.st().st(37, new JSONObject()).ix();
                    }
                }
            };
        }
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            init((Context) sparseArray.get(1), (Function) sparseArray.get(2));
            return null;
        }
        if (intValue == 2) {
            return Boolean.valueOf(isPitayaEnvAvailable());
        }
        if (intValue == 3) {
            return Boolean.valueOf(isPitayaInitSuccess());
        }
        if (intValue == 4) {
            runTask((String) sparseArray.get(1), (JSONObject) sparseArray.get(2), (Function) sparseArray.get(3));
            return null;
        }
        if (intValue != 6) {
            return null;
        }
        queryPackage((String) sparseArray.get(1), (Function) sparseArray.get(2));
        return null;
    }

    @Override // com.byazt.ad.l
    public void init(Context context, final Function<SparseArray<Object>, Object> function) {
        final long currentTimeMillis = System.currentTimeMillis();
        if (jf.st(10003) == null) {
            if (function != null) {
                function.apply(com.byazt.kz.k.st().st(-1).st(Void.class).ix());
                return;
            }
            return;
        }
        if (isPitayaInitSuccess()) {
            if (function != null) {
                function.apply(com.byazt.kz.k.st().st(0).st(Void.class).ix());
                return;
            }
            return;
        }
        try {
            if (this.st.compareAndSet(false, true)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("aid", "1371");
                jSONObject.put("channel", z.dm);
                jSONObject.put("core_api_version", z.eb);
                jSONObject.put("core_plugin_version", "7.4.2.1");
                jSONObject.put("debug", false);
                jSONObject.put("update", true);
                jSONObject.put("download_concurrency", 2);
                jSONObject.put("py_concurrency", 2);
                jSONObject.put("provide_applog", true);
                jSONObject.put("sdk_session_id", com.byazt.vl.ix.st);
                re();
                function.apply(com.byazt.kz.k.st(com.byazt.n.st.st().st(21, jSONObject).st(22, context).st(38, this.l).st(1, new dm() { // from class: com.byazt.ad.re.1
                    @Override // com.byazt.ad.dm
                    public PluginValueSet st(int i, eb ebVar) {
                        re.this.ix.set(ebVar.st());
                        if (ebVar.st()) {
                            Function function2 = function;
                            if (function2 != null) {
                                function2.apply(com.byazt.kz.k.st().st(0).st(Void.class).ix());
                            }
                            re.this.k();
                        } else {
                            if (ebVar.ix() != null) {
                                com.byazt.hd.ax.k("pitaya_ext_plugin", "pit error:" + ebVar.ix().toString());
                            }
                            Function function3 = function;
                            if (function3 != null) {
                                function3.apply(com.byazt.kz.k.st().st(-1).st(Void.class).ix());
                            }
                        }
                        re.this.st(System.currentTimeMillis() - currentTimeMillis, ebVar);
                        return super.st(i, ebVar);
                    }
                }).st(13, com.byazt.id.mi.st()).ix().sparseArray()).st(1001).st(Void.class).ix());
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.k("pitaya_ext_plugin", "pit#initPit:" + th.getMessage());
            if (function != null) {
                function.apply(com.byazt.kz.k.st().st(-1).st(Void.class).ix());
            }
        }
    }

    @Override // com.byazt.ad.l
    public boolean isPitayaEnvAvailable() {
        int i;
        if (!z.st() || z.k < 5003 || (i = Build.VERSION.SDK_INT) < 28) {
            return false;
        }
        if (l() && i == 29) {
            return false;
        }
        return com.byazt.sp.ix.ix(jf.ix().zw());
    }

    @Override // com.byazt.ad.l
    public boolean isPitayaInitSuccess() {
        return this.ix.get();
    }

    public boolean l() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains(AssistUtils.BRAND_OPPO) || str.toLowerCase().contains("realme");
    }

    @Override // com.byazt.ad.l
    public void queryPackage(String str, Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> st = jf.st(10003);
        if (st != null) {
            com.byazt.n.st st2 = com.byazt.n.st.st();
            st2.st(1, function);
            st2.st(25, str);
            st.apply(com.byazt.kz.k.st(st2.ix().sparseArray()).st(1004).st(Void.class).ix());
        }
    }

    @Override // com.byazt.ad.l
    public void runTask(String str, JSONObject jSONObject, Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> st = jf.st(10003);
        if (st == null) {
            if (function != null) {
                function.apply(com.byazt.kz.k.st().st(8).st(Void.class).st(-99999979, com.byazt.kz.eb.st().st(-6).st(false).st("predict bridge is null").st(com.byazt.kz.k.st().st(5, str).ix()).ix()).ix());
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("run_package_start", System.currentTimeMillis());
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        st.apply(com.byazt.kz.k.st().st(1003).st(Void.class).st(25, str).st(26, jSONObject).st(1, function).st(37, jSONObject2).ix());
    }

    @Override // com.byazt.iv.st.ix
    public void ix() {
        Function<SparseArray<Object>, Object> eb;
        try {
            if (com.byazt.hv.dm.iy().wy() || (eb = eb()) == null) {
                return;
            }
            eb.apply(com.byazt.kz.k.st().st(1008).st(Void.class).st(36, 1).ix());
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j, eb ebVar) {
        com.byazt.vl.ax.st().st(j, ebVar);
    }

    @Override // com.byazt.iv.st.ix
    public void st() {
        Function<SparseArray<Object>, Object> eb;
        try {
            if (com.byazt.hv.dm.iy().wy() || (eb = eb()) == null) {
                return;
            }
            eb.apply(com.byazt.kz.k.st().st(1008).st(Void.class).st(36, 0).ix());
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }
}
