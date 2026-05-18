package com.byazt.ad;

import android.text.TextUtils;
import android.util.SparseArray;
import com.alipay.sdk.packet.e;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.hv.y;
import com.byazt.hv.z;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.analytics.pro.bm;
import java.util.Calendar;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 730, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ax {
    public JSONObject k;
    public JSONObject l;
    public static final ConcurrentHashMap<String, JSONObject> st = new ConcurrentHashMap<>();
    public static AtomicInteger ix = new AtomicInteger();

    private JSONObject ix(com.byazt.o.re reVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            zw st2 = com.byazt.hi.l.st(reVar);
            if (st2 != null) {
                String st3 = uh.st(st2, "");
                int parseInt = !TextUtils.isEmpty(st3) ? Integer.parseInt(st3) : 0;
                int v = uh.v(st2);
                jSONObject.put("video_count", com.byazt.qv.ix.st());
                JSONObject st4 = st();
                jSONObject.put(e.n, st4);
                JSONObject st5 = st(reVar, parseInt, v);
                jSONObject.put("current_video", st5);
                jSONObject.put("predict_use", st(String.valueOf(parseInt)));
                jSONObject.put("csj_plugin", ix());
                jSONObject.put("package", ix("video_cache"));
                jSONObject.put("hour", st4.optInt("hour"));
                jSONObject.put("video_size", reVar.getVideoSize());
                jSONObject.put("rit", parseInt);
                jSONObject.put("preload_size", reVar.getPreloadSize());
                jSONObject.put(bm.Q, st4.optString(bm.Q));
                jSONObject.put("sdk_fg_time", st4.optLong("sdk_fg_time"));
                jSONObject.put("ad_slot_type", st5.optInt("ad_slot_type"));
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        return jSONObject;
    }

    private static String st(int i, String str) {
        int incrementAndGet = ix.incrementAndGet();
        return i + "-" + f.l() + "-" + incrementAndGet + "-" + str + "-" + System.currentTimeMillis();
    }

    private static JSONObject st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return st.get(str);
    }

    public static void st(int i, long j, zw zwVar, com.byazt.o.re reVar) {
        com.byazt.cy.ix tf;
        if (zwVar == null || reVar == null || (tf = zwVar.tf()) == null) {
            return;
        }
        try {
            JSONObject st2 = st(tf.k());
            if (st2 != null) {
                String fileNameKey = reVar.getFileNameKey();
                String optString = st2.optString("trace_id");
                if (!TextUtils.isEmpty(optString) && optString.contains(fileNameKey)) {
                    st2.put("play_type", i);
                    st2.put("cache_size", j);
                }
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static void st(long j, zw zwVar, com.byazt.o.re reVar) {
        com.byazt.cy.ix tf;
        if (zwVar == null || reVar == null || (tf = zwVar.tf()) == null) {
            return;
        }
        try {
            JSONObject st2 = st(tf.k());
            if (st2 != null) {
                String optString = st2.optString("trace_id");
                if (!TextUtils.isEmpty(optString) && optString.contains(reVar.getFileNameKey())) {
                    st2.put("play_duration", j);
                    st2.put("pitaya_meet_cache", 1);
                }
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    private JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(bm.Q, com.byazt.hd.e.mi(jf.getContext()));
            jSONObject.put("hour", Calendar.getInstance().get(11));
            long currentTimeMillis = System.currentTimeMillis() - com.byazt.iv.st.ix;
            if (currentTimeMillis > 0) {
                jSONObject.put("sdk_fg_time", currentTimeMillis);
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    private JSONObject ix(final String str) {
        l lVar = (l) com.byazt.zx.l.st("pitaya");
        if (lVar != null) {
            lVar.queryPackage(str, new dm() { // from class: com.byazt.ad.ax.1
                @Override // com.byazt.ad.dm
                public PluginValueSet ix(int i, SparseArray<Object> sparseArray) {
                    if (sparseArray == null) {
                        return null;
                    }
                    com.byazt.kz.ix ixVar = new com.byazt.kz.ix(sparseArray);
                    PluginValueSet k = ixVar.k();
                    boolean st2 = ixVar.st();
                    if (k != null) {
                        if (TextUtils.equals(str, k.stringValue(5))) {
                            if (st2) {
                                ax.this.l = (JSONObject) k.objectValue(3, JSONObject.class);
                                JSONObject unused = ax.this.l;
                            } else {
                                ax.this.k = (JSONObject) k.objectValue(4, JSONObject.class);
                            }
                        }
                    }
                    return super.ix(i, sparseArray);
                }
            });
        } else {
            this.l = new JSONObject();
        }
        return this.l;
    }

    private JSONObject ix() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("core_api_code", z.k);
            jSONObject.put("core_plugin_code", 7421);
            jSONObject.put("ext_api_code", z.re);
            jSONObject.put("ext_plugin_code", y.ix());
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    private JSONObject st(com.byazt.o.re reVar, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_size", reVar.getVideoSize());
            jSONObject.put("preload_size", reVar.getPreloadSize());
            jSONObject.put("video_duration", reVar.getCurrentVideoInfo().getVideo_duration());
            jSONObject.put("ad_slot_type", i2);
            jSONObject.put("rit", i);
            jSONObject.put("video_url", reVar.getUrl());
            jSONObject.put("preload_all", reVar.isPreloadAll());
            jSONObject.put("trace_id", st(i, reVar.getFileNameKey()));
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    public static void st(com.byazt.o.re reVar, JSONObject jSONObject, int i, int i2) {
        int optInt;
        if (reVar == null || jSONObject == null || (optInt = jSONObject.optInt("rit", 0)) <= 0) {
            return;
        }
        st.put(String.valueOf(optInt), jSONObject);
    }

    public JSONObject st(com.byazt.o.re reVar) {
        return ix(reVar);
    }
}
