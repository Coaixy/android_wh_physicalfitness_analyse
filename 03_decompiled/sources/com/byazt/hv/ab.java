package com.byazt.hv;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.SparseArray;
import android.view.View;
import com.byazt.iv.uh;
import com.byazt.nt.PluginConstants;
import com.byazt.qd.EcBackUpWebView;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTDownloadVisitor;
import com.google.android.exoplayer2.C;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ab implements Function<SparseArray<Object>, Object> {
    public final PluginValueSet st = com.byazt.n.st.st().st(11, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.hv.ab.1
        @Override // java.util.function.Supplier
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Integer get() {
            return Integer.valueOf(dm.iy().ja());
        }
    })).st(12, "7.4.2.1").ix();

    @DungeonFlag
    private void k(Object obj) {
        if (obj instanceof Function) {
            Function function = (Function) obj;
            if (st(function, "qa_common_tool")) {
                com.byazt.nj.l.st((Function<SparseArray<Object>, Object>) function);
                com.byazt.kz.k st = com.byazt.kz.k.st();
                st.st(10002).st(Void.class);
                st.st(20002, com.byazt.nj.l.st());
                function.apply(st.ix());
            }
        }
    }

    private void l(Object obj) {
        dm.iy().j().apply(com.byazt.kz.k.st().st(162).st(0, new com.byazt.iv.ut().st(br.f.s, obj)).st(Void.class).ix());
    }

    public void ix(Object obj) {
        if ((z.dm() || uh.m().equals("com.pangolin_demo.toutiao")) && obj != null) {
            com.byazt.lf.l.l(obj);
        }
    }

    public void st(Object obj) {
        if (dm.iy().jz()) {
            k(obj);
        }
        if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            if (bundle.containsKey(PluginConstants.KEY_PL_CONFIG_INFO)) {
                dm.iy().st(bundle.getBundle(PluginConstants.KEY_PL_CONFIG_INFO));
                if (dm.iy().ut().length() == 0 || com.byazt.iv.iy.ix()) {
                    return;
                }
                com.byazt.zng.ix.st().ix();
                return;
            }
            return;
        }
        if (obj instanceof Function) {
            Function<SparseArray<Object>, Object> function = (Function) obj;
            Object apply = function.apply(com.byazt.kz.k.st().st(C.RATE_UNSET_INT).st(String.class).ix());
            if ((apply instanceof String) && "TTAdInteractionListener".equals(apply)) {
                l(new com.byazt.pll.ix(function));
                return;
            } else if (!com.byazt.lf.l.ix(obj)) {
                st(function);
                return;
            }
        }
        if (obj instanceof PluginValueSet) {
            PluginValueSet pluginValueSet = (PluginValueSet) obj;
            try {
                if (pluginValueSet.intValue(0) == 1) {
                    st((ClassLoader) pluginValueSet.objectValue(2, ClassLoader.class), pluginValueSet.stringValue(1));
                }
            } catch (Throwable unused) {
            }
        }
        if ((z.dm() || uh.m().equals("com.pangolin_demo.toutiao")) && obj != null) {
            com.byazt.lf.l.st(obj);
        }
        if (z.k >= 7400 || !(obj instanceof TTAdInteractionListener)) {
            return;
        }
        l(new com.byazt.pll.ix(new com.byazt.vy.re((TTAdInteractionListener) obj)));
    }

    public void ix(Context context) {
        if (context == null) {
            return;
        }
        com.byazt.cy.k g = dm.iy().g();
        if (g != null) {
            boolean st = g.st();
            boolean l = g.l();
            boolean eb = g.eb();
            if (!st && !l && !eb) {
                return;
            }
        }
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 2);
        com.byazt.hd.ix.st(context, intent, null);
    }

    public void ix() {
        com.byazt.iv.vr.st("open_ad_sdk_union_meta_cache_kv").clear();
        com.byazt.iv.vr.st("tt_materialMeta").clear();
        com.byazt.iv.vr.st("tt_splash").clear();
    }

    private boolean st(Function function, String str) {
        com.byazt.kz.k st = com.byazt.kz.k.st();
        st.st(10004).st(String.class);
        return str.equals(function.apply(st.ix()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        r1 = r4.getName().substring(3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(java.lang.ClassLoader r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Class r0 = r7.getClass()
            r0.getClassLoader()
            if (r8 == 0) goto La7
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 == 0) goto L11
            goto La7
        L11:
            int r0 = com.byazt.nf.sl.l(r9)
            java.lang.String r0 = com.byazt.hv.z.st(r9, r0)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "apk/base-1.apk"
            r1.<init>(r0, r2)
            boolean r0 = r1.exists()
            java.lang.String r2 = "ats_reg"
            r3 = 0
            if (r0 == 0) goto La0
            boolean r0 = r1.canRead()
            if (r0 == 0) goto La0
            java.util.zip.ZipFile r0 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L7f
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L7f
            java.util.Enumeration r1 = r0.entries()     // Catch: java.lang.Throwable -> L5a
        L38:
            boolean r4 = r1.hasMoreElements()     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L5c
            java.lang.Object r4 = r1.nextElement()     // Catch: java.lang.Throwable -> L5a
            java.util.zip.ZipEntry r4 = (java.util.zip.ZipEntry) r4     // Catch: java.lang.Throwable -> L5a
            java.lang.String r5 = r4.getName()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = "ats"
            boolean r5 = r5.startsWith(r6)     // Catch: java.lang.Throwable -> L5a
            if (r5 == 0) goto L38
            java.lang.String r1 = r4.getName()     // Catch: java.lang.Throwable -> L5a
            r4 = 3
            java.lang.String r1 = r1.substring(r4)     // Catch: java.lang.Throwable -> L5a
            goto L5d
        L5a:
            r8 = move-exception
            goto L81
        L5c:
            r1 = r3
        L5d:
            if (r1 == 0) goto L7b
            java.lang.Class r8 = r8.loadClass(r1)     // Catch: java.lang.Throwable -> L78
            java.lang.reflect.Constructor r8 = r8.getDeclaredConstructor(r3)     // Catch: java.lang.Throwable -> L78
            r4 = 1
            r8.setAccessible(r4)     // Catch: java.lang.Throwable -> L78
            com.byazt.zx.l r4 = new com.byazt.zx.l     // Catch: java.lang.Throwable -> L78
            r4.<init>()     // Catch: java.lang.Throwable -> L78
            java.lang.Object r8 = r8.newInstance(r3)     // Catch: java.lang.Throwable -> L78
            r4.apply(r8)     // Catch: java.lang.Throwable -> L78
            goto L7b
        L78:
            r8 = move-exception
            r3 = r1
            goto L81
        L7b:
            com.byazt.mo.ix.st(r0)
            return
        L7f:
            r8 = move-exception
            r0 = r3
        L81:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9b
            r1.<init>()     // Catch: java.lang.Throwable -> L9b
            java.lang.String r4 = "class"
            r1.put(r4, r3)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r3 = "pkg"
            r1.put(r3, r9)     // Catch: java.lang.Throwable -> L9b
            com.byazt.vl.ax r9 = com.byazt.vl.ax.st()     // Catch: java.lang.Throwable -> L9b
            r9.st(r2, r1, r8)     // Catch: java.lang.Throwable -> L9b
            com.byazt.mo.ix.st(r0)
            return
        L9b:
            r8 = move-exception
            com.byazt.mo.ix.st(r0)
            throw r8
        La0:
            com.byazt.vl.ax r8 = com.byazt.vl.ax.st()
            r8.st(r2, r3, r3)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.ab.st(java.lang.ClassLoader, java.lang.String):void");
    }

    public wy st(Context context) {
        return new wy(context);
    }

    public SparseArray<Object> st() {
        return this.st.sparseArray();
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray != null) {
            PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
            int intValue = ix.intValue(-99999987);
            if (intValue == -99999986) {
                PluginValueSet pluginValueSet = this.st;
                if (pluginValueSet != null) {
                    return pluginValueSet.sparseArray();
                }
            } else {
                if (intValue == -999800) {
                    return new wy((Context) ix.objectValue(-998000, Context.class));
                }
                if (intValue == 16) {
                    dm.iy().st(ix.booleanValue(17, false), (SparseArray<Object>) ix.objectValue(21, SparseArray.class));
                    return null;
                }
                if (intValue == 19) {
                    Bundle bundle = (Bundle) ix.objectValue(20, Bundle.class);
                    if (bundle != null) {
                        int i = bundle.getInt(a.v, -1);
                        int i2 = bundle.getInt("event_type", -1);
                        String string = bundle.getString("package_name");
                        String l = com.byazt.hd.st.l(bundle.getString("event_token"));
                        com.byazt.uo.st stVar = new com.byazt.uo.st();
                        try {
                            JSONObject jSONObject = new JSONObject(l);
                            stVar.re(jSONObject.optString("tag"));
                            stVar.mi(jSONObject.optString("value"));
                            stVar.k(jSONObject.optString("log_extra"));
                            stVar.lg(jSONObject.optString("download_url"));
                            stVar.dm(jSONObject.optString("save_path"));
                        } catch (JSONException unused) {
                        }
                        stVar.st(i);
                        stVar.l(string);
                        return com.byazt.tn.ek.st(stVar, i2);
                    }
                    return new Bundle();
                }
                if (intValue == 999801) {
                    return this;
                }
                switch (intValue) {
                    case 1:
                        st(ix.intValue(11));
                        break;
                    case 2:
                        return st(com.byazt.n.st.st(ix).ix(), ix.booleanValue(13), ix.intValue(14));
                    case 3:
                        ix((Context) ix.objectValue(7, Context.class));
                        break;
                    case 4:
                        st(ix.objectValue(8, Object.class));
                        break;
                    case 5:
                        ix(ix.objectValue(8, Function.class));
                        break;
                    case 6:
                        return st((Class) ix.objectValue(9, Class.class), (Bundle) ix.objectValue(10, Bundle.class));
                    default:
                        return null;
                }
            }
        }
        return null;
    }

    private void st(Function<SparseArray<Object>, Object> function) {
        if (function != null && com.byazt.n.st.st(com.byazt.kz.l.st(function)).ix().intValue(10000) == 1 && z.dm()) {
            com.byazt.qd.ix.st().st(function);
        }
    }

    /* JADX WARN: Type inference failed for: r8v13, types: [T, java.util.HashMap, java.util.Map] */
    public <T> T st(Class<T> cls, Bundle bundle) {
        boolean z = false;
        int i = bundle != null ? bundle.getInt("type") : 0;
        if (com.byazt.lf.k.st(cls, bundle)) {
            return (T) com.byazt.lf.k.st(com.byazt.zq.re.st(jf.getContext()), cls, bundle);
        }
        if (cls != SparseArray.class && (cls == null || !"com.bytedance.sdk.openadsdk.AdConfig".equals(cls.getName()))) {
            if (!com.byazt.th.k.ix(z.k) && i == 1 && cls == ITTDownloadVisitor.class) {
                return (T) com.byazt.vy.v.create();
            }
            if (cls == Bundle.class) {
                if (bundle == null) {
                    return null;
                }
                int i2 = bundle.getInt("action", 0);
                if (i2 == 0) {
                    dm.iy().st(bundle.getString("plugin_pkg_name"), bundle.getString(PluginConstants.KEY_PLUGIN_VERSION));
                } else if (i2 == 1) {
                    com.byazt.vl.ax.st().ix(bundle.getString("event_name"), bundle.getString("event_extra"));
                } else if (i2 == 2) {
                    ix();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("splash", 0);
                        jSONObject.put("reward", 0);
                        jSONObject.put("brand", 0);
                        jSONObject.put("other", 0);
                        com.byazt.x.st.st(jSONObject);
                        com.byazt.nf.m.st(0).clearCache();
                        com.byazt.x.st.st(jf.ix().hp());
                    } catch (Throwable th) {
                        com.byazt.hd.ax.l(th.getMessage());
                    }
                } else if (i2 == 3) {
                    com.byazt.id.mi.st(-1);
                }
            } else if (cls == ExecutorService.class) {
                if (bundle != null) {
                    int i3 = bundle.getInt("action", 0);
                    if (i3 == 1) {
                        return (T) com.byazt.id.v.ix.m();
                    }
                    if (i3 == 2) {
                        return (T) com.byazt.id.v.ix.lg();
                    }
                    if (i3 != 3) {
                        return (T) com.byazt.id.v.ix.t();
                    }
                    return (T) com.byazt.id.v.ix.sl();
                }
            } else if (cls == Handler.class) {
                if (bundle != null && bundle.getInt("action", 0) == 1) {
                    return (T) com.byazt.hd.lg.st();
                }
            } else {
                if (cls == View.class) {
                    return (T) new EcBackUpWebView(jf.getContext());
                }
                if (cls == Map.class) {
                    ?? r8 = (T) new HashMap();
                    if (bundle != null && bundle.getString("extra_name").equals("use_mediation_map")) {
                        if (AdSdkInitializerHolder.ix() && jf.ix().oc() && AdSdkInitializerHolder.st()) {
                            z = true;
                        }
                        r8.put("use_mediation_map", Boolean.valueOf(z));
                    }
                    return r8;
                }
                if (cls == Function.class && bundle != null && bundle.getInt("action", 0) == 4) {
                    return (T) com.byazt.br.k.st();
                }
            }
        } else if (bundle != null && !bundle.keySet().isEmpty()) {
            if (bundle.containsKey("is_paid")) {
                dm.iy().eb(bundle.getBoolean("is_paid"));
            }
            if (bundle.containsKey("extra_data")) {
                dm.iy().mi(bundle.getString("extra_data"));
            }
            if (bundle.containsKey(c.y.hnadsa)) {
                dm.iy().dm(bundle.getString(c.y.hnadsa));
            }
            if (bundle.containsKey("quit_work")) {
                dm.iy().st(bundle.getBoolean("quit_work", false), (SparseArray<Object>) null);
            }
        }
        return null;
    }

    public String st(PluginValueSet pluginValueSet, boolean z, int i) {
        if (pluginValueSet == null || jf.st() == null) {
            return null;
        }
        return jf.st().st(new com.byazt.cy.ix(pluginValueSet.sparseArray()), z, i);
    }

    public void st(int i) {
        if (i != dm.iy().ja()) {
            dm.iy().eb(i);
            Intent intent = new Intent();
            intent.setAction("com.bytedance.openadsdk.themeTypeChangeReceiver");
            intent.putExtra("theme_status_change", i);
            jf.getContext().sendBroadcast(intent, uh.qj());
        }
    }
}
