package com.byazt.ak;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1136, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public Map<String, JSONObject> ix;
    public int st;

    public boolean st() {
        int i = this.st;
        return i > 20000 && i < 100000;
    }

    public static k st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("code");
        JSONArray optJSONArray = jSONObject.optJSONArray("result");
        HashMap hashMap = new HashMap();
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("id", "");
                    String optString2 = optJSONObject.optString("req_id", "");
                    if (!TextUtils.isEmpty(st(optString, optString2))) {
                        hashMap.put(st(optString, optString2), optJSONObject);
                    }
                }
            }
        }
        k kVar = new k();
        kVar.ix = hashMap;
        kVar.st = optInt;
        return kVar;
    }

    public static String st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2 + BundleUtil.UNDERLINE_TAG + str;
    }
}
