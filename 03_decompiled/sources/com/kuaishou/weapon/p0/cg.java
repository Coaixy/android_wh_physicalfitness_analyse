package com.kuaishou.weapon.p0;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cg {

    /* renamed from: a, reason: collision with root package name */
    private Context f6368a;
    private int b;

    public cg(Context context, int i) {
        this.f6368a = context;
        this.b = i;
    }

    public JSONObject a() {
        long currentTimeMillis;
        JSONObject jSONObject;
        JSONArray a2;
        try {
            currentTimeMillis = System.currentTimeMillis();
            jSONObject = new JSONObject();
        } catch (Throwable unused) {
        }
        if (!WeaponHI.as) {
            return null;
        }
        h a3 = h.a(this.f6368a, "re_po_rt");
        int b = a3.b(dd.o, 0);
        boolean e = a3.e("a1_p_s_p_s");
        boolean e2 = a3.e("a1_p_s_p_s_c_b");
        if (b == 1 && ((e || e2) && (a2 = new w(this.f6368a).a(0)) != null)) {
            jSONObject.put("10000", a2);
            try {
                jSONObject.put("11301", bf.c(com.kwad.sdk.e.b.QO().QN()));
                jSONObject.put("11302", bf.c(com.kwad.sdk.e.b.QO().getSdkVersion()));
                jSONObject.put("11303", bf.c(com.kwad.sdk.e.b.QO().getAppId()));
            } catch (Throwable unused2) {
            }
            jSONObject.put("11007", System.currentTimeMillis() - currentTimeMillis);
            jSONObject.put("11017", jSONObject.toString().length());
            return jSONObject;
        }
        return null;
    }

    public String a(String str) {
        JSONObject a2;
        try {
            JSONObject a3 = new ck(str, ci.j).a(this.f6368a);
            if (a3 == null || (a2 = a()) == null) {
                return null;
            }
            a3.put("module_section", a2);
            return a3.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
