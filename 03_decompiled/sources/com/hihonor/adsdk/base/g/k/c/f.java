package com.hihonor.adsdk.base.g.k.c;

import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f extends j0 {
    private static final String hnadsd = "AdTrackDeeplinkFail";

    public f(int i, String str, int i2, int i3) {
        String str2;
        try {
            str2 = new JSONObject().put(a.InterfaceC0463a.hnadsc, i2).put(a.InterfaceC0463a.hnadsf, i3).toString();
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsd, "AdTrackDeeplinkFail, Set ext error, Exception: " + e.getMessage(), new Object[0]);
            str2 = "";
        }
        hnadsa(4, i, str, str2);
    }

    @Override // com.hihonor.adsdk.base.g.k.c.k0
    public int hnadsb() {
        return 10;
    }
}
