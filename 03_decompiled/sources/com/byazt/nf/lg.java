package com.byazt.nf;

import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 788, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static JSONObject st(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    jSONObject.put(optJSONObject.optString("name"), optJSONObject.opt("value"));
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
