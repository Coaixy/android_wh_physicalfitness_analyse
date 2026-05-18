package com.tianmu.c.j;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f10669a;
    private JSONObject b;
    private List<String> c;

    public String a(String str, String str2) {
        JSONObject optJSONObject;
        JSONObject jSONObject = this.f10669a;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject(str)) == null) {
            return "";
        }
        String optString = TextUtils.isEmpty(str2) ? "" : optJSONObject.optString(str2);
        return TextUtils.isEmpty(optString) ? optJSONObject.optString("default") : optString;
    }

    public String b(String str, String str2) {
        JSONObject optJSONObject;
        JSONObject jSONObject = this.b;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject(str)) == null) {
            return "";
        }
        String optString = TextUtils.isEmpty(str2) ? "" : optJSONObject.optString(str2);
        return TextUtils.isEmpty(optString) ? optJSONObject.optString("default") : optString;
    }

    public void c(List<String> list) {
    }

    public List<String> a() {
        return this.c;
    }

    public void b(List<String> list) {
        this.c = list;
    }

    public void a(List<String> list) {
    }

    public void b(JSONObject jSONObject) {
        this.b = jSONObject;
    }

    public void a(JSONObject jSONObject) {
        this.f10669a = jSONObject;
    }
}
