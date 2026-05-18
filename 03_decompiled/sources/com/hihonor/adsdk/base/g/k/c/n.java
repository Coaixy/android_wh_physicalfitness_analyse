package com.hihonor.adsdk.base.g.k.c;

import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n extends j0 {
    private static final String hnadsd = "AdTrackMobileDialogCancel";

    public n(int i) {
        String str;
        try {
            str = new JSONObject().put(a.InterfaceC0463a.hnadsd, i).toString();
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsd, "AdTrackMobileDialogCancel, Set ext error, Exception: " + e.getMessage(), new Object[0]);
            str = "";
        }
        hnadsa(109, 0, "Click ad close mobile dialog", str);
    }

    @Override // com.hihonor.adsdk.base.g.k.c.k0
    public int hnadsb() {
        return 19;
    }
}
