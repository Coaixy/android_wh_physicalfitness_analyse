package com.byazt.tmb;

import com.umeng.commonsdk.framework.UMModuleRegister;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class p {
    public static int ix;
    public static int st;

    public static void ix(com.byazt.yk.l lVar) {
        lVar.put("dpl_status_counter", new JSONObject().toString());
    }

    public static void st(com.byazt.yk.l lVar) {
        try {
            JSONObject jSONObject = new JSONObject(lVar.get("dpl_status_counter", ""));
            st = jSONObject.optInt("minute", 0);
            ix = jSONObject.optInt(UMModuleRegister.INNER, 0);
            com.byazt.vmf.st.ix();
        } catch (JSONException unused) {
        }
    }

    public static int ix() {
        return ix;
    }

    public static int st() {
        return st;
    }

    public static void st(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject != null) {
            try {
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("dpl_status_counter");
                if (optJSONObject2 != null) {
                    st = optJSONObject2.optInt("minute", 0);
                    ix = optJSONObject2.optInt(UMModuleRegister.INNER, 0);
                }
            } catch (Exception unused) {
            }
        }
    }
}
