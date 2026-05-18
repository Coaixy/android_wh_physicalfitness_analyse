package com.hihonor.adsdk.base.g.k.c;

import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class l extends j0 {
    private static final String hnadsd = "AdTrackInstallFail";

    public l(int i, String str, int i2, int i3) {
        String str2;
        try {
            str2 = new JSONObject().put(a.InterfaceC0463a.hnadsd, i2).put("installType", i3).toString();
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsd, "AdTrackInstallFail, Set ext error, Exception: " + e.getMessage(), new Object[0]);
            str2 = "";
        }
        hnadsa(3, i, str, str2);
    }

    @Override // com.hihonor.adsdk.base.g.k.c.k0
    public int hnadsb() {
        return 7;
    }
}
