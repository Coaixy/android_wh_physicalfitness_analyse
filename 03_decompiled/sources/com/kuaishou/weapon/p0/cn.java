package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cn {
    public static void a(Context context, String str) {
        try {
            a(context, str, null, false, true);
        } catch (Throwable unused) {
        }
    }

    public static void a(final Context context, String str, final String str2, final boolean z, boolean z2) {
        JSONObject jSONObject;
        try {
            String str3 = cs.f6381a + cs.e;
            String a2 = ct.a(context);
            if (!TextUtils.isEmpty(a2)) {
                if (!cs.a() || str2 == null) {
                    str3 = str3 + "?" + a2;
                } else {
                    str3 = str3 + "?logId=" + str2 + "&" + a2;
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z2) {
                jSONObject = new JSONObject();
                String c = new bl(context).c(str);
                if (!TextUtils.isEmpty(c)) {
                    jSONObject.put("data", c);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            l a3 = l.a(context);
            m mVar = new m(str3, jSONObject);
            mVar.a(WeaponHI.cookieData);
            mVar.b(WeaponHI.encryENV);
            a3.b(mVar, new j() { // from class: com.kuaishou.weapon.p0.cn.1
                @Override // com.kuaishou.weapon.p0.j
                public final void a(String str4) {
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    try {
                        if (str2.equals(ci.c)) {
                            dd.a(context).a(System.currentTimeMillis());
                        } else if (str2.equals(ci.d)) {
                            dd.a(context).a(dd.bj, System.currentTimeMillis());
                        } else if (str2.equals(ci.e)) {
                            dd.a(context).a(dd.bi, System.currentTimeMillis());
                        } else if (str2.equals(ci.h)) {
                            dd.a(context).a(dd.bm, System.currentTimeMillis());
                        } else if (str2.equals(ci.f6370a)) {
                            dd.a(context).a(dd.bh, System.currentTimeMillis());
                        }
                    } catch (Exception unused) {
                    }
                }

                @Override // com.kuaishou.weapon.p0.j
                public final void b(String str4) {
                    if (z) {
                        TextUtils.isEmpty(str2);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
