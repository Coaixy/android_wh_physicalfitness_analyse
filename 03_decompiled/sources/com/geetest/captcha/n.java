package com.geetest.captcha;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.nt;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class n {
    public static String a(Context context) {
        String str;
        long j;
        JSONObject jSONObject = new JSONObject();
        if (context == null) {
            return jSONObject.toString();
        }
        try {
            str = context.getSharedPreferences("gt_fp", 0).getString("gt_fp", null);
        } catch (Exception unused) {
            str = "$unknown";
        }
        try {
            j = context.getSharedPreferences("gt_fp", 0).getLong("gt_ts", 0L);
        } catch (Exception unused2) {
            j = 0;
        }
        if (j == 0) {
            j = System.currentTimeMillis();
            j.a(context, j);
        }
        try {
            jSONObject.put("bd", "$unknown");
            jSONObject.put(com.kuaishou.weapon.p0.t.t, "$unknown");
            jSONObject.put(nt.h, "$unknown");
            if (TextUtils.isEmpty(str) || "$unknown".equals(str)) {
                str = j.a(context, UUID.randomUUID().toString());
            }
            jSONObject.put("fp", str);
            jSONObject.put("ts", j + "");
            jSONObject.put("ver", "1.0.0");
            jSONObject.put("client_type", "android");
        } catch (JSONException unused3) {
        }
        return jSONObject.toString();
    }
}
