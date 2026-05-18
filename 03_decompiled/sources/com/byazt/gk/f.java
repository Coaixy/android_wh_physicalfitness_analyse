package com.byazt.gk;

import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f extends l {
    public final dm eb;

    public f(dm dmVar) {
        super(true, false, false);
        this.eb = dmVar;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException {
        SharedPreferences eb = this.eb.eb();
        String string = eb.getString("install_id", null);
        String string2 = eb.getString("device_id", null);
        String string3 = eb.getString("ssid", null);
        lg.st(jSONObject, "install_id", string);
        lg.st(jSONObject, "device_id", string2);
        lg.st(jSONObject, "ssid", string3);
        long j = 0;
        long j2 = eb.getLong("register_time", 0L);
        if ((lg.ix(string) && lg.ix(string2)) || j2 == 0) {
            j = j2;
        } else {
            eb.edit().putLong("register_time", 0L).apply();
        }
        jSONObject.put("register_time", j);
        return true;
    }
}
