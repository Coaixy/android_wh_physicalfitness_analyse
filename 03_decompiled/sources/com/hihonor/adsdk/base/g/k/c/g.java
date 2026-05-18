package com.hihonor.adsdk.base.g.k.c;

import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g extends k0 {
    private static final String hnadsd = "AdTrackDeeplinkSuccess";

    public g(int i, int i2) {
        try {
            this.hnadsa.put(com.hihonor.adsdk.base.g.j.e.c.hnadsp, com.hihonor.adsdk.common.f.z.hnadsa(new JSONObject().put(a.InterfaceC0463a.hnadsc, i).put(a.InterfaceC0463a.hnadsf, i2).toString()));
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsd, "AdTrackDeeplinkSuccess, Set ext error, Exception: " + e.getMessage(), new Object[0]);
        }
    }

    @Override // com.hihonor.adsdk.base.g.k.c.k0
    public int hnadsb() {
        return 9;
    }
}
