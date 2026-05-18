package com.umeng.analytics.pro;

import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ad extends ab {

    /* renamed from: a, reason: collision with root package name */
    private String f11194a;
    private String b;

    public ad(String str, ArrayList<ac> arrayList) {
        super(str, arrayList);
        this.f11194a = "";
        this.b = "";
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.ai
    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject a2 = super.a(str, jSONObject);
        if (a2 != null) {
            try {
                a2.put(com.umeng.ccg.a.s, this.f11194a);
                a2.put("action", this.b);
            } catch (Throwable unused) {
            }
        }
        return a2;
    }

    public void c(String str) {
        this.f11194a = str;
    }

    public String d() {
        return this.f11194a;
    }

    public String e() {
        return this.b;
    }

    public void d(String str) {
        this.b = str;
    }
}
