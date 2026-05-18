package com.byazt.tmb;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 420})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class by {
    public JSONObject st;

    public String st() {
        JSONObject jSONObject = this.st;
        JSONObject optJSONObject = jSONObject == null ? null : jSONObject.optJSONObject("performance_js");
        return optJSONObject != null ? optJSONObject.optString("url") : "";
    }

    public String toString() {
        JSONObject jSONObject = this.st;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    public static by st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return st(new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static by st(JSONObject jSONObject) {
        by byVar = new by();
        byVar.st = jSONObject;
        return byVar;
    }
}
