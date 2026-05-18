package com.byazt.dnq;

import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 732, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static void ix(zw zwVar, boolean z, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("second_page_type", i);
            jSONObject.put("origin_req_id", uh.t(zwVar));
            jSONObject.put("error_code", i2);
        } catch (JSONException unused) {
        }
        com.byazt.zc.k.ix(zwVar, "second_page_show", jSONObject);
    }

    public static void st(zw zwVar, boolean z, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("second_page_type", i);
        } catch (JSONException unused) {
        }
        com.byazt.zc.k.ix(zwVar, "second_page_jsb_invoke", jSONObject);
    }

    public static void st(zw zwVar, boolean z, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("second_page_type", i);
            jSONObject.put("origin_req_id", uh.t(zwVar));
            jSONObject.put("error_code", i2);
        } catch (JSONException unused) {
        }
        com.byazt.zc.k.ix(zwVar, "second_page_request", jSONObject);
    }
}
