package com.hihonor.adsdk.base.g.k.c;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class q extends j0 {
    private static final String hnadsd = "AdTrackReserveResult";

    public q(int i, String str, String str2, String str3) {
        String str4;
        try {
            str4 = new JSONObject().put("code", str2).put("msg", str3).toString();
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsd, "AdTrackReserveResult, Set ext error, Exception: " + e.getMessage(), new Object[0]);
            str4 = "";
        }
        hnadsa(14, i, str, str4);
    }

    @Override // com.hihonor.adsdk.base.g.k.c.k0
    public int hnadsb() {
        return 38;
    }
}
