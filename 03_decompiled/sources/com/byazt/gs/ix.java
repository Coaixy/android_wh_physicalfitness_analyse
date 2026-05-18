package com.byazt.gs;

import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.cn;
import com.byazt.cy.ix;
import com.byazt.hd.ax;
import com.byazt.mjm.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1409, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static long ix(Map<String, Object> map) {
        if (map == null) {
            return 0L;
        }
        try {
            if (map.get("ad_id") != null) {
                return ((Long) map.get("ad_id")).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            ax.st(th);
            return 0L;
        }
    }

    public static String l(Map<String, Object> map) {
        if (map == null || map.get("request_id") == null) {
            return null;
        }
        return (String) map.get("request_id");
    }

    public static boolean st(String str) {
        String l = l();
        return (TextUtils.isEmpty(l) || TextUtils.isEmpty(str) || l.compareTo(str) < 0) ? false : true;
    }

    public static JSONArray l(String str) {
        JSONArray jSONArray;
        try {
            if (TextUtils.isEmpty(str)) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(str);
            }
        } catch (Exception e) {
            ax.st(e);
            jSONArray = null;
        }
        return jSONArray == null ? new JSONArray() : jSONArray;
    }

    public static void ix(String str) {
        m.ix(str);
    }

    public static String st(String str, String str2, String str3) {
        JSONArray jSONArray;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONArray = new JSONArray(str);
                    } catch (JSONException unused) {
                        jSONArray = new JSONArray();
                    }
                } else {
                    jSONArray = new JSONArray();
                }
                int i = 0;
                while (true) {
                    if (i < jSONArray.length()) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i);
                        if (optJSONObject != null && str2.equals(optJSONObject.getString("name"))) {
                            optJSONObject.put("value", str3);
                            break;
                        }
                        i++;
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", str2);
                        jSONObject.put("value", str3);
                        jSONArray.put(jSONObject);
                        break;
                    }
                }
                return jSONArray.toString();
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return str;
    }

    private static Map<String, String> ix() {
        return m.dm();
    }

    private static JSONArray ix(com.byazt.nk.st stVar) {
        if (stVar == null || TextUtils.isEmpty(stVar.i())) {
            return null;
        }
        try {
            return new JSONArray(stVar.i());
        } catch (Throwable th) {
            ax.st(th);
            return null;
        }
    }

    private static String l() {
        try {
            return com.byazt.ra.ix.l();
        } catch (Throwable unused) {
            return cn.d;
        }
    }

    public static double st(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Float) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        try {
            if (obj instanceof String) {
                return Double.valueOf((String) obj).doubleValue();
            }
            return 0.0d;
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static long st(Map<String, Object> map) {
        if (map == null) {
            return 0L;
        }
        try {
            if (map.get("creative_id") != null) {
                return ((Long) map.get("creative_id")).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            ax.st(th);
            return 0L;
        }
    }

    public static String st() {
        return m.mi();
    }

    public static JSONArray st(com.byazt.nk.st stVar) {
        JSONArray l = l(st());
        try {
            Map<String, String> ix = ix();
            if (ix != null && ix.size() > 0) {
                for (String str : ix.keySet()) {
                    String str2 = ix.get(str);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("name", str);
                        jSONObject.putOpt("value", str2);
                        l.put(jSONObject);
                    }
                }
            }
            JSONArray ix2 = ix(stVar);
            if (ix2 != null) {
                for (int i = 0; i < ix2.length(); i++) {
                    JSONObject optJSONObject = ix2.optJSONObject(i);
                    if (optJSONObject != null && !TextUtils.equals("personal_ads_type", optJSONObject.optString("name"))) {
                        l.put(optJSONObject);
                    }
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return l;
    }

    private static void st(ix.st stVar, String str, String str2, boolean z, com.byazt.nk.st stVar2) {
        JSONObject jSONObject;
        JSONArray st = st(stVar2);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("name", "mediation_sdk_version");
            jSONObject2.putOpt("value", com.byazt.esl.ix.ix());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("name", "mediation_req_type");
            jSONObject3.putOpt("value", "1");
            if (TextUtils.isEmpty(str)) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                jSONObject.putOpt("name", "waterfall_abtest");
                jSONObject.putOpt("value", str);
            }
            st.put(jSONObject3);
            st.put(jSONObject2);
            if (jSONObject != null) {
                st.put(jSONObject);
            }
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.putOpt("name", "m_req_id");
                jSONObject4.putOpt("value", str2);
                st.put(jSONObject4);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        if (!z) {
            st(stVar);
        }
        com.byazt.ra.ix.st(m.re());
        if (stVar != null) {
            stVar.lg(st.toString());
        }
    }

    public static void st(ix.st stVar) {
        if (stVar != null && m.lg()) {
            try {
                String l = m.l("tt_pangle_preview_ad_id");
                String l2 = m.l("tt_pangle_preview_creative_id");
                String l3 = m.l("tt_pangle_preview_ext");
                com.byazt.orw.ix.st("TTMediationSDK", "pangle preview adId:" + l + " creativeId:" + l2 + " ext" + l3);
                if (!TextUtils.isEmpty(l) && !TextUtils.isEmpty(l2)) {
                    stVar.st(l).ix(l2);
                }
                if (TextUtils.isEmpty(l3)) {
                    return;
                }
                stVar.l(l3);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    public static ix.st st(com.byazt.wf.ix ixVar, com.byazt.rq.ix ixVar2, boolean z) {
        return st(ixVar, ixVar2.sl(), ixVar2.e(), ixVar2.iy(), ixVar2.c(), z);
    }

    public static ix.st st(com.byazt.wf.ix ixVar, String str, String str2, String str3, String str4, boolean z) {
        com.byazt.nk.st stVar;
        ix.st l = new ix.st().k(str).l(1);
        if (ixVar != null) {
            l.re(ixVar.ix()).mi(ixVar.q()).ix(ixVar.x());
            stVar = ixVar.iy();
            if (stVar != null) {
                l.re(stVar.ax()).st(stVar.eb()).k(stVar.dw()).st(stVar.st()).ix(stVar.ix()).k(stVar.ek()).st(stVar.p()).eb(stVar.t()).l(stVar.l());
                String q = stVar.q();
                if (!TextUtils.isEmpty(q)) {
                    l.mi(q);
                }
                if (stVar.f() != 0) {
                    l.re(stVar.f());
                }
            }
            int[] st = st(ixVar, stVar);
            if (st != null && st.length > 0) {
                l.st(st);
            }
            if (5 == ixVar.f() || 9 == ixVar.f()) {
                l.l(ixVar.p());
            }
        } else {
            stVar = null;
        }
        if (!TextUtils.isEmpty(str4)) {
            l.dm(str4);
        }
        st(l, str2, str3, z, stVar);
        return l;
    }

    private static int[] st(com.byazt.wf.ix ixVar, com.byazt.nk.st stVar) {
        if (stVar != null && stVar.iy() != null && stVar.iy().length > 0) {
            return stVar.iy();
        }
        try {
            Map<String, Object> y = ixVar.y();
            if (y != null) {
                return (int[]) y.get(MediationConstant.PANGLE_VID);
            }
            return null;
        } catch (Throwable th) {
            ax.st(th);
            return null;
        }
    }

    public static boolean st(com.byazt.wf.ix ixVar) {
        if (ixVar != null && ixVar.y() != null) {
            Object obj = ixVar.y().get(MediationConstant.BANNER_AUTO_HEIGHT);
            try {
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
