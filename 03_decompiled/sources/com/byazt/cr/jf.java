package com.byazt.cr;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class jf extends com.byazt.se.eb<JSONObject, JSONObject> {
    public static void st(com.byazt.se.iy iyVar) {
        iyVar.st("getSettingInfo", (com.byazt.se.eb<?, ?>) new jf());
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        String[] split;
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (jSONObject != null) {
                JSONArray optJSONArray = jSONObject.optJSONArray("keys");
                JSONObject sl = com.byazt.hv.jf.ix().sl();
                if (sl == null) {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("msg", "settingsJson is null");
                } else if (optJSONArray != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String optString = optJSONArray.optString(i, "");
                        if (!TextUtils.isEmpty(optString) && (split = optString.split("\\.")) != null) {
                            Object obj = null;
                            JSONObject jSONObject4 = sl;
                            for (int i2 = 0; i2 < split.length; i2++) {
                                String str = split[i2];
                                if (str != null && jSONObject4 != null) {
                                    if (i2 != split.length - 1) {
                                        jSONObject4 = jSONObject4.optJSONObject(str);
                                    } else {
                                        obj = jSONObject4.opt(str);
                                    }
                                }
                            }
                            jSONObject3.putOpt(optString, obj);
                        }
                    }
                    jSONObject2.put("code", 0);
                    jSONObject2.put("data", jSONObject3);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("msg", "keys is not JsonArray or null");
                }
            } else {
                jSONObject2.put("code", 1);
                jSONObject2.put("msg", "params is null");
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            jSONObject2.put("code", 1);
            jSONObject2.put("msg", "exception: " + th.getMessage());
        }
        return jSONObject2;
    }
}
