package com.byazt.ys;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.internal.d;
import com.byazt.xs.k;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 999, 11})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class qj {
    public static final Map<String, qj> st = new HashMap();
    public com.byazt.yk.l ix;

    private qj(String str, Context context) {
        context = context == null ? com.byazt.cm.ix.getContext() : context;
        if (context != null) {
            this.ix = new k.st().st(str).st(context).st(1).st(com.byazt.cm.st.v().t()).st();
        }
    }

    public static JSONObject mi(String str) {
        try {
            String ix = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix(str);
            if (TextUtils.isEmpty(ix)) {
                return null;
            }
            st("evt_upload_info", com.byazt.cm.ix.getContext()).re(str);
            return new JSONObject(ix);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static qj st(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_mediation_sdk_sp";
        }
        Map<String, qj> map = st;
        qj qjVar = map.get(str);
        if (qjVar != null) {
            return qjVar;
        }
        qj qjVar2 = new qj(str, context);
        map.put(str, qjVar2);
        return qjVar2;
    }

    public boolean eb(@NonNull String str) {
        return ix(str, false);
    }

    public String ix(@NonNull String str) {
        try {
            return ix(str, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public long k(@NonNull String str) {
        return ix(str, -1L);
    }

    public int l(@NonNull String str) {
        return ix(str, -1);
    }

    public void re(@NonNull String str) {
        try {
            this.ix.remove(str);
        } catch (Throwable unused) {
        }
    }

    public static JSONObject eb() {
        try {
            String ix = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix(d.f3596a);
            if (TextUtils.isEmpty(ix)) {
                return null;
            }
            st("evt_upload_info", com.byazt.cm.ix.getContext()).re(d.f3596a);
            return new JSONObject(ix);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static JSONArray k() {
        try {
            String ix = st("gm_v3_temp", com.byazt.cm.ix.getContext()).ix("gm_key_v3_bug");
            if (TextUtils.isEmpty(ix)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(ix);
            st("gm_v3_temp", com.byazt.cm.ix.getContext()).re("gm_key_v3_bug");
            return jSONArray;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String ix(@NonNull String str, @NonNull String str2) {
        try {
            return this.ix.get(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void l() {
        try {
            this.ix.clear();
        } catch (Throwable unused) {
        }
    }

    public static void l(String str, long j) {
        JSONObject jSONObject;
        try {
            String ix = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix(d.f3596a);
            if (TextUtils.isEmpty(ix)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(ix);
            }
            jSONObject.put(str, j);
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st(d.f3596a, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public int ix(@NonNull String str, int i) {
        try {
            return this.ix.get(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public long ix(@NonNull String str, long j) {
        try {
            return this.ix.get(str, j);
        } catch (Throwable unused) {
            return j;
        }
    }

    public float ix(@NonNull String str, float f) {
        try {
            return this.ix.get(str, f);
        } catch (Throwable unused) {
            return f;
        }
    }

    public void st(String str) {
        st("any_door_id", str);
    }

    public boolean ix(@NonNull String str, boolean z) {
        try {
            return this.ix.get(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    public String st() {
        return ix("any_door_id", "");
    }

    public Map<String, ?> ix() {
        try {
            return this.ix.getAll();
        } catch (Throwable unused) {
            return new HashMap();
        }
    }

    public void st(@NonNull String str, @NonNull String str2) {
        try {
            this.ix.put(str, str2);
        } catch (Throwable unused) {
        }
    }

    public void st(@NonNull String str, int i) {
        try {
            this.ix.put(str, i);
        } catch (Throwable unused) {
        }
    }

    public static void ix(Map<String, Object> map) {
        try {
            Context context = com.byazt.cm.ix.getContext();
            SharedPreferences ix = com.byazt.nt.ix.ix((Context) com.byazt.orw.st.st(context), "cb_test", 0);
            String string = ix.getString(MediationConstant.ADN_KS, "");
            String string2 = ix.getString(MediationConstant.ADN_GDT, "");
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                ix = com.byazt.nt.ix.ix(context, "cb_test", 0);
                string = ix.getString(MediationConstant.ADN_KS, "");
                string2 = ix.getString(MediationConstant.ADN_GDT, "");
            }
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(string)) {
                jSONObject.put(MediationConstant.ADN_KS, string);
            }
            if (!TextUtils.isEmpty(string2)) {
                jSONObject.put(MediationConstant.ADN_GDT, string2);
            }
            map.put("cb_stacktrace", jSONObject);
            ix.edit().clear().apply();
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void st(@NonNull String str, long j) {
        try {
            this.ix.put(str, j);
        } catch (Throwable unused) {
        }
    }

    public void st(@NonNull String str, float f) {
        try {
            this.ix.put(str, f);
        } catch (Throwable unused) {
        }
    }

    public void st(@NonNull String str, boolean z) {
        try {
            this.ix.put(str, z);
        } catch (Throwable unused) {
        }
    }

    public static void st(JSONObject jSONObject) {
        JSONArray jSONArray;
        try {
            String ix = st("gm_v3_temp", com.byazt.cm.ix.getContext()).ix("gm_key_v3_bug");
            if (!TextUtils.isEmpty(ix)) {
                jSONArray = new JSONArray(ix);
            } else {
                jSONArray = new JSONArray();
            }
            if (jSONArray.length() >= 100) {
                jSONArray.put(99, jSONObject);
            } else {
                jSONArray.put(jSONObject);
            }
            st("gm_v3_temp", com.byazt.cm.ix.getContext()).st("gm_key_v3_bug", jSONArray.toString());
        } catch (Throwable unused) {
        }
    }

    public static void st(boolean z, int i, String str, long j, String str2) {
        JSONObject jSONObject;
        try {
            String ix = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix("v3");
            if (TextUtils.isEmpty(ix)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(ix);
            }
            int i2 = 1;
            if (z) {
                JSONObject optJSONObject = jSONObject.optJSONObject("success");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                    jSONObject.put("success", optJSONObject);
                }
                int optInt = optJSONObject.optInt("times", -1);
                int i3 = optInt == -1 ? 1 : optInt + 1;
                optJSONObject.put("times", i3);
                int optInt2 = optJSONObject.optInt("upload_size", -1);
                optJSONObject.put("upload_size", optInt2 == -1 ? i : optInt2 + i);
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("reason");
                if (optJSONObject2 == null) {
                    optJSONObject2 = new JSONObject();
                    optJSONObject.put("reason", optJSONObject2);
                }
                int optInt3 = optJSONObject2.optInt(str, -1);
                if (optInt3 != -1) {
                    i2 = 1 + optInt3;
                }
                optJSONObject2.put(str, i2);
                if (j <= 10000) {
                    long optInt4 = optJSONObject.optInt("avg_req_duration", -1);
                    optJSONObject.put("avg_req_duration", optInt4 == -1 ? j : ((optInt4 * (i3 - 1)) + j) / i3);
                }
            } else {
                JSONObject optJSONObject3 = jSONObject.optJSONObject("fail");
                if (optJSONObject3 == null) {
                    optJSONObject3 = new JSONObject();
                    jSONObject.put("fail", optJSONObject3);
                }
                int optInt5 = optJSONObject3.optInt("times", -1);
                optJSONObject3.put("times", optInt5 == -1 ? 1 : optInt5 + 1);
                JSONObject optJSONObject4 = optJSONObject3.optJSONObject("error_code");
                if (optJSONObject4 == null) {
                    optJSONObject4 = new JSONObject();
                    optJSONObject3.put("error_code", optJSONObject4);
                }
                int optInt6 = optJSONObject4.optInt(str2, -1);
                if (optInt6 != -1) {
                    i2 = 1 + optInt6;
                }
                optJSONObject4.put(str2, i2);
            }
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st("v3", jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public static void st(String str, boolean z, long j, String str2) {
        JSONObject jSONObject;
        try {
            String ix = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix(str);
            if (TextUtils.isEmpty(ix)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(ix);
            }
            int i = 1;
            if (z) {
                JSONObject optJSONObject = jSONObject.optJSONObject("success");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                    jSONObject.put("success", optJSONObject);
                }
                int optInt = optJSONObject.optInt("times", -1);
                if (optInt != -1) {
                    i = 1 + optInt;
                }
                optJSONObject.put("times", i);
                if (j <= 10000) {
                    long optInt2 = optJSONObject.optInt("avg_req_duration", -1);
                    if (optInt2 != -1) {
                        j = ((optInt2 * (i - 1)) + j) / i;
                    }
                    optJSONObject.put("avg_req_duration", j);
                }
            } else {
                JSONObject optJSONObject2 = jSONObject.optJSONObject("fail");
                if (optJSONObject2 == null) {
                    optJSONObject2 = new JSONObject();
                    jSONObject.put("fail", optJSONObject2);
                }
                int optInt3 = optJSONObject2.optInt("times", -1);
                optJSONObject2.put("times", optInt3 == -1 ? 1 : optInt3 + 1);
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject("error_code");
                if (optJSONObject3 == null) {
                    optJSONObject3 = new JSONObject();
                    optJSONObject2.put("error_code", optJSONObject3);
                }
                int optInt4 = optJSONObject3.optInt(str2, -1);
                if (optInt4 != -1) {
                    i = 1 + optInt4;
                }
                optJSONObject3.put(str2, i);
            }
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st(str, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public static void st(int i, int i2) {
        try {
            int ix = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix("low_m_cnt", 0);
            int ix2 = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix("clean_invalid_cnt", 0) + i;
            int ix3 = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix("force_clean_cnt", 0) + i2;
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st("low_m_cnt", ix + 1);
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st("clean_invalid_cnt", ix2);
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st("force_clean_cnt", ix3);
        } catch (Throwable unused) {
        }
    }

    public static void st(Map<String, Object> map) {
        try {
            int ix = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix("low_m_cnt", 0);
            int ix2 = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix("clean_invalid_cnt", 0);
            int ix3 = st("evt_upload_info", com.byazt.cm.ix.getContext()).ix("force_clean_cnt", 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("low_m_cnt", ix);
            jSONObject.put("invalid_cnt", ix2);
            jSONObject.put("force_cnt", ix3);
            map.put("low_m_clean", jSONObject);
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st("low_m_cnt", 0);
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st("clean_invalid_cnt", 0);
            st("evt_upload_info", com.byazt.cm.ix.getContext()).st("force_clean_cnt", 0);
        } catch (Throwable unused) {
        }
    }
}
