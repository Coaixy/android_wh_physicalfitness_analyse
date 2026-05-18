package com.byazt.wq;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.ys.jf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1736, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public final Map<String, Float> ix = new ConcurrentHashMap();
    public final Map<String, k> l = new ConcurrentHashMap();
    public int st;

    public ix(JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (jSONObject != null) {
            this.st = jSONObject.optInt("lt_days");
            JSONObject optJSONObject = jSONObject.optJSONObject("estimate");
            if (optJSONObject != null && optJSONObject.length() > 0) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    this.ix.put(next, Float.valueOf((float) optJSONObject.optDouble(next)));
                }
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("rule_excs");
            if (optJSONObject2 == null || optJSONObject2.length() == 0) {
                return;
            }
            Iterator<String> keys2 = optJSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject(next2);
                if (optJSONObject3 != null && (optJSONArray = optJSONObject3.optJSONArray("prime_rits")) != null && optJSONArray.length() > 0) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String optString = optJSONArray.optString(i);
                        this.l.put(optString, new k(next2, optString, optJSONObject3));
                    }
                }
            }
        }
    }

    public k ix(String str) {
        return this.l.get(str);
    }

    public String l(String str) {
        k ix;
        if (str == null || (ix = ix(str)) == null) {
            return null;
        }
        return ix.st();
    }

    public JSONObject st(String str, @NonNull jf jfVar) {
        eb ebVar;
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        float st = st(str);
        k kVar = this.l.get(str);
        if (kVar != null) {
            Map<String, eb> eb = kVar.eb();
            String[] l = kVar.l();
            if (eb != null && !eb.isEmpty() && l != null && l.length > 0) {
                for (String str2 : l) {
                    if (!TextUtils.isEmpty(str2) && (ebVar = eb.get(str2)) != null) {
                        try {
                            jSONObject.putOpt(str2, Integer.valueOf(ebVar.st(st)));
                        } catch (Exception e) {
                            com.byazt.orw.ix.k("", "calculateRangeByScore计算异常：(tableName：" + str2 + ",primeRit:" + str + "），" + e.getMessage());
                        }
                    }
                }
            }
        }
        jfVar.put(MediationConstant.KEY_GM_POLICY, jSONObject);
        jfVar.put("adl_scr", Float.valueOf(st));
        com.byazt.cm.st.v().st(str, st);
        return jSONObject;
    }

    public float st(String str) {
        k kVar = this.l.get(str);
        float f = -1.0f;
        if (kVar != null) {
            Map<String, Float> ix = kVar.ix();
            String k = kVar.k();
            if (ix != null) {
                if (ix.containsKey("lt_x_times")) {
                    Float f2 = ix.get("lt_x_times");
                    int ix2 = st.ix();
                    if (f2 != null) {
                        f = st(k, f2.floatValue() * ix2, -1.0f);
                    }
                }
                if (ix.containsKey("active_duration")) {
                    Float f3 = ix.get("active_duration");
                    long re = st.re();
                    if (f3 != null) {
                        f = st(k, f3.floatValue() * re, f);
                    }
                }
                if (ix.containsKey("active_count")) {
                    Float f4 = ix.get("active_count");
                    int k2 = st.k();
                    if (f4 != null) {
                        f = st(k, f4.floatValue() * k2, f);
                    }
                }
                if (ix.containsKey("show_period")) {
                    Float f5 = ix.get("show_period");
                    long dm = st.dm(str);
                    if (f5 != null) {
                        f = st(k, f5.floatValue() * dm, f);
                    }
                }
                if (ix.containsKey("show_count")) {
                    Float f6 = ix.get("show_count");
                    int k3 = st.k(str);
                    if (f6 != null) {
                        f = st(k, f6.floatValue() * k3, f);
                    }
                }
                if (ix.containsKey("dislike_count")) {
                    Float f7 = ix.get("dislike_count");
                    int ix3 = st.ix(str);
                    if (f7 != null) {
                        f = st(k, f7.floatValue() * ix3, f);
                    }
                }
                if (ix.containsKey("click_count")) {
                    Float f8 = ix.get("click_count");
                    int re2 = st.re(str);
                    if (f8 != null) {
                        f = st(k, f8.floatValue() * re2, f);
                    }
                }
                if (ix.containsKey("install_days")) {
                    Float f9 = ix.get("install_days");
                    int eb = st.eb();
                    if (f9 != null) {
                        f = st(k, f9.floatValue() * eb, f);
                    }
                }
                if (!this.ix.isEmpty()) {
                    for (Map.Entry<String, Float> entry : this.ix.entrySet()) {
                        if (entry != null) {
                            String key = entry.getKey();
                            float floatValue = entry.getValue().floatValue();
                            Float f10 = ix.get(key);
                            if (f10 != null) {
                                f = st(k, f10.floatValue() * floatValue, f);
                            }
                        }
                    }
                }
            }
        }
        return f;
    }

    private float st(String str, float f, float f2) {
        if (f2 == -1.0f) {
            return f;
        }
        str.hashCode();
        switch (str) {
            case "*":
                return f2 * f;
            case "+":
                return f2 + f;
            case "max":
                return Math.max(f, f2);
            case "min":
                return Math.min(f, f2);
            default:
                return f2;
        }
    }

    public int st() {
        return this.st;
    }
}
