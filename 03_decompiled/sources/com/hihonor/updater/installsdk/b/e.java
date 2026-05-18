package com.hihonor.updater.installsdk.b;

import com.hihonor.updater.installsdk.api.JSONable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e implements JSONable {

    /* renamed from: a, reason: collision with root package name */
    private int f5230a;
    private String b;
    private String c;

    public e() {
    }

    public int a() {
        return this.f5230a;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    @Override // com.hihonor.updater.installsdk.api.JSONable
    public void readFromJSON(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f5230a = com.hihonor.updater.installsdk.c.c.b(jSONObject, "code");
            this.b = com.hihonor.updater.installsdk.c.c.d(jSONObject, "msg");
            this.c = com.hihonor.updater.installsdk.c.c.d(jSONObject, "data");
        } catch (JSONException unused) {
        }
    }

    @Override // com.hihonor.updater.installsdk.api.JSONable
    public JSONObject writeToJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", this.f5230a);
            String str = this.b;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("msg", str);
            String str3 = this.c;
            if (str3 != null) {
                str2 = str3;
            }
            jSONObject.put("data", str2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public e(int i, String str, String str2) {
        this.f5230a = i;
        this.b = str;
        this.c = str2;
    }

    public void a(int i) {
        this.f5230a = i;
    }

    public void b(String str) {
        this.b = str;
    }

    public void a(String str) {
        this.c = str;
    }
}
