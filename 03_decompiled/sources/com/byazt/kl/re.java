package com.byazt.kl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1300, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public boolean st = false;
    public boolean ix = true;

    public static re st(String str) {
        re reVar = new re();
        if (TextUtils.isEmpty(str)) {
            return reVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            reVar.st = jSONObject.optBoolean("encrypt", false);
            reVar.ix = jSONObject.optBoolean("wait_io", true);
        } catch (Throwable unused) {
        }
        return reVar;
    }

    @NonNull
    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("encrypt", this.st);
            jSONObject.put("wait_io", this.ix);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
