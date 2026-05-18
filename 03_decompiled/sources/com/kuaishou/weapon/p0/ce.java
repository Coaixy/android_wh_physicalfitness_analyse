package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ce {
    public static void a(final Context context, String str, String str2, boolean z) {
        JSONObject jSONObject;
        try {
            String str3 = cs.f6381a + cs.f;
            String a2 = ct.a(context);
            if (!TextUtils.isEmpty(a2)) {
                if (!cs.a() || str2 == null) {
                    str3 = str3 + "?" + a2;
                } else {
                    str3 = str3 + "?logId=" + str2 + "&" + a2;
                }
            }
            String str4 = str3;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z) {
                jSONObject = new JSONObject();
                String c = new bl(context).c(str);
                if (!TextUtils.isEmpty(c)) {
                    jSONObject.put("data", c);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            n.a().a(new k(context, WeaponHI.cookieData, WeaponHI.encryENV, str4, jSONObject, new j() { // from class: com.kuaishou.weapon.p0.ce.1
                @Override // com.kuaishou.weapon.p0.j
                public final void a(String str5) {
                    ce.a(context, str5);
                }

                @Override // com.kuaishou.weapon.p0.j
                public final void b(String str5) {
                }
            }));
        } catch (Exception unused) {
        }
    }

    public static void a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result", 0) == 1) {
                JSONObject jSONObject2 = new JSONObject(new bl(context).a(jSONObject.getString("dataRsp")));
                String string = jSONObject2.getString("conjure");
                if (jSONObject2.getInt("status") == 1) {
                    bv.a(context, string);
                    bv.b(context, string);
                }
            }
        } catch (Exception unused) {
        }
    }
}
