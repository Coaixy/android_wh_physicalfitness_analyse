package com.byazt.cr;

import android.text.TextUtils;
import com.byazt.ii.ix;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e extends com.byazt.se.eb<JSONObject, JSONObject> {
    public static void st(com.byazt.se.iy iyVar) {
        iyVar.st("getDownloadStatus", (com.byazt.se.eb<?, ?>) new e());
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        return st(jSONObject);
    }

    public static JSONObject st(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            st(jSONObject2, 1, "params is null", 1, 1);
            return jSONObject2;
        }
        try {
            String optString = jSONObject.optString("ad_down_load_id");
            if (TextUtils.isEmpty(optString)) {
                st(jSONObject2, 1, "ad_down_load_id is null", 1, 1);
                return jSONObject2;
            }
            return ix.st.st(optString);
        } catch (Throwable unused) {
            return jSONObject2;
        }
    }

    private static void st(JSONObject jSONObject, int i, String str, int i2, int i3) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("code", i);
            jSONObject.put("codeMsg", str);
            jSONObject.put("downloadStatus", i2);
            jSONObject.put("downloadProcessRate", i3);
        } catch (Exception unused) {
        }
    }
}
