package com.tianmu.biz.utils;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    public static void a() {
        f0.d("response config map tag clear");
        s0.a().d("SP_MAP_DATA_TAG_V2", null);
    }

    public static com.tianmu.c.j.b b() {
        String c = s0.a().c(c());
        if (c != null) {
            try {
                JSONObject jSONObject = new JSONObject(c);
                String a2 = s.a(jSONObject.optString("key"), jSONObject.optString("value"));
                if (a2 != null) {
                    f0.a("read adConfigMap cache success");
                    return s.f(new JSONObject(a2));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private static String c() {
        return "TIANMU_ADMAP_CONFIG_DATA_V2_" + TianmuSDK.getInstance().getAppId();
    }

    public static String d() {
        return s0.a().c("SP_MAP_DATA_TAG_V2");
    }

    public static boolean e() {
        return s0.a().c(c()) != null;
    }

    public static void a(String str) {
        f0.d("response config map tag : " + str);
        s0.a().d("SP_MAP_DATA_TAG_V2", str);
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            a();
        }
        s0.a().d(c(), str);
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
                b(jSONObject2.toString());
                f0.a("saveAdConfigMapData...");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
