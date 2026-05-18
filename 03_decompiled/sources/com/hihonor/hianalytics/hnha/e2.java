package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e2 implements b2 {
    private long b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.parseLong(str) * 1000;
        } catch (NumberFormatException unused) {
            j2.g("V1LifeCycleAdapter", "failed to bisdk convertDuration.");
            return -1L;
        }
    }

    private void c(String str, String str2) {
        String[] split = str.split(",");
        if (split.length != 3) {
            return;
        }
        String str3 = split[0];
        String str4 = split[1];
        String str5 = split[2];
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            return;
        }
        long longValue = f2.a(str4).longValue();
        long b = b(str5);
        if (longValue <= 0 || b < 0) {
            return;
        }
        a2.b(new g2(str3, longValue), str2);
        a2.a(new g2(str3, longValue + b, b), str2);
    }

    @Override // com.hihonor.hianalytics.hnha.b2
    public void a(String str) {
        a2.b(str);
    }

    @Override // com.hihonor.hianalytics.hnha.b2
    public void a(String str, String str2) {
        JSONArray jSONArray;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray2 = new JSONObject(str).getJSONArray("termination");
            if (jSONArray2 == null) {
                return;
            }
            int length = jSONArray2.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray2.getJSONObject(i);
                if (jSONObject != null && jSONObject.has("b") && (jSONArray = jSONObject.getJSONArray("b")) != null) {
                    int length2 = jSONArray.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        c(jSONArray.getString(i2), str2);
                    }
                }
            }
        } catch (JSONException unused) {
            j2.b("V1LifeCycleAdapter", "Exception occurred in parsing file data.");
        }
    }

    @Override // com.hihonor.hianalytics.hnha.b2
    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str3 : str.split(";")) {
            c(str3, str2);
        }
    }
}
