package com.byazt.zx;

import android.text.TextUtils;
import com.byazt.vl.ax;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1042, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements re {
    public Map<String, Object> st;

    @Override // com.byazt.zx.re
    public void st(String str, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", "ser create failed ".concat(String.valueOf(str)));
        } catch (JSONException unused) {
        }
        ax.st().st("ats", jSONObject, th);
    }

    @Override // com.byazt.zx.re
    public void st(String str, String str2, String str3, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", str3);
            jSONObject.put("api", str);
            jSONObject.put("impl", str2);
        } catch (JSONException unused) {
        }
        ax.st().st("ats", jSONObject, th);
    }

    @Override // com.byazt.zx.re
    public void st(String str, Object obj) {
        Map<String, Object> map;
        if (TextUtils.isEmpty(str) || obj == null || (map = this.st) == null) {
            return;
        }
        map.put(str, obj);
    }

    public Map<String, Object> st() {
        return this.st;
    }
}
