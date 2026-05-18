package com.tianmu.biz.utils;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p {
    public static void a() {
        f0.d("key data clear");
        s0.a().d("TIANMU_CONFIG_KEY_DATA", null);
    }

    public static JSONObject b() {
        String c = s0.a().c("TIANMU_CONFIG_KEY_DATA");
        if (c != null) {
            try {
                JSONObject jSONObject = new JSONObject(c);
                String a2 = s.a(jSONObject.optString("key"), jSONObject.optString("value"));
                if (a2 != null) {
                    f0.a("read key data success");
                    return new JSONObject(a2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            a();
        }
        s0.a().d("TIANMU_CONFIG_KEY_DATA", str);
    }

    public static void a(JSONObject jSONObject, String str) {
        if (jSONObject == null || str == null) {
            return;
        }
        try {
            String b = com.tianmu.c.e.d.b(str);
            String b2 = com.tianmu.c.e.a.b(jSONObject.toString(), str);
            if (b2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("key", b);
                jSONObject2.put("value", b2);
                a(jSONObject2.toString());
                f0.a("save key data...");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
