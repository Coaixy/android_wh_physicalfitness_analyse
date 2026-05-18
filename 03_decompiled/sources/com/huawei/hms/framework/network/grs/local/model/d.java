package com.huawei.hms.framework.network.grs.local.model;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private String f5560a;
    private Map<String, String> b;

    public Map<String, String> a() {
        return this.b;
    }

    public String b() {
        return this.f5560a;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("countryGroup", this.f5560a);
        JSONObject jSONObject2 = new JSONObject();
        for (String str : this.b.keySet()) {
            jSONObject2.put(str, this.b.get(str));
        }
        jSONObject.put("addresses", jSONObject2);
        return jSONObject;
    }

    public void a(String str) {
        this.f5560a = str;
    }

    public void a(Map<String, String> map) {
        this.b = map;
    }
}
