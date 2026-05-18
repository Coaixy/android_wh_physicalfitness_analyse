package com.byazt.gk;

import android.content.Context;
import android.telephony.TelephonyManager;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g extends l {
    public final Context eb;

    public g(Context context) {
        super(true, false);
        this.eb = context;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException {
        lg.st(jSONObject, "sim_region", ((TelephonyManager) this.eb.getSystemService("phone")).getSimCountryIso());
        return true;
    }
}
