package com.kuaishou.weapon.p0;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cf {

    /* renamed from: a, reason: collision with root package name */
    private Context f6367a;
    private int b;

    public cf(Context context, int i) {
        this.f6367a = context;
        this.b = i;
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (h.a(this.f6367a, "re_po_rt").b(dd.y, 1) != 1) {
                return null;
            }
            try {
                JSONArray a2 = new x().a(this.f6367a);
                if (a2 != null && a2.length() > 0) {
                    jSONObject.put("10000", a2);
                    jSONObject.put("11301", bf.c(com.kwad.sdk.e.b.QO().QN()));
                    jSONObject.put("11302", bf.c(com.kwad.sdk.e.b.QO().getSdkVersion()));
                    jSONObject.put("11303", bf.c(com.kwad.sdk.e.b.QO().getAppId()));
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public String a(String str) {
        JSONObject a2;
        try {
            JSONObject a3 = new ck(str, ci.j).a(this.f6367a);
            if (a3 != null && (a2 = a()) != null && a2.length() != 0) {
                a3.put("module_section", a2);
                return a3.toString();
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
