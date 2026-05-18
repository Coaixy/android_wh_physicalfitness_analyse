package com.byazt.se;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 512, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ek {
    public final Map<String, Object> st = new ConcurrentHashMap();

    private ek() {
    }

    public static ek st() {
        return new ek();
    }

    public String ix() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.st.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public ek st(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.st.put(str, obj);
        }
        return this;
    }
}
