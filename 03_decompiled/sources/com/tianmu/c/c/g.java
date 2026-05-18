package com.tianmu.c.c;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.biz.utils.f0;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {
    public static void a(String str, int i, String str2, int i2, int i3, boolean z) {
        if (TextUtils.isEmpty(TianmuSDK.getInstance().getAppId()) || !f0.b()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", str);
            jSONObject.put("number", i);
            jSONObject.put("traceId", str2);
            jSONObject.put("reason", i2);
            jSONObject.put("otherBidPrice", i3);
            jSONObject.put("isCache", z);
            f0.a("-------------- " + jSONObject.toString() + " --------------");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(String str, String str2, String str3, int i, String str4) {
        a(str, str2, str3, i, str4, (TianmuError) null);
    }

    public static void a(String str, String str2, String str3, int i, String str4, TianmuError tianmuError) {
        if (TextUtils.isEmpty(TianmuSDK.getInstance().getAppId()) || !f0.b()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adType", str);
            jSONObject.put("adPositionId", str2);
            jSONObject.put("event", str3);
            jSONObject.put("number", i);
            jSONObject.put("traceId", str4);
            if (tianmuError != null) {
                jSONObject.put("code", tianmuError.getCode());
                jSONObject.put("msg", tianmuError.getError());
            }
            f0.a("-------------- " + jSONObject.toString() + " --------------");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
