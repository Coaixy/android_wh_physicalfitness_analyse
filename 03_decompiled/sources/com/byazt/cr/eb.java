package com.byazt.cr;

import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends com.byazt.se.eb<JSONObject, JSONObject> {
    public final com.byazt.se.iy st;

    public eb(com.byazt.se.iy iyVar) {
        this.st = iyVar;
    }

    public static void st(com.byazt.se.iy iyVar) {
        iyVar.st("canIUse", (com.byazt.se.eb<?, ?>) new eb(iyVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (jSONObject != null) {
                JSONArray optJSONArray = jSONObject.optJSONArray(OapsKey.KEY_NAMES);
                if (optJSONArray != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String optString = optJSONArray.optString(i, "");
                        if (!TextUtils.isEmpty(optString)) {
                            if (TextUtils.equals(optString, "isShow7Factors")) {
                                jSONObject3.put(optString, 1);
                            } else {
                                jSONObject3.put(optString, this.st.st(optString) ? 1 : 0);
                            }
                        }
                    }
                    jSONObject2.put("code", 0);
                    jSONObject2.put("data", jSONObject3);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("msg", "names is not JsonArray or null");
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
