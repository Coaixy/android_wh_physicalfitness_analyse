package com.hihonor.updater.installsdk.b;

import com.hihonor.updater.installsdk.api.JSONable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d implements JSONable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5229a;

    public void a(boolean z) {
        this.f5229a = z;
    }

    @Override // com.hihonor.updater.installsdk.api.JSONable
    public void readFromJSON(String str) {
        try {
            this.f5229a = com.hihonor.updater.installsdk.c.c.a(new JSONObject(str), "showAgreement");
        } catch (Throwable unused) {
            com.hihonor.updater.installsdk.c.a.b("RequestData", "writeToJSON error");
        }
    }

    @Override // com.hihonor.updater.installsdk.api.JSONable
    public JSONObject writeToJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("showAgreement", this.f5229a);
            return jSONObject;
        } catch (Throwable unused) {
            com.hihonor.updater.installsdk.c.a.b("RequestData", "writeToJSON error");
            return jSONObject;
        }
    }
}
