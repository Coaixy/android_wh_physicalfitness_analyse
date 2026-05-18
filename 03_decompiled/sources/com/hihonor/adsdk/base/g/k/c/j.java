package com.hihonor.adsdk.base.g.k.c;

import android.text.TextUtils;
import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class j extends k0 {
    private static final String hnadsd = "AdTrackDpStartSuccess";

    public j(int i, int i2, long j, int i3) {
        String str;
        try {
            str = new JSONObject().put(a.InterfaceC0463a.hnadsc, i).put(a.InterfaceC0463a.hnadsd, i2).put(a.InterfaceC0463a.hnadse, j).put(a.InterfaceC0463a.hnadsf, i3).toString();
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsd, "AdTrackVideoBreak, Set ext error, Exception: " + e.getMessage(), new Object[0]);
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.hnadsa.put(com.hihonor.adsdk.base.g.j.e.c.hnadsp, com.hihonor.adsdk.common.f.z.hnadsa(str));
    }

    @Override // com.hihonor.adsdk.base.g.k.c.k0
    public int hnadsb() {
        return 32;
    }
}
